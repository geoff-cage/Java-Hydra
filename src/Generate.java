import java.util.Random;
import java.util.Scanner;

public class Generate {
    private int min;

    private int max ;
    private int attempts;
    private int guessNumb;
    private int number;
    private int rando;

    public Generate( int min, int max) {
        this.min = min;
        this.max =max;
    }

    public void checkNumb(){
        Random random = new Random();
         number = random.nextInt(getMin(), getMax()+1);
    }

    public void guess(){
     do {
          rando =guessNumb;
//         System.out.println(number);
         attempts++;

         if(guessNumb<number){
             System.out.println("you on the low side, TRY AGAIN!!!");
         } else if (guessNumb>number) {
             System.out.println("you are on the high side, TRY AGAIN!!!");
         }else{
             System.out.println("You guessed right, it is " + number);
             System.out.println("total attempts were "+ attempts);
         }
     }while (getGuessNumb()!= getNumber());

    }

    public void setGuessNumb(int guessNumb){
         Scanner scanner = new Scanner(System.in);
         System.out.println("Enter your guess");
         guessNumb = scanner.nextInt();
        this.guessNumb = guessNumb;
    }


    public int getNumber() {
        return number;
    }

    public int getMin() {
        return min;
    }

    public int getMax() {
        return max;
    }

    public int getGuessNumb() {
        setGuessNumb(guessNumb);
        return guessNumb;
    }
//    public int getAttempts() {
//        return attempts;
//    }


}
