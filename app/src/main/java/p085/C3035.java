package p085;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: ʾˈ.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3035 extends OutputStream {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private String f9151;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private ByteArrayOutputStream f9150 = new ByteArrayOutputStream();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public String f9152 = "";

    public C3035(String str) {
        this.f9151 = str;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        if (i != 10) {
            this.f9150.write(i);
            return;
        }
        this.f9152 += new String(this.f9150.toByteArray()) + "\n";
        this.f9150 = new ByteArrayOutputStream();
    }
}
