package Basics;
import java.util.*;

public class Digit_Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a Numer :- ");
        int n = sc.nextInt();
        int count = 0, sum=0;
        

        while(n!=0){
            sum+=n%10;
            n=n/10;
            count++;
        }
        System.out.println("Digits are :- " + count);
        System.out.println("Sum is :- " + sum);

        sc.close();
    }
}
