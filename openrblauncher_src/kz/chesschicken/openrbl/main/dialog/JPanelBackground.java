package kz.chesschicken.openrbl.main.dialog;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;

public class JPanelBackground
extends JPanel {
    private final BufferedImage bgImage;

    public JPanelBackground(BufferedImage a) {
        this.bgImage = a;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (this.bgImage != null) {
            g.drawImage(this.bgImage, 0, 0, null);
        }
    }
}

