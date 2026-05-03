package p004;

import p003.AbstractC1885;
import p014.InterfaceC2113;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ʼʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1907 extends AbstractC1885 implements InterfaceC2113 {

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static final EnumC4441 f5984 = EnumC4441.Format3rms;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f5985;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f5986;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected final int f5987;

    public C1907(EnumC4442 enumC4442, int i, int i2, int i3) {
        super(enumC4442);
        this.f5985 = C2207.m5872(i);
        this.f5986 = C2207.m5870(i2);
        this.f5987 = i3;
    }

    @Override // p013.InterfaceC2106
    public int getRegisterCount() {
        return this.f5986;
    }

    @Override // p013.InterfaceC2101
    public int getStartRegister() {
        return this.f5985;
    }

    @Override // p013.InterfaceC2108
    public int getVtableIndex() {
        return this.f5987;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f5984;
    }
}
