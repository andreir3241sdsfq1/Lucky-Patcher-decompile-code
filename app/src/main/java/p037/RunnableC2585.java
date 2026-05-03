package p037;

import java.io.InputStream;
import java.io.OutputStream;
import org.jf.dexlib2.Opcode;

/* JADX INFO: renamed from: ʼˎ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class RunnableC2585 implements Runnable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private InputStream f7059;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private OutputStream f7060;

    public RunnableC2585(InputStream inputStream, OutputStream outputStream) {
        this.f7059 = inputStream;
        this.f7060 = outputStream;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                try {
                    byte[] bArr = new byte[Opcode.JUMBO_OPCODE];
                    int i = 1;
                    while (i > -1) {
                        i = this.f7059.read(bArr, 0, Opcode.JUMBO_OPCODE);
                        if (i > -1) {
                            this.f7060.write(bArr, 0, i);
                        }
                    }
                    this.f7059.close();
                } catch (Throwable th) {
                    try {
                        this.f7059.close();
                    } catch (Exception unused) {
                    }
                    try {
                        this.f7060.close();
                    } catch (Exception unused2) {
                    }
                    throw th;
                }
            } catch (Exception e) {
                e.printStackTrace();
                this.f7059.close();
            }
        } catch (Exception unused3) {
        }
        try {
            this.f7060.close();
        } catch (Exception unused4) {
        }
    }
}
