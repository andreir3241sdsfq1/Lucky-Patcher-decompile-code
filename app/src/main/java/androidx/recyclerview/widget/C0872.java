package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import p055.C2823;
import p055.InterfaceC2822;
import p115.C4134;
import p115.C4142;

/* JADX INFO: renamed from: androidx.recyclerview.widget.ᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0872 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final C4142<RecyclerView.AbstractC0781, C0873> f3105 = new C4142<>();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final C4134<RecyclerView.AbstractC0781> f3106 = new C4134<>();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ᐧ$ʻ, reason: contains not printable characters */
    static class C0873 {

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        static InterfaceC2822<C0873> f3107 = new C2823(20);

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f3108;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        RecyclerView.AbstractC0790.C0793 f3109;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        RecyclerView.AbstractC0790.C0793 f3110;

        private C0873() {
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static void m3393() {
            while (f3107.mo7547() != null) {
            }
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        static C0873 m3394() {
            C0873 c0873Mo7547 = f3107.mo7547();
            return c0873Mo7547 == null ? new C0873() : c0873Mo7547;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        static void m3395(C0873 c0873) {
            c0873.f3108 = 0;
            c0873.f3109 = null;
            c0873.f3110 = null;
            f3107.mo7546(c0873);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ᐧ$ʼ, reason: contains not printable characters */
    interface InterfaceC0874 {
        /* JADX INFO: renamed from: ʻ */
        void mo2792(RecyclerView.AbstractC0781 abstractC0781);

        /* JADX INFO: renamed from: ʼ */
        void mo2793(RecyclerView.AbstractC0781 abstractC0781, RecyclerView.AbstractC0790.C0793 c0793, RecyclerView.AbstractC0790.C0793 c07932);

        /* JADX INFO: renamed from: ʽ */
        void mo2794(RecyclerView.AbstractC0781 abstractC0781, RecyclerView.AbstractC0790.C0793 c0793, RecyclerView.AbstractC0790.C0793 c07932);

        /* JADX INFO: renamed from: ʾ */
        void mo2795(RecyclerView.AbstractC0781 abstractC0781, RecyclerView.AbstractC0790.C0793 c0793, RecyclerView.AbstractC0790.C0793 c07932);
    }

    C0872() {
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private RecyclerView.AbstractC0790.C0793 m3376(RecyclerView.AbstractC0781 abstractC0781, int i) {
        C0873 c0873M9169;
        RecyclerView.AbstractC0790.C0793 c0793;
        int iM9162 = this.f3105.m9162(abstractC0781);
        if (iM9162 >= 0 && (c0873M9169 = this.f3105.m9169(iM9162)) != null) {
            int i2 = c0873M9169.f3108;
            if ((i2 & i) != 0) {
                int i3 = (i ^ (-1)) & i2;
                c0873M9169.f3108 = i3;
                if (i == 4) {
                    c0793 = c0873M9169.f3109;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    c0793 = c0873M9169.f3110;
                }
                if ((i3 & 12) == 0) {
                    this.f3105.m9167(iM9162);
                    C0873.m3395(c0873M9169);
                }
                return c0793;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    void m3377(RecyclerView.AbstractC0781 abstractC0781, RecyclerView.AbstractC0790.C0793 c0793) {
        C0873 c0873M3394 = this.f3105.get(abstractC0781);
        if (c0873M3394 == null) {
            c0873M3394 = C0873.m3394();
            this.f3105.put(abstractC0781, c0873M3394);
        }
        c0873M3394.f3108 |= 2;
        c0873M3394.f3109 = c0793;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void m3378(RecyclerView.AbstractC0781 abstractC0781) {
        C0873 c0873M3394 = this.f3105.get(abstractC0781);
        if (c0873M3394 == null) {
            c0873M3394 = C0873.m3394();
            this.f3105.put(abstractC0781, c0873M3394);
        }
        c0873M3394.f3108 |= 1;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    void m3379(long j, RecyclerView.AbstractC0781 abstractC0781) {
        this.f3106.m9134(j, abstractC0781);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    void m3380(RecyclerView.AbstractC0781 abstractC0781, RecyclerView.AbstractC0790.C0793 c0793) {
        C0873 c0873M3394 = this.f3105.get(abstractC0781);
        if (c0873M3394 == null) {
            c0873M3394 = C0873.m3394();
            this.f3105.put(abstractC0781, c0873M3394);
        }
        c0873M3394.f3110 = c0793;
        c0873M3394.f3108 |= 8;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    void m3381(RecyclerView.AbstractC0781 abstractC0781, RecyclerView.AbstractC0790.C0793 c0793) {
        C0873 c0873M3394 = this.f3105.get(abstractC0781);
        if (c0873M3394 == null) {
            c0873M3394 = C0873.m3394();
            this.f3105.put(abstractC0781, c0873M3394);
        }
        c0873M3394.f3109 = c0793;
        c0873M3394.f3108 |= 4;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    void m3382() {
        this.f3105.clear();
        this.f3106.m9128();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    RecyclerView.AbstractC0781 m3383(long j) {
        return this.f3106.m9130(j);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    boolean m3384(RecyclerView.AbstractC0781 abstractC0781) {
        C0873 c0873 = this.f3105.get(abstractC0781);
        return (c0873 == null || (c0873.f3108 & 1) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    boolean m3385(RecyclerView.AbstractC0781 abstractC0781) {
        C0873 c0873 = this.f3105.get(abstractC0781);
        return (c0873 == null || (c0873.f3108 & 4) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    void m3386() {
        C0873.m3393();
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m3387(RecyclerView.AbstractC0781 abstractC0781) {
        m3391(abstractC0781);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    RecyclerView.AbstractC0790.C0793 m3388(RecyclerView.AbstractC0781 abstractC0781) {
        return m3376(abstractC0781, 8);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    RecyclerView.AbstractC0790.C0793 m3389(RecyclerView.AbstractC0781 abstractC0781) {
        return m3376(abstractC0781, 4);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    void m3390(InterfaceC0874 interfaceC0874) {
        for (int size = this.f3105.size() - 1; size >= 0; size--) {
            RecyclerView.AbstractC0781 abstractC0781M9165 = this.f3105.m9165(size);
            C0873 c0873M9167 = this.f3105.m9167(size);
            int i = c0873M9167.f3108;
            if ((i & 3) == 3) {
                interfaceC0874.mo2792(abstractC0781M9165);
            } else if ((i & 1) != 0) {
                RecyclerView.AbstractC0790.C0793 c0793 = c0873M9167.f3109;
                if (c0793 == null) {
                    interfaceC0874.mo2792(abstractC0781M9165);
                } else {
                    interfaceC0874.mo2794(abstractC0781M9165, c0793, c0873M9167.f3110);
                }
            } else if ((i & 14) == 14) {
                interfaceC0874.mo2793(abstractC0781M9165, c0873M9167.f3109, c0873M9167.f3110);
            } else if ((i & 12) == 12) {
                interfaceC0874.mo2795(abstractC0781M9165, c0873M9167.f3109, c0873M9167.f3110);
            } else if ((i & 4) != 0) {
                interfaceC0874.mo2794(abstractC0781M9165, c0873M9167.f3109, null);
            } else if ((i & 8) != 0) {
                interfaceC0874.mo2793(abstractC0781M9165, c0873M9167.f3109, c0873M9167.f3110);
            }
            C0873.m3395(c0873M9167);
        }
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    void m3391(RecyclerView.AbstractC0781 abstractC0781) {
        C0873 c0873 = this.f3105.get(abstractC0781);
        if (c0873 == null) {
            return;
        }
        c0873.f3108 &= -2;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    void m3392(RecyclerView.AbstractC0781 abstractC0781) {
        int iM9137 = this.f3106.m9137() - 1;
        while (true) {
            if (iM9137 < 0) {
                break;
            }
            if (abstractC0781 == this.f3106.m9138(iM9137)) {
                this.f3106.m9136(iM9137);
                break;
            }
            iM9137--;
        }
        C0873 c0873Remove = this.f3105.remove(abstractC0781);
        if (c0873Remove != null) {
            C0873.m3395(c0873Remove);
        }
    }
}
