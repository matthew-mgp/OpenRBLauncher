package kz.chesschicken.openrbl.main.logger;

import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import kz.chesschicken.openrbl.main.dialog.DialogueSystem;
import kz.chesschicken.openrbl.main.dialog.JFrameLocalization;
import kz.chesschicken.openrbl.main.logger.ILoggerPanel;
import kz.chesschicken.openrbl.main.logger.InputStreamCapture;
import kz.chesschicken.openrbl.panel.JournalForm;

public class SystemLogger {
    public boolean isVisible = false;
    private JFrameLocalization CURRENT_FRAME;
    private ILoggerPanel loggerPanel;
    private static SystemLogger INSTANCE;

    public synchronized void start() {
        this.loggerPanel = new JournalForm();
        this.isVisible = true;
        this.CURRENT_FRAME = new JFrameLocalization();
        this.CURRENT_FRAME.set(this.loggerPanel);
        this.CURRENT_FRAME.setMinimumSize(new Dimension(500, 500));
        this.CURRENT_FRAME.setBounds(15, 15, 500, 500);
        this.CURRENT_FRAME.setTitle("OpenRBLauncher-Journal");
        this.CURRENT_FRAME.setIconImage(DialogueSystem.getImageIcon());
        this.CURRENT_FRAME.setVisible(true);
        this.CURRENT_FRAME.addWindowListener(new WindowAdapter(){

            @Override
            public void windowClosed(WindowEvent e) {
                SystemLogger.getInstance().stop();
            }
        });
        this.queueString("[STDOUT-ONLY] Starting logger panel...");
    }

    public synchronized void stop() {
        this.isVisible = false;
        this.CURRENT_FRAME.dispose();
        this.CURRENT_FRAME = null;
        this.loggerPanel = null;
    }

    public void queueString(String s) {
        if (this.isVisible) {
            this.loggerPanel.getTextArea().append(s + "\n");
        }
    }

    public static SystemLogger getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new SystemLogger();
        }
        return INSTANCE;
    }

    static {
        System.setOut(new InputStreamCapture(System.out));
        System.setErr(new InputStreamCapture(System.err));
    }
}

