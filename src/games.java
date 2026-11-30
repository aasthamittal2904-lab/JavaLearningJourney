import java.util.Random;
import java.util.Scanner;

public class games {
    public static void main(String[] args){
        // guess the number game
        /*System.out.println("Number guessing game ");
        Random random= new Random();
        Scanner s = new Scanner (System.in);

        int guess;
        int attempts=0;
        int randomnumber = random.nextInt(100);

        System.out.println("guess a number btw 1-100");

        do{
            System.out.print("enter a guess");
            guess=s.nextInt();
            attempts++;
            if(guess<randomnumber){
                System.out.println("too low");
            }
            else if (guess>randomnumber){
                System.out.println("too high");
            }
            else{
                System.out.println("correct!!! the number was "+ randomnumber);
                System.out.println("no of attempts"+attempts);
            }

        }while(guess!=randomnumber);
        s.close();*/

        //rock paper scissor
       Scanner s = new Scanner(System.in);
        Random r = new Random();

        String[] choices={"paper","rock","scissor"};
        String playerchoice;
        String computerchoice;
        String playagain="yes";

        System.out.print("enter your move (rock,paper,scissor)");
        playerchoice = s.nextLine().toLowerCase();

        computerchoice= choices[r.nextInt(3)];
        System.out.println("computer choice "+ computerchoice);

        if(playerchoice.equals(computerchoice)){
            System.out.println("its a tie");
        }
        else if(playerchoice.equals("rock") && computerchoice.equals("scissor")
                || playerchoice.equals("scissor") && computerchoice.equals("paper")
                || playerchoice.equals("paper") && computerchoice.equals("rock")){
            System.out.println("you win");
        }
        else{
            System.out.println("you lose");
        }
    }
    }
