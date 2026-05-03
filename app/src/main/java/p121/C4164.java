package p121;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: renamed from: ـ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4164 {

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private static int f11244 = 1;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public boolean f11245;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private String f11246;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public float f11250;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    EnumC4165 f11254;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int f11247 = -1;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    int f11248 = -1;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public int f11249 = 0;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean f11251 = false;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    float[] f11252 = new float[9];

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    float[] f11253 = new float[9];

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    C4152[] f11255 = new C4152[16];

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    int f11256 = 0;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public int f11257 = 0;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    HashSet<C4152> f11258 = null;

    /* JADX INFO: renamed from: ـ.ˊ$ʻ, reason: contains not printable characters */
    public enum EnumC4165 {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public C4164(EnumC4165 enumC4165, String str) {
        this.f11254 = enumC4165;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static void m9273() {
        f11244++;
    }

    public String toString() {
        if (this.f11246 != null) {
            return "" + this.f11246;
        }
        return "" + this.f11247;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final void m9274(C4152 c4152) {
        int i = 0;
        while (true) {
            int i2 = this.f11256;
            if (i >= i2) {
                C4152[] c4152Arr = this.f11255;
                if (i2 >= c4152Arr.length) {
                    this.f11255 = (C4152[]) Arrays.copyOf(c4152Arr, c4152Arr.length * 2);
                }
                C4152[] c4152Arr2 = this.f11255;
                int i3 = this.f11256;
                c4152Arr2[i3] = c4152;
                this.f11256 = i3 + 1;
                return;
            }
            if (this.f11255[i] == c4152) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final void m9275(C4152 c4152) {
        int i = this.f11256;
        int i2 = 0;
        while (i2 < i) {
            if (this.f11255[i2] == c4152) {
                while (i2 < i - 1) {
                    C4152[] c4152Arr = this.f11255;
                    int i3 = i2 + 1;
                    c4152Arr[i2] = c4152Arr[i3];
                    i2 = i3;
                }
                this.f11256--;
                return;
            }
            i2++;
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m9276() {
        this.f11246 = null;
        this.f11254 = EnumC4165.UNKNOWN;
        this.f11249 = 0;
        this.f11247 = -1;
        this.f11248 = -1;
        this.f11250 = 0.0f;
        this.f11251 = false;
        int i = this.f11256;
        for (int i2 = 0; i2 < i; i2++) {
            this.f11255[i2] = null;
        }
        this.f11256 = 0;
        this.f11257 = 0;
        this.f11245 = false;
        Arrays.fill(this.f11253, 0.0f);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m9277(C4155 c4155, float f) {
        this.f11250 = f;
        this.f11251 = true;
        int i = this.f11256;
        for (int i2 = 0; i2 < i; i2++) {
            this.f11255[i2].m9224(c4155, this, false);
        }
        this.f11256 = 0;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m9278(EnumC4165 enumC4165, String str) {
        this.f11254 = enumC4165;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public final void m9279(C4152 c4152) {
        int i = this.f11256;
        for (int i2 = 0; i2 < i; i2++) {
            this.f11255[i2].mo9204(c4152, false);
        }
        this.f11256 = 0;
    }
}
