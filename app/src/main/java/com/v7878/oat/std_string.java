package com.v7878.oat;

import com.android.apksig.internal.util.C0927;

/* JADX INFO: loaded from: classes.dex */
public final class std_string {
    private final long str;

    public std_string(long j) {
        this.str = j;
    }

    public byte[] data() {
        long wordN = is_short() ? this.str + 1 : AndroidUnsafe.getWordN(this.str + (((long) AndroidUnsafe.ADDRESS_SIZE) * 2));
        int iM3543 = C0927.m3543(length());
        byte[] bArr = new byte[iM3543];
        AndroidUnsafe.copyMemory(null, wordN, bArr, AndroidUnsafe.ARRAY_BYTE_BASE_OFFSET, iM3543);
        return bArr;
    }

    public boolean is_short() {
        return (AndroidUnsafe.getByteN(this.str) & 1) == 0;
    }

    public long length() {
        return is_short() ? AndroidUnsafe.getByteN(this.str) >> 1 : AndroidUnsafe.getWordN(this.str + ((long) AndroidUnsafe.ADDRESS_SIZE));
    }
}
