/**Info panel display the game information in the right part
 * NORTH: next block; CENTER: top scores board; SOUTH: stats panel
 */
import javax.swing.*;
import java.awt.*;

import java.util.List;

class InfoPanel extends JPanel {
    private StatsPanel scorePanel = new StatsPanel();
    private NextBlock nextPanel = new NextBlock();
    private TopScoresBoard topScores;
    public JFrame frame;

    public InfoPanel() {
        setLayout(new BorderLayout());

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);
        add(scorePanel, BorderLayout.SOUTH);//Stats panel
        
        add(nextPanel, BorderLayout.NORTH);//next block panel
        
        ScoreManager sm = new ScoreManager();
        List<ScoreEntry> list = sm.load();
        topScores = new TopScoresBoard(list);
        //read scores.csv and display top scores
        add(topScores, BorderLayout.CENTER);
    }
    //set values for stats panel
    public void setScore(int score) {
        scorePanel.setScore(score);
    }

    public void setLevel(int level) {
        scorePanel.setLevel(level);
    }
    
    public void setLine(int lines) {
        scorePanel.setLines(lines);
    }
    
    public void setBlock(int blocks) {
        scorePanel.setBlocks(blocks);
    }
    
    public void setFrame(JFrame frame) {
        this.frame = frame;
    }
    //draw next piece
    public void drawNext(Piece nextPiece) {
        nextPanel.drawNext(nextPiece);
    }
}