package tetris;

public class Grid {

    private char[][] grid;
    private int width;
    private int height;

    private Integer[][] piece;
    private int rotation = 0;

    // ✅ use 2D offsets instead of 1D
    private int offsetRow = 0;
    private int offsetCol = 0;

    public void initializeGrid(int width, int height) {
        this.width = width;
        this.height = height;

        grid = new char[height][width];
        clearGrid();
    }

    public void setPiece(Integer[][] piece) {
        this.piece = piece;
        this.rotation = 0;

        // reset position
        this.offsetRow = 0;
        this.offsetCol = 0;

        draw();
    }

    // ================= MOVEMENTS =================

    public void left() {
        offsetCol--;
    }

    public void right() {
        offsetCol++;
    }

    public void down() {
        offsetRow++;
        draw();
    }

    public void rotate() {
        rotation = (rotation + 1) % piece.length;
    }

    // ================= DRAW =================

    private void draw() {
        clearGrid();

        for (int pos : piece[rotation]) {

            // base position inside the piece
            int baseRow = Math.floorDiv(pos, width);
            int baseCol = Math.floorMod(pos, width);

            // apply offsets
            int row = baseRow + offsetRow;

            // ✅ wrap horizontally
            int col = (baseCol + offsetCol) % width;
            if (col < 0) col += width;

            // only draw if inside vertical bounds
            if (row >= 0 && row < height) {
                grid[row][col] = '0';
            }
        }

        printGrid();
        System.out.println();
    }

    private void clearGrid() {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                grid[i][j] = '-';
            }
        }
    }

    public void printGrid() {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }
}