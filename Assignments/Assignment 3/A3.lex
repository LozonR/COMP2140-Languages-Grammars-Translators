import java_cup.runtime.*;
%%

%implements java_cup.runtime.Scanner
%type Symbol
%function next_token
%class A3Scanner
%eofval{ return null;
%eofval}

IDENTIFIER = [A-Za-z][A-Za-z0-9]*
NUM = [0-9]+(\.[0-9]+)?

%%

{IDENTIFIER} {return new Symbol(A3Symbol.Id, yytext()); }
{NUM} {return new Symbol(A3Symbol.Num, Integer.valueOf(yytext())); }
"(" {return new Symbol(A3Symbol.LPAREN, "("); }
")" {return new Symbol(A3Symbol.RPAREN, ")"); }
"*" {return new Symbol(A3Symbol.TIMES, "*"); }
"/" {return new Symbol(A3Symbol.DIV, "/"); }
"+" {return new Symbol(A3Symbol.ADD, "+"); }
"-" {return new Symbol(A3Symbol.SUB, "-"); }
"==" {return new Symbol(A3Symbol.DEQUALS, "=="); }
"!=" {return new Symbol(A3Symbol.NEQUALS, "!="); }
"," {return new Symbol(A3Symbol.COMMA, ","); }
.|\n|\r {}