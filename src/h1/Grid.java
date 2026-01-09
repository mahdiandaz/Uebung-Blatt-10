package h1;

public class Grid {
    private Cell[][] gridArray;

    public Cell[][] getGridArray() {
        return gridArray;
    }

    public void setGridArray(Cell[][] gridArray) {
        this.gridArray = gridArray;
    }

    public Grid(Cell[] gridArray, int gridRows, int gridCols) {
        this.gridArray = new Cell[gridRows][gridCols];

        for (int i = 0; i < gridRows; i++) {
            for (int j = 0; j < gridCols; j++) {
                this.gridArray[i][j] = new Cell(i, j, false);
            }
        }

        for (Cell cell : gridArray) {
            if ((cell.getIndexRow() >= 0 && cell.getIndexRow() < gridRows && cell.getIndexCol() >= 0 && cell.getIndexCol() < gridCols)) {
                this.gridArray[cell.getIndexRow()][cell.getIndexCol()].setAlive(true);
            }
        }
        for (int i = 0; i < gridRows; i++) {
            for (int j = 0; j < gridCols; j++) {
                this.gridArray[i][j].countLivingNeighbors(this.gridArray);
            }
        }
    }

    public void computeNextGen() {
        for (int i = 0; i < gridArray.length; i++) {
            for (int j = 0; j < gridArray[0].length; j++) {
                this.gridArray[i][j].countLivingNeighbors(this.gridArray);
            }
        }
        for (int i = 0; i < gridArray.length; i++) {
            for (int j = 0; j < gridArray[0].length; j++) {
                boolean future = gridArray[i][j].isAliveNextGen();
                gridArray[i][j].setAlive(future);
            }
        }

    }

    public void computeGeneration(int n) {
        for (int k = 0; k < n; k++) {
            computeNextGen();
        }
    }
}