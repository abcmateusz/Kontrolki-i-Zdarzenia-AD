import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

public class Zdarzenia extends JFrame {
    private JTextArea logarea;
    private Map<Character, Integer> keycountmap = new HashMap<>();

    public Zdarzenia() {
        super("loger");
        setLayout(new BorderLayout());

        logarea = new JTextArea();
        logarea.setEditable(false);
        JScrollPane scrollpane = new JScrollPane(logarea);
        add(scrollpane, BorderLayout.CENTER);

        JButton clearbutton = new JButton("wyczysc logi");
        clearbutton.addActionListener(e -> logarea.setText(""));
        add(clearbutton, BorderLayout.SOUTH);

        logarea.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                logarea.append("kliknieto w: " + e.getX() + ", " + e.getY() + "\n");
            }
        });

        logarea.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                keycountmap.put(c, keycountmap.getOrDefault(c, 0) + 1);
                logarea.append("wpisano: " + c + " (" + keycountmap.get(c) + ")\n");
            }
            @Override public void keyPressed(KeyEvent e) {}
            @Override public void keyReleased(KeyEvent e) {}
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int result = JOptionPane.showConfirmDialog(null, "zamknac aplikacje?", "zamknac aplikacje?", JOptionPane.YES_NO_OPTION);
                if (result == JOptionPane.YES_OPTION) {
                    dispose();
                    System.exit(0);
                }
            }
        });

        setSize(500, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Zdarzenia();
    }
}