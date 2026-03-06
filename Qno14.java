package week1;
import java.util.Scanner;

public class Qno14 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double dollar,rate,rupees;

        System.out.print("Enter dollars: ");
        dollar = sc.nextDouble();

        System.out.print("Enter exchange rate: ");
        rate = sc.nextDouble();

        rupees = dollar * rate;

        System.out.println("Converted amount: " + rupees);

        sc.close();
    }
}