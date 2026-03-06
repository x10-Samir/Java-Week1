package week1;
import java.util.Scanner;

public class Qno8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double r,h,volume;

        System.out.print("Enter radius: ");
        r = sc.nextDouble();

        System.out.print("Enter height: ");
        h = sc.nextDouble();

        volume = Math.PI * r * r * h;

        System.out.println("Volume: " + volume);

        sc.close();
    }
}