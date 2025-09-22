package com.snakeladder;

import java.util.Random;

public class Dice {
  private int faces;
  private Random random;

  public Dice(int faces) {
    this.faces = faces;
    this.random = new Random();
  }

  public Dice() {
    this(6); // standard dice
  }

  public int roll() {
    return random.nextInt(faces) + 1;
  }

  public int getFaces() {
    return faces;
  }
}
