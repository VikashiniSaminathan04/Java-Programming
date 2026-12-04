import java.util.Scanner;
public class Q22 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter marks for subject " + i + ": ");
            int marks = scanner.nextInt();
            System.out.println(marks);
        }

        scanner.close();
    }
}