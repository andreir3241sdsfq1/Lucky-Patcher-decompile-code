package p095;

import java.util.Locale;
import p094.AbstractC3883;

/* JADX INFO: renamed from: ʾᐧ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3902 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f10680;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f10681;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private String f10682;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private AbstractC3883 f10683;

    public String toString() {
        return "ResourceEntry{size=" + this.f10680 + ", flags=" + this.f10681 + ", key='" + this.f10682 + "', value=" + this.f10683 + '}';
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public int m8515() {
        return this.f10681;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public String m8516() {
        return this.f10682;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int m8517() {
        return this.f10680;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public AbstractC3883 m8518() {
        return this.f10683;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m8519(int i) {
        this.f10681 = i;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m8520(String str) {
        this.f10682 = str;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m8521(int i) {
        this.f10680 = i;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m8522(AbstractC3883 abstractC3883) {
        this.f10683 = abstractC3883;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public String mo8523(C3905 c3905, Locale locale) {
        AbstractC3883 abstractC3883 = this.f10683;
        return abstractC3883 != null ? abstractC3883.mo8478(c3905, locale) : "null";
    }
}
