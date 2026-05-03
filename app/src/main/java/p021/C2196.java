package p021;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import p005.C1956;
import p007.C2023;
import p080.C2971;

/* JADX INFO: renamed from: ʻᵢ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2196 {

    /* JADX INFO: renamed from: ʻᵢ.ʻ$ʻ, reason: contains not printable characters */
    public static class C2197 extends RuntimeException {
        public C2197(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: ʻᵢ.ʻ$ʼ, reason: contains not printable characters */
    public static class C2198 extends RuntimeException {
        public C2198(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m5847(InputStream inputStream) throws IOException {
        if (!inputStream.markSupported()) {
            throw new IllegalArgumentException("InputStream must support mark");
        }
        inputStream.mark(44);
        byte[] bArr = new byte[44];
        try {
            try {
                C2971.m7954(inputStream, bArr);
                inputStream.reset();
                m5848(bArr, 0);
            } catch (EOFException unused) {
                throw new C1956.C1960("File is too short");
            }
        } catch (Throwable th) {
            inputStream.reset();
            throw th;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static void m5848(byte[] bArr, int i) {
        int iM5782 = C2023.m5782(bArr, i);
        if (iM5782 == -1) {
            StringBuilder sb = new StringBuilder("Not a valid dex magic value:");
            for (int i2 = 0; i2 < 8; i2++) {
                sb.append(String.format(" %02x", Byte.valueOf(bArr[i2])));
            }
            throw new C1956.C1960(sb.toString());
        }
        if (!C2023.m5784(iM5782)) {
            throw new C2198(String.format("Dex version %03d is not supported", Integer.valueOf(iM5782)));
        }
        int iM5779 = C2023.m5779(bArr, i);
        if (iM5779 == 2018915346) {
            throw new C2198("Big endian dex files are not supported");
        }
        if (iM5779 != 305419896) {
            throw new C2197(String.format("Invalid endian tag: 0x%x", Integer.valueOf(iM5779)));
        }
    }
}
