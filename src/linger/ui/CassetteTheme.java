package linger.ui;

import javax.swing.*;
import java.awt.*;

public class CRTPanel extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setColor(new Color(0,255,170,12));

        for(int y = 0; y < getHeight(); y += 4) {

            g2.drawLine(
                    0,
                    y,
                    getWidth(),
                    y
            );
        }

        g2.dispose();
    }
}