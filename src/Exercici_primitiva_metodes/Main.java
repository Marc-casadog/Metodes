package Exercici_primitiva_metodes;

import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final int NUMBER_COUNT = 6;
    private static final int MIN_NUMBER = 0;
    private static final int MAX_NUMBER = 49;

    public static int getMatches(int[] userNumbers, int[] lotteryNumbers) {
        int matches = 0;
        for (int userNumber : userNumbers) {
            for (int lotteryNumber : lotteryNumbers) {
                if (userNumber == lotteryNumber) {
                    matches++;
                    break;
                }
            }
        }
        return matches;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int[] userNumbers = new int[NUMBER_COUNT];
        int[] lotteryNumbers = new int[NUMBER_COUNT];

        for (int i = 0; i < userNumbers.length; i++) {
            System.out.print("Introduce un número entre " + MIN_NUMBER + " y " + MAX_NUMBER + ": ");
            userNumbers[i] = scanner.nextInt();
        }

        for (int i = 0; i < lotteryNumbers.length; i++) {
            lotteryNumbers[i] = random.nextInt(MAX_NUMBER - MIN_NUMBER + 1) + MIN_NUMBER;
        }

        System.out.println("Números de la Primitiva:");
        for (int number : lotteryNumbers) {
            System.out.println(number);
        }
        System.out.println("Aciertos: " + getMatches(userNumbers, lotteryNumbers));
    }
}
