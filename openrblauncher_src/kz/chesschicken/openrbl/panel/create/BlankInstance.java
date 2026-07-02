package kz.chesschicken.openrbl.panel.create;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Insets;
import java.io.File;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import kz.chesschicken.openrbl.auth.RBData;
import kz.chesschicken.openrbl.instance.InstanceProvider;
import kz.chesschicken.openrbl.instance.MCVersion;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.main.dialog.IHavePanel;
import kz.chesschicken.openrbl.main.dialog.JFrameLocalization;
import kz.chesschicken.openrbl.panel.mainwindow.WelcomePanel;
import kz.chesschicken.openrbl.system.OperatingSystem;
import org.json.JSONObject;

public class BlankInstance
implements IHavePanel {
    private JPanel PANEL_MAIN;
    private JPanel PANEL_FIRST;
    private JLabel LABEL_A1;
    private JLabel LABEL_A2;
    private JLabel LABEL_A3;
    private JTextField TF_IDENT;
    private JTextField TF_NAME;
    private JComboBox<MCVersion> CB_VERSION;
    private JButton BUTTON_APPLY;
    private JTextArea TEXTAREA_A1;

    private void checkStatus() {
        if (this.TF_NAME.getText() == null || this.TF_IDENT.getText() == null) {
            this.BUTTON_APPLY.setEnabled(false);
        }
        this.BUTTON_APPLY.setEnabled(this.TF_IDENT.getText().length() > 3 && this.TF_IDENT.getText().matches("^[a-zA-Z_]+") && this.TF_NAME.getText().length() > 0);
    }

    public BlankInstance(JFrameLocalization frameLocalization) {
        this.$$$setupUI$$$();
        for (MCVersion version : MCVersion.generateList()) {
            this.CB_VERSION.addItem(version);
        }
        this.CB_VERSION.setSelectedIndex(0);
        DocumentListener listener = new DocumentListener(){

            @Override
            public void insertUpdate(DocumentEvent e) {
                BlankInstance.this.checkStatus();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                BlankInstance.this.checkStatus();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                BlankInstance.this.checkStatus();
            }
        };
        this.TF_IDENT.getDocument().addDocumentListener(listener);
        this.TF_NAME.getDocument().addDocumentListener(listener);
        this.BUTTON_APPLY.addActionListener(e -> {
            String id_i = this.TF_IDENT.getText();
            JSONObject object = new JSONObject();
            File folder = new File("rubeta" + File.separatorChar + "instances" + File.separatorChar + id_i);
            folder.mkdirs();
            object.put("type", "local_jar");
            object.put("dep_name", "Minecraft");
            object.put("order", 14);
            object.put("enabled", true);
            object.put("path", "minecraft.jar");
            JSONObject main = new JSONObject(OperatingSystem.readInside(BlankInstance.class.getResourceAsStream("/defined/blank_instance.json")));
            main.getJSONArray("libraries").put(object);
            main.put("id", id_i);
            main.put("name", this.TF_NAME.getText());
            main.put("version", ((MCVersion)this.CB_VERSION.getSelectedItem()).name);
            try {
                File download = new File(folder, "local" + File.separatorChar + "minecraft.jar");
                download.getParentFile().mkdirs();
                RBData.download(download, ((MCVersion)this.CB_VERSION.getSelectedItem()).url);
            }
            catch (IOException ex) {
                ex.printStackTrace();
                return;
            }
            try {
                OperatingSystem.writeFile(new File(folder, "pack.json"), main.toString());
            }
            catch (IOException ex) {
                ex.printStackTrace();
            }
            InstanceProvider.generateList();
            WelcomePanel.refreshList();
            frameLocalization.dispose();
        });
        this.checkStatus();
        this.updateLocals();
    }

    @Override
    public JPanel getPanel() {
        return this.PANEL_MAIN;
    }

    @Override
    public void updateLocals() {
        ((TitledBorder)this.PANEL_FIRST.getBorder()).setTitle(StaticConfig.getLocalization("create.blank.main"));
        this.LABEL_A1.setText(StaticConfig.getLocalization("label.manage.id"));
        this.LABEL_A2.setText(StaticConfig.getLocalization("label.manage.name"));
        this.LABEL_A3.setText(StaticConfig.getLocalization("label.manage.version"));
        this.TEXTAREA_A1.setText(StaticConfig.getLocalization("create.blank.description"));
        this.BUTTON_APPLY.setText(StaticConfig.getLocalization("button.general.create"));
    }

    private  void $$$setupUI$$$() {
        JButton jButton;
        JTextArea jTextArea;
        JTextField jTextField;
        JTextField jTextField2;
        JLabel jLabel;
        JLabel jLabel2;
        JLabel jLabel3;
        JPanel jPanel;
        JPanel jPanel2;
        this.PANEL_MAIN = jPanel2 = new JPanel();
        jPanel2.setLayout(new GridLayoutManager(1, 1, new Insets(0, 0, 0, 0), -1, -1, false, false));
        this.PANEL_FIRST = jPanel = new JPanel();
        jPanel.setLayout(new GridLayoutManager(5, 2, new Insets(5, 5, 5, 5), -1, -1, false, false));
        jPanel2.add((Component)jPanel, new GridConstraints(0, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        jPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "create.blank.main", 0, 0, null, null));
        this.LABEL_A1 = jLabel3 = new JLabel();
        jLabel3.setText("label.manage.id");
        jPanel.add((Component)jLabel3, new GridConstraints(0, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.LABEL_A2 = jLabel2 = new JLabel();
        jLabel2.setText("label.manage.name");
        jPanel.add((Component)jLabel2, new GridConstraints(1, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.LABEL_A3 = jLabel = new JLabel();
        jLabel.setText("label.manage.version");
        jPanel.add((Component)jLabel, new GridConstraints(2, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.TF_IDENT = jTextField2 = new JTextField();
        jPanel.add((Component)jTextField2, new GridConstraints(0, 1, 1, 1, 8, 1, 3, 0, null, new Dimension(150, -1), null));
        this.TF_NAME = jTextField = new JTextField();
        jPanel.add((Component)jTextField, new GridConstraints(1, 1, 1, 1, 8, 1, 3, 0, null, new Dimension(150, -1), null));
        JComboBox jComboBox = new JComboBox();
        this.CB_VERSION = jComboBox;
        jPanel.add(jComboBox, new GridConstraints(2, 1, 1, 1, 8, 1, 3, 0, null, null, null));
        this.TEXTAREA_A1 = jTextArea = new JTextArea();
        jTextArea.setEditable(false);
        jTextArea.setLineWrap(true);
        jTextArea.setWrapStyleWord(true);
        jPanel.add((Component)jTextArea, new GridConstraints(3, 0, 1, 2, 0, 3, 3, 3, null, new Dimension(150, 50), null));
        this.BUTTON_APPLY = jButton = new JButton();
        jButton.setText("button.general.create");
        jPanel.add((Component)jButton, new GridConstraints(4, 1, 1, 1, 4, 0, 3, 0, null, null, null));
    }

    public  JComponent $$$getRootComponent$$$() {
        return this.PANEL_MAIN;
    }
}

