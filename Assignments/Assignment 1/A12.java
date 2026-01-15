import java.io.*;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.*;

// Current word count: 29
// Last submission: 2026-01-15 16:00:07

class A12 {
  public static void main(String[] args) throws Exception {
    Set<String> ids = getIdRegex(args[0]);
    for (String id: ids) System.out.println(id);
  }

  static Set<String> getIdRegex(String $__) throws Exception {
    char[] $_ = new char[32767];
    (new FileReader($__)).read($_);

    Set<String> $___ = new HashSet<>();
    for (String $ : String.valueOf($_).split("(\"[^\"]*\")|\"|(WRITEaaaREADaaaIFaaaELSEaaaRETURNaaaBEGINaaaENDaaaMAINaaaSTRINGaaaINTaaaREAL)|[\\W_]".replaceAll("aaa", "|"))) $___.add($);
    $___.remove("");
    return $___;
  }
}

