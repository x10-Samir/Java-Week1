package week1;
import java.util.Scanner;

public class Qno4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double a,b,c,s,area;

        System.out.print("Enter side a: ");
        a = sc.nextDouble();

        System.out.print("Enter the side b: ");
        b = sc.nextDouble();

        System.out.print("Enter side c: ");
        c = sc.nextDouble();

        s = (a + b + c) / 2;

        area = Math.sqrt(s*(s-a)*(s-b)*(s-c));

        System.out.println("Area of triangle: " + area);

        sc.close();
    }
}