package p023;

import p011.InterfaceC2076;
import p023.AbstractC2257;
import p140.AbstractC4483;

/* JADX INFO: renamed from: ʻﹳ.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2275 extends AbstractC4483 implements InterfaceC2076 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final C2278 f6521;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final int f6522;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final AbstractC2257.InterfaceC2264 f6523;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final C2240 f6524;

    C2275(C2278 c2278, int i, AbstractC2257.InterfaceC2264 interfaceC2264, C2240 c2240) {
        this.f6521 = c2278;
        this.f6522 = i;
        this.f6523 = interfaceC2264;
        this.f6524 = c2240;
    }

    @Override // p011.InterfaceC2076
    public int getAccessFlags() {
        return this.f6522;
    }

    @Override // p015.InterfaceC2146, p011.InterfaceC2076
    public String getDefiningClass() {
        return this.f6521.f6527.getType();
    }

    @Override // p015.InterfaceC2146, p011.InterfaceC2076
    public String getName() {
        return this.f6521.f6528.getString();
    }

    @Override // p015.InterfaceC2146, p011.InterfaceC2076
    public String getType() {
        return this.f6521.f6529.getType();
    }

    @Override // p011.InterfaceC2076
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2240 getAnnotations() {
        return this.f6524;
    }

    @Override // p011.InterfaceC2076
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC2257.InterfaceC2264 getInitialValue() {
        return this.f6523;
    }
}
