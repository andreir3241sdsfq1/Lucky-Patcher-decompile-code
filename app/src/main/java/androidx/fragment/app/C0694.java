package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;
import org.jf.dexlib2.Opcode;

/* JADX INFO: renamed from: androidx.fragment.app.ⁱⁱ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C0694 extends Writer {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final String f2441;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private StringBuilder f2442 = new StringBuilder(Opcode.VOLATILE_FIELD_ACCESSOR);

    C0694(String str) {
        this.f2441 = str;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m2309() {
        if (this.f2442.length() > 0) {
            Log.d(this.f2441, this.f2442.toString());
            StringBuilder sb = this.f2442;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m2309();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m2309();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m2309();
            } else {
                this.f2442.append(c);
            }
        }
    }
}
