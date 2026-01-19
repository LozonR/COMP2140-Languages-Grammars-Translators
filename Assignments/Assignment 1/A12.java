import java.io.*;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.*;

// Current word count: 25
// Last submission: 2026-01-16 10:19:01

class A12 {
  public static void main(String[] args) throws Exception {
    Set<String> ids = getIdRegex(args[0]);
    for (String id: ids) System.out.println(id);
  }

  // $0 : fileName
  // $1 : buf
  // $2 : identifers
  // $3 : identifer

  static Set<String> getIdRegex(String $0) throws Exception {
    char[] $1 = new char[32767];
    (new FileReader($0)).read($1);

    Set<String> $2 = new HashSet<>();
    for (String $3 : String.valueOf($1).split("(\"[^\"]*\")|\"|(\127\122\111\124\105\174\122\105\101\104\174\111\106\174\105\114\123\105\174\122\105\124\125\122\116\174\102\105\107\111\116\174\105\116\104\174\115\101\111\116\174\123\124\122\111\116\107\174\111\116\124\174\122\105\101\114)|[\\\127_]")) $2.add($3);
    $2.remove("");
    return $2;
  }
}

