import java.util.Scanner;

public class ASS1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("STUDENT FINAL GRADE CALCULATOR");

        System.out.print("Enter student name: ");
        String studentName = input.nextLine();

        System.out.print("Enter Prelim grade: ");
        double prelims = input.nextDouble();

        System.out.print("Enter Midterm grade: ");
        double midterm = input.nextDouble();

        System.out.print("Enter Final grade: ");
        double finalExam = input.nextDouble();

        double finalGrade = (prelims + midterm + finalExam) / 3;

        String remark;
        if (finalGrade >= 75) {
            remark = "PASSED";
        } else {
            remark = "FAILED";
        }

        System.out.println("\n--- RESULT ---");
        System.out.println("Student name: " + studentName);
        System.out.printf("Final grade: %.2f%n", finalGrade);
        System.out.println("Remark: " + remark);

        input.close();
    }
}