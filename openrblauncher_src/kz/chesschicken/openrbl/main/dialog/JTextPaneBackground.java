package kz.chesschicken.openrbl.main.dialog;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.io.IOException;
import javax.swing.JTextPane;
import javax.swing.UIManager;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.system.OperatingSystem;

public class JTextPaneBackground
extends JTextPane {
    private Image bgImage;

    public JTextPaneBackground() {
        this.loadImage();
    }

    public void loadImage() {
        if (StaticConfig.getInstance().customImage == null || StaticConfig.getInstance().customImage.isEmpty()) {
            this.bgImage = OperatingSystem.getImage("/gui/background.jpg");
        } else {
            try {
                this.bgImage = OperatingSystem.getExternalImage(StaticConfig.getInstance().customImage);
            }
            catch (IOException e) {
                this.bgImage = OperatingSystem.getImage("/gui/background.jpg");
                e.printStackTrace();
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        if (StaticConfig.getInstance().renderImage) {
            this.setForeground(Color.WHITE);
            this.setBackground(new Color(1.0f, 1.0f, 1.0f, 0.01f));
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, this.getWidth(), this.getHeight());
            double imageWidth = this.bgImage.getWidth(null);
            double imageHeight = this.bgImage.getHeight(null);
            double factor = Math.max((double)this.getWidth() / imageWidth, (double)this.getHeight() / imageHeight);
            int width = (int)((double)this.bgImage.getWidth(null) * factor);
            int height = (int)((double)this.bgImage.getHeight(null) * factor);
            g.drawImage(this.bgImage, imageWidth < (double)this.getWidth() ? (int)(((double)this.getWidth() - imageWidth) / 2.0) : 0, imageHeight < (double)this.getHeight() ? (int)(((double)this.getHeight() - imageHeight) / 2.0) : 0, width, height, this);
        } else {
            this.setBackground(UIManager.getColor("TextPane.background"));
            this.setForeground(UIManager.getColor("TextPane.foreground"));
        }
        super.paintComponent(g);
    }
}

