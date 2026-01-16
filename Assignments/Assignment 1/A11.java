import java.io.FileReader;
import java.io.BufferedReader;
import java.util.Set;
import java.util.HashSet;

// Current word count: 32
// Last submission: 2026-01-15 23:32:31

class A11 {
  public static void main(String[] args) throws Exception {
    Set<String> ids = getIdentifiers(args[0]);
    for (String id : ids) System.out.println(id);
  }

  // $0 : fileName
  // $1 : state
  // $2 : token
  // $3 : identifiers
  // $4 : deprecated
  // $5 : deprecated
  // $6 : deprecated
  // $7 : buf
  // $8 : next

  static Set<String> getIdentifiers(String $0) throws Exception {
    int $1 = 0;
    String $2 = "";
    Set<String> $3 = new HashSet<>();

    char[] $7 = new char[32767];
    (new FileReader($0)).read($7);

    for (char $8 : $7) {
      if ($1 == 0 && ($8 >= 97 && $8 <= 122 || $8 >= 65 && $8 <= 90)) {
        $2 += $8;
        $1 = 3;
      }
      if ($1 == 0 && $8 == 34) {
        $1 = 4;
      }

      if ($1 == 1) {
        if ($8 >= 97 && $8 <= 122 || $8 >= 65 && $8 <= 90 || $8 >= 48 && $8 <= 57) {
          $2 += $8;
          continue;
        }
        $1 = 0;
        if (!"\174\174\127\122\111\124\105\174\122\105\101\104\174\111\106\174\105\114\123\105\174\122\105\124\125\122\116\174\102\105\107\111\116\174\105\116\104\174\115\101\111\116\174\123\124\122\111\116\107\174\111\116\124\174\122\105\101\114\174".contains("\174"+$2+"\174")) {
          $3.add($2);
        }
        $2 = "";
      }
      
      if ($8 == 34 && $1 == 2) $1 = 0;

      if ($1 >= 3) $1 = ($1 == 3) ? 1 : 2;
    }

    return $3;
  } 
}
