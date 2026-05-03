package p123;

import java.util.ArrayList;
import p121.C4154;

/* JADX INFO: renamed from: ٴ.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4189 extends C4179 {

    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    public ArrayList<C4179> f11463 = new ArrayList<>();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m9436(C4179 c4179) {
        this.f11463.add(c4179);
        if (c4179.m9347() != null) {
            ((C4189) c4179.m9347()).m9437(c4179);
        }
        c4179.m9343(this);
    }

    /* JADX INFO: renamed from: ʼˑ */
    public void mo9401() {
        ArrayList<C4179> arrayList = this.f11463;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C4179 c4179 = this.f11463.get(i);
            if (c4179 instanceof C4189) {
                ((C4189) c4179).mo9401();
            }
        }
    }

    /* JADX INFO: renamed from: ʼי, reason: contains not printable characters */
    public void m9437(C4179 c4179) {
        this.f11463.remove(c4179);
        c4179.m9343(null);
    }

    /* JADX INFO: renamed from: ʼـ, reason: contains not printable characters */
    public void m9438() {
        this.f11463.clear();
    }

    @Override // p123.C4179
    /* JADX INFO: renamed from: ٴٴ */
    public void mo9380() {
        this.f11463.clear();
        super.mo9380();
    }

    @Override // p123.C4179
    /* JADX INFO: renamed from: ﹶﹶ */
    public void mo9395(C4154 c4154) {
        super.mo9395(c4154);
        int size = this.f11463.size();
        for (int i = 0; i < size; i++) {
            this.f11463.get(i).mo9395(c4154);
        }
    }
}
