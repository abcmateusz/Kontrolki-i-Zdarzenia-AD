import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Kontrolki extends JFrame {

    public Kontrolki() {
        setTitle("form");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JLabel labelWiek = new JLabel("wiek:");
        JTextField poleWiek = new JTextField(10);
        JCheckBox checkbox = new JCheckBox("regulamin");
        JButton button = new JButton("potwierdz");

        add(labelWiek);
        add(poleWiek);
        add(checkbox);
        add(button);

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int wiek = Integer.parseInt(poleWiek.getText());
                    boolean regulamin = checkbox.isSelected();

                    if (wiek >= 18 && regulamin) {
                        JOptionPane.showMessageDialog(null, "rejstracja udana");
                    } else {
                        JOptionPane.showMessageDialog(null, "wymagany wiek 18 i regulamin");
                    }

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "zly input");
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Kontrolki();
    }
}
