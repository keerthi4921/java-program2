import java.util.*;

public class Days {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of days");
        int days=sc.nextInt();
        int years=days/365;
        int remaining=days%365;
        int weeks=remaining/7;
        int remainingdays=remaining%7;
        System.out.println("Years:"+years);
        System.out.println("Weeks:"+weeks);
        System.out.println("Remainingdays:"+remainingdays);
    }
    
}
