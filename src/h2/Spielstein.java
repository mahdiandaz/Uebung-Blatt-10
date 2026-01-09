package h2;

public class Spielstein {
    private int currentRow, currentCol;
    private Spielbrett brett;

    public int getCurrentRow() {
        return currentRow;
    }

    public void setCurrentRow(int currentRow) {
        this.currentRow = currentRow;
    }

    public int getCurrentCol() {
        return currentCol;
    }

    public void setCurrentCol(int currentCol) {
        this.currentCol = currentCol;
    }

    public Spielbrett getBrett() {
        return brett;
    }

    public void setBrett(Spielbrett brett) {
        this.brett = brett;
    }

    public Spielstein(Spielbrett brett,int indexRow, int indexCol) {
        this.currentRow = indexRow;
        this.currentCol = indexCol;
        this.brett = brett;
    }

    public void go (int n){
        int counter = 0;
        while (counter != n){
            if (!(brett.getBrett()[currentRow][currentCol].isBoese()) && !(movesOut())){
                if (brett.getBrett()[currentRow][currentCol].getDirection() == 'U') {
                    this.setCurrentRow(this.getCurrentRow() - 1);
                } else if (brett.getBrett()[currentRow][currentCol].getDirection() == 'D') {
                    this.setCurrentRow(this.getCurrentRow() + 1);
                } else if (brett.getBrett()[currentRow][currentCol].getDirection() == 'L'){
                    this.setCurrentCol(this.getCurrentCol() - 1);
                } else {
                    this.setCurrentCol(this.getCurrentCol() + 1);
                }
            }
            counter++;
        }
    }

    private boolean movesOut () {
        if (brett.getBrett()[currentRow][currentCol].getDirection() == 'U') {
            return ((currentRow - 1) < 0);
        } else if (brett.getBrett()[currentRow][currentCol].getDirection() == 'D') {
            return ((currentRow + 1) >= brett.getDim());
        } else if (brett.getBrett()[currentRow][currentCol].getDirection() == 'L'){
            return ((currentCol - 1) < 0);
        } else {
            return ((currentCol + 1) >= brett.getDim());
        }
    }
}