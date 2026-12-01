import java.util.*;
public class Remainder {
    public static void main(String[] args) {
        
    
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Two numbers:");
    int a=sc.nextInt();
    int b=sc.nextInt();
    int rem=a%b;
    if(b!=0){
        System.out.println("Remainder:"+rem);
    }
    else{
        System.out.println("not divisible by zero");
    }


    }
}
