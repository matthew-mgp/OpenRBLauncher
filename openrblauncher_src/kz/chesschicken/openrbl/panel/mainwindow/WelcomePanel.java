package kz.chesschicken.openrbl.panel.mainwindow;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import com.intellij.uiDesigner.core.Spacer;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Insets;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.plaf.FontUIResource;
import javax.swing.text.StyleContext;
import kz.chesschicken.openrbl.auth.RuBetaAuth;
import kz.chesschicken.openrbl.instance.DownloadThread;
import kz.chesschicken.openrbl.instance.Instance;
import kz.chesschicken.openrbl.instance.InstanceProvider;
import kz.chesschicken.openrbl.main.Data;
import kz.chesschicken.openrbl.main.Launcher;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.main.dialog.DialogueSystem;
import kz.chesschicken.openrbl.main.dialog.IHavePanel;
import kz.chesschicken.openrbl.main.dialog.JFrameLocalization;
import kz.chesschicken.openrbl.main.dialog.JTextPaneBackground;
import kz.chesschicken.openrbl.system.OperatingSystem;

public class WelcomePanel
implements IHavePanel {
    private final JFrameLocalization jFrameLocalization;
    private JPanel MAIN_PANEL;
    private JPanel PANEL_INFO;
    private JButton BUTTON_LOGOUT;
    private JButton BUTTON_PLAY;
    private JCheckBox CB_OFFLINE;
    private JLabel LABEL_USERNAME;
    private JLabel LABEL_INFO1;
    private JComboBox<Instance> CB_INSTANCE;
    private JButton BUTTON_INSTANCE;
    private JScrollPane TA_SCROLL;
    private JButton BUTTON_ADD;
    private JPanel PANEL_A1;
    private JProgressBar PROGRESS_BAR;
    private JLabel LABEL_INFO;
    private JTextPane TD_NEWS;
    private JCheckBox CB_NOCHECK;
    private JButton BUTTON_DEL;
    private JComboBox<String> CB_ACCOUNTS;
    private JButton BUTTON_ADD_ACCOUNT;
    private JButton BUTTON_DEL_ACCOUNT;
    private JLabel LABEL_ACCOUNT;
    private static JTextPane tempStaticNewsLab;
    private static JComboBox<Instance> tempComboBox;

    public static void updateURL() {
        if (tempStaticNewsLab != null) {
            new Thread(() -> {
                tempStaticNewsLab.setContentType("text/html");
                tempStaticNewsLab.setText("<html>" + Data.getNews(StaticConfig.getInstance().newsUrl) + "</html>");
            }).start();
        }
    }

    public static void refreshPage() {
        if (tempStaticNewsLab != null) {
            ((JTextPaneBackground)tempStaticNewsLab).loadImage();
            tempStaticNewsLab.updateUI();
        }
    }

    public static void refreshList() {
        if (tempComboBox != null) {
            WelcomePanel.refresh(tempComboBox);
        }
    }

    public static void refresh(JComboBox<Instance> jComboBox) {
        jComboBox.removeAllItems();
        for (Instance instance : InstanceProvider.instanceList) {
            jComboBox.addItem(instance);
        }
        boolean bl = true;
        for (int i = 0; i < jComboBox.getItemCount(); ++i) {
            if (!jComboBox.getItemAt((int)i).id.equals(StaticConfig.getInstance().currentInstance)) continue;
            jComboBox.setSelectedIndex(i);
            bl = false;
            break;
        }
        if (bl) {
            jComboBox.setSelectedIndex(0);
        }
    }

    private void update_current() {
        if (this.CB_INSTANCE.getSelectedItem() != null) {
            StaticConfig.CURRENT = (Instance)this.CB_INSTANCE.getSelectedItem();
        }
    }

    private void refreshAccountList() {
        this.CB_ACCOUNTS.removeAllItems();
        String longest = "";
        for (StaticConfig.AccountData accountData : StaticConfig.getInstance().accounts) {
            String string = accountData.username;
            if (accountData.offline) {
                string = string + " [Offline]";
            }
            this.CB_ACCOUNTS.addItem(string);
            if (string.length() > longest.length()) {
                longest = string;
            }
        }
        if (longest.length() > 0) {
            this.CB_ACCOUNTS.setPrototypeDisplayValue(longest);
        } else {
            this.CB_ACCOUNTS.setPrototypeDisplayValue("UsernameUsernameUsernameUsername");
        }
        if (StaticConfig.getInstance().activeAccountIndex >= 0 && StaticConfig.getInstance().activeAccountIndex < StaticConfig.getInstance().accounts.size()) {
            this.CB_ACCOUNTS.setSelectedIndex(StaticConfig.getInstance().activeAccountIndex);
        }
        this.PANEL_INFO.revalidate();
        this.PANEL_INFO.repaint();
        jFrameLocalization.pack();
    }

    public WelcomePanel(JFrameLocalization jFrameLocalization) {
        this.jFrameLocalization = jFrameLocalization;
        this.$$$setupUI$$$();
        this.CB_ACCOUNTS.setMaximumRowCount(8);
        this.CB_ACCOUNTS.setPrototypeDisplayValue("Username16Chars16");
        tempStaticNewsLab = this.TD_NEWS;
        tempComboBox = this.CB_INSTANCE;
        WelcomePanel.updateURL();
        this.CB_INSTANCE.addActionListener(actionEvent -> this.update_current());
        this.refreshAccountList();
        this.CB_ACCOUNTS.addActionListener(actionEvent -> {
            int n = this.CB_ACCOUNTS.getSelectedIndex();
            if (n >= 0 && n < StaticConfig.getInstance().accounts.size()) {
                StaticConfig.getInstance().switchToAccount(n);
                StaticConfig.getInstance().saveSafe();
                this.updateLocals();
            }
        });
        this.BUTTON_ADD_ACCOUNT.addActionListener(actionEvent -> {
            JFrameLocalization loginFrame = DialogueSystem.generateLoginDialog();
            loginFrame.addWindowListener(new WindowAdapter(){

                @Override
                public void windowClosed(WindowEvent windowEvent) {
                    WelcomePanel.this.refreshAccountList();
                    WelcomePanel.this.updateLocals();
                }
            });
            DialogueSystem.runCenterDialog(loginFrame, false);
        });
        this.BUTTON_DEL_ACCOUNT.addActionListener(actionEvent -> {
            int n = this.CB_ACCOUNTS.getSelectedIndex();
            if (n >= 0) {
                String string = StaticConfig.getInstance().accounts.get((int)n).username;
                int n2 = JOptionPane.showConfirmDialog(this.MAIN_PANEL, String.format(StaticConfig.getLocalization("account.delete_confirm"), string), "OpenRBLauncher alpha-0.6", 0);
                if (n2 == 0) {
                    StaticConfig.getInstance().removeAccount(n);
                    StaticConfig.getInstance().saveSafe();
                    if (StaticConfig.getInstance().accounts.isEmpty()) {
                        jFrameLocalization.dispose();
                        StaticConfig.getInstance().logged = false;
                        StaticConfig.getInstance().saveSafe();
                        DialogueSystem.runCenterDialog(DialogueSystem.generateLoginDialog(), true);
                    } else {
                        this.refreshAccountList();
                        this.updateLocals();
                    }
                }
            }
        });
        this.BUTTON_PLAY.addActionListener(actionEvent -> {
            if (Launcher.getInstance().isLaunched()) {
                if (JOptionPane.showConfirmDialog(this.MAIN_PANEL, StaticConfig.getLocalization("main.stop"), "OpenRBLauncher alpha-0.6", 0) == 0) {
                    Launcher.getInstance().stopNicely();
                }
                return;
            }
            if (!DownloadThread.isThreadRunning()) {
                if (!StaticConfig.getInstance().offline) {
                    RuBetaAuth ruBetaAuth = new RuBetaAuth();
                    ruBetaAuth.username = StaticConfig.getInstance().username;
                    ruBetaAuth.token = StaticConfig.getInstance().token;
                    ruBetaAuth.refreshToken();
                    if (ruBetaAuth.error) {
                        JOptionPane.showMessageDialog(jFrameLocalization, StaticConfig.getLocalization("error.instance.1"), StaticConfig.getLocalization("title.error"), 0);
                        return;
                    }
                    StaticConfig.getInstance().token = ruBetaAuth.token;
                    StaticConfig.getInstance().saveSafe();
                }
                DownloadThread.setThread(() -> {
                    Launcher.getInstance().setGUILaunch(this.BUTTON_PLAY, StaticConfig.CURRENT);
                    Launcher.getInstance().launch();
                });
                DownloadThread.runThread();
                this.BUTTON_PLAY.setText(StaticConfig.getLocalization("button.main.stop"));
            } else if (JOptionPane.showConfirmDialog(this.MAIN_PANEL, StaticConfig.getLocalization("main.stop"), "OpenRBLauncher alpha-0.6", 0) == 0) {
                DownloadThread.killThread();
                this.PROGRESS_BAR.setVisible(false);
                this.LABEL_INFO.setVisible(false);
                this.LABEL_INFO.setText("");
                this.BUTTON_PLAY.setText(StaticConfig.getLocalization("button.main.play"));
            }
        });
        this.BUTTON_ADD.addActionListener(actionEvent -> {
            if (!DialogueSystem.locked) {
                DialogueSystem.runAddInstanceWindow();
            }
        });
        this.BUTTON_INSTANCE.addActionListener(actionEvent -> {
            if (!DialogueSystem.locked) {
                DialogueSystem.runInstanceWindow();
            }
        });
        this.BUTTON_DEL.addActionListener(actionEvent -> {
            if (InstanceProvider.instanceList.size() < 2) {
                JOptionPane.showMessageDialog(jFrameLocalization, StaticConfig.getLocalization("error.instance.5"), StaticConfig.getLocalization("title.error"), 0);
                return;
            }
            if (JOptionPane.showConfirmDialog(this.MAIN_PANEL, String.format(StaticConfig.getLocalization("instance.delete"), StaticConfig.CURRENT.name), "OpenRBLauncher alpha-0.6", 0) == 0) {
                try {
                    OperatingSystem.deleteFolder(StaticConfig.CURRENT.folder);
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
                InstanceProvider.generateList();
                WelcomePanel.refreshList();
                this.CB_INSTANCE.setSelectedIndex(0);
            }
        });
        this.CB_OFFLINE.setSelected(StaticConfig.getInstance().offline);
        this.CB_NOCHECK.setSelected(StaticConfig.getInstance().skipCheck);
        if (!StaticConfig.getInstance().logged) {
            this.CB_OFFLINE.setSelected(StaticConfig.getInstance().offline);
            this.CB_OFFLINE.setEnabled(false);
        }
        this.CB_OFFLINE.addActionListener(actionEvent -> {
            StaticConfig.getInstance().offline = this.CB_OFFLINE.isSelected();
            StaticConfig.getInstance().saveSafe();
        });
        this.CB_NOCHECK.addActionListener(actionEvent -> {
            StaticConfig.getInstance().skipCheck = this.CB_NOCHECK.isSelected();
            StaticConfig.getInstance().saveSafe();
        });
        this.PROGRESS_BAR.setVisible(false);
        this.LABEL_INFO.setText("");
        this.LABEL_INFO.setVisible(false);
        DownloadThread.setFocus(this.PROGRESS_BAR, this.LABEL_INFO, this.BUTTON_PLAY);
        InstanceProvider.initFromWindow();
        this.update_current();
        WelcomePanel.refresh(tempComboBox);
        this.updateLocals();
    }

    @Override
    public JPanel getPanel() {
        return this.MAIN_PANEL;
    }

    @Override
    public void updateLocals() {
        this.LABEL_USERNAME.setText(StaticConfig.getLocalization("label.main.username").replace("$NAME", StaticConfig.getInstance().username));
        this.LABEL_INFO1.setText(StaticConfig.getLocalization("label.main.info").replace("$VERSION", StaticConfig.CURRENT != null ? StaticConfig.CURRENT.version : "?"));
        this.CB_OFFLINE.setSelected(StaticConfig.getInstance().offline);
        this.CB_OFFLINE.setEnabled(StaticConfig.getInstance().logged);
        this.CB_OFFLINE.setText(StaticConfig.getLocalization("checkbox.main.offline"));
        this.CB_NOCHECK.setText(StaticConfig.getLocalization("checkbox.main.check"));
        this.BUTTON_INSTANCE.setText(StaticConfig.getLocalization("button.main.instance"));
        this.BUTTON_PLAY.setText(StaticConfig.getLocalization("button.main.play"));
        this.BUTTON_ADD.setText(StaticConfig.getLocalization("button.main.add"));
        this.BUTTON_DEL.setText(StaticConfig.getLocalization("button.main.delete"));
        this.LABEL_ACCOUNT.setText(StaticConfig.getLocalization("label.main.account"));
        this.BUTTON_ADD_ACCOUNT.setText(StaticConfig.getLocalization("button.main.add_account"));
        this.BUTTON_DEL_ACCOUNT.setText(StaticConfig.getLocalization("button.main.del_account"));
    }

    private void createUIComponents() {
        this.TD_NEWS = new JTextPaneBackground();
    }

    private void $$$setupUI$$$() {
        this.MAIN_PANEL = new JPanel();
        this.MAIN_PANEL.setLayout(new GridLayoutManager(4, 2, new Insets(2, 2, 2, 2), -1, -1, false, false));
        Spacer spacer = new Spacer();
        this.MAIN_PANEL.add((Component)spacer, new GridConstraints(0, 0, 3, 1, 0, 2, 1, 6, null, null, null));
        this.TA_SCROLL = new JScrollPane();
        this.createUIComponents();
        JTextPane jTextPane = this.TD_NEWS;
        jTextPane.setEditable(false);
        Font font = this.$$$getFont$$$(null, -1, 14, jTextPane.getFont());
        if (font != null) {
            jTextPane.setFont(font);
        }
        jTextPane.setForeground(Color.WHITE);
        this.TA_SCROLL.setViewportView(jTextPane);
        this.MAIN_PANEL.add((Component)this.TA_SCROLL, new GridConstraints(0, 1, 1, 1, 0, 3, 7, 7, null, null, null));
        this.LABEL_INFO = new JLabel();
        this.LABEL_INFO.setText("");
        this.MAIN_PANEL.add((Component)this.LABEL_INFO, new GridConstraints(1, 1, 1, 1, 0, 0, 0, 0, null, null, null));
        this.PROGRESS_BAR = new JProgressBar();
        this.PROGRESS_BAR.setStringPainted(true);
        this.MAIN_PANEL.add((Component)this.PROGRESS_BAR, new GridConstraints(2, 1, 1, 1, 0, 3, 6, 0, null, null, null));
        this.PANEL_INFO = new JPanel();
        this.PANEL_INFO.setLayout(new GridLayoutManager(4, 5, new Insets(5, 5, 5, 5), -1, -1, false, false));
        this.PANEL_INFO.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), null, 0, 0, null, null));
        this.MAIN_PANEL.add((Component)this.PANEL_INFO, new GridConstraints(3, 0, 1, 2, 0, 3, 3, 3, null, null, null));
        this.LABEL_USERNAME = new JLabel();
        this.LABEL_USERNAME.setText("label.main.username");
        this.PANEL_INFO.add((Component)this.LABEL_USERNAME, new GridConstraints(0, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.LABEL_INFO1 = new JLabel();
        this.LABEL_INFO1.setText("label.main.info");
        this.PANEL_INFO.add((Component)this.LABEL_INFO1, new GridConstraints(0, 1, 1, 1, 8, 0, 0, 0, null, null, null));
        this.BUTTON_PLAY = new JButton();
        this.BUTTON_PLAY.setText("button.main.play");
        this.PANEL_INFO.add((Component)this.BUTTON_PLAY, new GridConstraints(0, 4, 1, 1, 0, 1, 3, 0, null, null, null));
        this.CB_INSTANCE = new JComboBox();
        this.PANEL_INFO.add(this.CB_INSTANCE, new GridConstraints(1, 0, 1, 1, 0, 1, 2, 0, null, null, null));
        this.BUTTON_INSTANCE = new JButton();
        this.BUTTON_INSTANCE.setText("button.main.instance");
        this.PANEL_INFO.add((Component)this.BUTTON_INSTANCE, new GridConstraints(1, 1, 1, 1, 0, 1, 3, 0, null, null, null));
        this.BUTTON_ADD = new JButton();
        this.BUTTON_ADD.setText("button.main.add");
        this.PANEL_INFO.add((Component)this.BUTTON_ADD, new GridConstraints(1, 2, 1, 1, 0, 1, 3, 0, null, null, null));
        this.BUTTON_DEL = new JButton();
        this.BUTTON_DEL.setText("button.main.delete");
        this.PANEL_INFO.add((Component)this.BUTTON_DEL, new GridConstraints(1, 3, 1, 1, 0, 1, 3, 0, null, null, null));
        this.CB_OFFLINE = new JCheckBox();
        this.CB_OFFLINE.setSelected(false);
        this.CB_OFFLINE.setText("checkbox.main.offline");
        this.PANEL_INFO.add((Component)this.CB_OFFLINE, new GridConstraints(1, 4, 1, 1, 8, 0, 3, 0, null, null, null));
        this.LABEL_ACCOUNT = new JLabel();
        this.LABEL_ACCOUNT.setText("label.main.account");
        this.PANEL_INFO.add((Component)this.LABEL_ACCOUNT, new GridConstraints(2, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.CB_ACCOUNTS = new JComboBox();
        this.PANEL_INFO.add(this.CB_ACCOUNTS, new GridConstraints(2, 1, 1, 1, 0, 1, 1, 0, null, null, null));
        this.BUTTON_ADD_ACCOUNT = new JButton();
        this.BUTTON_ADD_ACCOUNT.setText("button.main.add_account");
        this.PANEL_INFO.add((Component)this.BUTTON_ADD_ACCOUNT, new GridConstraints(2, 2, 1, 1, 0, 1, 3, 0, null, null, null));
        this.BUTTON_DEL_ACCOUNT = new JButton();
        this.BUTTON_DEL_ACCOUNT.setText("button.main.del_account");
        this.PANEL_INFO.add((Component)this.BUTTON_DEL_ACCOUNT, new GridConstraints(2, 3, 1, 1, 0, 1, 3, 0, null, null, null));
        this.CB_NOCHECK = new JCheckBox();
        this.CB_NOCHECK.setText("checkbox.main.check");
        this.PANEL_INFO.add((Component)this.CB_NOCHECK, new GridConstraints(2, 4, 1, 1, 8, 0, 3, 0, null, null, null));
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

