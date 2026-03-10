import java_cup.runtime.*;

%%

%cup
%class A4Scanner

%state _0, _1

%init{
    yybegin(_0);
%init}

%%

<_0> "/**" {yybegin(_1);}
<_1> "**/" {yybegin(_0);}
<_1> . {}

<_0> (\"[^\"]*\"|['][^']*['])|WRITE|READ|IF|ELSE|RETURN|BEGIN|END|MAIN|STRING|INT|REAL|"("|")"|\+|-|\*|/|==|!=|=|,|;|([0-9]+(\.[0-9]+)?)|([A-Za-z][A-Za-z0-9]*)|TRUE|FALSE {
    for (int _3 = 0; _3 < 23; _3++) {
        String _4 = yytext().replace("\'", "\"");
        if (_4.matches("\"[^\"]*\"|___WRITE---READ---IF---ELSE---RETURN---BEGIN---END---MAIN---STRING---INT---REAL---TRUE|FALSE___[A-Za-z][A-Za-z0-9]*___[0-9]+(\\.[0-9]+)?___\\(___\\)___\\+|-___\\*|/___==|!=___=___,___;".split("---|___")[_3])) {
            return new Symbol(_3 + 2, _4.matches("\"[^\"]*\"") ? _4 : _4.toLowerCase());
        }
    }
}


\t|\r|\n|" " {}
<_0> . {return new Symbol(1);}