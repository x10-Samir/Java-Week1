package week1;
import java.util.Scanner;

public class Qno9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double P,R,T,SI;

        System.out.print("Enter Principal: ");
        P = sc.nextDouble();

        System.out.print("Enter Rate: ");
        R = sc.nextDouble();

        System.out.print("Enter Time: ");
        T = sc.nextDouble();

        SI = (P * R * T) / 100;

        System.out.println("Simple Interest: " + SI);

        sc.close();
    }
}