package TicTacToe.strategies;

import TicTacToe.models.Board;
import TicTacToe.models.Cell;
import TicTacToe.models.CellStatus;
import TicTacToe.models.Move;
import TicTacToe.models.Player;

import java.util.List;

public class EasyBotPlayingStrategy implements BotPlayingStrategy{
    @Override
    public Move makeMove(Board board, Player player) {

        for(List<Cell> row: board.getGrid()) {
            for(Cell cell : row) {
                if(cell.getStatus().equals(CellStatus.EMPTY)) {
                    //this will give the possible move
                    return new Move(cell ,player);
                }
            }
        }
        return null;
    }
}
