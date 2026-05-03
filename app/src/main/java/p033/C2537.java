package p033;

import java.util.zip.CRC32;
import java.util.zip.ZipException;
import p031.C2527;
import p031.C2530;

/* JADX INFO: renamed from: ʼˈ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2537 implements InterfaceC2545, Cloneable {

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static final C2530 f6865 = new C2530(30062);

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f6866 = 0;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f6867 = 0;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f6868 = 0;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private String f6869 = "";

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private boolean f6870 = false;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private CRC32 f6871 = new CRC32();

    public Object clone() {
        try {
            C2537 c2537 = (C2537) super.clone();
            c2537.f6871 = new CRC32();
            return c2537;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ʻ */
    public C2530 mo6683() {
        return f6865;
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ʼ */
    public C2530 mo6684() {
        return new C2530(m6778().getBytes().length + 14);
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ʽ */
    public byte[] mo6685() {
        return mo6687();
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ʿ */
    public void mo6686(byte[] bArr, int i, int i2) throws ZipException {
        long jM6727 = C2527.m6727(bArr, i);
        int i3 = i2 - 4;
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i + 4, bArr2, 0, i3);
        this.f6871.reset();
        this.f6871.update(bArr2);
        long value = this.f6871.getValue();
        if (jM6727 != value) {
            throw new ZipException("bad CRC checksum " + Long.toHexString(jM6727) + " instead of " + Long.toHexString(value));
        }
        int iM6754 = C2530.m6754(bArr2, 0);
        int iM6727 = (int) C2527.m6727(bArr2, 2);
        byte[] bArr3 = new byte[iM6727];
        this.f6867 = C2530.m6754(bArr2, 6);
        this.f6868 = C2530.m6754(bArr2, 8);
        if (iM6727 == 0) {
            this.f6869 = "";
        } else {
            System.arraycopy(bArr2, 10, bArr3, 0, iM6727);
            this.f6869 = new String(bArr3);
        }
        m6784((iM6754 & 16384) != 0);
        m6785(iM6754);
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ˆ */
    public byte[] mo6687() {
        int iM6757 = mo6684().m6757();
        int i = iM6757 - 4;
        byte[] bArr = new byte[i];
        System.arraycopy(C2530.m6752(m6779()), 0, bArr, 0, 2);
        byte[] bytes = m6778().getBytes();
        System.arraycopy(C2527.m6725(bytes.length), 0, bArr, 2, 4);
        System.arraycopy(C2530.m6752(m6781()), 0, bArr, 6, 2);
        System.arraycopy(C2530.m6752(m6777()), 0, bArr, 8, 2);
        System.arraycopy(bytes, 0, bArr, 10, bytes.length);
        this.f6871.reset();
        this.f6871.update(bArr);
        byte[] bArr2 = new byte[iM6757];
        System.arraycopy(C2527.m6725(this.f6871.getValue()), 0, bArr2, 0, 4);
        System.arraycopy(bArr, 0, bArr2, 4, i);
        return bArr2;
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ˈ */
    public C2530 mo6688() {
        return mo6684();
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public int m6777() {
        return this.f6868;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public String m6778() {
        return this.f6869;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public int m6779() {
        return this.f6866;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    protected int m6780(int i) {
        return (i & 4095) | (m6783() ? 40960 : m6782() ? 16384 : 32768);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public int m6781() {
        return this.f6867;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public boolean m6782() {
        return this.f6870 && !m6783();
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public boolean m6783() {
        return m6778().length() != 0;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public void m6784(boolean z) {
        this.f6870 = z;
        this.f6866 = m6780(this.f6866);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public void m6785(int i) {
        this.f6866 = m6780(i);
    }
}
