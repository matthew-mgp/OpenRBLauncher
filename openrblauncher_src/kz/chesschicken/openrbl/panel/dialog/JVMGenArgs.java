package kz.chesschicken.openrbl.panel.dialog;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import com.intellij.uiDesigner.core.Spacer;
import java.awt.Component;
import java.awt.Font;
import java.awt.Insets;
import java.util.Locale;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.plaf.FontUIResource;
import javax.swing.text.StyleContext;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.main.dialog.IHavePanel;
import kz.chesschicken.openrbl.main.dialog.JFrameLocalization;

public class JVMGenArgs
implements IHavePanel {
    private JPanel MAIN_PANEL;
    private JPanel PANEL_SELECT;
    private JRadioButton RB_VERSION1;
    private JRadioButton RB_VERSION2;
    private JTextArea TEXTAREA_SHOWCASE;
    private JButton BUTTON_OK;
    private JButton BUTTON_CANCEL;
    private JLabel LABEL_INFO0;
    private JLabel LABEL_INFO1;
    private JLabel LABEL_INFO2;
    private JScrollPane SCROLL_SHOWCASE;

    public JVMGenArgs(JFrameLocalization frame, JTextArea target) {
        this.$$$setupUI$$$();
        ButtonGroup bg = new ButtonGroup();
        bg.add(this.RB_VERSION1);
        bg.add(this.RB_VERSION2);
        this.RB_VERSION1.addActionListener(l -> this.update_rb1("jvmargs.tenelia"));
        this.RB_VERSION2.addActionListener(l -> this.update_rb1("jvmargs.g1gc"));
        this.BUTTON_OK.addActionListener(e -> {
            target.setText(this.TEXTAREA_SHOWCASE.getText());
            frame.dispose();
        });
        this.RB_VERSION1.setSelected(true);
        this.BUTTON_CANCEL.addActionListener(e -> frame.dispose());
        this.updateLocals();
        this.update_rb1("jvmargs.tenelia");
    }

    @Override
    public JPanel getPanel() {
        return this.MAIN_PANEL;
    }

    @Override
    public void updateLocals() {
        this.LABEL_INFO0.setText(StaticConfig.getLocalization("label.genjvm.info"));
        this.LABEL_INFO1.setText(StaticConfig.getLocalization("label.genjvm.select"));
        this.LABEL_INFO2.setText(StaticConfig.getLocalization("label.genjvm.showcase"));
        this.RB_VERSION1.setText(StaticConfig.getLocalization("radiobutton.genjvm.version1"));
        this.RB_VERSION2.setText(StaticConfig.getLocalization("radiobutton.genjvm.version2"));
        this.BUTTON_OK.setText(StaticConfig.getLocalization("button.general.ok"));
        this.BUTTON_CANCEL.setText(StaticConfig.getLocalization("button.general.cancel"));
    }

    private void update_rb1(String data) {
        this.TEXTAREA_SHOWCASE.setText(StaticConfig.getDefaultArgument("jvmargs.unlock") + " " + StaticConfig.getDefaultArgument(data));
    }

    private  void $$$setupUI$$$() {
        JTextArea jTextArea;
        JScrollPane jScrollPane;
        JButton jButton;
        JButton jButton2;
        JLabel jLabel;
        JRadioButton jRadioButton;
        JRadioButton jRadioButton2;
        JPanel jPanel;
        JLabel jLabel2;
        JLabel jLabel3;
        JPanel jPanel2;
        this.MAIN_PANEL = jPanel2 = new JPanel();
        jPanel2.setLayout(new GridLayoutManager(5, 4, new Insets(5, 5, 5, 5), -1, -1, false, false));
        this.LABEL_INFO0 = jLabel3 = new JLabel();
        Font font = this.$$$getFont$$$(null, -1, 16, jLabel3.getFont());
        if (font != null) {
            jLabel3.setFont(font);
        }
        jLabel3.setText("label.genjvm.info");
        jPanel2.add((Component)jLabel3, new GridConstraints(0, 0, 1, 4, 8, 0, 0, 0, null, null, null));
        this.LABEL_INFO1 = jLabel2 = new JLabel();
        jLabel2.setText("label.genjvm.select");
        jPanel2.add((Component)jLabel2, new GridConstraints(1, 0, 1, 4, 8, 0, 0, 0, null, null, null));
        this.PANEL_SELECT = jPanel = new JPanel();
        jPanel.setLayout(new GridLayoutManager(3, 1, new Insets(0, 0, 0, 0), -1, -1, false, false));
        jPanel2.add((Component)jPanel, new GridConstraints(2, 0, 2, 1, 0, 3, 3, 3, null, null, null));
        this.RB_VERSION1 = jRadioButton2 = new JRadioButton();
        jRadioButton2.setText("radiobutton.genjvm.version1");
        jPanel.add((Component)jRadioButton2, new GridConstraints(0, 0, 1, 1, 8, 0, 3, 0, null, null, null));
        Spacer spacer = new Spacer();
        jPanel.add((Component)spacer, new GridConstraints(2, 0, 1, 1, 0, 2, 1, 6, null, null, null));
        this.RB_VERSION2 = jRadioButton = new JRadioButton();
        jRadioButton.setText("radiobutton.genjvm.version2");
        jPanel.add((Component)jRadioButton, new GridConstraints(1, 0, 1, 1, 8, 0, 3, 0, null, null, null));
        this.LABEL_INFO2 = jLabel = new JLabel();
        jLabel.setText("label.genjvm.showcase");
        jPanel2.add((Component)jLabel, new GridConstraints(2, 1, 1, 3, 8, 0, 0, 0, null, null, null));
        this.BUTTON_CANCEL = jButton2 = new JButton();
        jButton2.setText("button.general.cancel");
        jPanel2.add((Component)jButton2, new GridConstraints(4, 3, 1, 1, 0, 1, 3, 0, null, null, null));
        this.BUTTON_OK = jButton = new JButton();
        jButton.setText("button.general.ok");
        jPanel2.add((Component)jButton, new GridConstraints(4, 2, 1, 1, 0, 1, 3, 0, null, null, null));
        this.SCROLL_SHOWCASE = jScrollPane = new JScrollPane();
        jPanel2.add((Component)jScrollPane, new GridConstraints(3, 1, 1, 3, 0, 3, 7, 7, null, null, null));
        this.TEXTAREA_SHOWCASE = jTextArea = new JTextArea();
        jTextArea.setEditable(false);
        jTextArea.setLineWrap(true);
        jTextArea.setWrapStyleWord(true);
        jScrollPane.setViewportView(jTextArea);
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

