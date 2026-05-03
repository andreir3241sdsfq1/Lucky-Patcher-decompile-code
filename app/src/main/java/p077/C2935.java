package p077;

import java.util.Locale;
import java.util.logging.Logger;

/* JADX INFO: renamed from: ʽﾞ.י, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C2935 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final Logger f8992 = Logger.getLogger(C2935.class.getName());

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final InterfaceC2934 f8993 = m7882();

    /* JADX INFO: renamed from: ʽﾞ.י$ʼ, reason: contains not printable characters */
    private static final class C2937 implements InterfaceC2934 {
        private C2937() {
        }
    }

    private C2935() {
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static String m7881(double d) {
        return String.format(Locale.ROOT, "%.4g", Double.valueOf(d));
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static InterfaceC2934 m7882() {
        return new C2937();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static long m7883() {
        return System.nanoTime();
    }
}
