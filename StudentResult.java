import java.util.Scanner;

public class StudentResult {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;
        int total = 0;
        double average;

        System.out.print("Enter number of subjects: ");
        n = sc.nextInt();

        int[] marks = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks of subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            total = total + marks[i];
        }

        average = (double) total / n;

        System.out.println("\nTotal Marks = " + total);
        System.out.println("Average Percentage = " + average + "%");

        if (average >= 90) {
            System.out.println("Grade: A");
        } 
        else if (average >= 75) {
            System.out.println("Grade: B");
        } 
        else if (average >= 60) {
            System.out.println("Grade: C");
        } 
        else if (average >= 40) {
            System.out.println("Grade: D");
        } 
        else {
            System.out.println("Grade: F (Fail)");
        }

        sc.close();
    }
}
