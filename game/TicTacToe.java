package game;

import java.util.ArrayList;
import java.util.Scanner;

import entities.Board;
import entities.Player;

public class TicTacToe {
  Scanner sc;
  public ArrayList<Player> players;
  int boardSize;
  int playerCount;

  public TicTacToe() {
    sc = new Scanner(System.in);
    players = new ArrayList<Player>();
    System.out.println("Enter the Dimension of the Board:");
    boardSize = sc.nextInt();
    Board board = new Board(boardSize);
    PlayerDetails(sc);
  }

  public void PlayerDetails(Scanner sc) {
    System.out.println("Enter the number of Players:");
    this.playerCount = sc.nextInt();
    for (int i = 0; i < playerCount; i++) {
      Player player = new Player(sc, this);
      players.add(player);
    }
  }
}
