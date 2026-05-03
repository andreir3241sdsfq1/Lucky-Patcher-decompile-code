package com.android.apksigner;

import java.nio.ByteBuffer;
import org.jf.dexlib2.analysis.RegisterType;

/* JADX INFO: loaded from: classes.dex */
class HexEncoding {
    private static final char[] HEX_DIGITS = "0123456789abcdef".toCharArray();

    private HexEncoding() {
    }

    public static String encode(byte[] bArr, int i, int i2) {
        StringBuilder sb = new StringBuilder(i2 * 2);
        for (int i3 = 0; i3 < i2; i3++) {
            byte b = bArr[i + i3];
            char[] cArr = HEX_DIGITS;
            sb.append(cArr[(b >>> 4) & 15]);
            sb.append(cArr[b & RegisterType.DOUBLE_HI]);
        }
        return sb.toString();
    }

    public static String encodeRemaining(ByteBuffer byteBuffer) {
        return encode(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
    }

    public static String encode(byte[] bArr) {
        return encode(bArr, 0, bArr.length);
    }
}
