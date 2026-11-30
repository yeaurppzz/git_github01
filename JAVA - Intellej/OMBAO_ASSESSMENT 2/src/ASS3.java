import java.util.*;

public class ASS3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int Students = 3;

        String Name;
        int age;
        String Course;
        double Prelim_grade;
        double Midterm_grade;
        double Finals_grade;

        System.out.println("Are you a Professor or a Student? ");
        String condition = sc.nextLine();
        if (condition.equals("Professor")) {

            for (int i = 0; i < Students; i++) {

                System.out.println("\nEnter a Student Name:");
                Name = sc.nextLine();

                System.out.println("Enter a Age: ");
                age = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter a Course: ");
                Course = sc.nextLine();

                System.out.println("Enter the Preliminary Grade: ");
                Prelim_grade = sc.nextDouble();

                System.out.println("Enter the Midterm Grade: ");
                Midterm_grade = sc.nextDouble();

                System.out.println("Enter the Final Grade: ");
                Finals_grade = sc.nextDouble();
                sc.nextLine();

                double average = (Prelim_grade + Midterm_grade + Finals_grade) / 3;
                double total = Prelim_grade + Midterm_grade + Finals_grade;
                double Highest = Math.max(Prelim_grade, Math.max(Midterm_grade, Finals_grade));
                double Lowest = Math.min(Prelim_grade, Math.min(Midterm_grade, Finals_grade));

                //Display info ig

                {
                    System.out.printf("\n===Student Information===");
                    System.out.println("\nName: " + Name);
                    System.out.println("Age: " + age);
                    System.out.println("Course: " + Course);
                    System.out.println("Preliminary Grade: " + Prelim_grade);
                    System.out.println("Midterm Grade: " + Midterm_grade);
                    System.out.println("Finals Grade: " + Finals_grade);
                    System.out.printf("Average: "  + "%.2f", average);
                    System.out.printf("\nTotal: " + "%.2f" , total);
                    System.out.printf("\nHighest: " + "%.2f" , Highest);
                    System.out.printf("\nLowest: " + "%.2f" ,Lowest);
                    System.out.println();
                }
            }
        } else if(condition.equals("Student")){
            System.out.println("you are a student, the professor still doing your grades");
        } else {
        }
        sc.close();
    }
}
