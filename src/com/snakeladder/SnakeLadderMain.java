package com.snakeladder;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SnakeLadderMain {
  private static Scanner scanner = new Scanner(System.in);

  public static void main(String[] args) {
    System.out.println("=== WELCOME TO SNAKE AND LADDER GAME ===");
    System.out.println();

    int boardSize = getBoardSize();
    List<Player> players = getPlayers();

    Game game = GameFactory.createClassicGame(players, boardSize);

    System.out.println("\nStarting game with " + players.size() + " players on a " + boardSize + " square board!");
    System.out.println("Press Enter after each turn to continue...");

    startGameWithManualProgression(game);

    scanner.close();
  }

  private static int getBoardSize() {
    System.out.print("Enter board size (default 100): ");
    String input = scanner.nextLine().trim();

    if (input.isEmpty()) {
      return 100;
    }

    try {
      int size = Integer.parseInt(input);
      if (size < 10) {
        System.out.println("Board size too small, using minimum size of 10");
        return 10;
      }
      return size;
    } catch (NumberFormatException e) {
      System.out.println("Invalid input, using default size of 100");
      return 100;
    }
  }

  private static List<Player> getPlayers() {
    List<Player> players = new ArrayList<>();

    System.out.print("Enter number of players (2-4): ");
    int numPlayers = 2;

    try {
      String input = scanner.nextLine().trim();
      if (!input.isEmpty()) {
        numPlayers = Integer.parseInt(input);
        if (numPlayers < 2)
          numPlayers = 2;
        if (numPlayers > 4)
          numPlayers = 4;
      }
    } catch (NumberFormatException e) {
      System.out.println("Invalid input, using 2 players");
    }

    for (int i = 1; i <= numPlayers; i++) {
      System.out.print("Enter name for Player " + i + ": ");
      String name = scanner.nextLine().trim();

      if (name.isEmpty()) {
        name = "Player " + i;
      }

      System.out.print("Is " + name + " a human player? (y/n, default y): ");
      String playerType = scanner.nextLine().trim().toLowerCase();

      if (playerType.equals("n") || playerType.equals("no")) {
        players.add(new BotPlayer(name));
      } else {
        players.add(new HumanPlayer(name));
      }
    }

    return players;
  }

  private static void startGameWithManualProgression(Game game) {
    System.out.println("\nGame started!");
    printInitialBoard(game);

    while (!game.isGameOver()) {
      Player currentPlayer = game.getCurrentPlayer();

      System.out.println("\nPress Enter for " + currentPlayer.getName() + "'s turn...");
      scanner.nextLine();

      game.makeMove(currentPlayer);

      if (!game.isGameOver()) {
        game.switchPlayer();
      }
    }

    System.out.println("\n🎉 GAME OVER! 🎉");
    System.out.println("Winner: " + game.getWinner().getName());
    System.out.println("Thanks for playing Snake and Ladder!");
  }

  private static void printInitialBoard(Game game) {
    System.out.println("\n=== GAME SETUP ===");
    System.out.println("Board size: " + "squares");
    System.out.println("Players ready to start at position 0");
    System.out.println("===================");
  }

  public static void quickTest() {
    List<Player> players = new ArrayList<>();
    players.add(new HumanPlayer("Alice"));
    players.add(new BotPlayer("Bot"));

    Game game = GameFactory.createClassicGame(players, 30);
    game.start();
  }
}
