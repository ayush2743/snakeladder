package com.snakeladder;

public abstract class Player {
  protected String name;
  protected int currentPosition;

  public Player(String name) {
    this.name = name;
    this.currentPosition = 0;
  }

  public String getName() {
    return name;
  }

  public int getPosition() {
    return currentPosition;
  }

  public void setPosition(int pos) {
    this.currentPosition = pos;
  }

  public abstract int takeTurn(Dice dice); // roll dice and return result
}
