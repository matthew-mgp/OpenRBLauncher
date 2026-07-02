package kz.chesschicken.openrbl.system;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Predicate;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import javax.imageio.ImageIO;
import kz.chesschicken.openrbl.main.ICopyable;
import org.json.JSONObject;

public class OperatingSystem {
    protected static OSType me;

    public static OSType getOS() {
        if (me == null) {
            String string = System.getProperty("os.name", "generic").toLowerCase(Locale.ENGLISH);
            me = string.contains("mac") || string.contains("darwin") ? OSType.OSX : (string.contains("win") ? OSType.WINDOWS : OSType.LINUX);
        }
        return me;
    }

    public static String getExecutable(String string) {
        if (me == OSType.WINDOWS) {
            return string + ".exe";
        }
        return string;
    }

    public static void deleteFolder(File file) throws IOException {
        Files.walk(file.toPath(), new FileVisitOption[0]).sorted(Comparator.reverseOrder()).forEach(path -> {
            try {
                Files.delete(path);
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
        });
    }

    public static String readInside(String string) {
        return OperatingSystem.readInside(OperatingSystem.class.getResourceAsStream(string));
    }

    public static String readInside(InputStream inputStream) {
        StringBuilder stringBuilder = new StringBuilder();
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));){
            String string;
            while ((string = bufferedReader.readLine()) != null) {
                stringBuilder.append(string).append("\n");
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        return stringBuilder.toString();
    }

    public static BufferedImage getImage(String string) {
        try {
            return ImageIO.read(OperatingSystem.class.getResourceAsStream(string));
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
    }

    public static Image getExternalImage(String string) throws IOException {
        return ImageIO.read(new File(string));
    }

    public static <T> void deleteFromList(List<T> list, Predicate<T> predicate) {
        ArrayList<T> arrayList = new ArrayList<T>();
        for (Object object : list) {
            if (!predicate.test(object)) continue;
            arrayList.add(object);
        }
        for (Object object : arrayList) {
            list.remove(object);
        }
    }

    public static <T extends ICopyable<T>, L extends List<T>> List<T> copy(L l) {
        ArrayList<ICopyable> arrayList = new ArrayList<ICopyable>();
        for (ICopyable iCopyable : l) {
            arrayList.add((ICopyable)iCopyable.getCopy());
        }
        return arrayList;
    }

    public static void customInheritIO(InputStream inputStream, PrintStream printStream) {
        new Thread(() -> {
            Scanner scanner = new Scanner(inputStream);
            while (scanner.hasNextLine()) {
                printStream.println(scanner.nextLine());
            }
        }).start();
    }

    public static void unzip(File file, File file2) throws IOException {
        byte[] byArray = new byte[1024];
        try (ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(file2));){
            ZipEntry zipEntry;
            while ((zipEntry = zipInputStream.getNextEntry()) != null) {
                File file3 = OperatingSystem.newFile(file, zipEntry);
                if (zipEntry.isDirectory()) {
                    if (file3.isDirectory() || file3.mkdirs()) continue;
                    throw new IOException("Failed to create directory " + file3);
                }
                File file4 = file3.getParentFile();
                if (!file4.isDirectory() && !file4.mkdirs()) {
                    throw new IOException("Failed to create directory " + file4);
                }
                try (FileOutputStream fileOutputStream = new FileOutputStream(file3);){
                    int n;
                    while ((n = zipInputStream.read(byArray)) > 0) {
                        fileOutputStream.write(byArray, 0, n);
                    }
                }
            }
        }
    }

    public static File newFile(File file, ZipEntry zipEntry) throws IOException {
        File file2 = new File(file, zipEntry.getName());
        String string = file.getCanonicalPath();
        String string2 = file2.getCanonicalPath();
        if (!string2.startsWith(string + File.separator)) {
            throw new IOException("Entry is outside of the target dir: " + zipEntry.getName());
        }
        return file2;
    }





    public static void unzipSpecificEntry(File file, File file2, String string) throws IOException {
        byte[] byArray = new byte[1024];
        try (ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(file));){
            ZipEntry zipEntry;
            while ((zipEntry = zipInputStream.getNextEntry()) != null) {
                if (!zipEntry.getName().equals(string)) continue;
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    int n;
                    while ((n = zipInputStream.read(byArray)) > 0) {
                        fileOutputStream.write(byArray, 0, n);
                    }
                    return;
                }
                finally {
                    fileOutputStream.close();
                    return;
                }
            }
        }
    }

    static String removeThoseChars(String string) {
        if (string.startsWith("\"") && string.endsWith("\"")) {
            string = string.substring(1, string.length() - 1);
        }
        return string;
    }

    public static Map<String, String> readPropertiesFile(File file) throws IOException {
        List<String> list = OperatingSystem.readFile(file);
        HashMap<String, String> hashMap = new HashMap<String, String>();
        for (String string : list) {
            if (string.length() < 1 || string.startsWith("#")) continue;
            String[] stringArray = string.split("=");
            hashMap.put(OperatingSystem.removeThoseChars(stringArray[0]), OperatingSystem.removeThoseChars(stringArray[1]));
        }
        return hashMap;
    }

    public static List<String> readFile(File file) throws IOException {
        ArrayList<String> arrayList = new ArrayList<String>();
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(file));){
            String string;
            while ((string = bufferedReader.readLine()) != null) {
                arrayList.add(string);
            }
        }
        return arrayList;
    }

    public static void writeFile(File file, String string) throws IOException {
        file.getParentFile().mkdirs();
        try (PrintWriter printWriter = new PrintWriter(file);){
            printWriter.write(string);
        }
    }

    public static void moveElement(List<?> list, int n, int n2) {
        Collections.rotate(list.subList(Math.min(n, n2), Math.max(n2, n) + 1), n > n2 ? 1 : -1);
    }

    public static void packZip(File file, File file2) throws IOException {
        Path path3 = Files.createFile(file2.toPath(), new FileAttribute[0]);
        try (ZipOutputStream zipOutputStream = new ZipOutputStream(Files.newOutputStream(path3, new OpenOption[0]));){
            Path path4 = file.toPath();
            Files.walk(path4, new FileVisitOption[0]).filter(path -> !Files.isDirectory(path, new LinkOption[0])).forEach(path2 -> {
                ZipEntry zipEntry = new ZipEntry(path4.relativize((Path)path2).toString());
                try {
                    zipOutputStream.putNextEntry(zipEntry);
                    Files.copy(path2, zipOutputStream);
                    zipOutputStream.closeEntry();
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
            });
        }
    }

    public static JSONObject loadPackData(File file) throws IOException {
        try (FileInputStream fileInputStream = new FileInputStream(file);
             ZipInputStream zipInputStream = new ZipInputStream(fileInputStream);){
            ZipEntry zipEntry;
            while ((zipEntry = zipInputStream.getNextEntry()) != null) {
                if (!zipEntry.getName().equals("pack.json")) continue;
                JSONObject jSONObject = new JSONObject(OperatingSystem.readInside(zipInputStream));
                return jSONObject;
            }
        }
        return null;
    }

    public static enum OSType {
        WINDOWS,
        OSX,
        LINUX;

    }
}

