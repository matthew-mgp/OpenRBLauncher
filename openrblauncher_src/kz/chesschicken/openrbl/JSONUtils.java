package kz.chesschicken.openrbl;

import kz.chesschicken.openrbl.instance.InstanceParserException;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

public class JSONUtils {
    public static int getOrDefaultInt(@NotNull JSONObject object, @NotNull String value, int defValue) {
        if (object == null) {
            JSONUtils.$$$reportNull$$$0(0);
        }
        if (value == null) {
            JSONUtils.$$$reportNull$$$0(1);
        }
        return object.has(value) ? object.getInt(value) : defValue;
    }

    public static boolean getOrDefaultBoolean(@NotNull JSONObject object, @NotNull String value, boolean defValue) {
        if (object == null) {
            JSONUtils.$$$reportNull$$$0(2);
        }
        if (value == null) {
            JSONUtils.$$$reportNull$$$0(3);
        }
        return object.has(value) ? object.getBoolean(value) : defValue;
    }

    @NotNull
    public static String getOrDefaultString(@NotNull JSONObject object, @NotNull String value, @NotNull String defValue) {
        if (object == null) {
            JSONUtils.$$$reportNull$$$0(4);
        }
        if (value == null) {
            JSONUtils.$$$reportNull$$$0(5);
        }
        if (defValue == null) {
            JSONUtils.$$$reportNull$$$0(6);
        }
        String string = object.has(value) ? object.getString(value) : defValue;
        if (string == null) {
            JSONUtils.$$$reportNull$$$0(7);
        }
        return string;
    }

    @NotNull
    public static JSONObject getOrDefaultJSONObject(@NotNull JSONObject object, @NotNull String value, @NotNull JSONObject defValue) {
        if (object == null) {
            JSONUtils.$$$reportNull$$$0(8);
        }
        if (value == null) {
            JSONUtils.$$$reportNull$$$0(9);
        }
        if (defValue == null) {
            JSONUtils.$$$reportNull$$$0(10);
        }
        JSONObject jSONObject = object.has(value) ? object.getJSONObject(value) : defValue;
        if (jSONObject == null) {
            JSONUtils.$$$reportNull$$$0(11);
        }
        return jSONObject;
    }

    @NotNull
    public static JSONArray getOrDefaultJSONArray(@NotNull JSONObject object, @NotNull String value, @NotNull JSONArray defValue) {
        if (object == null) {
            JSONUtils.$$$reportNull$$$0(12);
        }
        if (value == null) {
            JSONUtils.$$$reportNull$$$0(13);
        }
        if (defValue == null) {
            JSONUtils.$$$reportNull$$$0(14);
        }
        JSONArray jSONArray = object.has(value) ? object.getJSONArray(value) : defValue;
        if (jSONArray == null) {
            JSONUtils.$$$reportNull$$$0(15);
        }
        return jSONArray;
    }

    @NotNull
    public static String getOrThrowInstanceException(@NotNull JSONObject object, @NotNull String value) throws InstanceParserException {
        if (object == null) {
            JSONUtils.$$$reportNull$$$0(16);
        }
        if (value == null) {
            JSONUtils.$$$reportNull$$$0(17);
        }
        if (object.has(value)) {
            String string = object.getString(value);
            if (string == null) {
                JSONUtils.$$$reportNull$$$0(18);
            }
            return string;
        }
        throw new InstanceParserException("Couldn't find variable and object (" + value + ") in pack.json!");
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
            case 7: 
            case 11: 
            case 15: 
            case 18: {
                string = "@NotNull method %s.%s must not return null";
                break;
            }
        }
        switch (n) {
            default: {
                n2 = 3;
                break;
            }
            case 7: 
            case 11: 
            case 15: 
            case 18: {
                n2 = 2;
                break;
            }
        }
        Object[] objectArray3 = new Object[n2];
        switch (n) {
            default: {
                objectArray2 = objectArray3;
                objectArray3[0] = "object";
                break;
            }
            case 1: 
            case 3: 
            case 5: 
            case 9: 
            case 13: 
            case 17: {
                objectArray2 = objectArray3;
                objectArray3[0] = "value";
                break;
            }
            case 6: 
            case 10: 
            case 14: {
                objectArray2 = objectArray3;
                objectArray3[0] = "defValue";
                break;
            }
            case 7: 
            case 11: 
            case 15: 
            case 18: {
                objectArray2 = objectArray3;
                objectArray3[0] = "kz/chesschicken/openrbl/JSONUtils";
                break;
            }
        }
        switch (n) {
            default: {
                objectArray = objectArray2;
                objectArray2[1] = "kz/chesschicken/openrbl/JSONUtils";
                break;
            }
            case 7: {
                objectArray = objectArray2;
                objectArray2[1] = "getOrDefaultString";
                break;
            }
            case 11: {
                objectArray = objectArray2;
                objectArray2[1] = "getOrDefaultJSONObject";
                break;
            }
            case 15: {
                objectArray = objectArray2;
                objectArray2[1] = "getOrDefaultJSONArray";
                break;
            }
            case 18: {
                objectArray = objectArray2;
                objectArray2[1] = "getOrThrowInstanceException";
                break;
            }
        }
        switch (n) {
            default: {
                objectArray = objectArray;
                objectArray[2] = "getOrDefaultInt";
                break;
            }
            case 2: 
            case 3: {
                objectArray = objectArray;
                objectArray[2] = "getOrDefaultBoolean";
                break;
            }
            case 4: 
            case 5: 
            case 6: {
                objectArray = objectArray;
                objectArray[2] = "getOrDefaultString";
                break;
            }
            case 7: 
            case 11: 
            case 15: 
            case 18: {
                break;
            }
            case 8: 
            case 9: 
            case 10: {
                objectArray = objectArray;
                objectArray[2] = "getOrDefaultJSONObject";
                break;
            }
            case 12: 
            case 13: 
            case 14: {
                objectArray = objectArray;
                objectArray[2] = "getOrDefaultJSONArray";
                break;
            }
            case 16: 
            case 17: {
                objectArray = objectArray;
                objectArray[2] = "getOrThrowInstanceException";
                break;
            }
        }
        String string2 = String.format(string, objectArray);
        switch (n) {
            default: {
                runtimeException = new IllegalArgumentException(string2);
                break;
            }
            case 7: 
            case 11: 
            case 15: 
            case 18: {
                runtimeException = new IllegalStateException(string2);
                break;
            }
        }
        throw runtimeException;
    }
}

