import java.util.Scanner;
public class difference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first Number:");
        int a = sc.nextInt();
        System.out.println("Enter second Number:");
        int b = sc.nextInt();
        int difference = a - b;
        System.out.println("Difference of " + a + " and " + b + " is: " + difference);
    }
}