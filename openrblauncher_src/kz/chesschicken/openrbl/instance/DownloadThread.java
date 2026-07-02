package kz.chesschicken.openrbl.instance;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JProgressBar;
import kz.chesschicken.openrbl.instance.Dependency;
import kz.chesschicken.openrbl.main.ConsumerNull;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.main.dialog.JFrameLocalization;

public class DownloadThread {
    private static Thread threadDownload;
    private static boolean deprecate1;
    private static JProgressBar bar_1;
    private static JLabel label_1;
    private static JButton button_1;
    public static boolean error;
    public static Exception exc;

    public static void blockLaunch(int max) {
        bar_1.setVisible(true);
        label_1.setVisible(true);
        button_1.setEnabled(false);
        bar_1.setMaximum(max);
    }

    public static void setBlockStatus(int i, String s) {
        bar_1.setValue(i);
        label_1.setText(s);
    }

    public static void setError(Exception s) {
        label_1.setText(s.getMessage());
        bar_1.setValue(100);
        error = true;
        exc = s;
        s.printStackTrace();
    }

    public static void unblockLaunch() {
        bar_1.setVisible(false);
        label_1.setText("");
        label_1.setVisible(false);
        button_1.setEnabled(true);
    }

    public static void setFocus(JProgressBar bar, JLabel label, JButton button) {
        bar_1 = bar;
        label_1 = label;
        button_1 = button;
    }

    public static void setThread(ConsumerNull q) {
        error = false;
        threadDownload = new Thread(() -> {
            bar_1.setVisible(true);
            label_1.setVisible(true);
            bar_1.setMaximum(StaticConfig.CURRENT.dependencies.size());
            bar_1.setValue(0);
            if (!StaticConfig.getInstance().skipCheck) {
                for (Dependency dependency : StaticConfig.CURRENT.dependencies) {
                    label_1.setText(StaticConfig.getLocalization("download.info").replace("$DATA", dependency.toString()));
                    dependency.downloadIfAbsent(StaticConfig.CURRENT.folder);
                    if (error) break;
                    bar_1.setValue(bar_1.getValue() + 1);
                    if (!deprecate1) continue;
                    deprecate1 = false;
                    break;
                }
            }
            if (!error) {
                bar_1.setVisible(false);
                label_1.setVisible(false);
                label_1.setText("");
                button_1.setText(StaticConfig.getLocalization("button.main.play"));
                q.apply();
            } else {
                button_1.setText(StaticConfig.getLocalization("button.main.play"));
                error = false;
            }
        });
    }

    public static void killThread() {
        if (DownloadThread.isThreadRunning()) {
            deprecate1 = true;
        }
    }

    public static boolean isThreadRunning() {
        return threadDownload != null && threadDownload.isAlive();
    }

    public static void runThread() {
        threadDownload.start();
    }

    public static void showError(JFrameLocalization home) {
        JOptionPane.showMessageDialog(home, "\u041e\u0448\u0438\u0431\u043a\u0430 \u0437\u0430\u0433\u0440\u0443\u0437\u043a\u0438 \u043a\u043e\u043d\u0442\u0435\u043d\u0442\u0430...\n" + exc.getMessage(), StaticConfig.getLocalization("title.error"), 0);
    }
}

