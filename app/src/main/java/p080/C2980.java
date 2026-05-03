package p080;

import com.google.common.collect.AbstractC1389;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import p077.C2938;
import p079.InterfaceC2968;

/* JADX INFO: renamed from: ʾʼ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2980 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final AbstractC1389<File> f9045 = new C2981();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final InterfaceC2968<File> f9046 = new C2982();

    /* JADX INFO: renamed from: ʾʼ.ˈ$ʻ, reason: contains not printable characters */
    static class C2981 extends AbstractC1389<File> {
        C2981() {
        }

        public String toString() {
            return "Files.fileTreeTraverser()";
        }
    }

    /* JADX INFO: renamed from: ʾʼ.ˈ$ʼ, reason: contains not printable characters */
    static class C2982 implements InterfaceC2968<File> {
        C2982() {
        }
    }

    /* JADX INFO: renamed from: ʾʼ.ˈ$ʽ, reason: contains not printable characters */
    private static final class C2983 extends AbstractC2969 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final File f9047;

        /* synthetic */ C2983(File file, C2979 c2979) {
            this(file);
        }

        public String toString() {
            return "Files.asByteSource(" + this.f9047 + ")";
        }

        @Override // p080.AbstractC2969
        /* JADX INFO: renamed from: ʼ */
        public byte[] mo7948() throws Throwable {
            try {
                FileInputStream fileInputStream = (FileInputStream) C2975.m7962().m7963(m7972());
                return C2971.m7960(fileInputStream, fileInputStream.getChannel().size());
            } finally {
            }
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public FileInputStream m7972() throws IOException {
            return new FileInputStream(this.f9047);
        }

        private C2983(File file) {
            this.f9047 = (File) C2938.m7895(file);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static AbstractC2969 m7968(File file) {
        return new C2983(file, null);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static AbstractC2973 m7969(File file, Charset charset) {
        return m7968(file).m7947(charset);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static String m7970(String str) {
        C2938.m7895(str);
        String name = new File(str).getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf == -1 ? name : name.substring(0, iLastIndexOf);
    }

    @Deprecated
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static String m7971(File file, Charset charset) throws IOException {
        return m7969(file, charset).mo7949();
    }
}
