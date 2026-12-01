import java.util.*;
public class GrossSalary {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter basic salary:");
        double basic=sc.nextDouble();
        System.out.println("enter Hra:");
        double Hra=sc.nextDouble();
        System.out.println("enter da:");
        double Da=sc.nextDouble();
        double GrossSalary=basic+Hra+Da;
        System.out.println("Gross Salary:"+GrossSalary);
    }
    
}
