package sun.misc;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import p100.C3945;

/* JADX INFO: loaded from: classes.dex */
public class IOUtils {
    public static byte[] readFully(InputStream inputStream, int i, boolean z) throws IOException {
        int length;
        int i2 = 0;
        byte[] bArrM8634 = new byte[0];
        if (i == -1) {
            i = Integer.MAX_VALUE;
        }
        while (i2 < i) {
            if (i2 >= bArrM8634.length) {
                length = Math.min(i - i2, bArrM8634.length + 1024);
                int i3 = i2 + length;
                if (bArrM8634.length < i3) {
                    bArrM8634 = C3945.m8634(bArrM8634, i3);
                }
            } else {
                length = bArrM8634.length - i2;
            }
            int i4 = inputStream.read(bArrM8634, i2, length);
            if (i4 < 0) {
                if (!z || i == Integer.MAX_VALUE) {
                    return bArrM8634.length != i2 ? C3945.m8634(bArrM8634, i2) : bArrM8634;
                }
                throw new EOFException("Detect premature EOF");
            }
            i2 += i4;
        }
        return bArrM8634;
    }
}
