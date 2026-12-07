package tracy.sorting;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class BarPanel extends JPanel {

    private int[] array = new int[0];
    private int highlightA = -1;
    private int highlightB = -1;

    public void updateBars(int[] array, int highlightA, int highlightB) {
        this.array = array;
        this.highlightA = highlightA;
        this.highlightB = highlightB;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (array == null || array.length == 0) {
            return;
        }

        int pad = 20;
        int drawW = Math.max(100, getWidth() - pad * 2);
        int drawH = Math.max(80, getHeight() - pad * 2 - 20);
        int slotW = drawW / array.length;
        int barW = Math.max(8, slotW - 6);
        int maxVal = Arrays.stream(array).max().orElse(100);

        for (int i = 0; i < array.length; i++) {
            int barH = (int) (((double) array[i] / maxVal) * drawH);
            int x = pad + i * slotW + (slotW - barW) / 2;
            int y = getHeight() - pad - barH;

            g2.setColor((i == highlightA || i == highlightB)
                ? new Color(220, 70, 70)
                : new Color(60, 130, 220));
            g2.fillRect(x, y, barW, barH);

            g2.setColor(Color.DARK_GRAY);
            g2.drawRect(x, y, barW, barH);

            g2.setColor(Color.BLACK);
            String label = String.valueOf(array[i]);
            int textW = g2.getFontMetrics().stringWidth(label);
            g2.drawString(label, x + (barW - textW) / 2, y - 5);
        }
    }
}