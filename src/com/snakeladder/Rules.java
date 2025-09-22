package com.snakeladder;

public interface Rules {
  void startingRule(Board b, Player p);

  boolean winningRule(Board b, Player p);

  void killingRule(Board b, Player p); // when landing on other players
}
