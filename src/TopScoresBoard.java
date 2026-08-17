import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.util.List;

/**
 * Top Scores Board
 *
 * usage：
 *   List<ScoreEntry> list...
 *   TopScoresBoard panel = new TopScoresBoard(list);
 */
public class TopScoresBoard extends JPanel {

    private static final Color BG_DARK     = new Color(28,  28,  36);
    private static final Color BG_ROW_ALT  = new Color(34,  34,  46);
    private static final Color BEVEL_HI    = new Color(170, 190, 255);
    private static final Color BEVEL_MID   = new Color(68,  85,  187);
    private static final Color BEVEL_DARK  = new Color(10,  15,  70);
    private static final Color OUTER_LINE  = new Color(200, 220, 255, 140);
    private static final Color LABEL_CLR   = new Color(170, 175, 215);
    private static final Color DIVIDER     = new Color(50,  52,  75);
    private static final Color TITLE_CLR   = new Color(235, 235, 245);
    private static final Color TITLE_SUB   = new Color(110, 115, 160);

    private static final Color[] ACCENTS = {
        new Color(250, 199, 117),  // gold
        new Color(200, 200, 210),  // silver
        new Color(205, 140,  90),  // bronze
        new Color(110, 200, 255),  // blue
        new Color(110, 210, 140),  // green
    };
    // badge color
    private static final Color[] BADGE_BG = {
        new Color(250, 199, 117, 50),
        new Color(200, 200, 210, 50),
        new Color(205, 140,  90, 50),
        new Color(68,  85,  187, 50),
        new Color(68,  85,  187, 50),
    };

    private static final int BORDER  = 10;
    private static final int BEVEL_N = 7;
    private static final int ARC     = 14;
    private static final int TITLE_H = 30; 
    private static final int ROW_H   = 25; 
    private static final int PAD_H   = 14;

    private final List<ScoreEntry> entries;
    private final int maxScore;
    //private static final DateTimeFormatter DT_FMT =
    //        DateTimeFormatter.ofPattern("MM-dd HH:mm");

    public TopScoresBoard(List<ScoreEntry> entries) {
        this.entries  = entries;
        this.maxScore = entries.get(0).score;
        setOpaque(false);

        //only show top 5 records
        int rows  = Math.min(entries.size(), 5);
        int totalW = 240 + BORDER * 2;
        int totalH = TITLE_H + ROW_H * rows + BORDER * 2;
        setPreferredSize(new Dimension(totalW, totalH));
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,      RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
        g.setRenderingHint(RenderingHints.KEY_RENDERING,         RenderingHints.VALUE_RENDER_QUALITY);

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

        g.setColor(BG_DARK);
        g.fillRoundRect(ix, iy, iw, ih, ARC, ARC);

        for (int i = 0; i < 4; i++) {
            g.setColor(new Color(0, 0, 0, Math.max(100 - i * 22, 0)));
            g.setStroke(new BasicStroke(1f));
            g.drawLine(ix + i, iy + i, ix + iw - i, iy + i);
            g.drawLine(ix + i, iy + i, ix + i, iy + ih - i);
            g.setColor(new Color(150, 180, 255, Math.max(55 - i * 12, 0)));
            g.drawLine(ix + iw - i, iy + i, ix + iw - i, iy + ih - i);
            g.drawLine(ix + i, iy + ih - i, ix + iw - i, iy + ih - i);
        }

        g.setColor(DIVIDER);
        g.setStroke(new BasicStroke(0.5f));
        g.drawLine(ix + PAD_H, iy + TITLE_H - 1, ix + iw - PAD_H, iy + TITLE_H - 1);

        //draw trophy icon
        int trophyX = ix + PAD_H + 2, trophyY = iy + TITLE_H / 2 - 8;
        g.setColor(ACCENTS[0]);
        g.fillRoundRect(trophyX,     trophyY + 2,  14, 10, 4, 4);
        g.fillRect(trophyX + 5,      trophyY + 12, 4,  4); 
        g.fillRect(trophyX + 3,      trophyY + 16, 8,  2); 
     
        g.setColor(new Color(255, 255, 255, 60));
        g.fillRect(trophyX + 2, trophyY + 3,  4,  4);

        //draw label
        g.setFont(new Font("Arial", Font.BOLD, 15));
        g.setColor(TITLE_CLR);
        FontMetrics fmT = g.getFontMetrics();
        g.drawString("Top Scores", ix + (iw - fmT.stringWidth("Top Scores")) / 2, iy + TITLE_H / 2 + 6);

        //secondary label
        g.setFont(new Font("Arial", Font.PLAIN, 10));
        g.setColor(TITLE_SUB);
        String sub = "Best " + Math.min(entries.size(), 5);
        g.drawString(sub, ix + iw - g.getFontMetrics().stringWidth(sub) - PAD_H,
                     iy + TITLE_H / 2 + 6);

        //draw each row
        int maxRows = Math.min(entries.size(), 5);
        for (int row = 0; row < maxRows; row++) {
            ScoreEntry e   = entries.get(row);
            Color accent   = ACCENTS[row % ACCENTS.length];
            Color badgeBg  = BADGE_BG[row % BADGE_BG.length];

            int rowY = iy + TITLE_H + row * ROW_H;
            int cy   = rowY + ROW_H / 2;

            if (row % 2 == 1) {
                Shape clip = new RoundRectangle2D.Float(ix, iy, iw, ih, ARC, ARC);
                g.setClip(clip);
                g.setColor(BG_ROW_ALT);
                g.fillRect(ix, rowY, iw, ROW_H);
                g.setClip(null);
            }

            if (row > 0) {
                g.setColor(DIVIDER);
                g.setStroke(new BasicStroke(0.5f));
                g.drawLine(ix + PAD_H, rowY, ix + iw - PAD_H, rowY);
            }

            g.setColor(accent);
            g.fillRoundRect(ix + 6, cy - 10, 3, 20, 3, 3);

            int badgeR = 11;
            int badgeX = ix + PAD_H + 8;
            g.setColor(badgeBg);
            g.fillOval(badgeX - badgeR, cy - badgeR, badgeR * 2, badgeR * 2);
            g.setColor(accent);
            g.setStroke(new BasicStroke(1f));
            g.drawOval(badgeX - badgeR, cy - badgeR, badgeR * 2, badgeR * 2);
            g.setFont(new Font("Arial", Font.BOLD, 10));
            FontMetrics fmB = g.getFontMetrics();
            String rankStr = String.valueOf(row + 1);
            g.drawString(rankStr, badgeX - fmB.stringWidth(rankStr) / 2,
                         cy + fmB.getAscent() / 2 - 1);

            int nameX = badgeX + badgeR + 6;
            g.setFont(new Font("Arial", Font.BOLD, 13));
            g.setColor(accent);
            g.drawString(e.initials, nameX, cy + 5);

            String dtStr = e.datetime;
            g.setFont(new Font("Arial", Font.PLAIN, 11));
            g.setColor(LABEL_CLR);
            //FontMetrics fmD = g.getFontMetrics();
            int dtX = nameX + 30;
            g.drawString(dtStr, dtX, cy + 5);

            //draw progress percentage line
            int barLeft  = dtX;
            int barRight = ix + iw - PAD_H - 60;
            int barW     = barRight - barLeft;
            int barY     = cy + 10;
            if (barW > 20) {
                g.setColor(new Color(50, 52, 75));
                g.fillRoundRect(barLeft, barY, barW, 3, 3, 3);
                int fill = maxScore > 0 ? (int)((double) e.score / maxScore * barW) : 0;
                if (fill > 0) {
                    g.setColor(new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 180));
                    g.fillRoundRect(barLeft, barY, fill, 3, 3, 3);
                }
            }

            g.setFont(new Font("Courier New", Font.BOLD, 14));
            g.setColor(accent.brighter());
            String scoreStr = String.format("%,d", e.score);
            FontMetrics fmS = g.getFontMetrics();
            g.drawString(scoreStr, ix + iw - fmS.stringWidth(scoreStr) - PAD_H, cy + 5);
        }

        g.dispose();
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