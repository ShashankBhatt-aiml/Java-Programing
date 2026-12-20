package Basics;
import java.util.*;

public class Composite_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a Number :- ");
        int n = sc.nextInt();

        for(int i=2; i<=Math.sqrt(n);i++){
            if(n%i==0){
                System.out.println("Composite NUmber");
                break;
            } else{
                System.out.println("Prime Number");
                break;
            }

        }
        sc.close();
    }
}
