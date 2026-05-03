package p131;

import android.content.LocusId;
import android.os.Build;
import p055.C2825;

/* JADX INFO: renamed from: ᵔ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C4364 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final String f11889;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final LocusId f11890;

    /* JADX INFO: renamed from: ᵔ.ˊ$ʻ, reason: contains not printable characters */
    private static class C4365 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static LocusId m9758(String str) {
            return new LocusId(str);
        }
    }

    public C4364(String str) {
        this.f11889 = (String) C2825.m7555(str, "id cannot be empty");
        if (Build.VERSION.SDK_INT >= 29) {
            this.f11890 = C4365.m9758(str);
        } else {
            this.f11890 = null;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private String m9755() {
        return this.f11889.length() + "_chars";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4364.class != obj.getClass()) {
            return false;
        }
        C4364 c4364 = (C4364) obj;
        String str = this.f11889;
        return str == null ? c4364.f11889 == null : str.equals(c4364.f11889);
    }

    public int hashCode() {
        String str = this.f11889;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LocusIdCompat[" + m9755() + "]";
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public String m9756() {
        return this.f11889;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public LocusId m9757() {
        return this.f11890;
    }
}
