# Snake and Ladder Game

A Java implementation of the classic Snake and Ladder board game based on object-oriented design principles.


## Class Structure

The game follows a well-structured object-oriented design:

- `BoardItem` (Interface) - Represents items on the board (snakes/ladders)
- `Snake` - Implements BoardItem, moves player down when landed on
- `Ladder` - Implements BoardItem, moves player up when landed on
- `Board` - Manages the game board and item placements
- `Dice` - Handles dice rolling functionality
- `Player` (Abstract) - Base class for all player types
- `HumanPlayer` - Human player implementation
- `BotPlayer` - AI/Bot player implementation
- `Rules` (Interface) - Defines game rules
- `GameRule` - Standard game rules implementation
- `Game` - Main game logic and flow control
- `GameFactory` - Factory for creating different game configurations
- `SnakeLadderMain` - Main class with console interface

## How to Run

1. **Compile the code:**
   ```bash
   javac -d bin src/com/snakeladder/*.java
   ```

2. **Run the game:**
   ```bash
   java -cp bin com.snakeladder.SnakeLadderMain
   ```

## Gameplay

1. **Setup**: Enter board size and number of players (2-4)
2. **Player Configuration**: For each player, enter name and type (human/bot)
3. **Gameplay**: 
   - Press Enter for each player's turn
   - Dice rolls automatically
   - Players move based on dice roll
   - Landing on snakes moves you down
   - Landing on ladders moves you up
   - Landing on another player sends them back to start
4. **Winning**: First player to reach or exceed the board size wins

## Game Display

- **Snakes**: Displayed as `s1`, `s2`, etc. with start → end positions
- **Ladders**: Displayed as `l1`, `l2`, etc. with start → end positions  
- **Players**: Displayed as `p1`, `p2`, etc. with current positions

## Example Output

```
=== BOARD STATE ===
Snakes:
  s1: 99 -> 78
  s2: 95 -> 75
  s3: 62 -> 19
Ladders:
  l1: 1 -> 38
  l2: 28 -> 84
  l3: 80 -> 100
Players:
  p1 (Alice): position 45
  p2 (Bot): position 23
==================
```

## Customization

The game supports easy customization through:
- Custom board sizes
- Custom snake and ladder placements
- Different rule implementations
- Additional player types

## Architecture Benefits

- **Extensible**: Easy to add new player types, rules, or board items
- **Maintainable**: Clean separation of concerns
- **Testable**: Each component can be tested independently
- **Flexible**: Support for different game configurations
