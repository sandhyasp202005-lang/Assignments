package Assignment1.JavaBasics;
import java.util.Scanner;
public class PosNeg {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int num=sc.nextInt();
        if(num>0)
            System.out.println("Postive");
        else if(num<0)
            System.out.println("Negative");
        else
            System.out.println("Zero");
    }
}
