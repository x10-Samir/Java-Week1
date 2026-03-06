package week1;
import java.util.Scanner;

public class Qno6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double side,area;

        System.out.print("Enter side: ");
        side = sc.nextDouble();

        area = side * side;

        System.out.println("Area of Square: " + area);

        sc.close();
    }
}