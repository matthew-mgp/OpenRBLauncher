package kz.chesschicken.openrbl.main.dialog;

public class LangData {
    public final String value;
    private final String showString;

    public LangData(String a, String b) {
        this.value = a;
        this.showString = b;
    }

    public String toString() {
        return this.showString.replace("$NAME", this.value);
    }

    public static enum Fixed {
        en_US,
        ru_RU;

    }
}

