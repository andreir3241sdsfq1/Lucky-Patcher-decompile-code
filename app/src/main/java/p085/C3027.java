package p085;

/* JADX INFO: renamed from: ʾˈ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3027 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public String f9112;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public String f9113;

    public C3027(String str, String str2) {
        this.f9112 = str;
        this.f9113 = str2;
    }

    public String toString() {
        return this.f9112 + ";" + this.f9113;
    }

    public C3027(String str) {
        this.f9112 = "";
        this.f9113 = "";
        String[] strArrSplit = str.split(";");
        if (strArrSplit.length == 2) {
            this.f9112 = strArrSplit[0];
            this.f9113 = strArrSplit[1];
        }
    }
}
