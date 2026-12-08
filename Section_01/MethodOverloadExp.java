//Method Over loading example

package Section_01;

public class MethodOverloadExp {
    public static void main(String[] args){
        System.out.println(convertToCM(67));
        convertToCM(5, 7);

    }
    public static double convertToCM(int heightInch){
        return heightInch * 2.54;
    }

    public static void convertToCM(int heightFeet, int heightInch){
        int FeetToInch = heightFeet * 12;
        int totalInch = FeetToInch + heightInch;
        System.out.println(convertToCM(totalInch));
    }

}
