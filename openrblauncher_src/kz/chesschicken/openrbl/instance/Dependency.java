package kz.chesschicken.openrbl.instance;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import kz.chesschicken.openrbl.auth.RBData;
import kz.chesschicken.openrbl.instance.DownloadThread;
import kz.chesschicken.openrbl.instance.MavenRepos;
import kz.chesschicken.openrbl.instance.ModType;
import kz.chesschicken.openrbl.main.ICopyable;
import kz.chesschicken.openrbl.main.StaticConfig;
import kz.chesschicken.openrbl.system.CheckSum;
import kz.chesschicken.openrbl.system.OperatingSystem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public class Dependency
implements ICopyable<Dependency> {
    @Nullable
    public String maven_groupID;
    @Nullable
    public String maven_name;
    @Nullable
    public String maven_version;
    @Nullable
    public String download_artifact;
    @Nullable
    public String local_jar;
    @NotNull
    public final ModType type;
    @NotNull
    public final String name;
    public boolean enabled;
    public int order;
    public boolean shouldCheck;
    public String hash_md5;
    public String hash_sha1;
    private String name_1;

    public Dependency(@NotNull ModType type, @NotNull String name, int order, boolean e) {
        if (type == null) {
            Dependency.$$$reportNull$$$0(0);
        }
        if (name == null) {
            Dependency.$$$reportNull$$$0(1);
        }
        this.enabled = true;
        this.shouldCheck = false;
        this.type = type;
        this.name = name;
        this.order = order;
        this.enabled = e;
    }

    public Dependency(JSONObject object) {
        this.enabled = true;
        this.shouldCheck = false;
        this.type = ModType.valueOf(object.getString("type").toUpperCase());
        this.name = object.getString("dep_name");
        this.enabled = object.getBoolean("enabled");
        this.order = object.getInt("order");
        if (this.type == ModType.MAVEN_LIBRARY || this.type == ModType.NATIVE_MAVEN_LIBRARY) {
            this.maven_groupID = object.getString("group");
            this.maven_name = object.getString("name");
            this.maven_version = object.getString("version");
            JSONObject artifact = object.getJSONObject("artifact");
            if (artifact.has("md5") || artifact.has("sha1")) {
                this.shouldCheck = true;
            }
            if (artifact.has("md5")) {
                this.hash_md5 = artifact.getString("md5");
            }
            if (artifact.has("sha1")) {
                this.hash_sha1 = artifact.getString("sha1");
            }
            if (this.type == ModType.MAVEN_LIBRARY) {
                this.download_artifact = MavenRepos.generateURL(artifact.getString("download"), this.maven_groupID, this.maven_name, this.maven_version);
            }
            if (this.type == ModType.NATIVE_MAVEN_LIBRARY) {
                this.name_1 = artifact.toString();
                this.download_artifact = MavenRepos.generateOSURL(artifact, this.maven_groupID, this.maven_name, this.maven_version);
            }
        }
        if (this.type == ModType.LOCAL_JAR || this.type == ModType.LOCAL_NATIVE_PATH) {
            this.local_jar = object.getString("path");
        }
    }

    public void downloadIfAbsent(File q) {
        FileOutputStream fos;
        if (this.type == ModType.RUBETA_AUTOUPDATE) {
            File rubetaFile = new File(q, "rubeta" + File.separatorChar + "rubeta.jar");
            if (!StaticConfig.getInstance().skipCheck) {
                if (!StaticConfig.getInstance().offline || !rubetaFile.exists()) {
                    String values = null;
                    try {
                        String s;
                        URLConnection connection = new URL("http:
                        BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                        StringBuilder builder = new StringBuilder();
                        while ((s = reader.readLine()) != null) {
                            builder.append(s);
                        }
                        reader.close();
                        values = builder.toString().trim();
                    }
                    catch (IOException e) {
                        DownloadThread.setError(e);
                    }
                    if (DownloadThread.error || values == null || values.indexOf(';') < 0) {
                        return;
                    }
                    values = values.split(";")[0];
                    String linkDownload = "http:
                    values = values.substring(values.lastIndexOf(47) + 1);
                    values = values.substring(values.indexOf(45) + 1, values.length() - 4);
                    System.out.println(values);
                    File descFile = new File(q, "rubeta" + File.separatorChar + "rubeta.desc");
                    boolean shouldDownload = false;
                    
                    if (descFile.exists()) {
                        try {
                            String currentVersion = RBData.getValue(descFile);
                            if (!currentVersion.equalsIgnoreCase(values) || !rubetaFile.exists()) {
                                shouldDownload = true;
                            }
                        }
                        catch (IOException e) {
                            DownloadThread.setError(e);
                        }
                    } else {
                        shouldDownload = true;
                    }
                    
                    if (shouldDownload) {
                        try {
                            RBData.setValue(descFile, values.getBytes(StandardCharsets.US_ASCII));
                            RBData.download(rubetaFile, linkDownload);
                        }
                        catch (IOException e) {
                            DownloadThread.setError(e);
                        }
                    }
                }
            } else {
                if (!rubetaFile.exists()) {
                    javax.swing.JOptionPane.showMessageDialog(null, 
                        kz.chesschicken.openrbl.main.StaticConfig.getLocalization("error.rubeta.missing"), 
                        kz.chesschicken.openrbl.main.StaticConfig.getLocalization("title.error"), 
                        javax.swing.JOptionPane.ERROR_MESSAGE);
                }
            }
        }
        if (this.type == ModType.MAVEN_LIBRARY) {
            if (!StaticConfig.getInstance().skipCheck) {
                boolean should;
                File a = this.accessFile(q);
                if (!a.getParentFile().exists()) {
                    a.getParentFile().mkdirs();
                }
                boolean bl = should = !a.exists();
                if (!should) {
                    String got_md5;
                    if (this.hash_md5 != null) {
                        try {
                            got_md5 = CheckSum.generateMD5(a);
                            should = !this.hash_md5.equals(got_md5);
                        }
                        catch (IOException e) {
                            DownloadThread.setError(e);
                        }
                    }
                    if (this.hash_sha1 != null) {
                        try {
                            got_md5 = CheckSum.generateSHA1(a);
                            should = !this.hash_sha1.equals(got_md5);
                        }
                        catch (IOException e) {
                            DownloadThread.setError(e);
                        }
                    }
                }
                if (should) {
                    try {
                        URL website = new URL(this.download_artifact);
                        ReadableByteChannel rbc = Channels.newChannel(website.openStream());
                        fos = new FileOutputStream(a);
                        fos.getChannel().transferFrom(rbc, 0L, Long.MAX_VALUE);
                    }
                    catch (IOException e) {
                        DownloadThread.setError(e);
                    }
                }
            }
        }
        if (this.type == ModType.NATIVE_MAVEN_LIBRARY) {
            if (!StaticConfig.getInstance().skipCheck) {
                File folder = this.accessFile(q);
                if (!folder.exists()) {
                    folder.mkdirs();
                }
                try {
                    URL website = new URL(this.download_artifact);
                    ReadableByteChannel rbc = Channels.newChannel(website.openStream());
                    File file = File.createTempFile("OPENRBLAUNCHER_TEMPLOADER", ".jar");
                    fos = new FileOutputStream(file);
                    fos.getChannel().transferFrom(rbc, 0L, Long.MAX_VALUE);
                    fos.close();
                    OperatingSystem.unzip(folder, file);
                }
                catch (IOException e) {
                    DownloadThread.setError(e);
                }
            }
        }
    }

    @Nullable
    public File accessFile(@Nullable File homeLocation) {
        if (this.type == ModType.LOCAL_JAR || this.type == ModType.LOCAL_NATIVE_PATH) {
            return new File(homeLocation, "local" + File.separatorChar + this.local_jar);
        }
        if (this.type == ModType.MAVEN_LIBRARY) {
            return new File("rubeta" + File.separatorChar + "libraries", this.maven_groupID.replace(".", "/") + File.separatorChar + this.maven_name + File.separatorChar + this.maven_version + File.separatorChar + this.maven_name + "-" + this.maven_version + ".jar");
        }
        if (this.type == ModType.NATIVE_MAVEN_LIBRARY) {
            return new File("rubeta" + File.separatorChar + "libraries", this.maven_groupID.replace(".", "/") + File.separatorChar + this.maven_name + File.separatorChar + this.maven_version + File.separatorChar);
        }
        if (this.type == ModType.RUBETA_AUTOUPDATE) {
            return new File(homeLocation, "rubeta" + File.separatorChar + "rubeta.jar");
        }
        return null;
    }

    public JSONObject generateValue() {
        JSONObject object = new JSONObject();
        object.put("type", this.type.name().toLowerCase());
        object.put("dep_name", this.name);
        object.put("enabled", this.enabled);
        object.put("order", this.order);
        if (this.type == ModType.NATIVE_MAVEN_LIBRARY || this.type == ModType.MAVEN_LIBRARY) {
            object.put("group", this.maven_groupID);
            object.put("name", this.maven_name);
            object.put("version", this.maven_version);
        }
        if (this.type == ModType.MAVEN_LIBRARY) {
            JSONObject a = new JSONObject();
            a.put("download", this.download_artifact);
            if (this.hash_md5 != null) {
                a.put("md5", this.hash_md5);
            }
            if (this.hash_sha1 != null) {
                a.put("sha1", this.hash_sha1);
            }
            object.put("artifact", a);
        }
        if (this.type == ModType.NATIVE_MAVEN_LIBRARY) {
            object.put("artifact", new JSONObject(this.name_1));
        }
        if (this.type == ModType.LOCAL_JAR) {
            object.put("path", this.local_jar);
        }
        return object;
    }

    public String toString() {
        return "[" + StaticConfig.getLocalization("mod." + this.type.name().toLowerCase() + ".name", this.type.name().toLowerCase()) + "] " + this.name + (this.type == ModType.MAVEN_LIBRARY || this.type == ModType.NATIVE_MAVEN_LIBRARY ? " (" + this.maven_version + ")" : "") + " (" + (this.enabled ? "ON" : "OFF") + ")";
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        Dependency that = (Dependency)o;
        return Objects.equals(this.maven_groupID, that.maven_groupID) && Objects.equals(this.maven_name, that.maven_name) && Objects.equals(this.maven_version, that.maven_version) && Objects.equals(this.download_artifact, that.download_artifact) && Objects.equals(this.local_jar, that.local_jar) && this.type == that.type && this.name.equals(that.name);
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.maven_groupID, this.maven_name, this.maven_version, this.download_artifact, this.local_jar, this.type, this.name});
    }

    @Override
    @NotNull
    public Dependency getCopy() {
        Dependency dependency = new Dependency(this.type, this.name, this.order, this.enabled);
        dependency.maven_groupID = this.maven_groupID;
        dependency.maven_name = this.maven_name;
        dependency.maven_version = this.maven_version;
        dependency.download_artifact = this.download_artifact;
        dependency.local_jar = this.local_jar;
        dependency.name_1 = this.name_1;
        dependency.shouldCheck = this.shouldCheck;
        dependency.hash_md5 = this.hash_md5;
        dependency.hash_sha1 = this.hash_sha1;
        Dependency dependency2 = dependency;
        if (dependency2 == null) {
            Dependency.$$$reportNull$$$0(2);
        }
        return dependency2;
    }

    private static  void $$$reportNull$$$0(int n) {
        RuntimeException runtimeException;
        Object[] objectArray;
        Object[] objectArray2;
        int n2;
        String string;
        switch (n) {
            default: {
                string = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
            }
            case 2: {
                string = "@NotNull method %s.%s must not return null";
                break;
            }
        }
        switch (n) {
            default: {
                n2 = 3;
                break;
            }
            case 2: {
                n2 = 2;
                break;
            }
        }
        Object[] objectArray3 = new Object[n2];
        switch (n) {
            default: {
                objectArray2 = objectArray3;
                objectArray3[0] = "type";
                break;
            }
            case 1: {
                objectArray2 = objectArray3;
                objectArray3[0] = "name";
                break;
            }
            case 2: {
                objectArray2 = objectArray3;
                objectArray3[0] = "kz/chesschicken/openrbl/instance/Dependency";
                break;
            }
        }
        switch (n) {
            default: {
                objectArray = objectArray2;
                objectArray2[1] = "kz/chesschicken/openrbl/instance/Dependency";
                break;
            }
            case 2: {
                objectArray = objectArray2;
                objectArray2[1] = "getCopy";
                break;
            }
        }
        switch (n) {
            default: {
                objectArray = objectArray;
                objectArray[2] = "<init>";
                break;
            }
            case 2: {
                break;
            }
        }
        String string2 = String.format(string, objectArray);
        switch (n) {
            default: {
                runtimeException = new IllegalArgumentException(string2);
                break;
            }
            case 2: {
                runtimeException = new IllegalStateException(string2);
                break;
            }
        }
        throw runtimeException;
    }
}

