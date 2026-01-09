package h1;

public class Cell {
    private int indexRow, indexCol, numLivingNeighbors;
    private boolean alive, isAliveNextGen;

    public Cell(int indexRow, int indexCol) {
        this.indexCol = indexCol;
        this.indexRow = indexRow;
    }

    public Cell(int indexRow, int indexCol, boolean alive) {
        this.indexRow = indexRow;
        this.indexCol = indexCol;
        this.alive = alive;
    }

    public int getIndexRow() {
        return indexRow;
    }

    public void setIndexRow(int indexRow) {
        this.indexRow = indexRow;
    }

    public int getIndexCol() {
        return indexCol;
    }

    public void setIndexCol(int indexCol) {
        this.indexCol = indexCol;
    }

    public int getNumLivingNeighbors() {
        return numLivingNeighbors;
    }

    public void setNumLivingNeighbors(int numLivingNeighbors) {
        this.numLivingNeighbors = numLivingNeighbors;
    }

    public boolean isAlive() {
        return alive;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
    }

    public boolean isAliveNextGen() {
        return isAliveNextGen;
    }

    public void setAliveNextGen(boolean aliveNextGen) {
        isAliveNextGen = aliveNextGen;
    }

    public void countLivingNeighbors(Cell[][] gridArray) {
        this.numLivingNeighbors = 0;
        int length = gridArray.length;
        int width = gridArray[0].length;

        for (int i = -1; i <= 1; i++) {
            if ((i + this.indexRow < 0) || (i + this.indexRow >= length)) {
                continue;
            }
            for (int j = -1; j <= 1; j++) {
                if ((j + this.indexCol < 0) || (0 == j && 0 == i) || (j + this.indexCol >= width)) {
                    continue;
                } else {
                    if (gridArray[i + this.indexRow][j + this.indexCol].isAlive()) {
                        this.numLivingNeighbors++;
                    }
                }
            }
        }
        decideNextStatus();
    }

    private void decideNextStatus() {
        if (this.isAlive()) {
            this.setAliveNextGen(numLivingNeighbors == 2 || numLivingNeighbors == 3);
        } else this.setAliveNextGen(numLivingNeighbors == 3);
    }
}