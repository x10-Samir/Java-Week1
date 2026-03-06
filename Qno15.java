package week1;
import java.util.Scanner;
public class Qno15 {
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		int a, b;
		
		System.out.print("Enter the first number:");
		a= sc.nextInt();
		
		System.out.print("Enter the second number");
		b= sc.nextInt();
		
		System.out.println("The sum is = " + (a+b));
		System.out.println("The difference is = " + (a-b));
		System.out.println("The product is =" +(a*b));
		System.out.println("The quotient is = " +(a/b));
		
		sc.close();
	}

}
