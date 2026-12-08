// Convert seconds to hours, minutes and seconds
// Code to understand method overloading

package Section_01;

public class SecondsAndMinutes {
    public static void main(String[] args){
        System.out.println(getDurationString(3650));

    }
    public static String getDurationString(int seconds){
        if(seconds >= 0) {
            int hours = seconds / 3600;
            int remHours = seconds % 3600;
            int minutes = remHours / 60;
            int remSec = remHours % 60;
            return hours + "h " + getDurationString(minutes, remSec);
        }else{
            return "Seconds should be greater than or equal to zero";
        }
    }
    public static String getDurationString(int minutes, int seconds){
        return minutes + "m " + seconds + "s";
    }
}
