package Basics;
import java.util.*;

public class Reverse_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a Numer :- ");
        int n = sc.nextInt();
        int count = 0, rev_n=0;
        

        while(n!=0){
            rev_n *= 10;
            rev_n  += n%10;
            n/=10;
            count++;
        }
        System.out.println("Digits are :- " + count);
        System.out.println("Reversed digits are :- " + rev_n);

        sc.close();
    }
}
