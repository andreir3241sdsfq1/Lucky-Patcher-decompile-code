package p028;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import p055.C2825;

/* JADX INFO: renamed from: ʼʼ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2473 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final ClipData f6704;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final int f6705;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final int f6706;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final Uri f6707;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    final Bundle f6708;

    /* JADX INFO: renamed from: ʼʼ.ˆ$ʻ, reason: contains not printable characters */
    public static final class C2474 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        ClipData f6709;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f6710;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f6711;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        Uri f6712;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        Bundle f6713;

        public C2474(ClipData clipData, int i) {
            this.f6709 = clipData;
            this.f6710 = i;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public C2473 m6568() {
            return new C2473(this);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public C2474 m6569(Bundle bundle) {
            this.f6713 = bundle;
            return this;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public C2474 m6570(int i) {
            this.f6711 = i;
            return this;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public C2474 m6571(Uri uri) {
            this.f6712 = uri;
            return this;
        }
    }

    C2473(C2474 c2474) {
        this.f6704 = (ClipData) C2825.m7553(c2474.f6709);
        this.f6705 = C2825.m7550(c2474.f6710, 0, 3, "source");
        this.f6706 = C2825.m7552(c2474.f6711, 1);
        this.f6707 = c2474.f6712;
        this.f6708 = c2474.f6713;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static String m6563(int i) {
        return (i & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static String m6564(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? String.valueOf(i) : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    public String toString() {
        return "ContentInfoCompat{clip=" + this.f6704 + ", source=" + m6564(this.f6705) + ", flags=" + m6563(this.f6706) + ", linkUri=" + this.f6707 + ", extras=" + this.f6708 + "}";
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public ClipData m6565() {
        return this.f6704;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int m6566() {
        return this.f6706;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public int m6567() {
        return this.f6705;
    }
}
