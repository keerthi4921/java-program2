import java.util.*;

public class Gst {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Product Price");
        int product=sc.nextInt();
        System.out.println("GST Percentage:");
        double gst=sc.nextDouble();
        double GstPrice=product*gst/100;
        double Final=product+GstPrice;
        System.out.println("Final Amount:"+Final);
    }
    
}
