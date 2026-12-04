import java.util.Scanner;
public class Q23 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your blood group: ");
        String bloodGroup = scanner.nextLine();
        System.out.println("Your blood group is: " + bloodGroup);
        scanner.close();
    }
}