
package org.ishika.designPattern;

import java.util.Scanner;

enum Symbol {
  X, O, EMPTY
}

// ---------------- BOARD ----------------

class Board {
  private final int rows;
  private final int columns;
  private final Symbol[][] grid;

  public Board(int rows, int columns) {
    this.rows = rows;
    this.columns = columns;
    grid = new Symbol[rows][columns];

    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < columns; j++) {
        grid[i][j] = Symbol.EMPTY;
      }
    }
  }

  public boolean isValidMove(Position position) {
    int row = position.row;
    int col = position.col;

    return row >= 0 && row < rows
        && col >= 0 && col < columns
        && grid[row][col] == Symbol.EMPTY;
  }

  public void makeMove(Position position, Symbol symbol) {
    if (!isValidMove(position)) {
      throw new IllegalArgumentException("Invalid move");
    }

    grid[position.row][position.col] = symbol;
  }

  public boolean isWinningMove(Position p, Symbol symbol) {
    int r = p.row;
    int c = p.col;

    boolean rowWin = true;
    boolean colWin = true;
    boolean diagonalWin = true;
    boolean antiDiagonalWin = true;

    for (int i = 0; i < rows; i++) {
      if (grid[r][i] != symbol) rowWin = false;
    }

    for (int i = 0; i < rows; i++) {
      if (grid[i][c] != symbol) colWin = false;
    }

    if (r == c) {
      for (int i = 0; i < rows; i++) {
        if (grid[i][i] != symbol) diagonalWin = false;
      }
    } else {
      diagonalWin = false;
    }

    if (r + c == rows - 1) {
      for (int i = 0; i < rows; i++) {
        if (grid[i][rows - 1 - i] != symbol) {
          antiDiagonalWin = false;
        }
      }
    } else {
      antiDiagonalWin = false;
    }

    return rowWin || colWin || diagonalWin || antiDiagonalWin;
  }

  public boolean isFull() {
    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < columns; j++) {
        if (grid[i][j] == Symbol.EMPTY) return false;
      }
    }
    return true;
  }

  public void printBoard() {
    for (Symbol[] row : grid) {
      for (Symbol cell : row) {
        System.out.print(cell == Symbol.EMPTY ? "- " : cell + " ");
      }
      System.out.println();
    }
  }
}

// ---------------- POSITION ----------------

class Position {
  int row;
  int col;

  public Position(int row, int col) {
    this.row = row;
    this.col = col;
  }

  @Override
  public String toString() {
    return "(" + row + ", " + col + ")";
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (!(obj instanceof Position)) return false;

    Position other = (Position) obj;
    return row == other.row && col == other.col;
  }

  @Override
  public int hashCode() {
    return 31 * row + col;
  }
}

// ---------------- STRATEGY PATTERN ----------------

interface PlayingStrategy {
  Position makeMove(Board board);
}

class HumanPlayerStrategy implements PlayingStrategy {
  private final Scanner scanner;
  private final String playerName;

  public HumanPlayerStrategy(String playerName, Scanner scanner) {
    this.playerName = playerName;
    this.scanner = scanner;
  }

  @Override
  public Position makeMove(Board board) {
    while (true) {
      System.out.printf(
          "%s, enter row and column (0-2): ",
          playerName
      );

      try {
        int row = scanner.nextInt();
        int col = scanner.nextInt();

        Position move = new Position(row, col);

        if (board.isValidMove(move)) {
          return move;
        }

        System.out.println("Invalid move. Try again.");

      } catch (java.util.InputMismatchException e) {
        System.out.println("Please enter numbers.");
        scanner.nextLine();
      }
    }
  }
}

// ---------------- PLAYER ----------------

class Player {
  private final Symbol symbol;
  private final PlayingStrategy strategy;

  public Player(Symbol symbol, PlayingStrategy strategy) {
    this.symbol = symbol;
    this.strategy = strategy;
  }

  public Symbol getSymbol() {
    return symbol;
  }

  public PlayingStrategy getPlayerStrategy() {
    return strategy;
  }
}

// ---------------- STATE PATTERN ----------------

interface GameState {
  void next(GameContext context, Player player, boolean hasWon);
  boolean isGameOver();
}

class XTurnState implements GameState {

  @Override
  public void next(GameContext context, Player player, boolean hasWon) {
    if (hasWon) {
      context.setState(new XWonState());
    } else {
      context.setState(new OTurnState());
    }
  }

  @Override
  public boolean isGameOver() {
    return false;
  }
}

class OTurnState implements GameState {

  @Override
  public void next(GameContext context, Player player, boolean hasWon) {
    if (hasWon) {
      context.setState(new OWonState());
    } else {
      context.setState(new XTurnState());
    }
  }

  @Override
  public boolean isGameOver() {
    return false;
  }
}

class XWonState implements GameState {

  @Override
  public void next(GameContext context, Player player, boolean hasWon) {
    // Game over. No further transitions.
  }

  @Override
  public boolean isGameOver() {
    return true;
  }
}

class OWonState implements GameState {

  @Override
  public void next(GameContext context, Player player, boolean hasWon) {
    // Game over. No further transitions.
  }

  @Override
  public boolean isGameOver() {
    return true;
  }
}

class DrawState implements GameState {

  @Override
  public void next(GameContext context, Player player, boolean hasWon) {
    // Game over.
  }

  @Override
  public boolean isGameOver() {
    return true;
  }
}

// ---------------- GAME CONTEXT ----------------

class GameContext {
  private GameState currentState;

  public GameContext(GameState state) {
    this.currentState = state;
  }

  public void setState(GameState state) {
    this.currentState = state;
  }

  public void next(Player player, boolean hasWon) {
    currentState.next(this, player, hasWon);
  }

  public boolean isGameOver() {
    return currentState.isGameOver();
  }

  public GameState getCurrentState() {
    return currentState;
  }
}

// ---------------- MAIN GAME ----------------

public class TickTacToe {

  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    Board board = new Board(3, 3);

    Player playerX = new Player(
        Symbol.X,
        new HumanPlayerStrategy("Player X", scanner)
    );

    Player playerO = new Player(
        Symbol.O,
        new HumanPlayerStrategy("Player O", scanner)
    );

    GameContext context = new GameContext(new XTurnState());

    while (!context.isGameOver()) {
      Player currentPlayer = context.getCurrentState() instanceof XTurnState ? playerX : playerO;

      System.out.println("\nCurrent Board:");
      board.printBoard();

      Position move = currentPlayer.getPlayerStrategy().makeMove(board);

      board.makeMove(move, currentPlayer.getSymbol());

      boolean hasWon = board.isWinningMove(
          move, currentPlayer.getSymbol()
      );

      if (hasWon) {
        context.next(currentPlayer, true);
      } else if (board.isFull()) {
        context.setState(new DrawState());
      } else {
        context.next(currentPlayer, false);
      }
    }

    System.out.println("\nFinal Board:");
    board.printBoard();

    if (context.getCurrentState() instanceof XWonState) {
      System.out.println("Player X wins!");
    } else if (context.getCurrentState() instanceof OWonState) {
      System.out.println("Player O wins!");
    } else {
      System.out.println("It's a draw!");
    }

    scanner.close();
  }
}
