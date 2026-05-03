package p034;

import java.nio.charset.Charset;
import java.util.zip.CRC32;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: renamed from: ʼˉ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2552 implements Cloneable {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f6920;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f6921;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private long f6922;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f6923;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private long f6924;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private long f6925;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private String f6926;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private String f6927;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private byte[] f6928;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private long f6931;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private long f6932;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private byte[] f6933;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private byte[] f6934;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f6919 = 0;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f6929 = 0;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int f6930 = 0;

    C2552() {
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private String m6823(C2550 c2550, byte[] bArr) {
        byte[] bArrM6815;
        int length;
        if (c2550 == null || bArr == null || (length = (bArrM6815 = c2550.m6815()).length) < 5 || c2550.m6817(0) != 1) {
            return null;
        }
        int iM6816 = c2550.m6816(1);
        CRC32 crc32 = new CRC32();
        crc32.update(bArr);
        if (iM6816 != ((int) crc32.getValue())) {
            return null;
        }
        return new String(bArrM6815, 5, length - 5, C2549.f6915);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2552 clone() {
        try {
            return (C2552) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    void m6825(long j) {
        this.f6931 = j;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public String m6826() {
        return this.f6927;
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public void m6827(int i) {
        this.f6921 = i;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public long m6828() {
        return this.f6924;
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public void m6829(int i) {
        this.f6929 = i;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public int m6830() {
        return this.f6923;
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    void m6831(byte[] bArr) {
        this.f6933 = bArr;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    long m6832() {
        return this.f6932;
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public void m6833(String str) {
        str.getClass();
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Name can not be empty");
        }
        if (m6843() == 0 && !str.contains(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
            str = str.replace('\\', '/');
        }
        this.f6926 = str;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public int m6834() {
        return this.f6930;
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public void m6835(long j) {
        this.f6925 = j;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public byte[] m6836() {
        return this.f6928;
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public void m6837(long j) {
        this.f6922 = j;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public int m6838() {
        return this.f6920;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    long m6839() {
        return this.f6931;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public int m6840() {
        return this.f6929;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public int m6841() {
        return this.f6921;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public String m6842() {
        return this.f6926;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public int m6843() {
        return this.f6919;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public long m6844() {
        return this.f6925;
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public void m6845(int i) {
        this.f6919 = i;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public long m6846() {
        return this.f6922;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    boolean m6847() {
        return (m6838() & InternalZipConstants.UFT8_NAMES_FLAG) != 0;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public void m6848(byte[] bArr) {
        this.f6928 = bArr;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    void m6849(Charset charset, boolean z) {
        byte[] bArr = this.f6928;
        if (bArr == null || bArr.length == 0) {
            z = false;
        }
        String strM6823 = z ? m6823(C2550.m6813(28789, bArr), this.f6933) : null;
        if (strM6823 == null) {
            strM6823 = new String(this.f6933, charset);
        }
        m6833(strM6823);
        this.f6933 = null;
        if (this.f6934 == null) {
            return;
        }
        String strM68232 = z ? m6823(C2550.m6813(25461, this.f6928), this.f6934) : null;
        if (strM68232 == null) {
            strM68232 = new String(this.f6934, charset);
        }
        m6853(strM68232);
        this.f6934 = null;
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public void m6850(int i) {
        this.f6920 = i;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public boolean m6851() {
        return m6842().endsWith(InternalZipConstants.ZIP_FILE_SEPARATOR);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public boolean m6852() {
        return (this.f6920 & 1) != 0;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public void m6853(String str) {
        this.f6927 = str;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    void m6854(byte[] bArr) {
        this.f6934 = bArr;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public void m6855(long j) {
        this.f6924 = j;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public void m6856(int i) {
        this.f6923 = i;
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    void m6857(long j) {
        this.f6932 = j;
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public void m6858(int i) {
        this.f6930 = i;
    }
}
