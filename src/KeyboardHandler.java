import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.Toolkit;
//keyboard event listeners, monitor if left,right,up and down keys pressed
public class KeyboardHandler extends KeyAdapter {

    private GamePanel game;

    public KeyboardHandler(GamePanel game) {
        this.game = game;
    }

    @Override
    public void keyPressed(KeyEvent e) {

        Piece piece = game.getCurrentPiece();
        Board board = game.getBoard();
        Toolkit.getDefaultToolkit().beep();

        switch(e.getKeyCode()) {

            case KeyEvent.VK_LEFT: //left key pressed, move left

                piece.moveLeft();

                if(!board.isValidPosition(piece)) {
                    piece.moveRight();
                }
                game.refresh();
                break;

            case KeyEvent.VK_RIGHT: //right key pressed, move right

                piece.moveRight();

                if(!board.isValidPosition(piece)) {
                    piece.moveLeft();
                }
                game.refresh();
                break;

            case KeyEvent.VK_DOWN: //down key pressed, down speeding

                game.downpressed = true;
                if(!board.isValidPosition(piece)) {
                    piece.pieceY--;
                }
                game.refreshDown();
                break;

            case KeyEvent.VK_UP: //up key pressed, clockwise rotate piece

                piece.rotateClockwise();

                if(!board.isValidPosition(piece)) {

                    for(int i = 0; i < 3; i++) {
                        piece.rotateClockwise();
                    }
                }
                game.refresh();
                break;
        }
    }
}