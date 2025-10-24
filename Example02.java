package ExamplesInClass;

import java.util.Scanner;

public class Example02 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("SLOT MACHINE SIMULATOR");
        System.out.println("----------------------");
        System.out.println("PRESS s TO START");

        boolean starsKeyPressed = false;
        while (starsKeyPressed == false) {
            String starKey = sc.next();
            if (starKey.equals("s")) {
                starsKeyPressed = true;
            }
        }

        System.out.println();
        System.out.println("Insert Number of Credits (1-10)");

        int numCredits = -1;

        while (numCredits < 0 || numCredits > 10) {
            numCredits = sc.nextInt();
        }

        System.out.println("Ready");
        wait(1000);
        System.out.println("GO");

        char[] symbols = { '♥', '♠', '♣', '♦' };

        char[] currentRoll = updateRoll(symbols);

        printRoll(currentRoll);

        wait(500);

        for (int i = 0; i < symbols.length; i++) {

            int ramdonPosition = (int) (Math.random() * symbols.length);

            System.out.print(symbols[ramdonPosition]);

        }

        sc.close();
    }

    public static char[] updateRoll(char[] symbols) {

        final int NUM_WHEELS = 4;
        char[] roll = new char[NUM_WHEELS];

        for (int i = 0; i < NUM_WHEELS; i++) {

            int ramdonPosition = (int) (Math.random() * symbols.length);

            System.out.print(symbols[ramdonPosition]);

        }

        return roll;
    }

    public static void printRoll(char[] roll) {
        System.out.print("\r");
        for (int i = 0; i < roll.length; i++) {
            System.out.print(roll[i]);
        }
    }

    public static void wait(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }
}