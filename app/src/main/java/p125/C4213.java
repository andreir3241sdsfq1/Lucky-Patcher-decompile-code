package p125;

import java.util.ArrayList;
import p123.C4182;

/* JADX INFO: renamed from: ᐧ.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4213 {

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static int f11517;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    AbstractC4216 f11520;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    AbstractC4216 f11521;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    int f11523;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    int f11524;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public int f11518 = 0;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean f11519 = false;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    ArrayList<AbstractC4216> f11522 = new ArrayList<>();

    public C4213(AbstractC4216 abstractC4216, int i) {
        this.f11520 = null;
        this.f11521 = null;
        int i2 = f11517;
        this.f11523 = i2;
        f11517 = i2 + 1;
        this.f11520 = abstractC4216;
        this.f11521 = abstractC4216;
        this.f11524 = i;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private long m9480(C4206 c4206, long j) {
        AbstractC4216 abstractC4216 = c4206.f11496;
        if (abstractC4216 instanceof C4210) {
            return j;
        }
        int size = c4206.f11503.size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            InterfaceC4204 interfaceC4204 = c4206.f11503.get(i);
            if (interfaceC4204 instanceof C4206) {
                C4206 c42062 = (C4206) interfaceC4204;
                if (c42062.f11496 != abstractC4216) {
                    jMin = Math.min(jMin, m9480(c42062, ((long) c42062.f11498) + j));
                }
            }
        }
        if (c4206 != abstractC4216.f11536) {
            return jMin;
        }
        long jMo9457 = j - abstractC4216.mo9457();
        return Math.min(Math.min(jMin, m9480(abstractC4216.f11535, jMo9457)), jMo9457 - ((long) abstractC4216.f11535.f11498));
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private long m9481(C4206 c4206, long j) {
        AbstractC4216 abstractC4216 = c4206.f11496;
        if (abstractC4216 instanceof C4210) {
            return j;
        }
        int size = c4206.f11503.size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            InterfaceC4204 interfaceC4204 = c4206.f11503.get(i);
            if (interfaceC4204 instanceof C4206) {
                C4206 c42062 = (C4206) interfaceC4204;
                if (c42062.f11496 != abstractC4216) {
                    jMax = Math.max(jMax, m9481(c42062, ((long) c42062.f11498) + j));
                }
            }
        }
        if (c4206 != abstractC4216.f11535) {
            return jMax;
        }
        long jMo9457 = j + abstractC4216.mo9457();
        return Math.max(Math.max(jMax, m9481(abstractC4216.f11536, jMo9457)), jMo9457 - ((long) abstractC4216.f11536.f11498));
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m9482(AbstractC4216 abstractC4216) {
        this.f11522.add(abstractC4216);
        this.f11521 = abstractC4216;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public long m9483(C4182 c4182, int i) {
        long jMo9457;
        int i2;
        AbstractC4216 abstractC4216 = this.f11520;
        if (abstractC4216 instanceof C4203) {
            if (((C4203) abstractC4216).f11533 != i) {
                return 0L;
            }
        } else if (i == 0) {
            if (!(abstractC4216 instanceof C4211)) {
                return 0L;
            }
        } else if (!(abstractC4216 instanceof C4214)) {
            return 0L;
        }
        C4206 c4206 = (i == 0 ? c4182.f11368 : c4182.f11370).f11535;
        C4206 c42062 = (i == 0 ? c4182.f11368 : c4182.f11370).f11536;
        boolean zContains = abstractC4216.f11535.f11504.contains(c4206);
        boolean zContains2 = this.f11520.f11536.f11504.contains(c42062);
        long jMo94572 = this.f11520.mo9457();
        if (zContains && zContains2) {
            long jM9481 = m9481(this.f11520.f11535, 0L);
            long jM9480 = m9480(this.f11520.f11536, 0L);
            long j = jM9481 - jMo94572;
            AbstractC4216 abstractC42162 = this.f11520;
            int i3 = abstractC42162.f11536.f11498;
            if (j >= (-i3)) {
                j += (long) i3;
            }
            int i4 = abstractC42162.f11535.f11498;
            long j2 = ((-jM9480) - jMo94572) - ((long) i4);
            if (j2 >= i4) {
                j2 -= (long) i4;
            }
            float fM9373 = abstractC42162.f11529.m9373(i);
            float f = fM9373 > 0.0f ? (long) ((j2 / fM9373) + (j / (1.0f - fM9373))) : 0L;
            long j3 = ((long) ((f * fM9373) + 0.5f)) + jMo94572 + ((long) ((f * (1.0f - fM9373)) + 0.5f));
            AbstractC4216 abstractC42163 = this.f11520;
            jMo9457 = ((long) abstractC42163.f11535.f11498) + j3;
            i2 = abstractC42163.f11536.f11498;
        } else {
            if (zContains) {
                return Math.max(m9481(this.f11520.f11535, r13.f11498), ((long) this.f11520.f11535.f11498) + jMo94572);
            }
            if (zContains2) {
                return Math.max(-m9480(this.f11520.f11536, r13.f11498), ((long) (-this.f11520.f11536.f11498)) + jMo94572);
            }
            AbstractC4216 abstractC42164 = this.f11520;
            jMo9457 = ((long) abstractC42164.f11535.f11498) + abstractC42164.mo9457();
            i2 = this.f11520.f11536.f11498;
        }
        return jMo9457 - ((long) i2);
    }
}
