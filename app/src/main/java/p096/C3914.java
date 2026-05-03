package p096;

import java.util.Locale;

/* JADX INFO: renamed from: ʾᴵ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3914 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static final Locale f10723 = new Locale("", "");

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static int m8590(Locale locale, Locale locale2) {
        if (locale == null) {
            return -1;
        }
        if (!locale.getLanguage().equals(locale2.getLanguage())) {
            return (locale2.getCountry().isEmpty() || locale2.getLanguage().isEmpty()) ? 1 : 0;
        }
        if (locale.getCountry().equals(locale2.getCountry())) {
            return 3;
        }
        return locale2.getCountry().isEmpty() ? 2 : 0;
    }
}
