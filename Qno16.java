package week1;

public class Qno16 {
    public static void main(String[] args) {

        boolean expr1 = (5>3);
        boolean expr2 = (8>5);

        System.out.println("Logical AND: " + (expr1 && expr2));

        expr2 = (2>5);
        System.out.println("Logical OR: " + (expr1 || expr2));

        System.out.println("Logical NOT: " + (!(5==10)));

    }
}
