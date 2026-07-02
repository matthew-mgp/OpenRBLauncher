package kz.chesschicken.openrbl.main;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public final class Data {
    public static final byte JAVA_TEST_SUCCESS = 0;
    public static final byte JAVA_TEST_ERROR = 1;

    public static String getNews(String url) {
        try {
            String line;
            StringBuilder builder = new StringBuilder();
            BufferedReader in = new BufferedReader(new InputStreamReader(new URL(url).openStream(), StandardCharsets.UTF_8));
            while ((line = in.readLine()) != null) {
                if (line.contains("<h3><font color=\"#bf1717\">\u0412\u044b\u0448\u043b\u043e \u043e\u0431\u043d\u043e\u0432\u043b\u0435\u043d\u0438\u0435 \u043b\u0430\u0443\u043d\u0447\u0435\u0440\u0430. \u0421\u043a\u0430\u0447\u0438\u0432\u0430\u0442\u044c \u043d\u0430 https:
                    line = line.replace("<h3><font color=\"#bf1717\">\u0412\u044b\u0448\u043b\u043e \u043e\u0431\u043d\u043e\u0432\u043b\u0435\u043d\u0438\u0435 \u043b\u0430\u0443\u043d\u0447\u0435\u0440\u0430. \u0421\u043a\u0430\u0447\u0438\u0432\u0430\u0442\u044c \u043d\u0430 https:
                }
                builder.append(line);
            }
            in.close();
            return builder.toString();
        }
        catch (MalformedURLException e) {
            return "Malformed URL: " + e.getMessage();
        }
        catch (IOException e) {
            return "I/O Error: " + e.getMessage();
        }
    }
}

