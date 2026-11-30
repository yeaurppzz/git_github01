//Create a program that will input & display your name

import java.util.Scanner;
public class Demo02{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Please enter your First name: ");
        String name = input.nextLine();

        System.out.print("Please enter your Last Name: ");
        String surname = input.nextLine();

        System.out.println("Your name is " +name+surname);

        input.close();

    }
}