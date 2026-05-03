package p034;

/* JADX INFO: renamed from: ʼˉ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2550 implements Cloneable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f6916;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f6917;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private byte[] f6918;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static C2550 m6813(int i, byte[] bArr) {
        int i2 = 0;
        while (bArr.length - i2 >= 4) {
            int iM6888 = C2555.m6888(bArr, i2);
            int iM68882 = C2555.m6888(bArr, i2 + 2);
            int i3 = i2 + 4;
            if (iM68882 < 0 || iM68882 > bArr.length - i3) {
                break;
            }
            if (iM6888 == i) {
                byte[] bArr2 = new byte[iM68882];
                System.arraycopy(bArr, i3, bArr2, 0, iM68882);
                C2550 c2550 = new C2550();
                c2550.m6819(i);
                c2550.m6820(iM68882);
                c2550.m6818(bArr2);
                return c2550;
            }
            i2 = i3 + iM68882;
        }
        return null;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2550 clone() throws CloneNotSupportedException {
        return (C2550) super.clone();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public byte[] m6815() {
        return this.f6918;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public int m6816(int i) {
        return C2555.m6886(this.f6918, i);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public int m6817(int i) {
        return C2555.m6887(this.f6918, i);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m6818(byte[] bArr) {
        this.f6918 = bArr;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m6819(int i) {
        this.f6916 = i;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m6820(int i) {
        this.f6917 = i;
    }
}
