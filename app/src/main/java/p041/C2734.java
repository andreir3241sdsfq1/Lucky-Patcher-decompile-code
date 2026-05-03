package p041;

import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: renamed from: ʼـ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2734 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public String f7647;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public String f7648;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public long f7649;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public boolean f7651;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public boolean f7652;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public String f7650 = "";

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean f7653 = false;

    public C2734(String str, String str2, long j, boolean z, boolean z2) {
        this.f7647 = str;
        this.f7648 = str2;
        this.f7649 = j;
        this.f7651 = z;
        this.f7652 = z2;
        m7443(j);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m7443(long j) {
        if (j != 0) {
            this.f7650 = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(j));
        }
    }
}
