package p080;

import java.io.IOException;
import java.nio.charset.Charset;
import p077.C2938;

/* JADX INFO: renamed from: ʾʼ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2969 {

    /* JADX INFO: renamed from: ʾʼ.ʻ$ʻ, reason: contains not printable characters */
    class C2970 extends AbstractC2973 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final Charset f9034;

        C2970(Charset charset) {
            this.f9034 = (Charset) C2938.m7895(charset);
        }

        public String toString() {
            return AbstractC2969.this.toString() + ".asCharSource(" + this.f9034 + ")";
        }

        @Override // p080.AbstractC2973
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public String mo7949() throws IOException {
            return new String(AbstractC2969.this.mo7948(), this.f9034);
        }
    }

    protected AbstractC2969() {
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public AbstractC2973 m7947(Charset charset) {
        return new C2970(charset);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public abstract byte[] mo7948() throws IOException;
}
