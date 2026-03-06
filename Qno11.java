package week1;
import java.util.Scanner;

public class Qno11 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double miles,km;

        System.out.print("Enter miles: ");
        miles = sc.nextDouble();

        km = miles * 1.609;

        System.out.println("Kilometers: " + km);

        sc.close();
    }
}