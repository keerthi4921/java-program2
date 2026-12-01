import java.util.*;
public class Minutes {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter minutes");
        int minutes=sc.nextInt();
        int Hours=minutes/60;
        int remainingMinutes=minutes%60;
        System.out.println("Hours:"+Hours);
        System.out.println("Remaining Minutes:"+remainingMinutes);
    }
    
}
