package kz.chesschicken.openrbl.panel.dialog;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import com.intellij.uiDesigner.core.Spacer;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.plaf.FontUIResource;
import javax.swing.text.StyleContext;
import kz.chesschicken.openrbl.auth.RuBetaAuth;
import kz.chesschicken.openrbl.main.Main;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.main.dialog.DialogueSystem;
import kz.chesschicken.openrbl.main.dialog.IHavePanel;
import kz.chesschicken.openrbl.main.dialog.JFrameLocalization;
import kz.chesschicken.openrbl.main.dialog.JPanelBackground;
import kz.chesschicken.openrbl.system.OperatingSystem;

public class LoginForm
implements IHavePanel {
    private JLabel IMAGE_PLACEHODLER;
    private JPanel MAIN_PANEL;
    private JPanel PANEL_LOGIN;
    private JLabel LABEL_INFO1;
    private JLabel LABEL_INFO2;
    private JLabel LABEL_INFO3;
    private JTextField FIELD_LOGIN;
    private JPasswordField FIELD_PASSWORD;
    private JButton BUTTON_LOGIN;
    private JButton BUTTON_OFFLINE;
    private JLabel CLICK_WEBSITE;
    private JLabel ERROR_LABEL;

    private boolean checkLogin() {
        if (this.FIELD_LOGIN.getText().length() < 4) {
            this.ERROR_LABEL.setText(StaticConfig.getLocalization("error.login.short"));
            return true;
        }
        if (!this.FIELD_LOGIN.getText().matches("^[a-zA-Z0-9_]+")) {
            this.ERROR_LABEL.setText(StaticConfig.getLocalization("error.login.regex"));
            return true;
        }
        return false;
    }

    private boolean checkPassword() {
        return this.FIELD_PASSWORD.getPassword().length < 1;
    }

    private boolean hasOtherWindows(JFrameLocalization jFrameLocalization) {
        for (Frame frame : JFrame.getFrames()) {
            if (!frame.isVisible() || frame == jFrameLocalization) continue;
            return true;
        }
        return false;
    }

    public LoginForm(JFrameLocalization jFrameLocalization) {
        this.$$$setupUI$$$();
        this.BUTTON_OFFLINE.addActionListener(actionEvent -> {
            this.ERROR_LABEL.setText("");
            if (this.checkLogin()) {
                return;
            }
            Main.log("Logging in \"offline\" mode...");
            String string = this.FIELD_LOGIN.getText();
            if (StaticConfig.getInstance().accounts.stream().anyMatch(accountData -> accountData.username.equalsIgnoreCase(string))) {
                this.ERROR_LABEL.setText(StaticConfig.getLocalization("error.account.exists"));
                return;
            }
            StaticConfig.getInstance().addAccount(string, "0xDEADBEEF", false, true);
            StaticConfig.getInstance().saveSafe();
            if (!this.hasOtherWindows(jFrameLocalization)) {
                DialogueSystem.runMainWindow();
            }
            jFrameLocalization.dispose();
        });
        this.BUTTON_LOGIN.addActionListener(actionEvent -> {
            this.ERROR_LABEL.setText("");
            if (this.checkLogin() || this.checkPassword()) {
                return;
            }
            Main.log("Trying to auth...");
            RuBetaAuth ruBetaAuth = new RuBetaAuth();
            ruBetaAuth.username = this.FIELD_LOGIN.getText();
            ruBetaAuth.password = new String(this.FIELD_PASSWORD.getPassword());
            ruBetaAuth.loginAsFrame(jFrameLocalization);
            if (ruBetaAuth.error) {
                return;
            }
            if (StaticConfig.getInstance().accounts.stream().anyMatch(accountData -> accountData.username.equalsIgnoreCase(ruBetaAuth.username))) {
                this.ERROR_LABEL.setText(StaticConfig.getLocalization("error.account.exists"));
                return;
            }
            StaticConfig.getInstance().addAccount(ruBetaAuth.username, ruBetaAuth.token, true, false);
            StaticConfig.getInstance().saveSafe();
            if (!this.hasOtherWindows(jFrameLocalization)) {
                DialogueSystem.runMainWindow();
            }
            jFrameLocalization.dispose();
        });
        this.CLICK_WEBSITE.setCursor(Cursor.getPredefinedCursor(12));
        this.CLICK_WEBSITE.addMouseListener(new MouseAdapter(){

            @Override
            public void mouseClicked(MouseEvent mouseEvent) {
                try {
                    Desktop.getDesktop().browse(new URI("https:
                }
                catch (IOException | URISyntaxException exception) {
                    exception.printStackTrace();
                }
            }
        });
        this.updateLocals();
    }

    @Override
    public JPanel getPanel() {
        return this.MAIN_PANEL;
    }

    @Override
    public void updateLocals() {
        this.BUTTON_LOGIN.setText(StaticConfig.getLocalization("button.login.act"));
        this.BUTTON_OFFLINE.setText(StaticConfig.getLocalization("button.login.offline"));
        this.LABEL_INFO1.setText(StaticConfig.getLocalization("label.login.welcome"));
        this.LABEL_INFO2.setText(StaticConfig.getLocalization("label.login.username"));
        this.LABEL_INFO3.setText(StaticConfig.getLocalization("label.login.password"));
        this.CLICK_WEBSITE.setText("<html><a href=''>" + StaticConfig.getLocalization("label.login.hyperlink") + "</a></html>");
    }

    private void createUIComponents() {
        this.MAIN_PANEL = new JPanelBackground(OperatingSystem.getImage("/gui/background.jpg"));
    }

    private void $$$setupUI$$$() {
        this.createUIComponents();
        JPanel jPanel = this.MAIN_PANEL;
        jPanel.setLayout(new GridLayoutManager(7, 1, new Insets(0, 0, 0, 0), -1, -1, false, false));
        this.IMAGE_PLACEHODLER = new JLabel();
        this.IMAGE_PLACEHODLER.setIcon(new ImageIcon(this.getClass().getResource("/gui/logo.png")));
        this.IMAGE_PLACEHODLER.setText("");
        jPanel.add((Component)this.IMAGE_PLACEHODLER, new GridConstraints(1, 0, 1, 1, 0, 0, 0, 0, null, null, null));
        jPanel.add((Component)new Spacer(), new GridConstraints(6, 0, 1, 1, 0, 2, 1, 6, null, null, null));
        this.LABEL_INFO1 = new JLabel();
        Font font = this.$$$getFont$$$(null, -1, 16, this.LABEL_INFO1.getFont());
        if (font != null) {
            this.LABEL_INFO1.setFont(font);
        }
        this.LABEL_INFO1.setForeground(Color.WHITE);
        this.LABEL_INFO1.setText("label.login.welcome");
        jPanel.add((Component)this.LABEL_INFO1, new GridConstraints(2, 0, 1, 1, 0, 0, 0, 0, null, null, null));
        this.PANEL_LOGIN = new JPanel();
        this.PANEL_LOGIN.setLayout(new GridLayoutManager(4, 3, new Insets(5, 5, 5, 5), 15, 15, false, false));
        this.PANEL_LOGIN.setBorder(BorderFactory.createTitledBorder(BorderFactory.createRaisedBevelBorder(), null, 0, 0, this.$$$getFont$$$(null, -1, -1, this.PANEL_LOGIN.getFont()), Color.BLACK));
        jPanel.add((Component)this.PANEL_LOGIN, new GridConstraints(4, 0, 1, 1, 0, 2, 3, 3, null, null, null));
        this.LABEL_INFO2 = new JLabel();
        this.LABEL_INFO2.setText("label.login.username");
        this.PANEL_LOGIN.add((Component)this.LABEL_INFO2, new GridConstraints(0, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.FIELD_LOGIN = new JTextField();
        this.PANEL_LOGIN.add((Component)this.FIELD_LOGIN, new GridConstraints(0, 1, 1, 2, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.LABEL_INFO3 = new JLabel();
        this.LABEL_INFO3.setText("label.login.password");
        this.PANEL_LOGIN.add((Component)this.LABEL_INFO3, new GridConstraints(1, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.FIELD_PASSWORD = new JPasswordField();
        this.PANEL_LOGIN.add((Component)this.FIELD_PASSWORD, new GridConstraints(1, 1, 1, 2, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.CLICK_WEBSITE = new JLabel();
        Font font2 = this.$$$getFont$$$(null, 1, -1, this.CLICK_WEBSITE.getFont());
        if (font2 != null) {
            this.CLICK_WEBSITE.setFont(font2);
        }
        this.CLICK_WEBSITE.setText("label.login.hyperlink");
        this.PANEL_LOGIN.add((Component)this.CLICK_WEBSITE, new GridConstraints(2, 0, 1, 3, 8, 0, 0, 0, null, null, null));
        this.BUTTON_OFFLINE = new JButton();
        this.BUTTON_OFFLINE.setText("button.login.offline");
        this.PANEL_LOGIN.add((Component)this.BUTTON_OFFLINE, new GridConstraints(3, 2, 1, 1, 4, 0, 3, 0, null, null, null, 1));
        this.BUTTON_LOGIN = new JButton();
        this.BUTTON_LOGIN.setText("button.login.act");
        this.PANEL_LOGIN.add((Component)this.BUTTON_LOGIN, new GridConstraints(3, 0, 1, 2, 8, 0, 3, 0, null, null, null));
        this.ERROR_LABEL = new JLabel();
        this.ERROR_LABEL.setForeground(Color.RED);
        Font font3 = this.$$$getFont$$$(null, 1, 14, this.ERROR_LABEL.getFont());
        if (font3 != null) {
            this.ERROR_LABEL.setFont(font3);
        }
        this.ERROR_LABEL.setText("");
        jPanel.add((Component)this.ERROR_LABEL, new GridConstraints(5, 0, 1, 1, 0, 0, 0, 0, null, null, null));
        jPanel.add((Component)new Spacer(), new GridConstraints(3, 0, 1, 1, 0, 2, 1, 3, null, null, null));
        jPanel.add((Component)new Spacer(), new GridConstraints(0, 0, 1, 1, 0, 2, 1, 6, null, null, null));
    }

    public JComponent $$$getRootComponent$$$() {
        return this.MAIN_PANEL;
    }

    private Font $$$getFont$$$(String string, int n, int n2, Font font) {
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

