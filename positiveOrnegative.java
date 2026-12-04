import java.util.Scanner;
public class positiveOrnegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num = sc.nextInt();
        System.out.println((num >= 0) ? num + " is a positive number." : num + " is a negative number.");
    }
}