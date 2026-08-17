/**This is container panel for NextJPanel panel, container style 
 * learned from internet resources and colors are picked up
 */
import javax.swing.*;
import java.awt.*;

class NextBlock extends JPanel {
    private NextJPanel body = new NextJPanel();

    public NextBlock() {
    
        setLayout(new GridBagLayout());

        Color color = new Color(28,  28,  36);
        body.setBackground(color);
        
        add(body);
        setPreferredSize(new Dimension(180, 150));
        body.setPreferredSize(new Dimension(180, 130));
    }
    //colors used for 3D border styles
    private static final Color BG_DARK     = new Color(28,  28,  36);
    //private static final Color BG_ROW_ALT  = new Color(34,  34,  46);
    private static final Color BEVEL_HI    = new Color(170, 190, 255);
    private static final Color BEVEL_MID   = new Color(68,  85,  187);
    private static final Color BEVEL_DARK  = new Color(10,  15,  70);
    private static final Color OUTER_LINE  = new Color(200, 220, 255, 140);
    //private static final Color LABEL_CLR   = new Color(170, 175, 215);
    private static final Color DIVIDER     = new Color(50,  52,  75);
    private static final Color TITLE_CLR   = new Color(235, 235, 245);
    //private static final Color TITLE_SUB   = new Color(110, 115, 160);

    //width, height, etc. for borders
    private static final int BORDER  = 10;
    private static final int BEVEL_N = 7;
    private static final int ARC     = 14;
    private static final int TITLE_H = 30;  
    //private static final int ROW_H   = 25;  
    private static final int PAD_H   = 14; 

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        int W = getWidth(), H = getHeight();
        int ix = BORDER, iy = BORDER;
        int iw = W - BORDER * 2, ih = H - BORDER * 2;

        g.setColor(BEVEL_MID);
        g.fillRoundRect(0, 0, W, H, ARC + BORDER, ARC + BORDER);

        g.setColor(OUTER_LINE);
        g.setStroke(new BasicStroke(1f));
        g.drawRoundRect(0, 0, W - 1, H - 1, ARC + BORDER, ARC + BORDER);

        for (int i = 1; i < BEVEL_N; i++) {
            float t = (float) i / BEVEL_N;
            int bx = i, by = i, bw = W - i * 2, bh = H - i * 2;
            g.setStroke(new BasicStroke(1f));
            g.setColor(blend(BEVEL_HI, BEVEL_MID, t));
            g.drawLine(bx, by, bx + bw, by);
            g.drawLine(bx, by, bx, by + bh);
            g.setColor(blend(BEVEL_MID, BEVEL_DARK, t));
            g.drawLine(bx + bw, by, bx + bw, by + bh);
            g.drawLine(bx, by + bh, bx + bw, by + bh);
        }

        //round rect background
        g.setColor(BG_DARK);
        g.fillRoundRect(ix, iy, iw, ih, ARC, ARC);

        //draw inner shadows
        for (int i = 0; i < 4; i++) {
            g.setColor(new Color(0, 0, 0, Math.max(100 - i * 22, 0)));
            g.setStroke(new BasicStroke(1f));
            g.drawLine(ix + i, iy + i, ix + iw - i, iy + i);
            g.drawLine(ix + i, iy + i, ix + i, iy + ih - i);
            g.setColor(new Color(150, 180, 255, Math.max(55 - i * 12, 0)));
            g.drawLine(ix + iw - i, iy + i,      ix + iw - i, iy + ih - i);
            g.drawLine(ix + i,      iy + ih - i, ix + iw - i, iy + ih - i);
        }

        //draw separator line
        g.setColor(DIVIDER);
        g.setStroke(new BasicStroke(0.5f));
        g.drawLine(ix + PAD_H, iy + TITLE_H - 1, ix + iw - PAD_H, iy + TITLE_H - 1);

        //draw title 
        g.setFont(new Font("Arial", Font.BOLD, 15));
        g.setColor(TITLE_CLR);
        FontMetrics fmT = g.getFontMetrics();
        g.drawString("Next Block", ix + (iw - fmT.stringWidth("Next Block")) / 2, iy + TITLE_H / 2 + 6);

        g.dispose();
    }

    //blend colors
    private static Color blend(Color a, Color b, float t) {
        return new Color(
            clamp((int)(a.getRed()   + (b.getRed()   - a.getRed())   * t)),
            clamp((int)(a.getGreen() + (b.getGreen() - a.getGreen()) * t)),
            clamp((int)(a.getBlue()  + (b.getBlue()  - a.getBlue())  * t))
        );
    }
    
    private static int clamp(int v) { 
        return Math.max(0, Math.min(255, v)); 
    }

    public void drawNext(Piece nextPiece) {
        body.drawNext(nextPiece);
    }
}