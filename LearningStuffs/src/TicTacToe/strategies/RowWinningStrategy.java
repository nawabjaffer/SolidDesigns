package TicTacToe.strategies;

import TicTacToe.models.Board;
import TicTacToe.models.Move;

public class RowWinningStrategy implements WinningStrategies {

    @Override
    public boolean checkWinner(Board board, Move move) {
        return false;
    }
}
