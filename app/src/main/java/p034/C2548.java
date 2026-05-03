package p034;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: ʼˉ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C2548 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    int f6898;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    int f6899;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    int f6900;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    int f6901;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    int f6902;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    int f6903;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    int f6904;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    int f6905;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    byte[] f6906;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    byte[] f6907;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    byte[] f6908;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    int f6909;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    int f6910;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    int f6911;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    long f6912;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    boolean f6913;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    boolean f6914;

    C2548(C2552 c2552, Charset charset) {
        this.f6898 = 10;
        this.f6899 = 10;
        if (c2552.m6852()) {
            this.f6898 = 20;
            this.f6899 = 20;
        }
        this.f6906 = c2552.m6842().getBytes(charset);
        this.f6914 = charset.name().equalsIgnoreCase("UTF-8");
        this.f6902 = (int) C2555.m6885(c2552.m6846());
        this.f6907 = c2552.m6836() == null ? new byte[0] : c2552.m6836();
        this.f6908 = c2552.m6826() == null ? new byte[0] : c2552.m6826().getBytes(charset);
        this.f6910 = c2552.m6840();
        this.f6911 = c2552.m6834();
        this.f6913 = c2552.m6851();
    }
}
