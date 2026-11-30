import java.util.Scanner;

public class First {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your first name: ");
        String name = input.nextLine();

        System.out.print("Enter your age: ");
        int age = input.nextInt();
        input.nextLine();

        System.out.print("Enter your course: ");
        String course = input.nextLine();

        System.out.print("Enter your prelim grade: ");
        double prelims = input.nextDouble();

        System.out.print("Enter your midterm grade: ");
        double midterms = input.nextDouble();

        System.out.print("Enter your final grade: ");
        double finals = input.nextDouble();

        double ave = (prelims + midterms + finals) / 3;

String remark;
        if (ave >= 75) {
            remark = "PASSED";
        } else {
            remark = "FAILED";
        }

        System.out.println("\n---- STUDENT INFORMATION ----\n");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
        System.out.println("Prelim grade: " + prelims);
        System.out.println("Midterm grade: " + midterms);
        System.out.println("Final grade: " + finals);
        System.out.println("Average: " + .2% ave);
        System.out.println("Remark: " + remark);

        input.close();
    }
}