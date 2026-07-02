package kz.chesschicken.openrbl.panel.add;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import com.intellij.uiDesigner.core.Spacer;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import kz.chesschicken.openrbl.instance.Dependency;
import kz.chesschicken.openrbl.instance.MavenRepos;
import kz.chesschicken.openrbl.instance.ModType;
import kz.chesschicken.openrbl.main.Main;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.main.dialog.DialogueSystem;
import kz.chesschicken.openrbl.main.dialog.IHavePanel;
import kz.chesschicken.openrbl.main.dialog.JFrameLocalization;

public class AddMavenDependency
implements IHavePanel {
    private JPanel PANEL_MAIN;
    private JPanel PANEL_Q;
    private JRadioButton RB_USEMAVEN;
    private JTextField TF_GROUP;
    private JTextField TF_NAME;
    private JTextField TF_VERSION;
    private JComboBox<MavenRepos> COMBO_REPO;
    private JLabel LABEL_A1;
    private JLabel LABEL_A2;
    private JLabel LABEL_A3;
    private JRadioButton RB_URL;
    private JTextField TF_CUSTOMURL;
    private JButton BUTTON_APPLY;

    public void updateState() {
        this.COMBO_REPO.setEnabled(this.RB_USEMAVEN.isSelected());
        this.TF_CUSTOMURL.setEnabled(this.RB_URL.isSelected());
    }

    public void checkApply() {
        if (this.TF_GROUP.getText() == null || this.TF_GROUP.getText().length() < 1 || this.TF_NAME.getText() == null || this.TF_NAME.getText().length() < 1 || this.TF_VERSION.getText() == null || this.TF_VERSION.getText().length() < 1) {
            this.BUTTON_APPLY.setEnabled(false);
        }
        if (this.RB_URL.isSelected() && (this.TF_CUSTOMURL.getText() == null || this.TF_CUSTOMURL.getText().length() < 1)) {
            this.BUTTON_APPLY.setEnabled(false);
        }
        this.BUTTON_APPLY.setEnabled(true);
    }

    public AddMavenDependency(JFrameLocalization home) {
        this.$$$setupUI$$$();
        this.BUTTON_APPLY.setEnabled(false);
        this.BUTTON_APPLY.addActionListener(e -> {
            Dependency dependency = new Dependency(ModType.MAVEN_LIBRARY, "", StaticConfig.CURRENT.dependencies.size(), true);
            dependency.maven_groupID = this.TF_GROUP.getText();
            dependency.maven_name = this.TF_NAME.getText();
            dependency.maven_version = this.TF_VERSION.getText();
            dependency.download_artifact = MavenRepos.generateURL(this.RB_URL.isSelected() ? this.TF_CUSTOMURL.getText() : ((MavenRepos)((Object)((Object)this.COMBO_REPO.getSelectedItem()))).name().toLowerCase(), dependency.maven_groupID, dependency.maven_name, dependency.maven_version);
            Main.log("Addin a new maven dependency to [" + StaticConfig.CURRENT.id + "]...");
            StaticConfig.CURRENT.dependencies.add(dependency);
            DialogueSystem.commitInstanceSaveAction(StaticConfig.CURRENT);
            home.dispose();
        });
        ButtonGroup group = new ButtonGroup();
        group.add(this.RB_URL);
        group.add(this.RB_USEMAVEN);
        for (MavenRepos r : MavenRepos.values()) {
            this.COMBO_REPO.addItem(r);
        }
        this.COMBO_REPO.setSelectedIndex(0);
        DocumentListener documentListener = new DocumentListener(){

            @Override
            public void insertUpdate(DocumentEvent e) {
                AddMavenDependency.this.checkApply();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                AddMavenDependency.this.checkApply();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                AddMavenDependency.this.checkApply();
            }
        };
        this.TF_CUSTOMURL.getDocument().addDocumentListener(documentListener);
        this.TF_GROUP.getDocument().addDocumentListener(documentListener);
        this.TF_NAME.getDocument().addDocumentListener(documentListener);
        this.TF_VERSION.getDocument().addDocumentListener(documentListener);
        this.RB_URL.addActionListener(e -> this.updateState());
        this.RB_USEMAVEN.addActionListener(e -> this.updateState());
        this.RB_USEMAVEN.setSelected(true);
        this.updateLocals();
    }

    @Override
    public JPanel getPanel() {
        return this.PANEL_MAIN;
    }

    @Override
    public void updateLocals() {
        ((TitledBorder)this.PANEL_Q.getBorder()).setTitle(StaticConfig.getLocalization("mods.add.maven"));
        this.LABEL_A1.setText(StaticConfig.getLocalization("mods.maven.group"));
        this.LABEL_A2.setText(StaticConfig.getLocalization("mods.maven.name"));
        this.LABEL_A3.setText(StaticConfig.getLocalization("mods.maven.version"));
        this.RB_USEMAVEN.setText(StaticConfig.getLocalization("mods.repo.internal"));
        this.RB_URL.setText(StaticConfig.getLocalization("mods.repo.url"));
        this.BUTTON_APPLY.setText(StaticConfig.getLocalization("button.general.apply"));
    }

    private  void $$$setupUI$$$() {
        JButton jButton;
        JTextField jTextField;
        JRadioButton jRadioButton;
        JRadioButton jRadioButton2;
        JTextField jTextField2;
        JTextField jTextField3;
        JTextField jTextField4;
        JLabel jLabel;
        JLabel jLabel2;
        JLabel jLabel3;
        JPanel jPanel;
        JPanel jPanel2;
        this.PANEL_MAIN = jPanel2 = new JPanel();
        jPanel2.setLayout(new GridLayoutManager(1, 1, new Insets(0, 0, 0, 0), -1, -1, false, false));
        this.PANEL_Q = jPanel = new JPanel();
        jPanel.setLayout(new GridLayoutManager(3, 1, new Insets(5, 5, 5, 5), -1, -1, false, false));
        jPanel2.add((Component)jPanel, new GridConstraints(0, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        jPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "mods.add.maven", 0, 0, null, null));
        JPanel jPanel3 = new JPanel();
        jPanel3.setLayout(new GridLayoutManager(3, 2, new Insets(0, 0, 0, 0), -1, -1, false, false));
        jPanel.add((Component)jPanel3, new GridConstraints(0, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        this.LABEL_A1 = jLabel3 = new JLabel();
        jLabel3.setText("mods.maven.group");
        jPanel3.add((Component)jLabel3, new GridConstraints(0, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.LABEL_A2 = jLabel2 = new JLabel();
        jLabel2.setText("mods.maven.name");
        jPanel3.add((Component)jLabel2, new GridConstraints(1, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.LABEL_A3 = jLabel = new JLabel();
        jLabel.setText("mods.maven.version");
        jPanel3.add((Component)jLabel, new GridConstraints(2, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.TF_GROUP = jTextField4 = new JTextField();
        jPanel3.add((Component)jTextField4, new GridConstraints(0, 1, 1, 1, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.TF_NAME = jTextField3 = new JTextField();
        jPanel3.add((Component)jTextField3, new GridConstraints(1, 1, 1, 1, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.TF_VERSION = jTextField2 = new JTextField();
        jPanel3.add((Component)jTextField2, new GridConstraints(2, 1, 1, 1, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        JPanel jPanel4 = new JPanel();
        jPanel4.setLayout(new GridLayoutManager(4, 2, new Insets(0, 0, 0, 0), -1, -1, false, false));
        jPanel.add((Component)jPanel4, new GridConstraints(1, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        this.RB_URL = jRadioButton2 = new JRadioButton();
        jRadioButton2.setText("RadioButton");
        jPanel4.add((Component)jRadioButton2, new GridConstraints(2, 0, 1, 1, 8, 0, 3, 0, null, null, null));
        Spacer spacer = new Spacer();
        jPanel4.add((Component)spacer, new GridConstraints(2, 1, 1, 1, 0, 1, 6, 1, null, null, null));
        this.RB_USEMAVEN = jRadioButton = new JRadioButton();
        jRadioButton.setText("mods.repo.internal");
        jPanel4.add((Component)jRadioButton, new GridConstraints(0, 0, 1, 1, 8, 0, 3, 0, null, null, null));
        JComboBox jComboBox = new JComboBox();
        this.COMBO_REPO = jComboBox;
        jPanel4.add(jComboBox, new GridConstraints(1, 1, 1, 1, 8, 1, 2, 0, null, null, null));
        this.TF_CUSTOMURL = jTextField = new JTextField();
        jPanel4.add((Component)jTextField, new GridConstraints(3, 1, 1, 1, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        JPanel jPanel5 = new JPanel();
        jPanel5.setLayout(new GridLayoutManager(1, 2, new Insets(0, 0, 0, 0), -1, -1, false, false));
        jPanel.add((Component)jPanel5, new GridConstraints(2, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        this.BUTTON_APPLY = jButton = new JButton();
        jButton.setText("button.general.apply");
        jPanel5.add((Component)jButton, new GridConstraints(0, 0, 1, 1, 0, 1, 3, 0, null, null, null));
        Spacer spacer2 = new Spacer();
        jPanel5.add((Component)spacer2, new GridConstraints(0, 1, 1, 1, 0, 1, 6, 1, null, null, null));
    }

    public  JComponent $$$getRootComponent$$$() {
        return this.PANEL_MAIN;
    }
}

