import java.util.Scanner;
public class MarkCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input: Take marks of 5 subjects using loop and store in 1D array
        System.out.print("Enter marks for 5 subjects: ");
        double[] marks = new double[5];
        for (int i = 0; i < 5; i++) {
            System.out.print("Mark for subject " + (i + 1) + ": ");
            
                try {
                marks[i] = Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
                return; // Exit the program if input is invalid
            }
        }
        if (marks[0] < 0 || marks[0] > 100) {
            System.out.println("Invalid marks. Marks must be between 0 and 100.");
            return;
        }

        double totalMarks = 0;
        double averageMarks = 0;

        for (int i = 0; i < 5; i++) {
            totalMarks += marks[i];
            averageMarks = (float) totalMarks / 5; // Calculate the average
        }

        // Grade System (if-else ladder)
        if (averageMarks >= 90) {
            System.out.println("Grade: A");
            System.out.println("Result is Pass");
        } else if (averageMarks >= 75) {
            System.out.println("Grade: B");
            System.out.println("Result is Pass");
        } else if (averageMarks >= 60) {
            System.out.println("Grade: C");
            System.out.println("Result is Pass");
        } else if (averageMarks >= 40) {
            System.out.println("Grade: D");
            System.out.println("Result is Pass");
        } else {
            System.out.println("Grade: F");
            System.out.println("Result is Fail");
        }

        System.out.println("Total marks: " + totalMarks);
        System.out.println("Average marks: " + averageMarks);

    }
}
