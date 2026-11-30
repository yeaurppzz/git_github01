import java.util.Scanner;

public class Challenge {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a Decimal number: ");
        double num1 = input.nextDouble();

        int castNum1 =  (int) num1;

        System.out.println("Result: " + castNum1);

        input.close();

    }
}
