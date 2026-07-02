package kz.chesschicken.openrbl.main;

import java.awt.Frame;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import kz.chesschicken.openrbl.instance.Instance;
import kz.chesschicken.openrbl.main.dialog.EnumTheme;
import kz.chesschicken.openrbl.main.dialog.JFrameLocalization;
import kz.chesschicken.openrbl.system.OperatingSystem;
import org.json.JSONObject;

public class StaticConfig {
    public String language = "en_US";
    public String username = "";
    public String token = "";
    public boolean offline = false;
    public boolean logged = false;
    public String currentInstance = "default_instance";
    public String newsUrl = "http:
    public int themeID = 0;
    public boolean renderImage = true;
    public String customImage = "";
    public boolean skipCheck = false;
    public List<AccountData> accounts = new ArrayList<AccountData>();
    public int activeAccountIndex = -1;
    private final HashMap<String, String> localizationData = new HashMap();
    private final File configFile = new File("rubeta" + File.separatorChar + "openrblauncher.config");
    public static Instance CURRENT;
    private static StaticConfig INSTANCE;

    public boolean configExists() {
        return this.configFile.exists();
    }

    public synchronized void saveSafe() {
        try {
            this.save();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public synchronized void save() throws IOException {
        Properties properties = new Properties();
        properties.put("language", this.language);
        properties.put("username", this.username);
        properties.put("token", this.token);
        properties.put("offline", String.valueOf(this.offline));
        properties.put("logged", String.valueOf(this.logged));
        properties.put("currentInstance", this.currentInstance);
        properties.put("newsUrl", this.newsUrl);
        properties.put("themeID", String.valueOf(this.themeID));
        properties.put("renderImage", String.valueOf(this.renderImage));
        properties.put("customImage", this.customImage);
        properties.put("skipCheck", String.valueOf(this.skipCheck));
        properties.put("accounts.count", String.valueOf(this.accounts.size()));
        properties.put("accounts.activeIndex", String.valueOf(this.activeAccountIndex));
        for (int i = 0; i < this.accounts.size(); ++i) {
            AccountData accountData = this.accounts.get(i);
            properties.put("account." + i + ".username", accountData.username != null ? accountData.username : "");
            properties.put("account." + i + ".token", accountData.token != null ? accountData.token : "");
            properties.put("account." + i + ".logged", String.valueOf(accountData.logged));
            properties.put("account." + i + ".offline", String.valueOf(accountData.offline));
        }
        this.configFile.mkdirs();
        if (this.configFile.exists()) {
            this.configFile.delete();
        }
        properties.store(new FileOutputStream(this.configFile), "");
    }

    public void load() throws IOException {
        Properties properties = new Properties();
        properties.load(new FileInputStream(this.configFile));
        this.language = properties.getProperty("language");
        this.username = properties.getProperty("username");
        this.token = properties.getProperty("token");
        this.offline = properties.getProperty("offline", "false").equals("true");
        this.logged = properties.getProperty("logged", "false").equals("true");
        this.currentInstance = properties.getProperty("currentInstance");
        this.newsUrl = properties.getProperty("newsUrl");
        this.themeID = Integer.parseInt(properties.getProperty("themeID", "0"));
        this.renderImage = properties.getProperty("renderImage", "true").equals("true");
        this.customImage = properties.getProperty("customImage", "");
        this.skipCheck = properties.getProperty("skipCheck", "false").equals("true");
        this.accounts.clear();
        String string = properties.getProperty("accounts.count", "0");
        int n = Integer.parseInt(string);
        for (int i = 0; i < n; ++i) {
            String string2 = properties.getProperty("account." + i + ".username", "");
            String string3 = properties.getProperty("account." + i + ".token", "");
            boolean bl = properties.getProperty("account." + i + ".logged", "false").equals("true");
            boolean bl2 = properties.getProperty("account." + i + ".offline", "false").equals("true");
            if (string2.isEmpty()) continue;
            this.accounts.add(new AccountData(string2, string3, bl, bl2));
        }
        String string4 = properties.getProperty("accounts.activeIndex", "-1");
        this.activeAccountIndex = Integer.parseInt(string4);
        if (this.accounts.isEmpty() && !this.username.isEmpty()) {
            this.accounts.add(new AccountData(this.username, this.token, this.logged, this.offline));
            this.activeAccountIndex = 0;
        }
        this.loadLocalization(this.language);
    }

    public void switchToAccount(int n) {
        if (n >= 0 && n < this.accounts.size()) {
            AccountData accountData = this.accounts.get(n);
            this.username = accountData.username;
            this.token = accountData.token;
            this.logged = accountData.logged;
            this.offline = accountData.offline;
            this.activeAccountIndex = n;
        }
    }

    public void addAccount(String string, String string2, boolean bl, boolean bl2) {
        for (AccountData accountData : this.accounts) {
            if (!accountData.username.equalsIgnoreCase(string)) continue;
            return;
        }
        this.accounts.add(new AccountData(string, string2, bl, bl2));
        this.switchToAccount(this.accounts.size() - 1);
    }

    public void removeAccount(int n) {
        if (n >= 0 && n < this.accounts.size()) {
            this.accounts.remove(n);
            if (this.accounts.isEmpty()) {
                this.username = "";
                this.token = "";
                this.logged = false;
                this.offline = false;
                this.activeAccountIndex = -1;
            } else {
                if (this.activeAccountIndex >= this.accounts.size()) {
                    this.activeAccountIndex = this.accounts.size() - 1;
                }
                if (this.activeAccountIndex == n) {
                    if (this.activeAccountIndex >= this.accounts.size()) {
                        this.activeAccountIndex = this.accounts.size() - 1;
                    }
                } else if (n < this.activeAccountIndex) {
                    --this.activeAccountIndex;
                }
                this.switchToAccount(this.activeAccountIndex);
            }
        }
    }

    public void loadLocalization(String string) {
        try {
            this.localizationData.clear();
            Properties properties = new Properties();
            properties.load(new InputStreamReader(StaticConfig.class.getResourceAsStream("/lang/" + string + ".lang"), StandardCharsets.UTF_8));
            for (Map.Entry<Object, Object> entry : properties.entrySet()) {
                this.localizationData.put((String)entry.getKey(), (String)entry.getValue());
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public static void updateLocalizationInWindows() {
        for (Frame frame : JFrame.getFrames()) {
            if (!(frame instanceof JFrameLocalization)) continue;
            ((JFrameLocalization)frame).updateLocalization();
        }
    }

    public static void reloadTheme() {
        for (Frame frame : JFrame.getFrames()) {
            SwingUtilities.updateComponentTreeUI(frame);
        }
    }

    public static void loadCurrentTheme() {
        EnumTheme.values()[StaticConfig.getInstance().themeID].apply();
        StaticConfig.reloadTheme();
    }

    public static String getLocalization(String string) {
        return StaticConfig.getInstance().localizationData.getOrDefault(string, string);
    }

    public static String getLocalization(String string, String string2) {
        return StaticConfig.getInstance().localizationData.getOrDefault(string, string2);
    }

    public static String getDefaultArgument(String string) {
        return new JSONObject(OperatingSystem.readInside("/values.json")).getString(string);
    }

    public static String[] getDefaultValues(String string) {
        List<Object> list = new JSONObject(OperatingSystem.readInside("/values.json")).getJSONArray(string).toList();
        String[] stringArray = new String[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            stringArray[i] = list.get(i).toString();
        }
        return stringArray;
    }

    public static void init() {
        try {
            if (StaticConfig.getInstance().configExists()) {
                StaticConfig.getInstance().load();
            } else {
                StaticConfig.getInstance().save();
            }
            StaticConfig.loadCurrentTheme();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public static StaticConfig getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new StaticConfig();
        }
        return INSTANCE;
    }

    public static class AccountData {
        public String username;
        public String token;
        public boolean logged;
        public boolean offline;

        public AccountData(String string, String string2, boolean bl, boolean bl2) {
            this.username = string;
            this.token = string2;
            this.logged = bl;
            this.offline = bl2;
        }
    }
}

