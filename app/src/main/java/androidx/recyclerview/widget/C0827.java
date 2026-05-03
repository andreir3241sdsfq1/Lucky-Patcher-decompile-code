package androidx.recyclerview.widget;

import androidx.recyclerview.widget.C0855;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import p055.C2823;
import p055.InterfaceC2822;

/* JADX INFO: renamed from: androidx.recyclerview.widget.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0827 implements C0855.InterfaceC0856 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private InterfaceC2822<C0829> f2945;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final ArrayList<C0829> f2946;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final ArrayList<C0829> f2947;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final InterfaceC0828 f2948;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    Runnable f2949;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    final boolean f2950;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    final C0855 f2951;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f2952;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʻ$ʻ, reason: contains not printable characters */
    interface InterfaceC0828 {
        /* JADX INFO: renamed from: ʻ */
        void mo2807(int i, int i2);

        /* JADX INFO: renamed from: ʼ */
        void mo2808(C0829 c0829);

        /* JADX INFO: renamed from: ʽ */
        RecyclerView.AbstractC0781 mo2809(int i);

        /* JADX INFO: renamed from: ʾ */
        void mo2810(int i, int i2);

        /* JADX INFO: renamed from: ʿ */
        void mo2811(int i, int i2);

        /* JADX INFO: renamed from: ˆ */
        void mo2812(C0829 c0829);

        /* JADX INFO: renamed from: ˈ */
        void mo2813(int i, int i2);

        /* JADX INFO: renamed from: ˉ */
        void mo2814(int i, int i2, Object obj);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʻ$ʼ, reason: contains not printable characters */
    static class C0829 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f2953;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f2954;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        Object f2955;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f2956;

        C0829(int i, int i2, int i3, Object obj) {
            this.f2953 = i;
            this.f2954 = i2;
            this.f2956 = i3;
            this.f2955 = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0829 c0829 = (C0829) obj;
            int i = this.f2953;
            if (i != c0829.f2953) {
                return false;
            }
            if (i == 8 && Math.abs(this.f2956 - this.f2954) == 1 && this.f2956 == c0829.f2954 && this.f2954 == c0829.f2956) {
                return true;
            }
            if (this.f2956 != c0829.f2956 || this.f2954 != c0829.f2954) {
                return false;
            }
            Object obj2 = this.f2955;
            if (obj2 != null) {
                if (!obj2.equals(c0829.f2955)) {
                    return false;
                }
            } else if (c0829.f2955 != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f2953 * 31) + this.f2954) * 31) + this.f2956;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + m3207() + ",s:" + this.f2954 + "c:" + this.f2956 + ",p:" + this.f2955 + "]";
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        String m3207() {
            int i = this.f2953;
            return i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }
    }

    C0827(InterfaceC0828 interfaceC0828) {
        this(interfaceC0828, false);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m3185(C0829 c0829) {
        m3191(c0829);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m3186(C0829 c0829) {
        m3191(c0829);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private void m3187(C0829 c0829) {
        boolean z;
        byte b;
        int i = c0829.f2954;
        int i2 = c0829.f2956 + i;
        byte b2 = -1;
        int i3 = i;
        int i4 = 0;
        while (i3 < i2) {
            if (this.f2948.mo2809(i3) != null || m3189(i3)) {
                if (b2 == 0) {
                    m3190(mo3194(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b = 1;
            } else {
                if (b2 == 1) {
                    m3191(mo3194(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b = 0;
            }
            if (z) {
                i3 -= i4;
                i2 -= i4;
                i4 = 1;
            } else {
                i4++;
            }
            i3++;
            b2 = b;
        }
        if (i4 != c0829.f2956) {
            mo3193(c0829);
            c0829 = mo3194(2, i, i4, null);
        }
        if (b2 == 0) {
            m3190(c0829);
        } else {
            m3191(c0829);
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private void m3188(C0829 c0829) {
        int i = c0829.f2954;
        int i2 = c0829.f2956 + i;
        int i3 = i;
        byte b = -1;
        int i4 = 0;
        while (i < i2) {
            if (this.f2948.mo2809(i) != null || m3189(i)) {
                if (b == 0) {
                    m3190(mo3194(4, i3, i4, c0829.f2955));
                    i3 = i;
                    i4 = 0;
                }
                b = 1;
            } else {
                if (b == 1) {
                    m3191(mo3194(4, i3, i4, c0829.f2955));
                    i3 = i;
                    i4 = 0;
                }
                b = 0;
            }
            i4++;
            i++;
        }
        if (i4 != c0829.f2956) {
            Object obj = c0829.f2955;
            mo3193(c0829);
            c0829 = mo3194(4, i3, i4, obj);
        }
        if (b == 0) {
            m3190(c0829);
        } else {
            m3191(c0829);
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private boolean m3189(int i) {
        int size = this.f2947.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0829 c0829 = this.f2947.get(i2);
            int i3 = c0829.f2953;
            if (i3 == 8) {
                if (m3200(c0829.f2956, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = c0829.f2954;
                int i5 = c0829.f2956 + i4;
                while (i4 < i5) {
                    if (m3200(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m3190(C0829 c0829) {
        int i;
        int i2 = c0829.f2953;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM3192 = m3192(c0829.f2954, i2);
        int i3 = c0829.f2954;
        int i4 = c0829.f2953;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + c0829);
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < c0829.f2956; i6++) {
            int iM31922 = m3192(c0829.f2954 + (i * i6), c0829.f2953);
            int i7 = c0829.f2953;
            if (i7 == 2 ? iM31922 != iM3192 : !(i7 == 4 && iM31922 == iM3192 + 1)) {
                C0829 c0829Mo3194 = mo3194(i7, iM3192, i5, c0829.f2955);
                m3198(c0829Mo3194, i3);
                mo3193(c0829Mo3194);
                if (c0829.f2953 == 4) {
                    i3 += i5;
                }
                iM3192 = iM31922;
                i5 = 1;
            } else {
                i5++;
            }
        }
        Object obj = c0829.f2955;
        mo3193(c0829);
        if (i5 > 0) {
            C0829 c0829Mo31942 = mo3194(c0829.f2953, iM3192, i5, obj);
            m3198(c0829Mo31942, i3);
            mo3193(c0829Mo31942);
        }
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private void m3191(C0829 c0829) {
        this.f2947.add(c0829);
        int i = c0829.f2953;
        if (i == 1) {
            this.f2948.mo2813(c0829.f2954, c0829.f2956);
            return;
        }
        if (i == 2) {
            this.f2948.mo2811(c0829.f2954, c0829.f2956);
            return;
        }
        if (i == 4) {
            this.f2948.mo2814(c0829.f2954, c0829.f2956, c0829.f2955);
        } else {
            if (i == 8) {
                this.f2948.mo2807(c0829.f2954, c0829.f2956);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + c0829);
        }
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private int m3192(int i, int i2) {
        int i3;
        int i4;
        for (int size = this.f2947.size() - 1; size >= 0; size--) {
            C0829 c0829 = this.f2947.get(size);
            int i5 = c0829.f2953;
            if (i5 == 8) {
                int i6 = c0829.f2954;
                int i7 = c0829.f2956;
                if (i6 < i7) {
                    i4 = i6;
                    i3 = i7;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i < i4 || i > i3) {
                    if (i < i6) {
                        if (i2 == 1) {
                            c0829.f2954 = i6 + 1;
                            c0829.f2956 = i7 + 1;
                        } else if (i2 == 2) {
                            c0829.f2954 = i6 - 1;
                            c0829.f2956 = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i2 == 1) {
                        c0829.f2956 = i7 + 1;
                    } else if (i2 == 2) {
                        c0829.f2956 = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        c0829.f2954 = i6 + 1;
                    } else if (i2 == 2) {
                        c0829.f2954 = i6 - 1;
                    }
                    i--;
                }
            } else {
                int i8 = c0829.f2954;
                if (i8 <= i) {
                    if (i5 == 1) {
                        i -= c0829.f2956;
                    } else if (i5 == 2) {
                        i += c0829.f2956;
                    }
                } else if (i2 == 1) {
                    c0829.f2954 = i8 + 1;
                } else if (i2 == 2) {
                    c0829.f2954 = i8 - 1;
                }
            }
        }
        for (int size2 = this.f2947.size() - 1; size2 >= 0; size2--) {
            C0829 c08292 = this.f2947.get(size2);
            if (c08292.f2953 == 8) {
                int i9 = c08292.f2956;
                if (i9 == c08292.f2954 || i9 < 0) {
                    this.f2947.remove(size2);
                    mo3193(c08292);
                }
            } else if (c08292.f2956 <= 0) {
                this.f2947.remove(size2);
                mo3193(c08292);
            }
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.C0855.InterfaceC0856
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void mo3193(C0829 c0829) {
        if (this.f2950) {
            return;
        }
        c0829.f2955 = null;
        this.f2945.mo7546(c0829);
    }

    @Override // androidx.recyclerview.widget.C0855.InterfaceC0856
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public C0829 mo3194(int i, int i2, int i3, Object obj) {
        C0829 c0829Mo7547 = this.f2945.mo7547();
        if (c0829Mo7547 == null) {
            return new C0829(i, i2, i3, obj);
        }
        c0829Mo7547.f2953 = i;
        c0829Mo7547.f2954 = i2;
        c0829Mo7547.f2956 = i3;
        c0829Mo7547.f2955 = obj;
        return c0829Mo7547;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public int m3195(int i) {
        int size = this.f2946.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0829 c0829 = this.f2946.get(i2);
            int i3 = c0829.f2953;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = c0829.f2954;
                    if (i4 <= i) {
                        int i5 = c0829.f2956;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = c0829.f2954;
                    if (i6 == i) {
                        i = c0829.f2956;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (c0829.f2956 <= i) {
                            i++;
                        }
                    }
                }
            } else if (c0829.f2954 <= i) {
                i += c0829.f2956;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    void m3196() {
        int size = this.f2947.size();
        for (int i = 0; i < size; i++) {
            this.f2948.mo2808(this.f2947.get(i));
        }
        m3205(this.f2947);
        this.f2952 = 0;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    void m3197() {
        m3196();
        int size = this.f2946.size();
        for (int i = 0; i < size; i++) {
            C0829 c0829 = this.f2946.get(i);
            int i2 = c0829.f2953;
            if (i2 == 1) {
                this.f2948.mo2808(c0829);
                this.f2948.mo2813(c0829.f2954, c0829.f2956);
            } else if (i2 == 2) {
                this.f2948.mo2808(c0829);
                this.f2948.mo2810(c0829.f2954, c0829.f2956);
            } else if (i2 == 4) {
                this.f2948.mo2808(c0829);
                this.f2948.mo2814(c0829.f2954, c0829.f2956, c0829.f2955);
            } else if (i2 == 8) {
                this.f2948.mo2808(c0829);
                this.f2948.mo2807(c0829.f2954, c0829.f2956);
            }
            Runnable runnable = this.f2949;
            if (runnable != null) {
                runnable.run();
            }
        }
        m3205(this.f2946);
        this.f2952 = 0;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    void m3198(C0829 c0829, int i) {
        this.f2948.mo2812(c0829);
        int i2 = c0829.f2953;
        if (i2 == 2) {
            this.f2948.mo2810(i, c0829.f2956);
        } else {
            if (i2 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f2948.mo2814(i, c0829.f2956, c0829.f2955);
        }
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    int m3199(int i) {
        return m3200(i, 0);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    int m3200(int i, int i2) {
        int size = this.f2947.size();
        while (i2 < size) {
            C0829 c0829 = this.f2947.get(i2);
            int i3 = c0829.f2953;
            if (i3 == 8) {
                int i4 = c0829.f2954;
                if (i4 == i) {
                    i = c0829.f2956;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (c0829.f2956 <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = c0829.f2954;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = c0829.f2956;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += c0829.f2956;
                }
            }
            i2++;
        }
        return i;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    boolean m3201(int i) {
        return (i & this.f2952) != 0;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    boolean m3202() {
        return this.f2946.size() > 0;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    boolean m3203() {
        return (this.f2947.isEmpty() || this.f2946.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    void m3204() {
        this.f2951.m3302(this.f2946);
        int size = this.f2946.size();
        for (int i = 0; i < size; i++) {
            C0829 c0829 = this.f2946.get(i);
            int i2 = c0829.f2953;
            if (i2 == 1) {
                m3185(c0829);
            } else if (i2 == 2) {
                m3187(c0829);
            } else if (i2 == 4) {
                m3188(c0829);
            } else if (i2 == 8) {
                m3186(c0829);
            }
            Runnable runnable = this.f2949;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f2946.clear();
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    void m3205(List<C0829> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            mo3193(list.get(i));
        }
        list.clear();
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    void m3206() {
        m3205(this.f2946);
        m3205(this.f2947);
        this.f2952 = 0;
    }

    C0827(InterfaceC0828 interfaceC0828, boolean z) {
        this.f2945 = new C2823(30);
        this.f2946 = new ArrayList<>();
        this.f2947 = new ArrayList<>();
        this.f2952 = 0;
        this.f2948 = interfaceC0828;
        this.f2950 = z;
        this.f2951 = new C0855(this);
    }
}
