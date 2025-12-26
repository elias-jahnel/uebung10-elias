package h1;

public class Cell {

    private int indexRow;
    private int indexCol;
    private boolean alive;
    private int numLivingNeighbors;
    private boolean isAliveNextGen;

    // Konstruktor 1 (wie gefordert)
    public Cell(int indexRow, int indexCol, boolean alive) {
        this.indexRow = indexRow;
        this.indexCol = indexCol;
        this.alive = alive;
        this.numLivingNeighbors = 0;
        this.isAliveNextGen = false;
    }

    // Konstruktor 2 (wie gefordert)
    public Cell(int indexRow, int indexCol) {
        this(indexRow, indexCol, false);
    }

    // Getter/Setter (wie gefordert)
    public int getIndexRow() { return indexRow; }
    public void setIndexRow(int indexRow) { this.indexRow = indexRow; }

    public int getIndexCol() { return indexCol; }
    public void setIndexCol(int indexCol) { this.indexCol = indexCol; }

    public boolean isAlive() { return alive; }
    public void setAlive(boolean alive) { this.alive = alive; }

    public int getNumLivingNeighbors() { return numLivingNeighbors; }
    public void setNumLivingNeighbors(int numLivingNeighbors) { this.numLivingNeighbors = numLivingNeighbors; }

    public boolean isAliveNextGen() { return isAliveNextGen; }
    public void setAliveNextGen(boolean aliveNextGen) { isAliveNextGen = aliveNextGen; }

    // public, void, Name: countLivingNeighbors, Param: Cell[][] gridArray
    public void countLivingNeighbors(Cell[][] gridArray) {
        int count = 0;

        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {

                if (dr == 0 && dc == 0) continue; // nicht die Zelle selbst

                int r = this.indexRow + dr;
                int c = this.indexCol + dc;

                if (r >= 0 && r < gridArray.length && c >= 0 && c < gridArray[0].length) {
                    if (gridArray[r][c].isAlive()) {
                        count++;
                    }
                }
            }
        }

        this.numLivingNeighbors = count;
        decideNextStatus();
    }

    // private, void, Name: decideNextStatus, keine Parameter
    private void decideNextStatus() {
        if (this.alive) {
            // Überleben nur bei 2 oder 3 Nachbarn
            this.isAliveNextGen = (this.numLivingNeighbors == 2 || this.numLivingNeighbors == 3);
        } else {
            // Fortpflanzung nur bei genau 3 Nachbarn
            this.isAliveNextGen = (this.numLivingNeighbors == 3);
        }
    }
}
