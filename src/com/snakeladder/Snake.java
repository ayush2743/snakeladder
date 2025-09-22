package com.snakeladder;

public class Snake implements BoardItem {
  private int start; // head position
  private int end; // tail position
  private String name;

  public Snake(int start, int end, String name) {
    if (start <= end) {
      throw new IllegalArgumentException("Snake head must be higher than tail");
    }
    this.start = start;
    this.end = end;
    this.name = name;
  }

  @Override
  public int getStart() {
    return start;
  }

  @Override
  public int getEnd() {
    return end;
  }

  @Override
  public String getName() {
    return name;
  }

  @Override
  public int applyEffect(Player p) {
    p.setPosition(end); // slide down
    return end;
  }
}
