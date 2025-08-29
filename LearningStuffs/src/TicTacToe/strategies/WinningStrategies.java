package TicTacToe.strategies;

import TicTacToe.models.Board;
import TicTacToe.models.Move;

public interface WinningStrategies {

    boolean checkWinner(Board board, Move move);

    void undoMove(Move move);
}
