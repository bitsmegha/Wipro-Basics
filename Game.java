import java.util.Scanner;
import java.util.Random;
class Game {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int r1 = Math.abs(r.nextInt()%9) + 1;
        int r2 = Math.abs(r.nextInt()%9) + 1;
        int r3 = Math.abs(r.nextInt()%9) + 1;

        int score = 100;
        int strikes = 0, goals = 0;

        while (strikes != 3) {

            System.out.print("Enter 3 numbers: ");
            int n1 = sc.nextInt();
            int n2 = sc.nextInt();
            int n3 = sc.nextInt();

            if (n1 == r1) 
		strikes++;
            else if (n1 == r2 || n1 == r3) 
		goals++;

            if (n2 == r2) 
		strikes++;
            else if (n2 == r1 || n2 == r3) 
		goals++;

            if (n3 == r3) 
		strikes++;
            else if (n3 == r1 || n3 == r2) 
		goals++;

            score -= 5;

            System.out.println("Strikes = " + strikes);
            System.out.println("Goals = " + goals);
            System.out.println("Score = " + score);

            if (score <= 0) {
                System.out.println("Game Over");
                break;
            }
        }

        if (strikes == 3) {
            System.out.println("You Win!");
        }
    }
}