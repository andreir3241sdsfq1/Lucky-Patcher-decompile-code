package p024;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import net.lingala.zip4j.util.InternalZipConstants;
import p027.C2337;

/* JADX INFO: renamed from: ʻﹶ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2314 implements InterfaceC2313 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final RandomAccessFile f6594;

    public C2314(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, InternalZipConstants.WRITE_MODE);
        this.f6594 = randomAccessFile;
        randomAccessFile.setLength(0L);
    }

    @Override // p024.InterfaceC2313
    public void close() throws IOException {
        this.f6594.close();
    }

    @Override // p024.InterfaceC2313
    public OutputStream outputAt(int i) {
        return new C2337(this.f6594, i);
    }
}
