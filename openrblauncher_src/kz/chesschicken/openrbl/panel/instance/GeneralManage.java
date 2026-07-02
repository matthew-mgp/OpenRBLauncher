package kz.chesschicken.openrbl.panel.instance;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import com.intellij.uiDesigner.core.Spacer;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Insets;
import java.io.File;
import java.io.IOException;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.plaf.FontUIResource;
import javax.swing.text.StyleContext;
import kz.chesschicken.openrbl.main.Main;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.main.dialog.DialogueSystem;
import kz.chesschicken.openrbl.main.dialog.IHavePanel;
import kz.chesschicken.openrbl.main.dialog.JFrameLocalization;
import kz.chesschicken.openrbl.system.OperatingSystem;
import org.jetbrains.annotations.NotNull;

public class GeneralManage
implements IHavePanel {
    private JPanel PANEL_MAIN;
    private JPanel PANEL_L1;
    private JPanel PANEL_L2;
    private JPanel PANEL_L3;
    private JPanel PANEL_L4;
    private JLabel LABEL_PANEL;
    private JLabel LABEL_Q1;
    private JLabel LABEL_Q2;
    private JLabel LABEL_Q3;
    private JLabel LABEL_Q4;
    private JLabel LABEL_Q5;
    private JLabel LABEL_Q6;
    private JButton BUTTON_REVERT;
    private JButton BUTTON_SAVE;
    private JTextField TF_ID;
    private JTextField TF_NAME;
    private JTextField TF_VERSION;
    private JTextField TF_LAUNCHARGS;
    private JTextField NUM_TF_XMS;
    private JTextField NUM_TF_XMX;
    private JButton BUTTON_EXPORT;
    private final JTextField[] FIELDS;

    private void setConfigValues() {
        this.TF_ID.setText(StaticConfig.CURRENT.id);
        this.TF_NAME.setText(StaticConfig.CURRENT.name);
        this.TF_VERSION.setText(StaticConfig.CURRENT.version);
        this.TF_LAUNCHARGS.setText(StaticConfig.CURRENT.launchargs);
        this.NUM_TF_XMS.setText(String.valueOf(StaticConfig.CURRENT.memoryXms));
        this.NUM_TF_XMX.setText(String.valueOf(StaticConfig.CURRENT.memoryXmx));
    }

    boolean checkNumField(@NotNull JTextField field) {
        if (field == null) {
            GeneralManage.$$$reportNull$$$0(0);
        }
        if (field.getText().length() > 0) {
            try {
                Integer.parseInt(field.getText());
                return true;
            }
            catch (NumberFormatException e) {
                return false;
            }
        }
        return false;
    }

    public GeneralManage(JFrameLocalization home) {
        JTextField[] jTextFieldArray = new JTextField[6];
        this.$$$setupUI$$$();
        jTextFieldArray[0] = this.TF_ID;
        jTextFieldArray[1] = this.TF_NAME;
        jTextFieldArray[2] = this.TF_VERSION;
        jTextFieldArray[3] = this.TF_LAUNCHARGS;
        jTextFieldArray[4] = this.NUM_TF_XMS;
        jTextFieldArray[5] = this.NUM_TF_XMS;
        this.FIELDS = jTextFieldArray;
        this.NUM_TF_XMS.setName("NUM_TF_XMS");
        this.NUM_TF_XMX.setName("NUM_TF_XMX");
        this.BUTTON_SAVE.addActionListener(e -> {
            for (JTextField field : this.FIELDS) {
                if (field.getText().length() < 1) {
                    DialogueSystem.throwErrorDialogue(field);
                    return;
                }
                if (field.getName() == null || !field.getName().startsWith("NUM_") || this.checkNumField(field)) continue;
                DialogueSystem.throwErrorDialogue(field);
                return;
            }
            StaticConfig.CURRENT.name = this.TF_NAME.getText();
            StaticConfig.CURRENT.version = this.TF_VERSION.getText();
            StaticConfig.CURRENT.launchargs = this.TF_LAUNCHARGS.getText();
            StaticConfig.CURRENT.memoryXms = Integer.parseInt(this.NUM_TF_XMS.getText());
            StaticConfig.CURRENT.memoryXmx = Integer.parseInt(this.NUM_TF_XMX.getText());
            Main.log("Saving general instance info...");
            DialogueSystem.commitInstanceSaveAction(StaticConfig.CURRENT);
        });
        this.BUTTON_EXPORT.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle(StaticConfig.getLocalization("dialog.save"));
            fileChooser.setFileSelectionMode(0);
            fileChooser.removeChoosableFileFilter(fileChooser.getFileFilter());
            fileChooser.setFileFilter(new FileNameExtensionFilter("ZIP File", "zip"));
            fileChooser.setVisible(true);
            int result = fileChooser.showSaveDialog(home);
            if (result == 0) {
                File file = fileChooser.getSelectedFile();
                if (file == null) {
                    return;
                }
                try {
                    OperatingSystem.packZip(StaticConfig.CURRENT.folder, file);
                }
                catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        });
        this.BUTTON_REVERT.addActionListener(e -> {
            this.setConfigValues();
            home.dispose();
        });
        this.setConfigValues();
        this.updateLocals();
    }

    @Override
    public JPanel getPanel() {
        return this.PANEL_MAIN;
    }

    @Override
    public void updateLocals() {
        ((TitledBorder)this.PANEL_L1.getBorder()).setTitle(StaticConfig.getLocalization("label.manage.instance"));
        ((TitledBorder)this.PANEL_L2.getBorder()).setTitle(StaticConfig.getLocalization("label.manage.running"));
        ((TitledBorder)this.PANEL_L3.getBorder()).setTitle(StaticConfig.getLocalization("label.manage.memory"));
        this.LABEL_PANEL.setText(StaticConfig.getLocalization("label.manage.panel"));
        this.LABEL_Q1.setText(StaticConfig.getLocalization("label.manage.id"));
        this.LABEL_Q2.setText(StaticConfig.getLocalization("label.manage.name"));
        this.LABEL_Q3.setText(StaticConfig.getLocalization("label.manage.version"));
        this.LABEL_Q4.setText(StaticConfig.getLocalization("label.manage.xms"));
        this.LABEL_Q5.setText(StaticConfig.getLocalization("label.manage.xmx"));
        this.LABEL_Q6.setText(StaticConfig.getLocalization("label.manage.launch"));
        this.BUTTON_SAVE.setText(StaticConfig.getLocalization("button.general.save"));
        this.BUTTON_REVERT.setText(StaticConfig.getLocalization("button.general.cancel"));
        this.BUTTON_EXPORT.setText(StaticConfig.getLocalization("button.export"));
    }

    private static  void $$$reportNull$$$0(int n) {
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "field", "kz/chesschicken/openrbl/panel/instance/GeneralManage", "checkNumField"));
    }

    private  void $$$setupUI$$$() {
        JButton jButton;
        JButton jButton2;
        JPanel jPanel;
        JTextField jTextField;
        JLabel jLabel;
        JPanel jPanel2;
        JTextField jTextField2;
        JLabel jLabel2;
        JTextField jTextField3;
        JLabel jLabel3;
        JPanel jPanel3;
        JButton jButton3;
        JTextField jTextField4;
        JTextField jTextField5;
        JLabel jLabel4;
        JLabel jLabel5;
        JTextField jTextField6;
        JLabel jLabel6;
        JPanel jPanel4;
        JLabel jLabel7;
        JPanel jPanel5;
        this.PANEL_MAIN = jPanel5 = new JPanel();
        jPanel5.setLayout(new GridLayoutManager(5, 3, new Insets(5, 5, 5, 5), -1, -1, false, false));
        this.LABEL_PANEL = jLabel7 = new JLabel();
        Font font = this.$$$getFont$$$(null, -1, 20, jLabel7.getFont());
        if (font != null) {
            jLabel7.setFont(font);
        }
        jLabel7.setText("label.manage.panel");
        jPanel5.add((Component)jLabel7, new GridConstraints(0, 0, 1, 2, 8, 0, 0, 0, null, null, null));
        Spacer spacer = new Spacer();
        jPanel5.add((Component)spacer, new GridConstraints(0, 2, 1, 1, 0, 1, 6, 1, null, null, null));
        this.PANEL_L1 = jPanel4 = new JPanel();
        jPanel4.setLayout(new GridLayoutManager(4, 2, new Insets(5, 5, 5, 5), -1, -1, false, false));
        jPanel5.add((Component)jPanel4, new GridConstraints(1, 0, 1, 3, 0, 3, 3, 3, null, null, null));
        jPanel4.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "label.manage.instance", 0, 0, null, null));
        this.LABEL_Q1 = jLabel6 = new JLabel();
        jLabel6.setText("label.manage.id");
        jPanel4.add((Component)jLabel6, new GridConstraints(0, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.TF_ID = jTextField6 = new JTextField();
        jTextField6.setEditable(false);
        jPanel4.add((Component)jTextField6, new GridConstraints(0, 1, 1, 1, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.LABEL_Q2 = jLabel5 = new JLabel();
        jLabel5.setText("label.manage.name");
        jPanel4.add((Component)jLabel5, new GridConstraints(1, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.LABEL_Q3 = jLabel4 = new JLabel();
        jLabel4.setText("label.manage.version");
        jPanel4.add((Component)jLabel4, new GridConstraints(2, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.TF_NAME = jTextField5 = new JTextField();
        jPanel4.add((Component)jTextField5, new GridConstraints(1, 1, 1, 1, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.TF_VERSION = jTextField4 = new JTextField();
        jPanel4.add((Component)jTextField4, new GridConstraints(2, 1, 1, 1, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.BUTTON_EXPORT = jButton3 = new JButton();
        jButton3.setText("button.export");
        jPanel4.add((Component)jButton3, new GridConstraints(3, 0, 1, 1, 0, 1, 3, 0, null, null, null));
        this.PANEL_L3 = jPanel3 = new JPanel();
        jPanel3.setLayout(new GridLayoutManager(2, 2, new Insets(5, 5, 5, 5), -1, -1, false, false));
        jPanel5.add((Component)jPanel3, new GridConstraints(3, 0, 1, 3, 0, 3, 3, 3, null, null, null));
        jPanel3.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "label.manage.memory", 0, 0, null, null));
        this.LABEL_Q4 = jLabel3 = new JLabel();
        jLabel3.setText("label.manage.xms");
        jPanel3.add((Component)jLabel3, new GridConstraints(0, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.NUM_TF_XMS = jTextField3 = new JTextField();
        jPanel3.add((Component)jTextField3, new GridConstraints(0, 1, 1, 1, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.LABEL_Q5 = jLabel2 = new JLabel();
        jLabel2.setText("label.manage.xmx");
        jPanel3.add((Component)jLabel2, new GridConstraints(1, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.NUM_TF_XMX = jTextField2 = new JTextField();
        jPanel3.add((Component)jTextField2, new GridConstraints(1, 1, 1, 1, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.PANEL_L2 = jPanel2 = new JPanel();
        jPanel2.setLayout(new GridLayoutManager(1, 2, new Insets(5, 5, 5, 5), -1, -1, false, false));
        jPanel5.add((Component)jPanel2, new GridConstraints(2, 0, 1, 3, 0, 3, 3, 3, null, null, null));
        jPanel2.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "label.manage.running", 0, 0, null, null));
        this.LABEL_Q6 = jLabel = new JLabel();
        jLabel.setText("label.manage.launch");
        jPanel2.add((Component)jLabel, new GridConstraints(0, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.TF_LAUNCHARGS = jTextField = new JTextField();
        jPanel2.add((Component)jTextField, new GridConstraints(0, 1, 1, 1, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.PANEL_L4 = jPanel = new JPanel();
        jPanel.setLayout(new GridLayoutManager(1, 3, new Insets(5, 5, 5, 5), -1, -1, false, false));
        jPanel5.add((Component)jPanel, new GridConstraints(4, 1, 1, 2, 0, 3, 3, 3, null, null, null));
        Spacer spacer2 = new Spacer();
        jPanel.add((Component)spacer2, new GridConstraints(0, 0, 1, 1, 0, 1, 6, 1, null, null, null));
        this.BUTTON_REVERT = jButton2 = new JButton();
        jButton2.setText("button.general.cancel");
        jPanel.add((Component)jButton2, new GridConstraints(0, 2, 1, 1, 2, 1, 3, 0, null, null, null));
        this.BUTTON_SAVE = jButton = new JButton();
        jButton.setText("button.general.save");
        jPanel.add((Component)jButton, new GridConstraints(0, 1, 1, 1, 2, 1, 3, 0, null, null, null));
        Spacer spacer3 = new Spacer();
        jPanel5.add((Component)spacer3, new GridConstraints(4, 0, 1, 1, 0, 2, 1, 6, null, null, null));
    }

    public  JComponent $$$getRootComponent$$$() {
        return this.PANEL_MAIN;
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

