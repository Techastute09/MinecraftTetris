/**GamePanel is embeded in a parent panel, thus easily layout in board
 */
import javax.swing.*;
import java.awt.*;

class MainPanel extends JPanel {
    private GamePanel gamePanel;
    
    public MainPanel(InfoPanel infoPanel) {
        gamePanel = new GamePanel(infoPanel);
        
        setLayout(new BorderLayout());
        //top with a title
        JPanel title = new JPanel();
        
        Color color = new Color(80,80,255);
        title.setBackground(color);
        title.setPreferredSize(new Dimension(200, 20));
        JLabel label = new JLabel("Tetris");
        label.setForeground(Color.WHITE); 
        label.setFont(new Font("Arial", Font.BOLD, 14));
        title.add(label, BorderLayout.NORTH);
        //bottom part
        JPanel bottom = new JPanel();
        bottom.setBackground(color);
        bottom.setPreferredSize(new Dimension(200, 15));
        add(title, BorderLayout.NORTH);
        add(bottom, BorderLayout.SOUTH);
        add(gamePanel, BorderLayout.CENTER);
        
        gamePanel.setFocusable(true);
  }
   public void startGame() {
        gamePanel.startGame();
    }
}