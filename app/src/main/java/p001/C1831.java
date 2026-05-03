package p001;

import android.os.Build;
import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: renamed from: ʻʻ.ʽʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1831 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final Locale f5906 = new Locale("", "");

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int m5542(Locale locale) {
        byte directionality = Character.getDirectionality(locale.getDisplayName(locale).charAt(0));
        return (directionality == 1 || directionality == 2) ? 1 : 0;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static int m5543(Locale locale) {
        if (Build.VERSION.SDK_INT >= 17) {
            return TextUtils.getLayoutDirectionFromLocale(locale);
        }
        if (locale == null || locale.equals(f5906)) {
            return 0;
        }
        String strM5548 = C1834.m5548(locale);
        return strM5548 == null ? m5542(locale) : (strM5548.equalsIgnoreCase("Arab") || strM5548.equalsIgnoreCase("Hebr")) ? 1 : 0;
    }
}
