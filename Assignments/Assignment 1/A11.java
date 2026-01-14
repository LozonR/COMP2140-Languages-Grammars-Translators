import java.io.FileReader;
import java.io.BufferedReader;
import java.util.Set;
import java.util.HashSet;

// Current word count: 105
// Last updated: 2026-01-13 11:01:57

class A11 {
  public static void main(String[] args) throws Exception {
    Set<String> ids = getIdentifiers(args[0]);
    for (String id : ids) System.out.println(id);
  }

  static boolean isLetter(int character) {
    return (character >= 'a' && character <= 'z' || character >= 'A' && character <= 'Z');
  }

  static boolean isLetterOrDigit(int character) {
    return (isLetter(character) || character >= '0' && character <= '9');
  }

  static Set<String> getIdentifiers(String fileName) throws Exception {
    int state = 0;
    String token = "";
    Set<String> identifiers = new HashSet<>();

    String[] keywordArray = {"WRITE", "READ", "IF", "ELSE", "RETURN", "BEGIN", "END", "MAIN", "STRING", "INT", "REAL"};
    Set<String> keywords = new HashSet<>();
    for (String keyword : keywordArray) keywords.add(keyword);

    char[] buf = new char[32767];
    int len = (new FileReader(fileName)).read(buf) + 1;
    buf[len - 1] = '$';

    for (char next : buf) {
      switch (state) {
        case 0:
          if (A11.isLetter(next)) {
            state += 1;
            token += next;
          }
          if (next == '"') state += 2;
          break;
          
        case 1:
          if (A11.isLetterOrDigit(next)) {
            token += next;
            continue;
          } 
          state -= 1;
          identifiers.add(token);
          token = "";
          break;

        default:
          if (next == '"') state -= 2;
      }
    }

    identifiers.removeAll(keywords);
    return identifiers;
  } 
}
