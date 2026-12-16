package ru.astronika.website;
import ru.astronika.linotype.client.Browser;
public final class MoiTheme {
    public static void initialize(){Browser.restoreTheme("formulyar-theme","paper");Browser.restorePreference("grid","normal");Browser.restorePreference("scale","normal");Browser.restorePreference("motion","on");Browser.enablePageMotion("nav a[data-route-order]","data-route-order");}
    public static void paper(){Browser.setTheme("formulyar-theme","paper");}
    public static void graphite(){Browser.setTheme("formulyar-theme","dark");}
    public static void blueprint(){Browser.setTheme("formulyar-theme","blue");}
    public static void gridOff(){Browser.setPreference("grid","off");}
    public static void gridNormal(){Browser.setPreference("grid","normal");}
    public static void gridStrong(){Browser.setPreference("grid","strong");}
    public static void scaleSmall(){Browser.setPreference("scale","small");}
    public static void scaleNormal(){Browser.setPreference("scale","normal");}
    public static void scaleLarge(){Browser.setPreference("scale","large");}
    public static void motionOn(){Browser.setPreference("motion","on");}
    public static void motionOff(){Browser.setPreference("motion","off");}
}
