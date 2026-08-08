import java.util.*;

public class problem_4 {

  public static String normaliseCode(String raw) {
    return raw.trim().toUpperCase();
  }

  public static String validateAndFormat(String code) {
    code = normaliseCode(code);

    if (code.length() == 13) {
      for (int i = 0; i < 3; i++) {
        char c = code.charAt(i);
        if (!Character.isLetter(c)) return new String("Invalid: publisher code must be 3 letters");
      }
      for (int i = 3; i < 13; i++) {
        char c = code.charAt(i);
        if (!Character.isDigit(c)) return new String("Invalid ISBN Code");
      }

      String pubCode = code.substring(0, 3);
      String year = code.substring(3, 7);
      String catalog = code.substring(7);
      
      StringBuilder sb = new StringBuilder("[");
      sb.append(pubCode).append("] YEAR: ").append(year).append(" | CATALOG: ").append(catalog);

      return sb.toString();
      
    } else {
      return new String("Invalid ISBN Code");
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a ISBN Code: ");
    String code = sc.nextLine();
    System.out.println(validateAndFormat(code));
  }
}
