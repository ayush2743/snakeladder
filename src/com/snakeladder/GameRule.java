package com.snakeladder;

public class GameRule implements Rules {

  public GameRule(Board board) {
    // basic constructor
  }

  @Override
  public void startingRule(Board b, Player p) {
    p.setPosition(0); // start at beginning
  }

  @Override
  public boolean winningRule(Board b, Player p) {
    return p.getPosition() >= b.getSize(); // reached the end
  }

  @Override
  public void killingRule(Board b, Player p) {
    // handled in Game class where all players are accessible
  }
}
