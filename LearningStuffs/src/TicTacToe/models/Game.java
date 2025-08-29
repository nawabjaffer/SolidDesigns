package TicTacToe.models;

import TicTacToe.strategies.WinningStrategies;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private Board board;
    private List<Player> players;

    private int nextPlayerIndex;
    private Player winner;

    private List<Move> moves;

    private GameStatus status;

    private List<WinningStrategies> winningStrategies;

    public Game() {
        this.board = null;
        this.players = new ArrayList<>();
        this.nextPlayerIndex = 0;
        this.winner = null;
        this.moves = new ArrayList<>();
        this.status = GameStatus.NOT_STARTED;
        this.winningStrategies = new ArrayList<>();
    }

    public Game(int size, List<Player> players, List<WinningStrategies> winningStrategies ) {
        this();
        this.board = new Board(size);
        this.players = players;
        this.winningStrategies = winningStrategies;
        this.status = GameStatus.IN_PROGRESS;
    }

    public void display () {
        board.display();
    }

    public void makeMove() {
        Player currentPlayer = players.get(nextPlayerIndex);
        System.out.println("Its the current player "+ currentPlayer.getName()+ "'s move");
        Move move = currentPlayer.makeMove(board);

        if(!validate(move)) {
            System.out.println("Invalid Move Try again");
            return;
        }

        updateGame(move, currentPlayer);

        if(checkWinner(move)) {
            winner = currentPlayer;
            setStatus(GameStatus.SUCCESS);
        } else if(checkDraw(move)) {
            setStatus(GameStatus.DRAW);
        }
        nextPlayerIndex = nextPlayerIndex + 1 % players.size();

    }

    private boolean checkDraw(Move move) {
        if(moves.size() == board.getSize() * board.getSize()) {
            return true;
        }
        return false;
    }

    private boolean checkWinner(Move move) {
        for(WinningStrategies winningStrategies : winningStrategies) {
            if(winningStrategies.checkWinner(this.board, move)) {
                return true;
            }
        }
        return false;
    }

    private void updateGame(Move move, Player currentPlayer) {

        int row = move.getCell().getRow();
        int col = move.getCell().getCol();

        Cell cellToChange = board.getGrid().get(row).get(col);
        cellToChange.setStatus(CellStatus.OCCUPIED);
        cellToChange.setPlayer(currentPlayer);

        move.setCell(cellToChange);
        move.setPlayer(currentPlayer);
        moves.add(move);
    }

    private boolean validate(Move move) {
        int row = move.getCell().getRow();
        int col = move.getCell().getCol();

        if(row < 0 || row > board.getSize()  || col < 0 || col > board.getSize()) {
            return false;
        }
        return move.getCell().getStatus().equals(CellStatus.EMPTY);
    }

    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public int getNextPlayerIndex() {
        return nextPlayerIndex;
    }

    public void setNextPlayerIndex(int nextPlayerIndex) {
        this.nextPlayerIndex = nextPlayerIndex;
    }

    public Player getWinner() {
        return winner;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public List<Move> getMoves() {
        return moves;
    }

    public void setMoves(List<Move> moves) {
        this.moves = moves;
    }

    public GameStatus getStatus() {
        return status;
    }

    public void setStatus(GameStatus status) {
        this.status = status;
    }

    public List<WinningStrategies> getWinningStrategies() {
        return winningStrategies;
    }

    public void setWinningStrategies(List<WinningStrategies> winningStrategies) {
        this.winningStrategies = winningStrategies;
    }
}
