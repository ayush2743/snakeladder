package com.snakeladder;

import java.util.ArrayList;
import java.util.List;

public class Board {
  private int size;
  private List<BoardItem> items;

  public Board(int size) {
    this.size = size;
    this.items = new ArrayList<>();
  }

  public int getNewPosition(Player p, int diceRoll) {
    int currentPos = p.getPosition();
    int newPos = currentPos + diceRoll;

    if (newPos > size) {
      return currentPos; // can't go beyond board
    }

    p.setPosition(newPos);

    // check for snakes/ladders at new position
    for (BoardItem item : items) {
      if (item.getStart() == newPos) {
        return item.applyEffect(p);
      }
    }

    return newPos;
  }

  public void addItem(BoardItem item) {
    items.add(item);
  }

  public int getSize() {
    return size;
  }

  public List<BoardItem> getItems() {
    return new ArrayList<>(items);
  }

  public BoardItem getItemAt(int position) {
    for (BoardItem item : items) {
      if (item.getStart() == position) {
        return item;
      }
    }
    return null;
  }
}
