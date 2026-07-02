package kz.chesschicken.openrbl.main.logger;

import javax.swing.JTextArea;
import kz.chesschicken.openrbl.main.dialog.IHavePanel;

public interface ILoggerPanel
extends IHavePanel {
    public JTextArea getTextArea();
}

