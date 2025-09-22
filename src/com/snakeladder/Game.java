package com.snakeladder;

import java.util.List;
import java.util.ArrayList;

public class Game {
  private Board board;
  private List<Player> players;
  private int currentPlayerIndex;
  private Player currentPlayer;
  private Rules rules;
  private Dice dice;
  private boolean gameOver;
  private Player winner;

  public Game(Board board, List<Player> players, Rules rules, Dice dice) {
    this.board = board;
    this.players = new ArrayList<>(players);
    this.rules = rules;
    this.dice = dice;
    this.currentPlayerIndex = 0;
    this.currentPlayer = players.get(0);
    this.gameOver = false;
    this.winner = null;

    for (Player player : players) {
      rules.startingRule(board, player);
    }
  }

  public void start() {
    System.out.println("Game started!");
    printBoard();

    while (!isGameOver()) {
      makeMove(currentPlayer);
      if (!isGameOver()) {
        switchPlayer();
      }
    }

    System.out.println("\nGame Over! Winner: " + winner.getName());
  }

  public void makeMove(Player p) {
    System.out.println("\n" + p.getName() + "'s turn (currently at position " + p.getPosition() + ")");

    int diceRoll = p.takeTurn(dice);
    int oldPosition = p.getPosition();
    int newPosition = board.getNewPosition(p, diceRoll);

    System.out.println(p.getName() + " moved from " + oldPosition + " to " + newPosition);

    // check for snakes and ladders
    BoardItem item = board.getItemAt(oldPosition + diceRoll);
    if (item != null && oldPosition + diceRoll <= board.getSize()) {
      if (item instanceof Snake) {
        System.out.println(p.getName() + " hit a snake (" + item.getName() + ")! Sliding down from " +
            item.getStart() + " to " + item.getEnd());
      } else if (item instanceof Ladder) {
        System.out.println(p.getName() + " found a ladder (" + item.getName() + ")! Climbing up from " +
            item.getStart() + " to " + item.getEnd());
      }
    }

    applyKillingRule(p);

    if (rules.winningRule(board, p)) {
      gameOver = true;
      winner = p;
    }

    printBoard();
  }

  public void switchPlayer() {
    currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    currentPlayer = players.get(currentPlayerIndex);
  }

  public boolean isGameOver() {
    return gameOver;
  }

  private void applyKillingRule(Player currentPlayer) {
    int currentPos = currentPlayer.getPosition();

    for (Player otherPlayer : players) {
      if (otherPlayer != currentPlayer && otherPlayer.getPosition() == currentPos && currentPos > 0) {
        System.out.println(otherPlayer.getName() + " was sent back to start by " + currentPlayer.getName() + "!");
        otherPlayer.setPosition(0);
      }
    }
  }

  private void printBoard() {
    System.out.println("\n=== BOARD STATE ===");

    System.out.println("Snakes:");
    for (BoardItem item : board.getItems()) {
      if (item instanceof Snake) {
        System.out.println("  " + item.getName() + ": " + item.getStart() + " -> " + item.getEnd());
      }
    }

    System.out.println("Ladders:");
    for (BoardItem item : board.getItems()) {
      if (item instanceof Ladder) {
        System.out.println("  " + item.getName() + ": " + item.getStart() + " -> " + item.getEnd());
      }
    }

    System.out.println("Players:");
    for (int i = 0; i < players.size(); i++) {
      Player p = players.get(i);
      String playerSymbol = "p" + (i + 1);
      System.out.println("  " + playerSymbol + " (" + p.getName() + "): position " + p.getPosition());
    }
    System.out.println("==================");
  }

  public Player getCurrentPlayer() {
    return currentPlayer;
  }

  public Player getWinner() {
    return winner;
  }
}
