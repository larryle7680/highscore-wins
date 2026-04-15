package com.pluralsight;
import java.sql.SQLOutput;
import java.util.Scanner;
public class HighScoreWins {
    //Importing Scanner in class
    static Scanner theScanner = new Scanner(System.in);


    public static void main(String[] args) {
        System.out.println("---Welcome to scoreboard---\n");

        //Prompt user for game score and store to gameScore
        System.out.println("Please type in game score in this format: Home:Visitor|21:5");
        String gameScoreData = theScanner.nextLine();

        //Breaking the data with split
        String[] gameDataPieces = gameScoreData.split("\\|");
        String[] myTeams = gameDataPieces[0].split(":");
        String[] myScores = gameDataPieces[1].split(":");

        //Variables for teams
        String team1 = myTeams[0];
        String team2 = myTeams[1];


        //Parse the score string into Int
        int score1Int = Integer.parseInt(myScores[0]);
        int score2Int = Integer.parseInt(myScores[1]);

        //Make a conditional
        if(score1Int > score2Int){
            System.out.println("Winner is " + team1);
        }else{
            System.out.println("Winner is " + team2);
        }












    }




}


