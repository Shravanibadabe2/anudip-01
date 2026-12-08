
import java.util.Scanner;

public class EvenSquare {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 2 == 0) {
            int square = num * num;
            System.out.println("Square = " + square);
        } else {
            System.out.println("Number is odd.");
        }

        sc.close();
    }
}
