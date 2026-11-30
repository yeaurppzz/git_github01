import java.util.Scanner;

public class ASS2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = input.nextLine();

        System.out.print("Enter student age: ");
        int age = input.nextInt();

        System.out.print("Enter first decimal number: ");
        double num1 = input.nextDouble();

        System.out.print("Enter second decimal number: ");
        double num2 = input.nextDouble();

        double sum = num1 + num2;
        double difference = num1 - num2;

        // Casting first decimal number to int
        int castNum1 =  (int) num1;

        System.out.println("\n---- STUDENT INFORMATION ----");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("First decimal number: " + num1);
        System.out.println("Second decimal number: " + num2);
        System.out.println("Sum: " + String.format("%.2f", sum));
        System.out.println("Difference: " + String.format("%.2f", difference));
        System.out.println("First decimal number cast to int: " + castNum1);

        input.close();
    }
}