import java.util.Scanner;
public class digits{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");
        int num = sc.nextInt();
        if ( 0 <= num && num <= 9 || -9 <= num && num <= 0){
            System.out.println(num + " is a Single Digit Number");
        }
        else if ( 10 <= num && num <= 99 || -99 <= num && num <= -10){
            System.out.println(num + " is a Two Digit Number");
        }
        else if ( 100 <= num && num <= 999 || -999 <= num && num <= -100){
            System.out.println(num + " is a Three Digit Number");
        }
        else{
            System.out.println(num + " is not a Single, Two or Three Digit Number");
        }
    }
}