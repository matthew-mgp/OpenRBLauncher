package kz.chesschicken.openrbl.instance;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kz.chesschicken.openrbl.panel.create.BlankInstance;
import kz.chesschicken.openrbl.system.OperatingSystem;
import org.json.JSONObject;

public class MCVersion {
    public String name;
    public String url;

    public MCVersion(String n, String u) {
        this.name = n;
        this.url = u;
    }

    public String toString() {
        return this.name;
    }

    public static List<MCVersion> generateList() {
        JSONObject list = new JSONObject(OperatingSystem.readInside(BlankInstance.class.getResourceAsStream("/versions.json"))).getJSONObject("versions");
        ArrayList<MCVersion> versions = new ArrayList<MCVersion>();
        Iterator<String> it = list.keys();
        while (it.hasNext()) {
            String id = it.next();
            versions.add(new MCVersion(id, list.getJSONObject(id).getString("url")));
        }
        versions.sort(Comparator.comparing(o -> o.name));
        return versions;
    }
}

