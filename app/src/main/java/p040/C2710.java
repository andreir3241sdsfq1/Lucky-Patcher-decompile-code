package p040;

import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import p031.C2521;
import p031.C2522;
import p037.C2604;
import p085.C3069;

/* JADX INFO: renamed from: ʼי.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2710 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public String f7442;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public File f7443;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public long f7445;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public String f7447;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public String f7448;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public InputStream f7444 = null;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public boolean f7446 = false;

    public C2710(File file) {
        C2522 c2522;
        this.f7442 = "";
        this.f7445 = 0L;
        int i = 0;
        this.f7447 = "";
        this.f7448 = "";
        this.f7443 = file;
        this.f7442 = file.getName();
        this.f7447 = file.getName().replace(".txt", "").replace("%ALL%_", "").replace("_%ALL%", "");
        this.f7448 = C2604.m7050(file).trim();
        if (C3069.f9268) {
            this.f7445 = file.lastModified();
            return;
        }
        ArrayList arrayList = new ArrayList();
        File file2 = new File(C3069.f9236 + "/Download/CustomPatches.zip");
        while (file2.exists()) {
            i++;
            arrayList.add(file2);
            file2 = new File(C3069.f9236 + "/Download/CustomPatches" + i + ".zip");
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            C3069.m8102("k:" + size);
            try {
                c2522 = new C2522((File) arrayList.get(size));
                try {
                    C2521 c2521M6715 = c2522.m6715(this.f7442);
                    if (c2521M6715 != null) {
                        this.f7445 = c2521M6715.getLastModifiedTime().toMillis();
                    }
                    try {
                        c2522.close();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        if (c2522 != null) {
                            c2522.close();
                        }
                    } catch (Throwable th3) {
                        if (c2522 != null) {
                            try {
                                c2522.close();
                            } catch (Throwable th4) {
                                th4.printStackTrace();
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                c2522 = null;
            }
            if (this.f7445 != 0) {
                C3069.m8102("break");
                break;
            }
            size--;
        }
        if (this.f7445 == 0) {
            this.f7445 = file.lastModified();
        }
    }
}
