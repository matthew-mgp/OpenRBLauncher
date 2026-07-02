package kz.chesschicken.openrbl.instance;

import java.io.File;
import java.util.LinkedList;
import java.util.Objects;
import kz.chesschicken.openrbl.instance.Dependency;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

public class Instance {
    public final LinkedList<Dependency> dependencies = new LinkedList();
    public String id;
    public String name;
    public String version;
    public String launchargs;
    public int memoryXms = 512;
    public int memoryXmx = 1024;
    public int game_width;
    public int game_height;
    public String jvmargs = "";
    public boolean useAuto = true;
    public boolean useJVMArgs = true;
    public String javaPath = "";
    public final File folder;

    @NotNull
    public JSONObject collectData() {
        JSONObject object = new JSONObject();
        object.put("id", this.id);
        object.put("name", this.name);
        object.put("version", this.version);
        object.put("launchargs", this.launchargs);
        JSONObject java = new JSONObject();
        java.put("memoryXms", this.memoryXms);
        java.put("memoryXmx", this.memoryXmx);
        java.put("useJVMArgs", this.useJVMArgs);
        java.put("useAuto", this.useAuto);
        if (this.useJVMArgs) {
            java.put("jvmArgs", this.jvmargs);
        }
        if (this.useAuto) {
            java.put("javaPath", this.javaPath);
        }
        object.put("java", java);
        JSONArray array = new JSONArray();
        for (Dependency dependency : this.dependencies) {
            array.put(dependency.generateValue());
        }
        object.put("libraries", array);
        JSONObject jSONObject = object;
        if (jSONObject == null) {
            Instance.$$$reportNull$$$0(0);
        }
        return jSONObject;
    }

    Instance(File folder) {
        this.folder = folder;
    }

    public String toString() {
        return this.name;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        Instance instance = (Instance)o;
        return this.dependencies.equals(instance.dependencies) && this.id.equals(instance.id) && this.name.equals(instance.name);
    }

    public int hashCode() {
        return Objects.hash(this.dependencies, this.id, this.name);
    }

    private static  void $$$reportNull$$$0(int n) {
        throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kz/chesschicken/openrbl/instance/Instance", "collectData"));
    }
}

