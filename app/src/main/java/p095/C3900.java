package p095;

import org.jf.dexlib2.Opcode;
import p094.C3882;
import p096.C3917;

/* JADX INFO: renamed from: ʾᐧ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3900 extends C3882 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f10667;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private String f10668;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int f10669;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f10670;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f10671;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f10672;

    public C3900(int i, long j) {
        super(Opcode.JUMBO_OPCODE, i, j);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public long m8495() {
        return C3917.m8602(this.f10667);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public int m8496() {
        return this.f10671;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public String m8497() {
        return this.f10668;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public int m8498() {
        return this.f10669;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m8499(long j) {
        this.f10667 = C3917.m8605(j);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m8500(long j) {
        this.f10671 = C3917.m8601(j);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m8501(long j) {
        this.f10672 = C3917.m8601(j);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m8502(long j) {
        this.f10670 = C3917.m8601(j);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m8503(String str) {
        this.f10668 = str;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m8504(long j) {
        this.f10669 = C3917.m8601(j);
    }
}
