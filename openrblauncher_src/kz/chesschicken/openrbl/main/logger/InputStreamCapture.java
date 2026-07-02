package kz.chesschicken.openrbl.main.logger;

import java.io.OutputStream;
import java.io.PrintStream;
import kz.chesschicken.openrbl.main.logger.SystemLogger;

public class InputStreamCapture
extends PrintStream {
    public InputStreamCapture(OutputStream o) {
        super(o, true);
    }

    @Override
    public void print(String s) {
        SystemLogger.getInstance().queueString(s);
        super.print(s);
    }
}

