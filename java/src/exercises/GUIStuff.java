import javax.swing.*;
import java.awt.*;

void main() {
    JFrame frame = new JFrame("Test Window");
    JPanel panel = new JPanel();
    JButton but = new JButton("Click here");
    panel.add(but);
    panel.setBackground(new Color(10000));
    frame.setLayout(new BorderLayout());
    frame.add(panel, BorderLayout.CENTER);

    frame.setSize(400, 200);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setVisible(true);
}