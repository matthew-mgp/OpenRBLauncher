package kz.chesschicken.openrbl.panel.instance;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Insets;
import java.io.File;
import java.util.Locale;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.plaf.FontUIResource;
import javax.swing.text.StyleContext;
import kz.chesschicken.openrbl.main.Main;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.main.dialog.DialogueSystem;
import kz.chesschicken.openrbl.main.dialog.IHavePanel;
import kz.chesschicken.openrbl.main.dialog.JFrameLocalization;
import kz.chesschicken.openrbl.panel.dialog.JVMGenArgs;
import kz.chesschicken.openrbl.system.JavaVersion;

public class JavaSelection
implements IHavePanel {
    private JRadioButton RB_DEFAULT;
    private JRadioButton RB_CUSTOM;
    private JCheckBox CB_USEPREPARED;
    private JTextField TF_CUSTOM;
    private JButton BUTTON_SELECTJAVA;
    private JLabel LABEL_TOOL;
    private JLabel LABEL_DESC1;
    private JLabel LABEL_DESC2;
    private JLabel LABEL_JVMARGS;
    private JLabel LABEL_DESC4;
    private JPanel PANEL_CUSTOM;
    private JPanel PANEL_JVMOPTIONS;
    private JPanel MAIN_PANEL;
    private JPanel PANEL_DIALOG;
    private JButton BUTTON_TESTJAVA;
    private JLabel LABEL_TESTRESULT;
    private JTextArea TEXTAREA_TESTRESULT;
    private JButton BUTTON_SAVE;
    private JButton BUTTON_CANCEL;
    private JTextArea TEXTAREA_CURJAVAINFO;
    private JTextArea TEXTAREA_JVMARGS;
    private JButton BUTTON_GEN_DEFAULT;
    private JScrollPane SCROOL_CURJAVAINFO;
    private JScrollPane SCROLL_JVMARGS;
    private JScrollPane SCROLL_TESTRESULT;
    private JPanel PANEL_AUTOJAVA;
    private byte test$1 = (byte)-1;

    private void javajvmargs_update() {
        for (Component component : this.PANEL_JVMOPTIONS.getComponents()) {
            if (component instanceof JCheckBox) continue;
            component.setEnabled(this.CB_USEPREPARED.isSelected());
        }
        this.TEXTAREA_JVMARGS.setEnabled(this.CB_USEPREPARED.isSelected());
    }

    private void javatest_update(byte result, String consume1) {
        this.test$1 = result;
        switch (this.test$1) {
            case 1: {
                this.LABEL_TESTRESULT.setText(StaticConfig.getLocalization("label.jsp.test1") + " " + StaticConfig.getLocalization("jsp.testerror"));
                break;
            }
            case 0: {
                this.LABEL_TESTRESULT.setText(StaticConfig.getLocalization("label.jsp.test1") + " " + StaticConfig.getLocalization("jsp.testsuccess").replace("$PLACEHOLDER", consume1));
            }
        }
    }

    private void jsp_update() {
        for (Component component : this.PANEL_CUSTOM.getComponents()) {
            component.setEnabled(this.RB_CUSTOM.isSelected());
        }
        this.TEXTAREA_TESTRESULT.setEnabled(this.RB_CUSTOM.isSelected());
        this.LABEL_DESC1.setEnabled(this.RB_DEFAULT.isSelected());
        this.TEXTAREA_CURJAVAINFO.setEnabled(this.RB_DEFAULT.isSelected());
    }

    private void setConfigValues() {
        this.RB_DEFAULT.setSelected(StaticConfig.CURRENT.useAuto);
        this.RB_CUSTOM.setSelected(!StaticConfig.CURRENT.useAuto);
        this.CB_USEPREPARED.setSelected(StaticConfig.CURRENT.useJVMArgs);
        this.TF_CUSTOM.setText(StaticConfig.CURRENT.javaPath);
        this.TEXTAREA_JVMARGS.setText(StaticConfig.CURRENT.jvmargs);
    }

    public JavaSelection(JFrameLocalization home) {
        this.$$$setupUI$$$();
        ButtonGroup bg = new ButtonGroup();
        bg.add(this.RB_DEFAULT);
        bg.add(this.RB_CUSTOM);
        this.setConfigValues();
        this.CB_USEPREPARED.addActionListener(i -> this.javajvmargs_update());
        this.RB_DEFAULT.addActionListener(e -> this.jsp_update());
        this.RB_CUSTOM.addActionListener(e -> this.jsp_update());
        this.BUTTON_CANCEL.addActionListener(e -> {
            this.setConfigValues();
            home.dispose();
        });
        this.BUTTON_SELECTJAVA.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle(StaticConfig.getLocalization("dialog.selectjava"));
            fileChooser.setFileSelectionMode(1);
            fileChooser.setVisible(true);
            int result = fileChooser.showOpenDialog(home);
            if (result == 0) {
                this.TF_CUSTOM.setText(fileChooser.getSelectedFile().getAbsolutePath());
            }
        });
        this.BUTTON_SAVE.addActionListener(e -> {
            if (!(this.TF_CUSTOM.getText() != null && this.TF_CUSTOM.getText().length() >= 1 || this.RB_DEFAULT.isSelected())) {
                JOptionPane.showMessageDialog(home, StaticConfig.getLocalization("error.instance.2"), StaticConfig.getLocalization("title.error"), 0);
                return;
            }
            StaticConfig.CURRENT.useAuto = this.RB_DEFAULT.isSelected();
            StaticConfig.CURRENT.useJVMArgs = this.CB_USEPREPARED.isSelected();
            StaticConfig.CURRENT.javaPath = this.TF_CUSTOM.getText();
            StaticConfig.CURRENT.jvmargs = this.TEXTAREA_JVMARGS.getText();
            Main.log("Saving (Java parameters) results...");
            DialogueSystem.commitInstanceSaveAction(StaticConfig.CURRENT);
        });
        this.BUTTON_TESTJAVA.addActionListener(e -> {
            this.TEXTAREA_TESTRESULT.setText("");
            this.TEXTAREA_TESTRESULT.append("Test started...\n");
            if (this.TF_CUSTOM.getText().length() < 1) {
                this.TEXTAREA_TESTRESULT.append("Achtung! Text field is empty!\nAborting...");
                this.javatest_update((byte)1, null);
                return;
            }
            File file = new File(this.TF_CUSTOM.getText());
            if (!file.exists() || !file.isDirectory()) {
                this.TEXTAREA_TESTRESULT.append("Achtung! Directory not found!\nAborting...");
                this.javatest_update((byte)1, null);
                return;
            }
            File file1 = new File(file, "bin/java");
            this.TEXTAREA_TESTRESULT.append("Still WIP, wait for next update...");
        });
        this.BUTTON_GEN_DEFAULT.addActionListener(e -> DialogueSystem.runCenterDialog(DialogueSystem.generateEasyDialogue(a -> new JVMGenArgs((JFrameLocalization)a, this.TEXTAREA_JVMARGS), StaticConfig.getLocalization("title.genjvm")), false));
        this.updateLocals();
        this.javajvmargs_update();
        this.jsp_update();
        this.TEXTAREA_CURJAVAINFO.setText(JavaVersion.generateDefaultJavaVersionInfo());
        this.LABEL_TESTRESULT.setText(StaticConfig.getLocalization("label.jsp.test1") + " waiting...");
    }

    @Override
    public JPanel getPanel() {
        return this.MAIN_PANEL;
    }

    @Override
    public void updateLocals() {
        this.CB_USEPREPARED.setText(StaticConfig.getLocalization("checkbutton.jsp.commonjvmargs"));
        this.LABEL_TOOL.setText(StaticConfig.getLocalization("label.jsp.panel"));
        this.RB_DEFAULT.setText(StaticConfig.getLocalization("radiobutton.jsp.default"));
        this.RB_CUSTOM.setText(StaticConfig.getLocalization("radiobutton.jsp.custom"));
        this.LABEL_DESC1.setText(StaticConfig.getLocalization("label.jsp.desc1"));
        this.LABEL_DESC2.setText(StaticConfig.getLocalization("label.jsp.desc2"));
        this.LABEL_DESC4.setText(StaticConfig.getLocalization("label.jsp.textareajvmargs"));
        this.LABEL_JVMARGS.setText(StaticConfig.getLocalization("label.jsp.jvmargs"));
        this.BUTTON_TESTJAVA.setText(StaticConfig.getLocalization("button.jsp.testjava"));
        this.BUTTON_GEN_DEFAULT.setText(StaticConfig.getLocalization("button.jsp.genjvmargs"));
        this.BUTTON_SAVE.setText(StaticConfig.getLocalization("button.general.save"));
        this.BUTTON_CANCEL.setText(StaticConfig.getLocalization("button.general.cancel"));
    }

    private  void $$$setupUI$$$() {
        JTextArea jTextArea;
        JScrollPane jScrollPane;
        JLabel jLabel;
        JPanel jPanel;
        JButton jButton;
        JButton jButton2;
        JPanel jPanel2;
        JLabel jLabel2;
        JLabel jLabel3;
        JRadioButton jRadioButton;
        JRadioButton jRadioButton2;
        JTextArea jTextArea2;
        JScrollPane jScrollPane2;
        JButton jButton3;
        JLabel jLabel4;
        JCheckBox jCheckBox;
        JPanel jPanel3;
        JTextArea jTextArea3;
        JScrollPane jScrollPane3;
        JLabel jLabel5;
        JButton jButton4;
        JLabel jLabel6;
        JButton jButton5;
        JTextField jTextField;
        JPanel jPanel4;
        JPanel jPanel5;
        this.MAIN_PANEL = jPanel5 = new JPanel();
        jPanel5.setLayout(new GridLayoutManager(9, 1, new Insets(5, 5, 5, 5), -1, -1, false, false));
        this.PANEL_CUSTOM = jPanel4 = new JPanel();
        jPanel4.setLayout(new GridLayoutManager(4, 2, new Insets(5, 5, 5, 5), -1, -1, false, false));
        jPanel5.add((Component)jPanel4, new GridConstraints(5, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        this.TF_CUSTOM = jTextField = new JTextField();
        jPanel4.add((Component)jTextField, new GridConstraints(1, 0, 1, 1, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.BUTTON_SELECTJAVA = jButton5 = new JButton();
        jButton5.setText("\ud83d\udd0e");
        jPanel4.add((Component)jButton5, new GridConstraints(1, 1, 1, 1, 8, 0, 3, 0, null, null, null));
        this.LABEL_DESC2 = jLabel6 = new JLabel();
        jLabel6.setText("label.jsp.desc2");
        jPanel4.add((Component)jLabel6, new GridConstraints(0, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.BUTTON_TESTJAVA = jButton4 = new JButton();
        jButton4.setText("button.jsp.testjava");
        jPanel4.add((Component)jButton4, new GridConstraints(2, 1, 1, 1, 0, 1, 3, 0, null, null, null));
        this.LABEL_TESTRESULT = jLabel5 = new JLabel();
        jLabel5.setText("label.jsp.test1");
        jPanel4.add((Component)jLabel5, new GridConstraints(2, 0, 1, 1, 0, 0, 0, 0, null, null, null));
        this.SCROLL_TESTRESULT = jScrollPane3 = new JScrollPane();
        jPanel4.add((Component)jScrollPane3, new GridConstraints(3, 0, 1, 2, 0, 3, 7, 7, null, null, null));
        this.TEXTAREA_TESTRESULT = jTextArea3 = new JTextArea();
        jTextArea3.setEditable(false);
        jTextArea3.setLineWrap(false);
        jTextArea3.setWrapStyleWord(false);
        jScrollPane3.setViewportView(jTextArea3);
        this.PANEL_JVMOPTIONS = jPanel3 = new JPanel();
        jPanel3.setLayout(new GridLayoutManager(3, 2, new Insets(5, 5, 5, 5), -1, -1, false, false));
        jPanel5.add((Component)jPanel3, new GridConstraints(7, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        this.CB_USEPREPARED = jCheckBox = new JCheckBox();
        jCheckBox.setText("checkbutton.jsp.commonjvmargs");
        jPanel3.add((Component)jCheckBox, new GridConstraints(0, 0, 1, 1, 8, 0, 3, 0, null, null, null));
        this.LABEL_DESC4 = jLabel4 = new JLabel();
        jLabel4.setText("label.jsp.textareajvmargs");
        jPanel3.add((Component)jLabel4, new GridConstraints(1, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.BUTTON_GEN_DEFAULT = jButton3 = new JButton();
        jButton3.setText("button.jsp.genjvmargs");
        jPanel3.add((Component)jButton3, new GridConstraints(0, 1, 1, 1, 0, 1, 3, 0, null, null, null));
        this.SCROLL_JVMARGS = jScrollPane2 = new JScrollPane();
        jPanel3.add((Component)jScrollPane2, new GridConstraints(2, 0, 1, 2, 0, 3, 7, 7, null, null, null));
        this.TEXTAREA_JVMARGS = jTextArea2 = new JTextArea();
        jTextArea2.setLineWrap(true);
        jTextArea2.setWrapStyleWord(true);
        jScrollPane2.setViewportView(jTextArea2);
        this.RB_DEFAULT = jRadioButton2 = new JRadioButton();
        jRadioButton2.setText("radiobutton.jsp.default");
        jPanel5.add((Component)jRadioButton2, new GridConstraints(1, 0, 1, 1, 8, 0, 3, 0, null, null, null));
        this.RB_CUSTOM = jRadioButton = new JRadioButton();
        jRadioButton.setText("radiobutton.jsp.custom");
        jPanel5.add((Component)jRadioButton, new GridConstraints(4, 0, 1, 1, 8, 0, 3, 0, null, null, null));
        this.LABEL_JVMARGS = jLabel3 = new JLabel();
        jLabel3.setText("label.jsp.jvmargs");
        jPanel5.add((Component)jLabel3, new GridConstraints(6, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.LABEL_TOOL = jLabel2 = new JLabel();
        Font font = this.$$$getFont$$$(null, -1, 20, jLabel2.getFont());
        if (font != null) {
            jLabel2.setFont(font);
        }
        jLabel2.setText("label.jsp.panel");
        jPanel5.add((Component)jLabel2, new GridConstraints(0, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.PANEL_DIALOG = jPanel2 = new JPanel();
        jPanel2.setLayout(new GridLayoutManager(1, 2, new Insets(0, 5, 5, 5), -1, -1, false, false));
        jPanel5.add((Component)jPanel2, new GridConstraints(8, 0, 1, 1, 4, 2, 3, 3, null, null, null));
        this.BUTTON_SAVE = jButton2 = new JButton();
        jButton2.setText("button.general.save");
        jPanel2.add((Component)jButton2, new GridConstraints(0, 0, 1, 1, 2, 1, 3, 0, null, null, null));
        this.BUTTON_CANCEL = jButton = new JButton();
        jButton.setText("button.general.cancel");
        jPanel2.add((Component)jButton, new GridConstraints(0, 1, 1, 1, 2, 1, 3, 0, null, null, null));
        this.PANEL_AUTOJAVA = jPanel = new JPanel();
        jPanel.setLayout(new GridLayoutManager(2, 1, new Insets(5, 5, 5, 5), -1, -1, false, false));
        jPanel5.add((Component)jPanel, new GridConstraints(2, 0, 2, 1, 0, 3, 3, 3, null, null, null));
        this.LABEL_DESC1 = jLabel = new JLabel();
        jLabel.setText("label.jsp.desc1");
        jPanel.add((Component)jLabel, new GridConstraints(0, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.SCROOL_CURJAVAINFO = jScrollPane = new JScrollPane();
        jPanel.add((Component)jScrollPane, new GridConstraints(1, 0, 1, 1, 0, 3, 7, 7, null, null, null));
        this.TEXTAREA_CURJAVAINFO = jTextArea = new JTextArea();
        jTextArea.setEditable(false);
        jTextArea.setLineWrap(false);
        jTextArea.setWrapStyleWord(false);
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

