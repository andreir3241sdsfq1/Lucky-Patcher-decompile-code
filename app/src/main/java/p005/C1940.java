package p005;

import p027.C2332;
import sun.security.util.DerValue;

/* JADX INFO: renamed from: ʻʿ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1940 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final byte[] f6092;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final int f6093;

    public C1940(byte[] bArr) {
        this(bArr, 0);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public int m5681(int i) {
        return this.f6092[this.f6093 + i];
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public int m5682(int i) {
        byte[] bArr = this.f6092;
        int i2 = i + this.f6093;
        return (bArr[i2 + 3] << DerValue.tag_GeneralizedTime) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public long m5683(int i) {
        byte[] bArr = this.f6092;
        int i2 = i + this.f6093;
        return ((long) ((bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16))) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48) | (((long) bArr[i2 + 7]) << 56);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public int m5684(int i) {
        byte[] bArr = this.f6092;
        int i2 = i + this.f6093;
        int i3 = (bArr[i2 + 3] << DerValue.tag_GeneralizedTime) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
        if (i3 >= -1) {
            return i3;
        }
        throw new C2332("Encountered optional uint that is out of range at offset 0x%x", Integer.valueOf(i2));
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public int m5685(int i) {
        byte[] bArr = this.f6092;
        int i2 = i + this.f6093;
        return (bArr[i2 + 1] << 8) | (bArr[i2] & 255);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public int m5686(int i) {
        byte[] bArr = this.f6092;
        int i2 = i + this.f6093;
        int i3 = (bArr[i2 + 3] << DerValue.tag_GeneralizedTime) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
        if (i3 >= 0) {
            return i3;
        }
        throw new C2332("Encountered small uint that is out of range at offset 0x%x", Integer.valueOf(i2));
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public int m5687(int i) {
        return this.f6092[i + this.f6093] & 255;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public int m5688(int i) {
        byte[] bArr = this.f6092;
        int i2 = i + this.f6093;
        return ((bArr[i2 + 1] & 255) << 8) | (bArr[i2] & 255);
    }

    public C1940(byte[] bArr, int i) {
        this.f6092 = bArr;
        this.f6093 = i;
    }
}
