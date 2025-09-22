package com.snakeladder;

public class HumanPlayer extends Player {

  public HumanPlayer(String name) {
    super(name);
  }

  @Override
  public int takeTurn(Dice dice) {
    int roll = dice.roll();
    System.out.println(name + " rolled: " + roll);
    return roll;
  }
}
