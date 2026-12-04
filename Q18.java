import java.util.Scanner;
public class Q18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your DOB(date month year):");
        int date = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();
        System.out.printf("%02d/%02d/%04d%n",date,month,year);
        sc.close();
    }
}