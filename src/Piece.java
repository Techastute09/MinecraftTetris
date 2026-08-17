/**This class defines 7 piece shapes and its movement.
 *Those are classical tetris shapes and defined by relative 
 *grid coordinates, the new shape comes from top center position
 */
import java.util.ArrayList;

public class Piece {

    private int code = 0;
    public ArrayList<Block> blocks;

    public int pieceX;
    public int pieceY;

    public TetroType type;

    public Piece(TetroType type) {

        this.type = type;

        blocks = new ArrayList<>();

        pieceX = 4;
        pieceY = -1;

        createShape(type);
    }

    private void createShape(TetroType type) {

        switch(type) {

            case T:
                blocks.add(new Block(-1, 0));
                blocks.add(new Block(0, 0));
                blocks.add(new Block(1, 0));
                blocks.add(new Block(0, 1));
                code = 1; //code to define different colors in grid
                break;

            case I:
                blocks.add(new Block(-1, 0));
                blocks.add(new Block(0, 0));
                blocks.add(new Block(1, 0));
                blocks.add(new Block(2, 0));
                code = 2;
                break;

            case O:
                blocks.add(new Block(0, 0));
                blocks.add(new Block(1, 0));
                blocks.add(new Block(0, 1));
                blocks.add(new Block(1, 1));
                code = 3;
                break;

            case L:
                blocks.add(new Block(0, -1));
                blocks.add(new Block(0, 0));
                blocks.add(new Block(0, 1));
                blocks.add(new Block(1, 1));
                code = 4;
                break;

            case J:
                blocks.add(new Block(0, -1));
                blocks.add(new Block(0, 0));
                blocks.add(new Block(0, 1));
                blocks.add(new Block(-1, 1));
                code = 5;
                break;

            case S:
                blocks.add(new Block(0, 0));
                blocks.add(new Block(1, 0));
                blocks.add(new Block(-1, 1));
                blocks.add(new Block(0, 1));
                code = 6;
                break;

            case Z:
                blocks.add(new Block(-1, 0));
                blocks.add(new Block(0, 0));
                blocks.add(new Block(0, 1));
                blocks.add(new Block(1, 1));
                code = 7;
                break;
        }
    }

    public void moveLeft() {
        pieceX--;
    }

    public void moveRight() {
        pieceX++;
    }

    public void moveDown() {
        pieceY++;
    }

    public void rotateClockwise() {

        if(type == TetroType.O) {
            return;
        }
        //90 degree clockwise rotation
        for(Block b : blocks) {

            int temp = b.x;

            b.x = b.y;
            b.y = -temp;
        }
    }
    
    public int getCode() {
        return code;
    }
}