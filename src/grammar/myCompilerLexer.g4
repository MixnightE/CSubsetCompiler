lexer grammar myCompilerLexer;

@header {
  package grammar.runtime;
}

/* #region Lexer */
/* Preprocessor */
/*
 PreprocessorInclude: '#' Ws? 'include' Ws? (LT_HEADER | String); PreprocessorDefine: '#' Ws?
 'define' Ws+ Id (~[\r\n])*; PreprocessorUndef: '#' Ws? 'undef' Ws+ Id; PreprocessorIfdef: '#' Ws?
 'ifdef' Ws+ Id; PreprocessorIfndef: '#' Ws? 'ifndef' Ws+ Id; PreprocessorElse: '#' Ws? 'else';
 PreprocessorElif: '#' Ws? 'elif' (~[\r\n])*; PreprocessorEndif: '#' Ws? 'endif'; fragment
 LT_HEADER: '<' ~[>]* '>';
 */
MultilineMacro
	: '#'
	(
		~[\n]*? '\\' '\r'? '\n'
	)+ ~[\n]+ -> skip
	;

Macro
	: '#' ~ [\n]* -> skip
	;

/* Keywords */
For
	: 'for'
	;

While
	: 'while'
	;

Do
	: 'do'
	;

Break
	: 'break'
	;

Continue
	: 'continue'
	;

Return
	: 'return'
	;

If
	: 'if'
	;

Elif
	: 'elif'
	;

Else
	: 'else'
	;

Switch
	: 'switch'
	;

Case
	: 'case'
	;

Default
	: 'default'
	;

Goto
	: 'goto'
	;

Const
	: 'const'
	;

Extern
	: 'extern'
	;

Static
	: 'static'
	;

Register
	: 'register'
	;

Auto
	: 'auto'
	;

Volatile
	: 'volatile'
	;

Restrict
	: 'restrict'
	;

Generic
	: '_Generic'
	;

Struct
	: 'struct'
	;

Union
	: 'union'
	;

Enum
	: 'enum'
	;

Sizeof
	: 'sizeof'
	;

Typedef
	: 'typedef'
	;

/* Types */
I64
	:
	(
		'i64'
		| 'long'
	)
	;

U64
	:
	(
		'u64'
		| 'ulong'
	)
	;

I32
	:
	(
		'i32'
		| 'int'
	)
	;

U32
	:
	(
		'u32'
		| 'uint'
	)
	;

I16
	:
	(
		'i16'
		| 'short'
	)
	;

U16
	:
	(
		'u16'
		| 'ushort'
	)
	;

F32
	:
	(
		'f32'
		| 'float'
	)
	;

F64
	:
	(
		'f64'
		| 'double'
	)
	;

Bool
	: 'bool'
	;

Char
	: 'char'
	;

Void
	: 'void'
	;

Null
	: 'NULL'
	;

/* Operators */
// macros
Hash
	: '#'
	;

// Special
Question
	: '?'
	;

Ellipsis
	: '...'
	;

// Assignment operators
Assign
	: '='
	;

AssignAdd
	: '+='
	;

AssignSub
	: '-='
	;

AssignMul
	: '*='
	;

AssignDiv
	: '/='
	;

AssignMod
	: '%='
	;

AssignSL
	: '<<='
	;

AssignSr
	: '>>='
	;

AssignAnd
	: '&='
	;

AssignOr
	: '|='
	;

AssignXor
	: '^='
	;

// Access operators
Dot
	: '.'
	;

Arrow
	: '->'
	;

// separators
Colon
	: ':'
	;

Comma
	: ','
	;

Semi
	: ';'
	;

// In/Decrease Operators
PlusPlus
	: '++'
	;

MinusMinus
	: '--'
	;

// Brackets operators
Lparen
	: '('
	;

Rparen
	: ')'
	;

Lbracket
	: '['
	;

Rbracket
	: ']'
	;

Lbrace
	: '{'
	;

Rbrace
	: '}'
	;

// Arithmetic operators
Plus
	: '+'
	;

Minus
	: '-'
	;

Mul
	: '*'
	;

Div
	: '/'
	;

Mod
	: '%'
	;

// Bitwise operators
And
	: '&'
	;

Or
	: '|'
	;

Xor
	: '^'
	;

Shl
	: '<<'
	;

Shr
	: '>>'
	;

Not
	: '~'
	;

// Logical operators
AndAnd
	: '&&'
	;

OrOr
	: '||'
	;

LogicNot
	: '!'
	;

// Comparison operators
Lt
	: '<'
	;

Gt
	: '>'
	;

Lte
	: '<='
	;

Gte
	: '>='
	;

Eq
	: '=='
	;

Neq
	: '!='
	;

/* literals */
True
	: 'true'
	;

False
	: 'false'
	;

/* Numbers */
Int
	:
	(
		Dex
		| Hex
		| Oct
		| Bin
	) IntSuffix
	;

fragment Dex
	: '0'
	| [1-9]Digit*
	;

fragment Hex
	: '0' [xX] HexDigit+
	;

fragment Oct
	: '0' [oO] OctDigit+
	;

fragment Bin
	: '0' [bB] BinDigit+
	;

fragment IntSuffix
	:
	(
		[uU] [lL]?
		| [lL] [uU]?
	)?
	;

Float
	:
	(
		Float1
		| Float2
		| Float3
	) FloatSuffix?
	;

fragment Float1
	:
	(
		Float2
		| Float3
	) Exp
	;

fragment Float2
	: Digit+ '.' Digit*
	;

fragment Float3
	: '.' Digit+
	;

fragment Exp
	: [eE] [+-]? Digit+
	;

fragment FloatSuffix
	: [flFL]
	;

fragment Digit
	: [0-9]
	;

fragment HexDigit
	: [0-9a-fA-F]
	;

fragment OctDigit
	: [0-7]
	;

fragment BinDigit
	: [01]
	;

/* Identifiers */
Id
	: Letter
	(
		Letter
		| Digit
	)*
	;

fragment Letter
	: [a-zA-Z_]
	;

// Strings
String
	: '"'
	(
		~["\\\r\n]
		| Escape
		| '\\\n'
		| '\\\r\n'
	)* '"'
	;

Character
	: '\''
	(
		~['\\\r\n]
		| Escape
	) '\''
	;

fragment Escape
	: '\\' ['"?abfnrtv\\]
	;

// Whitespace & comments
Ws
	: [ \t\r\n]+	-> skip
	;							// whitespace

Nl
	:
	(
		'\r' '\n'?
		| '\n'
	)	-> skip
	;	// newline

Lc
	: '//' .*? '\n'	-> skip
	;								// line comment

Bc
	: '/*' .*? '*/'	-> skip
	;								// block comment<EOF>

/* #endregion */