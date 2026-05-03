package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import p131.C4364;

/* JADX INFO: renamed from: androidx.core.app.ﾞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0510 {

    /* JADX INFO: renamed from: androidx.core.app.ﾞ$ʻ, reason: contains not printable characters */
    public static class C0511 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final Bundle f1895;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private IconCompat f1896;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final C0453[] f1897;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final C0453[] f1898;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private boolean f1899;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        boolean f1900;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private final int f1901;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private final boolean f1902;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        @Deprecated
        public int f1903;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public CharSequence f1904;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public PendingIntent f1905;

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public PendingIntent m1520() {
            return this.f1905;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public boolean m1521() {
            return this.f1899;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public C0453[] m1522() {
            return this.f1898;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public Bundle m1523() {
            return this.f1895;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public IconCompat m1524() {
            int i;
            if (this.f1896 == null && (i = this.f1903) != 0) {
                this.f1896 = IconCompat.m1555(null, "", i);
            }
            return this.f1896;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public C0453[] m1525() {
            return this.f1897;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public int m1526() {
            return this.f1901;
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public boolean m1527() {
            return this.f1900;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public CharSequence m1528() {
            return this.f1904;
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public boolean m1529() {
            return this.f1902;
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.ﾞ$ʼ, reason: contains not printable characters */
    public static final class C0512 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static Notification.BubbleMetadata m1530(C0512 c0512) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static Bundle m1519(Notification notification) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            return notification.extras;
        }
        if (i >= 16) {
            return C0440.m1422(notification);
        }
        return null;
    }

    /* JADX INFO: renamed from: androidx.core.app.ﾞ$ʽ, reason: contains not printable characters */
    public static class C0513 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public Context f1906;

        /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
        Bundle f1907;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public ArrayList<C0511> f1908;

        /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
        int f1909;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public ArrayList<C0452> f1910;

        /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
        int f1911;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        ArrayList<C0511> f1912;

        /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
        RemoteViews f1913;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        CharSequence f1914;

        /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
        Notification f1915;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        CharSequence f1916;

        /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
        RemoteViews f1917;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        PendingIntent f1918;

        /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
        int f1919;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        PendingIntent f1920;

        /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
        String f1921;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        RemoteViews f1922;

        /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
        C4364 f1923;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        Bitmap f1924;

        /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
        String f1925;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        CharSequence f1926;

        /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
        int f1927;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        int f1928;

        /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
        long f1929;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        int f1930;

        /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
        boolean f1931;

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        boolean f1932;

        /* JADX INFO: renamed from: יי, reason: contains not printable characters */
        boolean f1933;

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        boolean f1934;

        /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
        RemoteViews f1935;

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        CharSequence f1936;

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        CharSequence f1937;

        /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
        boolean f1938;

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        CharSequence[] f1939;

        /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
        String f1940;

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        int f1941;

        /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
        Icon f1942;

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        int f1943;

        /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
        Notification f1944;

        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        boolean f1945;

        /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
        @Deprecated
        public ArrayList<String> f1946;

        /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
        String f1947;

        /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
        boolean f1948;

        /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
        String f1949;

        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        boolean f1950;

        /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
        boolean f1951;

        public C0513(Context context, String str) {
            this.f1908 = new ArrayList<>();
            this.f1910 = new ArrayList<>();
            this.f1912 = new ArrayList<>();
            this.f1932 = true;
            this.f1950 = false;
            this.f1911 = 0;
            this.f1909 = 0;
            this.f1919 = 0;
            this.f1927 = 0;
            Notification notification = new Notification();
            this.f1944 = notification;
            this.f1906 = context;
            this.f1921 = str;
            notification.when = System.currentTimeMillis();
            this.f1944.audioStreamType = -1;
            this.f1930 = 0;
            this.f1946 = new ArrayList<>();
            this.f1931 = true;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        protected static CharSequence m1531(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private void m1532(int i, boolean z) {
            if (z) {
                Notification notification = this.f1944;
                notification.flags = i | notification.flags;
            } else {
                Notification notification2 = this.f1944;
                notification2.flags = (i ^ (-1)) & notification2.flags;
            }
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public Notification m1533() {
            return new C0438(this).m1417();
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public Bundle m1534() {
            if (this.f1907 == null) {
                this.f1907 = new Bundle();
            }
            return this.f1907;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public C0513 m1535(String str) {
            this.f1940 = str;
            return this;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public C0513 m1536(PendingIntent pendingIntent) {
            this.f1918 = pendingIntent;
            return this;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public C0513 m1537(CharSequence charSequence) {
            this.f1916 = m1531(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public C0513 m1538(CharSequence charSequence) {
            this.f1914 = m1531(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public C0513 m1539(boolean z) {
            m1532(2, z);
            return this;
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public C0513 m1540(int i) {
            this.f1930 = i;
            return this;
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public C0513 m1541(int i) {
            this.f1944.icon = i;
            return this;
        }

        @Deprecated
        public C0513(Context context) {
            this(context, null);
        }
    }
}
