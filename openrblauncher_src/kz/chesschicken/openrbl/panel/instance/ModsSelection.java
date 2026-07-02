package kz.chesschicken.openrbl.panel.instance;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import com.intellij.uiDesigner.core.Spacer;
import java.awt.Component;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Insets;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.plaf.FontUIResource;
import javax.swing.text.StyleContext;
import kz.chesschicken.openrbl.instance.Dependency;
import kz.chesschicken.openrbl.instance.DownloadThread;
import kz.chesschicken.openrbl.main.Main;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.main.dialog.DialogueSystem;
import kz.chesschicken.openrbl.main.dialog.IHavePanel;
import kz.chesschicken.openrbl.main.dialog.JFrameLocalization;
import kz.chesschicken.openrbl.system.OperatingSystem;

public class ModsSelection
implements IHavePanel {
    private JLabel LABEL_INFO0;
    private JPanel MAIN_PANEL;
    private JLabel LABEL_A1;
    private JButton BUTTON_ADD;
    private JButton BUTTON_OPENMC;
    private JButton BUTTON_MOVEUP;
    private JLabel LABEL_A2;
    private JButton BUTTON_MOVEDOWN;
    private JButton BUTTON_REMOVE;
    private JButton BUTTON_ENDIS;
    private JList<Dependency> LIST_MODS;
    private JScrollPane SCROLL_MODS;
    private JButton BUTTON_SAVE;
    private JButton BUTTON_UPDATE;
    private JPanel PANEL_K;
    private JButton BUTTON_REVERT;
    public static boolean addLocked = false;
    private List<Dependency> copydeps;

    private void exchange(int i1, int i2) {
        if (i1 < 0 || i2 < 0 || i2 >= this.copydeps.size() || i1 >= this.copydeps.size()) {
            return;
        }
        OperatingSystem.moveElement(this.copydeps, i1, i2);
        for (int i = 0; i < this.copydeps.size(); ++i) {
            this.copydeps.get((int)i).order = i;
        }
        this.updateList();
    }

    private void updateButtons() {
        this.BUTTON_MOVEUP.setEnabled(this.LIST_MODS.getSelectedValue() != null);
        this.BUTTON_MOVEDOWN.setEnabled(this.LIST_MODS.getSelectedValue() != null);
        this.BUTTON_REMOVE.setEnabled(this.LIST_MODS.getSelectedValue() != null);
        this.BUTTON_ENDIS.setEnabled(this.LIST_MODS.getSelectedValue() != null);
        this.BUTTON_UPDATE.setEnabled(this.LIST_MODS.getSelectedValue() != null);
    }

    private void rewriteFromList() {
        this.copydeps = OperatingSystem.copy(StaticConfig.CURRENT.dependencies);
        this.LIST_MODS.setListData((Dependency[])this.copydeps.toArray(new Dependency[0]));
    }

    private void updateList() {
        this.LIST_MODS.setListData((Dependency[])this.copydeps.toArray(new Dependency[0]));
    }

    public ModsSelection(JFrameLocalization home) {
        this.$$$setupUI$$$();
        this.LIST_MODS.addListSelectionListener(e -> this.updateButtons());
        this.BUTTON_SAVE.addActionListener(e -> {
            Main.log("Saving jar-mods info...");
            StaticConfig.CURRENT.dependencies.clear();
            for (int i = 0; i < this.LIST_MODS.getModel().getSize(); ++i) {
                StaticConfig.CURRENT.dependencies.add(i, this.LIST_MODS.getModel().getElementAt(i));
            }
            DialogueSystem.commitInstanceSaveAction(StaticConfig.CURRENT);
        });
        this.BUTTON_REVERT.addActionListener(e -> {
            this.rewriteFromList();
            home.dispose();
        });
        this.BUTTON_OPENMC.addActionListener(e -> {
            try {
                Desktop.getDesktop().open(StaticConfig.CURRENT.folder);
            }
            catch (IOException ex) {
                ex.printStackTrace();
            }
        });
        this.BUTTON_ADD.addActionListener(e -> {
            if (!addLocked) {
                DialogueSystem.runAddModWindow(this::rewriteFromList);
            }
        });
        this.BUTTON_UPDATE.addActionListener(e -> {
            if (this.LIST_MODS.getSelectedValue() != null) {
                new Thread(() -> {
                    Dependency b = this.LIST_MODS.getSelectedValue();
                    Main.log("Starting to redownload: " + b);
                    DownloadThread.blockLaunch(1);
                    DownloadThread.setBlockStatus(0, StaticConfig.getLocalization("download.again").replace("$DATA", b.toString()));
                    File q = b.accessFile(StaticConfig.CURRENT.folder);
                    if (q.exists()) {
                        q.delete();
                    }
                    b.downloadIfAbsent(StaticConfig.CURRENT.folder);
                    if (DownloadThread.error) {
                        DownloadThread.showError(home);
                    } else {
                        Main.log("Successfully redownloaded: " + b);
                        DownloadThread.setBlockStatus(1, "");
                    }
                    DownloadThread.unblockLaunch();
                }).start();
            }
        });
        this.BUTTON_MOVEDOWN.addActionListener(e -> {
            if (this.LIST_MODS.getSelectedValue() != null) {
                int indexA = this.LIST_MODS.getSelectedIndex();
                this.exchange(this.LIST_MODS.getSelectedIndex(), this.LIST_MODS.getSelectedIndex() + 1);
                this.LIST_MODS.setSelectedIndex(indexA + 1 < 0 ? indexA : indexA + 1);
            }
        });
        this.BUTTON_MOVEUP.addActionListener(e -> {
            if (this.LIST_MODS.getSelectedValue() != null) {
                int indexA = this.LIST_MODS.getSelectedIndex();
                this.exchange(this.LIST_MODS.getSelectedIndex(), this.LIST_MODS.getSelectedIndex() - 1);
                this.LIST_MODS.setSelectedIndex(indexA - 1 > this.LIST_MODS.getModel().getSize() ? indexA : indexA - 1);
            }
        });
        this.BUTTON_REMOVE.addActionListener(e -> {
            if (this.LIST_MODS.getSelectedValue() != null) {
                this.copydeps.remove(this.LIST_MODS.getSelectedIndex());
                this.updateList();
            }
        });
        this.BUTTON_ENDIS.addActionListener(e -> {
            if (this.LIST_MODS.getSelectedValue() != null) {
                this.LIST_MODS.getSelectedValue().enabled = !this.LIST_MODS.getSelectedValue().enabled;
                this.BUTTON_ENDIS.setText(StaticConfig.getLocalization(StaticConfig.CURRENT.dependencies.get((int)this.LIST_MODS.getSelectedIndex()).enabled ? "button.mods.disable" : "button.mods.enable"));
                this.updateList();
            }
        });
        this.updateLocals();
        this.updateButtons();
        this.rewriteFromList();
    }

    @Override
    public JPanel getPanel() {
        return this.MAIN_PANEL;
    }

    @Override
    public void updateLocals() {
        this.LABEL_INFO0.setText(StaticConfig.getLocalization("label.mods.panel"));
        this.LABEL_A1.setText(StaticConfig.getLocalization("label.mods.general"));
        this.LABEL_A2.setText(StaticConfig.getLocalization("label.mods.selected"));
        this.BUTTON_ADD.setText(StaticConfig.getLocalization("button.mods.add"));
        this.BUTTON_OPENMC.setText(StaticConfig.getLocalization("button.mods.openmc"));
        this.BUTTON_MOVEUP.setText(StaticConfig.getLocalization("button.mods.moveup"));
        this.BUTTON_MOVEDOWN.setText(StaticConfig.getLocalization("button.mods.movedown"));
        this.BUTTON_REMOVE.setText(StaticConfig.getLocalization("button.mods.remove"));
        this.BUTTON_ENDIS.setText(StaticConfig.getLocalization("button.mods.disable"));
        this.BUTTON_SAVE.setText(StaticConfig.getLocalization("button.general.save"));
        this.BUTTON_UPDATE.setText(StaticConfig.getLocalization("button.mods.redownload"));
        this.BUTTON_REVERT.setText(StaticConfig.getLocalization("button.general.cancel"));
    }

    private void createUIComponents() {
    }

    private  void $$$setupUI$$$() {
        JScrollPane jScrollPane;
        JLabel jLabel;
        JButton jButton;
        JButton jButton2;
        JPanel jPanel;
        JButton jButton3;
        JButton jButton4;
        JButton jButton5;
        JButton jButton6;
        JLabel jLabel2;
        JButton jButton7;
        JButton jButton8;
        JButton jButton9;
        JLabel jLabel3;
        JPanel jPanel2;
        this.MAIN_PANEL = jPanel2 = new JPanel();
        jPanel2.setLayout(new GridLayoutManager(3, 3, new Insets(5, 5, 5, 5), -1, -1, false, false));
        JPanel jPanel3 = new JPanel();
        jPanel3.setLayout(new GridLayoutManager(11, 1, new Insets(5, 5, 5, 5), -1, -1, false, false));
        jPanel2.add((Component)jPanel3, new GridConstraints(2, 2, 1, 1, 0, 3, 3, 0, null, null, null));
        this.LABEL_A1 = jLabel3 = new JLabel();
        jLabel3.setText("label.mods.general");
        jPanel3.add((Component)jLabel3, new GridConstraints(0, 0, 1, 1, 0, 0, 0, 0, null, null, null));
        Spacer spacer = new Spacer();
        jPanel3.add((Component)spacer, new GridConstraints(9, 0, 1, 1, 0, 2, 1, 6, null, null, null));
        this.BUTTON_ADD = jButton9 = new JButton();
        jButton9.setText("button.mods.add");
        jPanel3.add((Component)jButton9, new GridConstraints(1, 0, 1, 1, 0, 1, 3, 0, null, null, null));
        this.BUTTON_OPENMC = jButton8 = new JButton();
        jButton8.setText("button.mods.openmc");
        jPanel3.add((Component)jButton8, new GridConstraints(2, 0, 1, 1, 0, 1, 3, 0, null, null, null));
        this.BUTTON_MOVEUP = jButton7 = new JButton();
        jButton7.setText("button.mods.moveup");
        jPanel3.add((Component)jButton7, new GridConstraints(4, 0, 1, 1, 0, 1, 3, 0, null, null, null));
        this.LABEL_A2 = jLabel2 = new JLabel();
        jLabel2.setText("label.mods.selected");
        jPanel3.add((Component)jLabel2, new GridConstraints(3, 0, 1, 1, 0, 0, 0, 0, null, null, null));
        this.BUTTON_MOVEDOWN = jButton6 = new JButton();
        jButton6.setText("button.mods.movedown");
        jPanel3.add((Component)jButton6, new GridConstraints(5, 0, 1, 1, 0, 1, 3, 0, null, null, null));
        this.BUTTON_REMOVE = jButton5 = new JButton();
        jButton5.setText("button.mods.remove");
        jPanel3.add((Component)jButton5, new GridConstraints(6, 0, 1, 1, 0, 1, 3, 0, null, null, null));
        this.BUTTON_ENDIS = jButton4 = new JButton();
        jButton4.setText("button.mods.disable");
        jPanel3.add((Component)jButton4, new GridConstraints(7, 0, 1, 1, 0, 1, 3, 0, null, null, null));
        this.BUTTON_UPDATE = jButton3 = new JButton();
        jButton3.setText("button.mods.redownload");
        jPanel3.add((Component)jButton3, new GridConstraints(8, 0, 1, 1, 0, 1, 3, 0, null, null, null));
        this.PANEL_K = jPanel = new JPanel();
        jPanel.setLayout(new GridLayoutManager(1, 2, new Insets(0, 0, 0, 0), -1, -1, false, false));
        jPanel3.add((Component)jPanel, new GridConstraints(10, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        this.BUTTON_SAVE = jButton2 = new JButton();
        jButton2.setText("button.general.save");
        jPanel.add((Component)jButton2, new GridConstraints(0, 0, 1, 1, 0, 1, 3, 0, null, null, null));
        this.BUTTON_REVERT = jButton = new JButton();
        jButton.setText("button.general.cancel");
        jPanel.add((Component)jButton, new GridConstraints(0, 1, 1, 1, 0, 1, 3, 0, null, null, null));
        this.LABEL_INFO0 = jLabel = new JLabel();
        Font font = this.$$$getFont$$$(null, -1, 20, jLabel.getFont());
        if (font != null) {
            jLabel.setFont(font);
        }
        jLabel.setText("label.mods.panel");
        jPanel2.add((Component)jLabel, new GridConstraints(0, 0, 1, 1, 8, 0, 4, 0, null, new Dimension(152, 27), null));
        Spacer spacer2 = new Spacer();
        jPanel2.add((Component)spacer2, new GridConstraints(1, 0, 1, 2, 0, 1, 6, 1, null, null, null));
        this.SCROLL_MODS = jScrollPane = new JScrollPane();
        jPanel2.add((Component)jScrollPane, new GridConstraints(2, 0, 1, 2, 0, 3, 7, 7, null, null, null));
        JList jList = new JList();
        this.LIST_MODS = jList;
        jList.setSelectionMode(0);
        jScrollPane.setViewportView(jList);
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

