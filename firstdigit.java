import java.util.Scanner;
public class firstdigit{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");
        int num = sc.nextInt();
        int firstDigit = num/100;
        if ( firstDigit % 2 == 0){
            System.out.println("The first digit of " + num + " is " + firstDigit + " which is an Even Number");
        }
        else{
            System.out.println("The first digit of " + num + " is " + firstDigit + " which is an Odd Number");
        }
    }
}