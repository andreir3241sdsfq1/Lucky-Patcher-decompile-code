package p085;

import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: ʾˈ.ٴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3067 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected final File f9205;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected final File f9206;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final String f9207;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final Set<String> f9208;

    public C3067(File file, File file2, String str, String str2) {
        this.f9205 = file;
        this.f9206 = file2;
        this.f9207 = str;
        this.f9208 = new HashSet(Arrays.asList(str2.split(",")));
    }

    public String toString() {
        return String.format("%s on %s type %s %s", this.f9205, this.f9206, this.f9207, this.f9208);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public File m8066() {
        return this.f9205;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public Set<String> m8067() {
        return this.f9208;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public File m8068() {
        return this.f9206;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public String m8069() {
        return this.f9207;
    }
}
