import javax.swing.*;
import java.awt.*;
//draw the next block piece in the NextBlock panel
public class NextJPanel extends JPanel {
    private Piece piece = null;
    public static final int TILE_SIZE = 22;
 
    @Override
    protected void paintComponent(Graphics g) {
  
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        
        g2.setRenderingHint(
             RenderingHints.KEY_TEXT_ANTIALIASING,
            RenderingHints.VALUE_TEXT_ANTIALIAS_ON
        ); 
        //draw the tile string
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.setColor(new Color(235, 235, 245));
        FontMetrics fmT = g.getFontMetrics();
        g.drawString("Next Block", 5 + (180 - fmT.stringWidth("Next Block")) / 2, 25);
   
        Color color = Color.GRAY;
        int code = piece.getCode();
        if(code == 1) color = Color.MAGENTA;
        if(code == 2) color = Color.CYAN;
        if(code == 3) color = Color.YELLOW;
        if(code == 4) color = new Color(255, 165, 0);
        if(code == 5) color = new Color(185, 80, 245);
        if(code == 6) color = Color.GREEN;
        if(code == 7) color = Color.RED;
      
        int offset = 0;
        if(code == 2 || code == 4) offset = 20;
        if(code == 5) offset = -10;
        
        for(Block b : piece.blocks) {

            int x = piece.pieceX + b.x;
            int y = piece.pieceY + b.y + 4;
            
            drawBlock(g, x * TILE_SIZE - offset, y * TILE_SIZE, TILE_SIZE, color);
        }
    }
    //draw invidual block in a piece
    public void drawBlock(Graphics g, int x, int y, int size, Color color) {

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
    
    public void drawNext(Piece nextPiece) {
        piece = nextPiece;
        repaint();
    }
}