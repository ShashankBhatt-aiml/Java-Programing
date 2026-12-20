package Basics;
import java.util.*;

public class Digit_Counter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a Numer :- ");
        int n = sc.nextInt();
        int count = 0;

        if(n==0) n=5;   // to handle 0 case. beacuse 0 is also a digit.
        while(n!=0){
            n=n/10;
            count++;
        }
        System.out.println("Digits are :- " + count);

        sc.close();
    }
}
