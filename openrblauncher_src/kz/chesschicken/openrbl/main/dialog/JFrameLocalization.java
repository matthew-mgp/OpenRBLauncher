package kz.chesschicken.openrbl.main.dialog;

import javax.swing.JFrame;
import kz.chesschicken.openrbl.main.dialog.IHavePanel;
import org.jetbrains.annotations.Nullable;

public class JFrameLocalization
extends JFrame {
    private IHavePanel panel;

    @Nullable
    public IHavePanel getPanel() {
        return this.panel;
    }

    public void set(IHavePanel panel) {
        this.panel = panel;
        this.add(panel.getPanel());
    }

    public void updateLocalization() {
        if (this.panel != null) {
            this.panel.updateLocals();
        }
    }
}

