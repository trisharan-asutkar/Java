public class MethodOverloading {
    public static double convertToCentimeters(int inches) {
        double result = (double)(inches * 2.54);
        return result;
    }

    public static double convertToCentimeters(int feet,int inches) {
        int calculate = (feet * 12) + inches;
        double myresult = convertToCentimeters(calculate);
        return myresult;
    }

    public static void main(String[] args) {
        System.out.println(convertToCentimeters(5,8));
    }


}
