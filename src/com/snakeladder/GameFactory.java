package com.snakeladder;

import java.util.List;

public class GameFactory {

  public static Game createClassicGame(List<Player> players, int size) {
    Board board = new Board(size);
    Dice dice = new Dice(6);
    Rules rules = new GameRule(board);

    if (size >= 100) {
      // standard 100-square setup
      board.addItem(new Snake(99, 78, "s1"));
      board.addItem(new Snake(95, 75, "s2"));
      board.addItem(new Snake(92, 88, "s3"));
      board.addItem(new Snake(89, 68, "s4"));
      board.addItem(new Snake(74, 53, "s5"));
      board.addItem(new Snake(64, 60, "s6"));
      board.addItem(new Snake(62, 19, "s7"));
      board.addItem(new Snake(54, 34, "s8"));
      board.addItem(new Snake(17, 7, "s9"));

      board.addItem(new Ladder(1, 38, "l1"));
      board.addItem(new Ladder(4, 14, "l2"));
      board.addItem(new Ladder(9, 21, "l3"));
      board.addItem(new Ladder(21, 42, "l4"));
      board.addItem(new Ladder(28, 84, "l5"));
      board.addItem(new Ladder(36, 44, "l6"));
      board.addItem(new Ladder(51, 67, "l7"));
      board.addItem(new Ladder(71, 91, "l8"));
      board.addItem(new Ladder(80, 100, "l9"));
    } else {
      // smaller boards get proportional items
      int numItems = Math.max(2, size / 20);

      for (int i = 1; i <= numItems; i++) {
        int head = size - (i * size / (numItems + 2));
        int tail = head - (size / 10);
        if (tail > 0) {
          board.addItem(new Snake(head, tail, "s" + i));
        }
      }

      for (int i = 1; i <= numItems; i++) {
        int bottom = i * size / (numItems + 2);
        int top = bottom + (size / 8);
        if (top < size) {
          board.addItem(new Ladder(bottom, top, "l" + i));
        }
      }
    }

    return new Game(board, players, rules, dice);
  }

  public static Game createCustomGame(List<Player> players, int size, Rules rules, List<BoardItem> items) {
    Board board = new Board(size);
    Dice dice = new Dice(6);

    for (BoardItem item : items) {
      board.addItem(item);
    }

    return new Game(board, players, rules, dice);
  }
}
