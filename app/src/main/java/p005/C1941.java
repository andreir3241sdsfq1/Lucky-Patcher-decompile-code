package p005;

import org.jf.dexlib2.analysis.RegisterType;
import p005.C1940;
import p027.C2332;
import p027.C2338;
import sun.security.util.DerValue;

/* JADX INFO: renamed from: ʻʿ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1941<T extends C1940> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final T f6094;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f6095;

    public C1941(T t, int i) {
        this.f6094 = t;
        this.f6095 = i;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private int m5689(boolean z) {
        T t = this.f6094;
        int i = t.f6093;
        int i2 = this.f6095 + i;
        byte[] bArr = t.f6092;
        int i3 = i2 + 1;
        byte b = bArr[i2];
        int i4 = b & 255;
        if (i4 > 127) {
            int i5 = i2 + 2;
            byte b2 = bArr[i3];
            int i6 = b2 & 255;
            int i7 = ((b2 & 127) << 7) | (b & 127);
            if (i6 > 127) {
                int i8 = i2 + 3;
                byte b3 = bArr[i5];
                int i9 = b3 & 255;
                i4 = ((b3 & 127) << 14) | i7;
                if (i9 > 127) {
                    i3 = i2 + 4;
                    byte b4 = bArr[i8];
                    i4 |= (b4 & 127) << 21;
                    if ((b4 & 255) > 127) {
                        int i10 = i2 + 5;
                        byte b5 = bArr[i3];
                        if (b5 < 0) {
                            throw new C2332("Invalid uleb128 integer encountered at offset 0x%x", Integer.valueOf(this.f6095));
                        }
                        if ((b5 & RegisterType.DOUBLE_HI) > 7 && !z) {
                            throw new C2332("Encountered valid uleb128 that is out of range at offset 0x%x", Integer.valueOf(this.f6095));
                        }
                        i4 |= b5 << DerValue.tag_UniversalString;
                        i3 = i10;
                    }
                } else {
                    i3 = i8;
                }
            } else {
                i4 = i7;
                i3 = i5;
            }
        }
        this.f6095 = i3 - i;
        return i4;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public int m5690() {
        return this.f6095;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m5691(int i) {
        this.f6095 += i;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int m5692() {
        return this.f6094.m5687(this.f6095);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public int m5693() {
        return this.f6094.m5688(this.f6095);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public int m5694() {
        T t = this.f6094;
        int i = t.f6093;
        int i2 = this.f6095 + i;
        byte[] bArr = t.f6092;
        int i3 = i2 + 1;
        byte b = bArr[i2];
        int i4 = b & 255;
        if (i4 > 127) {
            int i5 = i2 + 2;
            byte b2 = bArr[i3];
            int i6 = b2 & 255;
            int i7 = ((b2 & 127) << 7) | (b & 127);
            if (i6 > 127) {
                int i8 = i2 + 3;
                byte b3 = bArr[i5];
                int i9 = b3 & 255;
                i4 = ((b3 & 127) << 14) | i7;
                if (i9 > 127) {
                    i3 = i2 + 4;
                    byte b4 = bArr[i8];
                    i4 |= (b4 & 127) << 21;
                    if ((b4 & 255) > 127) {
                        int i10 = i2 + 5;
                        byte b5 = bArr[i3];
                        if (b5 < 0) {
                            throw new C2332("Invalid uleb128 integer encountered at offset 0x%x", Integer.valueOf(this.f6095));
                        }
                        i4 |= b5 << DerValue.tag_UniversalString;
                        i3 = i10;
                    }
                } else {
                    i3 = i8;
                }
            } else {
                i4 = i7;
                i3 = i5;
            }
        }
        this.f6095 = i3 - i;
        return i4;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public int m5695() {
        int i = this.f6095;
        int iM5681 = this.f6094.m5681(i);
        this.f6095 = i + 1;
        return iM5681;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public int m5696() {
        return m5689(true);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public int m5697(int i) {
        int i2;
        int i3;
        int i4;
        T t = this.f6094;
        int i5 = t.f6093;
        int i6 = this.f6095 + i5;
        byte[] bArr = t.f6092;
        if (i != 1) {
            if (i == 2) {
                i3 = bArr[i6] & 255;
                i4 = bArr[1 + i6] << 8;
            } else if (i == 3) {
                i3 = (bArr[i6] & 255) | ((bArr[1 + i6] & 255) << 8);
                i4 = bArr[2 + i6] << RegisterType.UNINIT_REF;
            } else {
                if (i != 4) {
                    throw new C2332("Invalid size %d for sized int at offset 0x%x", Integer.valueOf(i), Integer.valueOf(this.f6095));
                }
                i2 = (bArr[3 + i6] << DerValue.tag_GeneralizedTime) | ((bArr[2 + i6] & 255) << 16) | ((bArr[1 + i6] & 255) << 8) | (bArr[i6] & 255);
            }
            i2 = i3 | i4;
        } else {
            i2 = bArr[i6];
        }
        this.f6095 = (i6 + i) - i5;
        return i2;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public long m5698(int i) {
        int i2;
        long j;
        long j2;
        long j3;
        T t = this.f6094;
        int i3 = t.f6093;
        int i4 = this.f6095 + i3;
        byte[] bArr = t.f6092;
        switch (i) {
            case 1:
                i2 = bArr[i4];
                j = i2;
                this.f6095 = (i4 + i) - i3;
                return j;
            case 2:
                i2 = (bArr[i4] & 255) | (bArr[1 + i4] << 8);
                j = i2;
                this.f6095 = (i4 + i) - i3;
                return j;
            case 3:
                i2 = (bArr[2 + i4] << RegisterType.UNINIT_REF) | ((bArr[1 + i4] & 255) << 8) | (bArr[i4] & 255);
                j = i2;
                this.f6095 = (i4 + i) - i3;
                return j;
            case 4:
                j2 = ((bArr[2 + i4] & 255) << 16) | ((bArr[1 + i4] & 255) << 8) | (bArr[i4] & 255);
                j3 = ((long) bArr[i4 + 3]) << 24;
                j = j2 | j3;
                this.f6095 = (i4 + i) - i3;
                return j;
            case 5:
                j2 = ((long) (((bArr[2 + i4] & 255) << 16) | ((bArr[1 + i4] & 255) << 8) | (bArr[i4] & 255))) | ((((long) bArr[i4 + 3]) & 255) << 24);
                j3 = ((long) bArr[i4 + 4]) << 32;
                j = j2 | j3;
                this.f6095 = (i4 + i) - i3;
                return j;
            case 6:
                j2 = ((long) (((bArr[2 + i4] & 255) << 16) | ((bArr[1 + i4] & 255) << 8) | (bArr[i4] & 255))) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((255 & ((long) bArr[i4 + 4])) << 32);
                j3 = ((long) bArr[i4 + 5]) << 40;
                j = j2 | j3;
                this.f6095 = (i4 + i) - i3;
                return j;
            case 7:
                j2 = ((long) (((bArr[2 + i4] & 255) << 16) | ((bArr[1 + i4] & 255) << 8) | (bArr[i4] & 255))) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40);
                j3 = ((long) bArr[i4 + 6]) << 48;
                j = j2 | j3;
                this.f6095 = (i4 + i) - i3;
                return j;
            case 8:
                j2 = ((long) (((bArr[2 + i4] & 255) << 16) | ((bArr[1 + i4] & 255) << 8) | (bArr[i4] & 255))) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40) | ((((long) bArr[i4 + 6]) & 255) << 48);
                j3 = ((long) bArr[i4 + 7]) << 56;
                j = j2 | j3;
                this.f6095 = (i4 + i) - i3;
                return j;
            default:
                throw new C2332("Invalid size %d for sized long at offset 0x%x", Integer.valueOf(i), Integer.valueOf(this.f6095));
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public int m5699(int i) {
        int i2;
        int i3;
        byte b;
        T t = this.f6094;
        int i4 = t.f6093;
        int i5 = this.f6095 + i4;
        byte[] bArr = t.f6092;
        if (i != 1) {
            if (i == 2) {
                i3 = (bArr[i5] & 255) << 16;
                b = bArr[1 + i5];
            } else if (i == 3) {
                i3 = ((bArr[i5] & 255) << 8) | ((bArr[1 + i5] & 255) << 16);
                b = bArr[2 + i5];
            } else {
                if (i != 4) {
                    throw new C2332("Invalid size %d for sized, right extended int at offset 0x%x", Integer.valueOf(i), Integer.valueOf(this.f6095));
                }
                i2 = (bArr[3 + i5] << DerValue.tag_GeneralizedTime) | ((bArr[2 + i5] & 255) << 16) | ((bArr[1 + i5] & 255) << 8) | (bArr[i5] & 255);
            }
            i2 = i3 | (b << DerValue.tag_GeneralizedTime);
        } else {
            i2 = bArr[i5] << DerValue.tag_GeneralizedTime;
        }
        this.f6095 = (i5 + i) - i4;
        return i2;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public long m5700(int i) {
        long j;
        char c;
        long j2;
        long j3;
        long j4;
        byte b;
        long j5;
        byte b2;
        T t = this.f6094;
        int i2 = t.f6093;
        int i3 = this.f6095 + i2;
        byte[] bArr = t.f6092;
        switch (i) {
            case 1:
                j = ((long) bArr[i3]) << 56;
                this.f6095 = (i3 + i) - i2;
                return j;
            case 2:
                c = '8';
                j2 = (((long) bArr[i3]) & 255) << 48;
                j3 = bArr[1 + i3];
                j = (j3 << c) | j2;
                this.f6095 = (i3 + i) - i2;
                return j;
            case 3:
                j2 = ((((long) bArr[i3]) & 255) << 40) | ((((long) bArr[1 + i3]) & 255) << 48);
                j3 = bArr[2 + i3];
                c = '8';
                j = (j3 << c) | j2;
                this.f6095 = (i3 + i) - i2;
                return j;
            case 4:
                j4 = ((((long) bArr[2 + i3]) & 255) << 48) | ((((long) bArr[i3]) & 255) << 32) | ((((long) bArr[1 + i3]) & 255) << 40);
                b = bArr[i3 + 3];
                j5 = ((long) b) << 56;
                j = j4 | j5;
                this.f6095 = (i3 + i) - i2;
                return j;
            case 5:
                j4 = ((((long) bArr[2 + i3]) & 255) << 40) | ((((long) bArr[1 + i3]) & 255) << 32) | ((((long) bArr[i3]) & 255) << 24) | ((((long) bArr[i3 + 3]) & 255) << 48);
                b = bArr[i3 + 4];
                j5 = ((long) b) << 56;
                j = j4 | j5;
                this.f6095 = (i3 + i) - i2;
                return j;
            case 6:
                j4 = ((((long) bArr[2 + i3]) & 255) << 32) | ((((long) bArr[1 + i3]) & 255) << 24) | ((long) ((bArr[i3] & 255) << 16)) | ((((long) bArr[i3 + 3]) & 255) << 40) | ((((long) bArr[i3 + 4]) & 255) << 48);
                b = bArr[i3 + 5];
                j5 = ((long) b) << 56;
                j = j4 | j5;
                this.f6095 = (i3 + i) - i2;
                return j;
            case 7:
                j4 = ((((long) bArr[2 + i3]) & 255) << 24) | ((long) (((bArr[1 + i3] & 255) << 16) | ((bArr[i3] & 255) << 8))) | ((((long) bArr[i3 + 3]) & 255) << 32) | ((((long) bArr[i3 + 4]) & 255) << 40) | ((((long) bArr[i3 + 5]) & 255) << 48);
                b2 = bArr[i3 + 6];
                j5 = ((long) b2) << 56;
                j = j4 | j5;
                this.f6095 = (i3 + i) - i2;
                return j;
            case 8:
                j4 = ((long) (((bArr[2 + i3] & 255) << 16) | ((bArr[1 + i3] & 255) << 8) | (bArr[i3] & 255))) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
                b2 = bArr[i3 + 7];
                j5 = ((long) b2) << 56;
                j = j4 | j5;
                this.f6095 = (i3 + i) - i2;
                return j;
            default:
                throw new C2332("Invalid size %d for sized, right extended long at offset 0x%x", Integer.valueOf(i), Integer.valueOf(this.f6095));
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public int m5701(int i) {
        int i2 = 0;
        T t = this.f6094;
        int i3 = t.f6093;
        int i4 = this.f6095 + i3;
        byte[] bArr = t.f6092;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new C2332("Invalid size %d for sized uint at offset 0x%x", Integer.valueOf(i), Integer.valueOf(this.f6095));
                    }
                    byte b = bArr[3 + i4];
                    if (b < 0) {
                        throw new C2332("Encountered valid sized uint that is out of range at offset 0x%x", Integer.valueOf(this.f6095));
                    }
                    i2 = b << DerValue.tag_GeneralizedTime;
                }
                i2 |= (bArr[2 + i4] & 255) << 16;
            }
            i2 |= (bArr[1 + i4] & 255) << 8;
        }
        int i5 = (bArr[i4] & 255) | i2;
        this.f6095 = (i4 + i) - i3;
        return i5;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public int m5702() {
        int i;
        T t = this.f6094;
        int i2 = t.f6093;
        int i3 = this.f6095 + i2;
        byte[] bArr = t.f6092;
        int i4 = i3 + 1;
        byte b = bArr[i3];
        int i5 = b & 255;
        if (i5 <= 127) {
            i = (i5 << 25) >> 25;
        } else {
            int i6 = i3 + 2;
            byte b2 = bArr[i4];
            int i7 = b2 & 255;
            int i8 = ((b2 & 127) << 7) | (b & 127);
            if (i7 <= 127) {
                i = (i8 << 18) >> 18;
            } else {
                int i9 = i3 + 3;
                byte b3 = bArr[i6];
                int i10 = i8 | ((b3 & 127) << 14);
                if ((b3 & 255) <= 127) {
                    i = (i10 << 11) >> 11;
                    i4 = i9;
                } else {
                    i6 = i3 + 4;
                    byte b4 = bArr[i9];
                    int i11 = i10 | ((b4 & 127) << 21);
                    if ((b4 & 255) <= 127) {
                        i = (i11 << 4) >> 4;
                    } else {
                        int i12 = i3 + 5;
                        int i13 = bArr[i6] & 255;
                        if (i13 > 127) {
                            throw new C2332("Invalid sleb128 integer encountered at offset 0x%x", Integer.valueOf(this.f6095));
                        }
                        i = (i13 << 28) | i11;
                        i4 = i12;
                    }
                }
            }
            i4 = i6;
        }
        this.f6095 = i4 - i2;
        return i;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public int m5703() {
        return m5689(false);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public String m5704(int i) {
        int[] iArr = new int[1];
        T t = this.f6094;
        String strM6259 = C2338.m6259(t.f6092, t.f6093 + this.f6095, i, iArr);
        this.f6095 += iArr[0];
        return strM6259;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public int m5705() {
        int i = this.f6095;
        int iM5687 = this.f6094.m5687(i);
        this.f6095 = i + 1;
        return iM5687;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public void m5706(int i) {
        this.f6095 = i;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public void m5707() {
        this.f6095++;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c A[PHI: r5
  0x003c: PHI (r5v2 int) = (r5v1 int), (r5v4 int) binds: [B:5:0x0014, B:9:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m5708() {
        /*
            r6 = this;
            T extends ʻʿ.ʻ r0 = r6.f6094
            int r1 = r0.f6093
            int r2 = r6.f6095
            int r2 = r2 + r1
            byte[] r0 = r0.f6092
            r3 = 1
            int r4 = r2 + 1
            r5 = r0[r2]
            if (r5 >= 0) goto L3d
            int r5 = r2 + 2
            r4 = r0[r4]
            if (r4 >= 0) goto L3c
            int r4 = r2 + 3
            r5 = r0[r5]
            if (r5 >= 0) goto L3d
            int r5 = r2 + 4
            r4 = r0[r4]
            if (r4 >= 0) goto L3c
            int r4 = r2 + 5
            r0 = r0[r5]
            if (r0 < 0) goto L29
            goto L3d
        L29:
            ʼʻ.ˆ r0 = new ʼʻ.ˆ
            int r1 = r6.f6095
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[r3]
            r3 = 0
            r2[r3] = r1
            java.lang.String r1 = "Invalid uleb128 integer encountered at offset 0x%x"
            r0.<init>(r1, r2)
            throw r0
        L3c:
            r4 = r5
        L3d:
            int r4 = r4 - r1
            r6.f6095 = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p005.C1941.m5708():void");
    }
}
