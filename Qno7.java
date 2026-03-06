package week1;
import java.util.Scanner;

public class Qno7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double C,F;

        System.out.print("Enter Celsius: ");
        C = sc.nextDouble();

        F = C * 9/5 + 32;

        System.out.println("Fahrenheit: " + F);

        sc.close();
    }
}