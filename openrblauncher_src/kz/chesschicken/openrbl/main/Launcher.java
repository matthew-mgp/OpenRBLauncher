package kz.chesschicken.openrbl.main;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.JButton;
import kz.chesschicken.openrbl.instance.Dependency;
import kz.chesschicken.openrbl.instance.Instance;
import kz.chesschicken.openrbl.instance.ModType;
import kz.chesschicken.openrbl.main.Main;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.system.OperatingSystem;

public class Launcher {
    private Thread threadMinecraft;
    private static boolean interrupt1;
    private static Launcher launcher;

    public void setGUILaunch(JButton button, Instance instance) {
        button.setText(StaticConfig.getLocalization("button.main.stopgame"));
        button.setEnabled(false);
        this.threadMinecraft = new Thread(() -> {
            try {
                ProcessBuilder builder = Launcher.getInstance().generateProcessMC(instance);
                Process p = builder.start();
                OperatingSystem.customInheritIO(p.getInputStream(), System.out);
                OperatingSystem.customInheritIO(p.getErrorStream(), System.err);
                button.setEnabled(true);
                while (p.isAlive()) {
                    if (interrupt1) {
                        interrupt1 = false;
                        p.destroy();
                        break;
                    }
                    Thread.sleep(1000L);
                }
                button.setText(StaticConfig.getLocalization("button.main.play"));
                Main.log("Minecraft process terminated!");
            }
            catch (IOException | InterruptedException e) {
                e.printStackTrace();
            }
        });
    }

    public boolean isLaunched() {
        return this.threadMinecraft != null && this.threadMinecraft.isAlive();
    }

    public void stopNicely() {
        if (this.threadMinecraft != null && this.threadMinecraft.isAlive()) {
            Main.log("Terminating minecraft process thread...");
            interrupt1 = true;
        }
    }

    public void launch() {
        if (this.threadMinecraft != null) {
            Main.log("Launching minecraft process thread...");
            this.threadMinecraft.start();
        }
    }

    public ProcessBuilder generateProcessMC(Instance instance) {
        ArrayList<String> command = new ArrayList<String>();
        command.add(this.buildLineJava(instance));
        command.addAll(this.buildJVMArgs(instance));
        command.add(this.buildLineNatives(instance));
        command.addAll(this.buildClasspath(instance));
        command.addAll(this.buildProgramArgs(instance));
        OperatingSystem.deleteFromList(command, s -> s.trim().length() < 1);
        ProcessBuilder builder = new ProcessBuilder(command);
        Main.log("Running minecraft as: " + String.join((CharSequence)" ", builder.command()).replace(StaticConfig.getInstance().token, "<TOKEN_VALUE>"));
        builder.directory(StaticConfig.CURRENT.folder);
        return builder;
    }

    private String buildLineJava(Instance instance) {
        return new File(instance.useAuto ? System.getProperty("java.home") : instance.javaPath, "bin" + File.separatorChar + OperatingSystem.getExecutable("java")).getAbsolutePath();
    }

    private List<String> buildJVMArgs(Instance instance) {
        ArrayList<String> a = new ArrayList<String>();
        a.add("-Xms" + instance.memoryXms + "M");
        a.add("-Xmx" + instance.memoryXmx + "M");
        if (instance.useJVMArgs) {
            Collections.addAll(a, instance.jvmargs.split(" "));
        }
        return a;
    }

    private String buildLineNatives(Instance instance) {
        if (instance.dependencies.size() < 1) {
            return "";
        }
        StringBuilder builder = new StringBuilder();
        builder.append("-Djava.library.path=");
        for (Dependency dependency : instance.dependencies) {
            if (!dependency.enabled || dependency.type != ModType.NATIVE_MAVEN_LIBRARY && dependency.type != ModType.LOCAL_NATIVE_PATH) continue;
            File f = dependency.accessFile(instance.folder);
            builder.append(f.getAbsolutePath()).append(File.pathSeparatorChar);
        }
        String a = builder.toString();
        if (a.endsWith(File.pathSeparator)) {
            a = a.substring(0, a.length() - 1);
        }
        return a;
    }

    private List<String> buildClasspath(Instance instance) {
        ArrayList<String> a = new ArrayList<String>();
        if (instance.dependencies.size() < 1) {
            return a;
        }
        a.add("-cp");
        StringBuilder builder = new StringBuilder();
        for (Dependency dependency : instance.dependencies) {
            if (!dependency.enabled || dependency.type != ModType.MAVEN_LIBRARY && dependency.type != ModType.LOCAL_JAR && dependency.type != ModType.RUBETA_AUTOUPDATE) continue;
            File f = dependency.accessFile(instance.folder);
            builder.append(f.getAbsolutePath()).append(File.pathSeparatorChar);
        }
        String q = builder.toString();
        if (q.endsWith(File.pathSeparator)) {
            q = q.substring(0, q.length() - 1);
        }
        a.add(q);
        return a;
    }

    private List<String> buildProgramArgs(Instance instance) {
        ArrayList<String> a = new ArrayList<String>();
        Collections.addAll(a, instance.launchargs.replace("$USERNAME", StaticConfig.getInstance().username).replace("$TOKEN", StaticConfig.getInstance().token).replace("$GAME_DIR", instance.folder.getAbsolutePath()).split(" "));
        return a;
    }

    public static Launcher getInstance() {
        if (launcher == null) {
            launcher = new Launcher();
        }
        return launcher;
    }
}

