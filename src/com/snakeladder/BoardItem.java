package com.snakeladder;

public interface BoardItem {
  int getStart();

  int getEnd();

  String getName();

  int applyEffect(Player p); // moves player to new position
}
