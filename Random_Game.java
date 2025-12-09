import java.util.*;

public class Random_Game {
    public static void main(String[] Args) {
        Scanner sc = new Scanner(System.in);
        Random ran = new Random();
        int numberToGuess = ran.nextInt(100) + 1;
        int guess;
        do {
            System.out.print("Guess a number");
            guess = sc.nextInt();
            if(numberToGuess == guess) {
                System.out.print("Congratulations you are won !");
                break;
            }
            else if(guess < numberToGuess) {
                System.out.print("Too Low");
            }
            else if(guess > numberToGuess) {
                System.out.print("Too High");
            }
        }
    while(true);
    }
}