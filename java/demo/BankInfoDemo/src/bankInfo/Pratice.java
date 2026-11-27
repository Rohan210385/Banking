package bankInfo;
import java.util.Scanner;

public class Pratice {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.print("Enter your marks: ");
        double marks = sc.nextDouble();

        System.out.print("Enter your attendance: ");
        double attendance = sc.nextDouble();

        if (age >= 18 && marks >= 60 && attendance >= 75) {

            System.out.println("Student is Eligible for Placement Drive");

        } else {

            System.out.println("Student is Not Eligible for Placement Drive");

        }

        
    }
}


