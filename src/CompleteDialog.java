/**This class implements a dialog when game is over! After you 
 * finished the game(failed finally), this dialog allow to input
 * your initials and record your scores, only top 10 records will
 * be saved to scores.csv and only top 5 records will be showed 
 * on the board. Some colors and lines were used to build interface
 * style and appearence effects.
 */
 
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

public class CompleteDialog extends JDialog {

    private String initials = "";
    private JLabel initialsLabel;
    private final int score;
    private JPanel panel;

    //constructor with game score
    public CompleteDialog(Frame owner, int score) {
        super(owner, "New High Score", true);
        this.score = score;

        setUndecorated(true);  
        setBackground(new Color(0, 0, 0, 0)); 
        initUI();
        pack();
        setLocationRelativeTo(owner);
    }

    private void initUI() {
       
            panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2.setColor(new Color(45, 45, 45));
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 24, 24));
                
                g2.setColor(new Color(100, 100, 100));
                g2.setStroke(new BasicStroke(2f));
                g2.draw(new RoundRectangle2D.Float(1, 1, getWidth() - 2, getHeight() - 2, 24, 24));
                g2.dispose();
            }
        };
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(32, 40, 32, 40));

        JLabel titleLabel = new JLabel("YOUR SCORE!");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial Black", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Show the game score
        JLabel scoreLabel = new JLabel(String.format("%,d", score));
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setFont(new Font("Arial Black", Font.BOLD, 36));
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        //input panel with some effects
        JLabel promptLabel = new JLabel("ENTER YOUR INITIALS:");
        promptLabel.setForeground(new Color(200, 200, 200));
        promptLabel.setFont(new Font("Arial", Font.BOLD, 14));
        promptLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel inputPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.BLACK);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
                g2.dispose();
            }
        };
        inputPanel.setOpaque(false);
        inputPanel.setPreferredSize(new Dimension(140, 52));
        inputPanel.setMaximumSize(new Dimension(140, 52));
        inputPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        inputPanel.setLayout(new GridBagLayout());

        initialsLabel = new JLabel("_");
        initialsLabel.setForeground(Color.WHITE);
        initialsLabel.setFont(new Font("Arial Black", Font.BOLD, 28));
        inputPanel.add(initialsLabel);

        //create ok button
        JButton okButton = new JButton("OK & Exit") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                //smooth, different colors
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color bg = getModel().isPressed()
                        ? new Color(100, 100, 100)
                        : new Color(140, 140, 140);
                g2.setColor(bg);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
                g2.setColor(Color.WHITE);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), x, y);
                g2.dispose();
            }
        };
        
        JButton restartButton = new JButton("Replay") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                //smooth, different colors
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color bg = getModel().isPressed()
                        ? new Color(100, 100, 100)
                        : new Color(140, 140, 140);
                g2.setColor(bg);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
                g2.setColor(Color.WHITE);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), x, y);
                g2.dispose();
            }
        };        
        okButton.setFont(new Font("Arial Black", Font.BOLD, 14));
        okButton.setPreferredSize(new Dimension(80, 30));
        okButton.setMaximumSize(new Dimension(80, 30));
        okButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        okButton.setContentAreaFilled(false);
        okButton.setBorderPainted(false);
        okButton.setFocusPainted(false);
        okButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        okButton.addActionListener(e -> onOk()); //add event listener

        restartButton.setFont(new Font("Arial Black", Font.BOLD, 14));
        restartButton.setPreferredSize(new Dimension(80, 30));
        restartButton.setMaximumSize(new Dimension(80, 30));
        restartButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        restartButton.setContentAreaFilled(false);
        restartButton.setBorderPainted(false);
        restartButton.setFocusPainted(false);
        restartButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        restartButton.addActionListener(e -> onRestart()); //add event listener

        //listen key events, save score or prompt if ENTER pressed
        panel.setFocusable(true);
        panel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                char c = e.getKeyChar();
                if (Character.isLetter(c) && initials.length() < 3) {
                    initials += Character.toUpperCase(c);
                    updateInitialsDisplay();
                } else if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE && !initials.isEmpty()) {
                    initials = initials.substring(0, initials.length() - 1);
                    updateInitialsDisplay();
                } else if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    onOk();
                }
            }
        });

        //layout all the elements in the panel
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(scoreLabel);
        panel.add(Box.createVerticalStrut(16));
        panel.add(promptLabel);
        panel.add(Box.createVerticalStrut(12));
        panel.add(inputPanel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(okButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(restartButton);        

        setContentPane(panel);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                panel.requestFocusInWindow();
            }
        });
    }

    private void updateInitialsDisplay() {
        String display = initials.isEmpty() ? "_" : initials;
        initialsLabel.setText(display);
    }

    //ok is pressed and handle input
    private void onOk() {
        
        if (initials.isEmpty()) {//if input box is empty
            JOptionPane.showMessageDialog(this, "Please input your initials", "Prompt", JOptionPane.WARNING_MESSAGE);
            panel.requestFocusInWindow();
            return;
        }
        
        //save the initials,score, and time to scores.csv
        String initials = getInitials();
        ScoreManager sm = new ScoreManager();
        sm.save(initials, score);
  
        System.out.println("Save score:" + score + ", Initials:" + initials);
        System.exit(0);
    }

    //replay is pressed and handle input
    private void onRestart() {
        
        if (initials.isEmpty()) {//if input box is empty
            JOptionPane.showMessageDialog(this, "Please input your initials", "Prompt", JOptionPane.WARNING_MESSAGE);
            panel.requestFocusInWindow();
            return;
        }
        
        String initials = getInitials();
        ScoreManager sm = new ScoreManager();
        sm.save(initials, score);
        
        System.out.println("Save score:" + score + ", Initials:" + initials);
        dispose();
    }
      
    public String getInitials(){
        return initials;
    }
}