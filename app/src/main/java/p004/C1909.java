package p004;

import p003.AbstractC1885;
import p014.InterfaceC2115;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ʽʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1909 extends AbstractC1885 implements InterfaceC2115 {

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static final EnumC4441 f5989 = EnumC4441.Format3rmi;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f5990;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f5991;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected final int f5992;

    public C1909(EnumC4442 enumC4442, int i, int i2, int i3) {
        super(enumC4442);
        this.f5990 = C2207.m5872(i);
        this.f5991 = C2207.m5870(i2);
        this.f5992 = i3;
    }

    @Override // p013.InterfaceC2095
    public int getInlineIndex() {
        return this.f5992;
    }

    @Override // p013.InterfaceC2106
    public int getRegisterCount() {
        return this.f5991;
    }

    @Override // p013.InterfaceC2101
    public int getStartRegister() {
        return this.f5990;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f5989;
    }
}
