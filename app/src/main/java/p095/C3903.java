package p095;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: ʾᐧ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3903 extends C3902 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private long f10684;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private long f10685;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private C3908[] f10686;

    public C3903(C3902 c3902) {
        m8521(c3902.m8517());
        m8519(c3902.m8515());
        m8520(c3902.m8516());
    }

    @Override // p095.C3902
    public String toString() {
        return "ResourceMapEntry{parent=" + this.f10684 + ", count=" + this.f10685 + ", resourceTableMaps=" + Arrays.toString(this.f10686) + '}';
    }

    @Override // p095.C3902
    /* JADX INFO: renamed from: ˊ */
    public String mo8523(C3905 c3905, Locale locale) {
        C3908[] c3908Arr = this.f10686;
        if (c3908Arr.length > 0) {
            return c3908Arr[0].toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public long m8524() {
        return this.f10685;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m8525(long j) {
        this.f10685 = j;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m8526(long j) {
        this.f10684 = j;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m8527(C3908[] c3908Arr) {
        this.f10686 = c3908Arr;
    }
}
