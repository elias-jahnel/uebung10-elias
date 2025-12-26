package h1;

public class Grid {

    private Cell[][] gridArray;

    public Cell[][] getGridArray() { return gridArray; }
    public void setGridArray(Cell[][] gridArray) { this.gridArray = gridArray; }

    // Konstruktor: Grid(Cell[] cells, int gridRows, int gridCols)
    public Grid(Cell[] cells, int gridRows, int gridCols) {

        this.gridArray = new Cell[gridRows][gridCols];

        // Alle Zellen erzeugen (mit korrekten Indizes)
        for (int r = 0; r < gridRows; r++) {
            for (int c = 0; c < gridCols; c++) {
                gridArray[r][c] = new Cell(r, c, false);
            }
        }

        // Cells aus Parameterliste als lebendig markieren, wenn im Grid vorhanden
        if (cells != null) {
            for (Cell input : cells) {
                if (input == null) continue;

                int r = input.getIndexRow();
                int c = input.getIndexCol();

                if (r >= 0 && r < gridRows && c >= 0 && c < gridCols) {
                    gridArray[r][c].setAlive(true);
                }
            }
        }

        // Nachbarn zählen + NextGen-Status für alle Zellen setzen
        for (int r = 0; r < gridRows; r++) {
            for (int c = 0; c < gridCols; c++) {
                gridArray[r][c].countLivingNeighbors(gridArray);
            }
        }
    }

    // public void computeNextGen()
    public void computeNextGen() {
        // 1) isAliveNextGen für alle Zellen auf Basis aktueller Generation neu berechnen
        for (int r = 0; r < gridArray.length; r++) {
            for (int c = 0; c < gridArray[0].length; c++) {
                gridArray[r][c].countLivingNeighbors(gridArray);
            }
        }

        // 2) Alive-Status gleichzeitig übernehmen
        for (int r = 0; r < gridArray.length; r++) {
            for (int c = 0; c < gridArray[0].length; c++) {
                gridArray[r][c].setAlive(gridArray[r][c].isAliveNextGen());
            }
        }

        // 3) Für die neue Generation numLivingNeighbors + isAliveNextGen korrekt setzen
        for (int r = 0; r < gridArray.length; r++) {
            for (int c = 0; c < gridArray[0].length; c++) {
                gridArray[r][c].countLivingNeighbors(gridArray);
            }
        }
    }

    // public void computeGeneration(int n)
    public void computeGeneration(int n) {
        for (int i = 0; i < n; i++) {
            computeNextGen();
        }
    }
}
