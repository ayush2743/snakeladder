package com.snakeladder;

public class Ladder implements BoardItem {
  private int start; // bottom position
  private int end; // top position
  private String name;

  public Ladder(int start, int end, String name) {
    if (start >= end) {
      throw new IllegalArgumentException("Ladder bottom must be lower than top");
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
    p.setPosition(end); // climb up
    return end;
  }
}
