package p031;

/* JADX INFO: renamed from: ʼʿ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2530 implements Cloneable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f6825;

    public C2530(int i) {
        this.f6825 = i;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static byte[] m6752(int i) {
        return new byte[]{(byte) (i & 255), (byte) ((i & 65280) >> 8)};
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static int m6753(byte[] bArr) {
        return m6754(bArr, 0);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static int m6754(byte[] bArr, int i) {
        return ((bArr[i + 1] << 8) & 65280) + (bArr[i] & 255);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static void m6755(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i & 255);
        bArr[i2 + 1] = (byte) ((i & 65280) >> 8);
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof C2530) && this.f6825 == ((C2530) obj).m6757();
    }

    public int hashCode() {
        return this.f6825;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public byte[] m6756() {
        int i = this.f6825;
        return new byte[]{(byte) (i & 255), (byte) ((i & 65280) >> 8)};
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int m6757() {
        return this.f6825;
    }

    public C2530(byte[] bArr, int i) {
        this.f6825 = m6754(bArr, i);
    }
}
