// Checking if give year is a leap year or not
package Section_01;

public class LeapYear {
    public static void main(String[] args){
        System.out.println(isLeapYear(-1600) ? "Leap Year" : "Not Leap Year");
        System.out.println(isLeapYear(1600) ? "Leap Year" : "Not Leap Year");
        System.out.println(isLeapYear(2017) ? "Leap Year" : "Not Leap Year");
        System.out.println(isLeapYear(2000) ? "Leap Year" : "Not Leap Year");
    }
    public static boolean isLeapYear(int year) {
        if (year >= 1 && year <= 9999) {
            if (year % 4 == 0) {
                if (year % 100 == 0) {
                    if (year % 400 == 0) {
                        return true;
                    }else {
                        return false;
                    }

                }else {
                    return true;
                }
            }else {
                return false;
            }
        }else {
            return false;
        }
    }
}
