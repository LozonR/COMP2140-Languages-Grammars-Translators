import java_cup.runtime.*;
%%

%implements java_cup.runtime.Scanner
%type Symbol
%function next_token
%class A3Scanner

%state _5
%state _6
%init{
    yybegin(_5);
%init}

_1 = [\101\102\103\104\105\106\107\110\111\112\113\114\115\116\117\120\121\122\123\124\125\126\127\130\131\132\141\142\143\144\145\146\147\150\151\152\153\154\155\156\157\160\161\162\163\164\165\166\167\170\171\172][\101\102\103\104\105\106\107\110\111\112\113\114\115\116\117\120\121\122\123\124\125\126\127\130\131\132\141\142\143\144\145\146\147\150\151\152\153\154\155\156\157\160\161\162\163\164\165\166\167\170\171\172\060\061\062\063\064\065\066\067\070\071]*
_2 = [\060\061\062\063\064\065\066\067\070\071]+(\.[\060\061\062\063\064\065\066\067\070\071]+)?
_3 = \"[^\"]*\"|\'[^\']*\'

%%
<_5> {_3} {return new Symbol(A3Symbol._20);}

<_5> "/**" {yybegin(_6);}
<_6> "**/" {yybegin(_5);}

<_5> \127\122\111\124\105 {return new Symbol(A3Symbol._0);}
<_5> \122\105\101\104 {return new Symbol(A3Symbol._1);}
<_5> \111\106 {return new Symbol(A3Symbol._2);}
<_5> \105\114\123\105 {return new Symbol(A3Symbol._3);}
<_5> \122\105\124\125\122\116 {return new Symbol(A3Symbol._4);}
<_5> \102\105\107\111\116 {return new Symbol(A3Symbol._5);}
<_5> \105\116\104 {return new Symbol(A3Symbol._6);}
<_5> \115\101\111\116 {return new Symbol(A3Symbol._7);}
<_5> \123\124\122\111\116\107|\111\116\124|\122\105\101\114 {return new Symbol(A3Symbol._8);}

<_5> {_1} {return new Symbol(A3Symbol._9);}
<_5> {_2} {return new Symbol(A3Symbol._10);}

<_5> "(" {return new Symbol(A3Symbol._11);}
<_5> ")" {return new Symbol(A3Symbol._12);}
<_5> "+"|"-" {return new Symbol(A3Symbol._13);}
<_5> "*"|"/" {return new Symbol(A3Symbol._14);}
<_5> "==" {return new Symbol(A3Symbol._16);}
<_5> "!=" {return new Symbol(A3Symbol._17);}
<_5> "=" {return new Symbol(A3Symbol._15);}
<_5> "," {return new Symbol(A3Symbol._18);}
<_5> ";" {return new Symbol(A3Symbol._19);}

\t|\r|\n|" " {}
<_5> . {return new Symbol(A3Symbol.error);}
<_6> . {}
