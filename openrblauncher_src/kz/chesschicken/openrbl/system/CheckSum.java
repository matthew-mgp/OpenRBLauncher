package kz.chesschicken.openrbl.system;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class CheckSum {
    private static MessageDigest getSafeAlgorithm(String s) {
        try {
            return MessageDigest.getInstance(s);
        }
        catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Impossible issue: " + e);
        }
    }

    public static byte[] generateCheckSum(File f, String type) throws IOException {
        MessageDigest md5Gen = CheckSum.getSafeAlgorithm(type);
        FileInputStream fileReader = new FileInputStream(f);
        byte[] buffer = new byte[1024];
        int i = 0;
        while (i != -1) {
            i = fileReader.read(buffer);
            if (i <= 0) continue;
            md5Gen.update(buffer, 0, i);
        }
        fileReader.close();
        return md5Gen.digest();
    }

    public static String generateMD5(File f) throws IOException {
        StringBuilder result = new StringBuilder();
        for (byte value : CheckSum.generateCheckSum(f, "MD5")) {
            result.append(Integer.toString((value & 0xFF) + 256, 16).substring(1));
        }
        return result.toString();
    }

    public static String generateSHA1(File f) throws IOException {
        StringBuilder result = new StringBuilder();
        for (byte value : CheckSum.generateCheckSum(f, "SHA1")) {
            result.append(Integer.toString((value & 0xFF) + 256, 16).substring(1));
        }
        return result.toString();
    }
}

