// SUM OF NUMBERS

import java.util.Scanner;
public class Demo03{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter First Number: ");
        int num1 = input.nextInt();
        System.out.print("Enter Second Number: ");
        int num2 = input.nextInt();
        int sum = num1 + num2;
        System.out.println("The sum of " + num1 + " and " + num2 + " is: " +sum);
    }
}


// // FINDING AVERAGE SITUATION

//import java.util.Scanner;
//public class Demo03{
//    public static void main(String[] args){
//        Scanner input = new Scanner(System.in);
//        System.out.print("Enter First Number: ");
//        int num1 = input.nextInt();
//        System.out.print("Enter Second Number: ");
//        int num2 = input.nextInt();
//        System.out.print("Enter Third Number: ");
//        int num3 = input.nextInt();
//        int ave = (num1 + num2 + num3 ) / 3;
//        System.out.println("The average of 3 numbers is: " +ave);
//
//    }
//}