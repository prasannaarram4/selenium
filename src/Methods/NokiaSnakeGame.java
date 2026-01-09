package Methods;
import java.util.Scanner;
 
 
public class NokiaSnakeGame {
 
    static Scanner sc = new Scanner(System.in);
 
    // Level 1 Method
    public static void level1() {
        int score;
 
        while (true) {
            System.out.print("Enter your score for Level 1: ");
            score = sc.nextInt();
 
            if (score >= 200) {
                System.out.println("🎉 Level 1 cleared! Moving to Level 2");
                level2();   // call next level
                break;
            } else {
                System.out.println("❌ Failed Level 1. Try again!");
            }
        }
    }
 
    // Level 2 Method
    public static void level2() {
        int score;
 
        while (true) {
            System.out.print("Enter your score for Level 2: ");
            score = sc.nextInt();
 
            if (score >= 500) {
                System.out.println("🎉 Level 2 cleared! Moving to Level 3");
                level3();   // call next level
                break;
            } else {
                System.out.println("❌ Failed Level 2. Try again!");
            }
        }
    }
 
    // Level 3 Method
    public static void level3() {
        int score;
 
        while (true) {
            System.out.print("Enter your score for Level 3: ");
            score = sc.nextInt();
 
            if (score >= 800) {
                System.out.println("🏆 Congratulations! You WON the Nokia Snake Game!");
                break;
            } else {
                System.out.println("❌ Failed Level 3. Try again!");
            }
        }
    }
 
    // Main Method
    public static void main(String[] args) {
        System.out.println("🎮 Welcome to Nokia Snake Game 🎮");
        level1();   // start game
        sc.close();
    }
}
 
 
