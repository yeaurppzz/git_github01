import java.util.Scanner;

public class GradeSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter student's name: ");
        String name = input.nextLine();

        System.out.print("Enter student's age: ");
        int age = input.nextInt();

        System.out.print("Enter student's grade: ");
        double grade = input.nextDouble();

        System.out.print("Enter preferred study day (1-7): ");
        int dayNumber = input.nextInt();

        // if-else: pass or fail
        String status;
        if (grade >= 75) {
            status = "PASSED";
        } else {
            status = "FAILED";
        }

        // nested if: special recognition
        String recognition;
        if (grade >= 90) {
            if (age >= 18) {
                recognition = "Eligible for special recognition";
            } else {
                recognition = "Not eligible (age requirement not met)";
            }
        } else {
            recognition = "Not eligible (grade requirement not met)";
        }


        String studyday;
        switch (dayNumber) {

            case 1: studyday = "Monday";
            break;
            case 2: studyday = "Tuesday";
            break;
            case 3: studyday = "Wednesday";
            break;
            case 4: studyday = "Thursday";
            break;
            case 5: studyday = "Friday";
            break;
            case 6: studyday = "Saturday";
            break;
            case 7: studyday = "Sunday";
            break;

            default: studyday = "Invalid day";
        }


        System.out.println("\n===== STUDENT REPORT =====");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
        System.out.println("Status: " + status);
        System.out.println("Recognition: " + recognition);
        System.out.println("Preferred Study Day: " + studyday);

        input.close();
    }
}