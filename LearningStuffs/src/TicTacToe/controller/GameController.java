package TicTacToe.controller;

import TicTacToe.models.Game;
import TicTacToe.models.GameStatus;
import TicTacToe.models.Player;
import TicTacToe.strategies.WinningStrategies;

import java.util.List;

public class GameController {

    //start game

    public Game statGame(int size, List<Player> players, List<WinningStrategies> winningStrategies) {
        return new Game(size, players, winningStrategies);
    }

    //makeMove
    public void makeMove(Game game) {
        game.makeMove();
    }

    //getGameStatus

    public void display(Game game) {
         game.display();
    }

    //display
    public GameStatus getGameStatus(Game game) {
        return game.getStatus();
    }



    //undo the move



}
