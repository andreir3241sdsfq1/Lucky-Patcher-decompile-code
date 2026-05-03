package p123;

import java.util.Arrays;

/* JADX INFO: renamed from: ٴ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4186 extends C4179 implements InterfaceC4185 {

    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    public C4179[] f11447 = new C4179[4];

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    public int f11448 = 0;

    @Override // p123.InterfaceC4185
    /* JADX INFO: renamed from: ʻ */
    public void mo9429() {
        this.f11448 = 0;
        Arrays.fill(this.f11447, (Object) null);
    }

    @Override // p123.InterfaceC4185
    /* JADX INFO: renamed from: ʼ */
    public void mo9430(C4179 c4179) {
        if (c4179 == this || c4179 == null) {
            return;
        }
        int i = this.f11448 + 1;
        C4179[] c4179Arr = this.f11447;
        if (i > c4179Arr.length) {
            this.f11447 = (C4179[]) Arrays.copyOf(c4179Arr, c4179Arr.length * 2);
        }
        C4179[] c4179Arr2 = this.f11447;
        int i2 = this.f11448;
        c4179Arr2[i2] = c4179;
        this.f11448 = i2 + 1;
    }

    @Override // p123.InterfaceC4185
    /* JADX INFO: renamed from: ʽ */
    public void mo9431(C4182 c4182) {
    }
}
