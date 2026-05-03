package p125;

import java.util.Iterator;
import p123.C4173;
import p123.C4179;
import p125.C4206;

/* JADX INFO: renamed from: ᐧ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4210 extends AbstractC4216 {
    public C4210(C4179 c4179) {
        super(c4179);
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private void m9477(C4206 c4206) {
        this.f11535.f11503.add(c4206);
        c4206.f11504.add(this.f11535);
    }

    @Override // p125.AbstractC4216, p125.InterfaceC4204
    /* JADX INFO: renamed from: ʻ */
    public void mo9453(InterfaceC4204 interfaceC4204) {
        C4173 c4173 = (C4173) this.f11529;
        int iM9293 = c4173.m9293();
        Iterator<C4206> it = this.f11535.f11504.iterator();
        int i = 0;
        int i2 = -1;
        while (it.hasNext()) {
            int i3 = it.next().f11499;
            if (i2 == -1 || i3 < i2) {
                i2 = i3;
            }
            if (i < i3) {
                i = i3;
            }
        }
        if (iM9293 == 0 || iM9293 == 2) {
            this.f11535.mo9475(i2 + c4173.m9294());
        } else {
            this.f11535.mo9475(i + c4173.m9294());
        }
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ʾ */
    void mo9454() {
        C4179 c4179 = this.f11529;
        if (c4179 instanceof C4173) {
            this.f11535.f11494 = true;
            C4173 c4173 = (C4173) c4179;
            int iM9293 = c4173.m9293();
            boolean zM9292 = c4173.m9292();
            int i = 0;
            if (iM9293 == 0) {
                this.f11535.f11497 = C4206.EnumC4207.LEFT;
                while (i < c4173.f11448) {
                    C4179 c41792 = c4173.f11447[i];
                    if (zM9292 || c41792.m9366() != 8) {
                        C4206 c4206 = c41792.f11368.f11535;
                        c4206.f11503.add(this.f11535);
                        this.f11535.f11504.add(c4206);
                    }
                    i++;
                }
                m9477(this.f11529.f11368.f11535);
                m9477(this.f11529.f11368.f11536);
                return;
            }
            if (iM9293 == 1) {
                this.f11535.f11497 = C4206.EnumC4207.RIGHT;
                while (i < c4173.f11448) {
                    C4179 c41793 = c4173.f11447[i];
                    if (zM9292 || c41793.m9366() != 8) {
                        C4206 c42062 = c41793.f11368.f11536;
                        c42062.f11503.add(this.f11535);
                        this.f11535.f11504.add(c42062);
                    }
                    i++;
                }
                m9477(this.f11529.f11368.f11535);
                m9477(this.f11529.f11368.f11536);
                return;
            }
            if (iM9293 == 2) {
                this.f11535.f11497 = C4206.EnumC4207.TOP;
                while (i < c4173.f11448) {
                    C4179 c41794 = c4173.f11447[i];
                    if (zM9292 || c41794.m9366() != 8) {
                        C4206 c42063 = c41794.f11370.f11535;
                        c42063.f11503.add(this.f11535);
                        this.f11535.f11504.add(c42063);
                    }
                    i++;
                }
                m9477(this.f11529.f11370.f11535);
                m9477(this.f11529.f11370.f11536);
                return;
            }
            if (iM9293 != 3) {
                return;
            }
            this.f11535.f11497 = C4206.EnumC4207.BOTTOM;
            while (i < c4173.f11448) {
                C4179 c41795 = c4173.f11447[i];
                if (zM9292 || c41795.m9366() != 8) {
                    C4206 c42064 = c41795.f11370.f11536;
                    c42064.f11503.add(this.f11535);
                    this.f11535.f11504.add(c42064);
                }
                i++;
            }
            m9477(this.f11529.f11370.f11535);
            m9477(this.f11529.f11370.f11536);
        }
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ʿ */
    public void mo9455() {
        C4179 c4179 = this.f11529;
        if (c4179 instanceof C4173) {
            int iM9293 = ((C4173) c4179).m9293();
            if (iM9293 == 0 || iM9293 == 1) {
                this.f11529.m9353(this.f11535.f11499);
            } else {
                this.f11529.m9354(this.f11535.f11499);
            }
        }
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ˆ */
    void mo9456() {
        this.f11530 = null;
        this.f11535.m9474();
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ˑ */
    boolean mo9458() {
        return false;
    }
}
