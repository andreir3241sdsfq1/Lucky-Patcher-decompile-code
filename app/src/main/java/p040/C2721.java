package p040;

import java.io.File;

/* JADX INFO: renamed from: ʼי.ᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2721 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public String f7510;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public String f7511;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public String f7512;

    public C2721(String str) {
        this.f7510 = "";
        this.f7511 = "";
        this.f7512 = str;
        this.f7510 = new File(str).getPath();
        this.f7511 = new File(str).getName();
    }

    public C2721(String str, String str2) {
        this.f7512 = str2;
        this.f7510 = str2;
        this.f7511 = str;
    }
}
