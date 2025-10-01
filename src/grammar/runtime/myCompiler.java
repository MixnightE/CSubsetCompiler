// Generated from /Users/lo/code/files/編譯器設計/mycompiler/src/grammar/myCompiler.g4 by ANTLR 4.13.1

	package grammar.runtime;
	import java.util.*;
  import java.util.stream.Collectors;
	import type.*;
	import type.PrimitiveType.Primitive;
	import type.SymbolTable.VarInfo;

import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class myCompiler extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		MultilineMacro=1, Macro=2, For=3, While=4, Do=5, Break=6, Continue=7, 
		Return=8, If=9, Elif=10, Else=11, Switch=12, Case=13, Default=14, Goto=15, 
		Const=16, Extern=17, Static=18, Register=19, Auto=20, Volatile=21, Restrict=22, 
		Generic=23, Struct=24, Union=25, Enum=26, Sizeof=27, Typedef=28, I64=29, 
		U64=30, I32=31, U32=32, I16=33, U16=34, F32=35, F64=36, Bool=37, Char=38, 
		Void=39, Null=40, Hash=41, Question=42, Ellipsis=43, Assign=44, AssignAdd=45, 
		AssignSub=46, AssignMul=47, AssignDiv=48, AssignMod=49, AssignSL=50, AssignSr=51, 
		AssignAnd=52, AssignOr=53, AssignXor=54, Dot=55, Arrow=56, Colon=57, Comma=58, 
		Semi=59, PlusPlus=60, MinusMinus=61, Lparen=62, Rparen=63, Lbracket=64, 
		Rbracket=65, Lbrace=66, Rbrace=67, Plus=68, Minus=69, Mul=70, Div=71, 
		Mod=72, And=73, Or=74, Xor=75, Shl=76, Shr=77, Not=78, AndAnd=79, OrOr=80, 
		LogicNot=81, Lt=82, Gt=83, Lte=84, Gte=85, Eq=86, Neq=87, True=88, False=89, 
		Int=90, Float=91, Id=92, String=93, Character=94, Ws=95, Nl=96, Lc=97, 
		Bc=98;
	public static final int
		RULE_program = 0, RULE_translationUnit = 1, RULE_externalDeclaration = 2, 
		RULE_types = 3, RULE_primitiveType = 4, RULE_structType = 5, RULE_unionType = 6, 
		RULE_enumType = 7, RULE_aliasType = 8, RULE_literal = 9, RULE_functionDefinition = 10, 
		RULE_parameterVarList = 11, RULE_functionCall = 12, RULE_argsList = 13, 
		RULE_arg = 14, RULE_declaration = 15, RULE_declaratorList = 16, RULE_declarator = 17, 
		RULE_pointer = 18, RULE_statement = 19, RULE_block = 20, RULE_ifStatement = 21, 
		RULE_switchStatement = 22, RULE_whileStatement = 23, RULE_doWhileStatement = 24, 
		RULE_forStatement = 25, RULE_jumpStatement = 26, RULE_labelStatement = 27, 
		RULE_assignStatement = 28, RULE_functionCallStatement = 29, RULE_declarationStatement = 30, 
		RULE_expressionStatement = 31, RULE_prefixStatement = 32, RULE_postfixStatement = 33, 
		RULE_primaryExpression = 34, RULE_postfixExpression = 35, RULE_postfixSuffix = 36, 
		RULE_unaryExpression = 37, RULE_multiplicativeExpression = 38, RULE_additiveExpression = 39, 
		RULE_shiftExpression = 40, RULE_relationalExpression = 41, RULE_equalityExpression = 42, 
		RULE_andExpression = 43, RULE_xorExpression = 44, RULE_orExpression = 45, 
		RULE_logicAndExpression = 46, RULE_logicOrExpression = 47, RULE_conditionalExpression = 48, 
		RULE_assignmentExpression = 49, RULE_expression = 50;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "translationUnit", "externalDeclaration", "types", "primitiveType", 
			"structType", "unionType", "enumType", "aliasType", "literal", "functionDefinition", 
			"parameterVarList", "functionCall", "argsList", "arg", "declaration", 
			"declaratorList", "declarator", "pointer", "statement", "block", "ifStatement", 
			"switchStatement", "whileStatement", "doWhileStatement", "forStatement", 
			"jumpStatement", "labelStatement", "assignStatement", "functionCallStatement", 
			"declarationStatement", "expressionStatement", "prefixStatement", "postfixStatement", 
			"primaryExpression", "postfixExpression", "postfixSuffix", "unaryExpression", 
			"multiplicativeExpression", "additiveExpression", "shiftExpression", 
			"relationalExpression", "equalityExpression", "andExpression", "xorExpression", 
			"orExpression", "logicAndExpression", "logicOrExpression", "conditionalExpression", 
			"assignmentExpression", "expression"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, "'for'", "'while'", "'do'", "'break'", "'continue'", 
			"'return'", "'if'", "'elif'", "'else'", "'switch'", "'case'", "'default'", 
			"'goto'", "'const'", "'extern'", "'static'", "'register'", "'auto'", 
			"'volatile'", "'restrict'", "'_Generic'", "'struct'", "'union'", "'enum'", 
			"'sizeof'", "'typedef'", null, null, null, null, null, null, null, null, 
			"'bool'", "'char'", "'void'", "'NULL'", "'#'", "'?'", "'...'", "'='", 
			"'+='", "'-='", "'*='", "'/='", "'%='", "'<<='", "'>>='", "'&='", "'|='", 
			"'^='", "'.'", "'->'", "':'", "','", "';'", "'++'", "'--'", "'('", "')'", 
			"'['", "']'", "'{'", "'}'", "'+'", "'-'", "'*'", "'/'", "'%'", "'&'", 
			"'|'", "'^'", "'<<'", "'>>'", "'~'", "'&&'", "'||'", "'!'", "'<'", "'>'", 
			"'<='", "'>='", "'=='", "'!='", "'true'", "'false'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "MultilineMacro", "Macro", "For", "While", "Do", "Break", "Continue", 
			"Return", "If", "Elif", "Else", "Switch", "Case", "Default", "Goto", 
			"Const", "Extern", "Static", "Register", "Auto", "Volatile", "Restrict", 
			"Generic", "Struct", "Union", "Enum", "Sizeof", "Typedef", "I64", "U64", 
			"I32", "U32", "I16", "U16", "F32", "F64", "Bool", "Char", "Void", "Null", 
			"Hash", "Question", "Ellipsis", "Assign", "AssignAdd", "AssignSub", "AssignMul", 
			"AssignDiv", "AssignMod", "AssignSL", "AssignSr", "AssignAnd", "AssignOr", 
			"AssignXor", "Dot", "Arrow", "Colon", "Comma", "Semi", "PlusPlus", "MinusMinus", 
			"Lparen", "Rparen", "Lbracket", "Rbracket", "Lbrace", "Rbrace", "Plus", 
			"Minus", "Mul", "Div", "Mod", "And", "Or", "Xor", "Shl", "Shr", "Not", 
			"AndAnd", "OrOr", "LogicNot", "Lt", "Gt", "Lte", "Gte", "Eq", "Neq", 
			"True", "False", "Int", "Float", "Id", "String", "Character", "Ws", "Nl", 
			"Lc", "Bc"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "myCompiler.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }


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

	public myCompiler(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public List<String> code;
		public TranslationUnitContext translationUnit;
		public TerminalNode EOF() { return getToken(myCompiler.EOF, 0); }
		public TranslationUnitContext translationUnit() {
			return getRuleContext(TranslationUnitContext.class,0);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);

				((ProgramContext)_localctx).code =  new ArrayList<>();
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
				_localctx.code.add("declare dso_local i32 @printf(i8*, ...)");
			
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(105);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1098974756864L) != 0)) {
				{
				setState(102);
				((ProgramContext)_localctx).translationUnit = translationUnit();
				 _localctx.code.addAll(((ProgramContext)_localctx).translationUnit.code); 
				}
			}

			setState(107);
			match(EOF);

					ir.addAll(_localctx.code);
			  
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TranslationUnitContext extends ParserRuleContext {
		public List<String> code;
		public ExternalDeclarationContext externalDeclaration;
		public List<ExternalDeclarationContext> externalDeclaration() {
			return getRuleContexts(ExternalDeclarationContext.class);
		}
		public ExternalDeclarationContext externalDeclaration(int i) {
			return getRuleContext(ExternalDeclarationContext.class,i);
		}
		public TranslationUnitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_translationUnit; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitTranslationUnit(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TranslationUnitContext translationUnit() throws RecognitionException {
		TranslationUnitContext _localctx = new TranslationUnitContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_translationUnit);
		 ((TranslationUnitContext)_localctx).code =  new ArrayList<>(); 
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(113); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(110);
				((TranslationUnitContext)_localctx).externalDeclaration = externalDeclaration();
				 _localctx.code.addAll(((TranslationUnitContext)_localctx).externalDeclaration.code); 
				}
				}
				setState(115); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 1098974756864L) != 0) );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExternalDeclarationContext extends ParserRuleContext {
		public List<String> code;
		public FunctionDefinitionContext functionDefinition;
		public DeclarationContext declaration;
		public FunctionDefinitionContext functionDefinition() {
			return getRuleContext(FunctionDefinitionContext.class,0);
		}
		public DeclarationContext declaration() {
			return getRuleContext(DeclarationContext.class,0);
		}
		public ExternalDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_externalDeclaration; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitExternalDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExternalDeclarationContext externalDeclaration() throws RecognitionException {
		ExternalDeclarationContext _localctx = new ExternalDeclarationContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_externalDeclaration);
		 ((ExternalDeclarationContext)_localctx).code =  new ArrayList<>(); 
		try {
			setState(123);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(117);
				((ExternalDeclarationContext)_localctx).functionDefinition = functionDefinition();
				 _localctx.code.addAll(((ExternalDeclarationContext)_localctx).functionDefinition.code); 
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(120);
				((ExternalDeclarationContext)_localctx).declaration = declaration();
				 _localctx.code.addAll(((ExternalDeclarationContext)_localctx).declaration.code); 
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypesContext extends ParserRuleContext {
		public Type type;
		public PrimitiveTypeContext t;
		public PrimitiveTypeContext primitiveType() {
			return getRuleContext(PrimitiveTypeContext.class,0);
		}
		public TypesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_types; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitTypes(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypesContext types() throws RecognitionException {
		TypesContext _localctx = new TypesContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_types);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(125);
			((TypesContext)_localctx).t = primitiveType();
			 ((TypesContext)_localctx).type =  ((TypesContext)_localctx).t.type; 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrimitiveTypeContext extends ParserRuleContext {
		public Type type;
		public TerminalNode I16() { return getToken(myCompiler.I16, 0); }
		public TerminalNode U16() { return getToken(myCompiler.U16, 0); }
		public TerminalNode I32() { return getToken(myCompiler.I32, 0); }
		public TerminalNode U32() { return getToken(myCompiler.U32, 0); }
		public TerminalNode F32() { return getToken(myCompiler.F32, 0); }
		public TerminalNode I64() { return getToken(myCompiler.I64, 0); }
		public TerminalNode U64() { return getToken(myCompiler.U64, 0); }
		public TerminalNode F64() { return getToken(myCompiler.F64, 0); }
		public TerminalNode Bool() { return getToken(myCompiler.Bool, 0); }
		public TerminalNode Char() { return getToken(myCompiler.Char, 0); }
		public TerminalNode Void() { return getToken(myCompiler.Void, 0); }
		public PrimitiveTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_primitiveType; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitPrimitiveType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrimitiveTypeContext primitiveType() throws RecognitionException {
		PrimitiveTypeContext _localctx = new PrimitiveTypeContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_primitiveType);
		try {
			setState(150);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case I16:
				enterOuterAlt(_localctx, 1);
				{
				setState(128);
				match(I16);
				 ((PrimitiveTypeContext)_localctx).type =  new PrimitiveType(Primitive.I16); 
				}
				break;
			case U16:
				enterOuterAlt(_localctx, 2);
				{
				setState(130);
				match(U16);
				 ((PrimitiveTypeContext)_localctx).type =  new PrimitiveType(Primitive.U16); 
				}
				break;
			case I32:
				enterOuterAlt(_localctx, 3);
				{
				setState(132);
				match(I32);
				 ((PrimitiveTypeContext)_localctx).type =  new PrimitiveType(Primitive.I32); 
				}
				break;
			case U32:
				enterOuterAlt(_localctx, 4);
				{
				setState(134);
				match(U32);
				 ((PrimitiveTypeContext)_localctx).type =  new PrimitiveType(Primitive.U32); 
				}
				break;
			case F32:
				enterOuterAlt(_localctx, 5);
				{
				setState(136);
				match(F32);
				 ((PrimitiveTypeContext)_localctx).type =  new PrimitiveType(Primitive.F32); 
				}
				break;
			case I64:
				enterOuterAlt(_localctx, 6);
				{
				setState(138);
				match(I64);
				 ((PrimitiveTypeContext)_localctx).type =  new PrimitiveType(Primitive.I64); 
				}
				break;
			case U64:
				enterOuterAlt(_localctx, 7);
				{
				setState(140);
				match(U64);
				 ((PrimitiveTypeContext)_localctx).type =  new PrimitiveType(Primitive.U64); 
				}
				break;
			case F64:
				enterOuterAlt(_localctx, 8);
				{
				setState(142);
				match(F64);
				 ((PrimitiveTypeContext)_localctx).type =  new PrimitiveType(Primitive.F64); 
				}
				break;
			case Bool:
				enterOuterAlt(_localctx, 9);
				{
				setState(144);
				match(Bool);
				 ((PrimitiveTypeContext)_localctx).type =  new PrimitiveType(Primitive.Bool); 
				}
				break;
			case Char:
				enterOuterAlt(_localctx, 10);
				{
				setState(146);
				match(Char);
				 ((PrimitiveTypeContext)_localctx).type =  new PrimitiveType(Primitive.Char); 
				}
				break;
			case Void:
				enterOuterAlt(_localctx, 11);
				{
				setState(148);
				match(Void);
				 ((PrimitiveTypeContext)_localctx).type =  new PrimitiveType(Primitive.Void); 
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StructTypeContext extends ParserRuleContext {
		public Type type;
		public Token id;
		public DeclarationContext d;
		public TerminalNode Struct() { return getToken(myCompiler.Struct, 0); }
		public TerminalNode Lbrace() { return getToken(myCompiler.Lbrace, 0); }
		public TerminalNode Rbrace() { return getToken(myCompiler.Rbrace, 0); }
		public TerminalNode Semi() { return getToken(myCompiler.Semi, 0); }
		public TerminalNode Id() { return getToken(myCompiler.Id, 0); }
		public List<DeclarationContext> declaration() {
			return getRuleContexts(DeclarationContext.class);
		}
		public DeclarationContext declaration(int i) {
			return getRuleContext(DeclarationContext.class,i);
		}
		public StructTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_structType; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitStructType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StructTypeContext structType() throws RecognitionException {
		StructTypeContext _localctx = new StructTypeContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_structType);

				Map<String, Type> mem = new HashMap<>();
			
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(152);
			match(Struct);
			setState(153);
			((StructTypeContext)_localctx).id = match(Id);

					if (typeTable.containsKey(((StructTypeContext)_localctx).id.getText()))
						error(((StructTypeContext)_localctx).id.getLine(), "Redefined struct name " + ((StructTypeContext)_localctx).id.getText());
				
			setState(155);
			match(Lbrace);
			setState(157); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(156);
				((StructTypeContext)_localctx).d = declaration();
				}
				}
				setState(159); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 1098974756864L) != 0) );
			setState(161);
			match(Rbrace);
			setState(162);
			match(Semi);

					((StructTypeContext)_localctx).type =  new StructType(((StructTypeContext)_localctx).id.getText(), mem);
					typeTable.put(((StructTypeContext)_localctx).id.getText(), _localctx.type);
				
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UnionTypeContext extends ParserRuleContext {
		public Type type;
		public Token id;
		public DeclarationContext d;
		public TerminalNode Union() { return getToken(myCompiler.Union, 0); }
		public TerminalNode Lbrace() { return getToken(myCompiler.Lbrace, 0); }
		public TerminalNode Rbrace() { return getToken(myCompiler.Rbrace, 0); }
		public TerminalNode Semi() { return getToken(myCompiler.Semi, 0); }
		public TerminalNode Id() { return getToken(myCompiler.Id, 0); }
		public List<DeclarationContext> declaration() {
			return getRuleContexts(DeclarationContext.class);
		}
		public DeclarationContext declaration(int i) {
			return getRuleContext(DeclarationContext.class,i);
		}
		public UnionTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unionType; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitUnionType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UnionTypeContext unionType() throws RecognitionException {
		UnionTypeContext _localctx = new UnionTypeContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_unionType);

				Map<String, Type> mem = new HashMap<>();
			
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(165);
			match(Union);
			setState(166);
			((UnionTypeContext)_localctx).id = match(Id);

					if (typeTable.containsKey(((UnionTypeContext)_localctx).id.getText()))
						error(((UnionTypeContext)_localctx).id.getLine(), "Redefined union name " + ((UnionTypeContext)_localctx).id.getText());
				
			setState(168);
			match(Lbrace);
			setState(170); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(169);
				((UnionTypeContext)_localctx).d = declaration();
				}
				}
				setState(172); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 1098974756864L) != 0) );
			setState(174);
			match(Rbrace);
			setState(175);
			match(Semi);

					((UnionTypeContext)_localctx).type =  new UnionType(((UnionTypeContext)_localctx).id.getText(), mem);
					typeTable.put(((UnionTypeContext)_localctx).id.getText(), _localctx.type);
				
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EnumTypeContext extends ParserRuleContext {
		public Type type;
		public Token name;
		public Token var;
		public Token num;
		public Token varOnly;
		public Token num2;
		public TerminalNode Enum() { return getToken(myCompiler.Enum, 0); }
		public TerminalNode Lbrace() { return getToken(myCompiler.Lbrace, 0); }
		public TerminalNode Rbrace() { return getToken(myCompiler.Rbrace, 0); }
		public TerminalNode Semi() { return getToken(myCompiler.Semi, 0); }
		public List<TerminalNode> Id() { return getTokens(myCompiler.Id); }
		public TerminalNode Id(int i) {
			return getToken(myCompiler.Id, i);
		}
		public List<TerminalNode> Comma() { return getTokens(myCompiler.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(myCompiler.Comma, i);
		}
		public List<TerminalNode> Assign() { return getTokens(myCompiler.Assign); }
		public TerminalNode Assign(int i) {
			return getToken(myCompiler.Assign, i);
		}
		public List<TerminalNode> Int() { return getTokens(myCompiler.Int); }
		public TerminalNode Int(int i) {
			return getToken(myCompiler.Int, i);
		}
		public EnumTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enumType; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitEnumType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnumTypeContext enumType() throws RecognitionException {
		EnumTypeContext _localctx = new EnumTypeContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_enumType);
		 Map<String, Integer> val = new HashMap<>(); int count = 0; 
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(178);
			match(Enum);
			setState(179);
			((EnumTypeContext)_localctx).name = match(Id);

					if (typeTable.containsKey(((EnumTypeContext)_localctx).name.getText()))
						error(((EnumTypeContext)_localctx).name.getLine(), "Redeclared Variable " + ((EnumTypeContext)_localctx).name.getText());
				
			setState(181);
			match(Lbrace);
			setState(192);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(182);
					((EnumTypeContext)_localctx).var = match(Id);
					setState(186);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==Assign) {
						{
						setState(183);
						match(Assign);
						setState(184);
						((EnumTypeContext)_localctx).num = match(Int);
						 count = Integer.parseInt(((EnumTypeContext)_localctx).num.getText()); 
						}
					}

					setState(188);
					match(Comma);

								if (val.containsKey(((EnumTypeContext)_localctx).var.getText()))
									error(((EnumTypeContext)_localctx).var.getLine(), "Redeclared Variable " + ((EnumTypeContext)_localctx).var.getText());
								val.put(((EnumTypeContext)_localctx).var.getText(), count);
								++count;
							
					}
					} 
				}
				setState(194);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
			}
			setState(195);
			((EnumTypeContext)_localctx).varOnly = match(Id);
			setState(199);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Assign) {
				{
				setState(196);
				match(Assign);
				setState(197);
				((EnumTypeContext)_localctx).num2 = match(Int);
				 count = Integer.parseInt(((EnumTypeContext)_localctx).num2.getText()); 
				}
			}

			setState(202);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Comma) {
				{
				setState(201);
				match(Comma);
				}
			}


					if (val.containsKey(((EnumTypeContext)_localctx).varOnly.getText()))
						error(((EnumTypeContext)_localctx).varOnly.getLine(), "Redeclared Variable " + ((EnumTypeContext)_localctx).varOnly.getText());
					val.put(((EnumTypeContext)_localctx).varOnly.getText(), count);
					++count;
				
			setState(205);
			match(Rbrace);
			setState(206);
			match(Semi);
			 ((EnumTypeContext)_localctx).type =  new EnumType(((EnumTypeContext)_localctx).name.getText(), val); 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AliasTypeContext extends ParserRuleContext {
		public Type type;
		public TypesContext t;
		public Token id;
		public TerminalNode Typedef() { return getToken(myCompiler.Typedef, 0); }
		public TerminalNode Semi() { return getToken(myCompiler.Semi, 0); }
		public TypesContext types() {
			return getRuleContext(TypesContext.class,0);
		}
		public TerminalNode Id() { return getToken(myCompiler.Id, 0); }
		public AliasTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_aliasType; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitAliasType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AliasTypeContext aliasType() throws RecognitionException {
		AliasTypeContext _localctx = new AliasTypeContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_aliasType);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(209);
			match(Typedef);
			setState(210);
			((AliasTypeContext)_localctx).t = types();
			setState(211);
			((AliasTypeContext)_localctx).id = match(Id);
			setState(212);
			match(Semi);

						if (typeTable.containsKey(((AliasTypeContext)_localctx).id.getText()))
							error(((AliasTypeContext)_localctx).id.getLine(), "Redefined Type " + ((AliasTypeContext)_localctx).id.getText());
						if (!typeTable.containsValue(((AliasTypeContext)_localctx).t.type))
							error((((AliasTypeContext)_localctx).t!=null?(((AliasTypeContext)_localctx).t.start):null).getLine(), "Unknown type");
						((AliasTypeContext)_localctx).type =  new AliasType(((AliasTypeContext)_localctx).id.getText(), ((AliasTypeContext)_localctx).t.type);
					
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LiteralContext extends ParserRuleContext {
		public Type type;
		public IRValue value;
		public List<String> code;
		public Token i;
		public Token f;
		public Token s;
		public Token c;
		public Token bl;
		public TerminalNode Int() { return getToken(myCompiler.Int, 0); }
		public TerminalNode Float() { return getToken(myCompiler.Float, 0); }
		public TerminalNode String() { return getToken(myCompiler.String, 0); }
		public TerminalNode Character() { return getToken(myCompiler.Character, 0); }
		public TerminalNode Null() { return getToken(myCompiler.Null, 0); }
		public TerminalNode True() { return getToken(myCompiler.True, 0); }
		public TerminalNode False() { return getToken(myCompiler.False, 0); }
		public LiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_literal; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LiteralContext literal() throws RecognitionException {
		LiteralContext _localctx = new LiteralContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_literal);
		 ((LiteralContext)_localctx).code =  new ArrayList<>(); 
		int _la;
		try {
			setState(227);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Int:
				enterOuterAlt(_localctx, 1);
				{
				setState(215);
				((LiteralContext)_localctx).i = match(Int);

							String txt = ((LiteralContext)_localctx).i.getText().toLowerCase(); 
							if (txt.endsWith("ul") || txt.endsWith("lu")) ((LiteralContext)_localctx).type =  new PrimitiveType(Primitive.U64);
							else if (txt.endsWith("u")) ((LiteralContext)_localctx).type =  new PrimitiveType(Primitive.U32);
							else if (txt.endsWith("l")) ((LiteralContext)_localctx).type =  new PrimitiveType(Primitive.I64);
							else ((LiteralContext)_localctx).type =  new PrimitiveType(Primitive.I32);

							// generate IR code for integer literal
							// discard "u" or "l" suffix
							String name = txt.replaceAll("u|l", "");
							((LiteralContext)_localctx).value =  new IRValue(name, _localctx.type.llvmType());
						
				}
				break;
			case Float:
				enterOuterAlt(_localctx, 2);
				{
				setState(217);
				((LiteralContext)_localctx).f = match(Float);

							String txt = ((LiteralContext)_localctx).f.getText().toLowerCase();
							if (txt.endsWith("lf") || txt.endsWith("fl")) ((LiteralContext)_localctx).type =  new PrimitiveType(Primitive.F64);
							if (txt.endsWith("f")) ((LiteralContext)_localctx).type =  new PrimitiveType(Primitive.F32);
							else ((LiteralContext)_localctx).type =  new PrimitiveType(Primitive.F64);

							// generate IR code for float literal
							// discard the "f" or "lf" suffix
							String name = txt.replaceAll("f|lf", "");
							if (_localctx.type.equals(new PrimitiveType(Primitive.F32))) {
								// convert to float literal
								double val = java.lang.Double.parseDouble(name);
								long bits = java.lang.Double.doubleToLongBits((float)val);
								name = "0x" + Long.toHexString(bits).toUpperCase();
							} else if (_localctx.type.equals(new PrimitiveType(Primitive.F64))) {
								// convert to double literal
								double val = java.lang.Double.parseDouble(name);
								name = java.lang.String.format("%.6e", val);
							}
							((LiteralContext)_localctx).value =  new IRValue(name, _localctx.type.llvmType());
						
				}
				break;
			case String:
				enterOuterAlt(_localctx, 3);
				{
				setState(219);
				((LiteralContext)_localctx).s = match(String);

						((LiteralContext)_localctx).type =  new PointerType(new PrimitiveType(Primitive.Char));

						// generate IR code for string literal
						String name = getLiteral(((LiteralContext)_localctx).s.getText());
						// create a local variable point to the string literal
						// e.g. "%t3 = getelementptr inbounds [5 x i8], [5 x i8]* @.str.0, i64 0, i64 0"
						String tmp = newTmp(false) + ".straddr";
						StringLiteral sl = constTable.get(((LiteralContext)_localctx).s.getText());
						_localctx.code.add(tmp + " = getelementptr inbounds [" +
							sl.size + " x i8], [" +
							sl.size + " x i8]* " + name +
							", i64 0, i64 0");
						((LiteralContext)_localctx).value =  new IRValue(tmp, _localctx.type.llvmType());
					
				}
				break;
			case Character:
				enterOuterAlt(_localctx, 4);
				{
				setState(221);
				((LiteralContext)_localctx).c = match(Character);

						((LiteralContext)_localctx).type =  new PrimitiveType(Primitive.Char);

						// generate IR code for character literal
						int charValue = ((LiteralContext)_localctx).c.getText().charAt(1); // skip the single quotes
						if (((LiteralContext)_localctx).c.getText().length() == 4 && ((LiteralContext)_localctx).c.getText().charAt(1) == '\\') {
							// handle escape sequences
							switch (((LiteralContext)_localctx).c.getText().charAt(2)) {
								case 'n': charValue = '\n'; break;
								case 't': charValue = '\t'; break;
								case 'r': charValue = '\r'; break;
								case '0': charValue = '\0'; break;
								case '\\': charValue = '\\'; break;
								case '\'': charValue = '\''; break;
								case '\"': charValue = '\"'; break;
								default: error(((LiteralContext)_localctx).c.getLine(), "Unknown character escape sequence: " + ((LiteralContext)_localctx).c.getText());
							}
						}
						String name = Integer.toString(charValue);
						((LiteralContext)_localctx).value =  new IRValue(name, _localctx.type.llvmType());
					
				}
				break;
			case Null:
				enterOuterAlt(_localctx, 5);
				{
				setState(223);
				match(Null);
				 ((LiteralContext)_localctx).type =  new PrimitiveType(Primitive.Null); 
				}
				break;
			case True:
			case False:
				enterOuterAlt(_localctx, 6);
				{
				setState(225);
				((LiteralContext)_localctx).bl = _input.LT(1);
				_la = _input.LA(1);
				if ( !(_la==True || _la==False) ) {
					((LiteralContext)_localctx).bl = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				 ((LiteralContext)_localctx).type =  new PrimitiveType(Primitive.Bool);
						String name = ((LiteralContext)_localctx).bl.getText().equals("true") ? "1" : "0";
						((LiteralContext)_localctx).value =  new IRValue(name, _localctx.type.llvmType());
					
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionDefinitionContext extends ParserRuleContext {
		public Type type;
		public List<String> code;
		public TypesContext t;
		public Token id;
		public ParameterVarListContext p;
		public BlockContext block;
		public TerminalNode Lparen() { return getToken(myCompiler.Lparen, 0); }
		public TerminalNode Rparen() { return getToken(myCompiler.Rparen, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public TypesContext types() {
			return getRuleContext(TypesContext.class,0);
		}
		public TerminalNode Id() { return getToken(myCompiler.Id, 0); }
		public TerminalNode Comma() { return getToken(myCompiler.Comma, 0); }
		public TerminalNode Ellipsis() { return getToken(myCompiler.Ellipsis, 0); }
		public ParameterVarListContext parameterVarList() {
			return getRuleContext(ParameterVarListContext.class,0);
		}
		public FunctionDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionDefinition; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitFunctionDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionDefinitionContext functionDefinition() throws RecognitionException {
		FunctionDefinitionContext _localctx = new FunctionDefinitionContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_functionDefinition);
		 boolean haslist = false, hasEllipsis = false; ((FunctionDefinitionContext)_localctx).code =  new ArrayList<>(); 
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(229);
			((FunctionDefinitionContext)_localctx).t = types();
			setState(230);
			((FunctionDefinitionContext)_localctx).id = match(Id);
			setState(231);
			match(Lparen);
			setState(235);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1098974756864L) != 0)) {
				{
				setState(232);
				((FunctionDefinitionContext)_localctx).p = parameterVarList();
				 haslist = true; 
				}
			}

			setState(240);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Comma) {
				{
				setState(237);
				match(Comma);
				setState(238);
				match(Ellipsis);
				 hasEllipsis = true; 
				}
			}

			setState(242);
			match(Rparen);

			    var tp = new ArrayList<Type>();
			    var nm = new ArrayList<String>();
					if (haslist) {
						for (Pair<Type, String> pt : ((FunctionDefinitionContext)_localctx).p.list) {
			        // if the type is not exists, report an error
			        if (!typeTable.containsValue(pt.a))
			          error((((FunctionDefinitionContext)_localctx).p!=null?(((FunctionDefinitionContext)_localctx).p.start):null).getLine(), "Unknown type " + pt.a);
			        else
			          tp.add(pt.a); // get the type, for creating FunctionType
						}
			    }

			    // if this function name is already defined, report an error
			    if (!symtab.insert(((FunctionDefinitionContext)_localctx).id.getText(), new FunctionType(((FunctionDefinitionContext)_localctx).t.type, tp, hasEllipsis))) {
			      error(((FunctionDefinitionContext)_localctx).id.getLine(), "Redeclared function " + ((FunctionDefinitionContext)_localctx).id.getText());
					}
					// else, put this function into the symbol table
					else
						symtab.insert(((FunctionDefinitionContext)_localctx).id.getText(), new FunctionType(((FunctionDefinitionContext)_localctx).t.type, tp, hasEllipsis));
					funcRetType = ((FunctionDefinitionContext)_localctx).t.type;
					symtab.enterScope(); // enter a new scope for function definition

					// place the parameters into the symbol table
					if (haslist) {
						for (Pair<Type, String> pt : ((FunctionDefinitionContext)_localctx).p.list) {
							// if the parameter name is already defined, report an error
							if (!symtab.insert(pt.b, pt.a)) // insert it
								error((((FunctionDefinitionContext)_localctx).p!=null?(((FunctionDefinitionContext)_localctx).p.start):null).getLine(), "Redeclared parameter name " + pt.b);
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
			        warning(((FunctionDefinitionContext)_localctx).id.getLine(), "do not support function parameter type " + tp.get(i));
			        System.exit(0);
			      }
			      fmt.append(nm.get(i));
			      if (i < tp.size() - 1) fmt.append(", ");
			    }
			    if (hasEllipsis) {
			      if (fmt.length() > 0) fmt.append(", ");
			      fmt.append("...");
			    }
			    if (((FunctionDefinitionContext)_localctx).t.type.llvmType() != null) {
			      _localctx.code.add("define dso_local " + ((FunctionDefinitionContext)_localctx).t.type.llvmType() + " @" + ((FunctionDefinitionContext)_localctx).id.getText() + "(" + fmt.toString() + ") {");
			    } else {
			      warning(((FunctionDefinitionContext)_localctx).id.getLine(), "do not support function return type " + ((FunctionDefinitionContext)_localctx).t.type);
			      System.exit(0);
			    }
					_localctx.code.add("entry:");
					
			    // generate IR code for function parameters
			    for (int i = 0; i < tp.size(); ++i) {
			      _localctx.code.add(nm.get(i) + ".addr = alloca " + tp.get(i).toString() + ", align " + tp.get(i).alignment());
			      _localctx.code.add("store " + tp.get(i).toString() + " " + nm.get(i) + ", " + tp.get(i).toString() + "* " + nm.get(i) + ".addr, align " + tp.get(i).alignment());
			    }
				
			setState(244);
			((FunctionDefinitionContext)_localctx).block = block();

			    // leave the scope
					_localctx.code.addAll(((FunctionDefinitionContext)_localctx).block.code);
			    symtab.exitScope();
					if (((FunctionType)symtab.findGlobal(((FunctionDefinitionContext)_localctx).id.getText())).getReturnType().equals(new PrimitiveType(Primitive.Void))) {
						_localctx.code.add("ret void");
					}
			    _localctx.code.add("}");
			  
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterVarListContext extends ParserRuleContext {
		public List<Pair<Type, String>> list;
		public TypesContext t1;
		public Token id1;
		public TypesContext t;
		public Token id;
		public List<TypesContext> types() {
			return getRuleContexts(TypesContext.class);
		}
		public TypesContext types(int i) {
			return getRuleContext(TypesContext.class,i);
		}
		public List<TerminalNode> Id() { return getTokens(myCompiler.Id); }
		public TerminalNode Id(int i) {
			return getToken(myCompiler.Id, i);
		}
		public List<TerminalNode> Comma() { return getTokens(myCompiler.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(myCompiler.Comma, i);
		}
		public ParameterVarListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameterVarList; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitParameterVarList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterVarListContext parameterVarList() throws RecognitionException {
		ParameterVarListContext _localctx = new ParameterVarListContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_parameterVarList);
		 ((ParameterVarListContext)_localctx).list =  new ArrayList<>(); 
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(247);
			((ParameterVarListContext)_localctx).t1 = types();
			setState(248);
			((ParameterVarListContext)_localctx).id1 = match(Id);
			 _localctx.list.add(new Pair(((ParameterVarListContext)_localctx).t1.type, ((ParameterVarListContext)_localctx).id1.getText())); 
			setState(257);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,13,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(250);
					match(Comma);
					setState(251);
					((ParameterVarListContext)_localctx).t = types();
					setState(252);
					((ParameterVarListContext)_localctx).id = match(Id);
					 _localctx.list.add(new Pair(((ParameterVarListContext)_localctx).t.type, ((ParameterVarListContext)_localctx).id.getText())); 
					}
					} 
				}
				setState(259);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,13,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionCallContext extends ParserRuleContext {
		public String name;
		public Type type;
		public IRValue value;
		public List<String> code;
		public Token id;
		public ArgsListContext a;
		public TerminalNode Lparen() { return getToken(myCompiler.Lparen, 0); }
		public TerminalNode Rparen() { return getToken(myCompiler.Rparen, 0); }
		public TerminalNode Id() { return getToken(myCompiler.Id, 0); }
		public ArgsListContext argsList() {
			return getRuleContext(ArgsListContext.class,0);
		}
		public FunctionCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionCall; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitFunctionCall(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionCallContext functionCall() throws RecognitionException {
		FunctionCallContext _localctx = new FunctionCallContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_functionCall);

				boolean hasArgs = false;
				List<IRValue> argValues = new ArrayList<>();
				((FunctionCallContext)_localctx).code =  new ArrayList<>(); 
			
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(260);
			((FunctionCallContext)_localctx).id = match(Id);

					var sym = symtab.findGlobal(((FunctionCallContext)_localctx).id.getText());
					if (sym == null)
						error(((FunctionCallContext)_localctx).id.getLine(), "Unknown function name " + ((FunctionCallContext)_localctx).id.getText());
					((FunctionCallContext)_localctx).name =  ((FunctionCallContext)_localctx).id.getText();
					((FunctionCallContext)_localctx).type =  ((FunctionType)sym).getReturnType();
				
			setState(262);
			match(Lparen);
			setState(266);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 8070451631893774336L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 133178407L) != 0)) {
				{
				setState(263);
				((FunctionCallContext)_localctx).a = argsList();

							_localctx.code.addAll(((FunctionCallContext)_localctx).a.code);
							hasArgs = true;
							for (int i = 0; i < ((FunctionCallContext)_localctx).a.list.size(); ++i) {
								Type t = ((FunctionCallContext)_localctx).a.list.get(i);
								IRValue v = ((FunctionCallContext)_localctx).a.values.get(i);
								// 如果是 pointer slot（endsWith .addr），先 load（排除掉 string 之類原本就要丟指標進去的情況）
								if (v.name.endsWith(".addr") /*&& !t.llvmType().endsWith("*")*/) {
									String tmp = newTmp(false);
									_localctx.code.add(tmp + " = load " + v.type + ", " +
												v.type + "* " + v.name + ", align " + 
												t.alignment());
									argValues.add(new IRValue(tmp, v.type));
								} else {
									argValues.add(v);
								}
							}
						
				}
			}

			setState(268);
			match(Rparen);

					if (TRACEON) symtab.dump();
			    // check if the function has the same number of parameters
			    var func = symtab.findGlobal(_localctx.name);
			    if (func instanceof FunctionType) {
			      var ft = (FunctionType)func;
			      if (ft.isVariadic()) {
			        // variadic function, no need to check
			      } else if (hasArgs) {
			        if (ft.getParameters().size() != ((FunctionCallContext)_localctx).a.list.size()) {
			          error(((FunctionCallContext)_localctx).id.getLine(), "Function " + _localctx.name + " expects " +
			            ft.getParameters().size() + " arguments, but got " +
			            ((FunctionCallContext)_localctx).a.list.size());
			        }
			        // check if the types of arguments match
			        for (int i = 0; i < ((FunctionCallContext)_localctx).a.list.size(); ++i) {
			          if (!ft.getParameters().get(i).equals(((FunctionCallContext)_localctx).a.list.get(i))) {
			            error(((FunctionCallContext)_localctx).id.getLine(), "Function " + _localctx.name + " expects argument " +
			              (i + 1) + " to be of type " + ft.getParameters().get(i) +
			              ", but got " + ((FunctionCallContext)_localctx).a.list.get(i));
			          }
			        }
			      } else {
			        if (ft.getParameters().size() > 0) {
			          error(((FunctionCallContext)_localctx).id.getLine(), "Function " + _localctx.name + " expects " +
			            ft.getParameters().size() + " arguments, but got none");
			        }
			      }
			    } else {
			      error(((FunctionCallContext)_localctx).id.getLine(), "Not a function: " + _localctx.name);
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
					if (_localctx.type.equals(new PrimitiveType(Primitive.Void))) {
						_localctx.code.add("call void @" + _localctx.name + "(" + paramList + ")");
						((FunctionCallContext)_localctx).value =  new IRValue("", "void");
					} else {
						String tmp = newTmp(false);
						_localctx.code.add(tmp + " = call " + symtab.findGlobal(_localctx.name).llvmType() + 
									" @" + _localctx.name + "(" + paramList + ")");
						((FunctionCallContext)_localctx).value =  new IRValue(tmp, _localctx.type.llvmType());
					}
			  
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgsListContext extends ParserRuleContext {
		public List<Type> list;
		public List<IRValue> values;
		public List<String> code;
		public ArgContext arg;
		public ArgContext arg2;
		public List<ArgContext> arg() {
			return getRuleContexts(ArgContext.class);
		}
		public ArgContext arg(int i) {
			return getRuleContext(ArgContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(myCompiler.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(myCompiler.Comma, i);
		}
		public ArgsListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argsList; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitArgsList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgsListContext argsList() throws RecognitionException {
		ArgsListContext _localctx = new ArgsListContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_argsList);
		 ((ArgsListContext)_localctx).list =  new ArrayList<>(); ((ArgsListContext)_localctx).values =  new ArrayList<>(); ((ArgsListContext)_localctx).code =  new ArrayList<>(); 
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(271);
			((ArgsListContext)_localctx).arg = arg();
			 _localctx.code.addAll(((ArgsListContext)_localctx).arg.code); _localctx.list.add(((ArgsListContext)_localctx).arg.type); _localctx.values.add(((ArgsListContext)_localctx).arg.value); 
			setState(279);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Comma) {
				{
				{
				setState(273);
				match(Comma);
				setState(274);
				((ArgsListContext)_localctx).arg2 = ((ArgsListContext)_localctx).arg = arg();
				 _localctx.code.addAll(((ArgsListContext)_localctx).arg2.code); _localctx.list.add(((ArgsListContext)_localctx).arg2.type); _localctx.values.add(((ArgsListContext)_localctx).arg2.value); 
				}
				}
				setState(281);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgContext extends ParserRuleContext {
		public Type type;
		public IRValue value;
		public List<String> code;
		public ExpressionContext expression;
		public LiteralContext literal;
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public LiteralContext literal() {
			return getRuleContext(LiteralContext.class,0);
		}
		public ArgContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arg; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitArg(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgContext arg() throws RecognitionException {
		ArgContext _localctx = new ArgContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_arg);
		 ((ArgContext)_localctx).type =  new PrimitiveType(Primitive.Error); ((ArgContext)_localctx).value =  new IRValue("", "error"); ((ArgContext)_localctx).code =  new ArrayList<>(); 
				
		try {
			setState(288);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(282);
				((ArgContext)_localctx).expression = expression();
				 ((ArgContext)_localctx).type =  ((ArgContext)_localctx).expression.type; ((ArgContext)_localctx).value =  ((ArgContext)_localctx).expression.value; _localctx.code.addAll(((ArgContext)_localctx).expression.code); 
						
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(285);
				((ArgContext)_localctx).literal = literal();
				 ((ArgContext)_localctx).type =  ((ArgContext)_localctx).literal.type; ((ArgContext)_localctx).value =  ((ArgContext)_localctx).literal.value; _localctx.code.addAll(((ArgContext)_localctx).literal.code); 
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclarationContext extends ParserRuleContext {
		public List<String> code;
		public TypesContext t;
		public DeclaratorListContext decl;
		public TerminalNode Semi() { return getToken(myCompiler.Semi, 0); }
		public TypesContext types() {
			return getRuleContext(TypesContext.class,0);
		}
		public DeclaratorListContext declaratorList() {
			return getRuleContext(DeclaratorListContext.class,0);
		}
		public DeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaration; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationContext declaration() throws RecognitionException {
		DeclarationContext _localctx = new DeclarationContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_declaration);
		 ((DeclarationContext)_localctx).code =  new ArrayList<>(); 
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(290);
			((DeclarationContext)_localctx).t = types();
			setState(291);
			((DeclarationContext)_localctx).decl = declaratorList(((DeclarationContext)_localctx).t.type);
			setState(292);
			match(Semi);
			 _localctx.code.addAll(((DeclarationContext)_localctx).decl.code); 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclaratorListContext extends ParserRuleContext {
		public Type type;
		public List<String> code;
		public DeclaratorContext d;
		public DeclaratorContext d2;
		public List<DeclaratorContext> declarator() {
			return getRuleContexts(DeclaratorContext.class);
		}
		public DeclaratorContext declarator(int i) {
			return getRuleContext(DeclaratorContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(myCompiler.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(myCompiler.Comma, i);
		}
		public DeclaratorListContext(ParserRuleContext parent, int invokingState) { super(parent, invokingState); }
		public DeclaratorListContext(ParserRuleContext parent, int invokingState, Type type) {
			super(parent, invokingState);
			this.type = type;
		}
		@Override public int getRuleIndex() { return RULE_declaratorList; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitDeclaratorList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaratorListContext declaratorList(Type type) throws RecognitionException {
		DeclaratorListContext _localctx = new DeclaratorListContext(_ctx, getState(), type);
		enterRule(_localctx, 32, RULE_declaratorList);
		 ((DeclaratorListContext)_localctx).code =  new ArrayList<>(); 
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(295);
			((DeclaratorListContext)_localctx).d = declarator(_localctx.type);
			 _localctx.code.addAll(((DeclaratorListContext)_localctx).d.code); 
			setState(303);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Comma) {
				{
				{
				setState(297);
				match(Comma);
				setState(298);
				((DeclaratorListContext)_localctx).d2 = declarator(_localctx.type);
				 _localctx.code.addAll(((DeclaratorListContext)_localctx).d2.code); 
				}
				}
				setState(305);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclaratorContext extends ParserRuleContext {
		public Type baseType;
		public String name;
		public Type type;
		public List<String> code;
		public PointerContext p;
		public Token id;
		public Token size;
		public ExpressionContext e;
		public TerminalNode Id() { return getToken(myCompiler.Id, 0); }
		public List<TerminalNode> Lbracket() { return getTokens(myCompiler.Lbracket); }
		public TerminalNode Lbracket(int i) {
			return getToken(myCompiler.Lbracket, i);
		}
		public List<TerminalNode> Rbracket() { return getTokens(myCompiler.Rbracket); }
		public TerminalNode Rbracket(int i) {
			return getToken(myCompiler.Rbracket, i);
		}
		public TerminalNode Assign() { return getToken(myCompiler.Assign, 0); }
		public PointerContext pointer() {
			return getRuleContext(PointerContext.class,0);
		}
		public List<TerminalNode> Int() { return getTokens(myCompiler.Int); }
		public TerminalNode Int(int i) {
			return getToken(myCompiler.Int, i);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public DeclaratorContext(ParserRuleContext parent, int invokingState) { super(parent, invokingState); }
		public DeclaratorContext(ParserRuleContext parent, int invokingState, Type baseType) {
			super(parent, invokingState);
			this.baseType = baseType;
		}
		@Override public int getRuleIndex() { return RULE_declarator; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitDeclarator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaratorContext declarator(Type baseType) throws RecognitionException {
		DeclaratorContext _localctx = new DeclaratorContext(_ctx, getState(), baseType);
		enterRule(_localctx, 34, RULE_declarator);
		 ((DeclaratorContext)_localctx).type =  _localctx.baseType; ((DeclaratorContext)_localctx).code =  new ArrayList<>(); 
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(309);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Mul) {
				{
				setState(306);
				((DeclaratorContext)_localctx).p = pointer(_localctx.type);
				 ((DeclaratorContext)_localctx).type =  ((DeclaratorContext)_localctx).p.type; 
				}
			}

			setState(311);
			((DeclaratorContext)_localctx).id = match(Id);

					((DeclaratorContext)_localctx).name =  ((DeclaratorContext)_localctx).id.getText();
				
			setState(319);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Lbracket) {
				{
				{
				setState(313);
				match(Lbracket);
				setState(314);
				((DeclaratorContext)_localctx).size = match(Int);
				setState(315);
				match(Rbracket);

							((DeclaratorContext)_localctx).type =  new ArrayType(_localctx.type, Integer.parseInt(((DeclaratorContext)_localctx).size.getText()));
						
				}
				}
				setState(321);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}

					// check if the variable is already declared
					if (!symtab.insert(_localctx.name, _localctx.type))
						error(((DeclaratorContext)_localctx).id.getLine(), "Redeclared variable " + _localctx.name);

					// gen the IR code for variable declaration
					if (_localctx.type.llvmType() != null) {
						VarInfo info = symtab.getInfo(_localctx.name);
						if (info.name.startsWith("@")) {
							// global variable
							_localctx.code.add(info.name + ".addr = global " + _localctx.type.llvmType() + " zeroinitializer, align " + _localctx.type.alignment());
						} else if (info.name.startsWith("%")) {
							// local variable
							_localctx.code.add(info.name + ".addr = alloca " + _localctx.type.llvmType() + ", align " + _localctx.type.alignment());
						}
					} else {
						warning(((DeclaratorContext)_localctx).id.getLine(), "do not support variable type " + _localctx.type);
						System.exit(0);
					}
				
			setState(327);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Assign) {
				{
				setState(323);
				match(Assign);
				setState(324);
				((DeclaratorContext)_localctx).e = expression();

							_localctx.code.addAll(((DeclaratorContext)_localctx).e.code);
							// check if the type of the expression matches the type of the variable
							if (!_localctx.type.equals(((DeclaratorContext)_localctx).e.type)) {
								error((((DeclaratorContext)_localctx).e!=null?(((DeclaratorContext)_localctx).e.start):null).getLine(), "Type mismatch: expected " + _localctx.type + ", but got " + ((DeclaratorContext)_localctx).e.type);
							} else {
								// generate IR code for variable initialization
								String name = symtab.getInfo(_localctx.name).name;
								if (((DeclaratorContext)_localctx).e.value.name.endsWith(".addr")) {
									// if the expression is a pointer, we need to load it first
									String tmp = newTmp(false);
									_localctx.code.add(tmp + " = load " + ((DeclaratorContext)_localctx).e.type.llvmType() + ", " + ((DeclaratorContext)_localctx).e.type.llvmType() + "* " + ((DeclaratorContext)_localctx).e.value.name + ", align " + _localctx.type.alignment());
									_localctx.code.add("store " + _localctx.type.llvmType() + " " + tmp + ", " + _localctx.type.llvmType() + "* " + name + ".addr, align " + _localctx.type.alignment());
								} else
									_localctx.code.add("store " + _localctx.type.llvmType() + " " + ((DeclaratorContext)_localctx).e.value.name + ", " + _localctx.type.llvmType() + "* " + name + ".addr, align " + _localctx.type.alignment());
							}
						
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PointerContext extends ParserRuleContext {
		public Type baseType;
		public Type type;
		public List<TerminalNode> Mul() { return getTokens(myCompiler.Mul); }
		public TerminalNode Mul(int i) {
			return getToken(myCompiler.Mul, i);
		}
		public PointerContext(ParserRuleContext parent, int invokingState) { super(parent, invokingState); }
		public PointerContext(ParserRuleContext parent, int invokingState, Type baseType) {
			super(parent, invokingState);
			this.baseType = baseType;
		}
		@Override public int getRuleIndex() { return RULE_pointer; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitPointer(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PointerContext pointer(Type baseType) throws RecognitionException {
		PointerContext _localctx = new PointerContext(_ctx, getState(), baseType);
		enterRule(_localctx, 36, RULE_pointer);
		 ((PointerContext)_localctx).type =  _localctx.baseType; 
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(331); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(329);
				match(Mul);
				 ((PointerContext)_localctx).type =  new PointerType(_localctx.type); 
				}
				}
				setState(333); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==Mul );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public List<String> code;
		public IfStatementContext ifStatement;
		public SwitchStatementContext switchStatement;
		public WhileStatementContext whileStatement;
		public DoWhileStatementContext doWhileStatement;
		public ForStatementContext forStatement;
		public JumpStatementContext jumpStatement;
		public LabelStatementContext labelStatement;
		public AssignStatementContext assignStatement;
		public FunctionCallStatementContext functionCallStatement;
		public DeclarationStatementContext declarationStatement;
		public PrefixStatementContext prefixStatement;
		public PostfixStatementContext postfixStatement;
		public ExpressionStatementContext expressionStatement;
		public BlockContext block;
		public IfStatementContext ifStatement() {
			return getRuleContext(IfStatementContext.class,0);
		}
		public SwitchStatementContext switchStatement() {
			return getRuleContext(SwitchStatementContext.class,0);
		}
		public WhileStatementContext whileStatement() {
			return getRuleContext(WhileStatementContext.class,0);
		}
		public DoWhileStatementContext doWhileStatement() {
			return getRuleContext(DoWhileStatementContext.class,0);
		}
		public ForStatementContext forStatement() {
			return getRuleContext(ForStatementContext.class,0);
		}
		public JumpStatementContext jumpStatement() {
			return getRuleContext(JumpStatementContext.class,0);
		}
		public LabelStatementContext labelStatement() {
			return getRuleContext(LabelStatementContext.class,0);
		}
		public AssignStatementContext assignStatement() {
			return getRuleContext(AssignStatementContext.class,0);
		}
		public FunctionCallStatementContext functionCallStatement() {
			return getRuleContext(FunctionCallStatementContext.class,0);
		}
		public DeclarationStatementContext declarationStatement() {
			return getRuleContext(DeclarationStatementContext.class,0);
		}
		public PrefixStatementContext prefixStatement() {
			return getRuleContext(PrefixStatementContext.class,0);
		}
		public TerminalNode Semi() { return getToken(myCompiler.Semi, 0); }
		public PostfixStatementContext postfixStatement() {
			return getRuleContext(PostfixStatementContext.class,0);
		}
		public ExpressionStatementContext expressionStatement() {
			return getRuleContext(ExpressionStatementContext.class,0);
		}
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_statement);
		 ((StatementContext)_localctx).code =  new ArrayList<>(); 
		try {
			setState(379);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,22,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(335);
				((StatementContext)_localctx).ifStatement = ifStatement();
				 _localctx.code.addAll(((StatementContext)_localctx).ifStatement.code); 
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(338);
				((StatementContext)_localctx).switchStatement = switchStatement();
				 _localctx.code.addAll(((StatementContext)_localctx).switchStatement.code); 
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(341);
				((StatementContext)_localctx).whileStatement = whileStatement();
				 _localctx.code.addAll(((StatementContext)_localctx).whileStatement.code); 
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(344);
				((StatementContext)_localctx).doWhileStatement = doWhileStatement();
				 _localctx.code.addAll(((StatementContext)_localctx).doWhileStatement.code); 
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(347);
				((StatementContext)_localctx).forStatement = forStatement();
				 _localctx.code.addAll(((StatementContext)_localctx).forStatement.code); 
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(350);
				((StatementContext)_localctx).jumpStatement = jumpStatement();
				 _localctx.code.addAll(((StatementContext)_localctx).jumpStatement.code); 
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(353);
				((StatementContext)_localctx).labelStatement = labelStatement();
				 _localctx.code.addAll(((StatementContext)_localctx).labelStatement.code); 
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(356);
				((StatementContext)_localctx).assignStatement = assignStatement();
				 _localctx.code.addAll(((StatementContext)_localctx).assignStatement.code); 
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(359);
				((StatementContext)_localctx).functionCallStatement = functionCallStatement();
				 _localctx.code.addAll(((StatementContext)_localctx).functionCallStatement.code); 
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(362);
				((StatementContext)_localctx).declarationStatement = declarationStatement();
				 _localctx.code.addAll(((StatementContext)_localctx).declarationStatement.code); 
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(365);
				((StatementContext)_localctx).prefixStatement = prefixStatement();
				setState(366);
				match(Semi);
				 _localctx.code.addAll(((StatementContext)_localctx).prefixStatement.code); 
				}
				break;
			case 12:
				enterOuterAlt(_localctx, 12);
				{
				setState(369);
				((StatementContext)_localctx).postfixStatement = postfixStatement();
				setState(370);
				match(Semi);
				 _localctx.code.addAll(((StatementContext)_localctx).postfixStatement.code); 
				}
				break;
			case 13:
				enterOuterAlt(_localctx, 13);
				{
				setState(373);
				((StatementContext)_localctx).expressionStatement = expressionStatement();
				 _localctx.code.addAll(((StatementContext)_localctx).expressionStatement.code); 
				}
				break;
			case 14:
				enterOuterAlt(_localctx, 14);
				{
				setState(376);
				((StatementContext)_localctx).block = block();
				 _localctx.code.addAll(((StatementContext)_localctx).block.code); 
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlockContext extends ParserRuleContext {
		public List<String> code;
		public DeclarationContext declaration;
		public StatementContext statement;
		public TerminalNode Lbrace() { return getToken(myCompiler.Lbrace, 0); }
		public TerminalNode Rbrace() { return getToken(myCompiler.Rbrace, 0); }
		public List<DeclarationContext> declaration() {
			return getRuleContexts(DeclarationContext.class);
		}
		public DeclarationContext declaration(int i) {
			return getRuleContext(DeclarationContext.class,i);
		}
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_block);
		 ((BlockContext)_localctx).code =  new ArrayList<>(); 
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(381);
			match(Lbrace);
			 symtab.enterScope(); 
			setState(391);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 8646913483172017144L) != 0) || ((((_la - 66)) & ~0x3f) == 0 && ((1L << (_la - 66)) & 532713629L) != 0)) {
				{
				setState(389);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,23,_ctx) ) {
				case 1:
					{
					setState(383);
					((BlockContext)_localctx).declaration = declaration();
					 _localctx.code.addAll(((BlockContext)_localctx).declaration.code); 
					}
					break;
				case 2:
					{
					setState(386);
					((BlockContext)_localctx).statement = statement();
					 _localctx.code.addAll(((BlockContext)_localctx).statement.code); 
					}
					break;
				}
				}
				setState(393);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(394);
			match(Rbrace);
			 symtab.exitScope(); 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfStatementContext extends ParserRuleContext {
		public List<String> code;
		public ExpressionContext con;
		public StatementContext st;
		public StatementContext ow;
		public TerminalNode If() { return getToken(myCompiler.If, 0); }
		public TerminalNode Lparen() { return getToken(myCompiler.Lparen, 0); }
		public TerminalNode Rparen() { return getToken(myCompiler.Rparen, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public TerminalNode Else() { return getToken(myCompiler.Else, 0); }
		public IfStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStatement; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitIfStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfStatementContext ifStatement() throws RecognitionException {
		IfStatementContext _localctx = new IfStatementContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_ifStatement);

				String thenLabel = null, elseLabel = null, endLabel = null;
				((IfStatementContext)_localctx).code =  new ArrayList<>();
			
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(397);
			match(If);
			setState(398);
			match(Lparen);
			setState(399);
			((IfStatementContext)_localctx).con = expression();

					_localctx.code.addAll(((IfStatementContext)_localctx).con.code);
					if (!((IfStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.I16)) &&
							!((IfStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.U16)) &&
							!((IfStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.I32)) &&
							!((IfStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.U32)) &&
							!((IfStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.I64)) &&
							!((IfStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.U64)) &&
							!((IfStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.Bool)))
						error((((IfStatementContext)_localctx).con!=null?(((IfStatementContext)_localctx).con.start):null).getLine(), "Expression type can not convert to bool");
					else {
						// generate IR code for if condition
						String tmp = newTmp(false);
						if (((IfStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.Bool))) {
							// if the condition is a boolean, we can use it directly
							tmp = ((IfStatementContext)_localctx).con.value.name;
						} else {
							// otherwise, we need to compare it with 0
							tmp = newTmp(false);
							_localctx.code.add(tmp + " = icmp ne " + ((IfStatementContext)_localctx).con.type.llvmType() + " " + ((IfStatementContext)_localctx).con.value.name + ", 0");
						}
						String label = newLabel();
						thenLabel = label + ".then";
						elseLabel = label + ".else";
						endLabel = label + ".end";
						_localctx.code.add("br i1 " + tmp + ", label %" + thenLabel + ", label %" + elseLabel);
						_localctx.code.add(thenLabel + ":");
					}
				
			setState(401);
			match(Rparen);
			setState(402);
			((IfStatementContext)_localctx).st = statement();

					_localctx.code.addAll(((IfStatementContext)_localctx).st.code);
					_localctx.code.add("br label %" + endLabel);
					_localctx.code.add(elseLabel + ":");
				
			setState(408);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,25,_ctx) ) {
			case 1:
				{
				setState(404);
				match(Else);
				setState(405);
				((IfStatementContext)_localctx).ow = statement();
				 _localctx.code.addAll(((IfStatementContext)_localctx).ow.code); 
				}
				break;
			}

					_localctx.code.add("br label %" + endLabel);
					_localctx.code.add(endLabel + ":");
				
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SwitchStatementContext extends ParserRuleContext {
		public List<String> code;
		public ExpressionContext con;
		public StatementContext statement;
		public TerminalNode Switch() { return getToken(myCompiler.Switch, 0); }
		public TerminalNode Lparen() { return getToken(myCompiler.Lparen, 0); }
		public TerminalNode Rparen() { return getToken(myCompiler.Rparen, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public SwitchStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_switchStatement; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitSwitchStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SwitchStatementContext switchStatement() throws RecognitionException {
		SwitchStatementContext _localctx = new SwitchStatementContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_switchStatement);

				String startLabel = null, endLabel = null;
				((SwitchStatementContext)_localctx).code =  new ArrayList<>();
			
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(412);
			match(Switch);
			setState(413);
			match(Lparen);
			setState(414);
			((SwitchStatementContext)_localctx).con = expression();

					_localctx.code.addAll(((SwitchStatementContext)_localctx).con.code);
					if (!((SwitchStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.I16)) &&
							!((SwitchStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.U16)) &&
							!((SwitchStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.I32)) &&
							!((SwitchStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.U32)) &&
							!((SwitchStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.I64)) &&
							!((SwitchStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.U64)) &&
							!((SwitchStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.Bool)) &&
							!((SwitchStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.Char)))
						error((((SwitchStatementContext)_localctx).con!=null?(((SwitchStatementContext)_localctx).con.start):null).getLine(), "Expression type can not convert to bool");
					
			setState(416);
			match(Rparen);
			setState(417);
			((SwitchStatementContext)_localctx).statement = statement();

						_localctx.code.addAll(((SwitchStatementContext)_localctx).statement.code);
					
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WhileStatementContext extends ParserRuleContext {
		public List<String> code;
		public ExpressionContext con;
		public StatementContext statement;
		public TerminalNode While() { return getToken(myCompiler.While, 0); }
		public TerminalNode Lparen() { return getToken(myCompiler.Lparen, 0); }
		public TerminalNode Rparen() { return getToken(myCompiler.Rparen, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public WhileStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whileStatement; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitWhileStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WhileStatementContext whileStatement() throws RecognitionException {
		WhileStatementContext _localctx = new WhileStatementContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_whileStatement);
		 String startLabel = null, loopLabel = null, exitLabel = null; ((WhileStatementContext)_localctx).code =  new ArrayList<>(); 
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(420);
			match(While);

					String label = newLabel();
					startLabel = label + ".start";
					loopLabel = label + ".loop";
					exitLabel = label + ".exit";
					// push the loop label to the stack
					loopLabels.push(new LoopLabel(/* break->goto`exit` */exitLabel, /* continue->goto`start` */startLabel));
					_localctx.code.add("br label %" + startLabel);
					_localctx.code.add(startLabel + ":");
				
			setState(422);
			match(Lparen);
			setState(423);
			((WhileStatementContext)_localctx).con = expression();

					_localctx.code.addAll(((WhileStatementContext)_localctx).con.code);
					if (!((WhileStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.I16)) &&
							!((WhileStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.U16)) &&
							!((WhileStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.I32)) &&
							!((WhileStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.U32)) &&
							!((WhileStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.I64)) &&
							!((WhileStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.U64)) &&
							!((WhileStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.Bool)))
						error((((WhileStatementContext)_localctx).con!=null?(((WhileStatementContext)_localctx).con.start):null).getLine(), "Expression type can not convert to bool");
					else {
						// generate IR code for while condition
						String tmp = newTmp(false);
						if (((WhileStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.Bool))) {
							// if the condition is a boolean, we can use it directly
							tmp = ((WhileStatementContext)_localctx).con.value.name;
						} else {
							// otherwise, we need to compare it with 0
							if (((WhileStatementContext)_localctx).con.value.name.endsWith(".addr")) {
								// if the condition is a pointer, we need to load it first
								String tmp2 = newTmp(false);
								_localctx.code.add(tmp2 + " = load " + ((WhileStatementContext)_localctx).con.type.llvmType() + ", " +
											((WhileStatementContext)_localctx).con.type.llvmType() + "* " + ((WhileStatementContext)_localctx).con.value.name + ", align " +
											((WhileStatementContext)_localctx).con.type.alignment());
								((WhileStatementContext)_localctx).con.value = new IRValue(tmp2, ((WhileStatementContext)_localctx).con.type.llvmType());
							}
							tmp = newTmp(false);
							_localctx.code.add(tmp + " = icmp ne " + ((WhileStatementContext)_localctx).con.type.llvmType() + " " + ((WhileStatementContext)_localctx).con.value.name + ", 0");
						}
						_localctx.code.add("br i1 " + tmp + ", label %" + loopLabel + ", label %" + exitLabel);
						_localctx.code.add(loopLabel + ":");
					}
					
			setState(425);
			match(Rparen);
			setState(426);
			((WhileStatementContext)_localctx).statement = statement();

						_localctx.code.addAll(((WhileStatementContext)_localctx).statement.code);
						_localctx.code.add("br label %" + startLabel);
						_localctx.code.add(exitLabel + ":");
						// pop the loop label from the stack
						if (!loopLabels.isEmpty()) {
							LoopLabel ll = loopLabels.pop();
							if (!ll.breakLabel.equals(exitLabel) || !ll.continueLabel.equals(startLabel)) {
								error((((WhileStatementContext)_localctx).statement!=null?(((WhileStatementContext)_localctx).statement.start):null).getLine(), "Loop label mismatch");
							}
						} else {
							error((((WhileStatementContext)_localctx).statement!=null?(((WhileStatementContext)_localctx).statement.start):null).getLine(), "No loop label found");
						}
					
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DoWhileStatementContext extends ParserRuleContext {
		public List<String> code;
		public StatementContext statement;
		public ExpressionContext con;
		public TerminalNode Do() { return getToken(myCompiler.Do, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public TerminalNode While() { return getToken(myCompiler.While, 0); }
		public TerminalNode Lparen() { return getToken(myCompiler.Lparen, 0); }
		public TerminalNode Rparen() { return getToken(myCompiler.Rparen, 0); }
		public TerminalNode Semi() { return getToken(myCompiler.Semi, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public DoWhileStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_doWhileStatement; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitDoWhileStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DoWhileStatementContext doWhileStatement() throws RecognitionException {
		DoWhileStatementContext _localctx = new DoWhileStatementContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_doWhileStatement);

				String startLabel = null, loopLabel = null, exitLabel = null;
				((DoWhileStatementContext)_localctx).code =  new ArrayList<>();
			
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(429);
			match(Do);

					String label = newLabel();
					startLabel = label + ".start";
					loopLabel = label + ".loop";
					exitLabel = label + ".exit";
					_localctx.code.add("br label %" + loopLabel);
					_localctx.code.add(loopLabel + ":");
					// push the loop label to the stack
					loopLabels.push(new LoopLabel(/* break->goto`exit` */exitLabel, /* continue->goto`start` */startLabel));
				
			setState(431);
			((DoWhileStatementContext)_localctx).statement = statement();

					_localctx.code.addAll(((DoWhileStatementContext)_localctx).statement.code);
					// generate IR code for do-while loop
					// the condition is checked at the end of the loop
					_localctx.code.add("br label %" + startLabel);
					_localctx.code.add(startLabel + ":");
				
			setState(433);
			match(While);
			setState(434);
			match(Lparen);
			setState(435);
			((DoWhileStatementContext)_localctx).con = expression();

					_localctx.code.addAll(((DoWhileStatementContext)_localctx).con.code);
					if (!((DoWhileStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.I16)) &&
							!((DoWhileStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.U16)) &&
							!((DoWhileStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.I32)) &&
							!((DoWhileStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.U32)) &&
							!((DoWhileStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.I64)) &&
							!((DoWhileStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.U64)) &&
							!((DoWhileStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.Bool)))
						error((((DoWhileStatementContext)_localctx).con!=null?(((DoWhileStatementContext)_localctx).con.start):null).getLine(), "Expression type can not convert to bool");
					else {
						// generate IR code for do-while condition
						String tmp = newTmp(false);
						if (((DoWhileStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.Bool))) {
							// if the condition is a boolean, we can use it directly
							tmp = ((DoWhileStatementContext)_localctx).con.value.name;
						} else {
							// otherwise, we need to compare it with 0
							if (((DoWhileStatementContext)_localctx).con.value.name.endsWith(".addr")) {
								// if the condition is a pointer, we need to load it first
								String tmp2 = newTmp(false);
								_localctx.code.add(tmp2 + " = load " + ((DoWhileStatementContext)_localctx).con.type.llvmType() + ", " +
											((DoWhileStatementContext)_localctx).con.type.llvmType() + "* " + ((DoWhileStatementContext)_localctx).con.value.name + ", align " +
											((DoWhileStatementContext)_localctx).con.type.alignment());
								((DoWhileStatementContext)_localctx).con.value = new IRValue(tmp2, ((DoWhileStatementContext)_localctx).con.type.llvmType());
							}
							tmp = newTmp(false);
							_localctx.code.add(tmp + " = icmp ne " + ((DoWhileStatementContext)_localctx).con.type.llvmType() + " " + ((DoWhileStatementContext)_localctx).con.value.name + ", 0");
						}
						String endLabel = newLabel() + ".end";
						_localctx.code.add("br i1 " + tmp + ", label %" + loopLabel + ", label %" + endLabel);
						_localctx.code.add(endLabel + ":");
						// pop the loop label from the stack
						if (!loopLabels.isEmpty()) {
							LoopLabel ll = loopLabels.pop();
							if (!ll.breakLabel.equals(exitLabel) || !ll.continueLabel.equals(startLabel)) {
								error((((DoWhileStatementContext)_localctx).con!=null?(((DoWhileStatementContext)_localctx).con.start):null).getLine(), "Loop label mismatch");
							}
						} else {
							error((((DoWhileStatementContext)_localctx).con!=null?(((DoWhileStatementContext)_localctx).con.start):null).getLine(), "No loop label found");
						}
					}
					
			setState(437);
			match(Rparen);
			setState(438);
			match(Semi);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForStatementContext extends ParserRuleContext {
		public List<String> code;
		public AssignmentExpressionContext assignmentExpression;
		public DeclarationContext declaration;
		public ExpressionContext con;
		public PrefixStatementContext prefixStatement;
		public PostfixStatementContext postfixStatement;
		public StatementContext statement;
		public TerminalNode For() { return getToken(myCompiler.For, 0); }
		public TerminalNode Lparen() { return getToken(myCompiler.Lparen, 0); }
		public List<TerminalNode> Semi() { return getTokens(myCompiler.Semi); }
		public TerminalNode Semi(int i) {
			return getToken(myCompiler.Semi, i);
		}
		public TerminalNode Rparen() { return getToken(myCompiler.Rparen, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public List<AssignmentExpressionContext> assignmentExpression() {
			return getRuleContexts(AssignmentExpressionContext.class);
		}
		public AssignmentExpressionContext assignmentExpression(int i) {
			return getRuleContext(AssignmentExpressionContext.class,i);
		}
		public DeclarationContext declaration() {
			return getRuleContext(DeclarationContext.class,0);
		}
		public PrefixStatementContext prefixStatement() {
			return getRuleContext(PrefixStatementContext.class,0);
		}
		public PostfixStatementContext postfixStatement() {
			return getRuleContext(PostfixStatementContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ForStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forStatement; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitForStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForStatementContext forStatement() throws RecognitionException {
		ForStatementContext _localctx = new ForStatementContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_forStatement);

				String startLabel = null, loopLabel = null, exitLabel = null;
				((ForStatementContext)_localctx).code =  new ArrayList<>();
				List<String> tmpCode = new ArrayList<>();
			
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(440);
			match(For);
			setState(441);
			match(Lparen);
			setState(448);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Null:
			case Lparen:
			case True:
			case False:
			case Int:
			case Float:
			case Id:
			case String:
			case Character:
				{
				setState(442);
				((ForStatementContext)_localctx).assignmentExpression = assignmentExpression();
				 _localctx.code.addAll(((ForStatementContext)_localctx).assignmentExpression.code); 
				}
				break;
			case I64:
			case U64:
			case I32:
			case U32:
			case I16:
			case U16:
			case F32:
			case F64:
			case Bool:
			case Char:
			case Void:
				{
				setState(445);
				((ForStatementContext)_localctx).declaration = declaration();
				 _localctx.code.addAll(((ForStatementContext)_localctx).declaration.code); 
				}
				break;
			case Semi:
				break;
			default:
				break;
			}

					String label = newLabel();
					startLabel = label + ".start";
					loopLabel = label + ".loop";
					exitLabel = label + ".exit";
					_localctx.code.add("br label %" + startLabel);
					_localctx.code.add(startLabel + ":");
					// push the loop label to the stack
					loopLabels.push(new LoopLabel(/* break->goto`exit` */exitLabel, /* continue->goto`start` */startLabel));
				
			setState(451);
			match(Semi);
			setState(455);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 8070451631893774336L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 133178407L) != 0)) {
				{
				setState(452);
				((ForStatementContext)_localctx).con = expression();

						_localctx.code.addAll(((ForStatementContext)_localctx).con.code);
						if (!((ForStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.I16)) &&
								!((ForStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.U16)) &&
								!((ForStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.I32)) &&
								!((ForStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.U32)) &&
								!((ForStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.I64)) &&
								!((ForStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.U64)) &&
								!((ForStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.Bool)))
							error((((ForStatementContext)_localctx).con!=null?(((ForStatementContext)_localctx).con.start):null).getLine(), "Expression type can not convert to bool");
						else {
							// generate IR code for for condition
							String tmp = newTmp(false);
							if (((ForStatementContext)_localctx).con.type.equals(new PrimitiveType(Primitive.Bool))) {
								// if the condition is a boolean, we can use it directly
								tmp = ((ForStatementContext)_localctx).con.value.name;
							} else {
								// otherwise, we need to compare it with 0
								if (((ForStatementContext)_localctx).con.value.name.endsWith(".addr")) {
									// if the condition is a pointer, we need to load it first
									String tmp2 = newTmp(false);
									_localctx.code.add(tmp2 + " = load " + ((ForStatementContext)_localctx).con.type.llvmType() + ", " +
												((ForStatementContext)_localctx).con.type.llvmType() + "* " + ((ForStatementContext)_localctx).con.value.name + ", align " +
												((ForStatementContext)_localctx).con.type.alignment());
									((ForStatementContext)_localctx).con.value = new IRValue(tmp2, ((ForStatementContext)_localctx).con.type.llvmType());
								}
								tmp = newTmp(false);
								_localctx.code.add(tmp + " = icmp ne " + ((ForStatementContext)_localctx).con.type.llvmType() + " " + ((ForStatementContext)_localctx).con.value.name + ", 0");
							}
							_localctx.code.add("br i1 " + tmp + ", label %" + loopLabel + ", label %" + exitLabel);
							_localctx.code.add(loopLabel + ":");
						}
					
				}
			}

			setState(457);
			match(Semi);
			setState(467);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,28,_ctx) ) {
			case 1:
				{
				setState(458);
				((ForStatementContext)_localctx).assignmentExpression = assignmentExpression();
				 tmpCode.addAll(((ForStatementContext)_localctx).assignmentExpression.code); 
				}
				break;
			case 2:
				{
				setState(461);
				((ForStatementContext)_localctx).prefixStatement = prefixStatement();
				 tmpCode.addAll(((ForStatementContext)_localctx).prefixStatement.code); 
				}
				break;
			case 3:
				{
				setState(464);
				((ForStatementContext)_localctx).postfixStatement = postfixStatement();
				 tmpCode.addAll(((ForStatementContext)_localctx).postfixStatement.code); 
				}
				break;
			}
			setState(469);
			match(Rparen);
			setState(470);
			((ForStatementContext)_localctx).statement = statement();

					_localctx.code.addAll(((ForStatementContext)_localctx).statement.code);
					if (!tmpCode.isEmpty()) _localctx.code.addAll(tmpCode);
					_localctx.code.add("br label %" + startLabel);
					_localctx.code.add(exitLabel + ":");
					// pop the loop label from the stack
					if (!loopLabels.isEmpty()) {
						LoopLabel ll = loopLabels.pop();
						if (!ll.breakLabel.equals(exitLabel) || !ll.continueLabel.equals(startLabel)) {
							error((((ForStatementContext)_localctx).statement!=null?(((ForStatementContext)_localctx).statement.start):null).getLine(), "Loop label mismatch");
						}
					} else {
						error((((ForStatementContext)_localctx).statement!=null?(((ForStatementContext)_localctx).statement.start):null).getLine(), "No loop label found");
					}
				
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JumpStatementContext extends ParserRuleContext {
		public List<String> code;
		public Token Id;
		public Token rt;
		public ExpressionContext exp;
		public Token Continue;
		public Token Break;
		public TerminalNode Goto() { return getToken(myCompiler.Goto, 0); }
		public TerminalNode Id() { return getToken(myCompiler.Id, 0); }
		public TerminalNode Return() { return getToken(myCompiler.Return, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode Continue() { return getToken(myCompiler.Continue, 0); }
		public TerminalNode Break() { return getToken(myCompiler.Break, 0); }
		public JumpStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jumpStatement; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitJumpStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JumpStatementContext jumpStatement() throws RecognitionException {
		JumpStatementContext _localctx = new JumpStatementContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_jumpStatement);
		 boolean returnflag = false; ((JumpStatementContext)_localctx).code =  new ArrayList<>(); 
		try {
			setState(487);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Goto:
				enterOuterAlt(_localctx, 1);
				{
				setState(473);
				match(Goto);
				setState(474);
				((JumpStatementContext)_localctx).Id = match(Id);

						Type type = symtab.lookup(((JumpStatementContext)_localctx).Id.getText());
						if (type == null)
							error(((JumpStatementContext)_localctx).Id.getLine(), "Unknown label " + ((JumpStatementContext)_localctx).Id.getText());
						else if (type != new PrimitiveType(Primitive.Label))
							error(((JumpStatementContext)_localctx).Id.getLine(), "Not a label: " + ((JumpStatementContext)_localctx).Id.getText());
						else
							_localctx.code.add("br label %" + ((JumpStatementContext)_localctx).Id.getText());
					
				}
				break;
			case Return:
				enterOuterAlt(_localctx, 2);
				{
				setState(476);
				((JumpStatementContext)_localctx).rt = match(Return);
				setState(480);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,29,_ctx) ) {
				case 1:
					{
					setState(477);
					((JumpStatementContext)_localctx).exp = expression();

								_localctx.code.addAll(((JumpStatementContext)_localctx).exp.code);
								returnflag = true;
								if (!((JumpStatementContext)_localctx).exp.type.equals(funcRetType))
									error(((JumpStatementContext)_localctx).rt.getLine(), "Return type mismatch.");
								_localctx.code.add("ret " + funcRetType.llvmType() + " " + ((JumpStatementContext)_localctx).exp.value.name);
							
					}
					break;
				}

						if (!returnflag && !funcRetType.equals(new PrimitiveType(Primitive.Void)))
							error(((JumpStatementContext)_localctx).rt.getLine(), "Function must return a value of type " + funcRetType);
						else if (returnflag && funcRetType.equals(new PrimitiveType(Primitive.Void)))
							error(((JumpStatementContext)_localctx).rt.getLine(), "Function should not return a value");
						else if (funcRetType.equals(new PrimitiveType(Primitive.Void)))
							_localctx.code.add("ret void");
					
				}
				break;
			case Continue:
				enterOuterAlt(_localctx, 3);
				{
				setState(483);
				((JumpStatementContext)_localctx).Continue = match(Continue);

						// find the nearest ".start" label
						if (loopLabels.isEmpty())
							error(((JumpStatementContext)_localctx).Continue.getLine(), "No loop to continue");
						else {
							LoopLabel ll = loopLabels.peek();
							_localctx.code.add("br label %" + ll.continueLabel);
						}
					
				}
				break;
			case Break:
				enterOuterAlt(_localctx, 4);
				{
				setState(485);
				((JumpStatementContext)_localctx).Break = match(Break);

						// find the nearest ".exit" label
						if (loopLabels.isEmpty())
							error(((JumpStatementContext)_localctx).Break.getLine(), "No loop to break");
						else {
							LoopLabel ll = loopLabels.peek();
							_localctx.code.add("br label %" + ll.breakLabel);
						}
					
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LabelStatementContext extends ParserRuleContext {
		public List<String> code;
		public Token Id;
		public StatementContext statement;
		public LiteralContext exp;
		public TerminalNode Id() { return getToken(myCompiler.Id, 0); }
		public TerminalNode Colon() { return getToken(myCompiler.Colon, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public TerminalNode Case() { return getToken(myCompiler.Case, 0); }
		public LiteralContext literal() {
			return getRuleContext(LiteralContext.class,0);
		}
		public TerminalNode Default() { return getToken(myCompiler.Default, 0); }
		public LabelStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_labelStatement; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitLabelStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LabelStatementContext labelStatement() throws RecognitionException {
		LabelStatementContext _localctx = new LabelStatementContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_labelStatement);
		 ((LabelStatementContext)_localctx).code =  new ArrayList<>(); 
		try {
			setState(507);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Id:
				enterOuterAlt(_localctx, 1);
				{
				setState(489);
				((LabelStatementContext)_localctx).Id = match(Id);
				setState(490);
				match(Colon);

						symtab.insert(((LabelStatementContext)_localctx).Id.getText(), new PrimitiveType(Primitive.Label));
						_localctx.code.add(((LabelStatementContext)_localctx).Id.getText() + ".goto:");
					
				setState(492);
				((LabelStatementContext)_localctx).statement = statement();

						_localctx.code.addAll(((LabelStatementContext)_localctx).statement.code); 
					
				}
				break;
			case Case:
				enterOuterAlt(_localctx, 2);
				{
				setState(495);
				match(Case);
				setState(496);
				((LabelStatementContext)_localctx).exp = literal();

						_localctx.code.addAll(((LabelStatementContext)_localctx).exp.code);
						if (!((LabelStatementContext)_localctx).exp.type.equals(new PrimitiveType(Primitive.I16)) &&
								!((LabelStatementContext)_localctx).exp.type.equals(new PrimitiveType(Primitive.U16)) &&
								!((LabelStatementContext)_localctx).exp.type.equals(new PrimitiveType(Primitive.I32)) &&
								!((LabelStatementContext)_localctx).exp.type.equals(new PrimitiveType(Primitive.U32)) &&
								!((LabelStatementContext)_localctx).exp.type.equals(new PrimitiveType(Primitive.I64)) &&
								!((LabelStatementContext)_localctx).exp.type.equals(new PrimitiveType(Primitive.U64)) &&
								!((LabelStatementContext)_localctx).exp.type.equals(new PrimitiveType(Primitive.Bool)) &&
								!((LabelStatementContext)_localctx).exp.type.equals(new PrimitiveType(Primitive.Char)))
							error((((LabelStatementContext)_localctx).exp!=null?(((LabelStatementContext)_localctx).exp.start):null).getLine(), "Expression type can not convert to bool");
						
				setState(498);
				match(Colon);
				setState(499);
				((LabelStatementContext)_localctx).statement = statement();

							_localctx.code.addAll(((LabelStatementContext)_localctx).statement.code);
						
				}
				break;
			case Default:
				enterOuterAlt(_localctx, 3);
				{
				setState(502);
				match(Default);
				setState(503);
				match(Colon);
				setState(504);
				((LabelStatementContext)_localctx).statement = statement();
				 _localctx.code.addAll(((LabelStatementContext)_localctx).statement.code); 
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignStatementContext extends ParserRuleContext {
		public List<String> code;
		public AssignmentExpressionContext assignmentExpression;
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public TerminalNode Semi() { return getToken(myCompiler.Semi, 0); }
		public AssignStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignStatement; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitAssignStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignStatementContext assignStatement() throws RecognitionException {
		AssignStatementContext _localctx = new AssignStatementContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_assignStatement);
		 ((AssignStatementContext)_localctx).code =  new ArrayList<>(); 
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(509);
			((AssignStatementContext)_localctx).assignmentExpression = assignmentExpression();
			setState(510);
			match(Semi);
			 _localctx.code.addAll(((AssignStatementContext)_localctx).assignmentExpression.code); 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionCallStatementContext extends ParserRuleContext {
		public List<String> code;
		public FunctionCallContext functionCall;
		public FunctionCallContext functionCall() {
			return getRuleContext(FunctionCallContext.class,0);
		}
		public TerminalNode Semi() { return getToken(myCompiler.Semi, 0); }
		public FunctionCallStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionCallStatement; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitFunctionCallStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionCallStatementContext functionCallStatement() throws RecognitionException {
		FunctionCallStatementContext _localctx = new FunctionCallStatementContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_functionCallStatement);
		 ((FunctionCallStatementContext)_localctx).code =  new ArrayList<>(); 
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(513);
			((FunctionCallStatementContext)_localctx).functionCall = functionCall();
			setState(514);
			match(Semi);
			 _localctx.code.addAll(((FunctionCallStatementContext)_localctx).functionCall.code); 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclarationStatementContext extends ParserRuleContext {
		public List<String> code;
		public DeclarationContext declaration;
		public DeclarationContext declaration() {
			return getRuleContext(DeclarationContext.class,0);
		}
		public DeclarationStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declarationStatement; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitDeclarationStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationStatementContext declarationStatement() throws RecognitionException {
		DeclarationStatementContext _localctx = new DeclarationStatementContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_declarationStatement);
		 ((DeclarationStatementContext)_localctx).code =  new ArrayList<>(); 
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(517);
			((DeclarationStatementContext)_localctx).declaration = declaration();
			 _localctx.code.addAll(((DeclarationStatementContext)_localctx).declaration.code); 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionStatementContext extends ParserRuleContext {
		public List<String> code;
		public ExpressionContext expression;
		public TerminalNode Semi() { return getToken(myCompiler.Semi, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ExpressionStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expressionStatement; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitExpressionStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionStatementContext expressionStatement() throws RecognitionException {
		ExpressionStatementContext _localctx = new ExpressionStatementContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_expressionStatement);
		 ((ExpressionStatementContext)_localctx).code =  new ArrayList<>(); 
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(523);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 8070451631893774336L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 133178407L) != 0)) {
				{
				setState(520);
				((ExpressionStatementContext)_localctx).expression = expression();
				 _localctx.code.addAll(((ExpressionStatementContext)_localctx).expression.code); 
				}
			}

			setState(525);
			match(Semi);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrefixStatementContext extends ParserRuleContext {
		public List<String> code;
		public Token id;
		public TerminalNode Id() { return getToken(myCompiler.Id, 0); }
		public TerminalNode PlusPlus() { return getToken(myCompiler.PlusPlus, 0); }
		public TerminalNode MinusMinus() { return getToken(myCompiler.MinusMinus, 0); }
		public PrefixStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_prefixStatement; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitPrefixStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrefixStatementContext prefixStatement() throws RecognitionException {
		PrefixStatementContext _localctx = new PrefixStatementContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_prefixStatement);
		 ((PrefixStatementContext)_localctx).code =  new ArrayList<>(); int optype = 0; 
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(531);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case PlusPlus:
				{
				setState(527);
				match(PlusPlus);
				 optype = 1; 
				}
				break;
			case MinusMinus:
				{
				setState(529);
				match(MinusMinus);
				 optype = 2; 
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(533);
			((PrefixStatementContext)_localctx).id = match(Id);

					if (symtab.lookup(((PrefixStatementContext)_localctx).id.getText()) == null)
						error(((PrefixStatementContext)_localctx).id.getLine(), "Unknown variable " + ((PrefixStatementContext)_localctx).id.getText());
					else if (!(symtab.lookup(((PrefixStatementContext)_localctx).id.getText()) instanceof PrimitiveType) || 
							!((PrimitiveType)symtab.lookup(((PrefixStatementContext)_localctx).id.getText())).isInteger())
						error(((PrefixStatementContext)_localctx).id.getLine(), "Variable " + ((PrefixStatementContext)_localctx).id.getText() + " is not an integer type: " + symtab.lookup(((PrefixStatementContext)_localctx).id.getText()));
					else {
						String name = symtab.getInfo(((PrefixStatementContext)_localctx).id.getText()).name;
						String tmp = newTmp(false);
						_localctx.code.add(tmp + " = load " + symtab.lookup(((PrefixStatementContext)_localctx).id.getText()).llvmType() + ", " +
							symtab.lookup(((PrefixStatementContext)_localctx).id.getText()).llvmType() + "* " + name + ".addr, align " +
							symtab.lookup(((PrefixStatementContext)_localctx).id.getText()).alignment());
						if (optype == 1) {
							// increment the value
							String tmp2 = newTmp(false);
							_localctx.code.add(tmp2 + " = add " + symtab.lookup(((PrefixStatementContext)_localctx).id.getText()).llvmType() + " " + tmp + ", 1");
							_localctx.code.add("store " + symtab.lookup(((PrefixStatementContext)_localctx).id.getText()).llvmType() + " " + tmp2 +
								", " + symtab.lookup(((PrefixStatementContext)_localctx).id.getText()).llvmType() + "* " + name + ".addr, align " +
								symtab.lookup(((PrefixStatementContext)_localctx).id.getText()).alignment());
						} else if (optype == 2) {
							// decrement the value
							String tmp2 = newTmp(false);
							_localctx.code.add(tmp2 + " = sub " + symtab.lookup(((PrefixStatementContext)_localctx).id.getText()).llvmType() + " " + tmp + ", 1");
							_localctx.code.add("store " + symtab.lookup(((PrefixStatementContext)_localctx).id.getText()).llvmType() + " " + tmp2 +
								", " + symtab.lookup(((PrefixStatementContext)_localctx).id.getText()).llvmType() + "* " + name + ".addr, align " +
								symtab.lookup(((PrefixStatementContext)_localctx).id.getText()).alignment());
						}
					}
				
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PostfixStatementContext extends ParserRuleContext {
		public List<String> code;
		public Token id;
		public TerminalNode Id() { return getToken(myCompiler.Id, 0); }
		public TerminalNode PlusPlus() { return getToken(myCompiler.PlusPlus, 0); }
		public TerminalNode MinusMinus() { return getToken(myCompiler.MinusMinus, 0); }
		public PostfixStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_postfixStatement; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitPostfixStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PostfixStatementContext postfixStatement() throws RecognitionException {
		PostfixStatementContext _localctx = new PostfixStatementContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_postfixStatement);
		 ((PostfixStatementContext)_localctx).code =  new ArrayList<>(); String tmp = null; IRValue value = null; String name = null; 
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(536);
			((PostfixStatementContext)_localctx).id = match(Id);

					Type type = symtab.lookup(((PostfixStatementContext)_localctx).id.getText());
					if (type == null)
						error(((PostfixStatementContext)_localctx).id.getLine(), "Unknown variable " + ((PostfixStatementContext)_localctx).id.getText());
					else if (!(type instanceof PrimitiveType) || !((PrimitiveType)type).isInteger())
						error(((PostfixStatementContext)_localctx).id.getLine(), "Variable " + ((PostfixStatementContext)_localctx).id.getText() + " is not an integer type: " + type);
					else {
						name = symtab.getInfo(((PostfixStatementContext)_localctx).id.getText()).name;
						tmp = newTmp(false) + ".postfix";
						_localctx.code.add(tmp + " = load " + type.llvmType() + ", " + type.llvmType() + "* " + name + ".addr, align " + type.alignment());
						value = new IRValue(tmp, type.llvmType());
					}
				
			setState(542);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case PlusPlus:
				{
				setState(538);
				match(PlusPlus);

							// increment the value
							String tmp2 = newTmp(false) + ".postfix";
							_localctx.code.add(tmp2 + " = add " + type.llvmType() + " " + tmp + ", 1");
							_localctx.code.add("store " + type.llvmType() + " " + tmp2 + ", " + type.llvmType() + "* " + name + ".addr, align " + type.alignment());
							value = new IRValue(tmp2, type.llvmType());
						
				}
				break;
			case MinusMinus:
				{
				setState(540);
				match(MinusMinus);

							// decrement the value
							String tmp2 = newTmp(false) + ".postfix";
							_localctx.code.add(tmp2 + " = sub " + type.llvmType() + " " + tmp + ", 1");
							_localctx.code.add("store " + type.llvmType() + " " + tmp2 + ", " + type.llvmType() + "* " + name + ".addr, align " + type.alignment());
							value = new IRValue(tmp2, type.llvmType());
						
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrimaryExpressionContext extends ParserRuleContext {
		public Type type;
		public IRValue value;
		public List<String> code;
		public Token id;
		public FunctionCallContext f;
		public LiteralContext lit;
		public ExpressionContext e;
		public TerminalNode Id() { return getToken(myCompiler.Id, 0); }
		public FunctionCallContext functionCall() {
			return getRuleContext(FunctionCallContext.class,0);
		}
		public LiteralContext literal() {
			return getRuleContext(LiteralContext.class,0);
		}
		public TerminalNode Lparen() { return getToken(myCompiler.Lparen, 0); }
		public TerminalNode Rparen() { return getToken(myCompiler.Rparen, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public PrimaryExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_primaryExpression; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitPrimaryExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrimaryExpressionContext primaryExpression() throws RecognitionException {
		PrimaryExpressionContext _localctx = new PrimaryExpressionContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_primaryExpression);
		 ((PrimaryExpressionContext)_localctx).code =  new ArrayList<>(); 
		try {
			setState(557);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,35,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(544);
				((PrimaryExpressionContext)_localctx).id = match(Id);

							var obj = symtab.getInfo(((PrimaryExpressionContext)_localctx).id.getText());
							if (obj == null) {
								error(((PrimaryExpressionContext)_localctx).id.getLine(), "Undeclared variable " + ((PrimaryExpressionContext)_localctx).id.getText());	
								((PrimaryExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							} else {
								((PrimaryExpressionContext)_localctx).type =  obj.type;
								if (_localctx.type.llvmType() == null) {
									warning(((PrimaryExpressionContext)_localctx).id.getLine(), "Variable " + ((PrimaryExpressionContext)_localctx).id.getText() + " is not supported in IR: " + _localctx.type);
									System.exit(0);
								}
								String llvmType = _localctx.type.llvmType();
								String name = symtab.getInfo(((PrimaryExpressionContext)_localctx).id.getText()).name + ".addr";
								((PrimaryExpressionContext)_localctx).value =  new IRValue(name, llvmType);
							}
						
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(546);
				((PrimaryExpressionContext)_localctx).f = functionCall();

							_localctx.code.addAll(((PrimaryExpressionContext)_localctx).f.code);
							((PrimaryExpressionContext)_localctx).type =  ((FunctionType)symtab.findGlobal(((PrimaryExpressionContext)_localctx).f.name)).getReturnType();
							((PrimaryExpressionContext)_localctx).value =  ((PrimaryExpressionContext)_localctx).f.value; 
						
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(549);
				((PrimaryExpressionContext)_localctx).lit = literal();
				 _localctx.code.addAll(((PrimaryExpressionContext)_localctx).lit.code); ((PrimaryExpressionContext)_localctx).type =  ((PrimaryExpressionContext)_localctx).lit.type; ((PrimaryExpressionContext)_localctx).value =  ((PrimaryExpressionContext)_localctx).lit.value; 
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(552);
				match(Lparen);
				setState(553);
				((PrimaryExpressionContext)_localctx).e = expression();
				setState(554);
				match(Rparen);

							_localctx.code.addAll(((PrimaryExpressionContext)_localctx).e.code);
							((PrimaryExpressionContext)_localctx).type =  ((PrimaryExpressionContext)_localctx).e.type;
							((PrimaryExpressionContext)_localctx).value =  ((PrimaryExpressionContext)_localctx).e.value;
						
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PostfixExpressionContext extends ParserRuleContext {
		public Type type;
		public IRValue value;
		public List<String> code;
		public PrimaryExpressionContext p;
		public PostfixSuffixContext pp;
		public PrimaryExpressionContext primaryExpression() {
			return getRuleContext(PrimaryExpressionContext.class,0);
		}
		public PostfixSuffixContext postfixSuffix() {
			return getRuleContext(PostfixSuffixContext.class,0);
		}
		public PostfixExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_postfixExpression; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitPostfixExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PostfixExpressionContext postfixExpression() throws RecognitionException {
		PostfixExpressionContext _localctx = new PostfixExpressionContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_postfixExpression);

				((PostfixExpressionContext)_localctx).type =  null;
				((PostfixExpressionContext)_localctx).value =  null;
				((PostfixExpressionContext)_localctx).code =  new ArrayList<>();
			
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(559);
			((PostfixExpressionContext)_localctx).p = primaryExpression();

						_localctx.code.addAll(((PostfixExpressionContext)_localctx).p.code);
						((PostfixExpressionContext)_localctx).type =  ((PostfixExpressionContext)_localctx).p.type;
						((PostfixExpressionContext)_localctx).value =  ((PostfixExpressionContext)_localctx).p.value;
					
			setState(561);
			((PostfixExpressionContext)_localctx).pp = postfixSuffix(_localctx.type, _localctx.value);

						_localctx.code.addAll(((PostfixExpressionContext)_localctx).pp.code);
						((PostfixExpressionContext)_localctx).type =  ((PostfixExpressionContext)_localctx).pp.type;
						((PostfixExpressionContext)_localctx).value =  ((PostfixExpressionContext)_localctx).pp.value;
					
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PostfixSuffixContext extends ParserRuleContext {
		public Type inType;
		public IRValue inValue;
		public Type type;
		public IRValue value;
		public List<String> code;
		public ExpressionContext e;
		public List<TerminalNode> Arrow() { return getTokens(myCompiler.Arrow); }
		public TerminalNode Arrow(int i) {
			return getToken(myCompiler.Arrow, i);
		}
		public List<TerminalNode> Id() { return getTokens(myCompiler.Id); }
		public TerminalNode Id(int i) {
			return getToken(myCompiler.Id, i);
		}
		public List<TerminalNode> Dot() { return getTokens(myCompiler.Dot); }
		public TerminalNode Dot(int i) {
			return getToken(myCompiler.Dot, i);
		}
		public List<TerminalNode> PlusPlus() { return getTokens(myCompiler.PlusPlus); }
		public TerminalNode PlusPlus(int i) {
			return getToken(myCompiler.PlusPlus, i);
		}
		public List<TerminalNode> MinusMinus() { return getTokens(myCompiler.MinusMinus); }
		public TerminalNode MinusMinus(int i) {
			return getToken(myCompiler.MinusMinus, i);
		}
		public List<TerminalNode> Lbracket() { return getTokens(myCompiler.Lbracket); }
		public TerminalNode Lbracket(int i) {
			return getToken(myCompiler.Lbracket, i);
		}
		public List<TerminalNode> Rbracket() { return getTokens(myCompiler.Rbracket); }
		public TerminalNode Rbracket(int i) {
			return getToken(myCompiler.Rbracket, i);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public PostfixSuffixContext(ParserRuleContext parent, int invokingState) { super(parent, invokingState); }
		public PostfixSuffixContext(ParserRuleContext parent, int invokingState, Type inType, IRValue inValue) {
			super(parent, invokingState);
			this.inType = inType;
			this.inValue = inValue;
		}
		@Override public int getRuleIndex() { return RULE_postfixSuffix; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitPostfixSuffix(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PostfixSuffixContext postfixSuffix(Type inType,IRValue inValue) throws RecognitionException {
		PostfixSuffixContext _localctx = new PostfixSuffixContext(_ctx, getState(), inType, inValue);
		enterRule(_localctx, 72, RULE_postfixSuffix);

				((PostfixSuffixContext)_localctx).type =  _localctx.inType;
				((PostfixSuffixContext)_localctx).value =  _localctx.inValue;
				((PostfixSuffixContext)_localctx).code =  new ArrayList<>();
			
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(581);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,37,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					setState(579);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case Lbracket:
						{
						{
						setState(564);
						match(Lbracket);
						setState(565);
						((PostfixSuffixContext)_localctx).e = expression();
						setState(566);
						match(Rbracket);

										_localctx.code.addAll(((PostfixSuffixContext)_localctx).e.code);
										if (!((PostfixSuffixContext)_localctx).e.type.equals(new PrimitiveType(Primitive.I16)) &&
												!((PostfixSuffixContext)_localctx).e.type.equals(new PrimitiveType(Primitive.U16)) &&
												!((PostfixSuffixContext)_localctx).e.type.equals(new PrimitiveType(Primitive.I32)) &&
												!((PostfixSuffixContext)_localctx).e.type.equals(new PrimitiveType(Primitive.U32)) &&
												!((PostfixSuffixContext)_localctx).e.type.equals(new PrimitiveType(Primitive.I64)) &&
												!((PostfixSuffixContext)_localctx).e.type.equals(new PrimitiveType(Primitive.U64))) {
											error((((PostfixSuffixContext)_localctx).e!=null?(((PostfixSuffixContext)_localctx).e.start):null).getLine(), "Expression type in [] should be integers");
										}
										if (!(_localctx.type instanceof ArrayType) && !(_localctx.type instanceof PointerType))
											error(_localctx.inValue.name != null ? _localctx.inValue.name.hashCode() : 0, "Can not use [] to access non-array-or-pointer-type " + _localctx.type);
										if (_localctx.type instanceof ArrayType) ((PostfixSuffixContext)_localctx).type =  ((ArrayType)_localctx.type).getInnerType();
										String tmp = newTmp(false) + ".arraddr";
										_localctx.code.add("%" + tmp + " = getelementptr inbounds " +
											_localctx.inType.llvmType() + ", " + _localctx.inType.llvmType() + "* " +
											_localctx.inValue.name + ", " + ((PostfixSuffixContext)_localctx).e.value.type + " 0, " + ((PostfixSuffixContext)_localctx).e.value.type + " " + ((PostfixSuffixContext)_localctx).e.value.name);
										((PostfixSuffixContext)_localctx).value =  new IRValue(tmp, _localctx.type.llvmType());
									
						}
						}
						break;
					case Arrow:
						{
						setState(569);
						match(Arrow);
						setState(570);
						match(Id);

									if (!(_localctx.type instanceof PointerType))
										error(0, "Bad access");
								
						}
						break;
					case Dot:
						{
						setState(572);
						match(Dot);
						setState(573);
						match(Id);

									if (!(_localctx.type instanceof StructType) && !(_localctx.type instanceof UnionType))
										error(0, "Bad access");
								
						}
						break;
					case PlusPlus:
						{
						setState(575);
						match(PlusPlus);

									String tmp = newTmp(false) + ".postfix";
									_localctx.code.add(tmp + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + _localctx.value.name);
									_localctx.code.add("store " + _localctx.type.llvmType() + " " + tmp + ", " + _localctx.value.name);
									((PostfixSuffixContext)_localctx).value =  new IRValue(tmp, _localctx.type.llvmType());
								
						}
						break;
					case MinusMinus:
						{
						setState(577);
						match(MinusMinus);

									String tmp = newTmp(false) + ".postfix";
									_localctx.code.add(tmp + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + _localctx.value.name);
									_localctx.code.add("store " + _localctx.type.llvmType() + " " + tmp + ", " + _localctx.value.name);
									((PostfixSuffixContext)_localctx).value =  new IRValue(tmp, _localctx.type.llvmType());
								
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					} 
				}
				setState(583);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,37,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UnaryExpressionContext extends ParserRuleContext {
		public Type type;
		public IRValue value;
		public List<String> code;
		public UnaryExpressionContext u;
		public UnaryExpressionContext su;
		public TypesContext types;
		public TypesContext t;
		public UnaryExpressionContext uu;
		public PostfixExpressionContext p;
		public UnaryExpressionContext unaryExpression() {
			return getRuleContext(UnaryExpressionContext.class,0);
		}
		public TerminalNode Plus() { return getToken(myCompiler.Plus, 0); }
		public TerminalNode Minus() { return getToken(myCompiler.Minus, 0); }
		public TerminalNode LogicNot() { return getToken(myCompiler.LogicNot, 0); }
		public TerminalNode Not() { return getToken(myCompiler.Not, 0); }
		public TerminalNode Mul() { return getToken(myCompiler.Mul, 0); }
		public TerminalNode And() { return getToken(myCompiler.And, 0); }
		public TerminalNode PlusPlus() { return getToken(myCompiler.PlusPlus, 0); }
		public TerminalNode MinusMinus() { return getToken(myCompiler.MinusMinus, 0); }
		public TerminalNode Sizeof() { return getToken(myCompiler.Sizeof, 0); }
		public TerminalNode Lparen() { return getToken(myCompiler.Lparen, 0); }
		public TypesContext types() {
			return getRuleContext(TypesContext.class,0);
		}
		public TerminalNode Rparen() { return getToken(myCompiler.Rparen, 0); }
		public PostfixExpressionContext postfixExpression() {
			return getRuleContext(PostfixExpressionContext.class,0);
		}
		public UnaryExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unaryExpression; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitUnaryExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UnaryExpressionContext unaryExpression() throws RecognitionException {
		UnaryExpressionContext _localctx = new UnaryExpressionContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_unaryExpression);
		 int optype = 0; ((UnaryExpressionContext)_localctx).code =  new ArrayList<>(); 
		try {
			setState(625);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,40,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(600);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case Plus:
					{
					setState(584);
					match(Plus);
					 optype = 1; 
					}
					break;
				case Minus:
					{
					setState(586);
					match(Minus);
					 optype = 2; 
					}
					break;
				case LogicNot:
					{
					setState(588);
					match(LogicNot);
					 optype = 3; 
					}
					break;
				case Not:
					{
					setState(590);
					match(Not);
					 optype = 4; 
					}
					break;
				case Mul:
					{
					setState(592);
					match(Mul);
					 optype = 5; 
					}
					break;
				case And:
					{
					setState(594);
					match(And);
					 optype = 6; 
					}
					break;
				case PlusPlus:
					{
					setState(596);
					match(PlusPlus);
					 optype = 7; 
					}
					break;
				case MinusMinus:
					{
					setState(598);
					match(MinusMinus);
					 optype = 8; 
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(602);
				((UnaryExpressionContext)_localctx).u = unaryExpression();

						_localctx.code.addAll(((UnaryExpressionContext)_localctx).u.code);
						switch (optype) {
							case 1: // +
								if (!(((UnaryExpressionContext)_localctx).u.type instanceof PrimitiveType) ||
										!((PrimitiveType)((UnaryExpressionContext)_localctx).u.type).isNumber()) {
									error((((UnaryExpressionContext)_localctx).u!=null?(((UnaryExpressionContext)_localctx).u.start):null).getLine(), "The type " + ((UnaryExpressionContext)_localctx).u.type + " can not be used in unary +");
									((UnaryExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
								} else {
									((UnaryExpressionContext)_localctx).type =  ((UnaryExpressionContext)_localctx).u.type;
									((UnaryExpressionContext)_localctx).value =  ((UnaryExpressionContext)_localctx).u.value; // just pass through
								}
								break;
							case 2: // -
								if (!(((UnaryExpressionContext)_localctx).u.type instanceof PrimitiveType) ||
										!((PrimitiveType)((UnaryExpressionContext)_localctx).u.type).isNumber()) {
									error((((UnaryExpressionContext)_localctx).u!=null?(((UnaryExpressionContext)_localctx).u.start):null).getLine(), "The type " + ((UnaryExpressionContext)_localctx).u.type + " can not be used in unary -");
									((UnaryExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
								} else {
									((UnaryExpressionContext)_localctx).type =  ((UnaryExpressionContext)_localctx).u.type;
									// generate IR code for unary minus
									if (((UnaryExpressionContext)_localctx).u.value.name.endsWith(".addr")) {
										// if it is a pointer, load the value first
										String tmp = newTmp(false);
										_localctx.code.add(tmp + " = load " + ((UnaryExpressionContext)_localctx).u.type.llvmType() + ", " + ((UnaryExpressionContext)_localctx).u.type.llvmType() + "* " + ((UnaryExpressionContext)_localctx).u.value.name);
										((UnaryExpressionContext)_localctx).type =  ((UnaryExpressionContext)_localctx).u.type;
										((UnaryExpressionContext)_localctx).value =  new IRValue(tmp, _localctx.type.llvmType());
									} else {
										((UnaryExpressionContext)_localctx).value =  ((UnaryExpressionContext)_localctx).u.value; // just pass through
									}
									String tmp = newTmp(false);
									if (((PrimitiveType)_localctx.type).isInteger())
										_localctx.code.add(tmp + " = sub " + _localctx.type.llvmType() + " 0, " + _localctx.value.name);
									else
										_localctx.code.add(tmp + " = fsub " + _localctx.type.llvmType() + " 0.0, " + _localctx.value.name);
									((UnaryExpressionContext)_localctx).value =  new IRValue(tmp, _localctx.type.llvmType());
								}
								break;
							case 3: // !
								if (!(((UnaryExpressionContext)_localctx).u.type instanceof PrimitiveType) || (
										!((PrimitiveType)((UnaryExpressionContext)_localctx).u.type).isBool() && !((PrimitiveType)((UnaryExpressionContext)_localctx).u.type).isInteger())) {
									error((((UnaryExpressionContext)_localctx).u!=null?(((UnaryExpressionContext)_localctx).u.start):null).getLine(), "The type " + ((UnaryExpressionContext)_localctx).u.type + " can not be used in unary !");
									((UnaryExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
								} else {
									if (((UnaryExpressionContext)_localctx).u.value.name.endsWith(".addr")) {
										// if it is a pointer, load the value first
										String tmp = newTmp(false);
										_localctx.code.add(tmp + " = load " + ((UnaryExpressionContext)_localctx).u.type.llvmType() + ", " + ((UnaryExpressionContext)_localctx).u.type.llvmType() + "* " + ((UnaryExpressionContext)_localctx).u.value.name);
										((UnaryExpressionContext)_localctx).type =  ((UnaryExpressionContext)_localctx).u.type;
										((UnaryExpressionContext)_localctx).value =  new IRValue(tmp, _localctx.type.llvmType());
									} else {
										((UnaryExpressionContext)_localctx).type =  ((UnaryExpressionContext)_localctx).u.type;
										((UnaryExpressionContext)_localctx).value =  ((UnaryExpressionContext)_localctx).u.value; // just pass through
									}
									((UnaryExpressionContext)_localctx).type =  ((UnaryExpressionContext)_localctx).u.type;
									String tmp = newTmp(false);
									if (((PrimitiveType)_localctx.type).isInteger())
										_localctx.code.add(tmp + " = icmp eq " + _localctx.type.llvmType() + " 0, " + _localctx.value.name); // tmp = !value
									else // boolean
										_localctx.code.add(tmp + " = xor " + _localctx.type.llvmType() + " 1, " + _localctx.value.name); // tmp = !value
									((UnaryExpressionContext)_localctx).value =  new IRValue(tmp, _localctx.type.llvmType());
								}
								break;
							case 4: // ~
								if (!(((UnaryExpressionContext)_localctx).u.type instanceof PrimitiveType) || (
										!((PrimitiveType)((UnaryExpressionContext)_localctx).u.type).isInteger() && !((PrimitiveType)((UnaryExpressionContext)_localctx).u.type).isBool())) {
									error((((UnaryExpressionContext)_localctx).u!=null?(((UnaryExpressionContext)_localctx).u.start):null).getLine(), "The type " + ((UnaryExpressionContext)_localctx).u.type + " can not be used in unary ~");
									((UnaryExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
								} else {
									((UnaryExpressionContext)_localctx).type =  ((UnaryExpressionContext)_localctx).u.type;
									if (((UnaryExpressionContext)_localctx).u.value.name.endsWith(".addr")) {
										// if it is a pointer, load the value first
										String tmp = newTmp(false);
										_localctx.code.add(tmp + " = load " + ((UnaryExpressionContext)_localctx).u.type.llvmType() + ", " + ((UnaryExpressionContext)_localctx).u.type.llvmType() + "* " + ((UnaryExpressionContext)_localctx).u.value.name);
										((UnaryExpressionContext)_localctx).type =  ((UnaryExpressionContext)_localctx).u.type;
										((UnaryExpressionContext)_localctx).value =  new IRValue(tmp, _localctx.type.llvmType());
									} else {
										((UnaryExpressionContext)_localctx).value =  ((UnaryExpressionContext)_localctx).u.value; // just pass through
									}
									String tmp = newTmp(false);
									if (((PrimitiveType)_localctx.type).isInteger())
										_localctx.code.add(tmp + " = xor " + _localctx.type.llvmType() + " -1, " + _localctx.value.name); // tmp = ~value
									else // boolean
										_localctx.code.add(tmp + " = xor " + _localctx.type.llvmType() + " 0, " + _localctx.value.name); // tmp = ~value
									((UnaryExpressionContext)_localctx).value =  new IRValue(tmp, _localctx.type.llvmType());
								}
								break;
							case 5: // *
								if (!(((UnaryExpressionContext)_localctx).u.type instanceof PointerType) || !(((UnaryExpressionContext)_localctx).u.type instanceof ArrayType)) {
									error((((UnaryExpressionContext)_localctx).u!=null?(((UnaryExpressionContext)_localctx).u.start):null).getLine(), "The type " + ((UnaryExpressionContext)_localctx).u.type + " can not be used in unary *");
									((UnaryExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
								} else {
									// load the value from the pointer
									String tmp = newTmp(false);
									if (((UnaryExpressionContext)_localctx).u.type instanceof ArrayType) {
										// if it is an array, get the inner type
										tmp += ".arraddr"; // use .arraddr to indicate it is a pointer
										_localctx.code.add(tmp + " = getelementptr inbounds " +
												((ArrayType)((UnaryExpressionContext)_localctx).u.type).getInnerType().llvmType() + ", " +
												((ArrayType)((UnaryExpressionContext)_localctx).u.type).getInnerType().llvmType() + "* " +
												((UnaryExpressionContext)_localctx).u.value.name + ", i64 0, i64 0");
									} else {
										// if it is a pointer, just load the value
										if (((PointerType)((UnaryExpressionContext)_localctx).u.type).getInnerType() instanceof PointerType ||
												((PointerType)((UnaryExpressionContext)_localctx).u.type).getInnerType() instanceof ArrayType) {
											tmp += ".ptraddr"; // use .ptraddr to indicate it is a pointer
										}
										_localctx.code.add(tmp + " = load " + ((PointerType)((UnaryExpressionContext)_localctx).u.type).getInnerType().llvmType() +
												", " + ((PointerType)((UnaryExpressionContext)_localctx).u.type).getInnerType().llvmType() + "* " + ((UnaryExpressionContext)_localctx).u.value.name);
										((UnaryExpressionContext)_localctx).type =  ((PointerType)((UnaryExpressionContext)_localctx).u.type).getInnerType();
									}
									((UnaryExpressionContext)_localctx).value =  new IRValue(tmp, _localctx.type.llvmType());
								}
								break;
							case 6: // &
								if (!(((UnaryExpressionContext)_localctx).u.type instanceof PointerType) && !(((UnaryExpressionContext)_localctx).u.type instanceof ArrayType)) {
									error((((UnaryExpressionContext)_localctx).u!=null?(((UnaryExpressionContext)_localctx).u.start):null).getLine(), "The type " + ((UnaryExpressionContext)_localctx).u.type + " can not be used in unary &");
									((UnaryExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
								} else {
									// get the address of the variable
									String tmp = newTmp(false) + ".addr";
									_localctx.code.add(tmp + " = getelementptr inbounds " +
											((UnaryExpressionContext)_localctx).u.type.llvmType() + ", " +
											((UnaryExpressionContext)_localctx).u.type.llvmType() + "* " +
											((UnaryExpressionContext)_localctx).u.value.name + ", i64 0, i64 0");
									((UnaryExpressionContext)_localctx).type =  new PointerType(((UnaryExpressionContext)_localctx).u.type);
									((UnaryExpressionContext)_localctx).value =  new IRValue(tmp, _localctx.type.llvmType());
								}
								break;
						}
					
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(605);
				match(Sizeof);
				setState(614);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,39,_ctx) ) {
				case 1:
					{
					setState(606);
					((UnaryExpressionContext)_localctx).su = unaryExpression();

								_localctx.code.addAll(((UnaryExpressionContext)_localctx).su.code);
								if (!(((UnaryExpressionContext)_localctx).su.type instanceof PrimitiveType) ||
										((UnaryExpressionContext)_localctx).su.type.equals(new PrimitiveType(Primitive.Void)) ||
										((UnaryExpressionContext)_localctx).su.type.equals(new PrimitiveType(Primitive.Null)) ||
										((UnaryExpressionContext)_localctx).su.type.equals(new PrimitiveType(Primitive.Error))) {
									error((((UnaryExpressionContext)_localctx).su!=null?(((UnaryExpressionContext)_localctx).su.start):null).getLine(), "The type " + ((UnaryExpressionContext)_localctx).su.type + " can not be used in sizeof");
									((UnaryExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
								} else {
									((UnaryExpressionContext)_localctx).type =  new PrimitiveType(Primitive.I64);
									((UnaryExpressionContext)_localctx).value =  new IRValue(Integer.toString(((PrimitiveType)((UnaryExpressionContext)_localctx).su.type).alignment()), _localctx.type.llvmType());
								}
							
					}
					break;
				case 2:
					{
					setState(609);
					match(Lparen);
					setState(610);
					((UnaryExpressionContext)_localctx).types = types();
					setState(611);
					match(Rparen);

								// cast the type to PrimitiveType
								Type t = ((UnaryExpressionContext)_localctx).types.type;
								if (!(t instanceof PrimitiveType) ||
										t.equals(new PrimitiveType(Primitive.Void)) ||
										t.equals(new PrimitiveType(Primitive.Null)) ||
										t.equals(new PrimitiveType(Primitive.Error))) {
									error((((UnaryExpressionContext)_localctx).types!=null?(((UnaryExpressionContext)_localctx).types.start):null).getLine(), "The type " + t + " can not be used in sizeof");
									((UnaryExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
								} else {
									((UnaryExpressionContext)_localctx).type =  new PrimitiveType(Primitive.I64);
									((UnaryExpressionContext)_localctx).value =  new IRValue(Integer.toString(((PrimitiveType)t).alignment()), _localctx.type.llvmType());
								}
							
					}
					break;
				}
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(616);
				match(Lparen);
				setState(617);
				((UnaryExpressionContext)_localctx).t = types();
				setState(618);
				match(Rparen);
				setState(619);
				((UnaryExpressionContext)_localctx).uu = unaryExpression();

							_localctx.code.addAll(((UnaryExpressionContext)_localctx).uu.code);
							((UnaryExpressionContext)_localctx).type =  ((UnaryExpressionContext)_localctx).t.type;
							if (!(_localctx.type instanceof PrimitiveType) ||
									_localctx.type.equals(new PrimitiveType(Primitive.Void)) ||
									_localctx.type.equals(new PrimitiveType(Primitive.Null)) ||
									_localctx.type.equals(new PrimitiveType(Primitive.Error))) {
								error((((UnaryExpressionContext)_localctx).t!=null?(((UnaryExpressionContext)_localctx).t.start):null).getLine(), "The type " + _localctx.type + " can not be used in cast");
								((UnaryExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							} else {
								// load the value from the variable
								String tmp = newTmp(false) + ".cast";
								_localctx.code.add(tmp + " = load " + ((UnaryExpressionContext)_localctx).uu.type.llvmType() + ", " + ((UnaryExpressionContext)_localctx).uu.type.llvmType() + "* " + ((UnaryExpressionContext)_localctx).uu.value.name);
								// do cast
								cast(new IRValue(tmp, ((UnaryExpressionContext)_localctx).uu.type.llvmType()), ((UnaryExpressionContext)_localctx).uu.type, _localctx.type, _localctx.code);
							}
						
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(622);
				((UnaryExpressionContext)_localctx).p = postfixExpression();
				 _localctx.code.addAll(((UnaryExpressionContext)_localctx).p.code); ((UnaryExpressionContext)_localctx).type =  ((UnaryExpressionContext)_localctx).p.type; ((UnaryExpressionContext)_localctx).value =  ((UnaryExpressionContext)_localctx).p.value; 
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MultiplicativeExpressionContext extends ParserRuleContext {
		public Type type;
		public IRValue value;
		public List<String> code;
		public UnaryExpressionContext p1;
		public Token op1;
		public Token op2;
		public Token op3;
		public UnaryExpressionContext p2;
		public List<UnaryExpressionContext> unaryExpression() {
			return getRuleContexts(UnaryExpressionContext.class);
		}
		public UnaryExpressionContext unaryExpression(int i) {
			return getRuleContext(UnaryExpressionContext.class,i);
		}
		public List<TerminalNode> Mul() { return getTokens(myCompiler.Mul); }
		public TerminalNode Mul(int i) {
			return getToken(myCompiler.Mul, i);
		}
		public List<TerminalNode> Div() { return getTokens(myCompiler.Div); }
		public TerminalNode Div(int i) {
			return getToken(myCompiler.Div, i);
		}
		public List<TerminalNode> Mod() { return getTokens(myCompiler.Mod); }
		public TerminalNode Mod(int i) {
			return getToken(myCompiler.Mod, i);
		}
		public MultiplicativeExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_multiplicativeExpression; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitMultiplicativeExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MultiplicativeExpressionContext multiplicativeExpression() throws RecognitionException {
		MultiplicativeExpressionContext _localctx = new MultiplicativeExpressionContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_multiplicativeExpression);

				String result = null;
				boolean initialize = false;
				int optype = 0;
				((MultiplicativeExpressionContext)_localctx).code =  new ArrayList<>();
				((MultiplicativeExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
				((MultiplicativeExpressionContext)_localctx).value =  null;
			
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(627);
			((MultiplicativeExpressionContext)_localctx).p1 = unaryExpression();

						_localctx.code.addAll(((MultiplicativeExpressionContext)_localctx).p1.code);
						((MultiplicativeExpressionContext)_localctx).type =  ((MultiplicativeExpressionContext)_localctx).p1.type;
						((MultiplicativeExpressionContext)_localctx).value =  ((MultiplicativeExpressionContext)_localctx).p1.value;
						result = _localctx.value.name;
					
			setState(643);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,42,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(635);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case Mul:
						{
						setState(629);
						((MultiplicativeExpressionContext)_localctx).op1 = match(Mul);
						 optype = 1; 
						}
						break;
					case Div:
						{
						setState(631);
						((MultiplicativeExpressionContext)_localctx).op2 = match(Div);
						 optype = 2; 
						}
						break;
					case Mod:
						{
						setState(633);
						((MultiplicativeExpressionContext)_localctx).op3 = match(Mod);
						 optype = 3; 
						}
						break;
					default:
						throw new NoViableAltException(this);
					}

								if (!initialize) {
									if (!(_localctx.type instanceof PrimitiveType) ||
											_localctx.type.equals(new PrimitiveType(Primitive.Void)) ||
											_localctx.type.equals(new PrimitiveType(Primitive.Null)) ||
											_localctx.type.equals(new PrimitiveType(Primitive.Error))) {
										error((((MultiplicativeExpressionContext)_localctx).p1!=null?(((MultiplicativeExpressionContext)_localctx).p1.start):null).getLine(), "The operater do not support the type " + _localctx.type);
										((MultiplicativeExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
									}
									if (_localctx.value.name.endsWith(".addr")) {
										// 如果是 pointer slot（endsWith .addr），先 load
										String tmp = newTmp(false);
										_localctx.code.add(tmp + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + _localctx.value.name);
										result = tmp;
									}
									initialize = true;
								}
							
					setState(638);
					((MultiplicativeExpressionContext)_localctx).p2 = unaryExpression();

									_localctx.code.addAll(((MultiplicativeExpressionContext)_localctx).p2.code);
									var op = (optype == 1 ? ((MultiplicativeExpressionContext)_localctx).op1 : (optype == 2 ? ((MultiplicativeExpressionContext)_localctx).op2 : ((MultiplicativeExpressionContext)_localctx).op3));
									if (!_localctx.type.equals(((MultiplicativeExpressionContext)_localctx).p2.type) && !_localctx.type.equals(new PrimitiveType(Primitive.Error))) {
										error((((MultiplicativeExpressionContext)_localctx).p2!=null?(((MultiplicativeExpressionContext)_localctx).p2.start):null).getLine(), "Type between operator " + op.getText() + " should be the same");
										((MultiplicativeExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
									} else if (!_localctx.type.equals(new PrimitiveType(Primitive.Error))) {
										if (((MultiplicativeExpressionContext)_localctx).p2.value.name.endsWith(".addr")) {
											// 如果是 pointer slot（endsWith .addr），先 load
											String tmp = newTmp(false);
											_localctx.code.add(tmp + " = load " + ((MultiplicativeExpressionContext)_localctx).p2.type.llvmType() + ", " + ((MultiplicativeExpressionContext)_localctx).p2.type.llvmType() + "* " + ((MultiplicativeExpressionContext)_localctx).p2.value.name);
											((MultiplicativeExpressionContext)_localctx).p2.value = new IRValue(tmp, ((MultiplicativeExpressionContext)_localctx).p2.type.llvmType());
										}
										String tmp = newTmp(false);
										if (optype == 1) {
											if (((PrimitiveType)_localctx.type).isInteger())
												_localctx.code.add(tmp + " = mul " + _localctx.type.llvmType() + " " + result + ", " + ((MultiplicativeExpressionContext)_localctx).p2.value.name); // tmp = result * value
											else
												_localctx.code.add(tmp + " = fmul " + _localctx.type.llvmType() + " " + result + ", " + ((MultiplicativeExpressionContext)_localctx).p2.value.name); // tmp = result * value
										} else if (optype == 2) {
											if (((PrimitiveType)_localctx.type).isSigned())
												_localctx.code.add(tmp + " = sdiv " + _localctx.type.llvmType() + " " + result + ", " + ((MultiplicativeExpressionContext)_localctx).p2.value.name); // tmp = result / value
											else if (((PrimitiveType)_localctx.type).isUnsigned())
												_localctx.code.add(tmp + " = udiv " + _localctx.type.llvmType() + " " + result + ", " + ((MultiplicativeExpressionContext)_localctx).p2.value.name); // tmp = result / value
											else
												_localctx.code.add(tmp + " = fdiv " + _localctx.type.llvmType() + " " + result + ", " + ((MultiplicativeExpressionContext)_localctx).p2.value.name); // tmp = result / value
										} else {
											if (((PrimitiveType)_localctx.type).isSigned())
												_localctx.code.add(tmp + " = srem " + _localctx.type.llvmType() + " " + result + ", " + ((MultiplicativeExpressionContext)_localctx).p2.value.name); // tmp = result % value
											else if (((PrimitiveType)_localctx.type).isUnsigned())
												_localctx.code.add(tmp + " = urem " + _localctx.type.llvmType() + " " + result + ", " + ((MultiplicativeExpressionContext)_localctx).p2.value.name); // tmp = result % value
											else
												_localctx.code.add(tmp + " = frem " + _localctx.type.llvmType() + " " + result + ", " + ((MultiplicativeExpressionContext)_localctx).p2.value.name); // tmp = result % value
										}
										result = tmp;
										((MultiplicativeExpressionContext)_localctx).type =  ((MultiplicativeExpressionContext)_localctx).p2.type;
										((MultiplicativeExpressionContext)_localctx).value =  new IRValue(result, _localctx.type.llvmType());
									}
								
					}
					} 
				}
				setState(645);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,42,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AdditiveExpressionContext extends ParserRuleContext {
		public Type type;
		public IRValue value;
		public List<String> code;
		public MultiplicativeExpressionContext p1;
		public Token Plus;
		public Token Minus;
		public MultiplicativeExpressionContext p2;
		public List<MultiplicativeExpressionContext> multiplicativeExpression() {
			return getRuleContexts(MultiplicativeExpressionContext.class);
		}
		public MultiplicativeExpressionContext multiplicativeExpression(int i) {
			return getRuleContext(MultiplicativeExpressionContext.class,i);
		}
		public List<TerminalNode> Plus() { return getTokens(myCompiler.Plus); }
		public TerminalNode Plus(int i) {
			return getToken(myCompiler.Plus, i);
		}
		public List<TerminalNode> Minus() { return getTokens(myCompiler.Minus); }
		public TerminalNode Minus(int i) {
			return getToken(myCompiler.Minus, i);
		}
		public AdditiveExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_additiveExpression; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitAdditiveExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AdditiveExpressionContext additiveExpression() throws RecognitionException {
		AdditiveExpressionContext _localctx = new AdditiveExpressionContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_additiveExpression);

				String result = null; boolean initialized = false; int optype = 0;
				((AdditiveExpressionContext)_localctx).code =  new ArrayList<>(); ((AdditiveExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error); ((AdditiveExpressionContext)_localctx).value =  null;
			
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(646);
			((AdditiveExpressionContext)_localctx).p1 = multiplicativeExpression();

						_localctx.code.addAll(((AdditiveExpressionContext)_localctx).p1.code);
						((AdditiveExpressionContext)_localctx).type =  ((AdditiveExpressionContext)_localctx).p1.type;
						((AdditiveExpressionContext)_localctx).value =  ((AdditiveExpressionContext)_localctx).p1.value;
						result = _localctx.value.name;
					
			setState(660);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,44,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(652);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case Plus:
						{
						setState(648);
						((AdditiveExpressionContext)_localctx).Plus = match(Plus);
						 optype = 1; 
						}
						break;
					case Minus:
						{
						setState(650);
						((AdditiveExpressionContext)_localctx).Minus = match(Minus);
						 optype = 2; 
						}
						break;
					default:
						throw new NoViableAltException(this);
					}

								if (!initialized) {
									if (!(_localctx.type instanceof PrimitiveType) ||
											_localctx.type.equals(new PrimitiveType(Primitive.Void)) ||
											_localctx.type.equals(new PrimitiveType(Primitive.Null)) ||
											_localctx.type.equals(new PrimitiveType(Primitive.Error)) ||
											_localctx.type.equals(new PrimitiveType(Primitive.Bool))) {
										error((((AdditiveExpressionContext)_localctx).p1!=null?(((AdditiveExpressionContext)_localctx).p1.start):null).getLine(), "The operater do not support the type " + _localctx.type);
										((AdditiveExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
									}
									if (_localctx.value.name.endsWith(".addr")) {
										// 如果是 pointer slot（endsWith .addr），先 load
										String tmp = newTmp(false);
										_localctx.code.add(tmp + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + _localctx.value.name);
										result = tmp;
									}
									initialized = true;
								}
							
					setState(655);
					((AdditiveExpressionContext)_localctx).p2 = multiplicativeExpression();

								_localctx.code.addAll(((AdditiveExpressionContext)_localctx).p2.code);
								var op = (optype == 1 ? ((AdditiveExpressionContext)_localctx).Plus : ((AdditiveExpressionContext)_localctx).Minus);
								if (!_localctx.type.equals(((AdditiveExpressionContext)_localctx).p2.type) && !_localctx.type.equals(new PrimitiveType(Primitive.Error))) {
									error((((AdditiveExpressionContext)_localctx).p2!=null?(((AdditiveExpressionContext)_localctx).p2.start):null).getLine(), "Type between operator " + op.getText() + " should be the same");
									((AdditiveExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
								} else if (!_localctx.type.equals(new PrimitiveType(Primitive.Error))) {
									if (((AdditiveExpressionContext)_localctx).p2.value.name.endsWith(".addr")) {
										// 如果是 pointer slot（endsWith .addr），先 load
										String tmp = newTmp(false);
										_localctx.code.add(tmp + " = load " + ((AdditiveExpressionContext)_localctx).p2.type.llvmType() + ", " + ((AdditiveExpressionContext)_localctx).p2.type.llvmType() + "* " + ((AdditiveExpressionContext)_localctx).p2.value.name);
										((AdditiveExpressionContext)_localctx).p2.value = new IRValue(tmp, ((AdditiveExpressionContext)_localctx).p2.type.llvmType());
									}
									String tmp = newTmp(false);
									if (optype == 1) {
										if (((PrimitiveType)_localctx.type).isInteger())
											_localctx.code.add(tmp + " = add " + _localctx.type.llvmType() + " " + result + ", " + ((AdditiveExpressionContext)_localctx).p2.value.name); // tmp = result + value
										else
											_localctx.code.add(tmp + " = fadd " + _localctx.type.llvmType() + " " + result + ", " + ((AdditiveExpressionContext)_localctx).p2.value.name); // tmp = result + value
									} else {
										if (((PrimitiveType)_localctx.type).isInteger())
											_localctx.code.add(tmp + " = sub " + _localctx.type.llvmType() + " " + result + ", " + ((AdditiveExpressionContext)_localctx).p2.value.name); // tmp = result - value
										else
											_localctx.code.add(tmp + " = fsub " + _localctx.type.llvmType() + " " + result + ", " + ((AdditiveExpressionContext)_localctx).p2.value.name); // tmp = result - value
									}
									result = tmp;
									((AdditiveExpressionContext)_localctx).type =  ((AdditiveExpressionContext)_localctx).p2.type;
									((AdditiveExpressionContext)_localctx).value =  new IRValue(result, _localctx.type.llvmType());
								}
							
					}
					} 
				}
				setState(662);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,44,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ShiftExpressionContext extends ParserRuleContext {
		public Type type;
		public IRValue value;
		public List<String> code;
		public AdditiveExpressionContext p1;
		public Token Shl;
		public Token Shr;
		public AdditiveExpressionContext p2;
		public List<AdditiveExpressionContext> additiveExpression() {
			return getRuleContexts(AdditiveExpressionContext.class);
		}
		public AdditiveExpressionContext additiveExpression(int i) {
			return getRuleContext(AdditiveExpressionContext.class,i);
		}
		public List<TerminalNode> Shl() { return getTokens(myCompiler.Shl); }
		public TerminalNode Shl(int i) {
			return getToken(myCompiler.Shl, i);
		}
		public List<TerminalNode> Shr() { return getTokens(myCompiler.Shr); }
		public TerminalNode Shr(int i) {
			return getToken(myCompiler.Shr, i);
		}
		public ShiftExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_shiftExpression; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitShiftExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ShiftExpressionContext shiftExpression() throws RecognitionException {
		ShiftExpressionContext _localctx = new ShiftExpressionContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_shiftExpression);

				String result = null; boolean initialized = false; int optype = 0;
				((ShiftExpressionContext)_localctx).code =  new ArrayList<>(); ((ShiftExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error); ((ShiftExpressionContext)_localctx).value =  null;
			
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(663);
			((ShiftExpressionContext)_localctx).p1 = additiveExpression();

						_localctx.code.addAll(((ShiftExpressionContext)_localctx).p1.code);
						((ShiftExpressionContext)_localctx).type =  ((ShiftExpressionContext)_localctx).p1.type;
						((ShiftExpressionContext)_localctx).value =  ((ShiftExpressionContext)_localctx).p1.value;
						result = _localctx.value.name;
					
			setState(677);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Shl || _la==Shr) {
				{
				{
				setState(669);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case Shl:
					{
					setState(665);
					((ShiftExpressionContext)_localctx).Shl = match(Shl);
					 optype = 1; 
					}
					break;
				case Shr:
					{
					setState(667);
					((ShiftExpressionContext)_localctx).Shr = match(Shr);
					 optype = 2; 
					}
					break;
				default:
					throw new NoViableAltException(this);
				}

							var op = (optype == 1 ? ((ShiftExpressionContext)_localctx).Shl : ((ShiftExpressionContext)_localctx).Shr);
							if (!initialized) {
								if (!(_localctx.type instanceof PrimitiveType) ||
										_localctx.type.equals(new PrimitiveType(Primitive.Void)) ||
										_localctx.type.equals(new PrimitiveType(Primitive.Null)) ||
										_localctx.type.equals(new PrimitiveType(Primitive.Error)) ||
										_localctx.type.equals(new PrimitiveType(Primitive.F32)) ||
										_localctx.type.equals(new PrimitiveType(Primitive.F64))) {
									error((((ShiftExpressionContext)_localctx).p1!=null?(((ShiftExpressionContext)_localctx).p1.start):null).getLine(), "The operater do not support the type " + _localctx.type);
									((ShiftExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
								}
								if (_localctx.value.name.endsWith(".addr")) {
									// 如果是 pointer slot（endsWith .addr），先 load
									String tmp = newTmp(false);
									_localctx.code.add(tmp + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + _localctx.value.name);
									result = tmp;
								}
								initialized = true;
							}
						
				setState(672);
				((ShiftExpressionContext)_localctx).p2 = additiveExpression();

							_localctx.code.addAll(((ShiftExpressionContext)_localctx).p2.code);
							if (!_localctx.type.equals(((ShiftExpressionContext)_localctx).p2.type) && !_localctx.type.equals(new PrimitiveType(Primitive.Error))) {
									error((((ShiftExpressionContext)_localctx).p2!=null?(((ShiftExpressionContext)_localctx).p2.start):null).getLine(), "Type between operator " + op.getText() + " should be the same");
									((ShiftExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							} else if (!_localctx.type.equals(new PrimitiveType(Primitive.Error))) {
								if (((ShiftExpressionContext)_localctx).p2.value.name.endsWith(".addr")) {
									// 如果是 pointer slot（endsWith .addr），先 load
									String tmp = newTmp(false);
									_localctx.code.add(tmp + " = load " + ((ShiftExpressionContext)_localctx).p2.type.llvmType() + ", " + ((ShiftExpressionContext)_localctx).p2.type.llvmType() + "* " + ((ShiftExpressionContext)_localctx).p2.value.name);
									((ShiftExpressionContext)_localctx).p2.value = new IRValue(tmp, ((ShiftExpressionContext)_localctx).p2.type.llvmType());
								}
								String tmp = newTmp(false);
								if (optype == 1) {
									_localctx.code.add(tmp + " = shl " + _localctx.type.llvmType() + " " + result + ", " + ((ShiftExpressionContext)_localctx).p2.value.name); // tmp = result << value
								} else {
									if (((PrimitiveType)_localctx.type).isSigned()) {
										_localctx.code.add(tmp + " = ashr " + _localctx.type.llvmType() + " " + result + ", " + ((ShiftExpressionContext)_localctx).p2.value.name); // tmp = result >> value
									} else {
										_localctx.code.add(tmp + " = lshr " + _localctx.type.llvmType() + " " + result + ", " + ((ShiftExpressionContext)_localctx).p2.value.name); // tmp = result >> value
									}
								}
								result = tmp;
								((ShiftExpressionContext)_localctx).type =  ((ShiftExpressionContext)_localctx).p2.type;
								((ShiftExpressionContext)_localctx).value =  new IRValue(result, _localctx.type.llvmType());
							}
						
				}
				}
				setState(679);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RelationalExpressionContext extends ParserRuleContext {
		public Type type;
		public IRValue value;
		public List<String> code;
		public ShiftExpressionContext p1;
		public Token Gt;
		public Token Gte;
		public Token Lt;
		public Token Lte;
		public ShiftExpressionContext p2;
		public List<ShiftExpressionContext> shiftExpression() {
			return getRuleContexts(ShiftExpressionContext.class);
		}
		public ShiftExpressionContext shiftExpression(int i) {
			return getRuleContext(ShiftExpressionContext.class,i);
		}
		public List<TerminalNode> Gt() { return getTokens(myCompiler.Gt); }
		public TerminalNode Gt(int i) {
			return getToken(myCompiler.Gt, i);
		}
		public List<TerminalNode> Gte() { return getTokens(myCompiler.Gte); }
		public TerminalNode Gte(int i) {
			return getToken(myCompiler.Gte, i);
		}
		public List<TerminalNode> Lt() { return getTokens(myCompiler.Lt); }
		public TerminalNode Lt(int i) {
			return getToken(myCompiler.Lt, i);
		}
		public List<TerminalNode> Lte() { return getTokens(myCompiler.Lte); }
		public TerminalNode Lte(int i) {
			return getToken(myCompiler.Lte, i);
		}
		public RelationalExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_relationalExpression; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitRelationalExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RelationalExpressionContext relationalExpression() throws RecognitionException {
		RelationalExpressionContext _localctx = new RelationalExpressionContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_relationalExpression);

				String result = null; boolean initialized = false; int optype = 0;
				((RelationalExpressionContext)_localctx).code =  new ArrayList<>(); ((RelationalExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error); ((RelationalExpressionContext)_localctx).value =  null;
			
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(680);
			((RelationalExpressionContext)_localctx).p1 = shiftExpression();

						_localctx.code.addAll(((RelationalExpressionContext)_localctx).p1.code);
						((RelationalExpressionContext)_localctx).type =  ((RelationalExpressionContext)_localctx).p1.type;
						((RelationalExpressionContext)_localctx).value =  ((RelationalExpressionContext)_localctx).p1.value;
						result = _localctx.value.name;
					
			setState(698);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 82)) & ~0x3f) == 0 && ((1L << (_la - 82)) & 15L) != 0)) {
				{
				{
				setState(690);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case Gt:
					{
					setState(682);
					((RelationalExpressionContext)_localctx).Gt = match(Gt);
					 optype = 1; 
					}
					break;
				case Gte:
					{
					setState(684);
					((RelationalExpressionContext)_localctx).Gte = match(Gte);
					 optype = 2; 
					}
					break;
				case Lt:
					{
					setState(686);
					((RelationalExpressionContext)_localctx).Lt = match(Lt);
					 optype = 3; 
					}
					break;
				case Lte:
					{
					setState(688);
					((RelationalExpressionContext)_localctx).Lte = match(Lte);
					 optype = 4; 
					}
					break;
				default:
					throw new NoViableAltException(this);
				}

							var op = (optype == 1 ? ((RelationalExpressionContext)_localctx).Gt : (optype == 2 ? ((RelationalExpressionContext)_localctx).Gte : (optype == 3 ? ((RelationalExpressionContext)_localctx).Lt : ((RelationalExpressionContext)_localctx).Lte)));
							if (!initialized) {
								if (!(_localctx.type instanceof PrimitiveType) ||
										_localctx.type.equals(new PrimitiveType(Primitive.Void)) ||
										_localctx.type.equals(new PrimitiveType(Primitive.Null)) ||
										_localctx.type.equals(new PrimitiveType(Primitive.Error))) {
									error((((RelationalExpressionContext)_localctx).p1!=null?(((RelationalExpressionContext)_localctx).p1.start):null).getLine(), "The operater do not support the type " + _localctx.type);
									((RelationalExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
								}
								if (_localctx.value.name.endsWith(".addr")) {
									// 如果是 pointer slot（endsWith .addr），先 load
									String tmp = newTmp(false);
									_localctx.code.add(tmp + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + _localctx.value.name);
									result = tmp;
								}
								initialized = true;
							}
						
				setState(693);
				((RelationalExpressionContext)_localctx).p2 = shiftExpression();

							_localctx.code.addAll(((RelationalExpressionContext)_localctx).p2.code);
							if (!_localctx.type.equals(((RelationalExpressionContext)_localctx).p2.type) && !_localctx.type.equals(new PrimitiveType(Primitive.Error))) {
								error((((RelationalExpressionContext)_localctx).p2!=null?(((RelationalExpressionContext)_localctx).p2.start):null).getLine(), "Type between operator " + op.getText() + " should be the same");
								((RelationalExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							} else if (!_localctx.type.equals(new PrimitiveType(Primitive.Error))) {
								if (((RelationalExpressionContext)_localctx).p2.value.name.endsWith(".addr")) {
									// 如果是 pointer slot（endsWith .addr），先 load
									String tmp = newTmp(false);
									_localctx.code.add(tmp + " = load " + ((RelationalExpressionContext)_localctx).p2.type.llvmType() + ", " + ((RelationalExpressionContext)_localctx).p2.type.llvmType() + "* " + ((RelationalExpressionContext)_localctx).p2.value.name);
									((RelationalExpressionContext)_localctx).p2.value = new IRValue(tmp, ((RelationalExpressionContext)_localctx).p2.type.llvmType());
								}
								String tmp = newTmp(false);
								if (_localctx.type instanceof PrimitiveType && ((PrimitiveType)_localctx.type).isInteger()) {
									if (((PrimitiveType)_localctx.type).isSigned())
										_localctx.code.add(tmp + " = icmp " + (optype == 1 ? "sgt " : (optype == 2 ? "sge " : (optype == 3 ? "slt " : "sle "))) +
											_localctx.type.llvmType() + " " + result + ", " + ((RelationalExpressionContext)_localctx).p2.value.name); // tmp = result op value
									else
										_localctx.code.add(tmp + " = icmp " + (optype == 1 ? "ugt " : (optype == 2 ? "uge " : (optype == 3 ? "ult " : "ule "))) +
											_localctx.type.llvmType() + " " + result + ", " + ((RelationalExpressionContext)_localctx).p2.value.name); // tmp = result op value
								}
								else
									_localctx.code.add(tmp + " = fcmp " + (optype == 1 ? "ugt " : (optype == 2 ? "uge " : (optype == 3 ? "ult " : "ule "))) +
										_localctx.type.llvmType() + " " + result + ", " + ((RelationalExpressionContext)_localctx).p2.value.name); // tmp = result op value
								result = tmp;
								((RelationalExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Bool);
								((RelationalExpressionContext)_localctx).value =  new IRValue(result, new PrimitiveType(Primitive.Bool).llvmType());
							}
						
				}
				}
				setState(700);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EqualityExpressionContext extends ParserRuleContext {
		public Type type;
		public IRValue value;
		public List<String> code;
		public RelationalExpressionContext p1;
		public Token op1;
		public Token op2;
		public RelationalExpressionContext p2;
		public List<RelationalExpressionContext> relationalExpression() {
			return getRuleContexts(RelationalExpressionContext.class);
		}
		public RelationalExpressionContext relationalExpression(int i) {
			return getRuleContext(RelationalExpressionContext.class,i);
		}
		public List<TerminalNode> Eq() { return getTokens(myCompiler.Eq); }
		public TerminalNode Eq(int i) {
			return getToken(myCompiler.Eq, i);
		}
		public List<TerminalNode> Neq() { return getTokens(myCompiler.Neq); }
		public TerminalNode Neq(int i) {
			return getToken(myCompiler.Neq, i);
		}
		public EqualityExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_equalityExpression; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitEqualityExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EqualityExpressionContext equalityExpression() throws RecognitionException {
		EqualityExpressionContext _localctx = new EqualityExpressionContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_equalityExpression);

				String result = null; boolean initialized = false; int optype = 0;
				((EqualityExpressionContext)_localctx).code =  new ArrayList<>(); ((EqualityExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error); ((EqualityExpressionContext)_localctx).value =  null;
			
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(701);
			((EqualityExpressionContext)_localctx).p1 = relationalExpression();

						_localctx.code.addAll(((EqualityExpressionContext)_localctx).p1.code);
						((EqualityExpressionContext)_localctx).type =  ((EqualityExpressionContext)_localctx).p1.type;
						((EqualityExpressionContext)_localctx).value =  ((EqualityExpressionContext)_localctx).p1.value;
						result = _localctx.value.name;
					
			setState(715);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Eq || _la==Neq) {
				{
				{
				setState(707);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case Eq:
					{
					setState(703);
					((EqualityExpressionContext)_localctx).op1 = match(Eq);
					 optype = 1; 
					}
					break;
				case Neq:
					{
					setState(705);
					((EqualityExpressionContext)_localctx).op2 = match(Neq);
					 optype = 2; 
					}
					break;
				default:
					throw new NoViableAltException(this);
				}

							var op = (optype == 1 ? ((EqualityExpressionContext)_localctx).op1 : ((EqualityExpressionContext)_localctx).op2);
							if (!initialized) {
								if (!(_localctx.type instanceof PrimitiveType) ||
										_localctx.type.equals(new PrimitiveType(Primitive.Void)) ||
										_localctx.type.equals(new PrimitiveType(Primitive.Null)) ||
										_localctx.type.equals(new PrimitiveType(Primitive.Error))) {
									error((((EqualityExpressionContext)_localctx).p1!=null?(((EqualityExpressionContext)_localctx).p1.start):null).getLine(), "The operater do not support the type " + _localctx.type);
									((EqualityExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
								}
								initialized = true;
								if (_localctx.value.name.endsWith(".addr")) {
									// 如果是 pointer slot（endsWith .addr），先 load
									String tmp = newTmp(false);
									_localctx.code.add(tmp + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + _localctx.value.name);
									result = tmp;
								}
							}
						
				setState(710);
				((EqualityExpressionContext)_localctx).p2 = relationalExpression();

							_localctx.code.addAll(((EqualityExpressionContext)_localctx).p2.code);
							if (!_localctx.type.equals(((EqualityExpressionContext)_localctx).p2.type)) {
								error((((EqualityExpressionContext)_localctx).p2!=null?(((EqualityExpressionContext)_localctx).p2.start):null).getLine(), "Type between operator " + op.getText() + " should be the same");
								((EqualityExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							} else if (!_localctx.type.equals(new PrimitiveType(Primitive.Error))) {
								if (((EqualityExpressionContext)_localctx).p2.value.name.endsWith(".addr")) {
									// 如果是 pointer slot（endsWith .addr），先 load
									String tmp = newTmp(false);
									_localctx.code.add(tmp + " = load " + ((EqualityExpressionContext)_localctx).p2.type.llvmType() + ", " + ((EqualityExpressionContext)_localctx).p2.type.llvmType() + "* " + ((EqualityExpressionContext)_localctx).p2.value.name);
									((EqualityExpressionContext)_localctx).p2.value = new IRValue(tmp, ((EqualityExpressionContext)_localctx).p2.type.llvmType());
								}
								String tmp = newTmp(false);
								if (_localctx.type instanceof PrimitiveType) {
									if (((PrimitiveType)_localctx.type).isInteger())
										_localctx.code.add(tmp + " = icmp " + (optype == 1 ? "eq " : "ne ") + _localctx.type.llvmType() + " " + result + ", " + ((EqualityExpressionContext)_localctx).p2.value.name); // tmp = result op value
									else // float
										_localctx.code.add(tmp + " = fcmp " + (optype == 1 ? "ueq " : "une ") + _localctx.type.llvmType() + " " + result + ", " + ((EqualityExpressionContext)_localctx).p2.value.name); // tmp = result op value
								}
								result = tmp;
								((EqualityExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Bool);
								((EqualityExpressionContext)_localctx).value =  new IRValue(result, new PrimitiveType(Primitive.Bool).llvmType());
							}
						
				}
				}
				setState(717);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AndExpressionContext extends ParserRuleContext {
		public Type type;
		public IRValue value;
		public List<String> code;
		public EqualityExpressionContext p1;
		public Token op;
		public EqualityExpressionContext p2;
		public List<EqualityExpressionContext> equalityExpression() {
			return getRuleContexts(EqualityExpressionContext.class);
		}
		public EqualityExpressionContext equalityExpression(int i) {
			return getRuleContext(EqualityExpressionContext.class,i);
		}
		public List<TerminalNode> And() { return getTokens(myCompiler.And); }
		public TerminalNode And(int i) {
			return getToken(myCompiler.And, i);
		}
		public AndExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_andExpression; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitAndExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AndExpressionContext andExpression() throws RecognitionException {
		AndExpressionContext _localctx = new AndExpressionContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_andExpression);

				String result = null; boolean initialized = false;
				((AndExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error); ((AndExpressionContext)_localctx).value =  null; ((AndExpressionContext)_localctx).code =  new ArrayList<>();
			
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(718);
			((AndExpressionContext)_localctx).p1 = equalityExpression();

						_localctx.code.addAll(((AndExpressionContext)_localctx).p1.code);
						((AndExpressionContext)_localctx).type =  ((AndExpressionContext)_localctx).p1.type;
						((AndExpressionContext)_localctx).value =  ((AndExpressionContext)_localctx).p1.value;
						result = _localctx.value.name;
					
			setState(727);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,51,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(720);
					((AndExpressionContext)_localctx).op = match(And);

								if (!initialized) {
									if (!(_localctx.type instanceof PrimitiveType) ||
												_localctx.type.equals(new PrimitiveType(Primitive.Void)) ||
												_localctx.type.equals(new PrimitiveType(Primitive.Null)) ||
												_localctx.type.equals(new PrimitiveType(Primitive.F32)) ||
												_localctx.type.equals(new PrimitiveType(Primitive.F64))) {
										error((((AndExpressionContext)_localctx).p1!=null?(((AndExpressionContext)_localctx).p1.start):null).getLine(), "The operater do not support the type " + _localctx.type);
										((AndExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
									}
									initialized = true;
									if (_localctx.value.name.endsWith(".addr")) {
										// 如果是 pointer slot（endsWith .addr），先 load
										String tmp = newTmp(false);
										_localctx.code.add(tmp + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + _localctx.value.name);
										result = tmp;
									}
								}
							
					setState(722);
					((AndExpressionContext)_localctx).p2 = equalityExpression();

								_localctx.code.addAll(((AndExpressionContext)_localctx).p2.code);
								if (!_localctx.type.equals(((AndExpressionContext)_localctx).p2.type)) {
									error((((AndExpressionContext)_localctx).p2!=null?(((AndExpressionContext)_localctx).p2.start):null).getLine(), "Type between operator " + ((AndExpressionContext)_localctx).op.getText() + " should be the same");
									((AndExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
								} else if (!_localctx.type.equals(new PrimitiveType(Primitive.Error))) {
									if (((AndExpressionContext)_localctx).p2.value.name.endsWith(".addr")) {
										// 如果是 pointer slot（endsWith .addr），先 load
										String tmp = newTmp(false);
										_localctx.code.add(tmp + " = load " + ((AndExpressionContext)_localctx).p2.type.llvmType() + ", " + ((AndExpressionContext)_localctx).p2.type.llvmType() + "* " + ((AndExpressionContext)_localctx).p2.value.name);
										((AndExpressionContext)_localctx).p2.value = new IRValue(tmp, ((AndExpressionContext)_localctx).p2.type.llvmType());
									}
									String tmp = newTmp(false);
									_localctx.code.add(tmp + " = and " + _localctx.type.llvmType() + " " + result + ", " + ((AndExpressionContext)_localctx).p2.value.name); // tmp = result | value
									result = tmp;
									((AndExpressionContext)_localctx).value =  new IRValue(result, _localctx.type.llvmType());
								}
							
					}
					} 
				}
				setState(729);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,51,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class XorExpressionContext extends ParserRuleContext {
		public Type type;
		public IRValue value;
		public List<String> code;
		public AndExpressionContext p1;
		public Token op;
		public AndExpressionContext p2;
		public List<AndExpressionContext> andExpression() {
			return getRuleContexts(AndExpressionContext.class);
		}
		public AndExpressionContext andExpression(int i) {
			return getRuleContext(AndExpressionContext.class,i);
		}
		public List<TerminalNode> Xor() { return getTokens(myCompiler.Xor); }
		public TerminalNode Xor(int i) {
			return getToken(myCompiler.Xor, i);
		}
		public XorExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_xorExpression; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitXorExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final XorExpressionContext xorExpression() throws RecognitionException {
		XorExpressionContext _localctx = new XorExpressionContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_xorExpression);
		 String result = null; boolean initialized = false; ((XorExpressionContext)_localctx).code =  new ArrayList<>(); 
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(730);
			((XorExpressionContext)_localctx).p1 = andExpression();

						_localctx.code.addAll(((XorExpressionContext)_localctx).p1.code);
						((XorExpressionContext)_localctx).type =  ((XorExpressionContext)_localctx).p1.type;
						((XorExpressionContext)_localctx).value =  ((XorExpressionContext)_localctx).p1.value;
						result = _localctx.value.name;
					
			setState(739);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Xor) {
				{
				{
				setState(732);
				((XorExpressionContext)_localctx).op = match(Xor);

							if (!initialized) {
								if (!(_localctx.type instanceof PrimitiveType) ||
											_localctx.type.equals(new PrimitiveType(Primitive.Void)) ||
											_localctx.type.equals(new PrimitiveType(Primitive.Null)) ||
											_localctx.type.equals(new PrimitiveType(Primitive.F32)) ||
											_localctx.type.equals(new PrimitiveType(Primitive.F64))) {
									error((((XorExpressionContext)_localctx).p1!=null?(((XorExpressionContext)_localctx).p1.start):null).getLine(), "The operater do not support the type " + _localctx.type);
									((XorExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
								}
								initialized = true;
								if (_localctx.value.name.endsWith(".addr")) {
									// 如果是 pointer slot（endsWith .addr），先 load
									String tmp = newTmp(false);
									_localctx.code.add(tmp + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + _localctx.value.name);
									result = tmp;
								}
							}
						
				setState(734);
				((XorExpressionContext)_localctx).p2 = andExpression();

							_localctx.code.addAll(((XorExpressionContext)_localctx).p2.code);
							if (!_localctx.type.equals(((XorExpressionContext)_localctx).p2.type)) {
								error((((XorExpressionContext)_localctx).p2!=null?(((XorExpressionContext)_localctx).p2.start):null).getLine(), "Type between operator " + ((XorExpressionContext)_localctx).op.getText() + " should be the same");
								((XorExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							} else if (!_localctx.type.equals(new PrimitiveType(Primitive.Error))) {
								if (((XorExpressionContext)_localctx).p2.value.name.endsWith(".addr")) {
									// 如果是 pointer slot（endsWith .addr），先 load
									String tmp = newTmp(false);
									_localctx.code.add(tmp + " = load " + ((XorExpressionContext)_localctx).p2.type.llvmType() + ", " + ((XorExpressionContext)_localctx).p2.type.llvmType() + "* " + ((XorExpressionContext)_localctx).p2.value.name);
									((XorExpressionContext)_localctx).p2.value = new IRValue(tmp, ((XorExpressionContext)_localctx).p2.type.llvmType());
								}
								String tmp = newTmp(false);
								_localctx.code.add(tmp + " = xor " + _localctx.type.llvmType() + " " + result + ", " + ((XorExpressionContext)_localctx).p2.value.name); // tmp = result | value
								result = tmp;
								((XorExpressionContext)_localctx).value =  new IRValue(result, _localctx.type.llvmType());
							}
						
				}
				}
				setState(741);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OrExpressionContext extends ParserRuleContext {
		public Type type;
		public IRValue value;
		public List<String> code;
		public XorExpressionContext p1;
		public Token op;
		public XorExpressionContext p2;
		public List<XorExpressionContext> xorExpression() {
			return getRuleContexts(XorExpressionContext.class);
		}
		public XorExpressionContext xorExpression(int i) {
			return getRuleContext(XorExpressionContext.class,i);
		}
		public List<TerminalNode> Or() { return getTokens(myCompiler.Or); }
		public TerminalNode Or(int i) {
			return getToken(myCompiler.Or, i);
		}
		public OrExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_orExpression; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitOrExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OrExpressionContext orExpression() throws RecognitionException {
		OrExpressionContext _localctx = new OrExpressionContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_orExpression);
		 String result = null; boolean initialized = false; ((OrExpressionContext)_localctx).code =  new ArrayList<>(); 
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(742);
			((OrExpressionContext)_localctx).p1 = xorExpression();

						_localctx.code.addAll(((OrExpressionContext)_localctx).p1.code);
						((OrExpressionContext)_localctx).type =  ((OrExpressionContext)_localctx).p1.type;
						((OrExpressionContext)_localctx).value =  ((OrExpressionContext)_localctx).p1.value;
						result = _localctx.value.name;
					
			setState(751);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Or) {
				{
				{
				setState(744);
				((OrExpressionContext)_localctx).op = match(Or);

							if (!initialized) {
								if (!(_localctx.type instanceof PrimitiveType) ||
											_localctx.type.equals(new PrimitiveType(Primitive.Void)) ||
											_localctx.type.equals(new PrimitiveType(Primitive.Null)) ||
											_localctx.type.equals(new PrimitiveType(Primitive.F32)) ||
											_localctx.type.equals(new PrimitiveType(Primitive.F64))) {
									error((((OrExpressionContext)_localctx).p1!=null?(((OrExpressionContext)_localctx).p1.start):null).getLine(), "The operater do not support the type " + _localctx.type);
									((OrExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
								}
								initialized = true;
								if (_localctx.value.name.endsWith(".addr")) {
									// 如果是 pointer slot（endsWith .addr），先 load
									String tmp = newTmp(false);
									_localctx.code.add(tmp + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + _localctx.value.name);
									result = tmp;
								}
							}
						
				setState(746);
				((OrExpressionContext)_localctx).p2 = xorExpression();

							_localctx.code.addAll(((OrExpressionContext)_localctx).p2.code);
							if (!_localctx.type.equals(((OrExpressionContext)_localctx).p2.type)) {
								error((((OrExpressionContext)_localctx).p2!=null?(((OrExpressionContext)_localctx).p2.start):null).getLine(), "Type between operator " + ((OrExpressionContext)_localctx).op.getText() + " should be the same");
								((OrExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							} else if (!_localctx.type.equals(new PrimitiveType(Primitive.Error))) {
								if (((OrExpressionContext)_localctx).p2.value.name.endsWith(".addr")) {
									// 如果是 pointer slot（endsWith .addr），先 load
									String tmp = newTmp(false);
									_localctx.code.add(tmp + " = load " + ((OrExpressionContext)_localctx).p2.type.llvmType() + ", " + ((OrExpressionContext)_localctx).p2.type.llvmType() + "* " + ((OrExpressionContext)_localctx).p2.value.name);
									((OrExpressionContext)_localctx).p2.value = new IRValue(tmp, ((OrExpressionContext)_localctx).p2.type.llvmType());
								}
								String tmp = newTmp(false);
								_localctx.code.add(tmp + " = or " + _localctx.type.llvmType() + " " + result + ", " + ((OrExpressionContext)_localctx).p2.value.name); // tmp = result | value
								result = tmp;
								((OrExpressionContext)_localctx).value =  new IRValue(result, _localctx.type.llvmType());
							}
						
				}
				}
				setState(753);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LogicAndExpressionContext extends ParserRuleContext {
		public Type type;
		public IRValue value;
		public List<String> code;
		public OrExpressionContext p1;
		public Token op;
		public OrExpressionContext p2;
		public List<OrExpressionContext> orExpression() {
			return getRuleContexts(OrExpressionContext.class);
		}
		public OrExpressionContext orExpression(int i) {
			return getRuleContext(OrExpressionContext.class,i);
		}
		public List<TerminalNode> AndAnd() { return getTokens(myCompiler.AndAnd); }
		public TerminalNode AndAnd(int i) {
			return getToken(myCompiler.AndAnd, i);
		}
		public LogicAndExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_logicAndExpression; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitLogicAndExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LogicAndExpressionContext logicAndExpression() throws RecognitionException {
		LogicAndExpressionContext _localctx = new LogicAndExpressionContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_logicAndExpression);
		 String result = null; boolean initialized = false; ((LogicAndExpressionContext)_localctx).code =  new ArrayList<>(); 
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(754);
			((LogicAndExpressionContext)_localctx).p1 = orExpression();

						_localctx.code.addAll(((LogicAndExpressionContext)_localctx).p1.code);
						((LogicAndExpressionContext)_localctx).type =  ((LogicAndExpressionContext)_localctx).p1.type;
						((LogicAndExpressionContext)_localctx).value =  ((LogicAndExpressionContext)_localctx).p1.value;
						result = _localctx.value.name;
					
			setState(763);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==AndAnd) {
				{
				{
				setState(756);
				((LogicAndExpressionContext)_localctx).op = match(AndAnd);

							if (!initialized) {
								if (!(_localctx.type instanceof PrimitiveType) ||
											_localctx.type.equals(new PrimitiveType(Primitive.Void)) ||
											_localctx.type.equals(new PrimitiveType(Primitive.Null)) ||
											_localctx.type.equals(new PrimitiveType(Primitive.F32)) ||
											_localctx.type.equals(new PrimitiveType(Primitive.F64))) {
									error((((LogicAndExpressionContext)_localctx).p1!=null?(((LogicAndExpressionContext)_localctx).p1.start):null).getLine(), "The operater do not support the type " + _localctx.type);
									((LogicAndExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
								} else {
									if (_localctx.value.name.endsWith(".addr")) {
										// 如果是 pointer slot（endsWith .addr），先 load
										String tmp = newTmp(false);
										_localctx.code.add(tmp + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + _localctx.value.name);
										((LogicAndExpressionContext)_localctx).value =  new IRValue(tmp, _localctx.type.llvmType());
									}
									if (!_localctx.type.equals(new PrimitiveType(Primitive.Bool))) {
										result = newTmp(false);
										_localctx.code.add(result + " = icmp ne " + _localctx.type.llvmType() + " " + _localctx.value.name + ", 0"); // result = (p1 != 0)
										((LogicAndExpressionContext)_localctx).value =  new IRValue(result, new PrimitiveType(Primitive.Bool).llvmType());
										((LogicAndExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Bool);
									}
								}
								initialized = true;
							}
						
				setState(758);
				((LogicAndExpressionContext)_localctx).p2 = orExpression();

							_localctx.code.addAll(((LogicAndExpressionContext)_localctx).p2.code);
							if (!(((LogicAndExpressionContext)_localctx).p2.type instanceof PrimitiveType) ||
									((LogicAndExpressionContext)_localctx).p2.type.equals(new PrimitiveType(Primitive.Void)) ||
									((LogicAndExpressionContext)_localctx).p2.type.equals(new PrimitiveType(Primitive.Null)) ||
									((LogicAndExpressionContext)_localctx).p2.type.equals(new PrimitiveType(Primitive.F32)) ||
									((LogicAndExpressionContext)_localctx).p2.type.equals(new PrimitiveType(Primitive.F64))) {
								error((((LogicAndExpressionContext)_localctx).p1!=null?(((LogicAndExpressionContext)_localctx).p1.start):null).getLine(), "The operater do not support the type " + _localctx.type);
								((LogicAndExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							} else if (!_localctx.type.equals(new PrimitiveType(Primitive.Error)) &&
													!((LogicAndExpressionContext)_localctx).p2.type.equals(new PrimitiveType(Primitive.Error))) {
								if (((LogicAndExpressionContext)_localctx).p2.value.name.endsWith(".addr")) {
									// 如果是 pointer slot（endsWith .addr），先 load
									String tmp = newTmp(false);
									_localctx.code.add(tmp + " = load " + ((LogicAndExpressionContext)_localctx).p2.type.llvmType() + ", " + ((LogicAndExpressionContext)_localctx).p2.type.llvmType() + "* " + ((LogicAndExpressionContext)_localctx).p2.value.name);
									((LogicAndExpressionContext)_localctx).p2.value = new IRValue(tmp, ((LogicAndExpressionContext)_localctx).p2.type.llvmType());
								}
								String tmp = newTmp(false);
								if (((LogicAndExpressionContext)_localctx).p2.type.equals(new PrimitiveType(Primitive.Bool))) {
									_localctx.code.add(tmp + " = and i1 " + result + ", " + ((LogicAndExpressionContext)_localctx).p2.value.name); // result = result & p2
								} else {
									String ttmp = newTmp(false);
									_localctx.code.add(ttmp + " = icmp ne " + ((LogicAndExpressionContext)_localctx).p2.type.llvmType() + " " + ((LogicAndExpressionContext)_localctx).p2.value.name + ", 0"); // ttmp = (p2 != 0)
									_localctx.code.add(tmp + " = and i1 " + result + ", " + ttmp); // result = result & ttmp
								}
								result = tmp;
								((LogicAndExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Bool);
								((LogicAndExpressionContext)_localctx).value =  new IRValue(result, new PrimitiveType(Primitive.Bool).llvmType());
							}
						
				}
				}
				setState(765);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LogicOrExpressionContext extends ParserRuleContext {
		public Type type;
		public IRValue value;
		public List<String> code;
		public LogicAndExpressionContext p1;
		public Token op;
		public LogicAndExpressionContext p2;
		public List<LogicAndExpressionContext> logicAndExpression() {
			return getRuleContexts(LogicAndExpressionContext.class);
		}
		public LogicAndExpressionContext logicAndExpression(int i) {
			return getRuleContext(LogicAndExpressionContext.class,i);
		}
		public List<TerminalNode> OrOr() { return getTokens(myCompiler.OrOr); }
		public TerminalNode OrOr(int i) {
			return getToken(myCompiler.OrOr, i);
		}
		public LogicOrExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_logicOrExpression; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitLogicOrExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LogicOrExpressionContext logicOrExpression() throws RecognitionException {
		LogicOrExpressionContext _localctx = new LogicOrExpressionContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_logicOrExpression);

				String result = null;
				boolean initialized = false;
				((LogicOrExpressionContext)_localctx).code =  new ArrayList<>();
			
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(766);
			((LogicOrExpressionContext)_localctx).p1 = logicAndExpression();

						_localctx.code.addAll(((LogicOrExpressionContext)_localctx).p1.code);
						((LogicOrExpressionContext)_localctx).type =  ((LogicOrExpressionContext)_localctx).p1.type;
						((LogicOrExpressionContext)_localctx).value =  ((LogicOrExpressionContext)_localctx).p1.value;
						result = _localctx.value.name;
					
			setState(775);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==OrOr) {
				{
				{
				setState(768);
				((LogicOrExpressionContext)_localctx).op = match(OrOr);

							if (!initialized) {
								if (!(_localctx.type instanceof PrimitiveType) ||
											_localctx.type.equals(new PrimitiveType(Primitive.Void)) ||
											_localctx.type.equals(new PrimitiveType(Primitive.Null)) ||
											_localctx.type.equals(new PrimitiveType(Primitive.F32)) ||
											_localctx.type.equals(new PrimitiveType(Primitive.F64))) {
									error((((LogicOrExpressionContext)_localctx).p1!=null?(((LogicOrExpressionContext)_localctx).p1.start):null).getLine(), "The operater do not support the type " + _localctx.type);
									((LogicOrExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
								} else {
									if (_localctx.value.name.endsWith(".addr")) {
										// 如果是 pointer slot（endsWith .addr），先 load
										String tmp = newTmp(false);
										_localctx.code.add(tmp + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + _localctx.value.name);
										((LogicOrExpressionContext)_localctx).value =  new IRValue(tmp, _localctx.type.llvmType());
									}
									if (!_localctx.type.equals(new PrimitiveType(Primitive.Bool))) { // if not bool, use icmp change it to bool
										result = newTmp(false);
										_localctx.code.add(result + " = icmp ne " + _localctx.type.llvmType() + " " + _localctx.value.name + ", 0"); // result = (p1 != 0)
										((LogicOrExpressionContext)_localctx).value =  new IRValue(result, new PrimitiveType(Primitive.Bool).llvmType());
									}
								}
								initialized = true;
							}
						
				setState(770);
				((LogicOrExpressionContext)_localctx).p2 = logicAndExpression();

							_localctx.code.addAll(((LogicOrExpressionContext)_localctx).p2.code);
							if (!(((LogicOrExpressionContext)_localctx).p2.type instanceof PrimitiveType) ||
									((LogicOrExpressionContext)_localctx).p2.type.equals(new PrimitiveType(Primitive.Void)) ||
									((LogicOrExpressionContext)_localctx).p2.type.equals(new PrimitiveType(Primitive.Null)) ||
									((LogicOrExpressionContext)_localctx).p2.type.equals(new PrimitiveType(Primitive.F32)) ||
									((LogicOrExpressionContext)_localctx).p2.type.equals(new PrimitiveType(Primitive.F64))) {
								error((((LogicOrExpressionContext)_localctx).p1!=null?(((LogicOrExpressionContext)_localctx).p1.start):null).getLine(), "The operater do not support the type " + _localctx.type);
								((LogicOrExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							} else if (!_localctx.type.equals(new PrimitiveType(Primitive.Error)) &&
													!((LogicOrExpressionContext)_localctx).p2.type.equals(new PrimitiveType(Primitive.Error))) {
								if (((LogicOrExpressionContext)_localctx).p2.value.name.endsWith(".addr")) {
									// 如果是 pointer slot（endsWith .addr），先 load
									String tmp = newTmp(false);
									_localctx.code.add(tmp + " = load " + ((LogicOrExpressionContext)_localctx).p2.type.llvmType() + ", " + ((LogicOrExpressionContext)_localctx).p2.type.llvmType() + "* " + ((LogicOrExpressionContext)_localctx).p2.value.name);
									((LogicOrExpressionContext)_localctx).p2.value = new IRValue(tmp, ((LogicOrExpressionContext)_localctx).p2.type.llvmType());
								}
								String tmp = newTmp(false);
								if (((LogicOrExpressionContext)_localctx).p2.type.equals(new PrimitiveType(Primitive.Bool))) {
									_localctx.code.add(tmp + " = or i1 " + result + ", " + ((LogicOrExpressionContext)_localctx).p2.value.name); // tmp = result | p2
								} else {
									String ttmp = newTmp(false);
									_localctx.code.add(ttmp + " = icmp ne " + ((LogicOrExpressionContext)_localctx).p2.type.llvmType() + " " + ((LogicOrExpressionContext)_localctx).p2.value.name + ", 0"); // ttmp = (p2 != 0)
									_localctx.code.add(tmp + " = or i1 " + result + ", " + ttmp); // tmp = result | ttmp
								}
								result = tmp;
								((LogicOrExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Bool);
								((LogicOrExpressionContext)_localctx).value =  new IRValue(result, new PrimitiveType(Primitive.Bool).llvmType());
							}
						
				}
				}
				setState(777);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConditionalExpressionContext extends ParserRuleContext {
		public Type type;
		public IRValue value;
		public List<String> code;
		public LogicOrExpressionContext lg;
		public ExpressionContext exp;
		public ConditionalExpressionContext op;
		public TerminalNode Question() { return getToken(myCompiler.Question, 0); }
		public TerminalNode Colon() { return getToken(myCompiler.Colon, 0); }
		public LogicOrExpressionContext logicOrExpression() {
			return getRuleContext(LogicOrExpressionContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ConditionalExpressionContext conditionalExpression() {
			return getRuleContext(ConditionalExpressionContext.class,0);
		}
		public ConditionalExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_conditionalExpression; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitConditionalExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConditionalExpressionContext conditionalExpression() throws RecognitionException {
		ConditionalExpressionContext _localctx = new ConditionalExpressionContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_conditionalExpression);

				String trueLabel = null, falseLabel = null, endLabel = null;
				((ConditionalExpressionContext)_localctx).code =  new ArrayList<>();
				((ConditionalExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
				((ConditionalExpressionContext)_localctx).value =  new IRValue("error", "error");
			
		try {
			setState(790);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,56,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(778);
				((ConditionalExpressionContext)_localctx).lg = logicOrExpression();

						_localctx.code.addAll(((ConditionalExpressionContext)_localctx).lg.code);
						Type lgt = ((ConditionalExpressionContext)_localctx).lg.type;
						if (!(lgt.equals(new PrimitiveType(Primitive.I16)) ||
									lgt.equals(new PrimitiveType(Primitive.I32)) ||
									lgt.equals(new PrimitiveType(Primitive.I64)) ||
									lgt.equals(new PrimitiveType(Primitive.U16)) ||
									lgt.equals(new PrimitiveType(Primitive.U32)) ||
									lgt.equals(new PrimitiveType(Primitive.U64)) ||
									lgt.equals(new PrimitiveType(Primitive.Bool)))) {
							error((((ConditionalExpressionContext)_localctx).lg!=null?(((ConditionalExpressionContext)_localctx).lg.start):null).getLine(), "Type of condition should be [integers, bool], not " + lgt);
						} else {
							// generate IR code for conditional expression and return value
							String label = newLabel();
							trueLabel = label + ".true";
							falseLabel = label + ".false";
							endLabel = label + ".end";
							if (((ConditionalExpressionContext)_localctx).lg.value.name.endsWith(".addr")) {
								// if the value is a pointer, we need to load the value first
								String tmp = newTmp(false);
								_localctx.code.add(tmp + " = load " + ((ConditionalExpressionContext)_localctx).lg.type.llvmType() + ", " + ((ConditionalExpressionContext)_localctx).lg.type.llvmType() + "* " + ((ConditionalExpressionContext)_localctx).lg.value.name);
								((ConditionalExpressionContext)_localctx).lg.value = new IRValue(tmp, ((ConditionalExpressionContext)_localctx).lg.type.llvmType());
							}
							if (((ConditionalExpressionContext)_localctx).lg.type.equals(new PrimitiveType(Primitive.Bool))) {
								// if bool, use br directly
								_localctx.code.add("br i1 " + ((ConditionalExpressionContext)_localctx).lg.value.name + ", label %" + trueLabel + ", label %" + falseLabel);
							} else {
								// if not bool, use icmp to compare
								System.out.println("Conditional expression type: " + ((ConditionalExpressionContext)_localctx).lg.type);
								System.out.println("Conditional expression value: " + ((ConditionalExpressionContext)_localctx).lg.value.name);
								String tmp = newTmp(false);
								_localctx.code.add(tmp + " = icmp ne " + ((ConditionalExpressionContext)_localctx).lg.type.llvmType() + " " + ((ConditionalExpressionContext)_localctx).lg.value.name + ", 0");
								_localctx.code.add("br i1 " + tmp + ", label %" + trueLabel + ", label %" + falseLabel);
							}
							_localctx.code.add(trueLabel + ":");
						}
					
				setState(780);
				match(Question);
				setState(781);
				((ConditionalExpressionContext)_localctx).exp = expression();

						_localctx.code.addAll(((ConditionalExpressionContext)_localctx).exp.code);
						if (((ConditionalExpressionContext)_localctx).exp.type.llvmType() == null) {
							warning((((ConditionalExpressionContext)_localctx).exp!=null?(((ConditionalExpressionContext)_localctx).exp.start):null).getLine(), "do not support conditional expression type " + ((ConditionalExpressionContext)_localctx).exp.type);
							System.exit(0);
						}
						if (((ConditionalExpressionContext)_localctx).exp.value.name.endsWith(".addr")) {
							// if the value is a pointer, we need to load the value first
							String tmp = newTmp(false);
							_localctx.code.add(tmp + " = load " + ((ConditionalExpressionContext)_localctx).exp.type.llvmType() + ", " + ((ConditionalExpressionContext)_localctx).exp.type.llvmType() + "* " + ((ConditionalExpressionContext)_localctx).exp.value.name);
							((ConditionalExpressionContext)_localctx).exp.value = new IRValue(tmp, ((ConditionalExpressionContext)_localctx).exp.type.llvmType());
						}
						_localctx.code.add("br label %" + endLabel);
						_localctx.code.add(falseLabel + ":");
					
				setState(783);
				match(Colon);
				setState(784);
				((ConditionalExpressionContext)_localctx).op = conditionalExpression();

						_localctx.code.addAll(((ConditionalExpressionContext)_localctx).op.code);
						if (!((ConditionalExpressionContext)_localctx).exp.type.equals(((ConditionalExpressionContext)_localctx).op.type)) {
							error((((ConditionalExpressionContext)_localctx).exp!=null?(((ConditionalExpressionContext)_localctx).exp.start):null).getLine(), "Type of conditional expression mismatch: " + ((ConditionalExpressionContext)_localctx).exp.type + " v.s. " + ((ConditionalExpressionContext)_localctx).op.type);
						}
						if (((ConditionalExpressionContext)_localctx).op.value.name.endsWith(".addr")) {
							// if the value is a pointer, we need to load the value first
							String tmp = newTmp(false);
							_localctx.code.add(tmp + " = load " + ((ConditionalExpressionContext)_localctx).op.type.llvmType() + ", " + ((ConditionalExpressionContext)_localctx).op.type.llvmType() + "* " + ((ConditionalExpressionContext)_localctx).op.value.name);
							((ConditionalExpressionContext)_localctx).op.value = new IRValue(tmp, ((ConditionalExpressionContext)_localctx).op.type.llvmType());
						}
						((ConditionalExpressionContext)_localctx).type =  ((ConditionalExpressionContext)_localctx).op.type;
						_localctx.code.add("br label %" + endLabel);
						_localctx.code.add(endLabel + ":");
						String result = newTmp(false) + ".phi";
						((ConditionalExpressionContext)_localctx).value =  new IRValue(result, _localctx.type.llvmType());
						_localctx.code.add(result + " = phi " + _localctx.type.llvmType() + " [" + ((ConditionalExpressionContext)_localctx).exp.value.name + ", %" + trueLabel + "], [" + ((ConditionalExpressionContext)_localctx).op.value.name + ", %" + falseLabel + "]");
					
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(787);
				((ConditionalExpressionContext)_localctx).lg = logicOrExpression();
				 _localctx.code.addAll(((ConditionalExpressionContext)_localctx).lg.code); ((ConditionalExpressionContext)_localctx).type =  ((ConditionalExpressionContext)_localctx).lg.type; ((ConditionalExpressionContext)_localctx).value =  ((ConditionalExpressionContext)_localctx).lg.value; 
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentExpressionContext extends ParserRuleContext {
		public Type type;
		public IRValue value;
		public List<String> code;
		public PostfixExpressionContext p;
		public Token op1;
		public Token op2;
		public Token op3;
		public Token op4;
		public Token op5;
		public Token op6;
		public Token op7;
		public Token op8;
		public Token op9;
		public Token op10;
		public Token op11;
		public ExpressionContext exp;
		public PostfixExpressionContext postfixExpression() {
			return getRuleContext(PostfixExpressionContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode Assign() { return getToken(myCompiler.Assign, 0); }
		public TerminalNode AssignAdd() { return getToken(myCompiler.AssignAdd, 0); }
		public TerminalNode AssignAnd() { return getToken(myCompiler.AssignAnd, 0); }
		public TerminalNode AssignDiv() { return getToken(myCompiler.AssignDiv, 0); }
		public TerminalNode AssignMod() { return getToken(myCompiler.AssignMod, 0); }
		public TerminalNode AssignMul() { return getToken(myCompiler.AssignMul, 0); }
		public TerminalNode AssignOr() { return getToken(myCompiler.AssignOr, 0); }
		public TerminalNode AssignSL() { return getToken(myCompiler.AssignSL, 0); }
		public TerminalNode AssignSr() { return getToken(myCompiler.AssignSr, 0); }
		public TerminalNode AssignSub() { return getToken(myCompiler.AssignSub, 0); }
		public TerminalNode AssignXor() { return getToken(myCompiler.AssignXor, 0); }
		public AssignmentExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignmentExpression; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitAssignmentExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentExpressionContext assignmentExpression() throws RecognitionException {
		AssignmentExpressionContext _localctx = new AssignmentExpressionContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_assignmentExpression);

				int optype = 0;
				((AssignmentExpressionContext)_localctx).code =  new ArrayList<>();
				((AssignmentExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
				((AssignmentExpressionContext)_localctx).value =  new IRValue("error", "error"); 
			
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(792);
			((AssignmentExpressionContext)_localctx).p = postfixExpression();
			 _localctx.code.addAll(((AssignmentExpressionContext)_localctx).p.code); 
			setState(816);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Assign:
				{
				setState(794);
				((AssignmentExpressionContext)_localctx).op1 = match(Assign);
				 optype = 1; 
				}
				break;
			case AssignAdd:
				{
				setState(796);
				((AssignmentExpressionContext)_localctx).op2 = match(AssignAdd);
				 optype = 2; 
				}
				break;
			case AssignAnd:
				{
				setState(798);
				((AssignmentExpressionContext)_localctx).op3 = match(AssignAnd);
				 optype = 3; 
				}
				break;
			case AssignDiv:
				{
				setState(800);
				((AssignmentExpressionContext)_localctx).op4 = match(AssignDiv);
				 optype = 4; 
				}
				break;
			case AssignMod:
				{
				setState(802);
				((AssignmentExpressionContext)_localctx).op5 = match(AssignMod);
				 optype = 5; 
				}
				break;
			case AssignMul:
				{
				setState(804);
				((AssignmentExpressionContext)_localctx).op6 = match(AssignMul);
				 optype = 6; 
				}
				break;
			case AssignOr:
				{
				setState(806);
				((AssignmentExpressionContext)_localctx).op7 = match(AssignOr);
				 optype = 7; 
				}
				break;
			case AssignSL:
				{
				setState(808);
				((AssignmentExpressionContext)_localctx).op8 = match(AssignSL);
				 optype = 8; 
				}
				break;
			case AssignSr:
				{
				setState(810);
				((AssignmentExpressionContext)_localctx).op9 = match(AssignSr);
				 optype = 9; 
				}
				break;
			case AssignSub:
				{
				setState(812);
				((AssignmentExpressionContext)_localctx).op10 = match(AssignSub);
				 optype = 10; 
				}
				break;
			case AssignXor:
				{
				setState(814);
				((AssignmentExpressionContext)_localctx).op11 = match(AssignXor);
				 optype = 11; 
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(818);
			((AssignmentExpressionContext)_localctx).exp = expression();

					_localctx.code.addAll(((AssignmentExpressionContext)_localctx).exp.code);
					// type checking
					var op = (optype == 1 ? ((AssignmentExpressionContext)_localctx).op1 :
											(optype == 2 ? ((AssignmentExpressionContext)_localctx).op2 : 
											(optype == 3 ? ((AssignmentExpressionContext)_localctx).op3 : 
											(optype == 4 ? ((AssignmentExpressionContext)_localctx).op4 : 
											(optype == 5 ? ((AssignmentExpressionContext)_localctx).op5 : 
											(optype == 6 ? ((AssignmentExpressionContext)_localctx).op6 : 
											(optype == 7 ? ((AssignmentExpressionContext)_localctx).op7 : 
											(optype == 8 ? ((AssignmentExpressionContext)_localctx).op8 : 
											(optype == 9 ? ((AssignmentExpressionContext)_localctx).op9 : 
											(optype == 10 ? ((AssignmentExpressionContext)_localctx).op10 : ((AssignmentExpressionContext)_localctx).op11))))))))));
						if (!((AssignmentExpressionContext)_localctx).p.type.equals(((AssignmentExpressionContext)_localctx).exp.type) && 
								!((AssignmentExpressionContext)_localctx).p.type.equals(new PrimitiveType(Primitive.Error)) && 
								!((AssignmentExpressionContext)_localctx).exp.type.equals(new PrimitiveType(Primitive.Error))) {
								error(op.getLine(), "Type between operator " + op.getText() + " should be the same");
								((AssignmentExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
						}	else {
							((AssignmentExpressionContext)_localctx).type =  ((AssignmentExpressionContext)_localctx).p.type;
						}
						
						// generate IR code for assignment
						if (_localctx.type.llvmType() == null) {
							warning((((AssignmentExpressionContext)_localctx).p!=null?(((AssignmentExpressionContext)_localctx).p.start):null).getLine(), "do not support assignment expression type " + _localctx.type);
							System.exit(0);
						}
						String name = ((AssignmentExpressionContext)_localctx).p.value.name;
						if (optype == 1) { // Assign
							if (((AssignmentExpressionContext)_localctx).exp.value.name.endsWith("addr")) {
								// if the expression is a pointer, we need to load the value first
								String tmp = newTmp(false);
								_localctx.code.add(tmp + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + ((AssignmentExpressionContext)_localctx).exp.value.name);
								((AssignmentExpressionContext)_localctx).exp.value = new IRValue(tmp, _localctx.type.llvmType());
							}
							_localctx.code.add("store " + _localctx.type.llvmType() + " " + ((AssignmentExpressionContext)_localctx).exp.value.name + ", " + _localctx.type.llvmType() + "* " + name + ", align " + _localctx.type.alignment());
							((AssignmentExpressionContext)_localctx).value =  new IRValue(((AssignmentExpressionContext)_localctx).exp.value.name, _localctx.type.llvmType());
						} else if (optype == 2) { // AssignAdd (intgers, floating point)
							if (!(_localctx.type instanceof PrimitiveType) || (
									!((PrimitiveType)_localctx.type).isInteger() &&
									!((PrimitiveType)_localctx.type).isFloatingPoint())) {
								error((((AssignmentExpressionContext)_localctx).p!=null?(((AssignmentExpressionContext)_localctx).p.start):null).getLine(), "The operator do not support the type " + _localctx.type);
								((AssignmentExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							} else {
								String tmp1 = newTmp(false);
								_localctx.code.add(tmp1 + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + name + ", align " + _localctx.type.alignment());
								String tmp2 = newTmp(false);
								if (((PrimitiveType)_localctx.type).isFloatingPoint()) {
									_localctx.code.add(tmp2 + " = fadd " + _localctx.type.llvmType() + " " + tmp1 + ", " + ((AssignmentExpressionContext)_localctx).exp.value.name);
								} else {
									_localctx.code.add(tmp2 + " = add " + _localctx.type.llvmType() + " " + tmp1 + ", " + ((AssignmentExpressionContext)_localctx).exp.value.name);
								}
								_localctx.code.add("store " + _localctx.type.llvmType() + " " + tmp2 + ", " + _localctx.type.llvmType() + "* " + name + ", align " + _localctx.type.alignment());
								((AssignmentExpressionContext)_localctx).value =  new IRValue(tmp2, _localctx.type.llvmType());
							}
						} else if (optype == 3) { // AssignAnd
							if (!(_localctx.type instanceof PrimitiveType) || (
									!((PrimitiveType)_localctx.type).isInteger() &&
									!((PrimitiveType)_localctx.type).isBool())) {
								error((((AssignmentExpressionContext)_localctx).p!=null?(((AssignmentExpressionContext)_localctx).p.start):null).getLine(), "The operator do not support the type " + _localctx.type);
								((AssignmentExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							} else {
								String tmp1 = newTmp(false);
								_localctx.code.add(tmp1 + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + name + ", align " + _localctx.type.alignment());
								String tmp2 = newTmp(false);
								_localctx.code.add(tmp2 + " = and " + _localctx.type.llvmType() + " " + tmp1 + ", " + ((AssignmentExpressionContext)_localctx).exp.value.name);
								_localctx.code.add("store " + _localctx.type.llvmType() + " " + tmp2 + ", " + _localctx.type.llvmType() + "* " + name + ", align " + _localctx.type.alignment());
								((AssignmentExpressionContext)_localctx).value =  new IRValue(tmp2, _localctx.type.llvmType());
							}
						} else if (optype == 4) { // AssignDiv
							if (!(_localctx.type instanceof PrimitiveType) || (
									!((PrimitiveType)_localctx.type).isInteger() &&
									!((PrimitiveType)_localctx.type).isFloatingPoint())) {
								error((((AssignmentExpressionContext)_localctx).p!=null?(((AssignmentExpressionContext)_localctx).p.start):null).getLine(), "The operator do not support the type " + _localctx.type);
								((AssignmentExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							} else {
								String tmp1 = newTmp(false);
								_localctx.code.add(tmp1 + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + name + ", align " + _localctx.type.alignment());
								String tmp2 = newTmp(false);
								if (((PrimitiveType)_localctx.type).isFloatingPoint()) {
									_localctx.code.add(tmp2 + " = fdiv " + _localctx.type.llvmType() + " " + tmp1 + ", " + ((AssignmentExpressionContext)_localctx).exp.value.name);
								} else if (((PrimitiveType)_localctx.type).isSigned()) {
									_localctx.code.add(tmp2 + " = sdiv " + _localctx.type.llvmType() + " " + tmp1 + ", " + ((AssignmentExpressionContext)_localctx).exp.value.name);
								} else {
									_localctx.code.add(tmp2 + " = udiv " + _localctx.type.llvmType() + " " + tmp1 + ", " + ((AssignmentExpressionContext)_localctx).exp.value.name);
								}
								_localctx.code.add("store " + _localctx.type.llvmType() + " " + tmp2 + ", " + _localctx.type.llvmType() + "* " + name + ", align " + _localctx.type.alignment());
								((AssignmentExpressionContext)_localctx).value =  new IRValue(tmp2, _localctx.type.llvmType());
							}
						} else if (optype == 5) { // AssignMod
							if (!(_localctx.type instanceof PrimitiveType) || 
									!((PrimitiveType)_localctx.type).isInteger()) {
								error((((AssignmentExpressionContext)_localctx).p!=null?(((AssignmentExpressionContext)_localctx).p.start):null).getLine(), "The operator do not support the type " + _localctx.type);
								((AssignmentExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							} else {
								String tmp1 = newTmp(false);
								_localctx.code.add(tmp1 + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + name + ", align " + _localctx.type.alignment());
								String tmp2 = newTmp(false);
								if (((PrimitiveType)_localctx.type).isSigned()) {
									_localctx.code.add(tmp2 + " = srem " + _localctx.type.llvmType() + " " + tmp1 + ", " + ((AssignmentExpressionContext)_localctx).exp.value.name);
								} else {
									_localctx.code.add(tmp2 + " = urem " + _localctx.type.llvmType() + " " + tmp1 + ", " + ((AssignmentExpressionContext)_localctx).exp.value.name);
								}
								_localctx.code.add("store "+_localctx.type.llvmType()+" "+tmp2+", "+_localctx.type.llvmType()+"* "+name+", align "+_localctx.type.alignment());
								((AssignmentExpressionContext)_localctx).value =  new IRValue(tmp2, _localctx.type.llvmType());
							}
						} else if (optype == 6) { // AssignMul
							if (!(_localctx.type instanceof PrimitiveType) || (
									!((PrimitiveType)_localctx.type).isInteger() &&
									!((PrimitiveType)_localctx.type).isFloatingPoint())) {
								error((((AssignmentExpressionContext)_localctx).p!=null?(((AssignmentExpressionContext)_localctx).p.start):null).getLine(), "The operator do not support the type " + _localctx.type);
								((AssignmentExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							} else {
								String tmp1 = newTmp(false);
								_localctx.code.add(tmp1 + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + name + ", align " + _localctx.type.alignment());
								String tmp2 = newTmp(false);
								if (((PrimitiveType)_localctx.type).isFloatingPoint()) {
									_localctx.code.add(tmp2 + " = fmul " + _localctx.type.llvmType() + " " + tmp1 + ", " + ((AssignmentExpressionContext)_localctx).exp.value.name);
								} else {
									_localctx.code.add(tmp2 + " = mul " + _localctx.type.llvmType() + " " + tmp1 + ", " + ((AssignmentExpressionContext)_localctx).exp.value.name);
								}
								_localctx.code.add("store " + _localctx.type.llvmType() + " " + tmp2 + ", " + _localctx.type.llvmType() + "* " + name + ", align " + _localctx.type.alignment());
								((AssignmentExpressionContext)_localctx).value =  new IRValue(tmp2, _localctx.type.llvmType());
							}
						} else if (optype == 7) { // AssignOr
							if (!(_localctx.type instanceof PrimitiveType) || (
									!((PrimitiveType)_localctx.type).isInteger() &&
									!((PrimitiveType)_localctx.type).isBool())) {
								error((((AssignmentExpressionContext)_localctx).p!=null?(((AssignmentExpressionContext)_localctx).p.start):null).getLine(), "The operator do not support the type " + _localctx.type);
								((AssignmentExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							} else {
								String tmp1 = newTmp(false);
								_localctx.code.add(tmp1 + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + name + ", align " + _localctx.type.alignment());
								String tmp2 = newTmp(false);
								_localctx.code.add(tmp2 + " = or " + _localctx.type.llvmType() + " " + tmp1 + ", " + ((AssignmentExpressionContext)_localctx).exp.value.name);
								_localctx.code.add("store " + _localctx.type.llvmType() + " " + tmp2 + ", " + _localctx.type.llvmType() + "* " + name + ", align " + _localctx.type.alignment());
								((AssignmentExpressionContext)_localctx).value =  new IRValue(tmp2, _localctx.type.llvmType());
							}
						} else if (optype == 8) { // AssignSL
							if (!(_localctx.type instanceof PrimitiveType) ||
									!((PrimitiveType)_localctx.type).isInteger()) {
								error((((AssignmentExpressionContext)_localctx).p!=null?(((AssignmentExpressionContext)_localctx).p.start):null).getLine(), "The operator do not support the type " + _localctx.type);
								((AssignmentExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							} else {
								String tmp1 = newTmp(false);
								_localctx.code.add(tmp1 + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + name + ", align " + _localctx.type.alignment());
								String tmp2 = newTmp(false);
								_localctx.code.add(tmp2 + " = shl " + _localctx.type.llvmType() + " " + tmp1 + ", " + ((AssignmentExpressionContext)_localctx).exp.value.name);
								_localctx.code.add("store " + _localctx.type.llvmType() + " " + tmp2 + ", " + _localctx.type.llvmType() + "* " + name + ", align " + _localctx.type.alignment());
								((AssignmentExpressionContext)_localctx).value =  new IRValue(tmp2, _localctx.type.llvmType());
							}
						} else if (optype == 9) { // AssignSr
							if (!(_localctx.type instanceof PrimitiveType) ||
									!((PrimitiveType)_localctx.type).isInteger()) {
								error((((AssignmentExpressionContext)_localctx).p!=null?(((AssignmentExpressionContext)_localctx).p.start):null).getLine(), "The operator do not support the type " + _localctx.type);
								((AssignmentExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							} else {
								String tmp1 = newTmp(false);
								_localctx.code.add(tmp1+ " = load"  +" "+_localctx.type.llvmType()+", "+_localctx.type.llvmType()+"* "+name+", align "+_localctx.type.alignment());
								String tmp2 = newTmp(false);
								if (((PrimitiveType)_localctx.type).isSigned()) {
									_localctx.code.add(tmp2 + " = ashr " + _localctx.type.llvmType() + " " + tmp1 + ", " + ((AssignmentExpressionContext)_localctx).exp.value.name);
								} else {
									_localctx.code.add(tmp2 + " = lshr " + _localctx.type.llvmType() + " " + tmp1 + ", " + ((AssignmentExpressionContext)_localctx).exp.value.name);
								}
								_localctx.code.add("store "+_localctx.type.llvmType()+" "+tmp2+", "+_localctx.type.llvmType()+"* "+name+", align "+_localctx.type.alignment());
								((AssignmentExpressionContext)_localctx).value =  new IRValue(tmp2, _localctx.type.llvmType());
							}
						} else if (optype == 10) { // AssignSub
							if (!(_localctx.type instanceof PrimitiveType) || (
									!((PrimitiveType)_localctx.type).isInteger() &&
									!((PrimitiveType)_localctx.type).isFloatingPoint())) {
								error((((AssignmentExpressionContext)_localctx).p!=null?(((AssignmentExpressionContext)_localctx).p.start):null).getLine(), "The operator do not support the type " + _localctx.type);
								((AssignmentExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							} else {
								String tmp1 = newTmp(false);
								_localctx.code.add(tmp1+ " = load"  +" "+_localctx.type.llvmType()+", "+_localctx.type.llvmType()+"* "+name+", align "+_localctx.type.alignment());
								String tmp2 = newTmp(false);
								_localctx.code.add(tmp2 + " = sub " + _localctx.type.llvmType() + " " + tmp1 + ", " + ((AssignmentExpressionContext)_localctx).exp.value.name);
								_localctx.code.add("store " + _localctx.type.llvmType() + " " + tmp2 + ", " + _localctx.type.llvmType() + "* " + name + ", align " + _localctx.type.alignment());
								((AssignmentExpressionContext)_localctx).value =  new IRValue(tmp2, _localctx.type.llvmType());
							}
						} else if (optype == 11) { // AssignXor
							if (!(_localctx.type instanceof PrimitiveType) || (
									!((PrimitiveType)_localctx.type).isInteger() &&
									!((PrimitiveType)_localctx.type).isBool())) {
								error((((AssignmentExpressionContext)_localctx).p!=null?(((AssignmentExpressionContext)_localctx).p.start):null).getLine(), "The operator do not support the type " + _localctx.type);
								((AssignmentExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							} else {
								String tmp1 = newTmp(false);
								_localctx.code.add(tmp1 + " = load " + _localctx.type.llvmType() + ", " + _localctx.type.llvmType() + "* " + name + ", align " + _localctx.type.alignment());
								String tmp2 = newTmp(false);
								_localctx.code.add(tmp2 + " = xor " + _localctx.type.llvmType() + " " + tmp1 + ", " + ((AssignmentExpressionContext)_localctx).exp.value.name);
								_localctx.code.add("store " + _localctx.type.llvmType() + " " + tmp2 + ", " + _localctx.type.llvmType() + "* " + name + ", align " + _localctx.type.alignment());
								((AssignmentExpressionContext)_localctx).value =  new IRValue(tmp2, _localctx.type.llvmType());
							}
						} else {
							error(op.getLine(), "Unknown assignment operator " + op.getText());
							((AssignmentExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
							((AssignmentExpressionContext)_localctx).value =  new IRValue("error", _localctx.type.llvmType());
						}
					
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public Type type;
		public IRValue value;
		public List<String> code;
		public ConditionalExpressionContext p;
		public ConditionalExpressionContext conditionalExpression() {
			return getRuleContext(ConditionalExpressionContext.class,0);
		}
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof myCompilerVisitor ) return ((myCompilerVisitor<? extends T>)visitor).visitExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_expression);

				((ExpressionContext)_localctx).type =  new PrimitiveType(Primitive.Error);
				((ExpressionContext)_localctx).value =  new IRValue("error", _localctx.type.llvmType());
				((ExpressionContext)_localctx).code =  new ArrayList<>();
			
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(821);
			((ExpressionContext)_localctx).p = conditionalExpression();
			 _localctx.code.addAll(((ExpressionContext)_localctx).p.code); ((ExpressionContext)_localctx).type =  ((ExpressionContext)_localctx).p.type; ((ExpressionContext)_localctx).value =  ((ExpressionContext)_localctx).p.value; 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001b\u0339\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007\'\u0002"+
		"(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007,\u0002"+
		"-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u00021\u00071\u0002"+
		"2\u00072\u0001\u0000\u0001\u0000\u0001\u0000\u0003\u0000j\b\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0004"+
		"\u0001r\b\u0001\u000b\u0001\f\u0001s\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002|\b\u0002\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0003\u0004\u0097\b\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0004\u0005\u009e\b\u0005\u000b\u0005\f\u0005\u009f\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0004\u0006\u00ab\b\u0006\u000b\u0006\f"+
		"\u0006\u00ac\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0003\u0007\u00bb\b\u0007\u0001\u0007\u0001\u0007\u0005\u0007"+
		"\u00bf\b\u0007\n\u0007\f\u0007\u00c2\t\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0003\u0007\u00c8\b\u0007\u0001\u0007\u0003\u0007\u00cb"+
		"\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0003"+
		"\t\u00e4\b\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0003\n\u00ec"+
		"\b\n\u0001\n\u0001\n\u0001\n\u0003\n\u00f1\b\n\u0001\n\u0001\n\u0001\n"+
		"\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000b\u0100\b\u000b\n"+
		"\u000b\f\u000b\u0103\t\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0003\f\u010b\b\f\u0001\f\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0005\r\u0116\b\r\n\r\f\r\u0119\t\r\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u0121"+
		"\b\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0005"+
		"\u0010\u012e\b\u0010\n\u0010\f\u0010\u0131\t\u0010\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0003\u0011\u0136\b\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0005\u0011\u013e\b\u0011\n\u0011"+
		"\f\u0011\u0141\t\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0003\u0011\u0148\b\u0011\u0001\u0012\u0001\u0012\u0004\u0012"+
		"\u014c\b\u0012\u000b\u0012\f\u0012\u014d\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0003"+
		"\u0013\u017c\b\u0013\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0005\u0014\u0186\b\u0014\n"+
		"\u0014\f\u0014\u0189\t\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001"+
		"\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0003\u0015\u0199"+
		"\b\u0015\u0001\u0015\u0001\u0015\u0001\u0016\u0001\u0016\u0001\u0016\u0001"+
		"\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0003\u0019\u01c1\b\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0003\u0019\u01c8\b\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0003\u0019\u01d4\b\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u001a\u0001\u001a\u0001"+
		"\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0003\u001a\u01e1"+
		"\b\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0003"+
		"\u001a\u01e8\b\u001a\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0001\u001b\u0003\u001b\u01fc\b\u001b\u0001\u001c\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001"+
		"\u001e\u0001\u001e\u0001\u001e\u0001\u001f\u0001\u001f\u0001\u001f\u0003"+
		"\u001f\u020c\b\u001f\u0001\u001f\u0001\u001f\u0001 \u0001 \u0001 \u0001"+
		" \u0003 \u0214\b \u0001 \u0001 \u0001 \u0001!\u0001!\u0001!\u0001!\u0001"+
		"!\u0001!\u0003!\u021f\b!\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001"+
		"\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0003\"\u022e"+
		"\b\"\u0001#\u0001#\u0001#\u0001#\u0001#\u0001$\u0001$\u0001$\u0001$\u0001"+
		"$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001"+
		"$\u0005$\u0244\b$\n$\f$\u0247\t$\u0001%\u0001%\u0001%\u0001%\u0001%\u0001"+
		"%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001"+
		"%\u0003%\u0259\b%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001"+
		"%\u0001%\u0001%\u0001%\u0001%\u0003%\u0267\b%\u0001%\u0001%\u0001%\u0001"+
		"%\u0001%\u0001%\u0001%\u0001%\u0001%\u0003%\u0272\b%\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0003&\u027c\b&\u0001&\u0001&\u0001"+
		"&\u0001&\u0005&\u0282\b&\n&\f&\u0285\t&\u0001\'\u0001\'\u0001\'\u0001"+
		"\'\u0001\'\u0001\'\u0003\'\u028d\b\'\u0001\'\u0001\'\u0001\'\u0001\'\u0005"+
		"\'\u0293\b\'\n\'\f\'\u0296\t\'\u0001(\u0001(\u0001(\u0001(\u0001(\u0001"+
		"(\u0003(\u029e\b(\u0001(\u0001(\u0001(\u0001(\u0005(\u02a4\b(\n(\f(\u02a7"+
		"\t(\u0001)\u0001)\u0001)\u0001)\u0001)\u0001)\u0001)\u0001)\u0001)\u0001"+
		")\u0003)\u02b3\b)\u0001)\u0001)\u0001)\u0001)\u0005)\u02b9\b)\n)\f)\u02bc"+
		"\t)\u0001*\u0001*\u0001*\u0001*\u0001*\u0001*\u0003*\u02c4\b*\u0001*\u0001"+
		"*\u0001*\u0001*\u0005*\u02ca\b*\n*\f*\u02cd\t*\u0001+\u0001+\u0001+\u0001"+
		"+\u0001+\u0001+\u0001+\u0005+\u02d6\b+\n+\f+\u02d9\t+\u0001,\u0001,\u0001"+
		",\u0001,\u0001,\u0001,\u0001,\u0005,\u02e2\b,\n,\f,\u02e5\t,\u0001-\u0001"+
		"-\u0001-\u0001-\u0001-\u0001-\u0001-\u0005-\u02ee\b-\n-\f-\u02f1\t-\u0001"+
		".\u0001.\u0001.\u0001.\u0001.\u0001.\u0001.\u0005.\u02fa\b.\n.\f.\u02fd"+
		"\t.\u0001/\u0001/\u0001/\u0001/\u0001/\u0001/\u0001/\u0005/\u0306\b/\n"+
		"/\f/\u0309\t/\u00010\u00010\u00010\u00010\u00010\u00010\u00010\u00010"+
		"\u00010\u00010\u00010\u00010\u00030\u0317\b0\u00011\u00011\u00011\u0001"+
		"1\u00011\u00011\u00011\u00011\u00011\u00011\u00011\u00011\u00011\u0001"+
		"1\u00011\u00011\u00011\u00011\u00011\u00011\u00011\u00011\u00011\u0001"+
		"1\u00031\u0331\b1\u00011\u00011\u00011\u00012\u00012\u00012\u00012\u0000"+
		"\u00003\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018"+
		"\u001a\u001c\u001e \"$&(*,.02468:<>@BDFHJLNPRTVXZ\\^`bd\u0000\u0001\u0001"+
		"\u0000XY\u0377\u0000i\u0001\u0000\u0000\u0000\u0002q\u0001\u0000\u0000"+
		"\u0000\u0004{\u0001\u0000\u0000\u0000\u0006}\u0001\u0000\u0000\u0000\b"+
		"\u0096\u0001\u0000\u0000\u0000\n\u0098\u0001\u0000\u0000\u0000\f\u00a5"+
		"\u0001\u0000\u0000\u0000\u000e\u00b2\u0001\u0000\u0000\u0000\u0010\u00d1"+
		"\u0001\u0000\u0000\u0000\u0012\u00e3\u0001\u0000\u0000\u0000\u0014\u00e5"+
		"\u0001\u0000\u0000\u0000\u0016\u00f7\u0001\u0000\u0000\u0000\u0018\u0104"+
		"\u0001\u0000\u0000\u0000\u001a\u010f\u0001\u0000\u0000\u0000\u001c\u0120"+
		"\u0001\u0000\u0000\u0000\u001e\u0122\u0001\u0000\u0000\u0000 \u0127\u0001"+
		"\u0000\u0000\u0000\"\u0135\u0001\u0000\u0000\u0000$\u014b\u0001\u0000"+
		"\u0000\u0000&\u017b\u0001\u0000\u0000\u0000(\u017d\u0001\u0000\u0000\u0000"+
		"*\u018d\u0001\u0000\u0000\u0000,\u019c\u0001\u0000\u0000\u0000.\u01a4"+
		"\u0001\u0000\u0000\u00000\u01ad\u0001\u0000\u0000\u00002\u01b8\u0001\u0000"+
		"\u0000\u00004\u01e7\u0001\u0000\u0000\u00006\u01fb\u0001\u0000\u0000\u0000"+
		"8\u01fd\u0001\u0000\u0000\u0000:\u0201\u0001\u0000\u0000\u0000<\u0205"+
		"\u0001\u0000\u0000\u0000>\u020b\u0001\u0000\u0000\u0000@\u0213\u0001\u0000"+
		"\u0000\u0000B\u0218\u0001\u0000\u0000\u0000D\u022d\u0001\u0000\u0000\u0000"+
		"F\u022f\u0001\u0000\u0000\u0000H\u0245\u0001\u0000\u0000\u0000J\u0271"+
		"\u0001\u0000\u0000\u0000L\u0273\u0001\u0000\u0000\u0000N\u0286\u0001\u0000"+
		"\u0000\u0000P\u0297\u0001\u0000\u0000\u0000R\u02a8\u0001\u0000\u0000\u0000"+
		"T\u02bd\u0001\u0000\u0000\u0000V\u02ce\u0001\u0000\u0000\u0000X\u02da"+
		"\u0001\u0000\u0000\u0000Z\u02e6\u0001\u0000\u0000\u0000\\\u02f2\u0001"+
		"\u0000\u0000\u0000^\u02fe\u0001\u0000\u0000\u0000`\u0316\u0001\u0000\u0000"+
		"\u0000b\u0318\u0001\u0000\u0000\u0000d\u0335\u0001\u0000\u0000\u0000f"+
		"g\u0003\u0002\u0001\u0000gh\u0006\u0000\uffff\uffff\u0000hj\u0001\u0000"+
		"\u0000\u0000if\u0001\u0000\u0000\u0000ij\u0001\u0000\u0000\u0000jk\u0001"+
		"\u0000\u0000\u0000kl\u0005\u0000\u0000\u0001lm\u0006\u0000\uffff\uffff"+
		"\u0000m\u0001\u0001\u0000\u0000\u0000no\u0003\u0004\u0002\u0000op\u0006"+
		"\u0001\uffff\uffff\u0000pr\u0001\u0000\u0000\u0000qn\u0001\u0000\u0000"+
		"\u0000rs\u0001\u0000\u0000\u0000sq\u0001\u0000\u0000\u0000st\u0001\u0000"+
		"\u0000\u0000t\u0003\u0001\u0000\u0000\u0000uv\u0003\u0014\n\u0000vw\u0006"+
		"\u0002\uffff\uffff\u0000w|\u0001\u0000\u0000\u0000xy\u0003\u001e\u000f"+
		"\u0000yz\u0006\u0002\uffff\uffff\u0000z|\u0001\u0000\u0000\u0000{u\u0001"+
		"\u0000\u0000\u0000{x\u0001\u0000\u0000\u0000|\u0005\u0001\u0000\u0000"+
		"\u0000}~\u0003\b\u0004\u0000~\u007f\u0006\u0003\uffff\uffff\u0000\u007f"+
		"\u0007\u0001\u0000\u0000\u0000\u0080\u0081\u0005!\u0000\u0000\u0081\u0097"+
		"\u0006\u0004\uffff\uffff\u0000\u0082\u0083\u0005\"\u0000\u0000\u0083\u0097"+
		"\u0006\u0004\uffff\uffff\u0000\u0084\u0085\u0005\u001f\u0000\u0000\u0085"+
		"\u0097\u0006\u0004\uffff\uffff\u0000\u0086\u0087\u0005 \u0000\u0000\u0087"+
		"\u0097\u0006\u0004\uffff\uffff\u0000\u0088\u0089\u0005#\u0000\u0000\u0089"+
		"\u0097\u0006\u0004\uffff\uffff\u0000\u008a\u008b\u0005\u001d\u0000\u0000"+
		"\u008b\u0097\u0006\u0004\uffff\uffff\u0000\u008c\u008d\u0005\u001e\u0000"+
		"\u0000\u008d\u0097\u0006\u0004\uffff\uffff\u0000\u008e\u008f\u0005$\u0000"+
		"\u0000\u008f\u0097\u0006\u0004\uffff\uffff\u0000\u0090\u0091\u0005%\u0000"+
		"\u0000\u0091\u0097\u0006\u0004\uffff\uffff\u0000\u0092\u0093\u0005&\u0000"+
		"\u0000\u0093\u0097\u0006\u0004\uffff\uffff\u0000\u0094\u0095\u0005\'\u0000"+
		"\u0000\u0095\u0097\u0006\u0004\uffff\uffff\u0000\u0096\u0080\u0001\u0000"+
		"\u0000\u0000\u0096\u0082\u0001\u0000\u0000\u0000\u0096\u0084\u0001\u0000"+
		"\u0000\u0000\u0096\u0086\u0001\u0000\u0000\u0000\u0096\u0088\u0001\u0000"+
		"\u0000\u0000\u0096\u008a\u0001\u0000\u0000\u0000\u0096\u008c\u0001\u0000"+
		"\u0000\u0000\u0096\u008e\u0001\u0000\u0000\u0000\u0096\u0090\u0001\u0000"+
		"\u0000\u0000\u0096\u0092\u0001\u0000\u0000\u0000\u0096\u0094\u0001\u0000"+
		"\u0000\u0000\u0097\t\u0001\u0000\u0000\u0000\u0098\u0099\u0005\u0018\u0000"+
		"\u0000\u0099\u009a\u0005\\\u0000\u0000\u009a\u009b\u0006\u0005\uffff\uffff"+
		"\u0000\u009b\u009d\u0005B\u0000\u0000\u009c\u009e\u0003\u001e\u000f\u0000"+
		"\u009d\u009c\u0001\u0000\u0000\u0000\u009e\u009f\u0001\u0000\u0000\u0000"+
		"\u009f\u009d\u0001\u0000\u0000\u0000\u009f\u00a0\u0001\u0000\u0000\u0000"+
		"\u00a0\u00a1\u0001\u0000\u0000\u0000\u00a1\u00a2\u0005C\u0000\u0000\u00a2"+
		"\u00a3\u0005;\u0000\u0000\u00a3\u00a4\u0006\u0005\uffff\uffff\u0000\u00a4"+
		"\u000b\u0001\u0000\u0000\u0000\u00a5\u00a6\u0005\u0019\u0000\u0000\u00a6"+
		"\u00a7\u0005\\\u0000\u0000\u00a7\u00a8\u0006\u0006\uffff\uffff\u0000\u00a8"+
		"\u00aa\u0005B\u0000\u0000\u00a9\u00ab\u0003\u001e\u000f\u0000\u00aa\u00a9"+
		"\u0001\u0000\u0000\u0000\u00ab\u00ac\u0001\u0000\u0000\u0000\u00ac\u00aa"+
		"\u0001\u0000\u0000\u0000\u00ac\u00ad\u0001\u0000\u0000\u0000\u00ad\u00ae"+
		"\u0001\u0000\u0000\u0000\u00ae\u00af\u0005C\u0000\u0000\u00af\u00b0\u0005"+
		";\u0000\u0000\u00b0\u00b1\u0006\u0006\uffff\uffff\u0000\u00b1\r\u0001"+
		"\u0000\u0000\u0000\u00b2\u00b3\u0005\u001a\u0000\u0000\u00b3\u00b4\u0005"+
		"\\\u0000\u0000\u00b4\u00b5\u0006\u0007\uffff\uffff\u0000\u00b5\u00c0\u0005"+
		"B\u0000\u0000\u00b6\u00ba\u0005\\\u0000\u0000\u00b7\u00b8\u0005,\u0000"+
		"\u0000\u00b8\u00b9\u0005Z\u0000\u0000\u00b9\u00bb\u0006\u0007\uffff\uffff"+
		"\u0000\u00ba\u00b7\u0001\u0000\u0000\u0000\u00ba\u00bb\u0001\u0000\u0000"+
		"\u0000\u00bb\u00bc\u0001\u0000\u0000\u0000\u00bc\u00bd\u0005:\u0000\u0000"+
		"\u00bd\u00bf\u0006\u0007\uffff\uffff\u0000\u00be\u00b6\u0001\u0000\u0000"+
		"\u0000\u00bf\u00c2\u0001\u0000\u0000\u0000\u00c0\u00be\u0001\u0000\u0000"+
		"\u0000\u00c0\u00c1\u0001\u0000\u0000\u0000\u00c1\u00c3\u0001\u0000\u0000"+
		"\u0000\u00c2\u00c0\u0001\u0000\u0000\u0000\u00c3\u00c7\u0005\\\u0000\u0000"+
		"\u00c4\u00c5\u0005,\u0000\u0000\u00c5\u00c6\u0005Z\u0000\u0000\u00c6\u00c8"+
		"\u0006\u0007\uffff\uffff\u0000\u00c7\u00c4\u0001\u0000\u0000\u0000\u00c7"+
		"\u00c8\u0001\u0000\u0000\u0000\u00c8\u00ca\u0001\u0000\u0000\u0000\u00c9"+
		"\u00cb\u0005:\u0000\u0000\u00ca\u00c9\u0001\u0000\u0000\u0000\u00ca\u00cb"+
		"\u0001\u0000\u0000\u0000\u00cb\u00cc\u0001\u0000\u0000\u0000\u00cc\u00cd"+
		"\u0006\u0007\uffff\uffff\u0000\u00cd\u00ce\u0005C\u0000\u0000\u00ce\u00cf"+
		"\u0005;\u0000\u0000\u00cf\u00d0\u0006\u0007\uffff\uffff\u0000\u00d0\u000f"+
		"\u0001\u0000\u0000\u0000\u00d1\u00d2\u0005\u001c\u0000\u0000\u00d2\u00d3"+
		"\u0003\u0006\u0003\u0000\u00d3\u00d4\u0005\\\u0000\u0000\u00d4\u00d5\u0005"+
		";\u0000\u0000\u00d5\u00d6\u0006\b\uffff\uffff\u0000\u00d6\u0011\u0001"+
		"\u0000\u0000\u0000\u00d7\u00d8\u0005Z\u0000\u0000\u00d8\u00e4\u0006\t"+
		"\uffff\uffff\u0000\u00d9\u00da\u0005[\u0000\u0000\u00da\u00e4\u0006\t"+
		"\uffff\uffff\u0000\u00db\u00dc\u0005]\u0000\u0000\u00dc\u00e4\u0006\t"+
		"\uffff\uffff\u0000\u00dd\u00de\u0005^\u0000\u0000\u00de\u00e4\u0006\t"+
		"\uffff\uffff\u0000\u00df\u00e0\u0005(\u0000\u0000\u00e0\u00e4\u0006\t"+
		"\uffff\uffff\u0000\u00e1\u00e2\u0007\u0000\u0000\u0000\u00e2\u00e4\u0006"+
		"\t\uffff\uffff\u0000\u00e3\u00d7\u0001\u0000\u0000\u0000\u00e3\u00d9\u0001"+
		"\u0000\u0000\u0000\u00e3\u00db\u0001\u0000\u0000\u0000\u00e3\u00dd\u0001"+
		"\u0000\u0000\u0000\u00e3\u00df\u0001\u0000\u0000\u0000\u00e3\u00e1\u0001"+
		"\u0000\u0000\u0000\u00e4\u0013\u0001\u0000\u0000\u0000\u00e5\u00e6\u0003"+
		"\u0006\u0003\u0000\u00e6\u00e7\u0005\\\u0000\u0000\u00e7\u00eb\u0005>"+
		"\u0000\u0000\u00e8\u00e9\u0003\u0016\u000b\u0000\u00e9\u00ea\u0006\n\uffff"+
		"\uffff\u0000\u00ea\u00ec\u0001\u0000\u0000\u0000\u00eb\u00e8\u0001\u0000"+
		"\u0000\u0000\u00eb\u00ec\u0001\u0000\u0000\u0000\u00ec\u00f0\u0001\u0000"+
		"\u0000\u0000\u00ed\u00ee\u0005:\u0000\u0000\u00ee\u00ef\u0005+\u0000\u0000"+
		"\u00ef\u00f1\u0006\n\uffff\uffff\u0000\u00f0\u00ed\u0001\u0000\u0000\u0000"+
		"\u00f0\u00f1\u0001\u0000\u0000\u0000\u00f1\u00f2\u0001\u0000\u0000\u0000"+
		"\u00f2\u00f3\u0005?\u0000\u0000\u00f3\u00f4\u0006\n\uffff\uffff\u0000"+
		"\u00f4\u00f5\u0003(\u0014\u0000\u00f5\u00f6\u0006\n\uffff\uffff\u0000"+
		"\u00f6\u0015\u0001\u0000\u0000\u0000\u00f7\u00f8\u0003\u0006\u0003\u0000"+
		"\u00f8\u00f9\u0005\\\u0000\u0000\u00f9\u0101\u0006\u000b\uffff\uffff\u0000"+
		"\u00fa\u00fb\u0005:\u0000\u0000\u00fb\u00fc\u0003\u0006\u0003\u0000\u00fc"+
		"\u00fd\u0005\\\u0000\u0000\u00fd\u00fe\u0006\u000b\uffff\uffff\u0000\u00fe"+
		"\u0100\u0001\u0000\u0000\u0000\u00ff\u00fa\u0001\u0000\u0000\u0000\u0100"+
		"\u0103\u0001\u0000\u0000\u0000\u0101\u00ff\u0001\u0000\u0000\u0000\u0101"+
		"\u0102\u0001\u0000\u0000\u0000\u0102\u0017\u0001\u0000\u0000\u0000\u0103"+
		"\u0101\u0001\u0000\u0000\u0000\u0104\u0105\u0005\\\u0000\u0000\u0105\u0106"+
		"\u0006\f\uffff\uffff\u0000\u0106\u010a\u0005>\u0000\u0000\u0107\u0108"+
		"\u0003\u001a\r\u0000\u0108\u0109\u0006\f\uffff\uffff\u0000\u0109\u010b"+
		"\u0001\u0000\u0000\u0000\u010a\u0107\u0001\u0000\u0000\u0000\u010a\u010b"+
		"\u0001\u0000\u0000\u0000\u010b\u010c\u0001\u0000\u0000\u0000\u010c\u010d"+
		"\u0005?\u0000\u0000\u010d\u010e\u0006\f\uffff\uffff\u0000\u010e\u0019"+
		"\u0001\u0000\u0000\u0000\u010f\u0110\u0003\u001c\u000e\u0000\u0110\u0117"+
		"\u0006\r\uffff\uffff\u0000\u0111\u0112\u0005:\u0000\u0000\u0112\u0113"+
		"\u0003\u001c\u000e\u0000\u0113\u0114\u0006\r\uffff\uffff\u0000\u0114\u0116"+
		"\u0001\u0000\u0000\u0000\u0115\u0111\u0001\u0000\u0000\u0000\u0116\u0119"+
		"\u0001\u0000\u0000\u0000\u0117\u0115\u0001\u0000\u0000\u0000\u0117\u0118"+
		"\u0001\u0000\u0000\u0000\u0118\u001b\u0001\u0000\u0000\u0000\u0119\u0117"+
		"\u0001\u0000\u0000\u0000\u011a\u011b\u0003d2\u0000\u011b\u011c\u0006\u000e"+
		"\uffff\uffff\u0000\u011c\u0121\u0001\u0000\u0000\u0000\u011d\u011e\u0003"+
		"\u0012\t\u0000\u011e\u011f\u0006\u000e\uffff\uffff\u0000\u011f\u0121\u0001"+
		"\u0000\u0000\u0000\u0120\u011a\u0001\u0000\u0000\u0000\u0120\u011d\u0001"+
		"\u0000\u0000\u0000\u0121\u001d\u0001\u0000\u0000\u0000\u0122\u0123\u0003"+
		"\u0006\u0003\u0000\u0123\u0124\u0003 \u0010\u0000\u0124\u0125\u0005;\u0000"+
		"\u0000\u0125\u0126\u0006\u000f\uffff\uffff\u0000\u0126\u001f\u0001\u0000"+
		"\u0000\u0000\u0127\u0128\u0003\"\u0011\u0000\u0128\u012f\u0006\u0010\uffff"+
		"\uffff\u0000\u0129\u012a\u0005:\u0000\u0000\u012a\u012b\u0003\"\u0011"+
		"\u0000\u012b\u012c\u0006\u0010\uffff\uffff\u0000\u012c\u012e\u0001\u0000"+
		"\u0000\u0000\u012d\u0129\u0001\u0000\u0000\u0000\u012e\u0131\u0001\u0000"+
		"\u0000\u0000\u012f\u012d\u0001\u0000\u0000\u0000\u012f\u0130\u0001\u0000"+
		"\u0000\u0000\u0130!\u0001\u0000\u0000\u0000\u0131\u012f\u0001\u0000\u0000"+
		"\u0000\u0132\u0133\u0003$\u0012\u0000\u0133\u0134\u0006\u0011\uffff\uffff"+
		"\u0000\u0134\u0136\u0001\u0000\u0000\u0000\u0135\u0132\u0001\u0000\u0000"+
		"\u0000\u0135\u0136\u0001\u0000\u0000\u0000\u0136\u0137\u0001\u0000\u0000"+
		"\u0000\u0137\u0138\u0005\\\u0000\u0000\u0138\u013f\u0006\u0011\uffff\uffff"+
		"\u0000\u0139\u013a\u0005@\u0000\u0000\u013a\u013b\u0005Z\u0000\u0000\u013b"+
		"\u013c\u0005A\u0000\u0000\u013c\u013e\u0006\u0011\uffff\uffff\u0000\u013d"+
		"\u0139\u0001\u0000\u0000\u0000\u013e\u0141\u0001\u0000\u0000\u0000\u013f"+
		"\u013d\u0001\u0000\u0000\u0000\u013f\u0140\u0001\u0000\u0000\u0000\u0140"+
		"\u0142\u0001\u0000\u0000\u0000\u0141\u013f\u0001\u0000\u0000\u0000\u0142"+
		"\u0147\u0006\u0011\uffff\uffff\u0000\u0143\u0144\u0005,\u0000\u0000\u0144"+
		"\u0145\u0003d2\u0000\u0145\u0146\u0006\u0011\uffff\uffff\u0000\u0146\u0148"+
		"\u0001\u0000\u0000\u0000\u0147\u0143\u0001\u0000\u0000\u0000\u0147\u0148"+
		"\u0001\u0000\u0000\u0000\u0148#\u0001\u0000\u0000\u0000\u0149\u014a\u0005"+
		"F\u0000\u0000\u014a\u014c\u0006\u0012\uffff\uffff\u0000\u014b\u0149\u0001"+
		"\u0000\u0000\u0000\u014c\u014d\u0001\u0000\u0000\u0000\u014d\u014b\u0001"+
		"\u0000\u0000\u0000\u014d\u014e\u0001\u0000\u0000\u0000\u014e%\u0001\u0000"+
		"\u0000\u0000\u014f\u0150\u0003*\u0015\u0000\u0150\u0151\u0006\u0013\uffff"+
		"\uffff\u0000\u0151\u017c\u0001\u0000\u0000\u0000\u0152\u0153\u0003,\u0016"+
		"\u0000\u0153\u0154\u0006\u0013\uffff\uffff\u0000\u0154\u017c\u0001\u0000"+
		"\u0000\u0000\u0155\u0156\u0003.\u0017\u0000\u0156\u0157\u0006\u0013\uffff"+
		"\uffff\u0000\u0157\u017c\u0001\u0000\u0000\u0000\u0158\u0159\u00030\u0018"+
		"\u0000\u0159\u015a\u0006\u0013\uffff\uffff\u0000\u015a\u017c\u0001\u0000"+
		"\u0000\u0000\u015b\u015c\u00032\u0019\u0000\u015c\u015d\u0006\u0013\uffff"+
		"\uffff\u0000\u015d\u017c\u0001\u0000\u0000\u0000\u015e\u015f\u00034\u001a"+
		"\u0000\u015f\u0160\u0006\u0013\uffff\uffff\u0000\u0160\u017c\u0001\u0000"+
		"\u0000\u0000\u0161\u0162\u00036\u001b\u0000\u0162\u0163\u0006\u0013\uffff"+
		"\uffff\u0000\u0163\u017c\u0001\u0000\u0000\u0000\u0164\u0165\u00038\u001c"+
		"\u0000\u0165\u0166\u0006\u0013\uffff\uffff\u0000\u0166\u017c\u0001\u0000"+
		"\u0000\u0000\u0167\u0168\u0003:\u001d\u0000\u0168\u0169\u0006\u0013\uffff"+
		"\uffff\u0000\u0169\u017c\u0001\u0000\u0000\u0000\u016a\u016b\u0003<\u001e"+
		"\u0000\u016b\u016c\u0006\u0013\uffff\uffff\u0000\u016c\u017c\u0001\u0000"+
		"\u0000\u0000\u016d\u016e\u0003@ \u0000\u016e\u016f\u0005;\u0000\u0000"+
		"\u016f\u0170\u0006\u0013\uffff\uffff\u0000\u0170\u017c\u0001\u0000\u0000"+
		"\u0000\u0171\u0172\u0003B!\u0000\u0172\u0173\u0005;\u0000\u0000\u0173"+
		"\u0174\u0006\u0013\uffff\uffff\u0000\u0174\u017c\u0001\u0000\u0000\u0000"+
		"\u0175\u0176\u0003>\u001f\u0000\u0176\u0177\u0006\u0013\uffff\uffff\u0000"+
		"\u0177\u017c\u0001\u0000\u0000\u0000\u0178\u0179\u0003(\u0014\u0000\u0179"+
		"\u017a\u0006\u0013\uffff\uffff\u0000\u017a\u017c\u0001\u0000\u0000\u0000"+
		"\u017b\u014f\u0001\u0000\u0000\u0000\u017b\u0152\u0001\u0000\u0000\u0000"+
		"\u017b\u0155\u0001\u0000\u0000\u0000\u017b\u0158\u0001\u0000\u0000\u0000"+
		"\u017b\u015b\u0001\u0000\u0000\u0000\u017b\u015e\u0001\u0000\u0000\u0000"+
		"\u017b\u0161\u0001\u0000\u0000\u0000\u017b\u0164\u0001\u0000\u0000\u0000"+
		"\u017b\u0167\u0001\u0000\u0000\u0000\u017b\u016a\u0001\u0000\u0000\u0000"+
		"\u017b\u016d\u0001\u0000\u0000\u0000\u017b\u0171\u0001\u0000\u0000\u0000"+
		"\u017b\u0175\u0001\u0000\u0000\u0000\u017b\u0178\u0001\u0000\u0000\u0000"+
		"\u017c\'\u0001\u0000\u0000\u0000\u017d\u017e\u0005B\u0000\u0000\u017e"+
		"\u0187\u0006\u0014\uffff\uffff\u0000\u017f\u0180\u0003\u001e\u000f\u0000"+
		"\u0180\u0181\u0006\u0014\uffff\uffff\u0000\u0181\u0186\u0001\u0000\u0000"+
		"\u0000\u0182\u0183\u0003&\u0013\u0000\u0183\u0184\u0006\u0014\uffff\uffff"+
		"\u0000\u0184\u0186\u0001\u0000\u0000\u0000\u0185\u017f\u0001\u0000\u0000"+
		"\u0000\u0185\u0182\u0001\u0000\u0000\u0000\u0186\u0189\u0001\u0000\u0000"+
		"\u0000\u0187\u0185\u0001\u0000\u0000\u0000\u0187\u0188\u0001\u0000\u0000"+
		"\u0000\u0188\u018a\u0001\u0000\u0000\u0000\u0189\u0187\u0001\u0000\u0000"+
		"\u0000\u018a\u018b\u0005C\u0000\u0000\u018b\u018c\u0006\u0014\uffff\uffff"+
		"\u0000\u018c)\u0001\u0000\u0000\u0000\u018d\u018e\u0005\t\u0000\u0000"+
		"\u018e\u018f\u0005>\u0000\u0000\u018f\u0190\u0003d2\u0000\u0190\u0191"+
		"\u0006\u0015\uffff\uffff\u0000\u0191\u0192\u0005?\u0000\u0000\u0192\u0193"+
		"\u0003&\u0013\u0000\u0193\u0198\u0006\u0015\uffff\uffff\u0000\u0194\u0195"+
		"\u0005\u000b\u0000\u0000\u0195\u0196\u0003&\u0013\u0000\u0196\u0197\u0006"+
		"\u0015\uffff\uffff\u0000\u0197\u0199\u0001\u0000\u0000\u0000\u0198\u0194"+
		"\u0001\u0000\u0000\u0000\u0198\u0199\u0001\u0000\u0000\u0000\u0199\u019a"+
		"\u0001\u0000\u0000\u0000\u019a\u019b\u0006\u0015\uffff\uffff\u0000\u019b"+
		"+\u0001\u0000\u0000\u0000\u019c\u019d\u0005\f\u0000\u0000\u019d\u019e"+
		"\u0005>\u0000\u0000\u019e\u019f\u0003d2\u0000\u019f\u01a0\u0006\u0016"+
		"\uffff\uffff\u0000\u01a0\u01a1\u0005?\u0000\u0000\u01a1\u01a2\u0003&\u0013"+
		"\u0000\u01a2\u01a3\u0006\u0016\uffff\uffff\u0000\u01a3-\u0001\u0000\u0000"+
		"\u0000\u01a4\u01a5\u0005\u0004\u0000\u0000\u01a5\u01a6\u0006\u0017\uffff"+
		"\uffff\u0000\u01a6\u01a7\u0005>\u0000\u0000\u01a7\u01a8\u0003d2\u0000"+
		"\u01a8\u01a9\u0006\u0017\uffff\uffff\u0000\u01a9\u01aa\u0005?\u0000\u0000"+
		"\u01aa\u01ab\u0003&\u0013\u0000\u01ab\u01ac\u0006\u0017\uffff\uffff\u0000"+
		"\u01ac/\u0001\u0000\u0000\u0000\u01ad\u01ae\u0005\u0005\u0000\u0000\u01ae"+
		"\u01af\u0006\u0018\uffff\uffff\u0000\u01af\u01b0\u0003&\u0013\u0000\u01b0"+
		"\u01b1\u0006\u0018\uffff\uffff\u0000\u01b1\u01b2\u0005\u0004\u0000\u0000"+
		"\u01b2\u01b3\u0005>\u0000\u0000\u01b3\u01b4\u0003d2\u0000\u01b4\u01b5"+
		"\u0006\u0018\uffff\uffff\u0000\u01b5\u01b6\u0005?\u0000\u0000\u01b6\u01b7"+
		"\u0005;\u0000\u0000\u01b71\u0001\u0000\u0000\u0000\u01b8\u01b9\u0005\u0003"+
		"\u0000\u0000\u01b9\u01c0\u0005>\u0000\u0000\u01ba\u01bb\u0003b1\u0000"+
		"\u01bb\u01bc\u0006\u0019\uffff\uffff\u0000\u01bc\u01c1\u0001\u0000\u0000"+
		"\u0000\u01bd\u01be\u0003\u001e\u000f\u0000\u01be\u01bf\u0006\u0019\uffff"+
		"\uffff\u0000\u01bf\u01c1\u0001\u0000\u0000\u0000\u01c0\u01ba\u0001\u0000"+
		"\u0000\u0000\u01c0\u01bd\u0001\u0000\u0000\u0000\u01c0\u01c1\u0001\u0000"+
		"\u0000\u0000\u01c1\u01c2\u0001\u0000\u0000\u0000\u01c2\u01c3\u0006\u0019"+
		"\uffff\uffff\u0000\u01c3\u01c7\u0005;\u0000\u0000\u01c4\u01c5\u0003d2"+
		"\u0000\u01c5\u01c6\u0006\u0019\uffff\uffff\u0000\u01c6\u01c8\u0001\u0000"+
		"\u0000\u0000\u01c7\u01c4\u0001\u0000\u0000\u0000\u01c7\u01c8\u0001\u0000"+
		"\u0000\u0000\u01c8\u01c9\u0001\u0000\u0000\u0000\u01c9\u01d3\u0005;\u0000"+
		"\u0000\u01ca\u01cb\u0003b1\u0000\u01cb\u01cc\u0006\u0019\uffff\uffff\u0000"+
		"\u01cc\u01d4\u0001\u0000\u0000\u0000\u01cd\u01ce\u0003@ \u0000\u01ce\u01cf"+
		"\u0006\u0019\uffff\uffff\u0000\u01cf\u01d4\u0001\u0000\u0000\u0000\u01d0"+
		"\u01d1\u0003B!\u0000\u01d1\u01d2\u0006\u0019\uffff\uffff\u0000\u01d2\u01d4"+
		"\u0001\u0000\u0000\u0000\u01d3\u01ca\u0001\u0000\u0000\u0000\u01d3\u01cd"+
		"\u0001\u0000\u0000\u0000\u01d3\u01d0\u0001\u0000\u0000\u0000\u01d3\u01d4"+
		"\u0001\u0000\u0000\u0000\u01d4\u01d5\u0001\u0000\u0000\u0000\u01d5\u01d6"+
		"\u0005?\u0000\u0000\u01d6\u01d7\u0003&\u0013\u0000\u01d7\u01d8\u0006\u0019"+
		"\uffff\uffff\u0000\u01d83\u0001\u0000\u0000\u0000\u01d9\u01da\u0005\u000f"+
		"\u0000\u0000\u01da\u01db\u0005\\\u0000\u0000\u01db\u01e8\u0006\u001a\uffff"+
		"\uffff\u0000\u01dc\u01e0\u0005\b\u0000\u0000\u01dd\u01de\u0003d2\u0000"+
		"\u01de\u01df\u0006\u001a\uffff\uffff\u0000\u01df\u01e1\u0001\u0000\u0000"+
		"\u0000\u01e0\u01dd\u0001\u0000\u0000\u0000\u01e0\u01e1\u0001\u0000\u0000"+
		"\u0000\u01e1\u01e2\u0001\u0000\u0000\u0000\u01e2\u01e8\u0006\u001a\uffff"+
		"\uffff\u0000\u01e3\u01e4\u0005\u0007\u0000\u0000\u01e4\u01e8\u0006\u001a"+
		"\uffff\uffff\u0000\u01e5\u01e6\u0005\u0006\u0000\u0000\u01e6\u01e8\u0006"+
		"\u001a\uffff\uffff\u0000\u01e7\u01d9\u0001\u0000\u0000\u0000\u01e7\u01dc"+
		"\u0001\u0000\u0000\u0000\u01e7\u01e3\u0001\u0000\u0000\u0000\u01e7\u01e5"+
		"\u0001\u0000\u0000\u0000\u01e85\u0001\u0000\u0000\u0000\u01e9\u01ea\u0005"+
		"\\\u0000\u0000\u01ea\u01eb\u00059\u0000\u0000\u01eb\u01ec\u0006\u001b"+
		"\uffff\uffff\u0000\u01ec\u01ed\u0003&\u0013\u0000\u01ed\u01ee\u0006\u001b"+
		"\uffff\uffff\u0000\u01ee\u01fc\u0001\u0000\u0000\u0000\u01ef\u01f0\u0005"+
		"\r\u0000\u0000\u01f0\u01f1\u0003\u0012\t\u0000\u01f1\u01f2\u0006\u001b"+
		"\uffff\uffff\u0000\u01f2\u01f3\u00059\u0000\u0000\u01f3\u01f4\u0003&\u0013"+
		"\u0000\u01f4\u01f5\u0006\u001b\uffff\uffff\u0000\u01f5\u01fc\u0001\u0000"+
		"\u0000\u0000\u01f6\u01f7\u0005\u000e\u0000\u0000\u01f7\u01f8\u00059\u0000"+
		"\u0000\u01f8\u01f9\u0003&\u0013\u0000\u01f9\u01fa\u0006\u001b\uffff\uffff"+
		"\u0000\u01fa\u01fc\u0001\u0000\u0000\u0000\u01fb\u01e9\u0001\u0000\u0000"+
		"\u0000\u01fb\u01ef\u0001\u0000\u0000\u0000\u01fb\u01f6\u0001\u0000\u0000"+
		"\u0000\u01fc7\u0001\u0000\u0000\u0000\u01fd\u01fe\u0003b1\u0000\u01fe"+
		"\u01ff\u0005;\u0000\u0000\u01ff\u0200\u0006\u001c\uffff\uffff\u0000\u0200"+
		"9\u0001\u0000\u0000\u0000\u0201\u0202\u0003\u0018\f\u0000\u0202\u0203"+
		"\u0005;\u0000\u0000\u0203\u0204\u0006\u001d\uffff\uffff\u0000\u0204;\u0001"+
		"\u0000\u0000\u0000\u0205\u0206\u0003\u001e\u000f\u0000\u0206\u0207\u0006"+
		"\u001e\uffff\uffff\u0000\u0207=\u0001\u0000\u0000\u0000\u0208\u0209\u0003"+
		"d2\u0000\u0209\u020a\u0006\u001f\uffff\uffff\u0000\u020a\u020c\u0001\u0000"+
		"\u0000\u0000\u020b\u0208\u0001\u0000\u0000\u0000\u020b\u020c\u0001\u0000"+
		"\u0000\u0000\u020c\u020d\u0001\u0000\u0000\u0000\u020d\u020e\u0005;\u0000"+
		"\u0000\u020e?\u0001\u0000\u0000\u0000\u020f\u0210\u0005<\u0000\u0000\u0210"+
		"\u0214\u0006 \uffff\uffff\u0000\u0211\u0212\u0005=\u0000\u0000\u0212\u0214"+
		"\u0006 \uffff\uffff\u0000\u0213\u020f\u0001\u0000\u0000\u0000\u0213\u0211"+
		"\u0001\u0000\u0000\u0000\u0214\u0215\u0001\u0000\u0000\u0000\u0215\u0216"+
		"\u0005\\\u0000\u0000\u0216\u0217\u0006 \uffff\uffff\u0000\u0217A\u0001"+
		"\u0000\u0000\u0000\u0218\u0219\u0005\\\u0000\u0000\u0219\u021e\u0006!"+
		"\uffff\uffff\u0000\u021a\u021b\u0005<\u0000\u0000\u021b\u021f\u0006!\uffff"+
		"\uffff\u0000\u021c\u021d\u0005=\u0000\u0000\u021d\u021f\u0006!\uffff\uffff"+
		"\u0000\u021e\u021a\u0001\u0000\u0000\u0000\u021e\u021c\u0001\u0000\u0000"+
		"\u0000\u021fC\u0001\u0000\u0000\u0000\u0220\u0221\u0005\\\u0000\u0000"+
		"\u0221\u022e\u0006\"\uffff\uffff\u0000\u0222\u0223\u0003\u0018\f\u0000"+
		"\u0223\u0224\u0006\"\uffff\uffff\u0000\u0224\u022e\u0001\u0000\u0000\u0000"+
		"\u0225\u0226\u0003\u0012\t\u0000\u0226\u0227\u0006\"\uffff\uffff\u0000"+
		"\u0227\u022e\u0001\u0000\u0000\u0000\u0228\u0229\u0005>\u0000\u0000\u0229"+
		"\u022a\u0003d2\u0000\u022a\u022b\u0005?\u0000\u0000\u022b\u022c\u0006"+
		"\"\uffff\uffff\u0000\u022c\u022e\u0001\u0000\u0000\u0000\u022d\u0220\u0001"+
		"\u0000\u0000\u0000\u022d\u0222\u0001\u0000\u0000\u0000\u022d\u0225\u0001"+
		"\u0000\u0000\u0000\u022d\u0228\u0001\u0000\u0000\u0000\u022eE\u0001\u0000"+
		"\u0000\u0000\u022f\u0230\u0003D\"\u0000\u0230\u0231\u0006#\uffff\uffff"+
		"\u0000\u0231\u0232\u0003H$\u0000\u0232\u0233\u0006#\uffff\uffff\u0000"+
		"\u0233G\u0001\u0000\u0000\u0000\u0234\u0235\u0005@\u0000\u0000\u0235\u0236"+
		"\u0003d2\u0000\u0236\u0237\u0005A\u0000\u0000\u0237\u0238\u0006$\uffff"+
		"\uffff\u0000\u0238\u0244\u0001\u0000\u0000\u0000\u0239\u023a\u00058\u0000"+
		"\u0000\u023a\u023b\u0005\\\u0000\u0000\u023b\u0244\u0006$\uffff\uffff"+
		"\u0000\u023c\u023d\u00057\u0000\u0000\u023d\u023e\u0005\\\u0000\u0000"+
		"\u023e\u0244\u0006$\uffff\uffff\u0000\u023f\u0240\u0005<\u0000\u0000\u0240"+
		"\u0244\u0006$\uffff\uffff\u0000\u0241\u0242\u0005=\u0000\u0000\u0242\u0244"+
		"\u0006$\uffff\uffff\u0000\u0243\u0234\u0001\u0000\u0000\u0000\u0243\u0239"+
		"\u0001\u0000\u0000\u0000\u0243\u023c\u0001\u0000\u0000\u0000\u0243\u023f"+
		"\u0001\u0000\u0000\u0000\u0243\u0241\u0001\u0000\u0000\u0000\u0244\u0247"+
		"\u0001\u0000\u0000\u0000\u0245\u0243\u0001\u0000\u0000\u0000\u0245\u0246"+
		"\u0001\u0000\u0000\u0000\u0246I\u0001\u0000\u0000\u0000\u0247\u0245\u0001"+
		"\u0000\u0000\u0000\u0248\u0249\u0005D\u0000\u0000\u0249\u0259\u0006%\uffff"+
		"\uffff\u0000\u024a\u024b\u0005E\u0000\u0000\u024b\u0259\u0006%\uffff\uffff"+
		"\u0000\u024c\u024d\u0005Q\u0000\u0000\u024d\u0259\u0006%\uffff\uffff\u0000"+
		"\u024e\u024f\u0005N\u0000\u0000\u024f\u0259\u0006%\uffff\uffff\u0000\u0250"+
		"\u0251\u0005F\u0000\u0000\u0251\u0259\u0006%\uffff\uffff\u0000\u0252\u0253"+
		"\u0005I\u0000\u0000\u0253\u0259\u0006%\uffff\uffff\u0000\u0254\u0255\u0005"+
		"<\u0000\u0000\u0255\u0259\u0006%\uffff\uffff\u0000\u0256\u0257\u0005="+
		"\u0000\u0000\u0257\u0259\u0006%\uffff\uffff\u0000\u0258\u0248\u0001\u0000"+
		"\u0000\u0000\u0258\u024a\u0001\u0000\u0000\u0000\u0258\u024c\u0001\u0000"+
		"\u0000\u0000\u0258\u024e\u0001\u0000\u0000\u0000\u0258\u0250\u0001\u0000"+
		"\u0000\u0000\u0258\u0252\u0001\u0000\u0000\u0000\u0258\u0254\u0001\u0000"+
		"\u0000\u0000\u0258\u0256\u0001\u0000\u0000\u0000\u0259\u025a\u0001\u0000"+
		"\u0000\u0000\u025a\u025b\u0003J%\u0000\u025b\u025c\u0006%\uffff\uffff"+
		"\u0000\u025c\u0272\u0001\u0000\u0000\u0000\u025d\u0266\u0005\u001b\u0000"+
		"\u0000\u025e\u025f\u0003J%\u0000\u025f\u0260\u0006%\uffff\uffff\u0000"+
		"\u0260\u0267\u0001\u0000\u0000\u0000\u0261\u0262\u0005>\u0000\u0000\u0262"+
		"\u0263\u0003\u0006\u0003\u0000\u0263\u0264\u0005?\u0000\u0000\u0264\u0265"+
		"\u0006%\uffff\uffff\u0000\u0265\u0267\u0001\u0000\u0000\u0000\u0266\u025e"+
		"\u0001\u0000\u0000\u0000\u0266\u0261\u0001\u0000\u0000\u0000\u0267\u0272"+
		"\u0001\u0000\u0000\u0000\u0268\u0269\u0005>\u0000\u0000\u0269\u026a\u0003"+
		"\u0006\u0003\u0000\u026a\u026b\u0005?\u0000\u0000\u026b\u026c\u0003J%"+
		"\u0000\u026c\u026d\u0006%\uffff\uffff\u0000\u026d\u0272\u0001\u0000\u0000"+
		"\u0000\u026e\u026f\u0003F#\u0000\u026f\u0270\u0006%\uffff\uffff\u0000"+
		"\u0270\u0272\u0001\u0000\u0000\u0000\u0271\u0258\u0001\u0000\u0000\u0000"+
		"\u0271\u025d\u0001\u0000\u0000\u0000\u0271\u0268\u0001\u0000\u0000\u0000"+
		"\u0271\u026e\u0001\u0000\u0000\u0000\u0272K\u0001\u0000\u0000\u0000\u0273"+
		"\u0274\u0003J%\u0000\u0274\u0283\u0006&\uffff\uffff\u0000\u0275\u0276"+
		"\u0005F\u0000\u0000\u0276\u027c\u0006&\uffff\uffff\u0000\u0277\u0278\u0005"+
		"G\u0000\u0000\u0278\u027c\u0006&\uffff\uffff\u0000\u0279\u027a\u0005H"+
		"\u0000\u0000\u027a\u027c\u0006&\uffff\uffff\u0000\u027b\u0275\u0001\u0000"+
		"\u0000\u0000\u027b\u0277\u0001\u0000\u0000\u0000\u027b\u0279\u0001\u0000"+
		"\u0000\u0000\u027c\u027d\u0001\u0000\u0000\u0000\u027d\u027e\u0006&\uffff"+
		"\uffff\u0000\u027e\u027f\u0003J%\u0000\u027f\u0280\u0006&\uffff\uffff"+
		"\u0000\u0280\u0282\u0001\u0000\u0000\u0000\u0281\u027b\u0001\u0000\u0000"+
		"\u0000\u0282\u0285\u0001\u0000\u0000\u0000\u0283\u0281\u0001\u0000\u0000"+
		"\u0000\u0283\u0284\u0001\u0000\u0000\u0000\u0284M\u0001\u0000\u0000\u0000"+
		"\u0285\u0283\u0001\u0000\u0000\u0000\u0286\u0287\u0003L&\u0000\u0287\u0294"+
		"\u0006\'\uffff\uffff\u0000\u0288\u0289\u0005D\u0000\u0000\u0289\u028d"+
		"\u0006\'\uffff\uffff\u0000\u028a\u028b\u0005E\u0000\u0000\u028b\u028d"+
		"\u0006\'\uffff\uffff\u0000\u028c\u0288\u0001\u0000\u0000\u0000\u028c\u028a"+
		"\u0001\u0000\u0000\u0000\u028d\u028e\u0001\u0000\u0000\u0000\u028e\u028f"+
		"\u0006\'\uffff\uffff\u0000\u028f\u0290\u0003L&\u0000\u0290\u0291\u0006"+
		"\'\uffff\uffff\u0000\u0291\u0293\u0001\u0000\u0000\u0000\u0292\u028c\u0001"+
		"\u0000\u0000\u0000\u0293\u0296\u0001\u0000\u0000\u0000\u0294\u0292\u0001"+
		"\u0000\u0000\u0000\u0294\u0295\u0001\u0000\u0000\u0000\u0295O\u0001\u0000"+
		"\u0000\u0000\u0296\u0294\u0001\u0000\u0000\u0000\u0297\u0298\u0003N\'"+
		"\u0000\u0298\u02a5\u0006(\uffff\uffff\u0000\u0299\u029a\u0005L\u0000\u0000"+
		"\u029a\u029e\u0006(\uffff\uffff\u0000\u029b\u029c\u0005M\u0000\u0000\u029c"+
		"\u029e\u0006(\uffff\uffff\u0000\u029d\u0299\u0001\u0000\u0000\u0000\u029d"+
		"\u029b\u0001\u0000\u0000\u0000\u029e\u029f\u0001\u0000\u0000\u0000\u029f"+
		"\u02a0\u0006(\uffff\uffff\u0000\u02a0\u02a1\u0003N\'\u0000\u02a1\u02a2"+
		"\u0006(\uffff\uffff\u0000\u02a2\u02a4\u0001\u0000\u0000\u0000\u02a3\u029d"+
		"\u0001\u0000\u0000\u0000\u02a4\u02a7\u0001\u0000\u0000\u0000\u02a5\u02a3"+
		"\u0001\u0000\u0000\u0000\u02a5\u02a6\u0001\u0000\u0000\u0000\u02a6Q\u0001"+
		"\u0000\u0000\u0000\u02a7\u02a5\u0001\u0000\u0000\u0000\u02a8\u02a9\u0003"+
		"P(\u0000\u02a9\u02ba\u0006)\uffff\uffff\u0000\u02aa\u02ab\u0005S\u0000"+
		"\u0000\u02ab\u02b3\u0006)\uffff\uffff\u0000\u02ac\u02ad\u0005U\u0000\u0000"+
		"\u02ad\u02b3\u0006)\uffff\uffff\u0000\u02ae\u02af\u0005R\u0000\u0000\u02af"+
		"\u02b3\u0006)\uffff\uffff\u0000\u02b0\u02b1\u0005T\u0000\u0000\u02b1\u02b3"+
		"\u0006)\uffff\uffff\u0000\u02b2\u02aa\u0001\u0000\u0000\u0000\u02b2\u02ac"+
		"\u0001\u0000\u0000\u0000\u02b2\u02ae\u0001\u0000\u0000\u0000\u02b2\u02b0"+
		"\u0001\u0000\u0000\u0000\u02b3\u02b4\u0001\u0000\u0000\u0000\u02b4\u02b5"+
		"\u0006)\uffff\uffff\u0000\u02b5\u02b6\u0003P(\u0000\u02b6\u02b7\u0006"+
		")\uffff\uffff\u0000\u02b7\u02b9\u0001\u0000\u0000\u0000\u02b8\u02b2\u0001"+
		"\u0000\u0000\u0000\u02b9\u02bc\u0001\u0000\u0000\u0000\u02ba\u02b8\u0001"+
		"\u0000\u0000\u0000\u02ba\u02bb\u0001\u0000\u0000\u0000\u02bbS\u0001\u0000"+
		"\u0000\u0000\u02bc\u02ba\u0001\u0000\u0000\u0000\u02bd\u02be\u0003R)\u0000"+
		"\u02be\u02cb\u0006*\uffff\uffff\u0000\u02bf\u02c0\u0005V\u0000\u0000\u02c0"+
		"\u02c4\u0006*\uffff\uffff\u0000\u02c1\u02c2\u0005W\u0000\u0000\u02c2\u02c4"+
		"\u0006*\uffff\uffff\u0000\u02c3\u02bf\u0001\u0000\u0000\u0000\u02c3\u02c1"+
		"\u0001\u0000\u0000\u0000\u02c4\u02c5\u0001\u0000\u0000\u0000\u02c5\u02c6"+
		"\u0006*\uffff\uffff\u0000\u02c6\u02c7\u0003R)\u0000\u02c7\u02c8\u0006"+
		"*\uffff\uffff\u0000\u02c8\u02ca\u0001\u0000\u0000\u0000\u02c9\u02c3\u0001"+
		"\u0000\u0000\u0000\u02ca\u02cd\u0001\u0000\u0000\u0000\u02cb\u02c9\u0001"+
		"\u0000\u0000\u0000\u02cb\u02cc\u0001\u0000\u0000\u0000\u02ccU\u0001\u0000"+
		"\u0000\u0000\u02cd\u02cb\u0001\u0000\u0000\u0000\u02ce\u02cf\u0003T*\u0000"+
		"\u02cf\u02d7\u0006+\uffff\uffff\u0000\u02d0\u02d1\u0005I\u0000\u0000\u02d1"+
		"\u02d2\u0006+\uffff\uffff\u0000\u02d2\u02d3\u0003T*\u0000\u02d3\u02d4"+
		"\u0006+\uffff\uffff\u0000\u02d4\u02d6\u0001\u0000\u0000\u0000\u02d5\u02d0"+
		"\u0001\u0000\u0000\u0000\u02d6\u02d9\u0001\u0000\u0000\u0000\u02d7\u02d5"+
		"\u0001\u0000\u0000\u0000\u02d7\u02d8\u0001\u0000\u0000\u0000\u02d8W\u0001"+
		"\u0000\u0000\u0000\u02d9\u02d7\u0001\u0000\u0000\u0000\u02da\u02db\u0003"+
		"V+\u0000\u02db\u02e3\u0006,\uffff\uffff\u0000\u02dc\u02dd\u0005K\u0000"+
		"\u0000\u02dd\u02de\u0006,\uffff\uffff\u0000\u02de\u02df\u0003V+\u0000"+
		"\u02df\u02e0\u0006,\uffff\uffff\u0000\u02e0\u02e2\u0001\u0000\u0000\u0000"+
		"\u02e1\u02dc\u0001\u0000\u0000\u0000\u02e2\u02e5\u0001\u0000\u0000\u0000"+
		"\u02e3\u02e1\u0001\u0000\u0000\u0000\u02e3\u02e4\u0001\u0000\u0000\u0000"+
		"\u02e4Y\u0001\u0000\u0000\u0000\u02e5\u02e3\u0001\u0000\u0000\u0000\u02e6"+
		"\u02e7\u0003X,\u0000\u02e7\u02ef\u0006-\uffff\uffff\u0000\u02e8\u02e9"+
		"\u0005J\u0000\u0000\u02e9\u02ea\u0006-\uffff\uffff\u0000\u02ea\u02eb\u0003"+
		"X,\u0000\u02eb\u02ec\u0006-\uffff\uffff\u0000\u02ec\u02ee\u0001\u0000"+
		"\u0000\u0000\u02ed\u02e8\u0001\u0000\u0000\u0000\u02ee\u02f1\u0001\u0000"+
		"\u0000\u0000\u02ef\u02ed\u0001\u0000\u0000\u0000\u02ef\u02f0\u0001\u0000"+
		"\u0000\u0000\u02f0[\u0001\u0000\u0000\u0000\u02f1\u02ef\u0001\u0000\u0000"+
		"\u0000\u02f2\u02f3\u0003Z-\u0000\u02f3\u02fb\u0006.\uffff\uffff\u0000"+
		"\u02f4\u02f5\u0005O\u0000\u0000\u02f5\u02f6\u0006.\uffff\uffff\u0000\u02f6"+
		"\u02f7\u0003Z-\u0000\u02f7\u02f8\u0006.\uffff\uffff\u0000\u02f8\u02fa"+
		"\u0001\u0000\u0000\u0000\u02f9\u02f4\u0001\u0000\u0000\u0000\u02fa\u02fd"+
		"\u0001\u0000\u0000\u0000\u02fb\u02f9\u0001\u0000\u0000\u0000\u02fb\u02fc"+
		"\u0001\u0000\u0000\u0000\u02fc]\u0001\u0000\u0000\u0000\u02fd\u02fb\u0001"+
		"\u0000\u0000\u0000\u02fe\u02ff\u0003\\.\u0000\u02ff\u0307\u0006/\uffff"+
		"\uffff\u0000\u0300\u0301\u0005P\u0000\u0000\u0301\u0302\u0006/\uffff\uffff"+
		"\u0000\u0302\u0303\u0003\\.\u0000\u0303\u0304\u0006/\uffff\uffff\u0000"+
		"\u0304\u0306\u0001\u0000\u0000\u0000\u0305\u0300\u0001\u0000\u0000\u0000"+
		"\u0306\u0309\u0001\u0000\u0000\u0000\u0307\u0305\u0001\u0000\u0000\u0000"+
		"\u0307\u0308\u0001\u0000\u0000\u0000\u0308_\u0001\u0000\u0000\u0000\u0309"+
		"\u0307\u0001\u0000\u0000\u0000\u030a\u030b\u0003^/\u0000\u030b\u030c\u0006"+
		"0\uffff\uffff\u0000\u030c\u030d\u0005*\u0000\u0000\u030d\u030e\u0003d"+
		"2\u0000\u030e\u030f\u00060\uffff\uffff\u0000\u030f\u0310\u00059\u0000"+
		"\u0000\u0310\u0311\u0003`0\u0000\u0311\u0312\u00060\uffff\uffff\u0000"+
		"\u0312\u0317\u0001\u0000\u0000\u0000\u0313\u0314\u0003^/\u0000\u0314\u0315"+
		"\u00060\uffff\uffff\u0000\u0315\u0317\u0001\u0000\u0000\u0000\u0316\u030a"+
		"\u0001\u0000\u0000\u0000\u0316\u0313\u0001\u0000\u0000\u0000\u0317a\u0001"+
		"\u0000\u0000\u0000\u0318\u0319\u0003F#\u0000\u0319\u0330\u00061\uffff"+
		"\uffff\u0000\u031a\u031b\u0005,\u0000\u0000\u031b\u0331\u00061\uffff\uffff"+
		"\u0000\u031c\u031d\u0005-\u0000\u0000\u031d\u0331\u00061\uffff\uffff\u0000"+
		"\u031e\u031f\u00054\u0000\u0000\u031f\u0331\u00061\uffff\uffff\u0000\u0320"+
		"\u0321\u00050\u0000\u0000\u0321\u0331\u00061\uffff\uffff\u0000\u0322\u0323"+
		"\u00051\u0000\u0000\u0323\u0331\u00061\uffff\uffff\u0000\u0324\u0325\u0005"+
		"/\u0000\u0000\u0325\u0331\u00061\uffff\uffff\u0000\u0326\u0327\u00055"+
		"\u0000\u0000\u0327\u0331\u00061\uffff\uffff\u0000\u0328\u0329\u00052\u0000"+
		"\u0000\u0329\u0331\u00061\uffff\uffff\u0000\u032a\u032b\u00053\u0000\u0000"+
		"\u032b\u0331\u00061\uffff\uffff\u0000\u032c\u032d\u0005.\u0000\u0000\u032d"+
		"\u0331\u00061\uffff\uffff\u0000\u032e\u032f\u00056\u0000\u0000\u032f\u0331"+
		"\u00061\uffff\uffff\u0000\u0330\u031a\u0001\u0000\u0000\u0000\u0330\u031c"+
		"\u0001\u0000\u0000\u0000\u0330\u031e\u0001\u0000\u0000\u0000\u0330\u0320"+
		"\u0001\u0000\u0000\u0000\u0330\u0322\u0001\u0000\u0000\u0000\u0330\u0324"+
		"\u0001\u0000\u0000\u0000\u0330\u0326\u0001\u0000\u0000\u0000\u0330\u0328"+
		"\u0001\u0000\u0000\u0000\u0330\u032a\u0001\u0000\u0000\u0000\u0330\u032c"+
		"\u0001\u0000\u0000\u0000\u0330\u032e\u0001\u0000\u0000\u0000\u0331\u0332"+
		"\u0001\u0000\u0000\u0000\u0332\u0333\u0003d2\u0000\u0333\u0334\u00061"+
		"\uffff\uffff\u0000\u0334c\u0001\u0000\u0000\u0000\u0335\u0336\u0003`0"+
		"\u0000\u0336\u0337\u00062\uffff\uffff\u0000\u0337e\u0001\u0000\u0000\u0000"+
		":is{\u0096\u009f\u00ac\u00ba\u00c0\u00c7\u00ca\u00e3\u00eb\u00f0\u0101"+
		"\u010a\u0117\u0120\u012f\u0135\u013f\u0147\u014d\u017b\u0185\u0187\u0198"+
		"\u01c0\u01c7\u01d3\u01e0\u01e7\u01fb\u020b\u0213\u021e\u022d\u0243\u0245"+
		"\u0258\u0266\u0271\u027b\u0283\u028c\u0294\u029d\u02a5\u02b2\u02ba\u02c3"+
		"\u02cb\u02d7\u02e3\u02ef\u02fb\u0307\u0316\u0330";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}