package p128;

import android.util.Base64;
import java.util.List;
import p055.C2825;

/* JADX INFO: renamed from: ᴵᴵ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C4238 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final String f11580;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final String f11581;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final String f11582;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final List<List<byte[]>> f11583;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final int f11584 = 0;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final String f11585;

    public C4238(String str, String str2, String str3, List<List<byte[]>> list) {
        this.f11580 = (String) C2825.m7553(str);
        this.f11581 = (String) C2825.m7553(str2);
        this.f11582 = (String) C2825.m7553(str3);
        this.f11583 = (List) C2825.m7553(list);
        this.f11585 = m9519(str, str2, str3);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private String m9519(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f11580 + ", mProviderPackage: " + this.f11581 + ", mQuery: " + this.f11582 + ", mCertificates:");
        for (int i = 0; i < this.f11583.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.f11583.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f11584);
        return sb.toString();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public List<List<byte[]>> m9520() {
        return this.f11583;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int m9521() {
        return this.f11584;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    String m9522() {
        return this.f11585;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public String m9523() {
        return this.f11580;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public String m9524() {
        return this.f11581;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public String m9525() {
        return this.f11582;
    }
}
