import java.util.*;
public class Price {
 public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Quantity:");
    int quantity=sc.nextInt();
    System.out.println("Enter  Unit Price:");
    double price=sc.nextDouble();
    Double total=quantity*price;
    System.out.println("Total Price"+total);
 }   
}
