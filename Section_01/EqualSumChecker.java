//The method should return boolean and it needs to return true if the sum of the first and
// second parameter is equal to the third parameter. Otherwise, return false.
package Section_01;

public class EqualSumChecker {
    public static void main(String[] args){
        System.out.println(hasEqualSum(1, 1, 1) ? "EQUAL" : "NOT EQUAL");
        System.out.println(hasEqualSum(1, 1, 2) ? "EQUAL" : "NOT EQUAL");
        System.out.println(hasEqualSum(1, -1, 0) ? "EQUAL" : "NOT EQUAL");
    }
    public static boolean hasEqualSum(int numOne, int numTwo, int target) {
        int result = numOne + numTwo;
        if (result == target) {
            return true;
        }else {
            return false;
        }
    }
}
