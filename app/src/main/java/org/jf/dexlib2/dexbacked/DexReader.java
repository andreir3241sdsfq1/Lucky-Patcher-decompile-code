package org.jf.dexlib2.dexbacked;

import org.jf.dexlib2.analysis.RegisterType;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.util.ExceptionWithContext;
import org.jf.util.Utf8Utils;
import sun.security.util.DerValue;

/* JADX INFO: loaded from: classes.dex */
public class DexReader<T extends DexBuffer> {
    public final T dexBuf;
    private int offset;

    public DexReader(T t, int i) {
        this.dexBuf = t;
        this.offset = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0060 A[PHI: r7
  0x0060: PHI (r7v3 int) = (r7v2 int), (r7v6 int) binds: [B:5:0x001c, B:9:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int peekUleb128Size(boolean r10) {
        /*
            r9 = this;
            r0 = 0
            T extends org.jf.dexlib2.dexbacked.DexBuffer r1 = r9.dexBuf
            int r2 = r1.baseOffset
            int r3 = r9.offset
            int r4 = r2 + r3
            byte[] r1 = r1.buf
            r5 = 1
            int r6 = r4 + 1
            r7 = r1[r4]
            r7 = r7 & 255(0xff, float:3.57E-43)
            r8 = 127(0x7f, float:1.78E-43)
            if (r7 <= r8) goto L61
            int r7 = r4 + 2
            r6 = r1[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            if (r6 <= r8) goto L60
            int r6 = r4 + 3
            r7 = r1[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            if (r7 <= r8) goto L61
            int r7 = r4 + 4
            r6 = r1[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            if (r6 <= r8) goto L60
            int r6 = r4 + 5
            r1 = r1[r7]
            if (r1 < 0) goto L4e
            r1 = r1 & 15
            r4 = 7
            if (r1 <= r4) goto L61
            if (r10 == 0) goto L3c
            goto L61
        L3c:
            org.jf.util.ExceptionWithContext r10 = new org.jf.util.ExceptionWithContext
            int r1 = r9.offset
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[r5]
            r2[r0] = r1
            java.lang.String r0 = "Encountered valid uleb128 that is out of range at offset 0x%x"
            r10.<init>(r0, r2)
            throw r10
        L4e:
            org.jf.util.ExceptionWithContext r10 = new org.jf.util.ExceptionWithContext
            int r1 = r9.offset
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[r5]
            r2[r0] = r1
            java.lang.String r0 = "Invalid uleb128 integer encountered at offset 0x%x"
            r10.<init>(r0, r2)
            throw r10
        L60:
            r6 = r7
        L61:
            int r2 = r2 + r3
            int r6 = r6 - r2
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jf.dexlib2.dexbacked.DexReader.peekUleb128Size(boolean):int");
    }

    private int readUleb128(boolean z) {
        T t = this.dexBuf;
        int i = t.baseOffset;
        int i2 = this.offset + i;
        byte[] bArr = t.buf;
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
                            throw new ExceptionWithContext("Invalid uleb128 integer encountered at offset 0x%x", Integer.valueOf(this.offset));
                        }
                        if ((b5 & RegisterType.DOUBLE_HI) > 7 && !z) {
                            throw new ExceptionWithContext("Encountered valid uleb128 that is out of range at offset 0x%x", Integer.valueOf(this.offset));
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
        this.offset = i3 - i;
        return i4;
    }

    public int getOffset() {
        return this.offset;
    }

    public void moveRelative(int i) {
        this.offset += i;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047 A[PHI: r6
  0x0047: PHI (r6v3 int) = (r6v2 int), (r6v6 int) binds: [B:5:0x001b, B:9:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int peekBigUleb128Size() {
        /*
            r8 = this;
            T extends org.jf.dexlib2.dexbacked.DexBuffer r0 = r8.dexBuf
            int r1 = r0.baseOffset
            int r2 = r8.offset
            int r3 = r1 + r2
            byte[] r0 = r0.buf
            r4 = 1
            int r5 = r3 + 1
            r6 = r0[r3]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r7 = 127(0x7f, float:1.78E-43)
            if (r6 <= r7) goto L48
            int r6 = r3 + 2
            r5 = r0[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            if (r5 <= r7) goto L47
            int r5 = r3 + 3
            r6 = r0[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            if (r6 <= r7) goto L48
            int r6 = r3 + 4
            r5 = r0[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            if (r5 <= r7) goto L47
            int r5 = r3 + 5
            r0 = r0[r6]
            if (r0 < 0) goto L34
            goto L48
        L34:
            org.jf.util.ExceptionWithContext r0 = new org.jf.util.ExceptionWithContext
            int r1 = r8.offset
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[r4]
            r3 = 0
            r2[r3] = r1
            java.lang.String r1 = "Invalid uleb128 integer encountered at offset 0x%x"
            r0.<init>(r1, r2)
            throw r0
        L47:
            r5 = r6
        L48:
            int r1 = r1 + r2
            int r5 = r5 - r1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jf.dexlib2.dexbacked.DexReader.peekBigUleb128Size():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0049 A[PHI: r6
  0x0049: PHI (r6v3 int) = (r6v2 int), (r6v6 int) binds: [B:5:0x001b, B:9:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int peekSleb128Size() {
        /*
            r8 = this;
            T extends org.jf.dexlib2.dexbacked.DexBuffer r0 = r8.dexBuf
            int r1 = r0.baseOffset
            int r2 = r8.offset
            int r3 = r1 + r2
            byte[] r0 = r0.buf
            r4 = 1
            int r5 = r3 + 1
            r6 = r0[r3]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r7 = 127(0x7f, float:1.78E-43)
            if (r6 <= r7) goto L4a
            int r6 = r3 + 2
            r5 = r0[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            if (r5 <= r7) goto L49
            int r5 = r3 + 3
            r6 = r0[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            if (r6 <= r7) goto L4a
            int r6 = r3 + 4
            r5 = r0[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            if (r5 <= r7) goto L49
            int r5 = r3 + 5
            r0 = r0[r6]
            r0 = r0 & 255(0xff, float:3.57E-43)
            if (r0 > r7) goto L36
            goto L4a
        L36:
            org.jf.util.ExceptionWithContext r0 = new org.jf.util.ExceptionWithContext
            int r1 = r8.offset
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[r4]
            r3 = 0
            r2[r3] = r1
            java.lang.String r1 = "Invalid sleb128 integer encountered at offset 0x%x"
            r0.<init>(r1, r2)
            throw r0
        L49:
            r5 = r6
        L4a:
            int r1 = r1 + r2
            int r5 = r5 - r1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jf.dexlib2.dexbacked.DexReader.peekSleb128Size():int");
    }

    public int peekSmallUleb128Size() {
        return peekUleb128Size(false);
    }

    public int peekStringLength(int i) {
        int[] iArr = new int[1];
        T t = this.dexBuf;
        Utf8Utils.utf8BytesWithUtf16LengthToString(t.buf, t.baseOffset + this.offset, i, iArr);
        return iArr[0];
    }

    public int peekUbyte() {
        return this.dexBuf.readUbyte(this.offset);
    }

    public int peekUshort() {
        return this.dexBuf.readUshort(this.offset);
    }

    public int readBigUleb128() {
        T t = this.dexBuf;
        int i = t.baseOffset;
        int i2 = this.offset + i;
        byte[] bArr = t.buf;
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
                            throw new ExceptionWithContext("Invalid uleb128 integer encountered at offset 0x%x", Integer.valueOf(this.offset));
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
        this.offset = i3 - i;
        return i4;
    }

    public int readByte() {
        int i = this.offset;
        int i2 = this.dexBuf.readByte(i);
        this.offset = i + 1;
        return i2;
    }

    public int readInt() {
        int i = this.offset;
        int i2 = this.dexBuf.readInt(i);
        this.offset = i + 4;
        return i2;
    }

    public int readLargeUleb128() {
        return readUleb128(true);
    }

    public long readLong() {
        int i = this.offset;
        long j = this.dexBuf.readLong(i);
        this.offset = i + 8;
        return j;
    }

    public int readOptionalUint() {
        int i = this.offset;
        int optionalUint = this.dexBuf.readOptionalUint(i);
        this.offset = i + 4;
        return optionalUint;
    }

    public int readShort() {
        int i = this.offset;
        int i2 = this.dexBuf.readShort(i);
        this.offset = i + 2;
        return i2;
    }

    public int readSizedInt(int i) {
        int i2;
        int i3;
        int i4;
        T t = this.dexBuf;
        int i5 = t.baseOffset;
        int i6 = this.offset + i5;
        byte[] bArr = t.buf;
        if (i != 1) {
            if (i == 2) {
                i3 = bArr[i6] & 255;
                i4 = bArr[1 + i6] << 8;
            } else if (i == 3) {
                i3 = (bArr[i6] & 255) | ((bArr[1 + i6] & 255) << 8);
                i4 = bArr[2 + i6] << RegisterType.UNINIT_REF;
            } else {
                if (i != 4) {
                    throw new ExceptionWithContext("Invalid size %d for sized int at offset 0x%x", Integer.valueOf(i), Integer.valueOf(this.offset));
                }
                i2 = (bArr[3 + i6] << DerValue.tag_GeneralizedTime) | ((bArr[2 + i6] & 255) << 16) | ((bArr[1 + i6] & 255) << 8) | (bArr[i6] & 255);
            }
            i2 = i3 | i4;
        } else {
            i2 = bArr[i6];
        }
        this.offset = (i6 + i) - i5;
        return i2;
    }

    public long readSizedLong(int i) {
        int i2;
        long j;
        long j2;
        long j3;
        T t = this.dexBuf;
        int i3 = t.baseOffset;
        int i4 = this.offset + i3;
        byte[] bArr = t.buf;
        switch (i) {
            case 1:
                i2 = bArr[i4];
                j = i2;
                this.offset = (i4 + i) - i3;
                return j;
            case 2:
                i2 = (bArr[i4] & 255) | (bArr[1 + i4] << 8);
                j = i2;
                this.offset = (i4 + i) - i3;
                return j;
            case 3:
                i2 = (bArr[2 + i4] << RegisterType.UNINIT_REF) | ((bArr[1 + i4] & 255) << 8) | (bArr[i4] & 255);
                j = i2;
                this.offset = (i4 + i) - i3;
                return j;
            case 4:
                j2 = ((bArr[2 + i4] & 255) << 16) | ((bArr[1 + i4] & 255) << 8) | (bArr[i4] & 255);
                j3 = ((long) bArr[i4 + 3]) << 24;
                j = j2 | j3;
                this.offset = (i4 + i) - i3;
                return j;
            case 5:
                j2 = ((long) (((bArr[2 + i4] & 255) << 16) | ((bArr[1 + i4] & 255) << 8) | (bArr[i4] & 255))) | ((((long) bArr[i4 + 3]) & 255) << 24);
                j3 = ((long) bArr[i4 + 4]) << 32;
                j = j2 | j3;
                this.offset = (i4 + i) - i3;
                return j;
            case 6:
                j2 = ((long) (((bArr[2 + i4] & 255) << 16) | ((bArr[1 + i4] & 255) << 8) | (bArr[i4] & 255))) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((255 & ((long) bArr[i4 + 4])) << 32);
                j3 = ((long) bArr[i4 + 5]) << 40;
                j = j2 | j3;
                this.offset = (i4 + i) - i3;
                return j;
            case 7:
                j2 = ((long) (((bArr[2 + i4] & 255) << 16) | ((bArr[1 + i4] & 255) << 8) | (bArr[i4] & 255))) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40);
                j3 = ((long) bArr[i4 + 6]) << 48;
                j = j2 | j3;
                this.offset = (i4 + i) - i3;
                return j;
            case 8:
                j2 = ((long) (((bArr[2 + i4] & 255) << 16) | ((bArr[1 + i4] & 255) << 8) | (bArr[i4] & 255))) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40) | ((((long) bArr[i4 + 6]) & 255) << 48);
                j3 = ((long) bArr[i4 + 7]) << 56;
                j = j2 | j3;
                this.offset = (i4 + i) - i3;
                return j;
            default:
                throw new ExceptionWithContext("Invalid size %d for sized long at offset 0x%x", Integer.valueOf(i), Integer.valueOf(this.offset));
        }
    }

    public int readSizedRightExtendedInt(int i) {
        int i2;
        int i3;
        byte b;
        T t = this.dexBuf;
        int i4 = t.baseOffset;
        int i5 = this.offset + i4;
        byte[] bArr = t.buf;
        if (i != 1) {
            if (i == 2) {
                i3 = (bArr[i5] & 255) << 16;
                b = bArr[1 + i5];
            } else if (i == 3) {
                i3 = ((bArr[i5] & 255) << 8) | ((bArr[1 + i5] & 255) << 16);
                b = bArr[2 + i5];
            } else {
                if (i != 4) {
                    throw new ExceptionWithContext("Invalid size %d for sized, right extended int at offset 0x%x", Integer.valueOf(i), Integer.valueOf(this.offset));
                }
                i2 = (bArr[3 + i5] << DerValue.tag_GeneralizedTime) | ((bArr[2 + i5] & 255) << 16) | ((bArr[1 + i5] & 255) << 8) | (bArr[i5] & 255);
            }
            i2 = i3 | (b << DerValue.tag_GeneralizedTime);
        } else {
            i2 = bArr[i5] << DerValue.tag_GeneralizedTime;
        }
        this.offset = (i5 + i) - i4;
        return i2;
    }

    public long readSizedRightExtendedLong(int i) {
        long j;
        char c;
        long j2;
        long j3;
        long j4;
        byte b;
        long j5;
        byte b2;
        T t = this.dexBuf;
        int i2 = t.baseOffset;
        int i3 = this.offset + i2;
        byte[] bArr = t.buf;
        switch (i) {
            case 1:
                j = ((long) bArr[i3]) << 56;
                this.offset = (i3 + i) - i2;
                return j;
            case 2:
                c = '8';
                j2 = (((long) bArr[i3]) & 255) << 48;
                j3 = bArr[1 + i3];
                j = (j3 << c) | j2;
                this.offset = (i3 + i) - i2;
                return j;
            case 3:
                j2 = ((((long) bArr[i3]) & 255) << 40) | ((((long) bArr[1 + i3]) & 255) << 48);
                j3 = bArr[2 + i3];
                c = '8';
                j = (j3 << c) | j2;
                this.offset = (i3 + i) - i2;
                return j;
            case 4:
                j4 = ((((long) bArr[2 + i3]) & 255) << 48) | ((((long) bArr[i3]) & 255) << 32) | ((((long) bArr[1 + i3]) & 255) << 40);
                b = bArr[i3 + 3];
                j5 = ((long) b) << 56;
                j = j4 | j5;
                this.offset = (i3 + i) - i2;
                return j;
            case 5:
                j4 = ((((long) bArr[2 + i3]) & 255) << 40) | ((((long) bArr[1 + i3]) & 255) << 32) | ((((long) bArr[i3]) & 255) << 24) | ((((long) bArr[i3 + 3]) & 255) << 48);
                b = bArr[i3 + 4];
                j5 = ((long) b) << 56;
                j = j4 | j5;
                this.offset = (i3 + i) - i2;
                return j;
            case 6:
                j4 = ((((long) bArr[2 + i3]) & 255) << 32) | ((((long) bArr[1 + i3]) & 255) << 24) | ((long) ((bArr[i3] & 255) << 16)) | ((((long) bArr[i3 + 3]) & 255) << 40) | ((((long) bArr[i3 + 4]) & 255) << 48);
                b = bArr[i3 + 5];
                j5 = ((long) b) << 56;
                j = j4 | j5;
                this.offset = (i3 + i) - i2;
                return j;
            case 7:
                j4 = ((((long) bArr[2 + i3]) & 255) << 24) | ((long) (((bArr[1 + i3] & 255) << 16) | ((bArr[i3] & 255) << 8))) | ((((long) bArr[i3 + 3]) & 255) << 32) | ((((long) bArr[i3 + 4]) & 255) << 40) | ((((long) bArr[i3 + 5]) & 255) << 48);
                b2 = bArr[i3 + 6];
                j5 = ((long) b2) << 56;
                j = j4 | j5;
                this.offset = (i3 + i) - i2;
                return j;
            case 8:
                j4 = ((long) (((bArr[2 + i3] & 255) << 16) | ((bArr[1 + i3] & 255) << 8) | (bArr[i3] & 255))) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
                b2 = bArr[i3 + 7];
                j5 = ((long) b2) << 56;
                j = j4 | j5;
                this.offset = (i3 + i) - i2;
                return j;
            default:
                throw new ExceptionWithContext("Invalid size %d for sized, right extended long at offset 0x%x", Integer.valueOf(i), Integer.valueOf(this.offset));
        }
    }

    public int readSizedSmallUint(int i) {
        int i2 = 0;
        T t = this.dexBuf;
        int i3 = t.baseOffset;
        int i4 = this.offset + i3;
        byte[] bArr = t.buf;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new ExceptionWithContext("Invalid size %d for sized uint at offset 0x%x", Integer.valueOf(i), Integer.valueOf(this.offset));
                    }
                    byte b = bArr[3 + i4];
                    if (b < 0) {
                        throw new ExceptionWithContext("Encountered valid sized uint that is out of range at offset 0x%x", Integer.valueOf(this.offset));
                    }
                    i2 = b << DerValue.tag_GeneralizedTime;
                }
                i2 |= (bArr[2 + i4] & 255) << 16;
            }
            i2 |= (bArr[1 + i4] & 255) << 8;
        }
        int i5 = (bArr[i4] & 255) | i2;
        this.offset = (i4 + i) - i3;
        return i5;
    }

    public int readSleb128() {
        int i;
        T t = this.dexBuf;
        int i2 = t.baseOffset;
        int i3 = this.offset + i2;
        byte[] bArr = t.buf;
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
                            throw new ExceptionWithContext("Invalid sleb128 integer encountered at offset 0x%x", Integer.valueOf(this.offset));
                        }
                        i = (i13 << 28) | i11;
                        i4 = i12;
                    }
                }
            }
            i4 = i6;
        }
        this.offset = i4 - i2;
        return i;
    }

    public int readSmallUint() {
        int i = this.offset;
        int smallUint = this.dexBuf.readSmallUint(i);
        this.offset = i + 4;
        return smallUint;
    }

    public int readSmallUleb128() {
        return readUleb128(false);
    }

    public String readString(int i) {
        int[] iArr = new int[1];
        T t = this.dexBuf;
        String strUtf8BytesWithUtf16LengthToString = Utf8Utils.utf8BytesWithUtf16LengthToString(t.buf, t.baseOffset + this.offset, i, iArr);
        this.offset += iArr[0];
        return strUtf8BytesWithUtf16LengthToString;
    }

    public int readUbyte() {
        int i = this.offset;
        int ubyte = this.dexBuf.readUbyte(i);
        this.offset = i + 1;
        return ubyte;
    }

    public int readUshort() {
        int i = this.offset;
        int ushort = this.dexBuf.readUshort(i);
        this.offset = i + 2;
        return ushort;
    }

    public void setOffset(int i) {
        this.offset = i;
    }

    public void skipByte() {
        this.offset++;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c A[PHI: r5
  0x003c: PHI (r5v2 int) = (r5v1 int), (r5v4 int) binds: [B:5:0x0014, B:9:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void skipUleb128() {
        /*
            r6 = this;
            T extends org.jf.dexlib2.dexbacked.DexBuffer r0 = r6.dexBuf
            int r1 = r0.baseOffset
            int r2 = r6.offset
            int r2 = r2 + r1
            byte[] r0 = r0.buf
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
            org.jf.util.ExceptionWithContext r0 = new org.jf.util.ExceptionWithContext
            int r1 = r6.offset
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
            r6.offset = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jf.dexlib2.dexbacked.DexReader.skipUleb128():void");
    }

    public int readByte(int i) {
        return this.dexBuf.readByte(i);
    }

    public int readInt(int i) {
        return this.dexBuf.readInt(i);
    }

    public long readLong(int i) {
        return this.dexBuf.readLong(i);
    }

    public int readShort(int i) {
        return this.dexBuf.readShort(i);
    }

    public int readSmallUint(int i) {
        return this.dexBuf.readSmallUint(i);
    }

    public int readUbyte(int i) {
        return this.dexBuf.readUbyte(i);
    }

    public int readUshort(int i) {
        return this.dexBuf.readUshort(i);
    }
}
