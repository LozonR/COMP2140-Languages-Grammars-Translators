import java_cup.runtime.*;
%%

%implements java_cup.runtime.Scanner
%type Symbol
%function next_token
%class A3Scanner
%eofval{ return null;
%eofval}

%state COMMENTSTATE

ID = [a-zA-Z][a-zA-Z0-9]*
QString = \"[^\"]*\"|\'[^\']*\'
NUM = [0-9]+(\.[0-9]+)?
KEYWORDS = INT|REAL|STRING|MAIN|WRITE|READ|IF|ELSE|RETURN|BEGIN|END

%%
<YYINITIAL> "/**" { yybegin(COMMENTSTATE); }
<COMMENTSTATE> "**/" { yybegin(YYINITIAL); }

<YYINITIAL> {QString} { return new Symbol(A3Symbol.QString); }

<YYINITIAL> {KEYWORDS} { 
    switch (yytext()) {
        case "INT":
            return new Symbol(A3Symbol.INT);
        case "REAL":
            return new Symbol(A3Symbol.REAL);
        case "STRING":
            return new Symbol(A3Symbol.STRING);
        case "MAIN":
            return new Symbol(A3Symbol.MAIN);
        case "WRITE":
            return new Symbol(A3Symbol.WRITE);
        case "READ":
            return new Symbol(A3Symbol.READ);
        case "IF":
            return new Symbol(A3Symbol.IF);
        case "ELSE":
            return new Symbol(A3Symbol.ELSE);
        case "RETURN":
            return new Symbol(A3Symbol.RETURN);
        case "BEGIN":
            return new Symbol(A3Symbol.BEGIN);
        case "END":
            return new Symbol(A3Symbol.END);
    }
}

<YYINITIAL> {ID} { return new Symbol(A3Symbol.Id); }

<YYINITIAL> "(" { return new Symbol(A3Symbol.LPAREN); }
<YYINITIAL> ")" { return new Symbol(A3Symbol.RPAREN); }
<YYINITIAL> "," { return new Symbol(A3Symbol.COMMA); }
<YYINITIAL> ";" { return new Symbol(A3Symbol.SEMI); }
<YYINITIAL> "+" { return new Symbol(A3Symbol.PLUS); }
<YYINITIAL> "-" { return new Symbol(A3Symbol.MINUS); }
<YYINITIAL> "*" { return new Symbol(A3Symbol.TIMES); }
<YYINITIAL> "/" { return new Symbol(A3Symbol.DIVIDE); }
<YYINITIAL> "=" { return new Symbol(A3Symbol.EQUALS); }
<YYINITIAL> "==" { return new Symbol(A3Symbol.DEQUALS); }
<YYINITIAL> "!=" { return new Symbol(A3Symbol.NEQUALS); }

<YYINITIAL> {NUM} { return new Symbol(A3Symbol.Num, Integer.valueOf(yytext())); }

\r|\n {}
. {}
