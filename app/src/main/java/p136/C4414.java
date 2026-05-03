package p136;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import sun.security.util.DerValue;

/* JADX INFO: renamed from: ⁱⁱ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C4414 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected final DataInputStream f11955;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected final byte[] f11956 = new byte[8];

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f11957 = 0;

    public C4414(InputStream inputStream) throws IOException {
        this.f11955 = new DataInputStream(inputStream);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m9861() throws IOException {
        this.f11955.close();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public int m9862() throws IOException {
        return this.f11957;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int m9863(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f11955.read(bArr, i, i2);
        this.f11957 += i3;
        return i3;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public final byte m9864() throws IOException {
        this.f11957++;
        return this.f11955.readByte();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public final void m9865(byte[] bArr) throws IOException {
        this.f11955.readFully(bArr, 0, bArr.length);
        this.f11957 += bArr.length;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public final int m9866() throws IOException {
        this.f11955.readFully(this.f11956, 0, 4);
        this.f11957 += 4;
        byte[] bArr = this.f11956;
        return (bArr[0] & 255) | (bArr[3] << DerValue.tag_GeneralizedTime) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public int[] m9867(int i) throws IOException {
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = m9866();
        }
        return iArr;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m9868(int i) throws IOException {
        int iM9862 = i - m9862();
        if (iM9862 > 0) {
            m9869(iM9862);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final int m9869(int i) throws IOException {
        this.f11957 += i;
        return this.f11955.skipBytes(i);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m9870(int i, int i2) throws IOException {
        int iM9866 = m9866();
        if (iM9866 == i2) {
            m9870(i, -1);
        } else if (iM9866 != i) {
            throw new IOException(String.format("Expected: 0x%08x, got: 0x%08x", Integer.valueOf(i), Integer.valueOf(iM9866)));
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m9871() throws IOException {
        m9869(4);
    }
}
