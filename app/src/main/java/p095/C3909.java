package p095;

import java.nio.ByteBuffer;
import java.util.Locale;
import net.lingala.zip4j.util.InternalZipConstants;
import p094.C3895;
import p096.C3913;
import p096.C3916;

/* JADX INFO: renamed from: ʾᐧ.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3909 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private String f10702;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private short f10703;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private Locale f10704;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private C3895 f10705;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private ByteBuffer f10706;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private long[] f10707;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private C3895 f10708;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f10709;

    public C3909(C3910 c3910) {
        this.f10703 = c3910.m8563();
        C3901 c3901M8560 = c3910.m8560();
        this.f10704 = new Locale(c3901M8560.m8507(), c3901M8560.m8505());
        this.f10709 = c3901M8560.m8506();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private C3902 m8549() {
        long jPosition = this.f10706.position();
        C3902 c3902 = new C3902();
        c3902.m8521(C3913.m8587(this.f10706));
        c3902.m8519(C3913.m8587(this.f10706));
        c3902.m8520(this.f10705.m8482(this.f10706.getInt()));
        if ((c3902.m8515() & 1) == 0) {
            C3913.m8582(this.f10706, jPosition + ((long) c3902.m8517()));
            c3902.m8522(C3916.m8597(this.f10706, this.f10708));
            return c3902;
        }
        C3903 c3903 = new C3903(c3902);
        c3903.m8526(C3913.m8586(this.f10706));
        c3903.m8525(C3913.m8586(this.f10706));
        C3913.m8582(this.f10706, jPosition + ((long) c3902.m8517()));
        C3908[] c3908Arr = new C3908[(int) c3903.m8524()];
        for (int i = 0; i < c3903.m8524(); i++) {
            c3908Arr[i] = m8550();
        }
        c3903.m8527(c3908Arr);
        return c3903;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private C3908 m8550() {
        C3908 c3908 = new C3908();
        c3908.m8547(C3913.m8586(this.f10706));
        c3908.m8548(C3916.m8597(this.f10706, this.f10708));
        if ((c3908.m8546() & 33554432) == 0) {
            c3908.m8546();
        }
        return c3908;
    }

    public String toString() {
        return "Type{name='" + this.f10702 + "', id=" + ((int) this.f10703) + ", locale=" + this.f10704 + '}';
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public int m8551() {
        return this.f10709;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public short m8552() {
        return this.f10703;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Locale m8553() {
        return this.f10704;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public C3902 m8554(int i) {
        long[] jArr = this.f10707;
        if (i >= jArr.length) {
            return null;
        }
        long j = jArr[i];
        if (j == InternalZipConstants.ZIP_64_LIMIT) {
            return null;
        }
        C3913.m8582(this.f10706, j);
        return m8549();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m8555(ByteBuffer byteBuffer) {
        this.f10706 = byteBuffer;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m8556(C3895 c3895) {
        this.f10705 = c3895;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m8557(String str) {
        this.f10702 = str;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m8558(long[] jArr) {
        this.f10707 = jArr;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m8559(C3895 c3895) {
        this.f10708 = c3895;
    }
}
