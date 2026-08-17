import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

/**
 * statistics — Score / Level / Lines / Blocks
 *
 * usage：
 *   StatsPanel panel = new StatsPanel();
 *   panel.setScore(12800);
 *   panel.setLevel(3);
 *   panel.setLines(7);
 *   panel.setBlocks(42);
 */
public class StatsPanel extends JPanel {

    private static final Color BG_DARK    = new Color(28,  28,  36); 
    private static final Color BG_ROW_ALT = new Color(34,  34,  46);
    private static final Color BEVEL_HI   = new Color(170, 190, 255);
    private static final Color BEVEL_MID  = new Color(68,  85,  187);
    private static final Color BEVEL_DARK = new Color(10,  15,  70);
    private static final Color OUTER_LINE = new Color(200, 220, 255, 140); 
    private static final Color LABEL_CLR  = new Color(180, 185, 220);
    //private static final Color VALUE_CLR  = new Color(255, 220, 80);
    private static final Color DIVIDER    = new Color(50,  52,  75);
    //private static final Color INNER_SHADOW = new Color(0, 0, 0, 100);
    //private static final Color INNER_HI    = new Color(150, 180, 255, 60);

    //set 3D border and row height, etc.
    private static final int BORDER   = 10; 
    private static final int BEVEL_N  = 7;
    private static final int ARC      = 14;
    private static final int PAD_H    = 12;
    private static final int ROW_H    = 30;
    private static final int ROWS     = 4;

    //initial game statistics values
    private int score  = 0;
    private int level  = 1;
    private int lines  = 0;
    private int blocks = 0;

    public void setScore(int v)  { score  = v; repaint(); }
    public void setLevel(int v)  { level  = v; repaint(); }
    public void setLines(int v)  { lines  = v; repaint(); }
    public void setBlocks(int v) { blocks = v; repaint(); }

    public StatsPanel() {
        setOpaque(false);
        int totalW = 160 + BORDER * 2;
        int totalH = ROW_H * ROWS + BORDER * 2 + 4;
        setPreferredSize(new Dimension(totalW, totalH));
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,      RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);

        int W = getWidth(), H = getHeight();
        int ix = BORDER, iy = BORDER;   
        int iw = W - BORDER * 2; 
        int ih = H - BORDER * 2; 

        g.setColor(BEVEL_MID);
        g.fillRoundRect(0, 0, W, H, ARC + BORDER, ARC + BORDER);

        g.setColor(OUTER_LINE);
        g.setStroke(new BasicStroke(1f));
        g.drawRoundRect(0, 0, W - 1, H - 1, ARC + BORDER, ARC + BORDER);

        for (int i = 1; i < BEVEL_N; i++) {
            float t = (float) i / BEVEL_N;
            int bx = i, by = i, bw = W - i * 2, bh = H - i * 2;
            g.setColor(blend(BEVEL_HI, BEVEL_MID, t));
            g.setStroke(new BasicStroke(1f));
            g.drawLine(bx, by, bx + bw, by);
            g.drawLine(bx, by, bx, by + bh);
            g.setColor(blend(BEVEL_MID, BEVEL_DARK, t));
            g.drawLine(bx + bw, by, bx + bw, by + bh);
            g.drawLine(bx, by + bh, bx + bw, by + bh);
        }

        g.setColor(BG_DARK);
        g.fillRoundRect(ix, iy, iw, ih, ARC, ARC);

        for (int i = 0; i < 4; i++) {
            int a = 100 - i * 22;
            g.setColor(new Color(0, 0, 0, Math.max(a, 0)));
            g.drawLine(ix + i, iy + i, ix + iw - i, iy + i);   // 上
            g.drawLine(ix + i, iy + i, ix + i, iy + ih - i);   // 左
            g.setColor(new Color(150, 180, 255, Math.max(55 - i * 12, 0)));
            g.drawLine(ix + iw - i, iy + i, ix + iw - i, iy + ih - i); // 右
            g.drawLine(ix + i, iy + ih - i, ix + iw - i, iy + ih - i); // 下
        }

        String[] labels = {"Score", "Level", "Lines", "Blocks"};
        int[] values = {score, level, lines, blocks};

        for (int row = 0; row < ROWS; row++) {
            int rowY = iy + row * ROW_H;

            if (row % 2 == 1) {
                Shape clip = new RoundRectangle2D.Float(ix, iy, iw, ih, ARC, ARC);
                g.setClip(clip);
                g.setColor(BG_ROW_ALT);
                g.fillRect(ix, rowY, iw, ROW_H);
                g.setClip(null);
            }

            //separator lines
            if (row > 0) {
                g.setColor(DIVIDER);
                g.setStroke(new BasicStroke(0.5f));
                g.drawLine(ix + PAD_H, rowY, ix + iw - PAD_H, rowY);
            }

            int cy = rowY + ROW_H / 2;

            //left vertical line
            Color accent = rowAccent(row);
            g.setColor(accent);
            g.fillRoundRect(ix + 6, cy - 10, 3, 20, 3, 3);

            //draw label
            g.setFont(new Font("Arial", Font.BOLD, 12));
            g.setColor(LABEL_CLR);
            g.drawString(labels[row], ix + PAD_H, cy + 4);

            //draw score
            g.setFont(new Font("Courier New", Font.BOLD, 16));
            g.setColor(accent.brighter());
            String val = labels[row].equals("Score")
                    ? String.format("%,d", values[row])
                    : String.valueOf(values[row]);
            FontMetrics fm = g.getFontMetrics();
            g.drawString(val, ix + iw - fm.stringWidth(val) - PAD_H, cy + fm.getAscent() / 2 - 2);
        }

        g.dispose();
    }

    private static Color rowAccent(int row) {
        return switch (row) {
            case 0 -> new Color(250, 199, 117);  // gold — Score
            case 1 -> new Color(110, 200, 255);  // blue — Level
            case 2 -> new Color(110, 210, 140);  // green — Lines
            case 3 -> new Color(255, 140, 140);  // red — Blocks
            default -> LABEL_CLR;
        };
    }

    private static Color blend(Color a, Color b, float t) {
        return new Color(
            clamp((int)(a.getRed()   + (b.getRed()   - a.getRed())   * t)),
            clamp((int)(a.getGreen() + (b.getGreen() - a.getGreen()) * t)),
            clamp((int)(a.getBlue()  + (b.getBlue()  - a.getBlue())  * t))
        );
    }

    private static int clamp(int v) { return Math.max(0, Math.min(255, v)); }
}