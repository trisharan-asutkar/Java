import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of a");
        int a = sc.nextInt();
        System.out.println("Enter value of b");
        int b = sc.nextInt();

        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        int choice = sc.nextInt();

        Calculator calObj = new Calculator();
        calObj.setX(a);
        calObj.setY(b);
        System.out.println("objects X " + calObj.getX());
        System.out.println("objects Y " + calObj.getY());

        StaticCalculator.x = a;
        StaticCalculator.y = b;

        switch(choice) {
            case 1:
                System.out.println("Addition is " + calObj.add());
                System.out.println("Addition is " + StaticCalculator.add());
                break;
            case 2:
                System.out.println("Subtraction is "+ calObj.sub());
                System.out.println("Subtraction is "+ StaticCalculator.sub());
                break;
            case 3:
                System.out.println("Multiplication is "+ calObj.mul());
                System.out.println("Multiplication is "+ StaticCalculator.mul());
                break;
            case 4:
                System.out.println("Division is "+ calObj.div());
                System.out.println("Division is "+ StaticCalculator.div());
                break;
            default:
                System.out.println("Invalid choice");
        }



    }
}
