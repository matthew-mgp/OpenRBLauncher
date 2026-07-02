package kz.chesschicken.openrbl.main.dialog;

import com.formdev.flatlaf.FlatDarculaLaf;
import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatIntelliJLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.intellijthemes.FlatArcDarkIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatArcDarkOrangeIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatArcIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatArcOrangeIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatCarbonIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatCobalt2IJTheme;
import com.formdev.flatlaf.intellijthemes.FlatCyanLightIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatDarkFlatIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatDarkPurpleIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatDraculaIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatGradiantoDarkFuchsiaIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatGradiantoDeepOceanIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatGradiantoMidnightBlueIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatGradiantoNatureGreenIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatGrayIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatGruvboxDarkHardIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatGruvboxDarkMediumIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatGruvboxDarkSoftIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatHiberbeeDarkIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatHighContrastIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatLightFlatIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatMaterialDesignDarkIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatMonocaiIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatMonokaiProIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatNordIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatOneDarkIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatSolarizedDarkIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatSolarizedLightIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatSpacegrayIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatVuesionIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatXcodeDarkIJTheme;
import java.util.function.Supplier;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.plaf.basic.BasicLookAndFeel;
import org.jetbrains.annotations.NotNull;

public enum EnumTheme {
    FLATLAF_LIGHT("FlatLaf Light", FlatLightLaf::new),
    FLATLAF_INTELLIJ("FlatLaf Intellij", FlatIntelliJLaf::new),
    FLATLAF_DARK("FlatLaf Dark", FlatDarkLaf::new),
    FLATLAF_DARCULA("FlatLaf Darcula", FlatDarculaLaf::new),
    ARC("Arc", FlatArcIJTheme::new),
    ARC_ORANGE("Arc - Orange", FlatArcOrangeIJTheme::new),
    ARC_DARK("Arc Dark", FlatArcDarkIJTheme::new),
    ARC_DARK_ORANGE("Arc Dark Orange", FlatArcDarkOrangeIJTheme::new),
    CARBON("Carbon", FlatCarbonIJTheme::new),
    COBALT_2("Cobalt 2", FlatCobalt2IJTheme::new),
    CYAN_LIGHT("Cyan Light", FlatCyanLightIJTheme::new),
    DARK_FLAT("Dark Flat", FlatDarkFlatIJTheme::new),
    DARK_PURPLE("Dark purple", FlatDarkPurpleIJTheme::new),
    DRACULA("Dracula", FlatDraculaIJTheme::new),
    GRADIANTO_DARK_FUCHSIA("Gradianto Dark Fuchsia", FlatGradiantoDarkFuchsiaIJTheme::new),
    GRADIANTO_DEEP_OCEAN("Gradianto Deep Ocean", FlatGradiantoDeepOceanIJTheme::new),
    GRADIANTO_MIDNIGHT_BLUE("Gradianto Midnight Blue", FlatGradiantoMidnightBlueIJTheme::new),
    GRADIANTO_NATURE_GREEN("Gradianto Nature Green", FlatGradiantoNatureGreenIJTheme::new),
    GRAY("Gray", FlatGrayIJTheme::new),
    GRUVBOX_DARK_HARD("Gruvbox Dark Hard", FlatGruvboxDarkHardIJTheme::new),
    GRUVBOX_DARK_MEDIUM("Gruvbox Dark Medium", FlatGruvboxDarkMediumIJTheme::new),
    GRUVBOX_DARK_SOFT("Gruvbox Dark Soft", FlatGruvboxDarkSoftIJTheme::new),
    HIBERBEE_DARK("Hiberbee Dark", FlatHiberbeeDarkIJTheme::new),
    HIGH_CONTRAST("High contrast", FlatHighContrastIJTheme::new),
    LIGHT_FLAT("Light Flat", FlatLightFlatIJTheme::new),
    MATERIAL_DESIGN_DARK("Material Design Dark", FlatMaterialDesignDarkIJTheme::new),
    MONOCAI("Monocai", FlatMonocaiIJTheme::new),
    MONOCAI_PRO("Monocai Pro", FlatMonokaiProIJTheme::new),
    NORD("Nord", FlatNordIJTheme::new),
    ONE_DARK("One Dark", FlatOneDarkIJTheme::new),
    SOLARIZED_DARK("Solarized Dark", FlatSolarizedDarkIJTheme::new),
    SOLARIZED_LIGHT("Solarized Light", FlatSolarizedLightIJTheme::new),
    SPACEGRAY("Spacegray", FlatSpacegrayIJTheme::new),
    VUESION("Vuesion", FlatVuesionIJTheme::new),
    XCODE_DARK("Xcode-Dark", FlatXcodeDarkIJTheme::new);

    public final String name;
    public final Supplier<BasicLookAndFeel> supplier;

    private EnumTheme(String s, Supplier<BasicLookAndFeel> a) {
        if (s == null) {
            EnumTheme.$$$reportNull$$$0(0);
        }
        if (a == null) {
            EnumTheme.$$$reportNull$$$0(1);
        }
        this.name = s;
        this.supplier = a;
    }

    public void apply() {
        try {
            UIManager.setLookAndFeel(this.supplier.get());
        }
        catch (UnsupportedLookAndFeelException e) {
            e.printStackTrace();
        }
    }

    @NotNull
    public String toString() {
        String string = this.name;
        if (string == null) {
            EnumTheme.$$$reportNull$$$0(2);
        }
        return string;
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
                objectArray3[0] = "s";
                break;
            }
            case 1: {
                objectArray2 = objectArray3;
                objectArray3[0] = "a";
                break;
            }
            case 2: {
                objectArray2 = objectArray3;
                objectArray3[0] = "kz/chesschicken/openrbl/main/dialog/EnumTheme";
                break;
            }
        }
        switch (n) {
            default: {
                objectArray = objectArray2;
                objectArray2[1] = "kz/chesschicken/openrbl/main/dialog/EnumTheme";
                break;
            }
            case 2: {
                objectArray = objectArray2;
                objectArray2[1] = "toString";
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

