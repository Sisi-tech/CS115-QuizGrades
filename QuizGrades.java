import java.util.Scanner;

public class QuizGrades {
    // method to print specifications 
    public static void printSpecifications() {
        System.out.println("Quiz Grade Program");
        System.out.println("Enter up to 10 quiz grades.");
        System.out.println("Enter -1 to finish input.");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] grades = new int[10];
        int count = 0;
        int total = 0;

        printSpecifications();

        while (count < 10) {
            System.out.print("Enter quiz grade: ");
            int grade = input.nextInt();

            if (grade == -1) {
                break;
            }
            grades[count] = grade;
            total += grade;
            count++;
        }

        System.out.println("\nGrades entered:");
        for (int i = 0; i < count; i++) {
            System.out.println(grades[i]);
        }

        double average = 0;
        if (count > 0) {
            average = (double) total / count;
        }
        System.out.println("\nAverage grade: " + average);

        char letterGrade;
        if (average >= 90) {
            letterGrade = 'A';
        } else if (average >= 80) {
            letterGrade = 'B';
        } else if (average >= 70) {
            letterGrade = 'C';
        } else if (average >= 60) {
            letterGrade = 'D';
        } else {
            letterGrade = 'F';
        }
        System.out.println("Letter grade: " + letterGrade);
        input.close();
    }
}
