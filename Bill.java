import java.util.*;
public class Bill{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Bill Amount");
        double bill=sc.nextDouble();
        System.out.println("Enter discount Percentage");
        double discount=sc.nextDouble();
        discount=bill*discount/100;
        bill=bill-discount;
        System.out.println("Final Bill:"+bill);
    }
}