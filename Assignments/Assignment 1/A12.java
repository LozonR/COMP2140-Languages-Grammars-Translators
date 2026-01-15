import java.io.*;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.*;

// Current word count: 45
// Last submission: 2026-01-15 13:30:50

class A12 {
  public static void main(String[] args) throws Exception {
    Set<String> ids = getIdRegex(args[0]);
    for (String id: ids) System.out.println(id);
  }

  static Set<String> getIdRegex(String fileName) throws Exception {
    char[] buf = new char[32767];
    (new FileReader(fileName)).read(buf);

    Set<String> identifers = new HashSet<>();
    for (String id : String.valueOf(buf).replaceAll("\"[^\"]*\"", "|").split("(WRITEaaaREADaaaIFaaaELSEaaaRETURNaaaBEGINaaaENDaaaMAINaaaSTRINGaaaINTaaaREAL)\\b|[\\W|_][^A-Za-z0-9]*".replaceAll("aaa", "|"))) if (!id.contentEquals("")) identifers.add(id);
    return identifers;
  }
}

// The regex (?<![A-Za-z0-9])(?!(WRITE|READ|IF|ELSE|RETURN|BEGIN|END|MAIN|STRING|INT|REAL)\\b)(?i:[a-z][a-z0-9]*)(?=([^\"]*\"[^\"]*\")*[^\"]*$)
//   (?<![A-Za-z0-9]) negative lookback to make sure we are checking from the start of word
//   (?!(WRITE|READ|IF|ELSE|RETURN|BEGIN|END|MAIN|STRING|INT|REAL)\\b) negative lookahead to ignore keywords
//   (?i:[a-z][a-z0-9]*) case insensitive identifier pattern
//   (?=([^\"]*\"[^\"]*\")*[^\"]*$) positive lookahead to see if in quotations with following method
//     if in quotations there will be an odd number of " following the location, else even number of "
//     this lookahead finds " in pairs, so it is valid if and only location is followed by an even number of "
//     note, this doesn't handle \" but neither does the provided incomplete code
