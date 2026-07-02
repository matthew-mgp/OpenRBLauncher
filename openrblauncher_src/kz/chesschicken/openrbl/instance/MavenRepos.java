package kz.chesschicken.openrbl.instance;

import kz.chesschicken.openrbl.system.OperatingSystem;
import org.json.JSONObject;

public enum MavenRepos {
    MAVEN_CENTRAL("Maven Central", "https:
    LIBRARIES_MINECRAFT("Minecraft Libraries", "https:
    LIBRARIES_RUBETA("RuBeta Libraries", "http:

    public final String name;
    public final String url;

    private MavenRepos(String name, String url) {
        this.name = name;
        this.url = url;
    }

    public String toString() {
        return this.name + " (" + this.url + ")";
    }

    public static String generateURL(String download, String groupid, String name, String version) {
        try {
            MavenRepos a = MavenRepos.valueOf(download.toUpperCase());
            return a.url + groupid.replace(".", "/") + "/" + name + "/" + version + "/" + name + "-" + version + ".jar";
        }
        catch (IllegalArgumentException e) {
            return download;
        }
    }

    public static String generateOSURL(JSONObject download, String groupid, String name, String version) {
        JSONObject osDep = download.getJSONObject(OperatingSystem.getOS().name().toLowerCase());
        try {
            MavenRepos a = MavenRepos.valueOf(osDep.getString("url").toUpperCase());
            return a.url + groupid.replace(".", "/") + "/" + name + "/" + version + "/" + name + "-" + version + ".jar";
        }
        catch (IllegalArgumentException e) {
            return osDep.getString("url");
        }
    }
}

