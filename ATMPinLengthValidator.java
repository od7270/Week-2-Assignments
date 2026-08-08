import java.util.*;

public class ATMPinLengthValidator {

  public static void checkPinLength(String pin) {
    if (pin.length() != 4) {
      System.out.println("Invalid PIN. Must be exactly 4 digits long.");
    } else {
      System.out.println("PIN length OK.");
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter your ATM PIN: ");
    String pin = sc.nextLine();
    checkPinLength(pin);
  }
}
