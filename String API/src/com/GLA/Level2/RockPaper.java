package com.GLA.Level2;

import java.util.Scanner;

public class RockPaper {

    public static String computerChoice() {
        int num = (int)(Math.random() * 3);
        if (num == 0) return "rock";
        if (num == 1) return "paper";
        return "scissors";
    }

    public static String winner(String user, String comp) {

        if (user.equals(comp))
            return "Draw";

        if (user.equals("rock") && comp.equals("scissors") ||
                user.equals("paper") && comp.equals("rock") ||
                user.equals("scissors") && comp.equals("paper"))
            return "User";

        return "Computer";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of games: ");
        int n = sc.nextInt();
        sc.nextLine();

        int userWin = 0, compWin = 0;

        for (int i = 0; i < n; i++) {

            System.out.print("Enter rock/paper/scissors: ");
            String user = sc.nextLine().toLowerCase();

            String comp = computerChoice();
            String result = winner(user, comp);

            System.out.println("Computer: " + comp);
            System.out.println("Winner: " + result);

            if (result.equals("User"))
                userWin++;
            else if (result.equals("Computer"))
                compWin++;
        }

        System.out.println("\nUser Wins: " + userWin);
        System.out.println("Computer Wins: " + compWin);


    }
}
