package com.snakeladder;

public class BotPlayer extends Player {

  public BotPlayer(String name) {
    super(name);
  }

  @Override
  public int takeTurn(Dice dice) {
    int roll = dice.roll();
    System.out.println(name + " (Bot) rolled: " + roll);
    return roll;
  }
}
