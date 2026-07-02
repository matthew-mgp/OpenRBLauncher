package kz.chesschicken.openrbl.panel.add;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import com.intellij.uiDesigner.core.Spacer;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Insets;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import kz.chesschicken.openrbl.instance.Dependency;
import kz.chesschicken.openrbl.instance.ModType;
import kz.chesschicken.openrbl.main.Main;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.main.dialog.DialogueSystem;
import kz.chesschicken.openrbl.main.dialog.IHavePanel;
import kz.chesschicken.openrbl.main.dialog.JFrameLocalization;

public class AddLocalJar
implements IHavePanel {
    private JPanel PANEL_MAIN;
    private JPanel PANEL_Q;
    private JLabel LABEL_A1;
    private JTextField TF_SEARCH;
    private JButton BUTTON_SEARCH;
    private JButton BUTTON_APPLY;
    private JTextField TF_NAME;
    private JLabel LABEL_A2;

    private void checkForAcceptance() {
        if (this.TF_SEARCH.getText() == null || this.TF_SEARCH.getText().length() < 1 || this.TF_NAME.getText() == null || this.TF_NAME.getText().length() < 1) {
            this.BUTTON_APPLY.setEnabled(false);
        }
        this.BUTTON_APPLY.setEnabled(this.TF_SEARCH.getText().endsWith(".jar") && this.TF_NAME.getText().matches("^[a-zA-Z0-9_]+"));
    }

    public AddLocalJar(JFrameLocalization home) {
        this.$$$setupUI$$$();
        this.BUTTON_SEARCH.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle(StaticConfig.getLocalization("dialog.localjar"));
            fileChooser.setFileSelectionMode(0);
            fileChooser.setVisible(true);
            fileChooser.removeChoosableFileFilter(fileChooser.getFileFilter());
            fileChooser.addChoosableFileFilter(new FileNameExtensionFilter("Jar File", "jar"));
            int result = fileChooser.showOpenDialog(home);
            if (result == 0) {
                this.TF_SEARCH.setText(fileChooser.getSelectedFile().getAbsolutePath());
            }
        });
        DocumentListener list = new DocumentListener(){

            @Override
            public void insertUpdate(DocumentEvent e) {
                AddLocalJar.this.checkForAcceptance();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                AddLocalJar.this.checkForAcceptance();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                AddLocalJar.this.checkForAcceptance();
            }
        };
        this.TF_NAME.getDocument().addDocumentListener(list);
        this.TF_SEARCH.getDocument().addDocumentListener(list);
        this.BUTTON_APPLY.addActionListener(e -> {
            File file = new File(this.TF_SEARCH.getText());
            if (!file.exists() || file.isDirectory()) {
                JOptionPane.showMessageDialog(home, StaticConfig.getLocalization("error.instance.3"), StaticConfig.getLocalization("title.error"), 0);
                return;
            }
            String safeName = this.TF_NAME.getText().trim().toLowerCase().replaceAll(" ", "_");
            try {
                Files.copy(new File(this.TF_SEARCH.getText()).toPath(), new File(StaticConfig.CURRENT.folder, "local" + File.separatorChar + safeName + ".jar").toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
            catch (IOException e1) {
                e1.printStackTrace();
                JOptionPane.showMessageDialog(home, StaticConfig.getLocalization("error.instance.4") + "\n" + e1.getMessage(), StaticConfig.getLocalization("title.error"), 0);
                return;
            }
            Dependency dependency = new Dependency(ModType.LOCAL_JAR, this.TF_NAME.getText(), StaticConfig.CURRENT.dependencies.size(), true);
            dependency.local_jar = safeName + ".jar";
            Main.log("Adding a local jar to [" + StaticConfig.CURRENT.id + "]...");
            StaticConfig.CURRENT.dependencies.add(dependency);
            DialogueSystem.commitInstanceSaveAction(StaticConfig.CURRENT);
            home.dispose();
        });
        this.updateLocals();
    }

    @Override
    public JPanel getPanel() {
        return this.PANEL_MAIN;
    }

    @Override
    public void updateLocals() {
        ((TitledBorder)this.PANEL_Q.getBorder()).setTitle(StaticConfig.getLocalization("mods.add.localjar"));
        this.LABEL_A1.setText(StaticConfig.getLocalization("mods.label.localjar"));
        this.LABEL_A2.setText(StaticConfig.getLocalization("localjar.name"));
        this.BUTTON_APPLY.setText(StaticConfig.getLocalization("button.general.apply"));
    }

    private  void $$$setupUI$$$() {
        JLabel jLabel;
        JTextField jTextField;
        JButton jButton;
        JButton jButton2;
        JTextField jTextField2;
        JLabel jLabel2;
        JPanel jPanel;
        JPanel jPanel2;
        this.PANEL_MAIN = jPanel2 = new JPanel();
        jPanel2.setLayout(new GridLayoutManager(1, 1, new Insets(0, 0, 0, 0), -1, -1, false, false));
        this.PANEL_Q = jPanel = new JPanel();
        jPanel.setLayout(new GridLayoutManager(3, 3, new Insets(5, 5, 5, 5), -1, -1, false, false));
        jPanel2.add((Component)jPanel, new GridConstraints(0, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        jPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "mods.add.localjar", 0, 0, null, null));
        this.LABEL_A1 = jLabel2 = new JLabel();
        jLabel2.setText("mods.label.localjar");
        jPanel.add((Component)jLabel2, new GridConstraints(0, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.TF_SEARCH = jTextField2 = new JTextField();
        jPanel.add((Component)jTextField2, new GridConstraints(0, 1, 1, 1, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.BUTTON_SEARCH = jButton2 = new JButton();
        jButton2.setText("\ud83d\udd0e");
        jPanel.add((Component)jButton2, new GridConstraints(0, 2, 1, 1, 0, 1, 3, 0, null, null, null));
        JPanel jPanel3 = new JPanel();
        jPanel3.setLayout(new GridLayoutManager(1, 2, new Insets(0, 0, 0, 0), -1, -1, false, false));
        jPanel.add((Component)jPanel3, new GridConstraints(2, 0, 1, 3, 0, 3, 3, 3, null, null, null));
        Spacer spacer = new Spacer();
        jPanel3.add((Component)spacer, new GridConstraints(0, 1, 1, 1, 0, 1, 6, 1, null, null, null));
        this.BUTTON_APPLY = jButton = new JButton();
        jButton.setText("button.general.apply");
        jPanel3.add((Component)jButton, new GridConstraints(0, 0, 1, 1, 0, 1, 3, 0, null, null, null));
        this.TF_NAME = jTextField = new JTextField();
        jPanel.add((Component)jTextField, new GridConstraints(1, 1, 1, 2, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.LABEL_A2 = jLabel = new JLabel();
        jLabel.setText("localjar.name");
        jPanel.add((Component)jLabel, new GridConstraints(1, 0, 1, 1, 8, 0, 0, 0, null, null, null));
    }

    public  JComponent $$$getRootComponent$$$() {
        return this.PANEL_MAIN;
    }
}

