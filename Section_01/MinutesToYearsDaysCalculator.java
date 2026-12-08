//Code to convert minutes to years and days

package Section_01;

public class MinutesToYearsDaysCalculator {
    public static void main(String[] args){
        printYearsAndDays(525600);
        printYearsAndDays(1051200);
        printYearsAndDays(561600);
    }
    public static void printYearsAndDays(long minutes) {
        if (minutes < 0) {
            System.out.println("Invalid Value");
        }else {
            int year = (int) minutes / 525600;
            int remMinutes = (int) minutes % 525600;
            int days = remMinutes / (24 * 60); // 24 hours and 60 minutes
            System.out.println(minutes + " min = " + year + " y and " + days + " d");
        }
    }
}
