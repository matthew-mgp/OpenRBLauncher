package kz.chesschicken.openrbl.panel.dialog;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Insets;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextPane;
import javax.swing.plaf.FontUIResource;
import javax.swing.text.StyleContext;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.main.dialog.DialogueSystem;
import kz.chesschicken.openrbl.main.dialog.EnumTheme;
import kz.chesschicken.openrbl.main.dialog.IHavePanel;
import kz.chesschicken.openrbl.main.dialog.JFrameLocalization;
import kz.chesschicken.openrbl.main.dialog.LangData;

public class LangSelect
implements IHavePanel {
    private JPanel MAIN_PANEL;
    private JLabel LABEL_SELECT1;
    private JComboBox<LangData> BOX_SELECT;
    private JTextPane TEXTPANE_DESC;
    private JButton BUTTON_OK;
    private JPanel PANEL_DIALOG;
    private JComboBox<EnumTheme> BOX_THEMES;
    private JLabel LABEL_THEME;
    private JPanel PANEL_S1;

    private void lang_update() {
        StaticConfig.getInstance().loadLocalization(((LangData)this.BOX_SELECT.getSelectedItem()).value);
        StaticConfig.updateLocalizationInWindows();
    }

    private void theme_update() {
        EnumTheme.values()[this.BOX_THEMES.getSelectedIndex()].apply();
        StaticConfig.reloadTheme();
    }

    public LangSelect(JFrameLocalization frame) {
        this.$$$setupUI$$$();
        String[] a1 = StaticConfig.getDefaultValues("lang");
        for (int i = 0; i < a1.length; i += 2) {
            this.BOX_SELECT.addItem(new LangData(a1[i + 1], a1[i]));
        }
        this.BOX_SELECT.setSelectedIndex(0);
        this.BOX_SELECT.addActionListener(e -> this.lang_update());
        for (EnumTheme theme : EnumTheme.values()) {
            this.BOX_THEMES.addItem(theme);
        }
        this.BOX_THEMES.setSelectedIndex(0);
        this.BOX_THEMES.addActionListener(e -> this.theme_update());
        this.BUTTON_OK.addActionListener(e -> {
            frame.dispose();
            StaticConfig.init();
            StaticConfig.getInstance().language = ((LangData)this.BOX_SELECT.getSelectedItem()).value;
            StaticConfig.getInstance().themeID = this.BOX_THEMES.getSelectedIndex();
            StaticConfig.loadCurrentTheme();
            StaticConfig.getInstance().saveSafe();
            DialogueSystem.runCenterDialog(DialogueSystem.generateLoginDialog(), true);
        });
        this.lang_update();
        this.updateLocals();
    }

    @Override
    public JPanel getPanel() {
        return this.MAIN_PANEL;
    }

    @Override
    public void updateLocals() {
        this.LABEL_SELECT1.setText(StaticConfig.getLocalization("label.lang.select"));
        this.TEXTPANE_DESC.setText(StaticConfig.getLocalization("label.lang.desc"));
        this.BUTTON_OK.setText(StaticConfig.getLocalization("button.general.apply"));
        this.LABEL_THEME.setText(StaticConfig.getLocalization("label.lang.theme"));
    }

    private  void $$$setupUI$$$() {
        JLabel jLabel;
        JTextPane jTextPane;
        JPanel jPanel;
        JButton jButton;
        JPanel jPanel2;
        JLabel jLabel2;
        JPanel jPanel3;
        this.MAIN_PANEL = jPanel3 = new JPanel();
        jPanel3.setLayout(new GridLayoutManager(3, 2, new Insets(5, 5, 5, 5), -1, -1, false, false));
        this.LABEL_SELECT1 = jLabel2 = new JLabel();
        Font font = this.$$$getFont$$$(null, -1, 14, jLabel2.getFont());
        if (font != null) {
            jLabel2.setFont(font);
        }
        jLabel2.setText("label.lang.select");
        jPanel3.add((Component)jLabel2, new GridConstraints(0, 0, 1, 2, 0, 0, 0, 0, null, null, null));
        this.PANEL_DIALOG = jPanel2 = new JPanel();
        jPanel2.setLayout(new GridLayoutManager(2, 4, new Insets(0, 0, 0, 0), -1, -1, false, false));
        jPanel3.add((Component)jPanel2, new GridConstraints(1, 0, 1, 2, 0, 3, 3, 3, null, new Dimension(242, 173), null));
        this.BUTTON_OK = jButton = new JButton();
        jButton.setText("button.general.apply");
        jPanel2.add((Component)jButton, new GridConstraints(1, 3, 1, 1, 4, 0, 3, 0, null, null, null));
        JComboBox jComboBox = new JComboBox();
        this.BOX_SELECT = jComboBox;
        jPanel2.add(jComboBox, new GridConstraints(1, 2, 1, 1, 4, 0, 2, 0, null, null, null));
        this.PANEL_S1 = jPanel = new JPanel();
        jPanel.setLayout(new GridLayoutManager(1, 1, new Insets(0, 0, 0, 0), -1, -1, false, false));
        jPanel2.add((Component)jPanel, new GridConstraints(0, 0, 1, 4, 0, 3, 3, 3, new Dimension(150, 50), new Dimension(150, 50), null));
        jPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), null, 0, 0, null, null));
        this.TEXTPANE_DESC = jTextPane = new JTextPane();
        jTextPane.setEditable(false);
        Font font2 = this.$$$getFont$$$("Consolas", 0, 12, jTextPane.getFont());
        if (font2 != null) {
            jTextPane.setFont(font2);
        }
        jPanel.add((Component)jTextPane, new GridConstraints(0, 0, 1, 1, 0, 3, 6, 6, null, new Dimension(150, 50), null));
        JComboBox jComboBox2 = new JComboBox();
        this.BOX_THEMES = jComboBox2;
        jPanel2.add(jComboBox2, new GridConstraints(1, 1, 1, 1, 4, 0, 2, 0, null, null, null));
        this.LABEL_THEME = jLabel = new JLabel();
        jLabel.setText("label.lang.theme");
        jPanel2.add((Component)jLabel, new GridConstraints(1, 0, 1, 1, 8, 0, 0, 0, null, null, null));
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

