package p031;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import java.util.zip.ZipException;
import net.lingala.zip4j.util.InternalZipConstants;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import p032.C2535;
import p032.InterfaceC2534;
import p033.C2541;
import p033.C2542;

/* JADX INFO: renamed from: ʼʿ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2528 extends FilterOutputStream {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private C2521 f6797;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private String f6798;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f6799;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f6800;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f6801;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final List<C2521> f6802;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final CRC32 f6803;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private long f6804;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private long f6805;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private long f6806;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private long f6807;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private long f6808;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private final Map<C2521, Long> f6809;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private String f6810;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private InterfaceC2534 f6811;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    protected Deflater f6812;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    protected byte[] f6813;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private RandomAccessFile f6814;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private boolean f6815;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private boolean f6816;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private C2529 f6817;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private boolean f6818;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public boolean f6819;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public long f6820;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private static final byte[] f6795 = {0, 0};

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private static final byte[] f6796 = {0, 0, 0, 0};

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    protected static final byte[] f6793 = C2527.m6725(InternalZipConstants.LOCSIG);

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    protected static final byte[] f6794 = C2527.m6725(134695760);

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    protected static final byte[] f6791 = C2527.m6725(InternalZipConstants.CENSIG);

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    protected static final byte[] f6792 = C2527.m6725(InternalZipConstants.ENDSIG);

    /* JADX INFO: renamed from: ʼʿ.ʿ$ʻ, reason: contains not printable characters */
    public static final class C2529 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public static final C2529 f6821 = new C2529("always");

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public static final C2529 f6822 = new C2529("never");

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public static final C2529 f6823 = new C2529("not encodeable");

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final String f6824;

        private C2529(String str) {
            this.f6824 = str;
        }

        public String toString() {
            return this.f6824;
        }
    }

    public C2528(OutputStream outputStream) {
        super(outputStream);
        this.f6798 = "";
        this.f6799 = -1;
        this.f6800 = false;
        this.f6801 = 8;
        this.f6802 = new LinkedList();
        this.f6803 = new CRC32();
        this.f6804 = 0L;
        this.f6805 = 0L;
        this.f6806 = 0L;
        this.f6807 = 0L;
        this.f6808 = 0L;
        this.f6809 = new HashMap();
        this.f6810 = null;
        this.f6811 = C2535.f6861;
        this.f6812 = new Deflater(this.f6799, true);
        this.f6813 = new byte[Opcode.JUMBO_OPCODE];
        this.f6814 = null;
        this.f6815 = true;
        this.f6816 = false;
        this.f6817 = C2529.f6822;
        this.f6819 = false;
        this.f6820 = 0L;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected static long m6729(int i) {
        return i < 0 ? ((long) i) + 4294967296L : i;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private void m6730() throws IOException {
        while (!this.f6812.needsInput()) {
            m6738();
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static void m6731(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4 = 0;
        while (i4 < i2) {
            bArr2[i3] = bArr[i + i4];
            i4++;
            i3++;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static void m6732(byte[] bArr, byte[] bArr2, int i) {
        m6731(bArr, 0, bArr.length, bArr2, i);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    protected static long m6733(long j) {
        if (new Date(j).getYear() + 1900 < 1980) {
            return 8448L;
        }
        return ((r2 - 80) << 25) | ((r0.getMonth() + 1) << 21) | (r0.getDate() << 16) | (r0.getHours() << 11) | (r0.getMinutes() << 5) | (r0.getSeconds() >> 1);
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private void m6734(byte[] bArr, int i, int i2, boolean z) throws IOException {
        int i3;
        int i4 = (this.f6815 || z) ? InternalZipConstants.UFT8_NAMES_FLAG : 0;
        if (i2 == 8 && this.f6814 == null) {
            i4 |= 8;
            i3 = 20;
        } else {
            i3 = 10;
        }
        C2530.m6755(i3, bArr, i);
        C2530.m6755(i4, bArr, i + 2);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m6739();
        RandomAccessFile randomAccessFile = this.f6814;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
        OutputStream outputStream = ((FilterOutputStream) this).out;
        if (outputStream != null) {
            outputStream.close();
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        OutputStream outputStream = ((FilterOutputStream) this).out;
        if (outputStream != null) {
            outputStream.flush();
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (this.f6797.getMethod() != 8) {
            m6750(bArr, i, i2);
            this.f6804 += (long) i2;
        } else if (i2 > 0 && !this.f6812.finished()) {
            if (i2 <= 8192) {
                this.f6812.setInput(bArr, i, i2);
                m6730();
            } else {
                int i3 = i2 / ItemType.CLASS_DATA_ITEM;
                for (int i4 = 0; i4 < i3; i4++) {
                    this.f6812.setInput(bArr, (i4 * ItemType.CLASS_DATA_ITEM) + i, ItemType.CLASS_DATA_ITEM);
                    m6730();
                }
                int i5 = i3 * ItemType.CLASS_DATA_ITEM;
                if (i5 < i2) {
                    this.f6812.setInput(bArr, i + i5, i2 - i5);
                    m6730();
                }
            }
        }
        this.f6803.update(bArr, i, i2);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m6735() throws IOException {
        if (this.f6797 == null) {
            return;
        }
        if (this.f6818) {
            this.f6803.reset();
        } else {
            long value = this.f6803.getValue();
            if (this.f6819) {
                value = this.f6820;
            }
            this.f6803.reset();
            if (this.f6797.getMethod() == 8) {
                this.f6812.finish();
                while (!this.f6812.finished()) {
                    m6738();
                }
                this.f6797.setSize(m6729(this.f6812.getTotalIn()));
                this.f6797.setCompressedSize(m6729(this.f6812.getTotalOut()));
                this.f6797.setCrc(value);
                this.f6812.reset();
                this.f6804 += this.f6797.getCompressedSize();
            } else if (this.f6814 != null) {
                long j = this.f6804 - this.f6805;
                this.f6797.setSize(j);
                this.f6797.setCompressedSize(j);
                this.f6797.setCrc(value);
            } else {
                if (this.f6797.getCrc() != value) {
                    throw new ZipException("bad CRC checksum for entry " + this.f6797.getName() + ": " + Long.toHexString(this.f6797.getCrc()) + " instead of " + Long.toHexString(value));
                }
                if (this.f6797.getSize() != this.f6804 - this.f6805) {
                    throw new ZipException("bad size for entry " + this.f6797.getName() + ": " + this.f6797.getSize() + " instead of " + (this.f6804 - this.f6805));
                }
            }
            RandomAccessFile randomAccessFile = this.f6814;
            if (randomAccessFile != null) {
                long filePointer = randomAccessFile.getFilePointer();
                this.f6814.seek(this.f6806);
                byte[] bArr = new byte[12];
                C2527.m6728(this.f6797.getCrc(), bArr, 0);
                C2527.m6728(this.f6797.getCompressedSize(), bArr, 4);
                C2527.m6728(this.f6797.getSize(), bArr, 8);
                m6749(bArr);
                this.f6814.seek(filePointer);
            }
        }
        this.f6819 = false;
        m6746(this.f6797);
        this.f6797 = null;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m6736(C2521 c2521, C2522 c2522) throws IOException {
        InputStream inputStreamM6717 = c2522.m6717(c2521);
        m6742(c2521);
        byte[] bArr = new byte[10240];
        while (true) {
            int i = inputStreamM6717.read(bArr);
            if (i <= 0) {
                m6735();
                return;
            }
            m6751(bArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m6737(C2521 c2521, C2522 c2522, long j, long j2) throws IOException {
        InputStream inputStreamM6717 = c2522.m6717(c2521);
        m6743(c2521, j, j2);
        byte[] bArr = new byte[10240];
        while (true) {
            int i = inputStreamM6717.read(bArr);
            if (i <= 0) {
                m6735();
                return;
            }
            m6751(bArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected final void m6738() throws IOException {
        Deflater deflater = this.f6812;
        byte[] bArr = this.f6813;
        int iDeflate = deflater.deflate(bArr, 0, bArr.length);
        if (iDeflate > 0) {
            m6750(this.f6813, 0, iDeflate);
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m6739() throws IOException {
        m6735();
        this.f6807 = this.f6804;
        Iterator<C2521> it = this.f6802.iterator();
        while (it.hasNext()) {
            m6745(it.next());
        }
        this.f6808 = this.f6804 - this.f6807;
        m6744();
        this.f6809.clear();
        this.f6802.clear();
        this.f6812.end();
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m6740(C2521 c2521) throws IOException {
        m6735();
        this.f6819 = true;
        this.f6820 = c2521.getCrc();
        this.f6797 = c2521;
        this.f6802.add(c2521);
        this.f6818 = false;
        if (this.f6797.getMethod() == -1) {
            this.f6797.setMethod(this.f6801);
        }
        if (this.f6797.getTime() == -1) {
            this.f6797.setTime(System.currentTimeMillis());
        }
        if (this.f6797.getMethod() == 0 && this.f6814 == null) {
            if (this.f6797.getSize() == -1) {
                throw new ZipException("uncompressed size is required for STORED method when not writing to a file");
            }
            if (this.f6797.getCrc() == -1) {
                throw new ZipException("crc checksum is required for STORED method when not writing to a file");
            }
            C2521 c25212 = this.f6797;
            c25212.setCompressedSize(c25212.getSize());
        }
        if (this.f6797.getMethod() == 8 && this.f6800) {
            this.f6812.setLevel(this.f6799);
            this.f6800 = false;
        }
        m6748(this.f6797);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m6741(C2521 c2521) throws IOException {
        m6735();
        this.f6797 = c2521;
        this.f6802.add(c2521);
        this.f6818 = false;
        if (this.f6797.getMethod() == -1) {
            this.f6797.setMethod(this.f6801);
        }
        if (this.f6797.getTime() == -1) {
            this.f6797.setTime(System.currentTimeMillis());
        }
        if (this.f6797.getMethod() == 0 && this.f6814 == null) {
            if (this.f6797.getSize() == -1) {
                throw new ZipException("uncompressed size is required for STORED method when not writing to a file");
            }
            if (this.f6797.getCrc() == -1) {
                throw new ZipException("crc checksum is required for STORED method when not writing to a file");
            }
            C2521 c25212 = this.f6797;
            c25212.setCompressedSize(c25212.getSize());
        }
        if (this.f6797.getMethod() == 8 && this.f6800) {
            this.f6812.setLevel(this.f6799);
            this.f6800 = false;
        }
        m6748(this.f6797);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m6742(C2521 c2521) throws IOException {
        m6735();
        this.f6797 = c2521;
        this.f6802.add(c2521);
        this.f6818 = true;
        if (this.f6797.getMethod() == 0 && this.f6814 == null) {
            if (this.f6797.getSize() == -1) {
                throw new ZipException("uncompressed size is required for STORED method when not writing to a file");
            }
            if (this.f6797.getCrc() == -1) {
                throw new ZipException("crc checksum is required for STORED method when not writing to a file");
            }
            C2521 c25212 = this.f6797;
            c25212.setCompressedSize(c25212.getSize());
        }
        if (this.f6797.getMethod() == 8 && this.f6800) {
            this.f6812.setLevel(this.f6799);
            this.f6800 = false;
        }
        m6748(this.f6797);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m6743(C2521 c2521, long j, long j2) throws IOException {
        m6735();
        this.f6797 = c2521;
        this.f6802.add(c2521);
        this.f6818 = true;
        if (this.f6797.getMethod() == 0 && this.f6814 == null) {
            if (this.f6797.getSize() == -1) {
                throw new ZipException("uncompressed size is required for STORED method when not writing to a file");
            }
            if (this.f6797.getCrc() == -1) {
                throw new ZipException("crc checksum is required for STORED method when not writing to a file");
            }
            C2521 c25212 = this.f6797;
            c25212.setCompressedSize(c25212.getSize());
        }
        if (this.f6797.getMethod() == 8 && this.f6800) {
            this.f6812.setLevel(this.f6799);
            this.f6800 = false;
        }
        this.f6797.setCrc(j);
        this.f6797.setTime(j2);
        m6748(this.f6797);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    protected void m6744() throws IOException {
        ByteBuffer byteBufferMo6772 = this.f6811.mo6772(this.f6798);
        byte[] bArr = new byte[byteBufferMo6772.limit() + 22];
        m6732(f6792, bArr, 0);
        C2530.m6755(this.f6802.size(), bArr, 8);
        C2530.m6755(this.f6802.size(), bArr, 10);
        C2527.m6728(this.f6808, bArr, 12);
        C2527.m6728(this.f6807, bArr, 16);
        C2530.m6755(byteBufferMo6772.limit(), bArr, 20);
        m6731(byteBufferMo6772.array(), byteBufferMo6772.arrayOffset(), byteBufferMo6772.limit(), bArr, 22);
        m6749(bArr);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    protected void m6745(C2521 c2521) throws IOException {
        int method = c2521.getMethod();
        boolean zMo6771 = this.f6811.mo6771(c2521.getName());
        InterfaceC2534 interfaceC2534 = (zMo6771 || !this.f6816) ? this.f6811 : C2535.f6861;
        ByteBuffer byteBufferMo6772 = interfaceC2534.mo6772(c2521.getName());
        byte[] bArrM6692 = c2521.m6692();
        String comment = c2521.getComment();
        if (comment == null) {
            comment = "";
        }
        ByteBuffer byteBufferMo67722 = interfaceC2534.mo6772(comment);
        byte[] bArr = new byte[byteBufferMo6772.limit() + 46 + bArrM6692.length + byteBufferMo67722.limit()];
        boolean z = false;
        m6732(f6791, bArr, 0);
        this.f6804 += 4;
        C2530.m6755((c2521.m6698() << 8) | 20, bArr, 4);
        this.f6804 += 2;
        if (!zMo6771 && this.f6816) {
            z = true;
        }
        m6734(bArr, 6, method, z);
        this.f6804 += 4;
        C2530.m6755(method, bArr, 10);
        this.f6804 += 2;
        C2527.m6728(m6733(c2521.getTime()), bArr, 12);
        this.f6804 += 4;
        C2527.m6728(c2521.getCrc(), bArr, 16);
        C2527.m6728(c2521.getCompressedSize(), bArr, 20);
        C2527.m6728(c2521.getSize(), bArr, 24);
        this.f6804 += 12;
        C2530.m6755(byteBufferMo6772.limit(), bArr, 28);
        this.f6804 += 2;
        C2530.m6755(bArrM6692.length, bArr, 30);
        this.f6804 += 2;
        C2530.m6755(byteBufferMo67722.limit(), bArr, 32);
        this.f6804 += 4;
        C2530.m6755(c2521.m6696(), bArr, 36);
        this.f6804 += 2;
        C2527.m6728(c2521.m6693(), bArr, 38);
        this.f6804 += 4;
        C2527.m6728(this.f6809.get(c2521).longValue(), bArr, 42);
        this.f6804 += 4;
        m6731(byteBufferMo6772.array(), byteBufferMo6772.arrayOffset(), byteBufferMo6772.limit(), bArr, 46);
        this.f6804 += (long) byteBufferMo6772.limit();
        m6732(bArrM6692, bArr, byteBufferMo6772.limit() + 46);
        this.f6804 += (long) bArrM6692.length;
        m6731(byteBufferMo67722.array(), byteBufferMo67722.arrayOffset(), byteBufferMo67722.limit(), bArr, byteBufferMo6772.limit() + 46 + bArrM6692.length);
        this.f6804 += (long) byteBufferMo67722.limit();
        m6749(bArr);
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    protected void m6746(C2521 c2521) throws IOException {
        if (c2521.getMethod() == 8 && this.f6814 == null) {
            byte[] bArr = new byte[16];
            m6732(f6794, bArr, 0);
            C2527.m6728(this.f6797.getCrc(), bArr, 4);
            C2527.m6728(this.f6797.getCompressedSize(), bArr, 8);
            C2527.m6728(this.f6797.getSize(), bArr, 12);
            m6749(bArr);
            this.f6804 += 16;
        }
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public void m6747(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[10240];
        while (true) {
            int i = inputStream.read(bArr);
            if (i <= 0) {
                inputStream.close();
                return;
            }
            write(bArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    protected void m6748(C2521 c2521) throws IOException {
        boolean zMo6771 = this.f6811.mo6771(c2521.getName());
        InterfaceC2534 interfaceC2534 = (zMo6771 || !this.f6816) ? this.f6811 : C2535.f6861;
        ByteBuffer byteBufferMo6772 = interfaceC2534.mo6772(c2521.getName());
        C2529 c2529 = this.f6817;
        if (c2529 != C2529.f6822) {
            C2529 c25292 = C2529.f6821;
            if (c2529 == c25292 || !zMo6771) {
                c2521.m6691(new C2542(c2521.getName(), byteBufferMo6772.array(), byteBufferMo6772.arrayOffset(), byteBufferMo6772.limit()));
            }
            String comment = c2521.getComment();
            if (comment != null && !"".equals(comment)) {
                boolean zMo67712 = this.f6811.mo6771(comment);
                if (this.f6817 == c25292 || !zMo67712) {
                    ByteBuffer byteBufferMo67722 = interfaceC2534.mo6772(comment);
                    c2521.m6691(new C2541(comment, byteBufferMo67722.array(), byteBufferMo67722.arrayOffset(), byteBufferMo67722.limit()));
                }
            }
        }
        this.f6809.put(c2521, Long.valueOf(this.f6804));
        byte[] bArr = new byte[byteBufferMo6772.limit() + 30];
        boolean z = false;
        m6732(f6793, bArr, 0);
        this.f6804 += 4;
        int method = c2521.getMethod();
        if (!zMo6771 && this.f6816) {
            z = true;
        }
        m6734(bArr, 4, method, z);
        this.f6804 += 4;
        C2530.m6755(method, bArr, 8);
        this.f6804 += 2;
        C2527.m6728(m6733(c2521.getTime()), bArr, 10);
        long j = this.f6804 + 4;
        this.f6804 = j;
        this.f6806 = j;
        if (this.f6818) {
            C2527.m6728(c2521.getCrc(), bArr, 14);
            C2527.m6728(c2521.getCompressedSize(), bArr, 18);
            C2527.m6728(c2521.getSize(), bArr, 22);
        } else if (method != 8 && this.f6814 == null) {
            C2527.m6728(c2521.getCrc(), bArr, 14);
            C2527.m6728(c2521.getSize(), bArr, 18);
            C2527.m6728(c2521.getSize(), bArr, 22);
        }
        this.f6804 += 12;
        C2530.m6755(byteBufferMo6772.limit(), bArr, 26);
        this.f6804 += 2;
        byte[] bArrM6697 = c2521.m6697();
        if (c2521.getMethod() == 0 && (((this.f6804 + 2) + ((long) byteBufferMo6772.limit())) + ((long) bArrM6697.length)) % 4 != 0) {
            bArrM6697 = new byte[4 - ((int) (((this.f6804 + 2) + ((long) byteBufferMo6772.limit())) % 4))];
        }
        C2530.m6755(bArrM6697.length, bArr, 28);
        this.f6804 += 2;
        m6731(byteBufferMo6772.array(), byteBufferMo6772.arrayOffset(), byteBufferMo6772.limit(), bArr, 30);
        this.f6804 += (long) byteBufferMo6772.limit();
        m6749(bArr);
        if (bArrM6697.length > 0) {
            m6749(bArrM6697);
            this.f6804 += (long) bArrM6697.length;
        }
        this.f6805 = this.f6804;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    protected final void m6749(byte[] bArr) throws IOException {
        m6750(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    protected final void m6750(byte[] bArr, int i, int i2) throws IOException {
        RandomAccessFile randomAccessFile = this.f6814;
        if (randomAccessFile != null) {
            randomAccessFile.write(bArr, i, i2);
        } else {
            ((FilterOutputStream) this).out.write(bArr, i, i2);
        }
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public void m6751(byte[] bArr, int i, int i2) throws IOException {
        m6750(bArr, i, i2);
        this.f6804 += (long) i2;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) (i & 255)}, 0, 1);
    }

    public C2528(File file) throws IOException {
        super(null);
        this.f6798 = "";
        this.f6799 = -1;
        this.f6800 = false;
        this.f6801 = 8;
        this.f6802 = new LinkedList();
        this.f6803 = new CRC32();
        this.f6804 = 0L;
        this.f6805 = 0L;
        this.f6806 = 0L;
        this.f6807 = 0L;
        this.f6808 = 0L;
        this.f6809 = new HashMap();
        this.f6810 = null;
        this.f6811 = C2535.f6861;
        this.f6812 = new Deflater(this.f6799, true);
        this.f6813 = new byte[Opcode.JUMBO_OPCODE];
        this.f6814 = null;
        this.f6815 = true;
        this.f6816 = false;
        this.f6817 = C2529.f6822;
        this.f6819 = false;
        this.f6820 = 0L;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, InternalZipConstants.WRITE_MODE);
            this.f6814 = randomAccessFile;
            randomAccessFile.setLength(0L);
        } catch (IOException unused) {
            RandomAccessFile randomAccessFile2 = this.f6814;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (IOException unused2) {
                }
                this.f6814 = null;
            }
            ((FilterOutputStream) this).out = new FileOutputStream(file);
        }
    }
}
