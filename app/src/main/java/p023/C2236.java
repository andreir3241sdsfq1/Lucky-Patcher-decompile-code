package p023;

import java.util.Set;
import p124.AbstractC4190;

/* JADX INFO: renamed from: ʻﹳ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C2236 extends AbstractC4190 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    int f6465;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final C2310 f6466;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final Set<? extends C2237> f6467;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    int f6468 = 0;

    public C2236(int i, C2310 c2310, Set<? extends C2237> set) {
        this.f6465 = i;
        this.f6466 = c2310;
        this.f6467 = set;
    }

    @Override // p011.InterfaceC2072
    public Set<? extends C2237> getElements() {
        return this.f6467;
    }

    @Override // p011.InterfaceC2072
    public String getType() {
        return this.f6466.getType();
    }

    @Override // p011.InterfaceC2072
    public int getVisibility() {
        return this.f6465;
    }
}
