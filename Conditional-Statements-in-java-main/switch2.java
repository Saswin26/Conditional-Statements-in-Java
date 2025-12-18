//Q2.Java Program to check grade of a student based on marks (A, B, Java, Fail)
public class switch2 {
    public static void main(String[] args) {
        int marks = 85;
        char grade;

        switch (marks / 10) {
            case 10:
            case 9:
                grade = 'A';
                break;
            case 8:
                grade = 'B';
                break;
            case 7:
                grade = 'C';
                break;
            case 6:
                grade = 'D';
                break;
            default:
                grade = 'F';
                break;
        }

        System.out.println("Grade: " + grade);
    }
}