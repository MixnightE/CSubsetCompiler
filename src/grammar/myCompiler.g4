parser grammar myCompiler;

options {
	language = Java;
	tokenVocab = myCompilerLexer;
}

@header {
	package grammar.runtime;
	import java.util.*;
  import java.util.stream.Collectors;
	import type.*;
	import type.PrimitiveType.Primitive;
	import type.SymbolTable.VarInfo;
}

@members {
	public class LoopLabel {
		public String continueLabel; // the label for continue statement
		public String breakLabel;    // the label for break statement
		public LoopLabel(String breakLabel, String continueLabel) {
			this.continueLabel = continueLabel;
			this.breakLabel = breakLabel;
		}
	}
	Deque<LoopLabel> loopLabels = new ArrayDeque<>(); // stack of loop labels
	public class StringLiteral {
		public final String name; // e.g. "@.str.0"
		public final String text;
		public final int size;

		private Pair<String, Integer> decode(String literal) {
			int counter = 0;
			StringBuilder sb = new StringBuilder();
			for (int i = 1; i < literal.length() - 1; ++i) {
				char c = literal.charAt(i);
				if (c == '\\') {
					// handle escape sequences
					i++;
					switch (literal.charAt(i)) {
						case 'b': counter++; sb.append("\\08"); break;
						case 't': counter++; sb.append("\\09"); break;
						case 'n': counter++; sb.append("\\0A"); break;
						case 'v': counter++; sb.append("\\0B"); break;
						case 'f': counter++; sb.append("\\0C"); break;
						case 'r': counter++; sb.append("\\0D"); break;
						case '0': counter++; sb.append("\\00"); break;
						case '\\': counter++; sb.append("\\5C"); break;
						case '\"': counter++; sb.append("\\22"); break;
						case '\'': counter++; sb.append("\\27"); break;
						default: return null;
					}
				} else {
					counter++;
					sb.append(c);
				}
			}
			counter++; // count the null terminator
			sb.append("\\00"); // add null terminator in string literal
			// counter++; // count the null terminator
			// sb.append("\\00"); // add null terminator in string literal
			return new Pair(sb.toString(), counter);
		}

		public StringLiteral(String name, String literal) {
			var tp = decode(literal);
			this.name = name;
			this.text = tp.a;
			this.size = tp.b;
		}
	}

	boolean TRACEON = false;
	private final SymbolTable symtab = new SymbolTable(); // 變數表，記錄變數
  private final Map<String, Type> typeTable = new HashMap<>(); // 型態表，紀錄已有型態
	private final Map<String, StringLiteral> constTable = new HashMap<>(); // 常數表，紀錄字串常數
	private final Set<String> labelTable = new HashSet<>(); // Label 表，for break, continue
	private Type funcRetType = new PrimitiveType(Primitive.I32); // 當前函式的回傳型態
  private final List<String> ir = new ArrayList<>(); // 儲存目前的 IR 程式碼
  int labelCount = 0; // 紀錄目前的 label 編號
	int tmpCount = 0; // 紀錄目前的臨時變數編號

	public class IRValue {
    public final String name;    // e.g. "%t3" or "42" (literal)
    public final String type;    // e.g. "i32", "i8*", "[5 x i32]*"
    public IRValue(String name, String type) { this.name = name; this.type = type; }
	}

  private String newTmp(boolean isGlobal) {
    return (isGlobal ? '@' : '%') + "t" + tmpCount++;
  }

  private String newLabel() {
    return "L." + labelCount++;
  }

	private String getLiteral(String literal) {
		if (constTable.containsKey(literal)) {
			return constTable.get(literal).name;
		} else {
			String name = "@.str." + constTable.size();
			constTable.put(literal, new StringLiteral(name, literal));
			return name;
		}
	}

	// 在讀到 EOF 時，將字串常數宣告在 IR 的最前面 (因為是 global)
	public String getLiteralCode() {
		StringBuilder sb = new StringBuilder();
		for (Map.Entry<String, StringLiteral> entry : constTable.entrySet()) {
			StringLiteral sl = entry.getValue();
			String name = sl.name;
			String literal = sl.text;
			int siz = sl.size;
			// 將字串加入 \0 結尾
			sb.append(name+" = private unnamed_addr constant ["
				+ siz + " x i8] c\"" + literal + "\"\n");
		}
		return sb.toString();
	}

  // private void emit(String code) {
  //   // if not a global declaration/function definition/label, add a tab
  //   if (!code.startsWith("declare") && /* function declaration */
  //       !code.startsWith("define") && /* function definition */
	// 			!code.endsWith(":") && /* label ends */
	// 			!code.startsWith("}") && /* block ends */
	// 			!code.startsWith("@") /* global variable declaration */) {
  //     code = "  " + code;
  //   }
  //   ir.add(code);
  // }
	// no emit, every rule returns .code {type=List<String>} instead

  public String getIR() {
		return getLiteralCode() + java.lang.String.join("\n", ir);
  }

  private void error(int line, String msg) {
    System.err.printf("Error! %d: %s%n", line, msg);
  }
  private void warning(int line, String msg) {
    System.err.printf("Warning! %d: %s%n", line, msg);
  }

	private void cast(IRValue target, Type t1, Type t2, List<String> code) { // target: t1 -> t2
		if (t1.equals(t2)) return; // no need to cast
		if (t1 instanceof PrimitiveType && t2 instanceof PrimitiveType) {
			// cast between primitive types
			if (t1.equals(new PrimitiveType(Primitive.I32)) && t2.equals(new PrimitiveType(Primitive.I64))) {
				code.add(target.name + " = sext i32 " + target.name + " to i64");
			} else if (t1.equals(new PrimitiveType(Primitive.I64)) && t2.equals(new PrimitiveType(Primitive.I32))) {
				code.add(target.name + " = trunc i64 " + target.name + " to i32");
			} else if (t1.equals(new PrimitiveType(Primitive.U32)) && t2.equals(new PrimitiveType(Primitive.U64))) {
				code.add(target.name + " = zext i32 " + target.name + " to i64");
			} else if (t1.equals(new PrimitiveType(Primitive.U64)) && t2.equals(new PrimitiveType(Primitive.U32))) {
				code.add(target.name + " = trunc i64 " + target.name + " to i32");
			} else if (t1.equals(new PrimitiveType(Primitive.F32)) && t2.equals(new PrimitiveType(Primitive.F64))) {
				code.add(target.name + " = fpext float " + target.name + " to double");
			} else if (t1.equals(new PrimitiveType(Primitive.F64)) && t2.equals(new PrimitiveType(Primitive.F32))) {
				code.add(target.name + " = fptrunc double " + target.name + " to float");
			} else if (t1.equals(new PrimitiveType(Primitive.I64)) && t2.equals(new PrimitiveType(Primitive.F64))) {
				code.add(target.name + " = sitofp i64 " + target.name + " to double");
			} else if (t1.equals(new PrimitiveType(Primitive.F64)) && t2.equals(new PrimitiveType(Primitive.I64))) {
				code.add(target.name + " = fptosi double " + target.name + " to i64");
			} else if (t1.equals(new PrimitiveType(Primitive.I32)) && t2.equals(new PrimitiveType(Primitive.F32))) {
				code.add(target.name + " = sitofp i32 " + target.name + " to float");
			} else if (t1.equals(new PrimitiveType(Primitive.F32)) && t2.equals(new PrimitiveType(Primitive.I32))) {
				code.add(target.name + " = fptosi float " + target.name + " to i32");
			} else if (t1.equals(new PrimitiveType(Primitive.F64)) && t2.equals(new PrimitiveType(Primitive.I32))) {
				code.add(target.name + " = fptosi double " + target.name + " to i32");
			} else if (t1.equals(new PrimitiveType(Primitive.I32)) && t2.equals(new PrimitiveType(Primitive.F64))) {
				code.add(target.name + " = sitofp i32 " + target.name + " to double");
			} else if (t1.equals(new PrimitiveType(Primitive.Bool)) && t2.equals(new PrimitiveType(Primitive.I32))) {
				code.add(target.name + " = zext i1 " + target.name + " to i32");
			} else if (t1.equals(new PrimitiveType(Primitive.I32)) && t2.equals(new PrimitiveType(Primitive.Bool))) {
				code.add(target.name + " = trunc i32 " + target.name + " to i1");
			} else if (t1.equals(new PrimitiveType(Primitive.Char)) && t2.equals(new PrimitiveType(Primitive.I32))) {
				code.add(target.name + " = zext i8 " + target.name + " to i32");
			} else if (t1.equals(new PrimitiveType(Primitive.I32)) && t2.equals(new PrimitiveType(Primitive.Char))) {
				code.add(target.name + " = trunc i32 " + target.name + " to i8");
			}
		} else {
			error(target.name.hashCode(), "Unsupported type cast: " + t1 + " -> " + t2);
			System.exit(0);
		}
	}
}

/*-------------*/
/* Entry Point */
/*-------------*/
program
	returns[List<String> code]
	@init {
		$code = new ArrayList<>();
		// primitive types
		typeTable.put("i16", new PrimitiveType(Primitive.I16));
		typeTable.put("u16", new PrimitiveType(Primitive.U16));
		typeTable.put("i32", new PrimitiveType(Primitive.I32));
		typeTable.put("u32", new PrimitiveType(Primitive.U32));
		typeTable.put("i64", new PrimitiveType(Primitive.I64));
		typeTable.put("u64", new PrimitiveType(Primitive.U64));
		typeTable.put("f32", new PrimitiveType(Primitive.F32));
		typeTable.put("f64", new PrimitiveType(Primitive.F64));
		typeTable.put("bool", new PrimitiveType(Primitive.Bool));
		typeTable.put("char", new PrimitiveType(Primitive.Char));
		typeTable.put("void", new PrimitiveType(Primitive.Void));
		typeTable.put("null", new PrimitiveType(Primitive.Null));
		typeTable.put("null", new PrimitiveType(Primitive.Label));
		typeTable.put("error", new PrimitiveType(Primitive.Error));
		// define printf function
		var li = new ArrayList<Type>();
		li.add(new PointerType(new PrimitiveType(Primitive.Char)));
		symtab.insert("printf", new FunctionType(
			new PrimitiveType(Primitive.I32), li, true)
		);
		// generate ir code of printf function
		$code.add("declare dso_local i32 @printf(i8*, ...)");
	}
	:
	(
		// initialize the symbol table and type table.
		translationUnit	{ $code.addAll($translationUnit.code); }
	)? EOF						{
		ir.addAll($code);
  }
	;

translationUnit
	returns[List<String> code]
	@init { $code = new ArrayList<>(); }
	:
	(
		externalDeclaration { $code.addAll($externalDeclaration.code); }
	)+
	;

externalDeclaration
	returns[List<String> code]
	@init									{ $code = new ArrayList<>(); }
	: functionDefinition	{ $code.addAll($functionDefinition.code); }
	| declaration					{ $code.addAll($declaration.code); }
	;

/*-------*/
/* Types */
/*-------*/
types
	returns[Type type]
	: t = primitiveType { $type = $t.type; }
	// ignore struct, enum, union, and typedef for now, "simple" types only
	// | st = structType								{ $type = $st.type; }
	// | et = enumType									{ $type = $et.type; }
	// | ut = unionType								{ $type = $ut.type; }
	// | tt = aliasType /* typedef */	{ $type = $tt.type; }
	// | ty = types { $type = $ty.type; }
	// (
	// 	Mul { $type = new PointerType($type); }
	// )+
	;

primitiveType
	returns[Type type]
	: I16		{ $type = new PrimitiveType(Primitive.I16); }
	| U16		{ $type = new PrimitiveType(Primitive.U16); }
	| I32		{ $type = new PrimitiveType(Primitive.I32); }
	| U32		{ $type = new PrimitiveType(Primitive.U32); }
	| F32		{ $type = new PrimitiveType(Primitive.F32); }
	| I64		{ $type = new PrimitiveType(Primitive.I64); }
	| U64		{ $type = new PrimitiveType(Primitive.U64); }
	| F64		{ $type = new PrimitiveType(Primitive.F64); }
	| Bool	{ $type = new PrimitiveType(Primitive.Bool); }
	| Char	{ $type = new PrimitiveType(Primitive.Char); }
	| Void	{ $type = new PrimitiveType(Primitive.Void); }
	;

structType
	returns[Type type]
	@init {
		Map<String, Type> mem = new HashMap<>();
	}
	: Struct id = Id {
		if (typeTable.containsKey($id.getText()))
			error($id.getLine(), "Redefined struct name " + $id.getText());
	} Lbrace
	(
		d = declaration
	)+ Rbrace Semi {
		$type = new StructType($id.getText(), mem);
		typeTable.put($id.getText(), $type);
	}
	;

unionType
	returns[Type type]
	@init {
		Map<String, Type> mem = new HashMap<>();
	}
	: Union id = Id {
		if (typeTable.containsKey($id.getText()))
			error($id.getLine(), "Redefined union name " + $id.getText());
	} Lbrace
	(
		d = declaration
	)+ Rbrace Semi {
		$type = new UnionType($id.getText(), mem);
		typeTable.put($id.getText(), $type);
	}
	;

enumType
	returns[Type type]
	@init							{ Map<String, Integer> val = new HashMap<>(); int count = 0; }
	: Enum name = Id	{
		if (typeTable.containsKey($name.getText()))
			error($name.getLine(), "Redeclared Variable " + $name.getText());
	} Lbrace
	(
		var = Id
		(
			Assign num = Int	{ count = Integer.parseInt($num.getText()); }
		)? Comma						{
			if (val.containsKey($var.getText()))
				error($var.getLine(), "Redeclared Variable " + $var.getText());
			val.put($var.getText(), count);
			++count;
		}
	)* varOnly = Id
	(
		Assign num2 = Int	{ count = Integer.parseInt($num2.getText()); }
	)? Comma?						{
		if (val.containsKey($varOnly.getText()))
			error($varOnly.getLine(), "Redeclared Variable " + $varOnly.getText());
		val.put($varOnly.getText(), count);
		++count;
	} Rbrace Semi { $type = new EnumType($name.getText(), val); }
	;

aliasType
	returns[Type type]
	: Typedef t = types id = Id Semi {
			if (typeTable.containsKey($id.getText()))
				error($id.getLine(), "Redefined Type " + $id.getText());
			if (!typeTable.containsValue($t.type))
				error($t.start.getLine(), "Unknown type");
			$type = new AliasType($id.getText(), $t.type);
		}
	;

/*---------*/
/* Literal */
/*---------*/
literal
	returns[Type type, IRValue value, List<String> code]
	@init			{ $code = new ArrayList<>(); }
	: i = Int	{
			String txt = $i.getText().toLowerCase(); 
			if (txt.endsWith("ul") || txt.endsWith("lu")) $type = new PrimitiveType(Primitive.U64);
			else if (txt.endsWith("u")) $type = new PrimitiveType(Primitive.U32);
			else if (txt.endsWith("l")) $type = new PrimitiveType(Primitive.I64);
			else $type = new PrimitiveType(Primitive.I32);

			// generate IR code for integer literal
			// discard "u" or "l" suffix
			String name = txt.replaceAll("u|l", "");
			$value = new IRValue(name, $type.llvmType());
		}
	| f = Float {
			String txt = $f.getText().toLowerCase();
			if (txt.endsWith("lf") || txt.endsWith("fl")) $type = new PrimitiveType(Primitive.F64);
			if (txt.endsWith("f")) $type = new PrimitiveType(Primitive.F32);
			else $type = new PrimitiveType(Primitive.F64);

			// generate IR code for float literal
			// discard the "f" or "lf" suffix
			String name = txt.replaceAll("f|lf", "");
			if ($type.equals(new PrimitiveType(Primitive.F32))) {
				// convert to float literal
				double val = java.lang.Double.parseDouble(name);
				long bits = java.lang.Double.doubleToLongBits((float)val);
				name = "0x" + Long.toHexString(bits).toUpperCase();
			} else if ($type.equals(new PrimitiveType(Primitive.F64))) {
				// convert to double literal
				double val = java.lang.Double.parseDouble(name);
				name = java.lang.String.format("%.6e", val);
			}
			$value = new IRValue(name, $type.llvmType());
		}
	| s = String {
		$type = new PointerType(new PrimitiveType(Primitive.Char));

		// generate IR code for string literal
		String name = getLiteral($s.getText());
		// create a local variable point to the string literal
		// e.g. "%t3 = getelementptr inbounds [5 x i8], [5 x i8]* @.str.0, i64 0, i64 0"
		String tmp = newTmp(false) + ".straddr";
		StringLiteral sl = constTable.get($s.getText());
		$code.add(tmp + " = getelementptr inbounds [" +
			sl.size + " x i8], [" +
			sl.size + " x i8]* " + name +
			", i64 0, i64 0");
		$value = new IRValue(tmp, $type.llvmType());
	}
	| c = Character {
		$type = new PrimitiveType(Primitive.Char);

		// generate IR code for character literal
		int charValue = $c.getText().charAt(1); // skip the single quotes
		if ($c.getText().length() == 4 && $c.getText().charAt(1) == '\\') {
			// handle escape sequences
			switch ($c.getText().charAt(2)) {
				case 'n': charValue = '\n'; break;
				case 't': charValue = '\t'; break;
				case 'r': charValue = '\r'; break;
				case '0': charValue = '\0'; break;
				case '\\': charValue = '\\'; break;
				case '\'': charValue = '\''; break;
				case '\"': charValue = '\"'; break;
				default: error($c.getLine(), "Unknown character escape sequence: " + $c.getText());
			}
		}
		String name = Integer.toString(charValue);
		$value = new IRValue(name, $type.llvmType());
	}
	| Null { $type = new PrimitiveType(Primitive.Null); }
	| bl =
	(
		True
		| False
	) { $type = new PrimitiveType(Primitive.Bool);
		String name = $bl.getText().equals("true") ? "1" : "0";
		$value = new IRValue(name, $type.llvmType());
	}
	;

/*----------*/
/* Function */
/*----------*/
functionDefinition
	returns[Type type, List<String> code]
	@init { boolean haslist = false, hasEllipsis = false; $code = new ArrayList<>(); }
	: t = types id = Id Lparen
	(
		p = parameterVarList { haslist = true; }
	)?
	(
		Comma Ellipsis	{ hasEllipsis = true; }
	)? Rparen					{
    var tp = new ArrayList<Type>();
    var nm = new ArrayList<String>();
		if (haslist) {
			for (Pair<Type, String> pt : $p.list) {
        // if the type is not exists, report an error
        if (!typeTable.containsValue(pt.a))
          error($p.start.getLine(), "Unknown type " + pt.a);
        else
          tp.add(pt.a); // get the type, for creating FunctionType
			}
    }

    // if this function name is already defined, report an error
    if (!symtab.insert($id.getText(), new FunctionType($t.type, tp, hasEllipsis))) {
      error($id.getLine(), "Redeclared function " + $id.getText());
		}
		// else, put this function into the symbol table
		else
			symtab.insert($id.getText(), new FunctionType($t.type, tp, hasEllipsis));
		funcRetType = $t.type;
		symtab.enterScope(); // enter a new scope for function definition

		// place the parameters into the symbol table
		if (haslist) {
			for (Pair<Type, String> pt : $p.list) {
				// if the parameter name is already defined, report an error
				if (!symtab.insert(pt.b, pt.a)) // insert it
					error($p.start.getLine(), "Redeclared parameter name " + pt.b);
				else // else, add the parameter name to the list
					nm.add(symtab.getInfo(pt.b).name);
			}
		}

    // generate IR code for function definition
    StringBuilder fmt = new StringBuilder();
    for (int i = 0; i < tp.size(); ++i) {
      if (tp.get(i).llvmType() != null) {
        fmt.append(tp.get(i).llvmType()).append(" ");
      } else {
        warning($id.getLine(), "do not support function parameter type " + tp.get(i));
        System.exit(0);
      }
      fmt.append(nm.get(i));
      if (i < tp.size() - 1) fmt.append(", ");
    }
    if (hasEllipsis) {
      if (fmt.length() > 0) fmt.append(", ");
      fmt.append("...");
    }
    if ($t.type.llvmType() != null) {
      $code.add("define dso_local " + $t.type.llvmType() + " @" + $id.getText() + "(" + fmt.toString() + ") {");
    } else {
      warning($id.getLine(), "do not support function return type " + $t.type);
      System.exit(0);
    }
		$code.add("entry:");
		
    // generate IR code for function parameters
    for (int i = 0; i < tp.size(); ++i) {
      $code.add(nm.get(i) + ".addr = alloca " + tp.get(i).toString() + ", align " + tp.get(i).alignment());
      $code.add("store " + tp.get(i).toString() + " " + nm.get(i) + ", " + tp.get(i).toString() + "* " + nm.get(i) + ".addr, align " + tp.get(i).alignment());
    }
	} block {
    // leave the scope
		$code.addAll($block.code);
    symtab.exitScope();
		if (((FunctionType)symtab.findGlobal($id.getText())).getReturnType().equals(new PrimitiveType(Primitive.Void))) {
			$code.add("ret void");
		}
    $code.add("}");
  }
	;

parameterVarList
	returns[List<Pair<Type, String>> list]
	@init									{ $list = new ArrayList<>(); }
	: t1 = types id1 = Id	{ $list.add(new Pair($t1.type, $id1.getText())); }
	(
		Comma t = types id = Id { $list.add(new Pair($t.type, $id.getText())); }
	)*
	;

functionCall
	returns[String name, Type type, IRValue value, List<String> code]
	@init {
		boolean hasArgs = false;
		List<IRValue> argValues = new ArrayList<>();
		$code = new ArrayList<>(); 
	}
	: id = Id {
		var sym = symtab.findGlobal($id.getText());
		if (sym == null)
			error($id.getLine(), "Unknown function name " + $id.getText());
		$name = $id.getText();
		$type = ((FunctionType)sym).getReturnType();
	} Lparen
	(
		a = argsList {
			$code.addAll($a.code);
			hasArgs = true;
			for (int i = 0; i < $a.list.size(); ++i) {
				Type t = $a.list.get(i);
				IRValue v = $a.values.get(i);
				// 如果是 pointer slot（endsWith .addr），先 load（排除掉 string 之類原本就要丟指標進去的情況）
				if (v.name.endsWith(".addr") /*&& !t.llvmType().endsWith("*")*/) {
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + v.type + ", " +
								v.type + "* " + v.name + ", align " + 
								t.alignment());
					argValues.add(new IRValue(tmp, v.type));
				} else {
					argValues.add(v);
				}
			}
		}
	)? Rparen {
		if (TRACEON) symtab.dump();
    // check if the function has the same number of parameters
    var func = symtab.findGlobal($name);
    if (func instanceof FunctionType) {
      var ft = (FunctionType)func;
      if (ft.isVariadic()) {
        // variadic function, no need to check
      } else if (hasArgs) {
        if (ft.getParameters().size() != $a.list.size()) {
          error($id.getLine(), "Function " + $name + " expects " +
            ft.getParameters().size() + " arguments, but got " +
            $a.list.size());
        }
        // check if the types of arguments match
        for (int i = 0; i < $a.list.size(); ++i) {
          if (!ft.getParameters().get(i).equals($a.list.get(i))) {
            error($id.getLine(), "Function " + $name + " expects argument " +
              (i + 1) + " to be of type " + ft.getParameters().get(i) +
              ", but got " + $a.list.get(i));
          }
        }
      } else {
        if (ft.getParameters().size() > 0) {
          error($id.getLine(), "Function " + $name + " expects " +
            ft.getParameters().size() + " arguments, but got none");
        }
      }
    } else {
      error($id.getLine(), "Not a function: " + $name);
    }
		// generate IR code for function call
		// 格式化参数列表
		StringBuilder paramList = new StringBuilder();
		StringBuilder paramTypes = new StringBuilder();
		for (int i = 0; i < argValues.size(); ++i) {
			IRValue v = argValues.get(i);
			if (i > 0) paramList.append(", ");
			if (i > 0) paramTypes.append(", ");
			paramList.append(v.type).append(" ").append(v.name);
			paramTypes.append(v.type);
		}
		
		
		// 如果返回 void，就不需要把 call 的结果载入 SSA
		if ($type.equals(new PrimitiveType(Primitive.Void))) {
			$code.add("call void @" + $name + "(" + paramList + ")");
			$value = new IRValue("", "void");
		} else {
			String tmp = newTmp(false);
			$code.add(tmp + " = call " + symtab.findGlobal($name).llvmType() + 
						" @" + $name + "(" + paramList + ")");
			$value = new IRValue(tmp, $type.llvmType());
		}
  }
	;

argsList
	returns[List<Type> list, List<IRValue> values, List<String> code]
	@init	{ $list = new ArrayList<>(); $values = new ArrayList<>(); $code = new ArrayList<>(); }
	: arg	{ $code.addAll($arg.code); $list.add($arg.type); $values.add($arg.value); }
	(
		Comma arg2 = arg { $code.addAll($arg2.code); $list.add($arg2.type); $values.add($arg2.value); }
	)*
	;

arg
	returns[Type type, IRValue value, List<String> code]
	@init { $type = new PrimitiveType(Primitive.Error); $value = new IRValue("", "error"); $code = new ArrayList<>(); 
		}
	: expression { $type = $expression.type; $value = $expression.value; $code.addAll($expression.code); 
		}
	| literal { $type = $literal.type; $value = $literal.value; $code.addAll($literal.code); }
	;

/*-------------*/
/* Declaration */
/*-------------*/
declaration
	returns[List<String> code]
	@init																						{ $code = new ArrayList<>(); }
	: t = types decl = declaratorList[$t.type] Semi	{ $code.addAll($decl.code); }
	;

declaratorList[Type type]
	returns[List<String> code]
	@init										{ $code = new ArrayList<>(); }
	: d = declarator[$type]	{ $code.addAll($d.code); }
	(
		Comma d2 = declarator[$type] { $code.addAll($d2.code); }
	)*
	;

declarator[Type baseType]
	returns[String name, Type type, List<String> code]
	@init { $type = $baseType; $code = new ArrayList<>(); }
	:
	(
		p = pointer[$type]	{ $type = $p.type; }
	)? id = Id						{
		$name = $id.getText();
	}
	(
		Lbracket size = Int Rbracket {
			$type = new ArrayType($type, Integer.parseInt($size.getText()));
		}
	)* {
		// check if the variable is already declared
		if (!symtab.insert($name, $type))
			error($id.getLine(), "Redeclared variable " + $name);

		// gen the IR code for variable declaration
		if ($type.llvmType() != null) {
			VarInfo info = symtab.getInfo($name);
			if (info.name.startsWith("@")) {
				// global variable
				$code.add(info.name + ".addr = global " + $type.llvmType() + " zeroinitializer, align " + $type.alignment());
			} else if (info.name.startsWith("%")) {
				// local variable
				$code.add(info.name + ".addr = alloca " + $type.llvmType() + ", align " + $type.alignment());
			}
		} else {
			warning($id.getLine(), "do not support variable type " + $type);
			System.exit(0);
		}
	}
	(
		Assign e = expression {
			$code.addAll($e.code);
			// check if the type of the expression matches the type of the variable
			if (!$type.equals($e.type)) {
				error($e.start.getLine(), "Type mismatch: expected " + $type + ", but got " + $e.type);
			} else {
				// generate IR code for variable initialization
				String name = symtab.getInfo($name).name;
				if ($e.value.name.endsWith(".addr")) {
					// if the expression is a pointer, we need to load it first
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + $e.type.llvmType() + ", " + $e.type.llvmType() + "* " + $e.value.name + ", align " + $type.alignment());
					$code.add("store " + $type.llvmType() + " " + tmp + ", " + $type.llvmType() + "* " + name + ".addr, align " + $type.alignment());
				} else
					$code.add("store " + $type.llvmType() + " " + $e.value.name + ", " + $type.llvmType() + "* " + name + ".addr, align " + $type.alignment());
			}
		}
	)?
	;

pointer[Type baseType]
	returns[Type type]
	@init { $type = $baseType; }
	:
	(
		Mul { $type = new PointerType($type); }
	)+
	;

/*------------*/
/* Statements */
/*------------*/

/* #region statements */

statement
	returns[List<String> code]
	@init										{ $code = new ArrayList<>(); }
	: ifStatement						{ $code.addAll($ifStatement.code); }
	| switchStatement				{ $code.addAll($switchStatement.code); }
	| whileStatement				{ $code.addAll($whileStatement.code); }
	| doWhileStatement			{ $code.addAll($doWhileStatement.code); }
	| forStatement					{ $code.addAll($forStatement.code); }
	| jumpStatement					{ $code.addAll($jumpStatement.code); }
	| labelStatement				{ $code.addAll($labelStatement.code); }
	| assignStatement				{ $code.addAll($assignStatement.code); }
	| functionCallStatement	{ $code.addAll($functionCallStatement.code); }
	| declarationStatement	{ $code.addAll($declarationStatement.code); }
	| prefixStatement Semi	{ $code.addAll($prefixStatement.code); }
	| postfixStatement Semi	{ $code.addAll($postfixStatement.code); }
	| expressionStatement		{ $code.addAll($expressionStatement.code); }
	| block									{ $code.addAll($block.code); }
	;

block
	returns[List<String> code]
	@init			{ $code = new ArrayList<>(); }
	: Lbrace	{ symtab.enterScope(); }
	(
		declaration	{ $code.addAll($declaration.code); }
		| statement	{ $code.addAll($statement.code); }
	)* Rbrace			{ symtab.exitScope(); }
	;

ifStatement
	returns[List<String> code]
	@init {
		String thenLabel = null, elseLabel = null, endLabel = null;
		$code = new ArrayList<>();
	}
	: If Lparen con = expression {
		$code.addAll($con.code);
		if (!$con.type.equals(new PrimitiveType(Primitive.I16)) &&
				!$con.type.equals(new PrimitiveType(Primitive.U16)) &&
				!$con.type.equals(new PrimitiveType(Primitive.I32)) &&
				!$con.type.equals(new PrimitiveType(Primitive.U32)) &&
				!$con.type.equals(new PrimitiveType(Primitive.I64)) &&
				!$con.type.equals(new PrimitiveType(Primitive.U64)) &&
				!$con.type.equals(new PrimitiveType(Primitive.Bool)))
			error($con.start.getLine(), "Expression type can not convert to bool");
		else {
			// generate IR code for if condition
			String tmp = newTmp(false);
			if ($con.type.equals(new PrimitiveType(Primitive.Bool))) {
				// if the condition is a boolean, we can use it directly
				tmp = $con.value.name;
			} else {
				// otherwise, we need to compare it with 0
				tmp = newTmp(false);
				$code.add(tmp + " = icmp ne " + $con.type.llvmType() + " " + $con.value.name + ", 0");
			}
			String label = newLabel();
			thenLabel = label + ".then";
			elseLabel = label + ".else";
			endLabel = label + ".end";
			$code.add("br i1 " + tmp + ", label %" + thenLabel + ", label %" + elseLabel);
			$code.add(thenLabel + ":");
		}
	} Rparen st = statement {
		$code.addAll($st.code);
		$code.add("br label %" + endLabel);
		$code.add(elseLabel + ":");
	}
	(
		Else ow = statement	{ $code.addAll($ow.code); }
	)?										{
		$code.add("br label %" + endLabel);
		$code.add(endLabel + ":");
	}
	;

switchStatement
	returns[List<String> code]
	@init {
		String startLabel = null, endLabel = null;
		$code = new ArrayList<>();
	}
	: Switch Lparen con = expression {
		$code.addAll($con.code);
		if (!$con.type.equals(new PrimitiveType(Primitive.I16)) &&
				!$con.type.equals(new PrimitiveType(Primitive.U16)) &&
				!$con.type.equals(new PrimitiveType(Primitive.I32)) &&
				!$con.type.equals(new PrimitiveType(Primitive.U32)) &&
				!$con.type.equals(new PrimitiveType(Primitive.I64)) &&
				!$con.type.equals(new PrimitiveType(Primitive.U64)) &&
				!$con.type.equals(new PrimitiveType(Primitive.Bool)) &&
				!$con.type.equals(new PrimitiveType(Primitive.Char)))
			error($con.start.getLine(), "Expression type can not convert to bool");
		} Rparen statement {
			$code.addAll($statement.code);
		}
	;

whileStatement
	returns[List<String> code]
	@init		{ String startLabel = null, loopLabel = null, exitLabel = null; $code = new ArrayList<>(); }
	: While	{
		String label = newLabel();
		startLabel = label + ".start";
		loopLabel = label + ".loop";
		exitLabel = label + ".exit";
		// push the loop label to the stack
		loopLabels.push(new LoopLabel(/* break->goto`exit` */exitLabel, /* continue->goto`start` */startLabel));
		$code.add("br label %" + startLabel);
		$code.add(startLabel + ":");
	} Lparen con = expression {
		$code.addAll($con.code);
		if (!$con.type.equals(new PrimitiveType(Primitive.I16)) &&
				!$con.type.equals(new PrimitiveType(Primitive.U16)) &&
				!$con.type.equals(new PrimitiveType(Primitive.I32)) &&
				!$con.type.equals(new PrimitiveType(Primitive.U32)) &&
				!$con.type.equals(new PrimitiveType(Primitive.I64)) &&
				!$con.type.equals(new PrimitiveType(Primitive.U64)) &&
				!$con.type.equals(new PrimitiveType(Primitive.Bool)))
			error($con.start.getLine(), "Expression type can not convert to bool");
		else {
			// generate IR code for while condition
			String tmp = newTmp(false);
			if ($con.type.equals(new PrimitiveType(Primitive.Bool))) {
				// if the condition is a boolean, we can use it directly
				tmp = $con.value.name;
			} else {
				// otherwise, we need to compare it with 0
				if ($con.value.name.endsWith(".addr")) {
					// if the condition is a pointer, we need to load it first
					String tmp2 = newTmp(false);
					$code.add(tmp2 + " = load " + $con.type.llvmType() + ", " +
								$con.type.llvmType() + "* " + $con.value.name + ", align " +
								$con.type.alignment());
					$con.value = new IRValue(tmp2, $con.type.llvmType());
				}
				tmp = newTmp(false);
				$code.add(tmp + " = icmp ne " + $con.type.llvmType() + " " + $con.value.name + ", 0");
			}
			$code.add("br i1 " + tmp + ", label %" + loopLabel + ", label %" + exitLabel);
			$code.add(loopLabel + ":");
		}
		} Rparen statement {
			$code.addAll($statement.code);
			$code.add("br label %" + startLabel);
			$code.add(exitLabel + ":");
			// pop the loop label from the stack
			if (!loopLabels.isEmpty()) {
				LoopLabel ll = loopLabels.pop();
				if (!ll.breakLabel.equals(exitLabel) || !ll.continueLabel.equals(startLabel)) {
					error($statement.start.getLine(), "Loop label mismatch");
				}
			} else {
				error($statement.start.getLine(), "No loop label found");
			}
		}
	;

doWhileStatement
	returns[List<String> code]
	@init {
		String startLabel = null, loopLabel = null, exitLabel = null;
		$code = new ArrayList<>();
	}
	: Do {
		String label = newLabel();
		startLabel = label + ".start";
		loopLabel = label + ".loop";
		exitLabel = label + ".exit";
		$code.add("br label %" + loopLabel);
		$code.add(loopLabel + ":");
		// push the loop label to the stack
		loopLabels.push(new LoopLabel(/* break->goto`exit` */exitLabel, /* continue->goto`start` */startLabel));
	} statement {
		$code.addAll($statement.code);
		// generate IR code for do-while loop
		// the condition is checked at the end of the loop
		$code.add("br label %" + startLabel);
		$code.add(startLabel + ":");
	} While Lparen con = expression {
		$code.addAll($con.code);
		if (!$con.type.equals(new PrimitiveType(Primitive.I16)) &&
				!$con.type.equals(new PrimitiveType(Primitive.U16)) &&
				!$con.type.equals(new PrimitiveType(Primitive.I32)) &&
				!$con.type.equals(new PrimitiveType(Primitive.U32)) &&
				!$con.type.equals(new PrimitiveType(Primitive.I64)) &&
				!$con.type.equals(new PrimitiveType(Primitive.U64)) &&
				!$con.type.equals(new PrimitiveType(Primitive.Bool)))
			error($con.start.getLine(), "Expression type can not convert to bool");
		else {
			// generate IR code for do-while condition
			String tmp = newTmp(false);
			if ($con.type.equals(new PrimitiveType(Primitive.Bool))) {
				// if the condition is a boolean, we can use it directly
				tmp = $con.value.name;
			} else {
				// otherwise, we need to compare it with 0
				if ($con.value.name.endsWith(".addr")) {
					// if the condition is a pointer, we need to load it first
					String tmp2 = newTmp(false);
					$code.add(tmp2 + " = load " + $con.type.llvmType() + ", " +
								$con.type.llvmType() + "* " + $con.value.name + ", align " +
								$con.type.alignment());
					$con.value = new IRValue(tmp2, $con.type.llvmType());
				}
				tmp = newTmp(false);
				$code.add(tmp + " = icmp ne " + $con.type.llvmType() + " " + $con.value.name + ", 0");
			}
			String endLabel = newLabel() + ".end";
			$code.add("br i1 " + tmp + ", label %" + loopLabel + ", label %" + endLabel);
			$code.add(endLabel + ":");
			// pop the loop label from the stack
			if (!loopLabels.isEmpty()) {
				LoopLabel ll = loopLabels.pop();
				if (!ll.breakLabel.equals(exitLabel) || !ll.continueLabel.equals(startLabel)) {
					error($con.start.getLine(), "Loop label mismatch");
				}
			} else {
				error($con.start.getLine(), "No loop label found");
			}
		}
		} Rparen Semi
	;

forStatement
	returns[List<String> code]
	@init {
		String startLabel = null, loopLabel = null, exitLabel = null;
		$code = new ArrayList<>();
		List<String> tmpCode = new ArrayList<>();
	}
	: For Lparen
	(
		assignmentExpression	{ $code.addAll($assignmentExpression.code); }
		| declaration					{ $code.addAll($declaration.code); }
	)?											{
		String label = newLabel();
		startLabel = label + ".start";
		loopLabel = label + ".loop";
		exitLabel = label + ".exit";
		$code.add("br label %" + startLabel);
		$code.add(startLabel + ":");
		// push the loop label to the stack
		loopLabels.push(new LoopLabel(/* break->goto`exit` */exitLabel, /* continue->goto`start` */startLabel));
	} Semi
	(
		con = expression {
		$code.addAll($con.code);
		if (!$con.type.equals(new PrimitiveType(Primitive.I16)) &&
				!$con.type.equals(new PrimitiveType(Primitive.U16)) &&
				!$con.type.equals(new PrimitiveType(Primitive.I32)) &&
				!$con.type.equals(new PrimitiveType(Primitive.U32)) &&
				!$con.type.equals(new PrimitiveType(Primitive.I64)) &&
				!$con.type.equals(new PrimitiveType(Primitive.U64)) &&
				!$con.type.equals(new PrimitiveType(Primitive.Bool)))
			error($con.start.getLine(), "Expression type can not convert to bool");
		else {
			// generate IR code for for condition
			String tmp = newTmp(false);
			if ($con.type.equals(new PrimitiveType(Primitive.Bool))) {
				// if the condition is a boolean, we can use it directly
				tmp = $con.value.name;
			} else {
				// otherwise, we need to compare it with 0
				if ($con.value.name.endsWith(".addr")) {
					// if the condition is a pointer, we need to load it first
					String tmp2 = newTmp(false);
					$code.add(tmp2 + " = load " + $con.type.llvmType() + ", " +
								$con.type.llvmType() + "* " + $con.value.name + ", align " +
								$con.type.alignment());
					$con.value = new IRValue(tmp2, $con.type.llvmType());
				}
				tmp = newTmp(false);
				$code.add(tmp + " = icmp ne " + $con.type.llvmType() + " " + $con.value.name + ", 0");
			}
			$code.add("br i1 " + tmp + ", label %" + loopLabel + ", label %" + exitLabel);
			$code.add(loopLabel + ":");
		}
	}
	)? Semi
	(
		assignmentExpression	{ tmpCode.addAll($assignmentExpression.code); }
		| prefixStatement			{ tmpCode.addAll($prefixStatement.code); }
		| postfixStatement		{ tmpCode.addAll($postfixStatement.code); }
	)? Rparen statement			{
		$code.addAll($statement.code);
		if (!tmpCode.isEmpty()) $code.addAll(tmpCode);
		$code.add("br label %" + startLabel);
		$code.add(exitLabel + ":");
		// pop the loop label from the stack
		if (!loopLabels.isEmpty()) {
			LoopLabel ll = loopLabels.pop();
			if (!ll.breakLabel.equals(exitLabel) || !ll.continueLabel.equals(startLabel)) {
				error($statement.start.getLine(), "Loop label mismatch");
			}
		} else {
			error($statement.start.getLine(), "No loop label found");
		}
	}
	;

jumpStatement
	returns[List<String> code]
	@init			{ boolean returnflag = false; $code = new ArrayList<>(); }
	: Goto Id	{
		Type type = symtab.lookup($Id.getText());
		if (type == null)
			error($Id.getLine(), "Unknown label " + $Id.getText());
		else if (type != new PrimitiveType(Primitive.Label))
			error($Id.getLine(), "Not a label: " + $Id.getText());
		else
			$code.add("br label %" + $Id.getText());
	}
	| rt = Return
	(
		exp = expression {
			$code.addAll($exp.code);
			returnflag = true;
			if (!$exp.type.equals(funcRetType))
				error($rt.getLine(), "Return type mismatch.");
			$code.add("ret " + funcRetType.llvmType() + " " + $exp.value.name);
		}
	)? {
		if (!returnflag && !funcRetType.equals(new PrimitiveType(Primitive.Void)))
			error($rt.getLine(), "Function must return a value of type " + funcRetType);
		else if (returnflag && funcRetType.equals(new PrimitiveType(Primitive.Void)))
			error($rt.getLine(), "Function should not return a value");
		else if (funcRetType.equals(new PrimitiveType(Primitive.Void)))
			$code.add("ret void");
	}
	| Continue {
		// find the nearest ".start" label
		if (loopLabels.isEmpty())
			error($Continue.getLine(), "No loop to continue");
		else {
			LoopLabel ll = loopLabels.peek();
			$code.add("br label %" + ll.continueLabel);
		}
	}
	| Break {
		// find the nearest ".exit" label
		if (loopLabels.isEmpty())
			error($Break.getLine(), "No loop to break");
		else {
			LoopLabel ll = loopLabels.peek();
			$code.add("br label %" + ll.breakLabel);
		}
	}
	;

labelStatement
	returns[List<String> code]
	@init				{ $code = new ArrayList<>(); }
	: Id Colon	{
		symtab.insert($Id.getText(), new PrimitiveType(Primitive.Label));
		$code.add($Id.getText() + ".goto:");
	} statement {
		$code.addAll($statement.code); 
	}
	| Case exp = literal {
		$code.addAll($exp.code);
		if (!$exp.type.equals(new PrimitiveType(Primitive.I16)) &&
				!$exp.type.equals(new PrimitiveType(Primitive.U16)) &&
				!$exp.type.equals(new PrimitiveType(Primitive.I32)) &&
				!$exp.type.equals(new PrimitiveType(Primitive.U32)) &&
				!$exp.type.equals(new PrimitiveType(Primitive.I64)) &&
				!$exp.type.equals(new PrimitiveType(Primitive.U64)) &&
				!$exp.type.equals(new PrimitiveType(Primitive.Bool)) &&
				!$exp.type.equals(new PrimitiveType(Primitive.Char)))
			error($exp.start.getLine(), "Expression type can not convert to bool");
		} Colon statement {
			$code.addAll($statement.code);
		}
	| Default Colon statement { $code.addAll($statement.code); }
	;

assignStatement
	returns[List<String> code]
	@init												{ $code = new ArrayList<>(); }
	: assignmentExpression Semi	{ $code.addAll($assignmentExpression.code); }
	;

functionCallStatement
	returns[List<String> code]
	@init								{ $code = new ArrayList<>(); }
	: functionCall Semi	{ $code.addAll($functionCall.code); }
	;

declarationStatement
	returns[List<String> code]
	@init					{ $code = new ArrayList<>(); }
	: declaration	{ $code.addAll($declaration.code); }
	;

expressionStatement
	returns[List<String> code]
	@init { $code = new ArrayList<>(); }
	:
	(
		expression { $code.addAll($expression.code); }
	)? Semi
	;

prefixStatement
	returns[List<String> code]
	@init { $code = new ArrayList<>(); int optype = 0; }
	:
	(
		PlusPlus			{ optype = 1; }
		| MinusMinus	{ optype = 2; }
	) id = Id				{
		if (symtab.lookup($id.getText()) == null)
			error($id.getLine(), "Unknown variable " + $id.getText());
		else if (!(symtab.lookup($id.getText()) instanceof PrimitiveType) || 
				!((PrimitiveType)symtab.lookup($id.getText())).isInteger())
			error($id.getLine(), "Variable " + $id.getText() + " is not an integer type: " + symtab.lookup($id.getText()));
		else {
			String name = symtab.getInfo($id.getText()).name;
			String tmp = newTmp(false);
			$code.add(tmp + " = load " + symtab.lookup($id.getText()).llvmType() + ", " +
				symtab.lookup($id.getText()).llvmType() + "* " + name + ".addr, align " +
				symtab.lookup($id.getText()).alignment());
			if (optype == 1) {
				// increment the value
				String tmp2 = newTmp(false);
				$code.add(tmp2 + " = add " + symtab.lookup($id.getText()).llvmType() + " " + tmp + ", 1");
				$code.add("store " + symtab.lookup($id.getText()).llvmType() + " " + tmp2 +
					", " + symtab.lookup($id.getText()).llvmType() + "* " + name + ".addr, align " +
					symtab.lookup($id.getText()).alignment());
			} else if (optype == 2) {
				// decrement the value
				String tmp2 = newTmp(false);
				$code.add(tmp2 + " = sub " + symtab.lookup($id.getText()).llvmType() + " " + tmp + ", 1");
				$code.add("store " + symtab.lookup($id.getText()).llvmType() + " " + tmp2 +
					", " + symtab.lookup($id.getText()).llvmType() + "* " + name + ".addr, align " +
					symtab.lookup($id.getText()).alignment());
			}
		}
	}
	;

postfixStatement
	returns[List<String> code]
	@init			{ $code = new ArrayList<>(); String tmp = null; IRValue value = null; String name = null; }
	: id = Id	{
		Type type = symtab.lookup($id.getText());
		if (type == null)
			error($id.getLine(), "Unknown variable " + $id.getText());
		else if (!(type instanceof PrimitiveType) || !((PrimitiveType)type).isInteger())
			error($id.getLine(), "Variable " + $id.getText() + " is not an integer type: " + type);
		else {
			name = symtab.getInfo($id.getText()).name;
			tmp = newTmp(false) + ".postfix";
			$code.add(tmp + " = load " + type.llvmType() + ", " + type.llvmType() + "* " + name + ".addr, align " + type.alignment());
			value = new IRValue(tmp, type.llvmType());
		}
	}
	(
		PlusPlus {
			// increment the value
			String tmp2 = newTmp(false) + ".postfix";
			$code.add(tmp2 + " = add " + type.llvmType() + " " + tmp + ", 1");
			$code.add("store " + type.llvmType() + " " + tmp2 + ", " + type.llvmType() + "* " + name + ".addr, align " + type.alignment());
			value = new IRValue(tmp2, type.llvmType());
		}
		| MinusMinus {
			// decrement the value
			String tmp2 = newTmp(false) + ".postfix";
			$code.add(tmp2 + " = sub " + type.llvmType() + " " + tmp + ", 1");
			$code.add("store " + type.llvmType() + " " + tmp2 + ", " + type.llvmType() + "* " + name + ".addr, align " + type.alignment());
			value = new IRValue(tmp2, type.llvmType());
		}
	)
	;

/* #endregion */

/*------------*/
/* Expression */
/*------------*/
primaryExpression
	returns[Type type, IRValue value, List<String> code]
	@init			{ $code = new ArrayList<>(); }
	: id = Id	{
			var obj = symtab.getInfo($id.getText());
			if (obj == null) {
				error($id.getLine(), "Undeclared variable " + $id.getText());	
				$type = new PrimitiveType(Primitive.Error);
			} else {
				$type = obj.type;
				if ($type.llvmType() == null) {
					warning($id.getLine(), "Variable " + $id.getText() + " is not supported in IR: " + $type);
					System.exit(0);
				}
				String llvmType = $type.llvmType();
				String name = symtab.getInfo($id.getText()).name + ".addr";
				$value = new IRValue(name, llvmType);
			}
		}
	| f = functionCall {
			$code.addAll($f.code);
			$type = ((FunctionType)symtab.findGlobal($f.name)).getReturnType();
			$value = $f.value; 
		}
	| lit = literal									{ $code.addAll($lit.code); $type = $lit.type; $value = $lit.value; }
	| Lparen e = expression Rparen	{
			$code.addAll($e.code);
			$type = $e.type;
			$value = $e.value;
		}
	;

postfixExpression
	returns[Type type, IRValue value, List<String> code]
	@init {
		$type = null;
		$value = null;
		$code = new ArrayList<>();
	}
	: p = primaryExpression {
			$code.addAll($p.code);
			$type = $p.type;
			$value = $p.value;
		} pp = postfixSuffix[$type, $value] {
			$code.addAll($pp.code);
			$type = $pp.type;
			$value = $pp.value;
		}
	;

postfixSuffix[Type inType, IRValue inValue]
	returns[Type type, IRValue value, List<String> code]
	@init {
		$type = $inType;
		$value = $inValue;
		$code = new ArrayList<>();
	}
	:
	(
		(
			Lbracket e = expression Rbracket {
				$code.addAll($e.code);
				if (!$e.type.equals(new PrimitiveType(Primitive.I16)) &&
						!$e.type.equals(new PrimitiveType(Primitive.U16)) &&
						!$e.type.equals(new PrimitiveType(Primitive.I32)) &&
						!$e.type.equals(new PrimitiveType(Primitive.U32)) &&
						!$e.type.equals(new PrimitiveType(Primitive.I64)) &&
						!$e.type.equals(new PrimitiveType(Primitive.U64))) {
					error($e.start.getLine(), "Expression type in [] should be integers");
				}
				if (!($type instanceof ArrayType) && !($type instanceof PointerType))
					error($inValue.name != null ? $inValue.name.hashCode() : 0, "Can not use [] to access non-array-or-pointer-type " + $type);
				if ($type instanceof ArrayType) $type = ((ArrayType)$type).getInnerType();
				String tmp = newTmp(false) + ".arraddr";
				$code.add("%" + tmp + " = getelementptr inbounds " +
					$inType.llvmType() + ", " + $inType.llvmType() + "* " +
					$inValue.name + ", " + $e.value.type + " 0, " + $e.value.type + " " + $e.value.name);
				$value = new IRValue(tmp, $type.llvmType());
			}
		)
		| Arrow Id {
			if (!($type instanceof PointerType))
				error(0, "Bad access");
		}
		| Dot Id {
			if (!($type instanceof StructType) && !($type instanceof UnionType))
				error(0, "Bad access");
		}
		| PlusPlus {
			String tmp = newTmp(false) + ".postfix";
			$code.add(tmp + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + $value.name);
			$code.add("store " + $type.llvmType() + " " + tmp + ", " + $value.name);
			$value = new IRValue(tmp, $type.llvmType());
		}
		| MinusMinus {
			String tmp = newTmp(false) + ".postfix";
			$code.add(tmp + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + $value.name);
			$code.add("store " + $type.llvmType() + " " + tmp + ", " + $value.name);
			$value = new IRValue(tmp, $type.llvmType());
		}
	)*
	;

unaryExpression
	returns[Type type, IRValue value, List<String> code]
	@init { int optype = 0; $code = new ArrayList<>(); }
	:
	(
		Plus								{ optype = 1; }
		| Minus							{ optype = 2; }
		| LogicNot					{ optype = 3; }
		| Not								{ optype = 4; }
		| Mul								{ optype = 5; }
		| And								{ optype = 6; }
		| PlusPlus					{ optype = 7; }
		| MinusMinus				{ optype = 8; }
	) u = unaryExpression	{
		$code.addAll($u.code);
		switch (optype) {
			case 1: // +
				if (!($u.type instanceof PrimitiveType) ||
						!((PrimitiveType)$u.type).isNumber()) {
					error($u.start.getLine(), "The type " + $u.type + " can not be used in unary +");
					$type = new PrimitiveType(Primitive.Error);
				} else {
					$type = $u.type;
					$value = $u.value; // just pass through
				}
				break;
			case 2: // -
				if (!($u.type instanceof PrimitiveType) ||
						!((PrimitiveType)$u.type).isNumber()) {
					error($u.start.getLine(), "The type " + $u.type + " can not be used in unary -");
					$type = new PrimitiveType(Primitive.Error);
				} else {
					$type = $u.type;
					// generate IR code for unary minus
					if ($u.value.name.endsWith(".addr")) {
						// if it is a pointer, load the value first
						String tmp = newTmp(false);
						$code.add(tmp + " = load " + $u.type.llvmType() + ", " + $u.type.llvmType() + "* " + $u.value.name);
						$type = $u.type;
						$value = new IRValue(tmp, $type.llvmType());
					} else {
						$value = $u.value; // just pass through
					}
					String tmp = newTmp(false);
					if (((PrimitiveType)$type).isInteger())
						$code.add(tmp + " = sub " + $type.llvmType() + " 0, " + $value.name);
					else
						$code.add(tmp + " = fsub " + $type.llvmType() + " 0.0, " + $value.name);
					$value = new IRValue(tmp, $type.llvmType());
				}
				break;
			case 3: // !
				if (!($u.type instanceof PrimitiveType) || (
						!((PrimitiveType)$u.type).isBool() && !((PrimitiveType)$u.type).isInteger())) {
					error($u.start.getLine(), "The type " + $u.type + " can not be used in unary !");
					$type = new PrimitiveType(Primitive.Error);
				} else {
					if ($u.value.name.endsWith(".addr")) {
						// if it is a pointer, load the value first
						String tmp = newTmp(false);
						$code.add(tmp + " = load " + $u.type.llvmType() + ", " + $u.type.llvmType() + "* " + $u.value.name);
						$type = $u.type;
						$value = new IRValue(tmp, $type.llvmType());
					} else {
						$type = $u.type;
						$value = $u.value; // just pass through
					}
					$type = $u.type;
					String tmp = newTmp(false);
					if (((PrimitiveType)$type).isInteger())
						$code.add(tmp + " = icmp eq " + $type.llvmType() + " 0, " + $value.name); // tmp = !value
					else // boolean
						$code.add(tmp + " = xor " + $type.llvmType() + " 1, " + $value.name); // tmp = !value
					$value = new IRValue(tmp, $type.llvmType());
				}
				break;
			case 4: // ~
				if (!($u.type instanceof PrimitiveType) || (
						!((PrimitiveType)$u.type).isInteger() && !((PrimitiveType)$u.type).isBool())) {
					error($u.start.getLine(), "The type " + $u.type + " can not be used in unary ~");
					$type = new PrimitiveType(Primitive.Error);
				} else {
					$type = $u.type;
					if ($u.value.name.endsWith(".addr")) {
						// if it is a pointer, load the value first
						String tmp = newTmp(false);
						$code.add(tmp + " = load " + $u.type.llvmType() + ", " + $u.type.llvmType() + "* " + $u.value.name);
						$type = $u.type;
						$value = new IRValue(tmp, $type.llvmType());
					} else {
						$value = $u.value; // just pass through
					}
					String tmp = newTmp(false);
					if (((PrimitiveType)$type).isInteger())
						$code.add(tmp + " = xor " + $type.llvmType() + " -1, " + $value.name); // tmp = ~value
					else // boolean
						$code.add(tmp + " = xor " + $type.llvmType() + " 0, " + $value.name); // tmp = ~value
					$value = new IRValue(tmp, $type.llvmType());
				}
				break;
			case 5: // *
				if (!($u.type instanceof PointerType) || !($u.type instanceof ArrayType)) {
					error($u.start.getLine(), "The type " + $u.type + " can not be used in unary *");
					$type = new PrimitiveType(Primitive.Error);
				} else {
					// load the value from the pointer
					String tmp = newTmp(false);
					if ($u.type instanceof ArrayType) {
						// if it is an array, get the inner type
						tmp += ".arraddr"; // use .arraddr to indicate it is a pointer
						$code.add(tmp + " = getelementptr inbounds " +
								((ArrayType)$u.type).getInnerType().llvmType() + ", " +
								((ArrayType)$u.type).getInnerType().llvmType() + "* " +
								$u.value.name + ", i64 0, i64 0");
					} else {
						// if it is a pointer, just load the value
						if (((PointerType)$u.type).getInnerType() instanceof PointerType ||
								((PointerType)$u.type).getInnerType() instanceof ArrayType) {
							tmp += ".ptraddr"; // use .ptraddr to indicate it is a pointer
						}
						$code.add(tmp + " = load " + ((PointerType)$u.type).getInnerType().llvmType() +
								", " + ((PointerType)$u.type).getInnerType().llvmType() + "* " + $u.value.name);
						$type = ((PointerType)$u.type).getInnerType();
					}
					$value = new IRValue(tmp, $type.llvmType());
				}
				break;
			case 6: // &
				if (!($u.type instanceof PointerType) && !($u.type instanceof ArrayType)) {
					error($u.start.getLine(), "The type " + $u.type + " can not be used in unary &");
					$type = new PrimitiveType(Primitive.Error);
				} else {
					// get the address of the variable
					String tmp = newTmp(false) + ".addr";
					$code.add(tmp + " = getelementptr inbounds " +
							$u.type.llvmType() + ", " +
							$u.type.llvmType() + "* " +
							$u.value.name + ", i64 0, i64 0");
					$type = new PointerType($u.type);
					$value = new IRValue(tmp, $type.llvmType());
				}
				break;
		}
	}
	| Sizeof
	(
		su = unaryExpression {
			$code.addAll($su.code);
			if (!($su.type instanceof PrimitiveType) ||
					$su.type.equals(new PrimitiveType(Primitive.Void)) ||
					$su.type.equals(new PrimitiveType(Primitive.Null)) ||
					$su.type.equals(new PrimitiveType(Primitive.Error))) {
				error($su.start.getLine(), "The type " + $su.type + " can not be used in sizeof");
				$type = new PrimitiveType(Primitive.Error);
			} else {
				$type = new PrimitiveType(Primitive.I64);
				$value = new IRValue(Integer.toString(((PrimitiveType)$su.type).alignment()), $type.llvmType());
			}
		}
		| Lparen types Rparen {
			// cast the type to PrimitiveType
			Type t = $types.type;
			if (!(t instanceof PrimitiveType) ||
					t.equals(new PrimitiveType(Primitive.Void)) ||
					t.equals(new PrimitiveType(Primitive.Null)) ||
					t.equals(new PrimitiveType(Primitive.Error))) {
				error($types.start.getLine(), "The type " + t + " can not be used in sizeof");
				$type = new PrimitiveType(Primitive.Error);
			} else {
				$type = new PrimitiveType(Primitive.I64);
				$value = new IRValue(Integer.toString(((PrimitiveType)t).alignment()), $type.llvmType());
			}
		}
	)
	| Lparen t = types Rparen uu = unaryExpression {
			$code.addAll($uu.code);
			$type = $t.type;
			if (!($type instanceof PrimitiveType) ||
					$type.equals(new PrimitiveType(Primitive.Void)) ||
					$type.equals(new PrimitiveType(Primitive.Null)) ||
					$type.equals(new PrimitiveType(Primitive.Error))) {
				error($t.start.getLine(), "The type " + $type + " can not be used in cast");
				$type = new PrimitiveType(Primitive.Error);
			} else {
				// load the value from the variable
				String tmp = newTmp(false) + ".cast";
				$code.add(tmp + " = load " + $uu.type.llvmType() + ", " + $uu.type.llvmType() + "* " + $uu.value.name);
				// do cast
				cast(new IRValue(tmp, $uu.type.llvmType()), $uu.type, $type, $code);
			}
		}
	| p = postfixExpression { $code.addAll($p.code); $type = $p.type; $value = $p.value; }
	;

multiplicativeExpression
	returns[Type type, IRValue value, List<String> code]
	@init {
		String result = null;
		boolean initialize = false;
		int optype = 0;
		$code = new ArrayList<>();
		$type = new PrimitiveType(Primitive.Error);
		$value = null;
	}
	: p1 = unaryExpression {
			$code.addAll($p1.code);
			$type = $p1.type;
			$value = $p1.value;
			result = $value.name;
		}
	(
		(
			op1 = Mul		{ optype = 1; }
			| op2 = Div	{ optype = 2; }
			| op3 = Mod	{ optype = 3; }
		)							{
			if (!initialize) {
				if (!($type instanceof PrimitiveType) ||
						$type.equals(new PrimitiveType(Primitive.Void)) ||
						$type.equals(new PrimitiveType(Primitive.Null)) ||
						$type.equals(new PrimitiveType(Primitive.Error))) {
					error($p1.start.getLine(), "The operater do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				}
				if ($value.name.endsWith(".addr")) {
					// 如果是 pointer slot（endsWith .addr），先 load
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + $value.name);
					result = tmp;
				}
				initialize = true;
			}
		} p2 = unaryExpression {
				$code.addAll($p2.code);
				var op = (optype == 1 ? $op1 : (optype == 2 ? $op2 : $op3));
				if (!$type.equals($p2.type) && !$type.equals(new PrimitiveType(Primitive.Error))) {
					error($p2.start.getLine(), "Type between operator " + op.getText() + " should be the same");
					$type = new PrimitiveType(Primitive.Error);
				} else if (!$type.equals(new PrimitiveType(Primitive.Error))) {
					if ($p2.value.name.endsWith(".addr")) {
						// 如果是 pointer slot（endsWith .addr），先 load
						String tmp = newTmp(false);
						$code.add(tmp + " = load " + $p2.type.llvmType() + ", " + $p2.type.llvmType() + "* " + $p2.value.name);
						$p2.value = new IRValue(tmp, $p2.type.llvmType());
					}
					String tmp = newTmp(false);
					if (optype == 1) {
						if (((PrimitiveType)$type).isInteger())
							$code.add(tmp + " = mul " + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result * value
						else
							$code.add(tmp + " = fmul " + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result * value
					} else if (optype == 2) {
						if (((PrimitiveType)$type).isSigned())
							$code.add(tmp + " = sdiv " + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result / value
						else if (((PrimitiveType)$type).isUnsigned())
							$code.add(tmp + " = udiv " + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result / value
						else
							$code.add(tmp + " = fdiv " + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result / value
					} else {
						if (((PrimitiveType)$type).isSigned())
							$code.add(tmp + " = srem " + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result % value
						else if (((PrimitiveType)$type).isUnsigned())
							$code.add(tmp + " = urem " + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result % value
						else
							$code.add(tmp + " = frem " + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result % value
					}
					result = tmp;
					$type = $p2.type;
					$value = new IRValue(result, $type.llvmType());
				}
			}
	)*
	;

additiveExpression
	returns[Type type, IRValue value, List<String> code]
	@init {
		String result = null; boolean initialized = false; int optype = 0;
		$code = new ArrayList<>(); $type = new PrimitiveType(Primitive.Error); $value = null;
	}
	: p1 = multiplicativeExpression {
			$code.addAll($p1.code);
			$type = $p1.type;
			$value = $p1.value;
			result = $value.name;
		}
	(
		(
			Plus		{ optype = 1; }
			| Minus	{ optype = 2; }
		)					{
			if (!initialized) {
				if (!($type instanceof PrimitiveType) ||
						$type.equals(new PrimitiveType(Primitive.Void)) ||
						$type.equals(new PrimitiveType(Primitive.Null)) ||
						$type.equals(new PrimitiveType(Primitive.Error)) ||
						$type.equals(new PrimitiveType(Primitive.Bool))) {
					error($p1.start.getLine(), "The operater do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				}
				if ($value.name.endsWith(".addr")) {
					// 如果是 pointer slot（endsWith .addr），先 load
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + $value.name);
					result = tmp;
				}
				initialized = true;
			}
		} p2 = multiplicativeExpression {
			$code.addAll($p2.code);
			var op = (optype == 1 ? $Plus : $Minus);
			if (!$type.equals($p2.type) && !$type.equals(new PrimitiveType(Primitive.Error))) {
				error($p2.start.getLine(), "Type between operator " + op.getText() + " should be the same");
				$type = new PrimitiveType(Primitive.Error);
			} else if (!$type.equals(new PrimitiveType(Primitive.Error))) {
				if ($p2.value.name.endsWith(".addr")) {
					// 如果是 pointer slot（endsWith .addr），先 load
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + $p2.type.llvmType() + ", " + $p2.type.llvmType() + "* " + $p2.value.name);
					$p2.value = new IRValue(tmp, $p2.type.llvmType());
				}
				String tmp = newTmp(false);
				if (optype == 1) {
					if (((PrimitiveType)$type).isInteger())
						$code.add(tmp + " = add " + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result + value
					else
						$code.add(tmp + " = fadd " + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result + value
				} else {
					if (((PrimitiveType)$type).isInteger())
						$code.add(tmp + " = sub " + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result - value
					else
						$code.add(tmp + " = fsub " + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result - value
				}
				result = tmp;
				$type = $p2.type;
				$value = new IRValue(result, $type.llvmType());
			}
		}
	)*
	;

shiftExpression
	returns[Type type, IRValue value, List<String> code]
	@init {
		String result = null; boolean initialized = false; int optype = 0;
		$code = new ArrayList<>(); $type = new PrimitiveType(Primitive.Error); $value = null;
	}
	: p1 = additiveExpression {
			$code.addAll($p1.code);
			$type = $p1.type;
			$value = $p1.value;
			result = $value.name;
		}
	(
		(
			Shl		{ optype = 1; }
			| Shr	{ optype = 2; }
		)				{
			var op = (optype == 1 ? $Shl : $Shr);
			if (!initialized) {
				if (!($type instanceof PrimitiveType) ||
						$type.equals(new PrimitiveType(Primitive.Void)) ||
						$type.equals(new PrimitiveType(Primitive.Null)) ||
						$type.equals(new PrimitiveType(Primitive.Error)) ||
						$type.equals(new PrimitiveType(Primitive.F32)) ||
						$type.equals(new PrimitiveType(Primitive.F64))) {
					error($p1.start.getLine(), "The operater do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				}
				if ($value.name.endsWith(".addr")) {
					// 如果是 pointer slot（endsWith .addr），先 load
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + $value.name);
					result = tmp;
				}
				initialized = true;
			}
		} p2 = additiveExpression {
			$code.addAll($p2.code);
			if (!$type.equals($p2.type) && !$type.equals(new PrimitiveType(Primitive.Error))) {
					error($p2.start.getLine(), "Type between operator " + op.getText() + " should be the same");
					$type = new PrimitiveType(Primitive.Error);
			} else if (!$type.equals(new PrimitiveType(Primitive.Error))) {
				if ($p2.value.name.endsWith(".addr")) {
					// 如果是 pointer slot（endsWith .addr），先 load
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + $p2.type.llvmType() + ", " + $p2.type.llvmType() + "* " + $p2.value.name);
					$p2.value = new IRValue(tmp, $p2.type.llvmType());
				}
				String tmp = newTmp(false);
				if (optype == 1) {
					$code.add(tmp + " = shl " + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result << value
				} else {
					if (((PrimitiveType)$type).isSigned()) {
						$code.add(tmp + " = ashr " + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result >> value
					} else {
						$code.add(tmp + " = lshr " + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result >> value
					}
				}
				result = tmp;
				$type = $p2.type;
				$value = new IRValue(result, $type.llvmType());
			}
		}
	)*
	;

relationalExpression
	returns[Type type, IRValue value, List<String> code]
	@init {
		String result = null; boolean initialized = false; int optype = 0;
		$code = new ArrayList<>(); $type = new PrimitiveType(Primitive.Error); $value = null;
	}
	: p1 = shiftExpression {
			$code.addAll($p1.code);
			$type = $p1.type;
			$value = $p1.value;
			result = $value.name;
		}
	(
		(
			Gt		{ optype = 1; }
			| Gte	{ optype = 2; }
			| Lt	{ optype = 3; }
			| Lte	{ optype = 4; }
		)				{
			var op = (optype == 1 ? $Gt : (optype == 2 ? $Gte : (optype == 3 ? $Lt : $Lte)));
			if (!initialized) {
				if (!($type instanceof PrimitiveType) ||
						$type.equals(new PrimitiveType(Primitive.Void)) ||
						$type.equals(new PrimitiveType(Primitive.Null)) ||
						$type.equals(new PrimitiveType(Primitive.Error))) {
					error($p1.start.getLine(), "The operater do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				}
				if ($value.name.endsWith(".addr")) {
					// 如果是 pointer slot（endsWith .addr），先 load
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + $value.name);
					result = tmp;
				}
				initialized = true;
			}
		} p2 = shiftExpression {
			$code.addAll($p2.code);
			if (!$type.equals($p2.type) && !$type.equals(new PrimitiveType(Primitive.Error))) {
				error($p2.start.getLine(), "Type between operator " + op.getText() + " should be the same");
				$type = new PrimitiveType(Primitive.Error);
			} else if (!$type.equals(new PrimitiveType(Primitive.Error))) {
				if ($p2.value.name.endsWith(".addr")) {
					// 如果是 pointer slot（endsWith .addr），先 load
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + $p2.type.llvmType() + ", " + $p2.type.llvmType() + "* " + $p2.value.name);
					$p2.value = new IRValue(tmp, $p2.type.llvmType());
				}
				String tmp = newTmp(false);
				if ($type instanceof PrimitiveType && ((PrimitiveType)$type).isInteger()) {
					if (((PrimitiveType)$type).isSigned())
						$code.add(tmp + " = icmp " + (optype == 1 ? "sgt " : (optype == 2 ? "sge " : (optype == 3 ? "slt " : "sle "))) +
							$type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result op value
					else
						$code.add(tmp + " = icmp " + (optype == 1 ? "ugt " : (optype == 2 ? "uge " : (optype == 3 ? "ult " : "ule "))) +
							$type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result op value
				}
				else
					$code.add(tmp + " = fcmp " + (optype == 1 ? "ugt " : (optype == 2 ? "uge " : (optype == 3 ? "ult " : "ule "))) +
						$type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result op value
				result = tmp;
				$type = new PrimitiveType(Primitive.Bool);
				$value = new IRValue(result, new PrimitiveType(Primitive.Bool).llvmType());
			}
		}
	)*
	;

equalityExpression
	returns[Type type, IRValue value, List<String> code]
	@init {
		String result = null; boolean initialized = false; int optype = 0;
		$code = new ArrayList<>(); $type = new PrimitiveType(Primitive.Error); $value = null;
	}
	: p1 = relationalExpression {
			$code.addAll($p1.code);
			$type = $p1.type;
			$value = $p1.value;
			result = $value.name;
		}
	(
		(
			op1 = Eq		{ optype = 1; }
			| op2 = Neq	{ optype = 2; }
		)							{
			var op = (optype == 1 ? $op1 : $op2);
			if (!initialized) {
				if (!($type instanceof PrimitiveType) ||
						$type.equals(new PrimitiveType(Primitive.Void)) ||
						$type.equals(new PrimitiveType(Primitive.Null)) ||
						$type.equals(new PrimitiveType(Primitive.Error))) {
					error($p1.start.getLine(), "The operater do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				}
				initialized = true;
				if ($value.name.endsWith(".addr")) {
					// 如果是 pointer slot（endsWith .addr），先 load
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + $value.name);
					result = tmp;
				}
			}
		} p2 = relationalExpression {
			$code.addAll($p2.code);
			if (!$type.equals($p2.type)) {
				error($p2.start.getLine(), "Type between operator " + op.getText() + " should be the same");
				$type = new PrimitiveType(Primitive.Error);
			} else if (!$type.equals(new PrimitiveType(Primitive.Error))) {
				if ($p2.value.name.endsWith(".addr")) {
					// 如果是 pointer slot（endsWith .addr），先 load
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + $p2.type.llvmType() + ", " + $p2.type.llvmType() + "* " + $p2.value.name);
					$p2.value = new IRValue(tmp, $p2.type.llvmType());
				}
				String tmp = newTmp(false);
				if ($type instanceof PrimitiveType) {
					if (((PrimitiveType)$type).isInteger())
						$code.add(tmp + " = icmp " + (optype == 1 ? "eq " : "ne ") + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result op value
					else // float
						$code.add(tmp + " = fcmp " + (optype == 1 ? "ueq " : "une ") + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result op value
				}
				result = tmp;
				$type = new PrimitiveType(Primitive.Bool);
				$value = new IRValue(result, new PrimitiveType(Primitive.Bool).llvmType());
			}
		}
	)*
	;

andExpression
	returns[Type type, IRValue value, List<String> code]
	@init {
		String result = null; boolean initialized = false;
		$type = new PrimitiveType(Primitive.Error); $value = null; $code = new ArrayList<>();
	}
	: p1 = equalityExpression {
			$code.addAll($p1.code);
			$type = $p1.type;
			$value = $p1.value;
			result = $value.name;
		}
	(
		op = And {
			if (!initialized) {
				if (!($type instanceof PrimitiveType) ||
							$type.equals(new PrimitiveType(Primitive.Void)) ||
							$type.equals(new PrimitiveType(Primitive.Null)) ||
							$type.equals(new PrimitiveType(Primitive.F32)) ||
							$type.equals(new PrimitiveType(Primitive.F64))) {
					error($p1.start.getLine(), "The operater do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				}
				initialized = true;
				if ($value.name.endsWith(".addr")) {
					// 如果是 pointer slot（endsWith .addr），先 load
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + $value.name);
					result = tmp;
				}
			}
		} p2 = equalityExpression {
			$code.addAll($p2.code);
			if (!$type.equals($p2.type)) {
				error($p2.start.getLine(), "Type between operator " + $op.getText() + " should be the same");
				$type = new PrimitiveType(Primitive.Error);
			} else if (!$type.equals(new PrimitiveType(Primitive.Error))) {
				if ($p2.value.name.endsWith(".addr")) {
					// 如果是 pointer slot（endsWith .addr），先 load
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + $p2.type.llvmType() + ", " + $p2.type.llvmType() + "* " + $p2.value.name);
					$p2.value = new IRValue(tmp, $p2.type.llvmType());
				}
				String tmp = newTmp(false);
				$code.add(tmp + " = and " + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result | value
				result = tmp;
				$value = new IRValue(result, $type.llvmType());
			}
		}
	)*
	;

xorExpression
	returns[Type type, IRValue value, List<String> code]
	@init									{ String result = null; boolean initialized = false; $code = new ArrayList<>(); }
	: p1 = andExpression	{
			$code.addAll($p1.code);
			$type = $p1.type;
			$value = $p1.value;
			result = $value.name;
		}
	(
		op = Xor {
			if (!initialized) {
				if (!($type instanceof PrimitiveType) ||
							$type.equals(new PrimitiveType(Primitive.Void)) ||
							$type.equals(new PrimitiveType(Primitive.Null)) ||
							$type.equals(new PrimitiveType(Primitive.F32)) ||
							$type.equals(new PrimitiveType(Primitive.F64))) {
					error($p1.start.getLine(), "The operater do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				}
				initialized = true;
				if ($value.name.endsWith(".addr")) {
					// 如果是 pointer slot（endsWith .addr），先 load
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + $value.name);
					result = tmp;
				}
			}
		} p2 = andExpression {
			$code.addAll($p2.code);
			if (!$type.equals($p2.type)) {
				error($p2.start.getLine(), "Type between operator " + $op.getText() + " should be the same");
				$type = new PrimitiveType(Primitive.Error);
			} else if (!$type.equals(new PrimitiveType(Primitive.Error))) {
				if ($p2.value.name.endsWith(".addr")) {
					// 如果是 pointer slot（endsWith .addr），先 load
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + $p2.type.llvmType() + ", " + $p2.type.llvmType() + "* " + $p2.value.name);
					$p2.value = new IRValue(tmp, $p2.type.llvmType());
				}
				String tmp = newTmp(false);
				$code.add(tmp + " = xor " + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result | value
				result = tmp;
				$value = new IRValue(result, $type.llvmType());
			}
		}
	)*
	;

orExpression
	returns[Type type, IRValue value, List<String> code]
	@init									{ String result = null; boolean initialized = false; $code = new ArrayList<>(); }
	: p1 = xorExpression	{
			$code.addAll($p1.code);
			$type = $p1.type;
			$value = $p1.value;
			result = $value.name;
		}
	(
		op = Or {
			if (!initialized) {
				if (!($type instanceof PrimitiveType) ||
							$type.equals(new PrimitiveType(Primitive.Void)) ||
							$type.equals(new PrimitiveType(Primitive.Null)) ||
							$type.equals(new PrimitiveType(Primitive.F32)) ||
							$type.equals(new PrimitiveType(Primitive.F64))) {
					error($p1.start.getLine(), "The operater do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				}
				initialized = true;
				if ($value.name.endsWith(".addr")) {
					// 如果是 pointer slot（endsWith .addr），先 load
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + $value.name);
					result = tmp;
				}
			}
		} p2 = xorExpression {
			$code.addAll($p2.code);
			if (!$type.equals($p2.type)) {
				error($p2.start.getLine(), "Type between operator " + $op.getText() + " should be the same");
				$type = new PrimitiveType(Primitive.Error);
			} else if (!$type.equals(new PrimitiveType(Primitive.Error))) {
				if ($p2.value.name.endsWith(".addr")) {
					// 如果是 pointer slot（endsWith .addr），先 load
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + $p2.type.llvmType() + ", " + $p2.type.llvmType() + "* " + $p2.value.name);
					$p2.value = new IRValue(tmp, $p2.type.llvmType());
				}
				String tmp = newTmp(false);
				$code.add(tmp + " = or " + $type.llvmType() + " " + result + ", " + $p2.value.name); // tmp = result | value
				result = tmp;
				$value = new IRValue(result, $type.llvmType());
			}
		}
	)*
	;

logicAndExpression
	returns[Type type, IRValue value, List<String> code]
	@init								{ String result = null; boolean initialized = false; $code = new ArrayList<>(); }
	: p1 = orExpression	{
			$code.addAll($p1.code);
			$type = $p1.type;
			$value = $p1.value;
			result = $value.name;
		}
	(
		op = AndAnd {
			if (!initialized) {
				if (!($type instanceof PrimitiveType) ||
							$type.equals(new PrimitiveType(Primitive.Void)) ||
							$type.equals(new PrimitiveType(Primitive.Null)) ||
							$type.equals(new PrimitiveType(Primitive.F32)) ||
							$type.equals(new PrimitiveType(Primitive.F64))) {
					error($p1.start.getLine(), "The operater do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				} else {
					if ($value.name.endsWith(".addr")) {
						// 如果是 pointer slot（endsWith .addr），先 load
						String tmp = newTmp(false);
						$code.add(tmp + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + $value.name);
						$value = new IRValue(tmp, $type.llvmType());
					}
					if (!$type.equals(new PrimitiveType(Primitive.Bool))) {
						result = newTmp(false);
						$code.add(result + " = icmp ne " + $type.llvmType() + " " + $value.name + ", 0"); // result = (p1 != 0)
						$value = new IRValue(result, new PrimitiveType(Primitive.Bool).llvmType());
						$type = new PrimitiveType(Primitive.Bool);
					}
				}
				initialized = true;
			}
		} p2 = orExpression {
			$code.addAll($p2.code);
			if (!($p2.type instanceof PrimitiveType) ||
					$p2.type.equals(new PrimitiveType(Primitive.Void)) ||
					$p2.type.equals(new PrimitiveType(Primitive.Null)) ||
					$p2.type.equals(new PrimitiveType(Primitive.F32)) ||
					$p2.type.equals(new PrimitiveType(Primitive.F64))) {
				error($p1.start.getLine(), "The operater do not support the type " + $type);
				$type = new PrimitiveType(Primitive.Error);
			} else if (!$type.equals(new PrimitiveType(Primitive.Error)) &&
									!$p2.type.equals(new PrimitiveType(Primitive.Error))) {
				if ($p2.value.name.endsWith(".addr")) {
					// 如果是 pointer slot（endsWith .addr），先 load
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + $p2.type.llvmType() + ", " + $p2.type.llvmType() + "* " + $p2.value.name);
					$p2.value = new IRValue(tmp, $p2.type.llvmType());
				}
				String tmp = newTmp(false);
				if ($p2.type.equals(new PrimitiveType(Primitive.Bool))) {
					$code.add(tmp + " = and i1 " + result + ", " + $p2.value.name); // result = result & p2
				} else {
					String ttmp = newTmp(false);
					$code.add(ttmp + " = icmp ne " + $p2.type.llvmType() + " " + $p2.value.name + ", 0"); // ttmp = (p2 != 0)
					$code.add(tmp + " = and i1 " + result + ", " + ttmp); // result = result & ttmp
				}
				result = tmp;
				$type = new PrimitiveType(Primitive.Bool);
				$value = new IRValue(result, new PrimitiveType(Primitive.Bool).llvmType());
			}
		}
	)*
	;

logicOrExpression
	returns[Type type, IRValue value, List<String> code]
	@init {
		String result = null;
		boolean initialized = false;
		$code = new ArrayList<>();
	}
	: p1 = logicAndExpression {
			$code.addAll($p1.code);
			$type = $p1.type;
			$value = $p1.value;
			result = $value.name;
		}
	(
		op = OrOr {
			if (!initialized) {
				if (!($type instanceof PrimitiveType) ||
							$type.equals(new PrimitiveType(Primitive.Void)) ||
							$type.equals(new PrimitiveType(Primitive.Null)) ||
							$type.equals(new PrimitiveType(Primitive.F32)) ||
							$type.equals(new PrimitiveType(Primitive.F64))) {
					error($p1.start.getLine(), "The operater do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				} else {
					if ($value.name.endsWith(".addr")) {
						// 如果是 pointer slot（endsWith .addr），先 load
						String tmp = newTmp(false);
						$code.add(tmp + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + $value.name);
						$value = new IRValue(tmp, $type.llvmType());
					}
					if (!$type.equals(new PrimitiveType(Primitive.Bool))) { // if not bool, use icmp change it to bool
						result = newTmp(false);
						$code.add(result + " = icmp ne " + $type.llvmType() + " " + $value.name + ", 0"); // result = (p1 != 0)
						$value = new IRValue(result, new PrimitiveType(Primitive.Bool).llvmType());
					}
				}
				initialized = true;
			}
		} p2 = logicAndExpression {
			$code.addAll($p2.code);
			if (!($p2.type instanceof PrimitiveType) ||
					$p2.type.equals(new PrimitiveType(Primitive.Void)) ||
					$p2.type.equals(new PrimitiveType(Primitive.Null)) ||
					$p2.type.equals(new PrimitiveType(Primitive.F32)) ||
					$p2.type.equals(new PrimitiveType(Primitive.F64))) {
				error($p1.start.getLine(), "The operater do not support the type " + $type);
				$type = new PrimitiveType(Primitive.Error);
			} else if (!$type.equals(new PrimitiveType(Primitive.Error)) &&
									!$p2.type.equals(new PrimitiveType(Primitive.Error))) {
				if ($p2.value.name.endsWith(".addr")) {
					// 如果是 pointer slot（endsWith .addr），先 load
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + $p2.type.llvmType() + ", " + $p2.type.llvmType() + "* " + $p2.value.name);
					$p2.value = new IRValue(tmp, $p2.type.llvmType());
				}
				String tmp = newTmp(false);
				if ($p2.type.equals(new PrimitiveType(Primitive.Bool))) {
					$code.add(tmp + " = or i1 " + result + ", " + $p2.value.name); // tmp = result | p2
				} else {
					String ttmp = newTmp(false);
					$code.add(ttmp + " = icmp ne " + $p2.type.llvmType() + " " + $p2.value.name + ", 0"); // ttmp = (p2 != 0)
					$code.add(tmp + " = or i1 " + result + ", " + ttmp); // tmp = result | ttmp
				}
				result = tmp;
				$type = new PrimitiveType(Primitive.Bool);
				$value = new IRValue(result, new PrimitiveType(Primitive.Bool).llvmType());
			}
		}
	)*
	;

conditionalExpression
	returns[Type type, IRValue value, List<String> code]
	@init {
		String trueLabel = null, falseLabel = null, endLabel = null;
		$code = new ArrayList<>();
		$type = new PrimitiveType(Primitive.Error);
		$value = new IRValue("error", "error");
	}
	: lg = logicOrExpression {
		$code.addAll($lg.code);
		Type lgt = $lg.type;
		if (!(lgt.equals(new PrimitiveType(Primitive.I16)) ||
					lgt.equals(new PrimitiveType(Primitive.I32)) ||
					lgt.equals(new PrimitiveType(Primitive.I64)) ||
					lgt.equals(new PrimitiveType(Primitive.U16)) ||
					lgt.equals(new PrimitiveType(Primitive.U32)) ||
					lgt.equals(new PrimitiveType(Primitive.U64)) ||
					lgt.equals(new PrimitiveType(Primitive.Bool)))) {
			error($lg.start.getLine(), "Type of condition should be [integers, bool], not " + lgt);
		} else {
			// generate IR code for conditional expression and return value
			String label = newLabel();
			trueLabel = label + ".true";
			falseLabel = label + ".false";
			endLabel = label + ".end";
			if ($lg.value.name.endsWith(".addr")) {
				// if the value is a pointer, we need to load the value first
				String tmp = newTmp(false);
				$code.add(tmp + " = load " + $lg.type.llvmType() + ", " + $lg.type.llvmType() + "* " + $lg.value.name);
				$lg.value = new IRValue(tmp, $lg.type.llvmType());
			}
			if ($lg.type.equals(new PrimitiveType(Primitive.Bool))) {
				// if bool, use br directly
				$code.add("br i1 " + $lg.value.name + ", label %" + trueLabel + ", label %" + falseLabel);
			} else {
				// if not bool, use icmp to compare
				System.out.println("Conditional expression type: " + $lg.type);
				System.out.println("Conditional expression value: " + $lg.value.name);
				String tmp = newTmp(false);
				$code.add(tmp + " = icmp ne " + $lg.type.llvmType() + " " + $lg.value.name + ", 0");
				$code.add("br i1 " + tmp + ", label %" + trueLabel + ", label %" + falseLabel);
			}
			$code.add(trueLabel + ":");
		}
	} Question exp = expression {
		$code.addAll($exp.code);
		if ($exp.type.llvmType() == null) {
			warning($exp.start.getLine(), "do not support conditional expression type " + $exp.type);
			System.exit(0);
		}
		if ($exp.value.name.endsWith(".addr")) {
			// if the value is a pointer, we need to load the value first
			String tmp = newTmp(false);
			$code.add(tmp + " = load " + $exp.type.llvmType() + ", " + $exp.type.llvmType() + "* " + $exp.value.name);
			$exp.value = new IRValue(tmp, $exp.type.llvmType());
		}
		$code.add("br label %" + endLabel);
		$code.add(falseLabel + ":");
	} Colon op = conditionalExpression {
		$code.addAll($op.code);
		if (!$exp.type.equals($op.type)) {
			error($exp.start.getLine(), "Type of conditional expression mismatch: " + $exp.type + " v.s. " + $op.type);
		}
		if ($op.value.name.endsWith(".addr")) {
			// if the value is a pointer, we need to load the value first
			String tmp = newTmp(false);
			$code.add(tmp + " = load " + $op.type.llvmType() + ", " + $op.type.llvmType() + "* " + $op.value.name);
			$op.value = new IRValue(tmp, $op.type.llvmType());
		}
		$type = $op.type;
		$code.add("br label %" + endLabel);
		$code.add(endLabel + ":");
		String result = newTmp(false) + ".phi";
		$value = new IRValue(result, $type.llvmType());
		$code.add(result + " = phi " + $type.llvmType() + " [" + $exp.value.name + ", %" + trueLabel + "], [" + $op.value.name + ", %" + falseLabel + "]");
	}
	| lg = logicOrExpression { $code.addAll($lg.code); $type = $lg.type; $value = $lg.value; }
	;

assignmentExpression
	returns[Type type, IRValue value, List<String> code]
	@init {
		int optype = 0;
		$code = new ArrayList<>();
		$type = new PrimitiveType(Primitive.Error);
		$value = new IRValue("error", "error"); 
	}
	: p = postfixExpression { $code.addAll($p.code); }
	(
		op1 = Assign				{ optype = 1; }
		| op2 = AssignAdd		{ optype = 2; }
		| op3 = AssignAnd		{ optype = 3; }
		| op4 = AssignDiv		{ optype = 4; }
		| op5 = AssignMod		{ optype = 5; }
		| op6 = AssignMul		{ optype = 6; }
		| op7 = AssignOr		{ optype = 7; }
		| op8 = AssignSL		{ optype = 8; }
		| op9 = AssignSr		{ optype = 9; }
		| op10 = AssignSub	{ optype = 10; }
		| op11 = AssignXor	{ optype = 11; }
	) exp = expression		{
		$code.addAll($exp.code);
		// type checking
		var op = (optype == 1 ? $op1 :
								(optype == 2 ? $op2 : 
								(optype == 3 ? $op3 : 
								(optype == 4 ? $op4 : 
								(optype == 5 ? $op5 : 
								(optype == 6 ? $op6 : 
								(optype == 7 ? $op7 : 
								(optype == 8 ? $op8 : 
								(optype == 9 ? $op9 : 
								(optype == 10 ? $op10 : $op11))))))))));
			if (!$p.type.equals($exp.type) && 
					!$p.type.equals(new PrimitiveType(Primitive.Error)) && 
					!$exp.type.equals(new PrimitiveType(Primitive.Error))) {
					error(op.getLine(), "Type between operator " + op.getText() + " should be the same");
					$type = new PrimitiveType(Primitive.Error);
			}	else {
				$type = $p.type;
			}
			
			// generate IR code for assignment
			if ($type.llvmType() == null) {
				warning($p.start.getLine(), "do not support assignment expression type " + $type);
				System.exit(0);
			}
			String name = $p.value.name;
			if (optype == 1) { // Assign
				if ($exp.value.name.endsWith("addr")) {
					// if the expression is a pointer, we need to load the value first
					String tmp = newTmp(false);
					$code.add(tmp + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + $exp.value.name);
					$exp.value = new IRValue(tmp, $type.llvmType());
				}
				$code.add("store " + $type.llvmType() + " " + $exp.value.name + ", " + $type.llvmType() + "* " + name + ", align " + $type.alignment());
				$value = new IRValue($exp.value.name, $type.llvmType());
			} else if (optype == 2) { // AssignAdd (intgers, floating point)
				if (!($type instanceof PrimitiveType) || (
						!((PrimitiveType)$type).isInteger() &&
						!((PrimitiveType)$type).isFloatingPoint())) {
					error($p.start.getLine(), "The operator do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				} else {
					String tmp1 = newTmp(false);
					$code.add(tmp1 + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + name + ", align " + $type.alignment());
					String tmp2 = newTmp(false);
					if (((PrimitiveType)$type).isFloatingPoint()) {
						$code.add(tmp2 + " = fadd " + $type.llvmType() + " " + tmp1 + ", " + $exp.value.name);
					} else {
						$code.add(tmp2 + " = add " + $type.llvmType() + " " + tmp1 + ", " + $exp.value.name);
					}
					$code.add("store " + $type.llvmType() + " " + tmp2 + ", " + $type.llvmType() + "* " + name + ", align " + $type.alignment());
					$value = new IRValue(tmp2, $type.llvmType());
				}
			} else if (optype == 3) { // AssignAnd
				if (!($type instanceof PrimitiveType) || (
						!((PrimitiveType)$type).isInteger() &&
						!((PrimitiveType)$type).isBool())) {
					error($p.start.getLine(), "The operator do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				} else {
					String tmp1 = newTmp(false);
					$code.add(tmp1 + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + name + ", align " + $type.alignment());
					String tmp2 = newTmp(false);
					$code.add(tmp2 + " = and " + $type.llvmType() + " " + tmp1 + ", " + $exp.value.name);
					$code.add("store " + $type.llvmType() + " " + tmp2 + ", " + $type.llvmType() + "* " + name + ", align " + $type.alignment());
					$value = new IRValue(tmp2, $type.llvmType());
				}
			} else if (optype == 4) { // AssignDiv
				if (!($type instanceof PrimitiveType) || (
						!((PrimitiveType)$type).isInteger() &&
						!((PrimitiveType)$type).isFloatingPoint())) {
					error($p.start.getLine(), "The operator do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				} else {
					String tmp1 = newTmp(false);
					$code.add(tmp1 + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + name + ", align " + $type.alignment());
					String tmp2 = newTmp(false);
					if (((PrimitiveType)$type).isFloatingPoint()) {
						$code.add(tmp2 + " = fdiv " + $type.llvmType() + " " + tmp1 + ", " + $exp.value.name);
					} else if (((PrimitiveType)$type).isSigned()) {
						$code.add(tmp2 + " = sdiv " + $type.llvmType() + " " + tmp1 + ", " + $exp.value.name);
					} else {
						$code.add(tmp2 + " = udiv " + $type.llvmType() + " " + tmp1 + ", " + $exp.value.name);
					}
					$code.add("store " + $type.llvmType() + " " + tmp2 + ", " + $type.llvmType() + "* " + name + ", align " + $type.alignment());
					$value = new IRValue(tmp2, $type.llvmType());
				}
			} else if (optype == 5) { // AssignMod
				if (!($type instanceof PrimitiveType) || 
						!((PrimitiveType)$type).isInteger()) {
					error($p.start.getLine(), "The operator do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				} else {
					String tmp1 = newTmp(false);
					$code.add(tmp1 + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + name + ", align " + $type.alignment());
					String tmp2 = newTmp(false);
					if (((PrimitiveType)$type).isSigned()) {
						$code.add(tmp2 + " = srem " + $type.llvmType() + " " + tmp1 + ", " + $exp.value.name);
					} else {
						$code.add(tmp2 + " = urem " + $type.llvmType() + " " + tmp1 + ", " + $exp.value.name);
					}
					$code.add("store "+$type.llvmType()+" "+tmp2+", "+$type.llvmType()+"* "+name+", align "+$type.alignment());
					$value = new IRValue(tmp2, $type.llvmType());
				}
			} else if (optype == 6) { // AssignMul
				if (!($type instanceof PrimitiveType) || (
						!((PrimitiveType)$type).isInteger() &&
						!((PrimitiveType)$type).isFloatingPoint())) {
					error($p.start.getLine(), "The operator do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				} else {
					String tmp1 = newTmp(false);
					$code.add(tmp1 + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + name + ", align " + $type.alignment());
					String tmp2 = newTmp(false);
					if (((PrimitiveType)$type).isFloatingPoint()) {
						$code.add(tmp2 + " = fmul " + $type.llvmType() + " " + tmp1 + ", " + $exp.value.name);
					} else {
						$code.add(tmp2 + " = mul " + $type.llvmType() + " " + tmp1 + ", " + $exp.value.name);
					}
					$code.add("store " + $type.llvmType() + " " + tmp2 + ", " + $type.llvmType() + "* " + name + ", align " + $type.alignment());
					$value = new IRValue(tmp2, $type.llvmType());
				}
			} else if (optype == 7) { // AssignOr
				if (!($type instanceof PrimitiveType) || (
						!((PrimitiveType)$type).isInteger() &&
						!((PrimitiveType)$type).isBool())) {
					error($p.start.getLine(), "The operator do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				} else {
					String tmp1 = newTmp(false);
					$code.add(tmp1 + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + name + ", align " + $type.alignment());
					String tmp2 = newTmp(false);
					$code.add(tmp2 + " = or " + $type.llvmType() + " " + tmp1 + ", " + $exp.value.name);
					$code.add("store " + $type.llvmType() + " " + tmp2 + ", " + $type.llvmType() + "* " + name + ", align " + $type.alignment());
					$value = new IRValue(tmp2, $type.llvmType());
				}
			} else if (optype == 8) { // AssignSL
				if (!($type instanceof PrimitiveType) ||
						!((PrimitiveType)$type).isInteger()) {
					error($p.start.getLine(), "The operator do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				} else {
					String tmp1 = newTmp(false);
					$code.add(tmp1 + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + name + ", align " + $type.alignment());
					String tmp2 = newTmp(false);
					$code.add(tmp2 + " = shl " + $type.llvmType() + " " + tmp1 + ", " + $exp.value.name);
					$code.add("store " + $type.llvmType() + " " + tmp2 + ", " + $type.llvmType() + "* " + name + ", align " + $type.alignment());
					$value = new IRValue(tmp2, $type.llvmType());
				}
			} else if (optype == 9) { // AssignSr
				if (!($type instanceof PrimitiveType) ||
						!((PrimitiveType)$type).isInteger()) {
					error($p.start.getLine(), "The operator do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				} else {
					String tmp1 = newTmp(false);
					$code.add(tmp1+ " = load"  +" "+$type.llvmType()+", "+$type.llvmType()+"* "+name+", align "+$type.alignment());
					String tmp2 = newTmp(false);
					if (((PrimitiveType)$type).isSigned()) {
						$code.add(tmp2 + " = ashr " + $type.llvmType() + " " + tmp1 + ", " + $exp.value.name);
					} else {
						$code.add(tmp2 + " = lshr " + $type.llvmType() + " " + tmp1 + ", " + $exp.value.name);
					}
					$code.add("store "+$type.llvmType()+" "+tmp2+", "+$type.llvmType()+"* "+name+", align "+$type.alignment());
					$value = new IRValue(tmp2, $type.llvmType());
				}
			} else if (optype == 10) { // AssignSub
				if (!($type instanceof PrimitiveType) || (
						!((PrimitiveType)$type).isInteger() &&
						!((PrimitiveType)$type).isFloatingPoint())) {
					error($p.start.getLine(), "The operator do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				} else {
					String tmp1 = newTmp(false);
					$code.add(tmp1+ " = load"  +" "+$type.llvmType()+", "+$type.llvmType()+"* "+name+", align "+$type.alignment());
					String tmp2 = newTmp(false);
					$code.add(tmp2 + " = sub " + $type.llvmType() + " " + tmp1 + ", " + $exp.value.name);
					$code.add("store " + $type.llvmType() + " " + tmp2 + ", " + $type.llvmType() + "* " + name + ", align " + $type.alignment());
					$value = new IRValue(tmp2, $type.llvmType());
				}
			} else if (optype == 11) { // AssignXor
				if (!($type instanceof PrimitiveType) || (
						!((PrimitiveType)$type).isInteger() &&
						!((PrimitiveType)$type).isBool())) {
					error($p.start.getLine(), "The operator do not support the type " + $type);
					$type = new PrimitiveType(Primitive.Error);
				} else {
					String tmp1 = newTmp(false);
					$code.add(tmp1 + " = load " + $type.llvmType() + ", " + $type.llvmType() + "* " + name + ", align " + $type.alignment());
					String tmp2 = newTmp(false);
					$code.add(tmp2 + " = xor " + $type.llvmType() + " " + tmp1 + ", " + $exp.value.name);
					$code.add("store " + $type.llvmType() + " " + tmp2 + ", " + $type.llvmType() + "* " + name + ", align " + $type.alignment());
					$value = new IRValue(tmp2, $type.llvmType());
				}
			} else {
				error(op.getLine(), "Unknown assignment operator " + op.getText());
				$type = new PrimitiveType(Primitive.Error);
				$value = new IRValue("error", $type.llvmType());
			}
		}
	;

expression
	returns[Type type, IRValue value, List<String> code]
	@init {
		$type = new PrimitiveType(Primitive.Error);
		$value = new IRValue("error", $type.llvmType());
		$code = new ArrayList<>();
	}
	: p = conditionalExpression { $code.addAll($p.code); $type = $p.type; $value = $p.value; }
	;