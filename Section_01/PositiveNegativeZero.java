//Checking if the entered number is positive, negative or zero

package Section_01;
import java.util.Scanner;

public class PositiveNegativeZero {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the valid number: ");
        int number = sc.nextInt();
        checkNumber(number);

    }
    public static void checkNumber(int number){
        if(number > 0){
            System.out.println("Number is positive");
        }else if(number < 0){
            System.out.println("Number is negative");
        }else{
            System.out.println("Number is zero");
        }
    }
}
