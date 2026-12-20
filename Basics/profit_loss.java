package Basics;
import java.util.*;

public class profit_loss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter CP:- ");
        double CP = sc.nextDouble();

        System.out.print("Enter SP:- ");
        double SP = sc.nextDouble();

        if(CP<SP){
            System.out.println("PROFIT of " + (int)(SP-CP));
        }
        else if(CP==SP){
            System.out.println("Neither PROFIT Nor LOSS ");
        }
        else{
            System.out.println("LOSS of " + (int)(CP-SP));
        }

        sc.close();
    }
}
