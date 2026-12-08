import java.util.Scanner;
import java.util.Random;
void main () {

    Scanner in = new Scanner(System.in);
    Random generator = new Random();

    int rollOne = 0;
    int rollTwo = 0;
    int sum = 0;
    String playAgainAsk;
    boolean playAgainDo = false;
    boolean gameOver = false;
    int count = 1;
    boolean askDone = false;

        do {
            do {

                gameOver = false;


                System.out.println("Round     Dice1     Dice2     Sum");
                System.out.println("---------------------------------");

                rollOne = generator.nextInt(6) + 1;
                rollTwo = generator.nextInt(6) + 1;
                sum = rollOne + rollTwo;

                System.out.println(count + "          " + rollOne + "          " + rollTwo + "       " + sum);


                if ((sum == 7) || (sum == 11)) {
                    System.out.println("A Natural, you Win");
                    gameOver = true;

                } else if ((sum == 2) || (sum == 3) || (sum == 12)) {
                    System.out.println("You crapped out, you loose");
                    gameOver = true;

                } else {
                    count++;

                }


            } while (gameOver == false);


            do {
                System.out.println("Do you want to play again? (Y/N): ");
                playAgainAsk = in.nextLine();

                if (playAgainAsk.equalsIgnoreCase("Y")) {
                    playAgainDo = true;
                    askDone = true;

                } else if (playAgainAsk.equalsIgnoreCase("N")) {
                    playAgainDo = false;
                    System.out.println("Goodbye");
                    askDone = true;

                } else
                    System.out.println("Incorrect input, try again");


            } while (askDone == false);

        } while (playAgainDo == true);





}








