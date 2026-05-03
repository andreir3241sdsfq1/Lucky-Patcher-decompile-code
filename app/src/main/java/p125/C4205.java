package p125;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p123.C4176;
import p123.C4179;
import p123.C4182;
import p123.C4183;
import p123.C4186;
import p125.C4200;

/* JADX INFO: renamed from: ᐧ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4205 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private C4182 f11484;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private C4182 f11487;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean f11485 = true;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean f11486 = true;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private ArrayList<AbstractC4216> f11488 = new ArrayList<>();

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private ArrayList<C4213> f11489 = new ArrayList<>();

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private C4200.InterfaceC4202 f11490 = null;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private C4200.C4201 f11491 = new C4200.C4201();

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    ArrayList<C4213> f11492 = new ArrayList<>();

    public C4205(C4182 c4182) {
        this.f11484 = c4182;
        this.f11487 = c4182;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m9459(C4206 c4206, int i, int i2, C4206 c42062, ArrayList<C4213> arrayList, C4213 c4213) {
        AbstractC4216 abstractC4216 = c4206.f11496;
        if (abstractC4216.f11530 == null) {
            C4182 c4182 = this.f11484;
            if (abstractC4216 == c4182.f11368 || abstractC4216 == c4182.f11370) {
                return;
            }
            if (c4213 == null) {
                c4213 = new C4213(abstractC4216, i2);
                arrayList.add(c4213);
            }
            abstractC4216.f11530 = c4213;
            c4213.m9482(abstractC4216);
            for (InterfaceC4204 interfaceC4204 : abstractC4216.f11535.f11503) {
                if (interfaceC4204 instanceof C4206) {
                    m9459((C4206) interfaceC4204, i, 0, c42062, arrayList, c4213);
                }
            }
            for (InterfaceC4204 interfaceC42042 : abstractC4216.f11536.f11503) {
                if (interfaceC42042 instanceof C4206) {
                    m9459((C4206) interfaceC42042, i, 1, c42062, arrayList, c4213);
                }
            }
            if (i == 1 && (abstractC4216 instanceof C4214)) {
                for (InterfaceC4204 interfaceC42043 : ((C4214) abstractC4216).f11525.f11503) {
                    if (interfaceC42043 instanceof C4206) {
                        m9459((C4206) interfaceC42043, i, 2, c42062, arrayList, c4213);
                    }
                }
            }
            for (C4206 c42063 : abstractC4216.f11535.f11504) {
                if (c42063 == c42062) {
                    c4213.f11519 = true;
                }
                m9459(c42063, i, 0, c42062, arrayList, c4213);
            }
            for (C4206 c42064 : abstractC4216.f11536.f11504) {
                if (c42064 == c42062) {
                    c4213.f11519 = true;
                }
                m9459(c42064, i, 1, c42062, arrayList, c4213);
            }
            if (i == 1 && (abstractC4216 instanceof C4214)) {
                Iterator<C4206> it = ((C4214) abstractC4216).f11525.f11504.iterator();
                while (it.hasNext()) {
                    m9459(it.next(), i, 2, c42062, arrayList, c4213);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean m9460(C4182 c4182) {
        int iM9372;
        C4179.EnumC4181 enumC4181;
        int iM9386;
        C4179.EnumC4181 enumC41812;
        C4179.EnumC4181[] enumC4181Arr;
        C4179.EnumC4181 enumC41813;
        C4179.EnumC4181 enumC41814;
        C4179.EnumC4181 enumC41815;
        C4179.EnumC4181 enumC41816;
        for (C4179 c4179 : c4182.f11463) {
            C4179.EnumC4181[] enumC4181Arr2 = c4179.f11377;
            C4179.EnumC4181 enumC41817 = enumC4181Arr2[0];
            C4179.EnumC4181 enumC41818 = enumC4181Arr2[1];
            if (c4179.m9366() == 8) {
                c4179.f11337 = true;
            } else {
                if (c4179.f11392 < 1.0f && enumC41817 == C4179.EnumC4181.MATCH_CONSTRAINT) {
                    c4179.f11382 = 2;
                }
                if (c4179.f11398 < 1.0f && enumC41818 == C4179.EnumC4181.MATCH_CONSTRAINT) {
                    c4179.f11384 = 2;
                }
                if (c4179.m9383() > 0.0f) {
                    C4179.EnumC4181 enumC41819 = C4179.EnumC4181.MATCH_CONSTRAINT;
                    if (enumC41817 == enumC41819 && (enumC41818 == C4179.EnumC4181.WRAP_CONTENT || enumC41818 == C4179.EnumC4181.FIXED)) {
                        c4179.f11382 = 3;
                    } else if (enumC41818 == enumC41819 && (enumC41817 == C4179.EnumC4181.WRAP_CONTENT || enumC41817 == C4179.EnumC4181.FIXED)) {
                        c4179.f11384 = 3;
                    } else if (enumC41817 == enumC41819 && enumC41818 == enumC41819) {
                        if (c4179.f11382 == 0) {
                            c4179.f11382 = 3;
                        }
                        if (c4179.f11384 == 0) {
                            c4179.f11384 = 3;
                        }
                    }
                }
                C4179.EnumC4181 enumC418110 = C4179.EnumC4181.MATCH_CONSTRAINT;
                if (enumC41817 == enumC418110 && c4179.f11382 == 1 && (c4179.f11395.f11321 == null || c4179.f11365.f11321 == null)) {
                    enumC41817 = C4179.EnumC4181.WRAP_CONTENT;
                }
                C4179.EnumC4181 enumC418111 = enumC41817;
                if (enumC41818 == enumC418110 && c4179.f11384 == 1 && (c4179.f11338.f11321 == null || c4179.f11363.f11321 == null)) {
                    enumC41818 = C4179.EnumC4181.WRAP_CONTENT;
                }
                C4179.EnumC4181 enumC418112 = enumC41818;
                C4211 c4211 = c4179.f11368;
                c4211.f11531 = enumC418111;
                int i = c4179.f11382;
                c4211.f11528 = i;
                C4214 c4214 = c4179.f11370;
                c4214.f11531 = enumC418112;
                int i2 = c4179.f11384;
                c4214.f11528 = i2;
                C4179.EnumC4181 enumC418113 = C4179.EnumC4181.MATCH_PARENT;
                if ((enumC418111 == enumC418113 || enumC418111 == C4179.EnumC4181.FIXED || enumC418111 == C4179.EnumC4181.WRAP_CONTENT) && (enumC418112 == enumC418113 || enumC418112 == C4179.EnumC4181.FIXED || enumC418112 == C4179.EnumC4181.WRAP_CONTENT)) {
                    int iM93722 = c4179.m9372();
                    if (enumC418111 == enumC418113) {
                        iM9372 = (c4182.m9372() - c4179.f11395.f11322) - c4179.f11365.f11322;
                        enumC4181 = C4179.EnumC4181.FIXED;
                    } else {
                        iM9372 = iM93722;
                        enumC4181 = enumC418111;
                    }
                    int iM93862 = c4179.m9386();
                    if (enumC418112 == enumC418113) {
                        iM9386 = (c4182.m9386() - c4179.f11338.f11322) - c4179.f11363.f11322;
                        enumC41812 = C4179.EnumC4181.FIXED;
                    } else {
                        iM9386 = iM93862;
                        enumC41812 = enumC418112;
                    }
                    m9463(c4179, enumC4181, iM9372, enumC41812, iM9386);
                    c4179.f11368.f11532.mo9475(c4179.m9372());
                    c4179.f11370.f11532.mo9475(c4179.m9386());
                    c4179.f11337 = true;
                } else {
                    if (enumC418111 == enumC418110 && (enumC418112 == (enumC41816 = C4179.EnumC4181.WRAP_CONTENT) || enumC418112 == C4179.EnumC4181.FIXED)) {
                        if (i == 3) {
                            if (enumC418112 == enumC41816) {
                                m9463(c4179, enumC41816, 0, enumC41816, 0);
                            }
                            int iM93863 = c4179.m9386();
                            int i3 = (int) ((iM93863 * c4179.f11399) + 0.5f);
                            C4179.EnumC4181 enumC418114 = C4179.EnumC4181.FIXED;
                            m9463(c4179, enumC418114, i3, enumC418114, iM93863);
                            c4179.f11368.f11532.mo9475(c4179.m9372());
                            c4179.f11370.f11532.mo9475(c4179.m9386());
                            c4179.f11337 = true;
                        } else if (i == 1) {
                            m9463(c4179, enumC41816, 0, enumC418112, 0);
                            c4179.f11368.f11532.f11514 = c4179.m9372();
                        } else if (i == 2) {
                            C4179.EnumC4181 enumC418115 = c4182.f11377[0];
                            C4179.EnumC4181 enumC418116 = C4179.EnumC4181.FIXED;
                            if (enumC418115 == enumC418116 || enumC418115 == enumC418113) {
                                m9463(c4179, enumC418116, (int) ((c4179.f11392 * c4182.m9372()) + 0.5f), enumC418112, c4179.m9386());
                                c4179.f11368.f11532.mo9475(c4179.m9372());
                                c4179.f11370.f11532.mo9475(c4179.m9386());
                                c4179.f11337 = true;
                            }
                        } else {
                            C4176[] c4176Arr = c4179.f11375;
                            if (c4176Arr[0].f11321 == null || c4176Arr[1].f11321 == null) {
                                m9463(c4179, enumC41816, 0, enumC418112, 0);
                                c4179.f11368.f11532.mo9475(c4179.m9372());
                                c4179.f11370.f11532.mo9475(c4179.m9386());
                                c4179.f11337 = true;
                            }
                        }
                    }
                    if (enumC418112 == enumC418110 && (enumC418111 == (enumC41815 = C4179.EnumC4181.WRAP_CONTENT) || enumC418111 == C4179.EnumC4181.FIXED)) {
                        if (i2 == 3) {
                            if (enumC418111 == enumC41815) {
                                m9463(c4179, enumC41815, 0, enumC41815, 0);
                            }
                            int iM93723 = c4179.m9372();
                            float f = c4179.f11399;
                            if (c4179.m9385() == -1) {
                                f = 1.0f / f;
                            }
                            C4179.EnumC4181 enumC418117 = C4179.EnumC4181.FIXED;
                            m9463(c4179, enumC418117, iM93723, enumC418117, (int) ((iM93723 * f) + 0.5f));
                            c4179.f11368.f11532.mo9475(c4179.m9372());
                            c4179.f11370.f11532.mo9475(c4179.m9386());
                            c4179.f11337 = true;
                        } else if (i2 == 1) {
                            m9463(c4179, enumC418111, 0, enumC41815, 0);
                            c4179.f11370.f11532.f11514 = c4179.m9386();
                        } else if (i2 == 2) {
                            C4179.EnumC4181 enumC418118 = c4182.f11377[1];
                            C4179.EnumC4181 enumC418119 = C4179.EnumC4181.FIXED;
                            if (enumC418118 == enumC418119 || enumC418118 == enumC418113) {
                                m9463(c4179, enumC418111, c4179.m9372(), enumC418119, (int) ((c4179.f11398 * c4182.m9386()) + 0.5f));
                                c4179.f11368.f11532.mo9475(c4179.m9372());
                                c4179.f11370.f11532.mo9475(c4179.m9386());
                                c4179.f11337 = true;
                            }
                        } else {
                            C4176[] c4176Arr2 = c4179.f11375;
                            if (c4176Arr2[2].f11321 == null || c4176Arr2[3].f11321 == null) {
                                m9463(c4179, enumC41815, 0, enumC418112, 0);
                                c4179.f11368.f11532.mo9475(c4179.m9372());
                                c4179.f11370.f11532.mo9475(c4179.m9386());
                                c4179.f11337 = true;
                            }
                        }
                    }
                    if (enumC418111 == enumC418110 && enumC418112 == enumC418110) {
                        if (i == 1 || i2 == 1) {
                            C4179.EnumC4181 enumC418120 = C4179.EnumC4181.WRAP_CONTENT;
                            m9463(c4179, enumC418120, 0, enumC418120, 0);
                            c4179.f11368.f11532.f11514 = c4179.m9372();
                            c4179.f11370.f11532.f11514 = c4179.m9386();
                        } else if (i2 == 2 && i == 2 && ((enumC41813 = (enumC4181Arr = c4182.f11377)[0]) == (enumC41814 = C4179.EnumC4181.FIXED) || enumC41813 == enumC41814)) {
                            C4179.EnumC4181 enumC418121 = enumC4181Arr[1];
                            if (enumC418121 == enumC41814 || enumC418121 == enumC41814) {
                                m9463(c4179, enumC41814, (int) ((c4179.f11392 * c4182.m9372()) + 0.5f), enumC41814, (int) ((c4179.f11398 * c4182.m9386()) + 0.5f));
                                c4179.f11368.f11532.mo9475(c4179.m9372());
                                c4179.f11370.f11532.mo9475(c4179.m9386());
                                c4179.f11337 = true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int m9461(C4182 c4182, int i) {
        int size = this.f11492.size();
        long jMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            jMax = Math.max(jMax, this.f11492.get(i2).m9483(c4182, i));
        }
        return (int) jMax;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m9462(AbstractC4216 abstractC4216, int i, ArrayList<C4213> arrayList) {
        for (InterfaceC4204 interfaceC4204 : abstractC4216.f11535.f11503) {
            if (interfaceC4204 instanceof C4206) {
                m9459((C4206) interfaceC4204, i, 0, abstractC4216.f11536, arrayList, null);
            } else if (interfaceC4204 instanceof AbstractC4216) {
                m9459(((AbstractC4216) interfaceC4204).f11535, i, 0, abstractC4216.f11536, arrayList, null);
            }
        }
        for (InterfaceC4204 interfaceC42042 : abstractC4216.f11536.f11503) {
            if (interfaceC42042 instanceof C4206) {
                m9459((C4206) interfaceC42042, i, 1, abstractC4216.f11535, arrayList, null);
            } else if (interfaceC42042 instanceof AbstractC4216) {
                m9459(((AbstractC4216) interfaceC42042).f11536, i, 1, abstractC4216.f11535, arrayList, null);
            }
        }
        if (i == 1) {
            for (InterfaceC4204 interfaceC42043 : ((C4214) abstractC4216).f11525.f11503) {
                if (interfaceC42043 instanceof C4206) {
                    m9459((C4206) interfaceC42043, i, 2, null, arrayList, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m9463(C4179 c4179, C4179.EnumC4181 enumC4181, int i, C4179.EnumC4181 enumC41812, int i2) {
        C4200.C4201 c4201 = this.f11491;
        c4201.f11472 = enumC4181;
        c4201.f11473 = enumC41812;
        c4201.f11474 = i;
        c4201.f11475 = i2;
        this.f11490.mo1207(c4179, c4201);
        c4179.m9352(this.f11491.f11476);
        c4179.m9328(this.f11491.f11477);
        c4179.m9327(this.f11491.f11479);
        c4179.m9322(this.f11491.f11478);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m9464() {
        m9465(this.f11488);
        this.f11492.clear();
        C4213.f11517 = 0;
        m9462(this.f11484.f11368, 0, this.f11492);
        m9462(this.f11484.f11370, 1, this.f11492);
        this.f11485 = false;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m9465(ArrayList<AbstractC4216> arrayList) {
        arrayList.clear();
        this.f11487.f11368.mo9456();
        this.f11487.f11370.mo9456();
        arrayList.add(this.f11487.f11368);
        arrayList.add(this.f11487.f11370);
        HashSet hashSet = null;
        for (C4179 c4179 : this.f11487.f11463) {
            if (c4179 instanceof C4183) {
                arrayList.add(new C4209(c4179));
            } else {
                if (c4179.m9389()) {
                    if (c4179.f11364 == null) {
                        c4179.f11364 = new C4203(c4179, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c4179.f11364);
                } else {
                    arrayList.add(c4179.f11368);
                }
                if (c4179.m9393()) {
                    if (c4179.f11366 == null) {
                        c4179.f11366 = new C4203(c4179, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c4179.f11366);
                } else {
                    arrayList.add(c4179.f11370);
                }
                if (c4179 instanceof C4186) {
                    arrayList.add(new C4210(c4179));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<AbstractC4216> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().mo9456();
        }
        for (AbstractC4216 abstractC4216 : arrayList) {
            if (abstractC4216.f11529 != this.f11487) {
                abstractC4216.mo9454();
            }
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public boolean m9466(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (this.f11485 || this.f11486) {
            for (C4179 c4179 : this.f11484.f11463) {
                c4179.f11337 = false;
                c4179.f11368.m9479();
                c4179.f11370.m9484();
            }
            C4182 c4182 = this.f11484;
            c4182.f11337 = false;
            c4182.f11368.m9479();
            this.f11484.f11370.m9484();
            this.f11486 = false;
        }
        if (m9460(this.f11487)) {
            return false;
        }
        this.f11484.m9353(0);
        this.f11484.m9354(0);
        C4179.EnumC4181 enumC4181M9381 = this.f11484.m9381(0);
        C4179.EnumC4181 enumC4181M93812 = this.f11484.m9381(1);
        if (this.f11485) {
            m9464();
        }
        int iM9370 = this.f11484.m9370();
        int iM9374 = this.f11484.m9374();
        this.f11484.f11368.f11535.mo9475(iM9370);
        this.f11484.f11370.f11535.mo9475(iM9374);
        m9471();
        C4179.EnumC4181 enumC4181 = C4179.EnumC4181.WRAP_CONTENT;
        if (enumC4181M9381 == enumC4181 || enumC4181M93812 == enumC4181) {
            if (z) {
                Iterator<AbstractC4216> it = this.f11488.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (!it.next().mo9458()) {
                        z = false;
                        break;
                    }
                }
            }
            if (z && enumC4181M9381 == C4179.EnumC4181.WRAP_CONTENT) {
                this.f11484.m9332(C4179.EnumC4181.FIXED);
                C4182 c41822 = this.f11484;
                c41822.m9352(m9461(c41822, 0));
                C4182 c41823 = this.f11484;
                c41823.f11368.f11532.mo9475(c41823.m9372());
            }
            if (z && enumC4181M93812 == C4179.EnumC4181.WRAP_CONTENT) {
                this.f11484.m9348(C4179.EnumC4181.FIXED);
                C4182 c41824 = this.f11484;
                c41824.m9328(m9461(c41824, 1));
                C4182 c41825 = this.f11484;
                c41825.f11370.f11532.mo9475(c41825.m9386());
            }
        }
        C4182 c41826 = this.f11484;
        C4179.EnumC4181 enumC41812 = c41826.f11377[0];
        C4179.EnumC4181 enumC41813 = C4179.EnumC4181.FIXED;
        if (enumC41812 == enumC41813 || enumC41812 == C4179.EnumC4181.MATCH_PARENT) {
            int iM9372 = c41826.m9372() + iM9370;
            this.f11484.f11368.f11536.mo9475(iM9372);
            this.f11484.f11368.f11532.mo9475(iM9372 - iM9370);
            m9471();
            C4182 c41827 = this.f11484;
            C4179.EnumC4181 enumC41814 = c41827.f11377[1];
            if (enumC41814 == enumC41813 || enumC41814 == C4179.EnumC4181.MATCH_PARENT) {
                int iM9386 = c41827.m9386() + iM9374;
                this.f11484.f11370.f11536.mo9475(iM9386);
                this.f11484.f11370.f11532.mo9475(iM9386 - iM9374);
            }
            m9471();
            z2 = true;
        } else {
            z2 = false;
        }
        for (AbstractC4216 abstractC4216 : this.f11488) {
            if (abstractC4216.f11529 != this.f11484 || abstractC4216.f11534) {
                abstractC4216.mo9455();
            }
        }
        Iterator<AbstractC4216> it2 = this.f11488.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z3 = true;
                break;
            }
            AbstractC4216 next = it2.next();
            if (z2 || next.f11529 != this.f11484) {
                if (!next.f11535.f11502 || ((!next.f11536.f11502 && !(next instanceof C4209)) || (!next.f11532.f11502 && !(next instanceof C4203) && !(next instanceof C4209)))) {
                    break;
                }
            }
        }
        this.f11484.m9332(enumC4181M9381);
        this.f11484.m9348(enumC4181M93812);
        return z3;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean m9467(boolean z) {
        if (this.f11485) {
            for (C4179 c4179 : this.f11484.f11463) {
                c4179.f11337 = false;
                C4211 c4211 = c4179.f11368;
                c4211.f11532.f11502 = false;
                c4211.f11534 = false;
                c4211.m9479();
                C4214 c4214 = c4179.f11370;
                c4214.f11532.f11502 = false;
                c4214.f11534 = false;
                c4214.m9484();
            }
            C4182 c4182 = this.f11484;
            c4182.f11337 = false;
            C4211 c42112 = c4182.f11368;
            c42112.f11532.f11502 = false;
            c42112.f11534 = false;
            c42112.m9479();
            C4214 c42142 = this.f11484.f11370;
            c42142.f11532.f11502 = false;
            c42142.f11534 = false;
            c42142.m9484();
            m9464();
        }
        if (m9460(this.f11487)) {
            return false;
        }
        this.f11484.m9353(0);
        this.f11484.m9354(0);
        this.f11484.f11368.f11535.mo9475(0);
        this.f11484.f11370.f11535.mo9475(0);
        return true;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public boolean m9468(boolean z, int i) {
        boolean z2;
        C4179.EnumC4181 enumC4181;
        boolean z3 = false;
        C4179.EnumC4181 enumC4181M9381 = this.f11484.m9381(0);
        C4179.EnumC4181 enumC4181M93812 = this.f11484.m9381(1);
        int iM9370 = this.f11484.m9370();
        int iM9374 = this.f11484.m9374();
        if (z && (enumC4181M9381 == (enumC4181 = C4179.EnumC4181.WRAP_CONTENT) || enumC4181M93812 == enumC4181)) {
            Iterator<AbstractC4216> it = this.f11488.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbstractC4216 next = it.next();
                if (next.f11533 == i && !next.mo9458()) {
                    z = false;
                    break;
                }
            }
            if (i == 0) {
                if (z && enumC4181M9381 == C4179.EnumC4181.WRAP_CONTENT) {
                    this.f11484.m9332(C4179.EnumC4181.FIXED);
                    C4182 c4182 = this.f11484;
                    c4182.m9352(m9461(c4182, 0));
                    C4182 c41822 = this.f11484;
                    c41822.f11368.f11532.mo9475(c41822.m9372());
                }
            } else if (z && enumC4181M93812 == C4179.EnumC4181.WRAP_CONTENT) {
                this.f11484.m9348(C4179.EnumC4181.FIXED);
                C4182 c41823 = this.f11484;
                c41823.m9328(m9461(c41823, 1));
                C4182 c41824 = this.f11484;
                c41824.f11370.f11532.mo9475(c41824.m9386());
            }
        }
        if (i == 0) {
            C4182 c41825 = this.f11484;
            C4179.EnumC4181 enumC41812 = c41825.f11377[0];
            if (enumC41812 == C4179.EnumC4181.FIXED || enumC41812 == C4179.EnumC4181.MATCH_PARENT) {
                int iM9372 = c41825.m9372() + iM9370;
                this.f11484.f11368.f11536.mo9475(iM9372);
                this.f11484.f11368.f11532.mo9475(iM9372 - iM9370);
                z2 = true;
            }
            z2 = false;
        } else {
            C4182 c41826 = this.f11484;
            C4179.EnumC4181 enumC41813 = c41826.f11377[1];
            if (enumC41813 == C4179.EnumC4181.FIXED || enumC41813 == C4179.EnumC4181.MATCH_PARENT) {
                int iM9386 = c41826.m9386() + iM9374;
                this.f11484.f11370.f11536.mo9475(iM9386);
                this.f11484.f11370.f11532.mo9475(iM9386 - iM9374);
                z2 = true;
            }
            z2 = false;
        }
        m9471();
        for (AbstractC4216 abstractC4216 : this.f11488) {
            if (abstractC4216.f11533 == i && (abstractC4216.f11529 != this.f11484 || abstractC4216.f11534)) {
                abstractC4216.mo9455();
            }
        }
        Iterator<AbstractC4216> it2 = this.f11488.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z3 = true;
                break;
            }
            AbstractC4216 next2 = it2.next();
            if (next2.f11533 == i && (z2 || next2.f11529 != this.f11484)) {
                if (!next2.f11535.f11502 || !next2.f11536.f11502 || (!(next2 instanceof C4203) && !next2.f11532.f11502)) {
                    break;
                }
            }
        }
        this.f11484.m9332(enumC4181M9381);
        this.f11484.m9348(enumC4181M93812);
        return z3;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m9469() {
        this.f11485 = true;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m9470() {
        this.f11486 = true;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m9471() {
        C4208 c4208;
        for (C4179 c4179 : this.f11484.f11463) {
            if (!c4179.f11337) {
                C4179.EnumC4181[] enumC4181Arr = c4179.f11377;
                boolean z = false;
                C4179.EnumC4181 enumC4181 = enumC4181Arr[0];
                C4179.EnumC4181 enumC41812 = enumC4181Arr[1];
                int i = c4179.f11382;
                int i2 = c4179.f11384;
                C4179.EnumC4181 enumC41813 = C4179.EnumC4181.WRAP_CONTENT;
                boolean z2 = enumC4181 == enumC41813 || (enumC4181 == C4179.EnumC4181.MATCH_CONSTRAINT && i == 1);
                if (enumC41812 == enumC41813 || (enumC41812 == C4179.EnumC4181.MATCH_CONSTRAINT && i2 == 1)) {
                    z = true;
                }
                C4208 c42082 = c4179.f11368.f11532;
                boolean z3 = c42082.f11502;
                C4208 c42083 = c4179.f11370.f11532;
                boolean z4 = c42083.f11502;
                if (z3 && z4) {
                    C4179.EnumC4181 enumC41814 = C4179.EnumC4181.FIXED;
                    m9463(c4179, enumC41814, c42082.f11499, enumC41814, c42083.f11499);
                    c4179.f11337 = true;
                } else if (z3 && z) {
                    m9463(c4179, C4179.EnumC4181.FIXED, c42082.f11499, enumC41813, c42083.f11499);
                    if (enumC41812 == C4179.EnumC4181.MATCH_CONSTRAINT) {
                        c4179.f11370.f11532.f11514 = c4179.m9386();
                    } else {
                        c4179.f11370.f11532.mo9475(c4179.m9386());
                        c4179.f11337 = true;
                    }
                } else if (z4 && z2) {
                    m9463(c4179, enumC41813, c42082.f11499, C4179.EnumC4181.FIXED, c42083.f11499);
                    if (enumC4181 == C4179.EnumC4181.MATCH_CONSTRAINT) {
                        c4179.f11368.f11532.f11514 = c4179.m9372();
                    } else {
                        c4179.f11368.f11532.mo9475(c4179.m9372());
                        c4179.f11337 = true;
                    }
                }
                if (c4179.f11337 && (c4208 = c4179.f11370.f11526) != null) {
                    c4208.mo9475(c4179.m9371());
                }
            }
        }
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public void m9472(C4200.InterfaceC4202 interfaceC4202) {
        this.f11490 = interfaceC4202;
    }
}
