package TicTacToe.models;

import java.util.ArrayList;
import java.util.List;

public class Board {

    private int size;
    private List<List<Cell>> grid;

    public Board(int size) {
        this.size= size;
        this.grid = buildGrid(size);

    }

    public List<List<Cell>> buildGrid(int size) {
        List<List<Cell>> grid = new ArrayList<>();
        for (int i= 0; i<size; i++) {
            grid.add(new ArrayList<>());
            for (int j=0; j<size; j++) {
                grid.get(i).add(new Cell(i,j));
            }
        }
        return grid;
    }

    public void display() {
        for (int i= 0; i<size; i++) {
            for (int j=0; j<size; j++) {
                grid.get(i).get(j).display();
            }
        }
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public List<List<Cell>> getGrid() {
        return grid;
    }

    public void setGrid(List<List<Cell>> grid) {
        this.grid = grid;
    }
}
