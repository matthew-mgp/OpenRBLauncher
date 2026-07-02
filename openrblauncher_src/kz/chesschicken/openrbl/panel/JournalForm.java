package kz.chesschicken.openrbl.panel;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import com.intellij.uiDesigner.core.Spacer;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.util.Locale;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.plaf.FontUIResource;
import javax.swing.text.StyleContext;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.main.logger.ILoggerPanel;

public class JournalForm
implements ILoggerPanel {
    private JPanel MAIN_PANEL;
    private JButton BUTTON_COPY;
    private JButton BUTTON_CLEAR;
    private JButton BUTTON_OPTIONS;
    private JTextArea OUTPUT_TA;
    private JScrollPane OUTPUT_SP;
    private JPanel PANEL_TOP;

    public JournalForm() {
        this.$$$setupUI$$$();
        this.BUTTON_COPY.addActionListener(e -> Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(this.OUTPUT_TA.getText()), null));
        this.BUTTON_CLEAR.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(this.MAIN_PANEL, StaticConfig.getLocalization("button.dialog"), "OpenRBLauncher alpha-0.5", 0) == 0) {
                this.OUTPUT_TA.setText("");
            }
        });
        this.updateLocals();
    }

    @Override
    public JPanel getPanel() {
        return this.MAIN_PANEL;
    }

    @Override
    public void updateLocals() {
        this.BUTTON_COPY.setToolTipText(StaticConfig.getLocalization("button.logger.copy"));
        this.BUTTON_CLEAR.setToolTipText(StaticConfig.getLocalization("button.logger.clear"));
        this.BUTTON_OPTIONS.setToolTipText(StaticConfig.getLocalization("button.logger.options"));
    }

    @Override
    public JTextArea getTextArea() {
        return this.OUTPUT_TA;
    }

    private  void $$$setupUI$$$() {
        JButton jButton;
        JButton jButton2;
        JButton jButton3;
        JPanel jPanel;
        JTextArea jTextArea;
        JScrollPane jScrollPane;
        JPanel jPanel2;
        this.MAIN_PANEL = jPanel2 = new JPanel();
        jPanel2.setLayout(new GridLayoutManager(2, 4, new Insets(0, 0, 0, 0), -1, -1, false, false));
        this.OUTPUT_SP = jScrollPane = new JScrollPane();
        jPanel2.add((Component)jScrollPane, new GridConstraints(1, 0, 1, 4, 0, 3, 7, 7, null, null, null));
        this.OUTPUT_TA = jTextArea = new JTextArea();
        ((Component)jTextArea).setBackground(new Color(-16777216));
        jTextArea.setEditable(false);
        Font font = this.$$$getFont$$$(null, -1, 14, jTextArea.getFont());
        if (font != null) {
            jTextArea.setFont(font);
        }
        ((Component)jTextArea).setForeground(new Color(-1));
        jTextArea.setLineWrap(true);
        jScrollPane.setViewportView(jTextArea);
        this.PANEL_TOP = jPanel = new JPanel();
        jPanel.setLayout(new GridLayoutManager(1, 4, new Insets(0, 5, 0, 5), -1, -1, false, false));
        jPanel2.add((Component)jPanel, new GridConstraints(0, 0, 1, 4, 0, 3, 3, 3, null, null, null));
        this.BUTTON_COPY = jButton3 = new JButton();
        jButton3.setText("COPY");
        jPanel.add((Component)jButton3, new GridConstraints(0, 0, 1, 1, 0, 0, 3, 0, null, null, null));
        this.BUTTON_CLEAR = jButton2 = new JButton();
        jButton2.setText("CLS");
        jPanel.add((Component)jButton2, new GridConstraints(0, 1, 1, 1, 0, 0, 3, 0, null, null, null));
        this.BUTTON_OPTIONS = jButton = new JButton();
        jButton.setText("OPTS");
        jPanel.add((Component)jButton, new GridConstraints(0, 2, 1, 1, 0, 0, 3, 0, null, null, null));
        Spacer spacer = new Spacer();
        jPanel.add((Component)spacer, new GridConstraints(0, 3, 1, 1, 0, 1, 6, 1, null, null, null));
    }

    public  JComponent $$$getRootComponent$$$() {
        return this.MAIN_PANEL;
    }

    private  Font $$$getFont$$$(String string, int n, int n2, Font font) {
        Font font2;
        if (font == null) {
            return null;
        }
        String string2 = string == null ? font.getName() : ((font2 = new Font(string, 0, 10)).canDisplay('a') && font2.canDisplay('1') ? string : font.getName());
        Font font3 = new Font(string2, n >= 0 ? n : font.getStyle(), n2 >= 0 ? n2 : font.getSize());
        boolean bl = System.getProperty("os.name", "").toLowerCase(Locale.ENGLISH).startsWith("mac");
        Font font4 = bl ? new Font(font3.getFamily(), font3.getStyle(), font3.getSize()) : new StyleContext().getFont(font3.getFamily(), font3.getStyle(), font3.getSize());
        return font4 instanceof FontUIResource ? font4 : new FontUIResource(font4);
    }
}

