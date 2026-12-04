import java.util.Scanner;
public class Result {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Marks:");
        int marks = sc.nextInt();
        System.out.println((marks >= 40) ? "You have passed the exam." : "You have failed the exam.");
    }
}