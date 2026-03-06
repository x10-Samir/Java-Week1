package week1;
import java.util.Scanner;

public class Qno10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a,b;

        System.out.print("Enter first number: ");
        a = sc.nextInt();

        System.out.print("Enter second number: ");
        b = sc.nextInt();

        System.out.println("Addition: " + (a+b));
        System.out.println("Subtraction: " + (a-b));
        System.out.println("Multiplication: " + (a*b));
        System.out.println("Division: " + (a/b));

        sc.close();
    }
}