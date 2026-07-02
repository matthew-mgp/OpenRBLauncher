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
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.main.dialog.IHavePanel;
import kz.chesschicken.openrbl.main.dialog.JFrameLocalization;
import kz.chesschicken.openrbl.system.OperatingSystem;
import org.json.JSONObject;

public class ImportInstance
implements IHavePanel {
    private JPanel PANEL_MAIN;
    private JPanel PANEL_IMPORT;
    private JLabel LABEL_A2;
    private JTextField TF_SELECT;
    private JButton BUTTON_SEARCH;
    private JTextArea TF_A1;
    private JButton BUTTON_APPLY;

    private void checkImport() {
        File f;
        if (this.TF_SELECT.getText() == null) {
            this.BUTTON_APPLY.setEnabled(false);
        }
        this.BUTTON_APPLY.setEnabled((f = new File(this.TF_SELECT.getText())).exists() && f.getName().endsWith(".zip"));
    }

    public ImportInstance(JFrameLocalization frame) {
        this.$$$setupUI$$$();
        this.BUTTON_APPLY.addActionListener(e -> {
            try {
                JSONObject obj = OperatingSystem.loadPackData(new File(this.TF_SELECT.getText()));
                if (obj != null) {
                    File inst1 = new File("rubeta" + File.pathSeparator + "instances" + File.separatorChar + obj.getString("id"));
                    inst1.mkdirs();
                    OperatingSystem.unzip(inst1, new File(this.TF_SELECT.getText()));
                }
            }
            catch (IOException ex) {
                ex.printStackTrace();
            }
        });
        this.BUTTON_SEARCH.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle(StaticConfig.getLocalization("dialog.import"));
            fileChooser.setFileSelectionMode(0);
            fileChooser.setVisible(true);
            fileChooser.removeChoosableFileFilter(fileChooser.getFileFilter());
            fileChooser.addChoosableFileFilter(new FileNameExtensionFilter("ZIP File", "zip"));
            int result = fileChooser.showOpenDialog(frame);
            if (result == 0) {
                this.TF_SELECT.setText(fileChooser.getSelectedFile().getAbsolutePath());
            }
        });
        this.TF_SELECT.getDocument().addDocumentListener(new DocumentListener(){

            @Override
            public void insertUpdate(DocumentEvent e) {
                ImportInstance.this.checkImport();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                ImportInstance.this.checkImport();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                ImportInstance.this.checkImport();
            }
        });
        this.checkImport();
        this.updateLocals();
    }

    @Override
    public JPanel getPanel() {
        return this.PANEL_MAIN;
    }

    @Override
    public void updateLocals() {
        ((TitledBorder)this.PANEL_IMPORT.getBorder()).setTitle(StaticConfig.getLocalization("create.import.main"));
        this.TF_A1.setText(StaticConfig.getLocalization("create.import.desc"));
        this.LABEL_A2.setText(StaticConfig.getLocalization("create.import.file"));
        this.BUTTON_APPLY.setText(StaticConfig.getLocalization("button.import"));
    }

    private  void $$$setupUI$$$() {
        JButton jButton;
        JTextField jTextField;
        JTextArea jTextArea;
        JButton jButton2;
        JLabel jLabel;
        JPanel jPanel;
        JPanel jPanel2;
        this.PANEL_MAIN = jPanel2 = new JPanel();
        jPanel2.setLayout(new GridLayoutManager(1, 1, new Insets(0, 0, 0, 0), -1, -1, false, false));
        this.PANEL_IMPORT = jPanel = new JPanel();
        jPanel.setLayout(new GridLayoutManager(3, 4, new Insets(5, 5, 5, 5), -1, -1, false, false));
        jPanel2.add((Component)jPanel, new GridConstraints(0, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        jPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "create.import.main", 0, 0, null, null));
        this.LABEL_A2 = jLabel = new JLabel();
        jLabel.setText("create.import.file");
        jPanel.add((Component)jLabel, new GridConstraints(0, 0, 1, 1, 8, 0, 1, 0, null, null, null));
        this.BUTTON_SEARCH = jButton2 = new JButton();
        jButton2.setText("\ud83d\udd0e");
        jPanel.add((Component)jButton2, new GridConstraints(0, 3, 1, 1, 8, 0, 1, 0, null, null, null));
        this.TF_A1 = jTextArea = new JTextArea();
        jTextArea.setEditable(false);
        ((Component)jTextArea).setEnabled(true);
        jTextArea.setLineWrap(true);
        jTextArea.setWrapStyleWord(true);
        jPanel.add((Component)jTextArea, new GridConstraints(1, 0, 1, 4, 0, 3, 6, 6, null, new Dimension(150, 50), null));
        this.TF_SELECT = jTextField = new JTextField();
        jPanel.add((Component)jTextField, new GridConstraints(0, 1, 1, 2, 8, 1, 7, 0, null, new Dimension(150, -1), null));
        this.BUTTON_APPLY = jButton = new JButton();
        jButton.setText("button.import");
        jPanel.add((Component)jButton, new GridConstraints(2, 3, 1, 1, 0, 1, 3, 0, null, null, null));
    }

    public  JComponent $$$getRootComponent$$$() {
        return this.PANEL_MAIN;
    }
}

