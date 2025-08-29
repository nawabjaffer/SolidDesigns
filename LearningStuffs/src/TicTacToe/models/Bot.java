package TicTacToe.models;

import TicTacToe.strategies.BotPlayingStrategy;
import TicTacToe.strategies.BotPlayingStrategyFactory;

public class Bot extends Player {

    private BotDifficultyLevel difficultyLevel;

    private BotPlayingStrategy botPlayingStrategy;

    public Bot(String playerName, BotDifficultyLevel botDifficultyLevel) {
        super(playerName, PlayerType.BOT, new Symbol('B'));
        this.difficultyLevel = botDifficultyLevel;
        this.botPlayingStrategy = BotPlayingStrategyFactory.getStrategy(BotDifficultyLevel.EASY);
    }

    @Override
    public Move makeMove(Board board) {
        return new Move();
    }
}
