package kz.chesschicken.openrbl.auth;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import javax.swing.JOptionPane;
import kz.chesschicken.openrbl.main.Main;
import kz.chesschicken.openrbl.main.ReturnWithResult;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.main.dialog.JFrameLocalization;

public class RuBetaAuth {
    private static final Map<String, String> errVals = new HashMap<String, String>(){
        private static final long serialVersionUID = -8270057032108915457L;
        {
            this.put("Bad password", "login.message.bad_password");
            this.put("Bad login", "login.message.bad_login");
        }
    };
    public String username;
    public String password;
    public String token;
    public boolean error;
    private static RuBetaAuth INSTANCE;

    public static String encrypt(String string) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] byArray = string.getBytes();
            messageDigest.update(byArray, 0, byArray.length);
            BigInteger bigInteger = new BigInteger(1, messageDigest.digest());
            return String.format("%1$032X".toLowerCase(), bigInteger);
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            noSuchAlgorithmException.printStackTrace();
            return "";
        }
    }

    public void refreshToken() {
        byte[] byArray = ("l=" + this.username + "&t=" + this.token).getBytes(StandardCharsets.UTF_8);
        ReturnWithResult<String> returnWithResult = this.makeRemoteRequest("refreshtoken", byArray);
        boolean bl = this.error = returnWithResult.result != 0;
        if (!this.error) {
            Main.log("Auth success! Getting the given token...");
            this.token = (String)returnWithResult.value;
        }
    }

    public void loginAsFrame(JFrameLocalization jFrameLocalization) {
        byte[] byArray = ("l=" + this.username + "&p=" + RuBetaAuth.encrypt(this.password)).getBytes(StandardCharsets.UTF_8);
        ReturnWithResult<String> returnWithResult = this.makeRemoteRequest("login", byArray);
        if (returnWithResult.result == 0) {
            Main.log("Auth success! Getting the given token...");
            this.token = (String)returnWithResult.value;
            this.password = null;
        } else {
            JOptionPane.showMessageDialog(jFrameLocalization, "\u041e\u0448\u0438\u0431\u043a\u0430 \u043f\u0440\u0438 \u0430\u0432\u0442\u043e\u0440\u0438\u0437\u0430\u0446\u0438\u0438!\n" + (String)returnWithResult.value, StaticConfig.getLocalization("title.error"), 0);
            if (returnWithResult.hasException()) {
                returnWithResult.e.printStackTrace();
            }
            this.error = true;
        }
    }

    private ReturnWithResult<String> makeRemoteRequest(String string, byte[] byArray) {
        Object object;
        ArrayList arrayList = new ArrayList();
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection)new URL("http:
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod("POST");
            Main.log("Sending a request to RuBeta authentication server...");
            try (Object object2 = httpURLConnection.getOutputStream();){
                ((OutputStream)object2).write(byArray);
            }
            object2 = httpURLConnection.getInputStream();
            try {
                object = new InputStreamReader((InputStream)object2);
                try (BufferedReader bufferedReader = new BufferedReader((Reader)object);){
                    arrayList.addAll(bufferedReader.lines().collect(Collectors.toList()));
                }
                finally {
                    ((InputStreamReader)object).close();
                }
            }
            finally {
                if (object2 != null) {
                    ((InputStream)object2).close();
                }
            }
        }
        catch (MalformedURLException malformedURLException) {
            return new ReturnWithResult<Object>(1, null, malformedURLException);
        }
        catch (IOException iOException) {
        }
        if (arrayList.isEmpty()) {
            return new ReturnWithResult<Object>(1, null);
        }
        for (Object object2 : arrayList) {
            if (((String)object2).startsWith("Err: ")) {
                object = ((String)object2).substring(5);
                return new ReturnWithResult<String>(1, StaticConfig.getLocalization(errVals.getOrDefault(object, (String)object)));
            }
            if (!((String)object2).matches("[a-z\\d]{32,40}")) continue;
            return new ReturnWithResult<Object>(0, object2);
        }
        return new ReturnWithResult<Object>(1, null);
    }

    public static RuBetaAuth getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new RuBetaAuth();
        }
        return INSTANCE;
    }
}

