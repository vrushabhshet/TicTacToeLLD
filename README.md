# TicTacToeGame

This project implements a console-based Tic Tac Toe game in Java, demonstrating clean object-oriented design and separation of concerns. The system is modular, making it easy to extend or modify.

## Low Level Design

### Main Components

- **Game**: Orchestrates the game flow, manages turns, checks for win/tie conditions, and interacts with other components.
- **Board**: Represents the 3x3 grid, tracks the state of each cell, and provides methods to place pieces and check for winning conditions.
- **Player**: Represents a player, including their name and assigned piece (X or O). Handles player moves.
- **Piece (and subclasses PieceX, PieceO)**: Encapsulates the type of piece (X or O) placed on the board.

### Class Responsibilities

- **Main**: Entry point. Initializes the game and displays the result.
- **Game**:
  - Initializes players and board.
  - Manages the game loop, alternating turns.
  - Validates moves and updates the board.
  - Checks for win/tie after each move.
  - Returns the result (winner or tie).
- **Board**:
  - Maintains a 2D array for the grid.
  - Provides methods to place a piece, check if a cell is empty, and determine if the board is full.
  - Implements logic to check for a win (rows, columns, diagonals).
- **Player**:
  - Stores player information and piece type.
  - Handles move input (could be extended for AI or network play).
- **Piece**:
  - Abstract base class for pieces.
  - Subclasses (PieceX, PieceO) represent X and O pieces.

### Game Flow
1. **Initialization**: Game creates two players and a board.
2. **Turns**: Players alternate turns, making moves by selecting a cell.
3. **Move Validation**: Game checks if the move is valid (cell is empty).
4. **Board Update**: Piece is placed on the board.
5. **Win/Tie Check**: After each move, the game checks for a win or tie.
6. **End**: If a player wins or the board is full (tie), the game ends and the result is displayed.

### Extensibility
- The design allows for easy extension:
  - Add AI players by extending the Player class.
  - Change board size by modifying Board logic.
  - Add a GUI by separating input/output from game logic.

## Example Usage
Run the `Main` class. The game will prompt players for moves, update the board, and display the result (winner or tie).

## Design Principles
- **Separation of Concerns**: Each class has a clear responsibility.
- **Encapsulation**: Board and Piece details are hidden from other classes.
- **Extensibility**: New features can be added with minimal changes to existing code.

---
Feel free to explore and extend the TicTacToeGame for more advanced features!
