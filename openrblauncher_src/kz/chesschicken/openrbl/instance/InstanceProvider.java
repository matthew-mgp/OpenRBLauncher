package kz.chesschicken.openrbl.instance;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kz.chesschicken.openrbl.JSONUtils;
import kz.chesschicken.openrbl.instance.Instance;
import kz.chesschicken.openrbl.instance.InstanceParserException;
import kz.chesschicken.openrbl.instance.ModType;
import kz.chesschicken.openrbl.main.Main;
import kz.chesschicken.openrbl.main.ReturnWithResult;
import kz.chesschicken.openrbl.system.OperatingSystem;
import org.json.JSONArray;
import org.json.JSONObject;

public class InstanceProvider {
    public static final List<Instance> instanceList = new ArrayList<Instance>();

    public static ReturnWithResult<Instance> optInstance(File file) {
        JSONObject jSONObject;
        Object object;
        Instance instance = new Instance(file);
        File file2 = new File(instance.folder, "pack.json");
        if (!file2.exists()) {
            return new ReturnWithResult<Object>(-1, null, new InstanceParserException("Couldn't find file (" + file2.getAbsolutePath() + ") !"));
        }
        try {
            object = new FileInputStream(file2);
            try {
                jSONObject = new JSONObject(OperatingSystem.readInside((InputStream)object));
            }
            finally {
                ((FileInputStream)object).close();
            }
        }
        catch (IOException iOException) {
            return new ReturnWithResult<Object>(-2, null, iOException);
        }
        try {
            instance.id = JSONUtils.getOrThrowInstanceException(jSONObject, "id");
            instance.name = JSONUtils.getOrThrowInstanceException(jSONObject, "name");
            instance.version = JSONUtils.getOrDefaultString(jSONObject, "version", "VERSION_NOT_FOUND");
            instance.launchargs = JSONUtils.getOrThrowInstanceException(jSONObject, "launchargs");
            object = JSONUtils.getOrDefaultJSONObject(jSONObject, "java", new JSONObject());
            instance.memoryXms = JSONUtils.getOrDefaultInt((JSONObject)object, "memoryXms", 512);
            instance.memoryXmx = JSONUtils.getOrDefaultInt((JSONObject)object, "memoryXmx", 1024);
            instance.useJVMArgs = JSONUtils.getOrDefaultBoolean((JSONObject)object, "useJVMArgs", true);
            instance.useAuto = JSONUtils.getOrDefaultBoolean((JSONObject)object, "useAuto", true);
            if (instance.useJVMArgs) {
                instance.jvmargs = JSONUtils.getOrDefaultString((JSONObject)object, "jvmArgs", "");
            }
            if (instance.useAuto) {
                instance.javaPath = JSONUtils.getOrDefaultString((JSONObject)object, "javaPath", "");
            }
            JSONArray jSONArray = JSONUtils.getOrDefaultJSONArray(jSONObject, "libraries", new JSONArray());
            for (int i = 0; i < jSONArray.length(); ++i) {
                instance.dependencies.add(ModType.resolveDependency(jSONArray.getJSONObject(i)));
            }
            instance.dependencies.sort(Comparator.comparingInt(dependency -> dependency.order));
            Main.log("Instance dependencies: " + instance.dependencies);
        }
        catch (InstanceParserException instanceParserException) {
            return new ReturnWithResult<Object>(-2, null, instanceParserException);
        }
        return new ReturnWithResult<Instance>(0, instance);
    }

    public static ReturnWithResult<Exception> putInstance(Instance instance) {
        JSONObject jSONObject = instance.collectData();
        try {
            FileWriter fileWriter = new FileWriter(new File(instance.folder, "pack.json"));
            fileWriter.write(jSONObject.toString());
            fileWriter.close();
            return new ReturnWithResult<Exception>(0, null);
        }
        catch (IOException iOException) {
            return new ReturnWithResult<Exception>(-1, iOException);
        }
    }

    public static void initFromWindow() {
        InstanceProvider.generateList();
        boolean bl = false;
        for (Instance object : instanceList) {
            if (!object.id.equals("default_instance")) continue;
            bl = true;
            break;
        }
        if (!bl) {
            Main.log("Default instance not found! Generating...");
            File file = new File("rubeta" + File.separatorChar + "instances" + File.separatorChar + "default_instance" + File.separatorChar);
            file.mkdirs();
            try {
                PrintWriter iOException = new PrintWriter(new File(file, "pack.json"), "UTF-8");
                iOException.print(OperatingSystem.readInside(InstanceProvider.class.getResourceAsStream("/defined/default_instance.json")));
                iOException.close();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
            InstanceProvider.generateList();
        }
    }

    public static void generateList() {
        File[] fileArray;
        instanceList.clear();
        File file = new File("rubeta" + File.separatorChar + "instances" + File.separatorChar);
        if (file.exists() && !file.isDirectory()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        if ((fileArray = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArray) {
            if (!file2.isDirectory() || !new File(file2, "pack.json").exists()) continue;
            Main.log("Loaded instance folder: " + file2);
            ReturnWithResult<Instance> returnWithResult = InstanceProvider.optInstance(file2);
            if (returnWithResult.result == 0) {
                instanceList.add((Instance)returnWithResult.value);
                continue;
            }
            Main.log("Error code (" + returnWithResult.result + ") while parsing folder pack (" + file2.getAbsolutePath() + ")! " + (returnWithResult.hasException() ? "Got an exception: " + returnWithResult.e.getMessage() : ""));
        }
    }
}

