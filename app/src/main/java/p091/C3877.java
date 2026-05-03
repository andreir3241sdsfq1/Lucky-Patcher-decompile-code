package p091;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.LinkedHashMap;
import java.util.Map;
import net.lingala.zip4j.util.InternalZipConstants;
import p088.C3868;
import p088.InterfaceC3867;

/* JADX INFO: renamed from: ʾˑ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3877 {

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    static InterfaceC3867 f10635;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public String f10636;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    RandomAccessFile f10637;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    long f10638;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    int f10639 = 0;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    Map<String, C3875> f10640 = new LinkedHashMap();

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    C3874 f10641;

    public C3877(String str) throws IOException {
        this.f10637 = null;
        this.f10636 = str;
        RandomAccessFile randomAccessFile = new RandomAccessFile(new File(this.f10636), InternalZipConstants.READ_MODE);
        this.f10637 = randomAccessFile;
        this.f10638 = randomAccessFile.length();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m8444() {
        try {
            this.f10637.seek(m8454(256));
            this.f10641 = C3874.m8424(this);
            boolean zMo8412 = m8445().mo8412();
            if (zMo8412) {
                m8445().mo8413(String.format("EOCD found in %d iterations", Integer.valueOf(this.f10639)));
                m8445().mo8413(String.format("Directory entries=%d, size=%d, offset=%d/0x%08x", Short.valueOf(this.f10641.f10602), Integer.valueOf(this.f10641.f10603), Integer.valueOf(this.f10641.f10604), Integer.valueOf(this.f10641.f10604)));
                C3878.m8457(m8445());
            }
            this.f10637.seek(this.f10641.f10604);
            for (int i = 0; i < this.f10641.f10602; i++) {
                C3875 c3875M8427 = C3875.m8427(this);
                this.f10640.put(c3875M8427.m8435(), c3875M8427);
                if (zMo8412) {
                    C3878.m8456(m8445(), c3875M8427);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static InterfaceC3867 m8445() {
        if (f10635 == null) {
            f10635 = C3868.m8416(C3877.class.getName());
        }
        return f10635;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static C3877 m8446(String str) throws IOException {
        C3877 c3877 = new C3877(str);
        c3877.m8444();
        return c3877;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8447() {
        RandomAccessFile randomAccessFile = this.f10637;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Map<String, C3875> m8448() {
        return this.f10640;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public long m8449() throws IOException {
        return this.f10637.getFilePointer();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public byte[] m8450(int i) throws IOException {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = this.f10637.readByte();
        }
        return bArr;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public int m8451() throws IOException {
        int unsignedByte = 0;
        for (int i = 0; i < 4; i++) {
            unsignedByte |= this.f10637.readUnsignedByte() << (i * 8);
        }
        return unsignedByte;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public short m8452() throws IOException {
        short unsignedByte = 0;
        for (int i = 0; i < 2; i++) {
            unsignedByte = (short) (unsignedByte | (this.f10637.readUnsignedByte() << (i * 8)));
        }
        return unsignedByte;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public String m8453(int i) throws IOException {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = this.f10637.readByte();
        }
        return new String(bArr);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public long m8454(int i) throws IOException {
        long j = i;
        long j2 = this.f10638;
        if (j > j2 || i > 65536) {
            throw new IllegalStateException("End of central directory not found in " + this.f10636);
        }
        int iMin = (int) Math.min(j2, j);
        byte[] bArr = new byte[iMin];
        long j3 = iMin;
        this.f10637.seek(this.f10638 - j3);
        this.f10637.readFully(bArr);
        for (int i2 = iMin - 22; i2 >= 0; i2--) {
            this.f10639++;
            if (bArr[i2] == 80 && bArr[i2 + 1] == 75 && bArr[i2 + 2] == 5 && bArr[i2 + 3] == 6) {
                return (this.f10638 - j3) + ((long) i2);
            }
        }
        return m8454(i * 2);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m8455(long j) throws IOException {
        this.f10637.seek(j);
    }
}
