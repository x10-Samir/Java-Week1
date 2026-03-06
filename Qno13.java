package week1;
import java.util.Scanner;

public class Qno13 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double quantity,price,total;

        System.out.print("Enter quantity: ");
        quantity = sc.nextDouble();

        System.out.print("Enter price: ");
        price = sc.nextDouble();

        total = quantity * price;

        System.out.println("Total cost: " + total);

        sc.close();
    }
}