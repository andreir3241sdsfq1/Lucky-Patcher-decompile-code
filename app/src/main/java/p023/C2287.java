package p023;

import java.util.List;
import p015.InterfaceC2147;
import p140.AbstractC4484;

/* JADX INFO: renamed from: ʻﹳ.ᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2287 extends AbstractC4484 implements InterfaceC2147, InterfaceC2300 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final C2303 f6552;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final C2304 f6553;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final C2310 f6554;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    int f6555 = -1;

    public C2287(C2303 c2303, C2304 c2304, C2310 c2310) {
        this.f6552 = c2303;
        this.f6553 = c2304;
        this.f6554 = c2310;
    }

    @Override // p015.InterfaceC2147
    public List<? extends CharSequence> getParameterTypes() {
        return this.f6553;
    }

    @Override // p015.InterfaceC2147
    public String getReturnType() {
        return this.f6554.getType();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public int m6135() {
        return this.f6555;
    }
}
