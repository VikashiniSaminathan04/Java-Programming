import java.util.Scanner;
public class Average {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first Number:");
        int a = sc.nextInt();
        System.out.println("Enter second Number:");
        int b = sc.nextInt();   
        System.out.println("Enter third Number:");
        int c = sc.nextInt();
        double average = (a + b + c) / 3.0;
        System.out.println("Average of " + a + ", " + b + ", and " + c + " is: " + average);
    }
}