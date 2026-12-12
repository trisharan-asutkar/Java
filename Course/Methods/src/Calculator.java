public class Calculator {

    private int x;
    private int y;

    public void setX(int x) {
        this.x = x;
    }

    public int getX() {
        return this.x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getY() {
        return this.y;
    }

    public int add() {
        return x + y;
    }

    public int sub() {
        return x - y;
    }

    public int mul() {
        return x * y;
    }

    public float div() {
        return (float) x / y;
    }
}
