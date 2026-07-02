package kz.chesschicken.openrbl.main.dialog;

import java.awt.Dimension;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.function.Function;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import kz.chesschicken.openrbl.instance.Instance;
import kz.chesschicken.openrbl.instance.InstanceProvider;
import kz.chesschicken.openrbl.main.ConsumerNull;
import kz.chesschicken.openrbl.main.ReturnWithResult;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.main.dialog.IHavePanel;
import kz.chesschicken.openrbl.main.dialog.JFrameLocalization;
import kz.chesschicken.openrbl.panel.WindowA;
import kz.chesschicken.openrbl.panel.add.AddLocalJar;
import kz.chesschicken.openrbl.panel.add.AddMavenDependency;
import kz.chesschicken.openrbl.panel.create.BlankInstance;
import kz.chesschicken.openrbl.panel.create.ImportInstance;
import kz.chesschicken.openrbl.panel.dialog.LangSelect;
import kz.chesschicken.openrbl.panel.dialog.LoginForm;
import kz.chesschicken.openrbl.panel.instance.GeneralManage;
import kz.chesschicken.openrbl.panel.instance.JavaSelection;
import kz.chesschicken.openrbl.panel.instance.ModsSelection;
import kz.chesschicken.openrbl.panel.mainwindow.LauncherSettings;
import kz.chesschicken.openrbl.panel.mainwindow.WelcomePanel;
import kz.chesschicken.openrbl.system.OperatingSystem;

public class DialogueSystem {
    private static ImageIcon imageIcon;
    public static boolean locked;

    public static Image getImageIcon() {
        if (imageIcon == null) {
            imageIcon = new ImageIcon(OperatingSystem.getImage("/gui/icon.png"));
        }
        return imageIcon.getImage();
    }

    public static void runDialog(JFrameLocalization jFrameLocalization, boolean bl) {
        jFrameLocalization.setDefaultCloseOperation(bl ? 3 : 2);
        jFrameLocalization.pack();
        jFrameLocalization.setVisible(true);
    }

    public static void runCenterDialog(JFrameLocalization jFrameLocalization, boolean bl) {
        jFrameLocalization.setDefaultCloseOperation(bl ? 3 : 2);
        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int n = (int)((dimension.getWidth() - (double)jFrameLocalization.getWidth()) / 2.0);
        int n2 = (int)((dimension.getHeight() - (double)jFrameLocalization.getHeight()) / 2.0);
        jFrameLocalization.setLocation(n, n2);
        jFrameLocalization.pack();
        jFrameLocalization.setVisible(true);
    }

    public static void throwErrorDialogue(String string) {
        JOptionPane.showMessageDialog(null, StaticConfig.getLocalization("error." + string), StaticConfig.getLocalization("title.error"), 0);
    }

    public static void throwErrorDialogue(JTextField jTextField) {
        DialogueSystem.throwErrorDialogue(jTextField.getName().replace("_", ".").replace(".TF", "").toLowerCase());
    }

    public static void runMainWindow() {
        JFrameLocalization jFrameLocalization = new JFrameLocalization();
        WindowA windowA = new WindowA();
        windowA.getTabsTool().addTab(StaticConfig.getLocalization("tab.welcome"), new WelcomePanel(jFrameLocalization).getPanel());
        windowA.getTabsTool().addTab(StaticConfig.getLocalization("tab.options"), new LauncherSettings(jFrameLocalization).getPanel());
        jFrameLocalization.set(windowA);
        jFrameLocalization.setTitle("OpenRBLauncher alpha-0.6");
        jFrameLocalization.setMinimumSize(new Dimension(900, 500));
        jFrameLocalization.setSize(new Dimension(900, 500));
        jFrameLocalization.setDefaultCloseOperation(3);
        jFrameLocalization.setResizable(true);
        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int n = (int)((dimension.getWidth() - 900.0) / 2.0);
        int n2 = (int)((dimension.getHeight() - 500.0) / 2.0);
        jFrameLocalization.setLocation(n, n2);
        jFrameLocalization.setIconImage(DialogueSystem.getImageIcon());
        jFrameLocalization.setVisible(true);
    }

    public static void runAddModWindow(final ConsumerNull consumerNull) {
        ModsSelection.addLocked = true;
        JFrameLocalization jFrameLocalization = new JFrameLocalization();
        WindowA windowA = new WindowA();
        windowA.getTabsTool().addTab(StaticConfig.getLocalization("tab.mod.local"), new AddLocalJar(jFrameLocalization).getPanel());
        windowA.getTabsTool().addTab(StaticConfig.getLocalization("tab.mod.maven"), new AddMavenDependency(jFrameLocalization).getPanel());
        jFrameLocalization.set(windowA);
        jFrameLocalization.setTitle("OpenRBLauncher alpha-0.6");
        jFrameLocalization.setMinimumSize(new Dimension(500, 300));
        jFrameLocalization.setSize(new Dimension(500, 300));
        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int n = (int)((dimension.getWidth() - (double)jFrameLocalization.getWidth()) / 2.0);
        int n2 = (int)((dimension.getHeight() - (double)jFrameLocalization.getHeight()) / 2.0);
        jFrameLocalization.setLocation(n, n2);
        jFrameLocalization.setIconImage(DialogueSystem.getImageIcon());
        jFrameLocalization.setDefaultCloseOperation(2);
        jFrameLocalization.addWindowListener(new WindowAdapter(){

            @Override
            public void windowClosed(WindowEvent windowEvent) {
                ModsSelection.addLocked = false;
                consumerNull.apply();
            }
        });
        jFrameLocalization.pack();
        jFrameLocalization.setVisible(true);
    }

    public static void runAddInstanceWindow() {
        locked = true;
        JFrameLocalization jFrameLocalization = new JFrameLocalization();
        WindowA windowA = new WindowA();
        windowA.getTabsTool().addTab(StaticConfig.getLocalization("tab.instance.blank"), new BlankInstance(jFrameLocalization).getPanel());
        windowA.getTabsTool().addTab(StaticConfig.getLocalization("tab.instance.import"), new ImportInstance(jFrameLocalization).getPanel());
        jFrameLocalization.set(windowA);
        jFrameLocalization.setTitle("OpenRBLauncher alpha-0.6");
        jFrameLocalization.setMinimumSize(new Dimension(700, 300));
        jFrameLocalization.setSize(new Dimension(700, 300));
        jFrameLocalization.setResizable(false);
        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int n = (int)((dimension.getWidth() - (double)jFrameLocalization.getWidth()) / 2.0);
        int n2 = (int)((dimension.getHeight() - (double)jFrameLocalization.getHeight()) / 2.0);
        jFrameLocalization.setLocation(n, n2);
        jFrameLocalization.setIconImage(DialogueSystem.getImageIcon());
        jFrameLocalization.setDefaultCloseOperation(2);
        jFrameLocalization.addWindowListener(new WindowAdapter(){

            @Override
            public void windowClosed(WindowEvent windowEvent) {
                locked = false;
            }
        });
        jFrameLocalization.setVisible(true);
    }

    public static void runInstanceWindow() {
        locked = true;
        WindowA windowA = new WindowA();
        JFrameLocalization jFrameLocalization = new JFrameLocalization();
        windowA.getTabsTool().addTab(StaticConfig.getLocalization("tab.instance.mods"), new ModsSelection(jFrameLocalization).getPanel());
        windowA.getTabsTool().addTab(StaticConfig.getLocalization("tab.instance.manage"), new GeneralManage(jFrameLocalization).getPanel());
        windowA.getTabsTool().addTab(StaticConfig.getLocalization("tab.instance.java"), new JavaSelection(jFrameLocalization).getPanel());
        jFrameLocalization.set(windowA);
        jFrameLocalization.setIconImage(DialogueSystem.getImageIcon());
        jFrameLocalization.setTitle("OpenRBLauncher alpha-0.6 (" + StaticConfig.CURRENT.name + ")");
        jFrameLocalization.setMinimumSize(new Dimension(600, 600));
        jFrameLocalization.setDefaultCloseOperation(2);
        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int n = (int)((dimension.getWidth() - (double)jFrameLocalization.getWidth()) / 2.0);
        int n2 = (int)((dimension.getHeight() - (double)jFrameLocalization.getHeight()) / 2.0);
        jFrameLocalization.setLocation(n, n2);
        jFrameLocalization.addWindowListener(new WindowAdapter(){

            @Override
            public void windowClosed(WindowEvent windowEvent) {
                locked = false;
            }
        });
        jFrameLocalization.pack();
        jFrameLocalization.setVisible(true);
    }

    public static JFrameLocalization generateEasyDialogue(Function<JFrameLocalization, IHavePanel> function, String string) {
        return DialogueSystem.generateEasyDialogue(function, string, 500, 300);
    }

    public static JFrameLocalization generateEasyDialogue(Function<JFrameLocalization, IHavePanel> function, String string, int n, int n2) {
        JFrameLocalization jFrameLocalization = new JFrameLocalization();
        jFrameLocalization.setTitle(string);
        jFrameLocalization.setMinimumSize(new Dimension(n, n2));
        jFrameLocalization.setDefaultCloseOperation(2);
        jFrameLocalization.set(function.apply(jFrameLocalization));
        jFrameLocalization.pack();
        jFrameLocalization.setIconImage(DialogueSystem.getImageIcon());
        return jFrameLocalization;
    }

    public static JFrameLocalization generateLoginDialog() {
        JFrameLocalization jFrameLocalization = DialogueSystem.generateEasyDialogue(LoginForm::new, "OpenRBLauncher alpha-0.6", 500, 700);
        jFrameLocalization.setResizable(false);
        return jFrameLocalization;
    }

    public static JFrameLocalization generateLangSelectionDialog() {
        return DialogueSystem.generateEasyDialogue(LangSelect::new, "OpenRBLauncher alpha-0.6", 550, 300);
    }

    public static boolean commitInstanceSaveAction(Instance instance) {
        ReturnWithResult<Exception> returnWithResult = InstanceProvider.putInstance(instance);
        if (returnWithResult.result != 0) {
            JOptionPane.showMessageDialog(null, StaticConfig.getLocalization("error.instance.0").replace("$ERROR", returnWithResult.value != null ? ((Exception)returnWithResult.value).getMessage() : "NO_EXCEPTION_FOUND"), StaticConfig.getLocalization("title.error"), 0);
            return false;
        }
        return true;
    }
}

