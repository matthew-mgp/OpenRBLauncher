package kz.chesschicken.openrbl.instance;

import kz.chesschicken.openrbl.instance.Dependency;
import org.json.JSONObject;

public enum ModType {
    DEFAULT,
    NATIVE_MAVEN_LIBRARY,
    MAVEN_LIBRARY,
    LOCAL_JAR,
    LOCAL_NATIVE_PATH,
    RUBETA_AUTOUPDATE;


    public static Dependency resolveDependency(JSONObject object) {
        return new Dependency(object);
    }
}

