package Day3;
import java.util.Scanner;

public class GradeBasedOnMarks {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter marks of a student:");
        int marks = sc.nextInt();

        switch (marks / 10) {
            case 10:
            case 9:
                System.out.println("Grade A");
                break;

            case 8:
            case 7:
                System.out.println("Grade B");
                break;

            case 6:
            case 5:
                System.out.println("Grade C");
                break;

            case 4:
            case 3:
                System.out.println("Pass");
                break;

            default:
                if (marks >= 0 && marks < 35)
                    System.out.println("Fail");
                else
                    System.out.println("Invalid marks");
        }

        
    }
}