//package Methods;
//
//import java.util.Scanner;
//
//public class GameTest {
//
//    Scanner scan = new Scanner(System.in);
//
//    public void startGame() {
//
//        System.out.println("🎮 Game Started 🎮");
//
//        // LEVEL 1
//        System.out.print("Enter score for Level 1: ");
//        int level1Score = scan.nextInt();
//
//        if (level1Score <= 3000) {  
//            System.out.println("Better luck next time");
//            return;
//        }
//        System.out.println("Level 1 cleared!");
//
//        // LEVEL 2
//        System.out.print("Enter score for Level 2: ");
//        int level2Score = scan.nextInt();
//
//        if (level2Score <= 5000) {   
//            System.out.println("Better luck next time");
//            return;
//        }
//        System.out.println("Level 2 cleared!");
//
//        // LEVEL 3
//        System.out.print("Enter score for Level 3: ");
//        int level3Score = scan.nextInt();
//
//        if (level3Score <= 8000) {   
//            System.out.println("Better luck next time");
//            return;
//        }
//
//        System.out.println("🏆 Congratulations! You are the WINNER 🎉");
//    }
//}



package Methods;

import java.util.Scanner;

public class GameTest {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("🎮 Game Started 🎮");

        int level = 1;

        // LEVEL 1
        while (level == 1) {
            System.out.print("Enter score for Level 1: ");
            int score = scan.nextInt();

            if (score > 3000) {
                System.out.println("Level 1 cleared!");
                level = 2;       
            } else {
                System.out.println("Better luck next time");
                scan.close();
                return;
            }
        }

        // LEVEL 2
        while (level == 2) {
            System.out.print("Enter score for Level 2: ");
            int score = scan.nextInt();

            if (score > 5000) {
                System.out.println("Level 2 cleared!");
                level = 3;        
            } else {
                System.out.println("Better luck next time");
                scan.close();
                return;
            }
        }

        // LEVEL 3
        while (level == 3) {
            System.out.print("Enter score for Level 3: ");
            int score = scan.nextInt();

            if (score > 8000) {
                System.out.println("🏆 Congratulations! You are the WINNER 🎉");
                break;            
            } else {
                System.out.println("Better luck next time");
                break;
            }
        }

      
    }
}


