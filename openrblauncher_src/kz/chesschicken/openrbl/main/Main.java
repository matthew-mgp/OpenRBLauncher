package kz.chesschicken.openrbl.main;

import com.formdev.flatlaf.FlatLightLaf;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.UIManager;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.main.ThreadKiller;
import kz.chesschicken.openrbl.main.dialog.DialogueSystem;
import kz.chesschicken.openrbl.main.logger.SystemLogger;

public class Main {
    public static final String TITLE = "OpenRBLauncher alpha-0.6";
    private static final SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss");

    public static void main(String[] stringArray) {
        if (!new File("rubeta", "openrblauncher.config").exists()) {
            try {
                UIManager.setLookAndFeel(new FlatLightLaf());
            }
            catch (Exception exception) {
                System.err.println("Java grohnulas, poka pytalas sdelat' dizain launchera v vashem vedre krasivym.");
            }
            SystemLogger.getInstance().start();
            DialogueSystem.runCenterDialog(DialogueSystem.generateLangSelectionDialog(), true);
        } else {
            StaticConfig.init();
            SystemLogger.getInstance().start();
            if (StaticConfig.getInstance().logged || StaticConfig.getInstance().offline) {
                DialogueSystem.runMainWindow();
            } else {
                DialogueSystem.runCenterDialog(DialogueSystem.generateLoginDialog(), true);
            }
        }
        new ThreadKiller().start();
    }

    public static void log(String string) {
        System.out.println("[" + formatter.format(new Date(System.currentTimeMillis())) + "] [OpenRBLauncher] " + string);
    }
}

