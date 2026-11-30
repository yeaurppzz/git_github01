//Create a java program that will enter a value with equivalent interpretation.
//Ex: 1 = January, 2 = February, 3 = March, 4 = April

import java.util.Scanner;
public class Demo05{
    public static void main(String[] args){
        Scanner x = new Scanner(System.in);
        System.out.print("Enter a number (1-4): ");
        int num = x.nextInt();
        switch (num) {
            case 1:
                System.out.println("January");
                break;
            case 2:
                    System.out.println("February");
                    break;
            case 3:
                System.out.println("March");
                break;
            case 4:
                System.out.println("April");
                break;
            default:
                System.out.println("Invalid Day");
                break;
        }
    }
}