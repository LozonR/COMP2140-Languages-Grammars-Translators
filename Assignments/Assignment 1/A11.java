import java.io.FileReader;
import java.io.BufferedReader;
import java.util.Set;
import java.util.HashSet;

// Current word count: 43
// Last submission: 2026-01-15 20:27:30

class A11 {
  public static void main(String[] args) throws Exception {
    Set<String> ids = getIdentifiers(args[0]);
    for (String id : ids) System.out.println(id);
  }

  // $0 : fileName
  // $1 : state
  // $2 : token
  // $3 : identifiers
  // $4 : keywordArray
  // $5 : keywords
  // $6 : keyword
  // $7 : buf
  // $8 : next

  static Set<String> getIdentifiers(String $0) throws Exception {
    int $1 = 0;
    String $2 = "";
    Set<String> $3 = new HashSet<>();

    String[] $4 = {"\127\122\111\124\105", "\122\105\101\104", "\111\106", "\105\114\123\105", "\122\105\124\125\122\116", "\102\105\107\111\116", "\105\116\104", "\115\101\111\116", "\123\124\122\111\116\107", "\111\116\124", "\122\105\101\114"};
    var $5 = new HashSet<>();
    for (String $6 : $4) $5.add($6);

    char[] $7 = new char[32767];
    (new FileReader($0)).read($7);

    for (char $8 : $7) {
      if ($1 == 0 && ($8 >= 97 && $8 <= 122 || $8 >= 65 && $8 <= 90)) {
        $2 += $8;
        $1 = 3;
      }
      if ($1 == 0 && $8 == '"') {
        $1 = 4;
      }

      if ($1 == 1) {
        if ($8 >= 97 && $8 <= 122 || $8 >= 65 && $8 <= 90 || $8 >= 48 && $8 <= 57) {
          $2 += $8;
          continue;
        }
        $1 = 0;
        $3.add($2);
        $2 = "";
      }
      
      if ($8 == '"' && $1 == 2) $1 = 0;

      if ($1 >= 3) $1 -= 2;
    }

    $3.removeAll($5);
    return $3;
  } 
}
