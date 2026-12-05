import java.util.Scanner;
public class AsciiOE{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Character:");
        char ch = sc.next().charAt(0);
        int asciiValue = (int) ch;
        System.out.println("The ASCII value of " + ch + " is: " + asciiValue);
        if (asciiValue%2 == 0){
            System.out.println(ch + " is an Even Character");
        }
        else{
            System.out.println(ch + " is an Odd Character");
        }
    }
}