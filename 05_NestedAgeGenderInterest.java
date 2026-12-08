
import java.util.Scanner;

public class NestedAgeGenderInterest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        System.out.print("Enter gender (M/F): ");
        char gender = sc.next().charAt(0);

        double rate;

        if (age < 60) {
            rate = 5.0;
        } else {
            if (gender == 'M' || gender == 'm') {
                rate = 9.0;
            } else if (gender == 'F' || gender == 'f') {
                rate = 9.5;
            } else {
                System.out.println("Invalid gender.");
                sc.close();
                return;
            }
        }

        System.out.println("Rate of Interest = " + rate + "%");

        sc.close();
    }
}
