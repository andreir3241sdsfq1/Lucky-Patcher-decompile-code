package p091;

import java.io.IOException;
import p088.C3868;
import p088.InterfaceC3867;

/* JADX INFO: renamed from: ʾˑ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3874 {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static InterfaceC3867 f10597;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public int f10598 = 101010256;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public short f10599 = 0;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public short f10600 = 0;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public short f10601;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public short f10602;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public int f10603;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public int f10604;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public String f10605;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m8422(C3877 c3877) throws IOException {
        boolean zMo8412 = m8423().mo8412();
        short sM8452 = c3877.m8452();
        this.f10599 = sM8452;
        if (zMo8412) {
            f10597.mo8413(String.format("This disk number: 0x%04x", Short.valueOf(sM8452)));
        }
        short sM84522 = c3877.m8452();
        this.f10600 = sM84522;
        if (zMo8412) {
            f10597.mo8413(String.format("Central dir start disk number: 0x%04x", Short.valueOf(sM84522)));
        }
        short sM84523 = c3877.m8452();
        this.f10601 = sM84523;
        if (zMo8412) {
            f10597.mo8413(String.format("Central entries on this disk: 0x%04x", Short.valueOf(sM84523)));
        }
        short sM84524 = c3877.m8452();
        this.f10602 = sM84524;
        if (zMo8412) {
            f10597.mo8413(String.format("Total number of central entries: 0x%04x", Short.valueOf(sM84524)));
        }
        int iM8451 = c3877.m8451();
        this.f10603 = iM8451;
        if (zMo8412) {
            f10597.mo8413(String.format("Central directory size: 0x%08x", Integer.valueOf(iM8451)));
        }
        int iM84512 = c3877.m8451();
        this.f10604 = iM84512;
        if (zMo8412) {
            f10597.mo8413(String.format("Central directory offset: 0x%08x", Integer.valueOf(iM84512)));
        }
        this.f10605 = c3877.m8453(c3877.m8452());
        if (zMo8412) {
            f10597.mo8413(".ZIP file comment: " + this.f10605);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static InterfaceC3867 m8423() {
        if (f10597 == null) {
            f10597 = C3868.m8416(C3874.class.getName());
        }
        return f10597;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static C3874 m8424(C3877 c3877) throws IOException {
        if (c3877.m8451() != 101010256) {
            c3877.m8455(c3877.m8449() - 4);
            return null;
        }
        C3874 c3874 = new C3874();
        c3874.m8422(c3877);
        return c3874;
    }
}
