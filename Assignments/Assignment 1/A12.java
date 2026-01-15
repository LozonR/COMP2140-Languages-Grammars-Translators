import java.io.*;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.*;

// Current word count: 43
// Last submission: 2026-01-15 13:50:26

class A12 {
  public static void main(String[] args) throws Exception {
    Set<String> ids = getIdRegex(args[0]);
    for (String id: ids) System.out.println(id);
  }

  static Set<String> getIdRegex(String fileName) throws Exception {
    char[] buf = new char[32767];
    (new FileReader(fileName)).read(buf);

    Set<String> identifers = new HashSet<>();
    for (String id : String.valueOf(buf).replaceAll("\"[^\"]*\"", "|").split("WRITEaaaREADaaaIFaaaELSEaaaRETURNaaaBEGINaaaENDaaaMAINaaaSTRINGaaaINTaaaREALaaa[\\Waaa_][^A-Za-z0-9]*".replaceAll("aaa", "|"))) identifers.add(id);
    identifers.remove("");
    return identifers;
  }
}

