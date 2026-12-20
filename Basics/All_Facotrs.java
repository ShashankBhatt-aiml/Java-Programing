package Basics;
import java.util.*;

public class All_Facotrs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a Number :- ");
        int n = sc.nextInt();

        for(int i=1; i<=Math.sqrt(n);i++){
            if(n%i==0){
                System.out.println(i);
                System.out.println(n/i);
            }
        }
        sc.close();
    }
}
