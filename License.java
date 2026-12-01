import java.util.*;
public class License {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter age:");
        int age=sc.nextInt();
        if(age>18){
            System.out.println("Eligible to Driving License");
}
        
        else{
            System.out.println("Not Eligible to Driving License");
        }
    }
}
