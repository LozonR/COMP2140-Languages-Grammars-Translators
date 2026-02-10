import java_cup.runtime.*;
%%

%implements java_cup.runtime.Scanner
%type Symbol
%function next_token
%class A3Scanner
%eofval{ return null;
%eofval}

%state COMMENT

IDENTIFIER = [A-Za-z][A-Za-z0-9]*
NUM = [0-9]+(\.[0-9]+)?
QUOTE = \"[^\"]*\"|\'[^\']*\'
KEYWORDS = WRITE|READ|IF|ELSE|RETURN|BEGIN|END|MAIN|STRING|INT|REAL

%%
<YYINITIAL> {QUOTE} {return new Symbol(A3Symbol.QString, yytext());}

<YYINITIAL> "/**" {yybegin(COMMENT);}
<COMMENT> "**/" {yybegin(YYINITIAL);}

<YYINITIAL> {KEYWORDS} {
    switch (yytext()) {
        case "WRITE":
            return new Symbol(A3Symbol.WRITE, yytext());

        case "READ":
            return new Symbol(A3Symbol.READ, yytext());
            
        case "IF":
            return new Symbol(A3Symbol.IF, yytext());
            
        case "ELSE":
            return new Symbol(A3Symbol.ELSE, yytext());
            
        case "RETURN":
            return new Symbol(A3Symbol.RETURN, yytext());
            
        case "BEGIN":
            return new Symbol(A3Symbol.BEGIN, yytext());
            
        case "END":
            return new Symbol(A3Symbol.END, yytext());
            
        case "MAIN":
            return new Symbol(A3Symbol.MAIN, yytext());
            
        case "STRING":
            return new Symbol(A3Symbol.STRING, yytext());
            
        case "INT":
            return new Symbol(A3Symbol.INT, yytext());
            
        case "REAL":
            return new Symbol(A3Symbol.REAL, yytext());
            
    }
}

<YYINITIAL> {IDENTIFIER} {return new Symbol(A3Symbol.Id, yytext());}
<YYINITIAL> {NUM} {return new Symbol(A3Symbol.Num, Integer.valueOf(yytext()));}

<YYINITIAL> "(" {return new Symbol(A3Symbol.LPAREN, "(");}
<YYINITIAL> ")" {return new Symbol(A3Symbol.RPAREN, ")");}
<YYINITIAL> "*" {return new Symbol(A3Symbol.TIMES, "*");}
<YYINITIAL> "/" {return new Symbol(A3Symbol.DIV, "/");}
<YYINITIAL> "+" {return new Symbol(A3Symbol.ADD, "+");}
<YYINITIAL> "-" {return new Symbol(A3Symbol.SUB, "-");}
<YYINITIAL> "==" {return new Symbol(A3Symbol.DEQUALS, "==");}
<YYINITIAL> "!=" {return new Symbol(A3Symbol.NEQUALS, "!=");}
<YYINITIAL> "=" {return new Symbol(A3Symbol.EQUALS, "=");}
<YYINITIAL> "," {return new Symbol(A3Symbol.COMMA, ",");}
<YYINITIAL> ";" {return new Symbol(A3Symbol.SEMI, ";");}

.|\n|\r {}