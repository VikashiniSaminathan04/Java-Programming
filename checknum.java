import java.util.Scanner;
public class checknum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num = sc.nextInt();
        int check = num & ( num - 1);
        System.out.println((check == 0) ? num + " is a power of 2" : num + " is not a power of 2");
    }
}