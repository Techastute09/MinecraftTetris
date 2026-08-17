/**kernal class of the tetris game.
 * define game statistics data: removed lines, spawn block pieces,score and level
 * the board keep listening keyboard events and process accordingly.
 * Infopanel class also need to communicate to this class to get statistics data
 * game level and game speed is also implemented in this class 
 */
import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable {

    public static final int TILE_SIZE = 22;
    public boolean downpressed = false;

    private Thread gameThread;

    private Board board;
    private Piece currentPiece = null; //current block piece
    private Piece nextPiece = null; // next block piece
    private InfoPanel infoPanel;

    private int lines = 0;
    private int blocks = 0;
    private int score = 0;
    private int level = 1;
    private JFrame frame;

    public GamePanel(InfoPanel infoPanel) {
        this.infoPanel = infoPanel;
        this.frame = infoPanel.frame;
        
        this.setPreferredSize(new Dimension(220, 440));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        
        //initialize game board
        board = new Board();

        spawnPiece(); //generate new block piece

        //add keyboard events listener
        KeyboardHandler input = new KeyboardHandler(this);
        this.addKeyListener(input);
        this.setFocusable(true);
    }
    
   public void reset() {
        lines = 0;
        blocks = 0;
        score = 0;
        level = 1;
        downpressed = false;
        
        board.clearGrid();
        
        currentPiece = null;
        nextPiece = null;

        infoPanel.setBlock(blocks); //update generated pieces
        infoPanel.setLine(lines); //update removed lines
        infoPanel.setScore(score); //get score by removed lines
        infoPanel.setLevel(level);

        spawnPiece(); //generate new block piece
    }
    public void startGame() {
 
        gameThread = new Thread(this);
        gameThread.start();
    }

    //generate next piece, after current piece is placed, the next piece is used
    private void spawnPiece() {

        int random;
        TetroType[] types = TetroType.values();
        if(nextPiece != null){
            currentPiece = nextPiece;
        }
        else{
            //random generate a new piece, between [0,6]
            random = (int)(Math.random() * types.length);
            currentPiece = new Piece(types[random]);    
        }

        //random generate a new piece
        random = (int)(Math.random() * types.length);
        nextPiece = new Piece(types[random]);
        
        blocks++; //stats blocks
        
        infoPanel.drawNext(nextPiece); //draw the next pience in the info panel
    }

    @Override
    public void run() {
        //keep running and level up if every 10 lines were removed
        //level up and game gradually speed up(reduced sleep time)
        while(gameThread != null) {

            update();
            repaint();
            
            int speed = 65;
            if(level <= 4) 
                speed = 550 - (level - 1) * 40;
            if(level > 4 && level <= 8) 
                speed = 430 - (level - 4) * 30;
            if(level > 8 && level <= 12) 
                speed = 310 - (level - 8) * 20;      
            if(level > 12 && level <= 23) 
                speed = 230 - (level - 12) * 15;
            if(level > 23) speed = 65; //want to challenge speed at 65ms?
  
            int elapsed = 0;
            //determine if DOWN key pressed, then quickly process
            while (elapsed < speed) {
                try {
                    Thread.sleep(10);
                }
                catch(Exception e) {
                    e.printStackTrace();
                }
                
                elapsed += 10;
                
                if(downpressed){
                    downpressed = false;
                    break;
                }
            }
        }
        //game over
    }

    public void update() {

        currentPiece.moveDown();//timeout, move down

        if(!board.isValidPosition(currentPiece)) {
            if(currentPiece.pieceY <= 1){ //reach the top, game is over!
                  try {
                        SwingUtilities.invokeAndWait(() -> {
                            CompleteDialog dialog = new CompleteDialog(frame, score);
                            dialog.setVisible(true);
                    });
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                reset();
                return;
            }
        
            currentPiece.pieceY--;
            infoPanel.setBlock(blocks); //update generated pieces

            board.placePiece(currentPiece);

            int cnt = board.clearLines();//remove full lines
            lines += cnt;
            infoPanel.setLine(lines); //update removed lines
            
            if(cnt == 1) score += 100;
            if(cnt == 2) score += 300;
            if(cnt == 3) score += 500;
            if(cnt > 3) score += 800;
            infoPanel.setScore(score); //get score by removed lines
            level = lines / 10 + 1; //level up every 10 lines removed
            infoPanel.setLevel(level);

            spawnPiece();  //new piece is coming
        }
    }
    //no move down when left or right keys are pressed
    public void updateNoDown() {

       if(!board.isValidPosition(currentPiece)) {
            if(currentPiece.pieceY <= 1){
                  try {
                        SwingUtilities.invokeAndWait(() -> {
                            CompleteDialog dialog = new CompleteDialog(frame, score);
                            dialog.setVisible(true);
                    });
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
 
                reset();
                return;
            }
            
            infoPanel.setBlock(blocks); //update generated pieces
            board.placePiece(currentPiece);

            int cnt = board.clearLines();
            lines += cnt;
            infoPanel.setLine(lines);
            
            if(cnt == 1) score += 100;
            if(cnt == 2) score += 300;
            if(cnt == 3) score += 500;
            if(cnt > 3) score += 800;
            infoPanel.setScore(score);
            level = lines / 10 + 1;
            infoPanel.setLevel(level);

            spawnPiece();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        drawBoard(g);

        drawPiece(g);
    }
    //draw individual block in a piece
    public void drawBlock(Graphics g, int code, int x, int y, int size) {

        Color color = Color.GRAY;

        if(code == 1) color = Color.MAGENTA;
        if(code == 2) color = Color.CYAN;
        if(code == 3) color = Color.YELLOW;
        if(code == 4) color = new Color(255, 165, 0);
        if(code == 5) color = new Color(185, 80, 245);
        if(code == 6) color = Color.GREEN;
        if(code == 7) color = Color.RED;
        
        g.setColor(color);
        g.fillRect(x, y, size, size);

        g.setColor(color.brighter());

        g.drawLine(x, y, x + size - 1, y); // top
        g.drawLine(x, y, x, y + size - 1); // left
 
        g.setColor(color.brighter().brighter());

        g.drawLine(x + 1, y + 1, x + size - 2, y + 1); // top
        g.drawLine(x + 1, y + 1, x + 1, y + size - 2); // left
        
        g.setColor(color.darker());

        g.drawLine(x + size - 1, y,
                x + size - 1, y + size - 1); // right

        g.drawLine(x, y + size - 1,
                x + size - 1, y + size - 1); // bottom

        g.setColor(color.darker().darker());

        g.drawLine(x + size - 2, y + 1,
                x + size - 2, y + size - 2); // right

        g.drawLine(x + 1, y + size - 2,
                x + size - 2, y + size - 2); // bottom
   
    }
    
    //draw game board by grid values
    private void drawBoard(Graphics g) {

      g.setColor(new Color(20,20,180)); 
       for(int row = 0; row < Board.HEIGHT + 1; row++)
            g.drawLine(0, row * TILE_SIZE,Board.WIDTH * TILE_SIZE, row * TILE_SIZE);
               
        for(int col = 0; col < Board.WIDTH + 1; col++)
            g.drawLine(col * TILE_SIZE, 0, col * TILE_SIZE, Board.HEIGHT * TILE_SIZE);
  
        g.setColor(Color.GRAY);

        for(int row = 0; row < Board.HEIGHT; row++) {
            for(int col = 0; col < Board.WIDTH; col++) {
                if(board.grid[row][col] != 0)
                {
                    drawBlock(g,
                        board.grid[row][col],
                        col * TILE_SIZE,
                        row * TILE_SIZE,
                        TILE_SIZE);
                }
            }
        }
   }

    //draw piece by drawing every block
    private void drawPiece(Graphics g) {
        
        int code = currentPiece.getCode();
        
        for(Block b : currentPiece.blocks) {

            int x = currentPiece.pieceX + b.x;
            int y = currentPiece.pieceY + b.y;

            drawBlock(g,
                code,
                x * TILE_SIZE,
                y * TILE_SIZE,
                TILE_SIZE);
             }
    }

    public Piece getCurrentPiece() {
        return currentPiece;
    }

    public Board getBoard() {
        return board;
    }
    
    public void refreshDown() {
        update();
        repaint();
    }
    
    public void refresh() {
        updateNoDown();
        repaint();
    }
}