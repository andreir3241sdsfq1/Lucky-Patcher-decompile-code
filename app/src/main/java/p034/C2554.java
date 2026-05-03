package p034;

import com.android.apksigner.ApkSignerTool;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: renamed from: ʼˉ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2554 implements Closeable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final C2547 f6939;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean f6941;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final ArrayList<C2548> f6940 = new ArrayList<>();

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final byte[] f6942 = new byte[4096];

    public C2554(File file) throws IOException {
        if (file.exists()) {
            file.delete();
        }
        this.f6939 = new C2547(new RandomAccessFile(file, InternalZipConstants.WRITE_MODE));
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private long m6870() throws IOException {
        return this.f6939.m6802();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m6871(byte[] bArr) throws IOException {
        if (bArr.length > 0) {
            this.f6939.m6811(bArr);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m6872(int i) throws IOException {
        this.f6939.m6810(i & 255);
        this.f6939.m6810((i >>> 8) & 255);
        this.f6939.m6810((i >>> 16) & 255);
        this.f6939.m6810((i >>> 24) & 255);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m6873(int i) throws IOException {
        this.f6939.m6810(i & 255);
        this.f6939.m6810((i >>> 8) & 255);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private void m6874(C2548 c2548, long j) {
        int i = new String(c2548.f6906, C2549.f6915).endsWith(".so") ? 4096 : 4;
        if (m6876(((long) c2548.f6907.length) + j, i)) {
            return;
        }
        if (m6877(c2548.f6907)) {
            c2548.f6907 = new byte[m6875(j, i)];
            return;
        }
        int iM6875 = m6875(j + ((long) c2548.f6907.length), i);
        byte[] bArr = c2548.f6907;
        c2548.f6907 = Arrays.copyOf(bArr, bArr.length + iM6875);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static int m6875(long j, int i) {
        long j2 = i;
        return ((int) (j2 - (j % j2))) % i;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static boolean m6876(long j, int i) {
        return j % ((long) i) == 0;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static boolean m6877(byte[] bArr) {
        for (byte b : bArr) {
            if (b != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m6878(C2552 c2552) throws IOException {
        C2548 c2548 = new C2548(c2552, C2549.f6915);
        if (c2552.m6852()) {
            c2548.f6900 |= 1;
        }
        if (c2548.f6914) {
            c2548.f6900 |= InternalZipConstants.UFT8_NAMES_FLAG;
        }
        c2548.f6901 = c2552.m6841();
        c2548.f6903 = c2552.m6830();
        c2548.f6904 = (int) c2552.m6828();
        c2548.f6905 = (int) c2552.m6844();
        c2548.f6912 = m6870();
        this.f6940.add(c2548);
        m6881(c2548);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m6879(long j, long j2) throws IOException {
        m6872(101010256);
        m6873(0);
        m6873(0);
        m6873(this.f6940.size());
        m6873(this.f6940.size());
        m6872((int) j);
        m6872((int) j2);
        m6873(0);
        m6871(new byte[0]);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private void m6880(C2548 c2548) throws IOException {
        m6872(33639248);
        m6873(c2548.f6898);
        m6873(c2548.f6899);
        m6873(c2548.f6900);
        m6873(c2548.f6901);
        m6872(c2548.f6902);
        m6872(c2548.f6903);
        m6872(c2548.f6904);
        m6872(c2548.f6905);
        m6873(c2548.f6906.length);
        m6873(c2548.f6907.length);
        m6873(c2548.f6908.length);
        m6873(c2548.f6909);
        m6873(c2548.f6910);
        m6872(c2548.f6911);
        m6872((int) c2548.f6912);
        m6871(c2548.f6906);
        m6871(c2548.f6907);
        m6871(c2548.f6908);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private void m6881(C2548 c2548) throws IOException {
        m6872(ApkSignerTool.ZIP_MAGIC);
        m6873(c2548.f6899);
        m6873(c2548.f6900);
        m6873(c2548.f6901);
        m6872(c2548.f6902);
        m6872(c2548.f6903);
        m6872(c2548.f6904);
        m6872(c2548.f6905);
        m6873(c2548.f6906.length);
        if (this.f6941 && c2548.f6901 == 0) {
            m6874(c2548, m6870() + 2 + ((long) c2548.f6906.length));
        }
        m6873(c2548.f6907.length);
        m6871(c2548.f6906);
        m6871(c2548.f6907);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f6939.m6803()) {
            return;
        }
        long jM6870 = m6870();
        Iterator<C2548> it = this.f6940.iterator();
        while (it.hasNext()) {
            m6880(it.next());
        }
        m6879(m6870() - jM6870, jM6870);
        this.f6939.m6800();
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m6882(C2552 c2552, C2553 c2553) throws IOException {
        m6878(c2552);
        InputStream inputStreamM6869 = c2553.m6869(c2552);
        byte[] bArr = this.f6942;
        while (true) {
            int i = inputStreamM6869.read(bArr);
            if (i == -1) {
                return;
            } else {
                this.f6939.m6812(bArr, 0, i);
            }
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m6883() {
        this.f6941 = true;
    }
}
