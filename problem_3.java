import java.util.*;

public class problem_3 {

  public static void parseInventoryRecord(String line) {
    String[] rowContent = line.split(",");

    if (rowContent.length != 3) System.out.println("Invalid record");
    else {
      String name = rowContent[0];
      String sku = rowContent[1];
      int qty = Integer.parseInt(rowContent[2]);
      System.out.println("Name: " + name + "| SKU: " + sku + "| Qty: " + qty);
    }
  }
  
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a CSV Line: ");
    String csvLine = sc.nextLine();
    parseInventoryRecord(csvLine);
  }
}
