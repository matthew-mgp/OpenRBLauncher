package kz.chesschicken.openrbl.system;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import kz.chesschicken.openrbl.main.Main;
import kz.chesschicken.openrbl.system.OperatingSystem;

public class JavaVersion {
    public static String[] generateDataBasedOnReleaseFile(File file) {
        if (!file.getName().endsWith("release")) {
            return new String[]{"NOT_A_RELEASE_FILE"};
        }
        if (!file.exists() || file.isDirectory()) {
            return new String[]{"BROKEN_RELEASE_FILE"};
        }
        try {
            Map<String, String> data = OperatingSystem.readPropertiesFile(file);
            return new String[]{"Implementor: " + data.getOrDefault("IMPLEMENTOR", "NO_IMPLEMENTOR_DATA") + (data.containsKey("IMPLEMENTOR_VERSION") ? "(" + data.get("IMPLEMENTOR_VERSION") + ")" : ""), "Java: " + data.getOrDefault("JAVA_VERSION", "NO_JAVA_VERSION_DATA") + (data.containsKey("JAVA_VERSION_DATE") ? "(" + data.get("JAVA_VERSION_DATE") + ")" : ""), "OS Target: " + data.get("OS_NAME") + " (" + data.get("OS_ARCH") + ")"};
        }
        catch (IOException e) {
            return new String[]{"IO_EXCEPTION: " + e.getMessage()};
        }
    }

    public static String generateJavaVersionInfo(File javaFolder) {
        if (!javaFolder.isDirectory() || !javaFolder.exists()) {
            return "NOT_JAVA_FOLDER";
        }
        if (javaFolder.getName().equals("jre")) {
            javaFolder = javaFolder.getParentFile();
        }
        File releaseFile = new File(javaFolder, "release");
        Main.log("Directory (java.home): " + javaFolder.getAbsolutePath());
        if (releaseFile.exists()) {
            return String.join((CharSequence)"\n", JavaVersion.generateDataBasedOnReleaseFile(releaseFile));
        }
        return "FAULT_WHILE_DETECTING_JAVA_VERSION";
    }

    public static String generateDefaultJavaVersionInfo() {
        File file = new File(System.getProperty("java.home"));
        if (!file.exists() || !file.isDirectory()) {
            return "NO_JAVA_HOME";
        }
        return JavaVersion.generateJavaVersionInfo(file);
    }
}

