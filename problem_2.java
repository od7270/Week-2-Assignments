import java.util.*;

public class problem_2 {

  public static String reverseWords(String sentence) {
    String[] words = sentence.split(" ");
    StringBuilder reversed = new StringBuilder();
    for (int i = 0; i < words.length; i++) {
      char[] wordArr = words[i].toCharArray();
      for (int j = wordArr.length - 1; j >= 0; j--) {
        reversed.append(wordArr[j]);
      }
      if (i != words.length - 1) {
        reversed.append(" ");
      }
    }
    return reversed.toString();
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a sentence seperated by single spaces: ");
    String sentence = sc.nextLine();
    String reversed = reverseWords(sentence);
    System.out.println(reversed);
  }
}