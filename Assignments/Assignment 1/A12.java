import java.io.*;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.*;

// Current word count: 26
// Last submission: 2026-01-15 16:44:41

class A12 {
  public static void main(String[] args) throws Exception {
    Set<String> ids = getIdRegex(args[0]);
    for (String id: ids) System.out.println(id);
  }

  static Set<String> getIdRegex(String $__) throws Exception {
    char[] $_ = new char[32767];
    (new FileReader($__)).read($_);

    Set<String> $___ = new HashSet<>();
    for (String $ : String.valueOf($_).split("(\"[^\"]*\")|\"|(\127\122\111\124\105\174\122\105\101\104\174\111\106\174\105\114\123\105\174\122\105\124\125\122\116\174\102\105\107\111\116\174\105\116\104\174\115\101\111\116\174\123\124\122\111\116\107\174\111\116\124\174\122\105\101\114)|[\\W_]")) $___.add($);
    $___.remove("");
    return $___;
  }
}

