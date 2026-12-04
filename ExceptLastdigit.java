import java.util.Scanner;
public class ExceptLastdigit{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num = sc.nextInt();
        int exceptLastDigit = num / 10;
        System.out.println("Number except last digit of " + num + " is: " + exceptLastDigit);
    }
}