import java.util.Scanner;

public class GuessGame {
    public static void main(String[] args) {
        int min = 1;
        int max = 100;
        int range = max - min + 1;
        int random = (int)(Math.random() * range) + min;
        int i;
        for(i = 0; i < 5;i++) {
            System.out.println("Enter your guessing number");
            Scanner sc = new Scanner(System.in);
            int num = sc.nextInt();
            if(num == random) {
                System.out.println("Congrats your guess is correct!");
                break;
            } else if( random > num) {
                System.out.println("low");
            } else {
                System.out.println("high");
            }
        }
        if( i == 5) {
            System.out.println("your guessing chances is completed");
        }
    }
}
