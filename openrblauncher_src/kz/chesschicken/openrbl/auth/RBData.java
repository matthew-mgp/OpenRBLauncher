package kz.chesschicken.openrbl.auth;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class RBData {
    public static void download(@NotNull File file, @NotNull String url) throws IOException {
        int bytesRead;
        if (file == null) {
            RBData.$$$reportNull$$$0(0);
        }
        if (url == null) {
            RBData.$$$reportNull$$$0(1);
        }
        InputStream urlS = new URL(url).openStream();
        BufferedInputStream in = new BufferedInputStream(urlS);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        byte[] dataBuffer = new byte[1024];
        while ((bytesRead = in.read(dataBuffer, 0, 1024)) != -1) {
            fileOutputStream.write(dataBuffer, 0, bytesRead);
        }
        fileOutputStream.close();
        in.close();
        urlS.close();
    }

    public static void setValue(@NotNull File file, byte @NotNull [] total) throws IOException {
        if (file == null) {
            RBData.$$$reportNull$$$0(2);
        }
        if (total == null) {
            RBData.$$$reportNull$$$0(3);
        }
        file.getParentFile().mkdirs();
        FileOutputStream stream = new FileOutputStream(file);
        stream.write(total);
        stream.close();
    }

    @Nullable
    public static String getValue(@NotNull File file) throws IOException {
        if (file == null) {
            RBData.$$$reportNull$$$0(4);
        }
        if (!file.exists()) {
            return null;
        }
        FileInputStream inputStream = new FileInputStream(file);
        byte[] total = new byte[(int)file.length()];
        int bytesRead = inputStream.read(total);
        inputStream.close();
        if (bytesRead != -1) {
            return new String(total, StandardCharsets.US_ASCII);
        }
        return null;
    }

    private static  void $$$reportNull$$$0(int n) {
        Object[] objectArray;
        Object[] objectArray2;
        Object[] objectArray3 = new Object[3];
        switch (n) {
            default: {
                objectArray2 = objectArray3;
                objectArray3[0] = "file";
                break;
            }
            case 1: {
                objectArray2 = objectArray3;
                objectArray3[0] = "url";
                break;
            }
            case 3: {
                objectArray2 = objectArray3;
                objectArray3[0] = "total";
                break;
            }
        }
        objectArray2[1] = "kz/chesschicken/openrbl/auth/RBData";
        switch (n) {
            default: {
                objectArray = objectArray2;
                objectArray2[2] = "download";
                break;
            }
            case 2: 
            case 3: {
                objectArray = objectArray2;
                objectArray2[2] = "setValue";
                break;
            }
            case 4: {
                objectArray = objectArray2;
                objectArray2[2] = "getValue";
                break;
            }
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objectArray));
    }
}

