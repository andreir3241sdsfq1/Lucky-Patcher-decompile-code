package p128;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import p055.C2825;

/* JADX INFO: renamed from: ᴵᴵ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4245 {

    /* JADX INFO: renamed from: ᴵᴵ.ˈ$ʻ, reason: contains not printable characters */
    public static class C4246 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final int f11602;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final C4247[] f11603;

        @Deprecated
        public C4246(int i, C4247[] c4247Arr) {
            this.f11602 = i;
            this.f11603 = c4247Arr;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static C4246 m9537(int i, C4247[] c4247Arr) {
            return new C4246(i, c4247Arr);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public C4247[] m9538() {
            return this.f11603;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int m9539() {
            return this.f11602;
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ.ˈ$ʼ, reason: contains not printable characters */
    public static class C4247 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final Uri f11604;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final int f11605;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final int f11606;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final boolean f11607;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private final int f11608;

        @Deprecated
        public C4247(Uri uri, int i, int i2, boolean z, int i3) {
            this.f11604 = (Uri) C2825.m7553(uri);
            this.f11605 = i;
            this.f11606 = i2;
            this.f11607 = z;
            this.f11608 = i3;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static C4247 m9540(Uri uri, int i, int i2, boolean z, int i3) {
            return new C4247(uri, i, i2, z, i3);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public int m9541() {
            return this.f11608;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int m9542() {
            return this.f11605;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public Uri m9543() {
            return this.f11604;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public int m9544() {
            return this.f11606;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public boolean m9545() {
            return this.f11607;
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ.ˈ$ʽ, reason: contains not printable characters */
    public static class C4248 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo9546(int i) {
            throw null;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void mo9547(Typeface typeface) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static Typeface m9536(Context context, C4238 c4238, int i, boolean z, int i2, Handler handler, C4248 c4248) {
        C4231 c4231 = new C4231(c4248, handler);
        return z ? C4239.m9530(context, c4238, c4231, i, i2) : C4239.m9529(context, c4238, i, null, c4231);
    }
}
