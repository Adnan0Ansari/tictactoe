package entities;

import java.util.Scanner;

import game.TicTacToe;

public class Player {
   String name;
   Character symbol;
   int Playercount;

   public Player(Scanner sc, TicTacToe game) {

      getName(sc);
      getSymbol(sc, game);
      check(sc, game);
   }

   public void getName(Scanner sc) {
      System.out.println("Enter your Name:");
      this.name = sc.next();
      sc.nextLine();
   }

   public void getSymbol(Scanner sc, TicTacToe game) {
      System.out.println("Enter your Symbol (1:X :: 2:O):");
      char choice = sc.next().charAt(0);
      sc.nextLine();

      // take the input

      // there are no players then it means he can the symbol (fcfs)
      if (game.players.isEmpty()) {
         this.symbol = choice;
         return;
      } else {
         boolean symbolTaken = false;
         for (Player P : game.players) {
            if (P.symbol == choice) {
               symbolTaken = true;
               break;
            }
         }
         if(!(symbolTaken))
            this.symbol = choice; 
            else {
               System.out.println("Opps..the Symbol +" + choice + " is already Taken...Please try again");
               getSymbol(sc, game);
            }
      }

   }

   // Players
   // input
   // all players
   // accept / decline

   // O
   // 1 , 2 , 3, , 4, 5

   public void check(Scanner sc, TicTacToe game) {
      System.out
            .println("Are your details correct (YES/NO)::  YourName: " + this.name + " Your Symbol: " + this.symbol);
      String ans = sc.next();
      if (ans.equals("NO")) {
         getName(sc);
         getSymbol(sc, game);
      }
   }
}
