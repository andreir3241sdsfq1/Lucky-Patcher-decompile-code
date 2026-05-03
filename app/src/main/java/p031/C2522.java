package p031;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Calendar;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import java.util.zip.ZipException;
import net.lingala.zip4j.util.InternalZipConstants;
import p032.C2535;
import p032.InterfaceC2534;
import p033.AbstractC2536;
import p033.C2541;
import p033.C2542;

/* JADX INFO: renamed from: ʼʿ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2522 implements Closeable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Map<C2521, C2526> f6776;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Map<String, C2521> f6777;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final InterfaceC2534 f6778;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final RandomAccessFile f6779;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final boolean f6780;

    /* JADX INFO: renamed from: ʼʿ.ʽ$ʻ, reason: contains not printable characters */
    class C2523 extends InflaterInputStream {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Inflater f6781;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2523(InputStream inputStream, Inflater inflater, Inflater inflater2) {
            super(inputStream, inflater);
            this.f6781 = inflater2;
        }

        @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            this.f6781.end();
        }
    }

    /* JADX INFO: renamed from: ʼʿ.ʽ$ʽ, reason: contains not printable characters */
    private static final class C2525 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final byte[] f6787;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final byte[] f6788;

        /* synthetic */ C2525(byte[] bArr, byte[] bArr2, C2523 c2523) {
            this(bArr, bArr2);
        }

        private C2525(byte[] bArr, byte[] bArr2) {
            this.f6787 = bArr;
            this.f6788 = bArr2;
        }
    }

    public C2522(File file) throws IOException {
        this(file, null);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static long m6707(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, ((int) ((j >> 25) & 127)) + 1980);
        calendar.set(2, ((int) ((j >> 21) & 15)) - 1);
        calendar.set(5, ((int) (j >> 16)) & 31);
        calendar.set(11, ((int) (j >> 11)) & 31);
        calendar.set(12, ((int) (j >> 5)) & 63);
        calendar.set(13, ((int) (j << 1)) & 62);
        return calendar.getTime().getTime();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private String m6708(AbstractC2536 abstractC2536, byte[] bArr) {
        if (abstractC2536 != null) {
            CRC32 crc32 = new CRC32();
            crc32.update(bArr);
            if (crc32.getValue() == abstractC2536.m6775()) {
                try {
                    return C2535.f6861.mo6770(abstractC2536.m6776());
                } catch (IOException unused) {
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private Map<C2521, C2525> m6709() throws IOException {
        HashMap map = new HashMap();
        m6710();
        byte[] bArr = new byte[42];
        byte[] bArr2 = new byte[4];
        this.f6779.readFully(bArr2);
        long jM6726 = C2527.m6726(bArr2);
        long jM67262 = C2527.m6726(C2528.f6791);
        if (jM6726 != jM67262 && m6713()) {
            throw new IOException("central directory is empty, can't expand corrupt archive.");
        }
        while (jM6726 == jM67262) {
            this.f6779.readFully(bArr);
            C2521 c2521 = new C2521();
            c2521.m6705((C2530.m6754(bArr, 0) >> 8) & 15);
            boolean z = (C2530.m6754(bArr, 4) & InternalZipConstants.UFT8_NAMES_FLAG) != 0;
            InterfaceC2534 interfaceC2534 = z ? C2535.f6861 : this.f6778;
            c2521.setMethod(C2530.m6754(bArr, 6));
            c2521.setTime(m6707(C2527.m6727(bArr, 8)));
            c2521.setCrc(C2527.m6727(bArr, 12));
            c2521.setCompressedSize(C2527.m6727(bArr, 16));
            c2521.setSize(C2527.m6727(bArr, 20));
            int iM6754 = C2530.m6754(bArr, 24);
            int iM67542 = C2530.m6754(bArr, 26);
            int iM67543 = C2530.m6754(bArr, 28);
            c2521.m6703(C2530.m6754(bArr, 32));
            c2521.m6700(C2527.m6727(bArr, 34));
            byte[] bArr3 = new byte[iM6754];
            this.f6779.readFully(bArr3);
            c2521.m6704(interfaceC2534.mo6770(bArr3));
            C2526 c2526 = new C2526(null);
            c2526.f6789 = C2527.m6727(bArr, 38);
            this.f6776.put(c2521, c2526);
            this.f6777.put(c2521.getName(), c2521);
            byte[] bArr4 = new byte[iM67542];
            this.f6779.readFully(bArr4);
            c2521.m6699(bArr4);
            byte[] bArr5 = new byte[iM67543];
            this.f6779.readFully(bArr5);
            c2521.setComment(interfaceC2534.mo6770(bArr5));
            this.f6779.readFully(bArr2);
            long jM67263 = C2527.m6726(bArr2);
            if (!z && this.f6780) {
                map.put(c2521, new C2525(bArr3, bArr5, null));
            }
            jM6726 = jM67263;
        }
        return map;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m6710() throws IOException {
        long length = this.f6779.length() - 22;
        long jMax = Math.max(0L, this.f6779.length() - 65557);
        boolean z = false;
        if (length >= 0) {
            byte[] bArr = C2528.f6792;
            while (true) {
                if (length < jMax) {
                    break;
                }
                this.f6779.seek(length);
                int i = this.f6779.read();
                if (i == -1) {
                    break;
                }
                if (i == bArr[0] && this.f6779.read() == bArr[1] && this.f6779.read() == bArr[2] && this.f6779.read() == bArr[3]) {
                    z = true;
                    break;
                }
                length--;
            }
        }
        if (!z) {
            throw new ZipException("archive is not a ZIP archive");
        }
        this.f6779.seek(length + 16);
        byte[] bArr2 = new byte[4];
        this.f6779.readFully(bArr2);
        this.f6779.seek(C2527.m6726(bArr2));
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private void m6711(Map<C2521, C2525> map) throws IOException {
        Enumeration enumeration = Collections.enumeration(new HashSet(this.f6776.keySet()));
        while (enumeration.hasMoreElements()) {
            C2521 c2521 = (C2521) enumeration.nextElement();
            C2526 c2526 = this.f6776.get(c2521);
            long j = c2526.f6789;
            this.f6779.seek(26 + j);
            byte[] bArr = new byte[2];
            this.f6779.readFully(bArr);
            int iM6753 = C2530.m6753(bArr);
            this.f6779.readFully(bArr);
            int iM67532 = C2530.m6753(bArr);
            int i = iM6753;
            while (i > 0) {
                int iSkipBytes = this.f6779.skipBytes(i);
                if (iSkipBytes <= 0) {
                    throw new RuntimeException("failed to skip file name in local file header");
                }
                i -= iSkipBytes;
            }
            byte[] bArr2 = new byte[iM67532];
            this.f6779.readFully(bArr2);
            c2521.setExtra(bArr2);
            c2526.f6790 = j + 30 + ((long) iM6753) + ((long) iM67532);
            if (map.containsKey(c2521)) {
                this.f6776.remove(c2521);
                m6712(c2521, map.get(c2521));
                this.f6776.put(c2521, c2526);
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m6712(C2521 c2521, C2525 c2525) {
        String strM6708;
        C2542 c2542 = (C2542) c2521.m6694(C2542.f6878);
        String name = c2521.getName();
        String strM67082 = m6708(c2542, c2525.f6787);
        if (strM67082 != null && !name.equals(strM67082)) {
            c2521.m6704(strM67082);
            this.f6777.remove(name);
            this.f6777.put(strM67082, c2521);
        }
        if (c2525.f6788 == null || c2525.f6788.length <= 0 || (strM6708 = m6708((C2541) c2521.m6694(C2541.f6877), c2525.f6788)) == null) {
            return;
        }
        c2521.setComment(strM6708);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean m6713() throws IOException {
        this.f6779.seek(0L);
        byte[] bArr = new byte[4];
        this.f6779.readFully(bArr);
        for (int i = 0; i < 4; i++) {
            if (bArr[i] != C2528.f6793[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f6779.close();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Enumeration<C2521> m6714() {
        return Collections.enumeration(this.f6776.keySet());
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public C2521 m6715(String str) {
        return this.f6777.get(str);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public InputStream m6716(C2521 c2521) throws IOException {
        C2526 c2526 = this.f6776.get(c2521);
        if (c2526 == null) {
            return null;
        }
        C2524 c2524 = new C2524(c2526.f6790, c2521.getCompressedSize());
        int method = c2521.getMethod();
        if (method == 0) {
            return c2524;
        }
        if (method == 8) {
            c2524.m6718();
            Inflater inflater = new Inflater(true);
            return new C2523(c2524, inflater, inflater);
        }
        throw new ZipException("Found unsupported compression method " + c2521.getMethod());
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public InputStream m6717(C2521 c2521) throws IOException {
        C2526 c2526 = this.f6776.get(c2521);
        if (c2526 == null) {
            return null;
        }
        return new C2524(c2526.f6790, c2521.getCompressedSize());
    }

    public C2522(String str) throws IOException {
        this(new File(str), null);
    }

    /* JADX INFO: renamed from: ʼʿ.ʽ$ʾ, reason: contains not printable characters */
    private static final class C2526 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private long f6789;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private long f6790;

        private C2526() {
            this.f6789 = -1L;
            this.f6790 = -1L;
        }

        /* synthetic */ C2526(C2523 c2523) {
            this();
        }
    }

    public C2522(File file, String str) throws IOException {
        this(file, str, true);
    }

    public C2522(File file, String str, boolean z) throws IOException {
        this.f6776 = new HashMap(509);
        this.f6777 = new HashMap(509);
        this.f6778 = C2535.m6773(str);
        this.f6780 = z;
        this.f6779 = new RandomAccessFile(file, InternalZipConstants.READ_MODE);
        try {
            m6711(m6709());
        } catch (Throwable th) {
            try {
                this.f6779.close();
            } catch (IOException unused) {
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: ʼʿ.ʽ$ʼ, reason: contains not printable characters */
    private class C2524 extends InputStream {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private long f6783;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private long f6784;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private boolean f6785 = false;

        C2524(long j, long j2) {
            this.f6783 = j2;
            this.f6784 = j;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            int i;
            long j = this.f6783;
            this.f6783 = j - 1;
            if (j <= 0) {
                if (!this.f6785) {
                    return -1;
                }
                this.f6785 = false;
                return 0;
            }
            synchronized (C2522.this.f6779) {
                RandomAccessFile randomAccessFile = C2522.this.f6779;
                long j2 = this.f6784;
                this.f6784 = 1 + j2;
                randomAccessFile.seek(j2);
                i = C2522.this.f6779.read();
            }
            return i;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m6718() {
            this.f6785 = true;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3;
            long j = this.f6783;
            if (j <= 0) {
                if (!this.f6785) {
                    return -1;
                }
                this.f6785 = false;
                bArr[i] = 0;
                return 1;
            }
            if (i2 <= 0) {
                return 0;
            }
            if (i2 > j) {
                i2 = (int) j;
            }
            synchronized (C2522.this.f6779) {
                C2522.this.f6779.seek(this.f6784);
                i3 = C2522.this.f6779.read(bArr, i, i2);
            }
            if (i3 > 0) {
                long j2 = i3;
                this.f6784 += j2;
                this.f6783 -= j2;
            }
            return i3;
        }
    }
}
