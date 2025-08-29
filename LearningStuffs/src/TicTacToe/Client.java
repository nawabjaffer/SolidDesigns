package TicTacToe;

import TicTacToe.controller.GameController;
import TicTacToe.models.Bot;
import TicTacToe.models.BotDifficultyLevel;
import TicTacToe.models.Game;
import TicTacToe.models.GameStatus;
import TicTacToe.models.Player;
import TicTacToe.models.PlayerType;
import TicTacToe.models.Symbol;

import java.util.List;

public class Client {

    /*
    *  Client(Hardcoded) -> Gamecontroller
    * Steps
    * Step-1 -
    *
    *           */

    public static void main(String[] args) {
        GameController gameController = new GameController();

        Player mainPlayer = new Player("Nikhil", PlayerType.HUMAN, new Symbol('X'));
        Player botPlayer = new Bot("Bot", BotDifficultyLevel.EASY);

        Game game = gameController.statGame(3, List.of(mainPlayer, botPlayer), null);

        gameController.display(game);

        while(gameController.getGameStatus(game) == GameStatus.IN_PROGRESS) {
                gameController.makeMove(game);
                gameController.display(game);
        }

        if(gameController.getGameStatus(game)==GameStatus.SUCCESS) {
            System.out.println("Wiiner : "+ gameController.getWinner(game));
        } else if (gameController.getGameStatus(game)==GameStatus.DRAW) {
            System.out.println("Game is Draw");
        }
    }

    //makeMove

    public void makeMove(Game game) {

    }
}
