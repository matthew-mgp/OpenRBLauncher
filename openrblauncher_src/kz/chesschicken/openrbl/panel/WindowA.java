package kz.chesschicken.openrbl.panel;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Insets;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import kz.chesschicken.openrbl.main.dialog.IHavePanel;
import kz.chesschicken.openrbl.main.dialog.ITabImpl;

public class WindowA
implements ITabImpl {
    private JTabbedPane PANEL_TAB;
    private JPanel PANEL_MAIN;

    public WindowA() {
        this.$$$setupUI$$$();
        this.updateLocals();
    }

    @Override
    public JPanel getPanel() {
        return this.PANEL_MAIN;
    }

    @Override
    public void updateLocals() {
        for (int i = 0; i < this.PANEL_TAB.getTabCount(); ++i) {
            Component a = this.PANEL_TAB.getTabComponentAt(i);
            if (!(a instanceof IHavePanel)) continue;
            ((IHavePanel)((Object)a)).updateLocals();
        }
    }

    @Override
    public JTabbedPane getTabsTool() {
        return this.PANEL_TAB;
    }

    private  void $$$setupUI$$$() {
        JTabbedPane jTabbedPane;
        JPanel jPanel;
        this.PANEL_MAIN = jPanel = new JPanel();
        jPanel.setLayout(new GridLayoutManager(1, 1, new Insets(0, 0, 0, 0), -1, -1, false, false));
        this.PANEL_TAB = jTabbedPane = new JTabbedPane();
        jPanel.add((Component)jTabbedPane, new GridConstraints(0, 0, 1, 1, 0, 3, 3, 3, null, new Dimension(200, 200), null));
    }

    public  JComponent $$$getRootComponent$$$() {
        return this.PANEL_MAIN;
    }
}

