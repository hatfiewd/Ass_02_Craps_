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

    boolean pointPreset = false;
    int point = 0;
    boolean pointGameOver = false;
    int pointSum = 0;
    int pointRollOne = 0;
    int pointRollTwo = 0;

        do {
            do {

                System.out.println("Dice1     Dice2     Sum");
                System.out.println("---------------------------------");

                rollOne = generator.nextInt(6) + 1;
                rollTwo = generator.nextInt(6) + 1;
                sum = rollOne + rollTwo;

                System.out.println(rollOne + "          " + rollTwo + "       " + sum);


                if ((sum == 7) || (sum == 11)) {
                    System.out.println("A Natural, you Win");
                    gameOver = true;

                } else if ((sum == 2) || (sum == 3) || (sum == 12)) {
                    System.out.println("You crapped out, you loose");
                    gameOver = true;

                } else

                   do {
                       System.out.println("Rolling for point");
                       point = rollOne + rollTwo;
                       pointRollOne = generator.nextInt(6) + 1;
                       pointRollTwo = generator.nextInt(6) + 1;

                       pointSum = pointRollOne + pointRollTwo;
                       System.out.println(pointRollOne + "          " + pointRollTwo + "       " + pointSum);

                       if (pointSum == point) {
                           System.out.println("You rolled the point, you win");
                           pointGameOver = true;
                           gameOver = true;

                       } else if (pointSum == 7) {
                           System.out.println("You rolled a 7 after the point, you lose");
                           pointGameOver = true;
                           gameOver = true;

                       } else
                           pointGameOver = false;

                   } while (pointGameOver == false);



            } while (gameOver == false); //is the game over? No? Keep going?


            do { //weve been let out of the game, do we want to play again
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








