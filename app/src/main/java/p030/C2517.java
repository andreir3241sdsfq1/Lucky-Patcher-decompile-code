package p030;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import net.lingala.zip4j.util.InternalZipConstants;
import p029.C2516;
import p136.C4414;
import p136.C4415;

/* JADX INFO: renamed from: ʼʾ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2517 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public C2516 f6740;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C4414 f6741;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    byte[] f6742;

    private C2517(C4414 c4414) {
        this.f6741 = c4414;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m6652(int i, int i2) throws IOException {
        if (i != i2) {
            throw new IOException(String.format("Invalid chunk type: expected=0x%08x, got=0x%08x", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static C2517 m6653(InputStream inputStream) throws IOException {
        C2517 c2517 = new C2517(new C4414(inputStream));
        c2517.m6654();
        return c2517;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m6654() throws IOException {
        m6652(this.f6741.m9866(), 524291);
        this.f6741.m9866();
        this.f6740 = C2516.m6646(this.f6741);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[InternalZipConstants.UFT8_NAMES_FLAG];
        while (true) {
            int iM9863 = this.f6741.m9863(bArr, 0, InternalZipConstants.UFT8_NAMES_FLAG);
            if (iM9863 == -1) {
                this.f6742 = byteArrayOutputStream.toByteArray();
                this.f6741.m9861();
                byteArrayOutputStream.close();
                return;
            }
            byteArrayOutputStream.write(bArr, 0, iM9863);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public byte[] m6655() {
        return this.f6742;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m6656(byte[] bArr) {
        this.f6742 = bArr;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m6657(List<String> list, OutputStream outputStream) throws IOException {
        m6658(list, new C4415(outputStream));
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m6658(List<String> list, C4415 c4415) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C4415 c44152 = new C4415(byteArrayOutputStream);
        String[] strArr = new String[list.size()];
        list.toArray(strArr);
        this.f6740.m6651(strArr, c44152);
        c44152.m9875(this.f6742);
        c4415.m9876(524291);
        c4415.m9876(byteArrayOutputStream.size() + 8);
        c4415.m9875(byteArrayOutputStream.toByteArray());
        c44152.m9872();
    }
}
