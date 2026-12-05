import java.util.Scanner;
public class lastdigit{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");
        int num = sc.nextInt();
        int lastDigit = num % 10;
        if ( lastDigit % 2 == 0){
            System.out.println("The last digit of " + num + " is " + lastDigit + " which is an Even Number");
        }
        else{
            System.out.println("The last digit of " + num + " is " + lastDigit + " which is an Odd Number");
        }
    }
}