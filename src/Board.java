/**define the whole tetris board, the board is
 * represented by a 2D grid, where 0 refers to 
 * empty grid blocks and non-zeors represent blocks 
 * with different colors indicated by its' values
 */
public class Board {
    //classical tetris board size
    public static final int WIDTH = 10;
    public static final int HEIGHT = 20;

    public int[][] grid;

    public Board() {

        grid = new int[HEIGHT][WIDTH];
    }
    //determine if the position of piece moving is valid
    //any small block in a piece should be valid
    public boolean isValidPosition(Piece piece) {

        for(Block b : piece.blocks) {

            int x = piece.pieceX + b.x;
            int y = piece.pieceY + b.y;

            if(x < 0 || x >= WIDTH) {
                return false;
            }

            if(y >= HEIGHT) {
                return false;
            }

            if(y >= 0 && grid[y][x] != 0) {
                return false;
            }
        }

        return true;
    }
    //piece positions were passed to grid
    public void placePiece(Piece piece) {

        for(Block b : piece.blocks) {

            int x = piece.pieceX + b.x;
            int y = piece.pieceY + b.y;

            if(y >= 0) {
                //remain the value of a piece
                grid[y][x] = piece.getCode();
            }
        }
    }

    //determine if a row is full, then remove the row from the grid
    public int clearLines() {

        int count = 0;
        for(int row = HEIGHT - 1; row >= 0; row--) {

            boolean full = true;

            for(int col = 0; col < WIDTH; col++) {

                if(grid[row][col] == 0) {
                    full = false;
                    break;
                }
            }

            if(full) {

                removeLine(row);
                count++;
                row++;
            }
        }
        return count;
    }

    //scan the whole grid and remove the full rows
    private void removeLine(int row) {

        for(int r = row; r > 0; r--) {

            for(int c = 0; c < WIDTH; c++) {

                grid[r][c] = grid[r - 1][c];
            }
        }

        for(int c = 0; c < WIDTH; c++) {
            grid[0][c] = 0;
        }
    }
    
    //clear the whole grid
    public void clearGrid() {

        for(int row = HEIGHT - 1; row >= 0; row--) {
          for(int col = 0; col < WIDTH; col++) {
                grid[row][col] = 0;
            }
        }
    }
}