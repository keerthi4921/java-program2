import java.util.*;
public class Percentage {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Five subject marks:");
        int m1=sc.nextInt();
         int m2=sc.nextInt();
          int m3=sc.nextInt();
           int m4=sc.nextInt();
            int m5=sc.nextInt();
            int Total=m1+m2+m3+m4+m5;
            System.out.println("Total Marks:"+Total);
            double Percentage=(Total/500)*100;
            System.out.println("Percentage:"+Percentage);
    }
    }
    
    

