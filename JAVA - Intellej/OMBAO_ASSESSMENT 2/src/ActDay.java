import java.util.Scanner;

public class ActDay{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number from 1 to 7: ");
        int day = input.nextInt();

        switch (day){
            case 1:
                System.out.println("Monday - Start Work");
                break;
            case 2:
                System.out.println("Tuesday - Team Meeting");
                break;
            case 3:
                System.out.println("Wednesday - Focus TIme");
                break;
            case 4:
                System.out.println("Thursday - Review Progress");
                break;
            case 5:
                System.out.println("Friday - Wrap Up Tasks");
                break;
            case 6:
                System.out.println("Saturday - Plan Ahead");
                break;
            case 7:
                System.out.println("Sunday - Relax");
                break;
            default:
                System.out.println("Invalid number. Please enter 1 to 7.");
        }

        input.close();
    }
}
