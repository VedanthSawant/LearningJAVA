//Write a method named hasTeen with 3 parameters of type int.
//
//The method should return boolean and it needs to return true if one of the parameters is in range
// 13(inclusive) - 19 (inclusive). Otherwise return false.

//Write another method named isTeen with 1 parameter of type int.
//
//The method should return boolean and it needs to return true if the parameter is in range
// 13(inclusive) - 19 (inclusive). Otherwise return false.

package Section_01;

public class TeenNumberChecker {
    public static void main(String[] args){
        System.out.println(hasTeen(9, 99, 19));
        System.out.println(hasTeen(23, 15, 42));
        System.out.println(hasTeen(22, 23, 34));
        System.out.println(isTeen(9));
        System.out.println(isTeen(13));
    }
    public static boolean hasTeen(int numOne, int numTwo, int numThree) {
        if (numOne >= 13 && numOne <= 19) {
            return true;
        }else if (numTwo >= 13 && numTwo <= 19) {
            return true;
        }else if (numThree >= 13 && numThree <= 19) {
            return true;
        }else {
            return false;
        }
    }
    public static boolean isTeen(int num) {
        if (num >= 13 && num <= 19) {
            return true;
        }else {
            return false;
        }
    }
}
