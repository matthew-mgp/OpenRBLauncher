package kz.chesschicken.openrbl.main;

import java.awt.Frame;
import javax.swing.JFrame;

public class ThreadKiller
extends Thread {
    private Frame findActiveFrame() {
        Frame[] frames;
        for (Frame frame : frames = JFrame.getFrames()) {
            if (!frame.isVisible()) continue;
            return frame;
        }
        return null;
    }

    @Override
    public void run() {
        while (true) {
            if (this.findActiveFrame() == null) {
                System.out.println("No active windows found! Terminating!");
                System.exit(0);
            }
            try {
                Thread.sleep(1000L);
            }
            catch (InterruptedException interruptedException) {
            }
        }
    }
}

