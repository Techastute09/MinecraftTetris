/**Main program of Tetris game.
 *This program uses a lot of Java Swing class and methods to draw Graphics.
 *As project required, This main(Myprogram) class set everything up and get 
 *it running. Several other classes work as Canvas for drawing stuff.
 *We also used ArrayList in Piece.java, List in ScoreManager.java, and 2D
 * array in board grid. 
 * 
 * How to play:
 * After start the program, mouse click to focus on the game window.
 * LEFR Key--move left
 * RIGHT Key--move right
 * DOWN key--move down(speed up blockdrop)
 * UP Key--clockwise rotate
 * 
 * enjoy and have a fun!!
 */
import javax.swing.*;
import java.awt.*;

public class MyProgram {
    public static void main(String[] args) {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
 
        PlayBGM bgm = new PlayBGM();
        bgm.play("resources/tetris.wav", true);

        //container frame       
        JFrame frame = new JFrame("Tetris");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.setResizable(false);
        frame.setLayout(new BorderLayout());

        // left panel--board left border
        Color color = new Color(80,80,255);
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(color);

        // right panel--this will contain MainPanel panel
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BorderLayout());
        rightPanel.setBackground(Color.BLACK);
        
        //this panel contains left part and right part(InfoPanel)
        JPanel left = new JPanel();
        left.setBackground(color);
        rightPanel.add(left, BorderLayout.WEST);
        InfoPanel info = new InfoPanel();
        rightPanel.add(info, BorderLayout.EAST);
        info.setFrame(frame);
        
        //center game panel
        MainPanel mainPanel = new MainPanel(info);

        //final layout, CENTER part is MainPanel game board
        frame.add(leftPanel, BorderLayout.WEST);
        frame.add(mainPanel, BorderLayout.CENTER);
        frame.add(rightPanel, BorderLayout.EAST);
     
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        //mainPanel.setFocusable(true);
        //mainPanel.requestFocusInWindow();   
        mainPanel.startGame();
        bgm.stop();
    }
}