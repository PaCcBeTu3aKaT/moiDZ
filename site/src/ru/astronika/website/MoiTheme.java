package ru.astronika.website;
import ru.astronika.linotype.client.Browser;
public final class MoiTheme {
    public static void initialize(){Browser.restoreTheme("moidZ-theme","paper");Browser.enablePageMotion("nav a[data-route-order]","data-route-order");}
    public static void paper(){Browser.setTheme("moidZ-theme","paper");}
    public static void graphite(){Browser.setTheme("moidZ-theme","dark");}
    public static void blueprint(){Browser.setTheme("moidZ-theme","blue");}
}
