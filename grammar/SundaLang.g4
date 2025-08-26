grammar SundaLang;

// ===== PARSER RULES =====

program
    : (packageDeclaration | importDeclaration | typeDeclaration)* EOF
    ;

packageDeclaration
    : 'paket' qualifiedName ';'
    ;

importDeclaration
    : 'asupkeun' qualifiedName ('.' '*')? ';'
    ;

typeDeclaration
    : classDeclaration
    | interfaceDeclaration
    ;

classDeclaration
    : modifier* 'kelas' IDENTIFIER typeParameters?
      ('turunan' type)?
      ('ngalarapkeun' typeList)?
      '{' memberDeclaration* '}'
    ;

interfaceDeclaration
    : modifier* 'antarmuka' IDENTIFIER typeParameters?
      ('turunan' typeList)?
      '{' memberDeclaration* '}'
    ;

memberDeclaration
    : fieldDeclaration
    | methodDeclaration
    | constructorDeclaration
    ;

fieldDeclaration
    : modifier* type IDENTIFIER ('=' expression)? ';'
    ;

methodDeclaration
    : modifier* type IDENTIFIER '(' parameterList? ')' block
    ;

constructorDeclaration
    : modifier* IDENTIFIER '(' parameterList? ')' block
    ;

modifier
    : 'umum'        // public
    | 'pribadi'     // private
    | 'dilindungi'  // protected
    | 'statis'      // static
    | 'konstanta'   // final
    | 'abstrak'     // abstract
    | 'sinkron'     // synchronized
    ;

type
    : primitiveType
    | referenceType
    ;

primitiveType
    : 'bilangan'        // int
    | 'bilangan_panjang' // long
    | 'pecah'           // float
    | 'pecah_gede'      // double
    | 'huruf'           // char
    | 'bener_salah'     // boolean
    | 'void'
    | 'henteu_aya'      // void (alternative)
    ;

referenceType
    : IDENTIFIER typeArguments?
    | 'teks'            // String
    | 'daptar' '<' type '>'
    | 'peta' '<' type ',' type '>'
    | type '[' ']'      // array
    ;

typeParameters
    : '<' typeParameter (',' typeParameter)* '>'
    ;

typeParameter
    : IDENTIFIER ('turunan' type)?
    ;

typeArguments
    : '<' type (',' type)* '>'
    ;

typeList
    : type (',' type)*
    ;

parameterList
    : parameter (',' parameter)*
    ;

parameter
    : type IDENTIFIER
    ;

qualifiedName
    : IDENTIFIER ('.' IDENTIFIER)*
    ;

// ===== STATEMENTS =====

block
    : '{' statement* '}'
    ;

statement
    : block
    | ifStatement
    | whileStatement
    | doWhileStatement
    | forStatement
    | forEachStatement
    | switchStatement
    | tryStatement
    | returnStatement
    | throwStatement
    | breakStatement
    | continueStatement
    | expressionStatement
    | emptyStatement
    ;

ifStatement
    : 'mun' '(' expression ')' statement ('sanes' statement)?
    ;

whileStatement
    : 'samentawis' '(' expression ')' statement
    ;

doWhileStatement
    : 'laksanakeun' statement 'samentawis' '(' expression ')' ';'
    ;

forStatement
    : 'pikeun' '(' forInit? ';' expression? ';' forUpdate? ')' statement
    ;

forEachStatement
    : 'pikeun' '(' type IDENTIFIER ':' expression ')' statement
    ;

forInit
    : localVariableDeclaration
    | expressionList
    ;

forUpdate
    : expressionList
    ;

localVariableDeclaration
    : type IDENTIFIER ('=' expression)? (',' IDENTIFIER ('=' expression)?)*
    ;

switchStatement
    : 'sakumaha' '(' expression ')' '{'
      switchCase*
      defaultCase?
      '}'
    ;

switchCase
    : 'kasus' expression ':' statement*
    ;

defaultCase
    : 'standar' ':' statement*
    ;

tryStatement
    : 'coba' block
      catchClause*
      finallyClause?
    ;

catchClause
    : 'tangkep' '(' type IDENTIFIER ')' block
    ;

finallyClause
    : 'ahirna' block
    ;

returnStatement
    : 'mikeun' expression? ';'
    ;

throwStatement
    : 'lempar' expression ';'
    ;

breakStatement
    : 'eureun' ';'
    ;

continueStatement
    : 'teruskeun' ';'
    ;

expressionStatement
    : expression ';'
    ;

emptyStatement
    : ';'
    ;

// ===== EXPRESSIONS =====

expressionList
    : expression (',' expression)*
    ;

expression
    : assignmentExpression
    ;

assignmentExpression
    : conditionalExpression
    | conditionalExpression assignmentOperator assignmentExpression
    ;

assignmentOperator
    : '=' | '+=' | '-=' | '*=' | '/=' | '%='
    ;

conditionalExpression
    : logicalOrExpression ('?' expression ':' conditionalExpression)?
    ;

logicalOrExpression
    : logicalAndExpression ('||' logicalAndExpression)*
    ;

logicalAndExpression
    : equalityExpression ('&&' equalityExpression)*
    ;

equalityExpression
    : relationalExpression (('==' | '!=') relationalExpression)*
    ;

relationalExpression
    : additiveExpression (('<' | '>' | '<=' | '>=') additiveExpression)*
    ;

additiveExpression
    : multiplicativeExpression (('+' | '-') multiplicativeExpression)*
    ;

multiplicativeExpression
    : unaryExpression (('*' | '/' | '%') unaryExpression)*
    ;

unaryExpression
    : '+' unaryExpression
    | '-' unaryExpression
    | '!' unaryExpression
    | '~' unaryExpression
    | '++' unaryExpression
    | '--' unaryExpression
    | postfixExpression
    ;

postfixExpression
    : primaryExpression postfixOperator*
    ;

postfixOperator
    : '[' expression ']'                    // array access
    | '(' expressionList? ')'               // method call
    | '.' IDENTIFIER                        // field access
    | '++'
    | '--'
    ;

primaryExpression
    : literal
    | 'ieu'                                 // this
    | 'super'
    | 'indung'                              // super (alternative)
    | IDENTIFIER
    | '(' expression ')'
    | 'anyar' type ('(' expressionList? ')')? // object creation
    | type '.' 'kelas'                      // class literal
    ;

literal
    : INTEGER_LITERAL
    | FLOAT_LITERAL
    | STRING_LITERAL
    | CHAR_LITERAL
    | BOOLEAN_LITERAL
    | NULL_LITERAL
    ;

// ===== LEXER RULES =====

// Keywords
PAKET: 'paket';
ASUPKEUN: 'asupkeun';
KELAS: 'kelas';
ANTARMUKA: 'antarmuka';
UMUM: 'umum';
PRIBADI: 'pribadi';
DILINDUNGI: 'dilindungi';
STATIS: 'statis';
KONSTANTA: 'konstanta';
ABSTRAK: 'abstrak';
SINKRON: 'sinkron';
ANYAR: 'anyar';
MUN: 'mun';
SANES: 'sanes';
SAKUMAHA: 'sakumaha';
KASUS: 'kasus';
STANDAR: 'standar';
PIKEUN: 'pikeun';
SAMENTAWIS: 'samentawis';
LAKSANAKEUN: 'laksanakeun';
MIKEUN: 'mikeun';
LEMPAR: 'lempar';
COBA: 'coba';
TANGKEP: 'tangkep';
AHIRNA: 'ahirna';
TURUNAN: 'turunan';
NGALARAPKEUN: 'ngalarapkeun';
EUREUN: 'eureun';
TERUSKEUN: 'teruskeun';
IEU: 'ieu';
SUPER: 'super';
INDUNG: 'indung';

// Primitive types
BILANGAN: 'bilangan';
BILANGAN_PANJANG: 'bilangan_panjang';
PECAH: 'pecah';
PECAH_GEDE: 'pecah_gede';
HURUF: 'huruf';
TEKS: 'teks';
BENER_SALAH: 'bener_salah';
VOID: 'void';
HENTEU_AYA: 'henteu_aya';
DAPTAR: 'daptar';
PETA: 'peta';

// Literals
BOOLEAN_LITERAL: 'bener' | 'palsu';
NULL_LITERAL: 'null';

INTEGER_LITERAL
    : [0-9]+
    | '0x' [0-9a-fA-F]+
    | '0b' [01]+
    ;

FLOAT_LITERAL
    : [0-9]+ '.' [0-9]+ ([eE] [+-]? [0-9]+)? [fFdD]?
    | [0-9]+ ([eE] [+-]? [0-9]+)? [fFdD]
    ;

STRING_LITERAL
    : '"' (~["\\\r\n] | EscapeSequence)* '"'
    ;

CHAR_LITERAL
    : '\'' (~['\\
] | EscapeSequence) '\''
    ;

fragment EscapeSequence
    : '\\' [btnfr"'\\]
    | '\\' [0-3]? [0-7] [0-7]
    | '\\' 'u' [0-9a-fA-F] [0-9a-fA-F] [0-9a-fA-F] [0-9a-fA-F]
    ;

// Identifiers
IDENTIFIER
    : [a-zA-Z_$] [a-zA-Z0-9_$]*
    ;

// Operators and punctuation
ASSIGN: '=';
PLUS_ASSIGN: '+=';
MINUS_ASSIGN: '-=';
MULT_ASSIGN: '*=';
DIV_ASSIGN: '/=';
MOD_ASSIGN: '%=';

EQ: '==';
NE: '!=';
LT: '<';
LE: '<=';
GT: '>';
GE: '>=';

PLUS: '+';
MINUS: '-';
MULT: '*';
DIV: '/';
MOD: '%';

AND: '&&';
OR: '||';
NOT: '!';

BITWISE_AND: '&';
BITWISE_OR: '|';
BITWISE_XOR: '^';
BITWISE_NOT: '~';
LEFT_SHIFT: '<<';
RIGHT_SHIFT: '>>';
UNSIGNED_RIGHT_SHIFT: '>>>';

INCREMENT: '++';
DECREMENT: '--';

QUESTION: '?';
COLON: ':';
SEMICOLON: ';';
COMMA: ',';
DOT: '.';

LPAREN: '(';
RPAREN: ')';
LBRACE: '{';
RBRACE: '}';
LBRACKET: '[';
RBRACKET: ']';

// Whitespace and comments
WS: [ \t\r\n]+ -> skip;

LINE_COMMENT: '//' ~[\r\n]* -> skip;

BLOCK_COMMENT: '/*' .*? '*/' -> skip;