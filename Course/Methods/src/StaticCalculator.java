public class StaticCalculator {

    public static int x;
    public static int y;
    public static int result;

    public static int add() {
        result = x + y;
        return result;
    }

    public static int sub() {
        return x - y;
    }

    public static int mul() {
        return x * y;
    }

    public static float div() {
        return x / y;
    }
}
