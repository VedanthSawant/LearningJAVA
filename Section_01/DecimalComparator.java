//The method should return boolean and it needs to return true if two double numbers are the
// same up to three decimal places. Otherwise, return false.
package Section_01;

public class DecimalComparator {
    public static void main(String[] args){
        System.out.println(areEqualByThreeDecimalPlaces(-3.1756, -3.175) ? "EQUAL" : "NOT EQUAL");
        System.out.println(areEqualByThreeDecimalPlaces(3.175, 3.176) ? "EQUAL" : "NOT EQUAL");
        System.out.println(areEqualByThreeDecimalPlaces(3.0, 3.0) ? "EQUAL" : "NOT EQUAL");
        System.out.println(areEqualByThreeDecimalPlaces(-3.123, 3.123) ? "EQUAL" : "NOT EQUAL");
    }
    public static boolean areEqualByThreeDecimalPlaces(double numOne, double numTwo) {
        numOne = ((long)(numOne * 1000)) / 1000.0;
        numTwo = ((long)(numTwo * 1000)) / 1000.0;
        if (numOne == numTwo) {
            return true;
        }else {
            return false;
        }
    }
}
