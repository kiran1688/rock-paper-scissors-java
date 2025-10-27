
import java.util.Random;
import java.util.Scanner;

public class rock {

    public static void main(String[] args) {

        System.out.println(" human trun: ");
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        boolean playAgain = true;
         
        while(playAgain){
            System.out.println("Enter your trun:1 for Rock ,2 for Paper, 3 for Scissor");
        int human = sc.nextInt();
        System.out.println("You chose:");

        switch(human) {
            case 1:
                System.out.println("Rock");
                break;
            case 2:
                System.out.println("Paper");
                break;
            case 3:
                System.out.println("Scissor");
                break;

        }
        System.out.println("Computers trun :");

        int computer = r.nextInt(3)+1;

        switch (computer) {
            case 1:
                System.out.println("rock");
                break;
            case 2:
                System.out.println("paper");
                break;
            case 3:
                System.out.println("sessor");
                break;

        }

        if (human == 1 && computer == 1) {
            System.out.println("do again");
        } else if (human == 2 && computer == 2) {
            System.out.println("do again");
        } else if (human == 3 && computer == 3) {
            System.out.println("do again");
        } else if (human == 1 && computer == 2) {
            System.out.println("computer is winner,please try aganin");
        } else if (human == 2 && computer == 3) {
            System.out.println("computer is winner,please try aganin");
        } else if (human == 3 && computer == 1) {
            System.out.println("computer is winner,please try aganin");
        } else if (human == 1 && computer == 3) {
            System.out.println("human is winner");

        } else if (human == 2 && computer == 1) {
            System.out.println("human is winner");

        } else if (human == 3 && computer == 2) {
            System.out.println("human is winner");

        }

    }
}

}
