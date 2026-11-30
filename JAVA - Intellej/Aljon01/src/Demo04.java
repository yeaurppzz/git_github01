//Create a java program that will enter 3 grades of a student in his subject then compute and display the average
//Determine based on the average if the student is passed or failed


import java.util.Scanner;
public class Demo04{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter First Grade: ");
        double num1 = input.nextDouble();
        System.out.print(" Enter Second Grade: ");
        double num2 = input.nextDouble();
        System.out.print("Enter Third Grade: ");
        double num3 = input.nextDouble();
        double ave = (num1 + num2 + num3) / 3;
        System.out.printf("The average grade of the student is: %.2f\n", + ave);
        if (ave >= 60 && ave<= 69.99) {
            System.out.println("PASSED");
        }
        else if (ave>=70 && ave<=79.99) {
            System.out.println("GOOD");
        }
        else if (ave>=80 && ave<=89.99) {
            System.out.println("VERY GOOD");
        }
        else if (ave>=90 && ave<=100) {
            System.out.println("EXCELLENT!");
        }
        else
            System.out.println("FAILED");
    }
}