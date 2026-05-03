package p034;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: renamed from: ʼˉ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2553 implements Closeable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final C2547 f6935;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private Map<String, C2552> f6936;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean f6937;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f6938;

    public C2553(File file) throws IOException {
        this(new RandomAccessFile(file, InternalZipConstants.READ_MODE));
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private long m6859() throws IOException {
        return this.f6935.m6804();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private byte[] m6860(int i) throws IOException {
        byte[] bArr = new byte[i];
        this.f6935.m6807(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int m6861() throws IOException {
        int iM6805 = this.f6935.m6805();
        int iM68052 = this.f6935.m6805();
        int iM68053 = this.f6935.m6805();
        int iM68054 = this.f6935.m6805();
        if ((iM6805 | iM68052 | iM68053 | iM68054) >= 0) {
            return iM6805 | (iM68052 << 8) | (iM68053 << 16) | (iM68054 << 24);
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private long m6862() throws IOException {
        return ((long) m6861()) & InternalZipConstants.ZIP_64_LIMIT;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int m6863() throws IOException {
        int iM6805 = this.f6935.m6805();
        int iM68052 = this.f6935.m6805();
        if ((iM6805 | iM68052) >= 0) {
            return iM6805 | (iM68052 << 8);
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private void m6864(long j) throws IOException {
        this.f6935.m6809(j);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private void m6865(int i) throws IOException {
        if (i < 0) {
            throw new IOException("Skip " + i);
        }
        long jM6802 = this.f6935.m6802() + ((long) i);
        if (jM6802 > this.f6935.m6804()) {
            throw new EOFException();
        }
        this.f6935.m6809(jM6802);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private void m6866() throws IOException {
        long jM6859 = m6859();
        long jMax = Math.max(0L, jM6859 - 65557);
        for (long j = jM6859 - 22; j >= jMax; j--) {
            m6864(j);
            if (m6861() == 101010256) {
                m6864(j + 16);
                m6864(m6862());
                return;
            }
        }
        throw new IOException("Archive is not a ZIP archive");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m6867() throws IOException {
        ArrayList<C2552> arrayList = new ArrayList();
        m6866();
        while (m6861() == 33639248) {
            C2552 c2552 = new C2552();
            c2552.m6845((m6863() >> 8) & 15);
            m6863();
            c2552.m6850(m6863());
            c2552.m6827(m6863());
            c2552.m6837(C2555.m6884(m6862()));
            c2552.m6856(m6861());
            c2552.m6855(m6862());
            c2552.m6835(m6862());
            int iM6863 = m6863();
            int iM68632 = m6863();
            int iM68633 = m6863();
            m6863();
            c2552.m6829(m6863());
            c2552.m6858(m6861());
            c2552.m6825(m6862());
            c2552.m6831(m6860(iM6863));
            if (iM68632 > 0) {
                m6865(iM68632);
            }
            if (iM68633 > 0) {
                c2552.m6854(m6860(iM68633));
            }
            arrayList.add(c2552);
        }
        Charset charset = C2549.f6915;
        this.f6936.clear();
        for (C2552 c25522 : arrayList) {
            long jM6839 = c25522.m6839();
            m6864(26 + jM6839);
            int iM68634 = m6863();
            int iM68635 = m6863();
            m6865(iM68634);
            c25522.m6848(m6860(iM68635));
            c25522.m6857(jM6839 + 30 + ((long) iM68634) + ((long) iM68635));
            if (c25522.m6847()) {
                c25522.m6849(charset, false);
            } else {
                c25522.m6849(charset, true);
            }
            if (c25522.m6852() && this.f6937) {
                c25522.m6850(c25522.m6838() & (-2));
                int iM6841 = c25522.m6841();
                if (iM6841 != 8 && iM6841 != 0) {
                    c25522.m6827(c25522.m6844() != c25522.m6828() ? 8 : 0);
                }
            }
            this.f6936.put(c25522.m6842(), c25522);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f6938) {
            return;
        }
        this.f6935.m6800();
        this.f6936.clear();
        this.f6938 = true;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public ArrayList<C2552> m6868() {
        return new ArrayList<>(this.f6936.values());
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    InputStream m6869(C2552 c2552) {
        return new C2546(this.f6935, c2552.m6832(), c2552.m6828());
    }

    public C2553(RandomAccessFile randomAccessFile) throws IOException {
        this.f6936 = new LinkedHashMap();
        this.f6938 = false;
        this.f6935 = new C2547(randomAccessFile);
        this.f6937 = true;
        m6867();
    }
}
