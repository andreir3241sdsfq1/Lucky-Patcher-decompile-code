package p125;

import java.util.ArrayList;
import java.util.Iterator;
import p123.C4176;
import p123.C4179;
import p123.C4182;

/* JADX INFO: renamed from: ᐧ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4203 extends AbstractC4216 {

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    ArrayList<AbstractC4216> f11482;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int f11483;

    public C4203(C4179 c4179, int i) {
        super(c4179);
        this.f11482 = new ArrayList<>();
        this.f11533 = i;
        m9450();
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private void m9450() {
        C4179 c4179;
        C4179 c41792 = this.f11529;
        C4179 c4179M9361 = c41792.m9361(this.f11533);
        while (true) {
            C4179 c41793 = c4179M9361;
            c4179 = c41792;
            c41792 = c41793;
            if (c41792 == null) {
                break;
            } else {
                c4179M9361 = c41792.m9361(this.f11533);
            }
        }
        this.f11529 = c4179;
        this.f11482.add(c4179.m9378(this.f11533));
        C4179 c4179M9358 = c4179.m9358(this.f11533);
        while (c4179M9358 != null) {
            this.f11482.add(c4179M9358.m9378(this.f11533));
            c4179M9358 = c4179M9358.m9358(this.f11533);
        }
        for (AbstractC4216 abstractC4216 : this.f11482) {
            int i = this.f11533;
            if (i == 0) {
                abstractC4216.f11529.f11364 = this;
            } else if (i == 1) {
                abstractC4216.f11529.f11366 = this;
            }
        }
        if (this.f11533 == 0 && ((C4182) this.f11529.m9347()).m9412() && this.f11482.size() > 1) {
            ArrayList<AbstractC4216> arrayList = this.f11482;
            this.f11529 = arrayList.get(arrayList.size() - 1).f11529;
        }
        this.f11483 = this.f11533 == 0 ? this.f11529.m9390() : this.f11529.m9364();
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private C4179 m9451() {
        for (int i = 0; i < this.f11482.size(); i++) {
            AbstractC4216 abstractC4216 = this.f11482.get(i);
            if (abstractC4216.f11529.m9366() != 8) {
                return abstractC4216.f11529;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private C4179 m9452() {
        for (int size = this.f11482.size() - 1; size >= 0; size--) {
            AbstractC4216 abstractC4216 = this.f11482.get(size);
            if (abstractC4216.f11529.m9366() != 8) {
                return abstractC4216.f11529;
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ChainRun ");
        sb.append(this.f11533 == 0 ? "horizontal : " : "vertical : ");
        String string = sb.toString();
        Iterator<AbstractC4216> it = this.f11482.iterator();
        while (it.hasNext()) {
            String str = string + "<";
            string = (str + it.next()) + "> ";
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01d6 A[PHI: r1 r22 r23 r24
  0x01d6: PHI (r1v60 int) = (r1v58 int), (r1v66 int) binds: [B:119:0x01d4, B:110:0x01ae] A[DONT_GENERATE, DONT_INLINE]
  0x01d6: PHI (r22v1 float) = (r22v0 float), (r22v3 float) binds: [B:119:0x01d4, B:110:0x01ae] A[DONT_GENERATE, DONT_INLINE]
  0x01d6: PHI (r23v4 boolean) = (r23v3 boolean), (r23v6 boolean) binds: [B:119:0x01d4, B:110:0x01ae] A[DONT_GENERATE, DONT_INLINE]
  0x01d6: PHI (r24v4 int) = (r24v3 int), (r24v6 int) binds: [B:119:0x01d4, B:110:0x01ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0155  */
    @Override // p125.AbstractC4216, p125.InterfaceC4204
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo9453(p125.InterfaceC4204 r26) {
        /*
            Method dump skipped, instruction units count: 1088
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p125.C4203.mo9453(ᐧ.ʾ):void");
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    void mo9454() {
        Iterator<AbstractC4216> it = this.f11482.iterator();
        while (it.hasNext()) {
            it.next().mo9454();
        }
        int size = this.f11482.size();
        if (size < 1) {
            return;
        }
        C4179 c4179 = this.f11482.get(0).f11529;
        C4179 c41792 = this.f11482.get(size - 1).f11529;
        if (this.f11533 == 0) {
            C4176 c4176 = c4179.f11395;
            C4176 c41762 = c41792.f11365;
            C4206 c4206M9490 = m9490(c4176, 0);
            int iM9307 = c4176.m9307();
            C4179 c4179M9451 = m9451();
            if (c4179M9451 != null) {
                iM9307 = c4179M9451.f11395.m9307();
            }
            if (c4206M9490 != null) {
                m9486(this.f11535, c4206M9490, iM9307);
            }
            C4206 c4206M94902 = m9490(c41762, 0);
            int iM93072 = c41762.m9307();
            C4179 c4179M9452 = m9452();
            if (c4179M9452 != null) {
                iM93072 = c4179M9452.f11365.m9307();
            }
            if (c4206M94902 != null) {
                m9486(this.f11536, c4206M94902, -iM93072);
            }
        } else {
            C4176 c41763 = c4179.f11338;
            C4176 c41764 = c41792.f11363;
            C4206 c4206M94903 = m9490(c41763, 1);
            int iM93073 = c41763.m9307();
            C4179 c4179M94512 = m9451();
            if (c4179M94512 != null) {
                iM93073 = c4179M94512.f11338.m9307();
            }
            if (c4206M94903 != null) {
                m9486(this.f11535, c4206M94903, iM93073);
            }
            C4206 c4206M94904 = m9490(c41764, 1);
            int iM93074 = c41764.m9307();
            C4179 c4179M94522 = m9452();
            if (c4179M94522 != null) {
                iM93074 = c4179M94522.f11363.m9307();
            }
            if (c4206M94904 != null) {
                m9486(this.f11536, c4206M94904, -iM93074);
            }
        }
        this.f11535.f11493 = this;
        this.f11536.f11493 = this;
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void mo9455() {
        for (int i = 0; i < this.f11482.size(); i++) {
            this.f11482.get(i).mo9455();
        }
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    void mo9456() {
        this.f11530 = null;
        Iterator<AbstractC4216> it = this.f11482.iterator();
        while (it.hasNext()) {
            it.next().mo9456();
        }
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public long mo9457() {
        int size = this.f11482.size();
        long jMo9457 = 0;
        for (int i = 0; i < size; i++) {
            AbstractC4216 abstractC4216 = this.f11482.get(i);
            jMo9457 = jMo9457 + ((long) abstractC4216.f11535.f11498) + abstractC4216.mo9457() + ((long) abstractC4216.f11536.f11498);
        }
        return jMo9457;
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    boolean mo9458() {
        int size = this.f11482.size();
        for (int i = 0; i < size; i++) {
            if (!this.f11482.get(i).mo9458()) {
                return false;
            }
        }
        return true;
    }
}
