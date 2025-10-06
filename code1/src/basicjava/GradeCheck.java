package basicjava;
public class GradeCheck {
    public static void main(String[] args) {
        int marks = 75;   // 👈 you can change this value to test

        if (marks >= 0 && marks < 35) {
            System.out.println("Fail");
        } else if (marks >= 35 && marks < 60) {
            System.out.println("Grade B");
        } else if (marks >= 60 && marks < 80) {
            System.out.println("Grade C");
        } else if (marks >= 80 && marks <= 100) {
            System.out.println("Distinction");
        } else {
            System.out.println("Invalid marks! Enter between 0 and 100.");
        }
    }
}