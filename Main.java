
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int score = 0;

        System.out.println("==============================");
        System.out.println("   ONLINE QUIZ APPLICATION");
        System.out.println("==============================");

        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();

        System.out.println("\nWelcome " + name);

        System.out.println("\nQ1. What is the full form of CPU?");
        System.out.println("1. Central Processing Unit");
        System.out.println("2. Computer Personal Unit");
        System.out.println("3. Central Program Unit");
        System.out.println("4. Control Processing User");

        System.out.print("Enter Your Answer: ");
        int answer = sc.nextInt();

        if (answer == 1) {
            System.out.println("Correct Answer!");
            score++;
        } else {
            System.out.println("Wrong Answer!");
        }

        System.out.println("\n========== QUIZ RESULT ==========");
        System.out.println("Student Name: " + name);
        System.out.println("Your Score: " + score + "/1");

        if (score == 1) {
            System.out.println("Excellent Performance!");
        } else {
            System.out.println("Better Luck Next Time!");
        }

        sc.close();
    }
}
