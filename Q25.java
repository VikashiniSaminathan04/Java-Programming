import java.util.Scanner;
public class Q25 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your address on three lines:");
        String line1 = scanner.nextLine();
        String line2 = scanner.nextLine();
        String line3 = scanner.nextLine();

        System.out.print(line1 + "\n" + line2 + "\n" + line3);
        scanner.close();
    }
}