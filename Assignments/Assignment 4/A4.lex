import java_cup.runtime.*;

%%

%cup
%class A4Scanner

%state DEFAULT, COMMENT

%init{
    yybegin(DEFAULT);
%init}

IDENTIFIERS = [A-Za-z][A-Za-z0-9]*
NUMBERS = [0-9]+(\.[0-9]+)?
QSTRING = \"[^\"]*\"|\'[^\']*\'

%%

<DEFAULT> {QSTRING} {return new Symbol(A4Symbol.QString, yytext());}

<DEFAULT> "/**" {yybegin(COMMENT);}
<COMMENT> "**/" {yybegin(DEFAULT);}
<COMMENT> . {}

<DEFAULT> WRITE {return new Symbol(A4Symbol.WRITE, yytext());}
<DEFAULT> READ {return new Symbol(A4Symbol.READ, yytext());}
<DEFAULT> IF {return new Symbol(A4Symbol.IF, yytext());}
<DEFAULT> ELSE {return new Symbol(A4Symbol.ELSE, yytext());}
<DEFAULT> RETURN {return new Symbol(A4Symbol.RETURN, yytext());}
<DEFAULT> BEGIN {return new Symbol(A4Symbol.BEGIN, yytext());}
<DEFAULT> END {return new Symbol(A4Symbol.END, yytext());}
<DEFAULT> MAIN {return new Symbol(A4Symbol.MAIN, yytext());}
<DEFAULT> STRING {return new Symbol(A4Symbol.STRING, yytext());}
<DEFAULT> INT {return new Symbol(A4Symbol.INT, yytext());}
<DEFAULT> REAL {return new Symbol(A4Symbol.REAL, yytext());}
<DEFAULT> TRUE {return new Symbol(A4Symbol.TRUE, yytext());}
<DEFAULT> FALSE {return new Symbol(A4Symbol.FALSE, yytext());}

<DEFAULT> {IDENTIFIERS} {return new Symbol(A4Symbol.IDENTIFIER, yytext());}
<DEFAULT> {NUMBERS} {return new Symbol(A4Symbol.NUMBER, yytext());}

<DEFAULT> "(" {return new Symbol(A4Symbol.LPAREN, yytext());}
<DEFAULT> ")" {return new Symbol(A4Symbol.RPAREN, yytext());}
<DEFAULT> "+" {return new Symbol(A4Symbol.PLUS, yytext());}
<DEFAULT> "-" {return new Symbol(A4Symbol.MINUS, yytext());}
<DEFAULT> "*" {return new Symbol(A4Symbol.TIMES, yytext());}
<DEFAULT> "/" {return new Symbol(A4Symbol.QUOTIENT, yytext());}
<DEFAULT> "==" {return new Symbol(A4Symbol.DEQUALS, yytext());}
<DEFAULT> "!=" {return new Symbol(A4Symbol.NEQUALS, yytext());}
<DEFAULT> "=" {return new Symbol(A4Symbol.EQUALS, yytext());}
<DEFAULT> "," {return new Symbol(A4Symbol.COMMA, yytext());}
<DEFAULT> ";" {return new Symbol(A4Symbol.SEMI, yytext());}

\t|\r|\n|" " {}
<DEFAULT> . {return new Symbol(A4Symbol.error);}