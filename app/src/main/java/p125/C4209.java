package p125;

import p123.C4179;
import p123.C4183;

/* JADX INFO: renamed from: ᐧ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4209 extends AbstractC4216 {
    public C4209(C4179 c4179) {
        super(c4179);
        c4179.f11368.mo9456();
        c4179.f11370.mo9456();
        this.f11533 = ((C4183) c4179).m9421();
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private void m9476(C4206 c4206) {
        this.f11535.f11503.add(c4206);
        c4206.f11504.add(this.f11535);
    }

    @Override // p125.AbstractC4216, p125.InterfaceC4204
    /* JADX INFO: renamed from: ʻ */
    public void mo9453(InterfaceC4204 interfaceC4204) {
        C4206 c4206 = this.f11535;
        if (c4206.f11495 && !c4206.f11502) {
            this.f11535.mo9475((int) ((c4206.f11504.get(0).f11499 * ((C4183) this.f11529).m9424()) + 0.5f));
        }
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ʾ */
    void mo9454() {
        C4183 c4183 = (C4183) this.f11529;
        int iM9422 = c4183.m9422();
        int iM9423 = c4183.m9423();
        c4183.m9424();
        if (c4183.m9421() == 1) {
            if (iM9422 != -1) {
                this.f11535.f11504.add(this.f11529.f11383.f11368.f11535);
                this.f11529.f11383.f11368.f11535.f11503.add(this.f11535);
                this.f11535.f11498 = iM9422;
            } else if (iM9423 != -1) {
                this.f11535.f11504.add(this.f11529.f11383.f11368.f11536);
                this.f11529.f11383.f11368.f11536.f11503.add(this.f11535);
                this.f11535.f11498 = -iM9423;
            } else {
                C4206 c4206 = this.f11535;
                c4206.f11494 = true;
                c4206.f11504.add(this.f11529.f11383.f11368.f11536);
                this.f11529.f11383.f11368.f11536.f11503.add(this.f11535);
            }
            m9476(this.f11529.f11368.f11535);
            m9476(this.f11529.f11368.f11536);
            return;
        }
        if (iM9422 != -1) {
            this.f11535.f11504.add(this.f11529.f11383.f11370.f11535);
            this.f11529.f11383.f11370.f11535.f11503.add(this.f11535);
            this.f11535.f11498 = iM9422;
        } else if (iM9423 != -1) {
            this.f11535.f11504.add(this.f11529.f11383.f11370.f11536);
            this.f11529.f11383.f11370.f11536.f11503.add(this.f11535);
            this.f11535.f11498 = -iM9423;
        } else {
            C4206 c42062 = this.f11535;
            c42062.f11494 = true;
            c42062.f11504.add(this.f11529.f11383.f11370.f11536);
            this.f11529.f11383.f11370.f11536.f11503.add(this.f11535);
        }
        m9476(this.f11529.f11370.f11535);
        m9476(this.f11529.f11370.f11536);
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ʿ */
    public void mo9455() {
        if (((C4183) this.f11529).m9421() == 1) {
            this.f11529.m9353(this.f11535.f11499);
        } else {
            this.f11529.m9354(this.f11535.f11499);
        }
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ˆ */
    void mo9456() {
        this.f11535.m9474();
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ˑ */
    boolean mo9458() {
        return false;
    }
}
