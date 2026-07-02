package kz.chesschicken.openrbl.panel.mainwindow;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import com.intellij.uiDesigner.core.Spacer;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.main.dialog.EnumTheme;
import kz.chesschicken.openrbl.main.dialog.IHavePanel;
import kz.chesschicken.openrbl.main.dialog.JFrameLocalization;
import kz.chesschicken.openrbl.main.dialog.LangData;
import kz.chesschicken.openrbl.panel.mainwindow.WelcomePanel;

public class LauncherSettings
implements IHavePanel {
    private JPanel PANEL_LAUNCHERWEBSITE;
    private JTextField TF_NEWSURL;
    private JLabel LABEL_A1;
    private JPanel PANEL_THEME;
    private JComboBox<EnumTheme> CB_THEME;
    private JLabel LABEL_A2;
    private JPanel MAIN_PANEL;
    private JButton BUTTON_RELURL;
    private JTextField TF_IMAGEURL;
    private JLabel LABEL_A3;
    private JButton BUTTON_APPLY;
    private JCheckBox CB_HIDEIMAGE;
    private JButton BUTTON_SEARCH;
    private JComboBox<LangData.Fixed> CB_LANGUAGE;
    private JLabel LABEL_L1;

    private void lang_update() {
        StaticConfig.getInstance().loadLocalization(((LangData.Fixed)((Object)this.CB_LANGUAGE.getSelectedItem())).name());
        StaticConfig.updateLocalizationInWindows();
        StaticConfig.reloadTheme();
    }

    private void theme_update() {
        EnumTheme.values()[this.CB_THEME.getSelectedIndex()].apply();
        StaticConfig.getInstance().themeID = this.CB_THEME.getSelectedIndex();
        StaticConfig.reloadTheme();
        StaticConfig.getInstance().saveSafe();
    }

    public LauncherSettings(JFrameLocalization frame) {
        this.$$$setupUI$$$();
        for (EnumTheme enumTheme : EnumTheme.values()) {
            this.CB_THEME.addItem(enumTheme);
        }
        this.CB_THEME.setSelectedIndex(StaticConfig.getInstance().themeID);
        this.CB_THEME.addActionListener(e -> this.theme_update());
        this.CB_HIDEIMAGE.setSelected(StaticConfig.getInstance().renderImage);
        this.CB_HIDEIMAGE.addChangeListener(e -> {
            StaticConfig.getInstance().renderImage = this.CB_HIDEIMAGE.isSelected();
            StaticConfig.getInstance().saveSafe();
            WelcomePanel.refreshPage();
        });
        for (Enum enum_ : LangData.Fixed.values()) {
            this.CB_LANGUAGE.addItem((LangData.Fixed)enum_);
        }
        this.CB_LANGUAGE.setSelectedIndex(LangData.Fixed.valueOf(StaticConfig.getInstance().language).ordinal());
        this.CB_LANGUAGE.addActionListener(e -> {
            this.lang_update();
            StaticConfig.getInstance().saveSafe();
        });
        this.TF_IMAGEURL.setText(StaticConfig.getInstance().customImage);
        this.BUTTON_SEARCH.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle(StaticConfig.getLocalization("dialog.image"));
            fileChooser.setFileSelectionMode(0);
            fileChooser.setVisible(true);
            fileChooser.removeChoosableFileFilter(fileChooser.getFileFilter());
            fileChooser.addChoosableFileFilter(new FileNameExtensionFilter("PNG Format Picture", "png"));
            fileChooser.addChoosableFileFilter(new FileNameExtensionFilter("JPG Format Picture", "jpeg", "jpg"));
            int result = fileChooser.showOpenDialog(frame);
            if (result == 0) {
                this.TF_IMAGEURL.setText(fileChooser.getSelectedFile().getAbsolutePath());
            }
        });
        this.BUTTON_APPLY.addActionListener(e -> {
            StaticConfig.getInstance().customImage = this.TF_IMAGEURL.getText() == null ? "" : this.TF_IMAGEURL.getText().trim();
            StaticConfig.getInstance().saveSafe();
            WelcomePanel.refreshPage();
        });
        this.TF_NEWSURL.setText(StaticConfig.getInstance().newsUrl);
        this.BUTTON_RELURL.addActionListener(e -> {
            StaticConfig.getInstance().newsUrl = this.TF_NEWSURL.getText();
            StaticConfig.getInstance().saveSafe();
            WelcomePanel.updateURL();
        });
        this.updateLocals();
    }

    @Override
    public JPanel getPanel() {
        return this.MAIN_PANEL;
    }

    @Override
    public void updateLocals() {
        ((TitledBorder)this.PANEL_LAUNCHERWEBSITE.getBorder()).setTitle(StaticConfig.getLocalization("label.options.url"));
        ((TitledBorder)this.PANEL_THEME.getBorder()).setTitle(StaticConfig.getLocalization("label.options.appearance"));
        this.BUTTON_RELURL.setText(StaticConfig.getLocalization("button.options.reloadurl"));
        this.BUTTON_SEARCH.setText(StaticConfig.getLocalization("button.options.search"));
        this.BUTTON_APPLY.setText(StaticConfig.getLocalization("button.options.apply"));
        this.CB_HIDEIMAGE.setText(StaticConfig.getLocalization("checkbox.options.hide"));
        this.LABEL_A1.setText(StaticConfig.getLocalization("label.options.urlfield"));
        this.LABEL_A2.setText(StaticConfig.getLocalization("label.options.themefield"));
        this.LABEL_A3.setText(StaticConfig.getLocalization("label.options.image"));
        this.LABEL_L1.setText(StaticConfig.getLocalization("label.options.language"));
    }

    private  void $$$setupUI$$$() {
        JLabel jLabel;
        JLabel jLabel2;
        JPanel jPanel;
        JButton jButton;
        JCheckBox jCheckBox;
        JButton jButton2;
        JLabel jLabel3;
        JTextField jTextField;
        JButton jButton3;
        JTextField jTextField2;
        JLabel jLabel4;
        JPanel jPanel2;
        JPanel jPanel3;
        this.MAIN_PANEL = jPanel3 = new JPanel();
        jPanel3.setLayout(new GridLayoutManager(3, 1, new Insets(0, 0, 0, 0), -1, -1, false, false));
        this.PANEL_LAUNCHERWEBSITE = jPanel2 = new JPanel();
        jPanel2.setLayout(new GridLayoutManager(3, 4, new Insets(5, 5, 5, 5), -1, -1, false, false));
        jPanel3.add((Component)jPanel2, new GridConstraints(0, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        jPanel2.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "label.options.url", 0, 0, null, null));
        this.LABEL_A1 = jLabel4 = new JLabel();
        jLabel4.setText("label.options.urlfield");
        jPanel2.add((Component)jLabel4, new GridConstraints(0, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.TF_NEWSURL = jTextField2 = new JTextField();
        jPanel2.add((Component)jTextField2, new GridConstraints(0, 1, 1, 1, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.BUTTON_RELURL = jButton3 = new JButton();
        jButton3.setText("button.options.reloadurl");
        jPanel2.add((Component)jButton3, new GridConstraints(0, 2, 1, 2, 0, 1, 3, 0, null, null, null));
        this.TF_IMAGEURL = jTextField = new JTextField();
        jPanel2.add((Component)jTextField, new GridConstraints(1, 1, 1, 1, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.LABEL_A3 = jLabel3 = new JLabel();
        jLabel3.setText("label.options.imageurl");
        jPanel2.add((Component)jLabel3, new GridConstraints(1, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.BUTTON_APPLY = jButton2 = new JButton();
        jButton2.setText("Button");
        jPanel2.add((Component)jButton2, new GridConstraints(1, 3, 1, 1, 0, 1, 3, 0, null, null, null));
        this.CB_HIDEIMAGE = jCheckBox = new JCheckBox();
        jCheckBox.setText("checkbox.options.hide");
        jPanel2.add((Component)jCheckBox, new GridConstraints(2, 0, 1, 1, 8, 0, 3, 0, null, null, null));
        this.BUTTON_SEARCH = jButton = new JButton();
        jButton.setText("Button");
        jPanel2.add((Component)jButton, new GridConstraints(1, 2, 1, 1, 0, 1, 3, 0, null, null, null));
        Spacer spacer = new Spacer();
        jPanel3.add((Component)spacer, new GridConstraints(2, 0, 1, 1, 0, 2, 1, 6, null, null, null));
        this.PANEL_THEME = jPanel = new JPanel();
        jPanel.setLayout(new GridLayoutManager(2, 2, new Insets(5, 5, 5, 5), -1, -1, false, false));
        jPanel3.add((Component)jPanel, new GridConstraints(1, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        jPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "label.options.theme", 0, 0, null, null));
        this.LABEL_A2 = jLabel2 = new JLabel();
        jLabel2.setText("label.options.themefield");
        jPanel.add((Component)jLabel2, new GridConstraints(1, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        JComboBox jComboBox = new JComboBox();
        this.CB_THEME = jComboBox;
        jPanel.add(jComboBox, new GridConstraints(1, 1, 1, 1, 8, 1, 2, 0, null, null, null));
        JComboBox jComboBox2 = new JComboBox();
        this.CB_LANGUAGE = jComboBox2;
        ((Component)jComboBox2).setEnabled(false);
        jPanel.add(jComboBox2, new GridConstraints(0, 1, 1, 1, 8, 1, 2, 0, null, null, null));
        this.LABEL_L1 = jLabel = new JLabel();
        jLabel.setText("label.options.language");
        jPanel.add((Component)jLabel, new GridConstraints(0, 0, 1, 1, 8, 0, 0, 0, null, null, null));
    }

    public  JComponent $$$getRootComponent$$$() {
        return this.MAIN_PANEL;
    }
}

