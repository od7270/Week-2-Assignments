import java.util.*;

public class problem_5 {

  public static void printFilteredWordFrequency(String feedback) {
    String[] filler = {"the", "was", "and", "a", "is", "of", "in"};
    feedback = feedback.toLowerCase().replace(",", "").replace(".", "");
    
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a paragraph: ");
    String para = sc.nextLine();
  }
}