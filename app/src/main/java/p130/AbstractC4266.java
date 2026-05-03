package p130;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import p130.AbstractC4328;
import p130.C4280;

/* JADX INFO: renamed from: ᵎᵎ.ʻˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4266 extends AbstractC4328 {

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private static final String[] f11715 = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private int f11716 = 3;

    /* JADX INFO: renamed from: ᵎᵎ.ʻˊ$ʻ, reason: contains not printable characters */
    class C4267 extends C4336 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ViewGroup f11717;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f11718;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ View f11719;

        C4267(ViewGroup viewGroup, View view, View view2) {
            this.f11717 = viewGroup;
            this.f11718 = view;
            this.f11719 = view2;
        }

        @Override // p130.C4336, p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void mo9575(AbstractC4328 abstractC4328) {
            C4301.m9615(this.f11717).mo9588(this.f11718);
        }

        @Override // p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public void mo9576(AbstractC4328 abstractC4328) {
            this.f11719.setTag(C4322.f11814, null);
            C4301.m9615(this.f11717).mo9588(this.f11718);
            abstractC4328.mo9677(this);
        }

        @Override // p130.C4336, p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public void mo9577(AbstractC4328 abstractC4328) {
            if (this.f11718.getParent() == null) {
                C4301.m9615(this.f11717).mo9587(this.f11718);
            } else {
                AbstractC4266.this.m9670();
            }
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ʻˊ$ʽ, reason: contains not printable characters */
    private static class C4269 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean f11727;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        boolean f11728;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f11729;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f11730;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        ViewGroup f11731;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        ViewGroup f11732;

        C4269() {
        }
    }

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    private void m9563(C4258 c4258) {
        c4258.f11704.put("android:visibility:visibility", Integer.valueOf(c4258.f11705.getVisibility()));
        c4258.f11704.put("android:visibility:parent", c4258.f11705.getParent());
        int[] iArr = new int[2];
        c4258.f11705.getLocationOnScreen(iArr);
        c4258.f11704.put("android:visibility:screenLocation", iArr);
    }

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    private C4269 m9564(C4258 c4258, C4258 c42582) {
        C4269 c4269 = new C4269();
        c4269.f11727 = false;
        c4269.f11728 = false;
        if (c4258 == null || !c4258.f11704.containsKey("android:visibility:visibility")) {
            c4269.f11729 = -1;
            c4269.f11731 = null;
        } else {
            c4269.f11729 = ((Integer) c4258.f11704.get("android:visibility:visibility")).intValue();
            c4269.f11731 = (ViewGroup) c4258.f11704.get("android:visibility:parent");
        }
        if (c42582 == null || !c42582.f11704.containsKey("android:visibility:visibility")) {
            c4269.f11730 = -1;
            c4269.f11732 = null;
        } else {
            c4269.f11730 = ((Integer) c42582.f11704.get("android:visibility:visibility")).intValue();
            c4269.f11732 = (ViewGroup) c42582.f11704.get("android:visibility:parent");
        }
        if (c4258 != null && c42582 != null) {
            int i = c4269.f11729;
            int i2 = c4269.f11730;
            if (i == i2 && c4269.f11731 == c4269.f11732) {
                return c4269;
            }
            if (i != i2) {
                if (i == 0) {
                    c4269.f11728 = false;
                    c4269.f11727 = true;
                } else if (i2 == 0) {
                    c4269.f11728 = true;
                    c4269.f11727 = true;
                }
            } else if (c4269.f11732 == null) {
                c4269.f11728 = false;
                c4269.f11727 = true;
            } else if (c4269.f11731 == null) {
                c4269.f11728 = true;
                c4269.f11727 = true;
            }
        } else if (c4258 == null && c4269.f11730 == 0) {
            c4269.f11728 = true;
            c4269.f11727 = true;
        } else if (c42582 == null && c4269.f11729 == 0) {
            c4269.f11728 = false;
            c4269.f11727 = true;
        }
        return c4269;
    }

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    public abstract Animator mo9565(ViewGroup viewGroup, View view, C4258 c4258, C4258 c42582);

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    public Animator m9566(ViewGroup viewGroup, C4258 c4258, int i, C4258 c42582, int i2) {
        if ((this.f11716 & 1) != 1 || c42582 == null) {
            return null;
        }
        if (c4258 == null) {
            View view = (View) c42582.f11705.getParent();
            if (m9564(m9687(view, false), m9667(view, false)).f11727) {
                return null;
            }
        }
        return mo9565(viewGroup, c42582.f11705, c4258, c42582);
    }

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    public abstract Animator mo9567(ViewGroup viewGroup, View view, C4258 c4258, C4258 c42582);

    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0073 A[PHI: r8
  0x0073: PHI (r8v3 android.view.View) = 
  (r8v2 android.view.View)
  (r8v2 android.view.View)
  (r8v2 android.view.View)
  (r8v2 android.view.View)
  (r8v2 android.view.View)
  (r8v2 android.view.View)
  (r8v6 android.view.View)
 binds: [B:26:0x0048, B:31:0x0057, B:37:0x0082, B:39:0x0085, B:41:0x008b, B:43:0x008f, B:34:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator m9568(android.view.ViewGroup r18, p130.C4258 r19, int r20, p130.C4258 r21, int r22) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p130.AbstractC4266.m9568(android.view.ViewGroup, ᵎᵎ.ʻʻ, int, ᵎᵎ.ʻʻ, int):android.animation.Animator");
    }

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    public void m9569(int i) {
        if ((i & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f11716 = i;
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public String[] mo9570() {
        return f11715;
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public boolean mo9571(C4258 c4258, C4258 c42582) {
        if (c4258 == null && c42582 == null) {
            return false;
        }
        if (c4258 != null && c42582 != null && c42582.f11704.containsKey("android:visibility:visibility") != c4258.f11704.containsKey("android:visibility:visibility")) {
            return false;
        }
        C4269 c4269M9564 = m9564(c4258, c42582);
        if (c4269M9564.f11727) {
            return c4269M9564.f11729 == 0 || c4269M9564.f11730 == 0;
        }
        return false;
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void mo9572(C4258 c4258) {
        m9563(c4258);
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void mo9573(C4258 c4258) {
        m9563(c4258);
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public Animator mo9574(ViewGroup viewGroup, C4258 c4258, C4258 c42582) {
        C4269 c4269M9564 = m9564(c4258, c42582);
        if (!c4269M9564.f11727) {
            return null;
        }
        if (c4269M9564.f11731 == null && c4269M9564.f11732 == null) {
            return null;
        }
        return c4269M9564.f11728 ? m9566(viewGroup, c4258, c4269M9564.f11729, c42582, c4269M9564.f11730) : m9568(viewGroup, c4258, c4269M9564.f11729, c42582, c4269M9564.f11730);
    }

    /* JADX INFO: renamed from: ᵎᵎ.ʻˊ$ʼ, reason: contains not printable characters */
    private static class C4268 extends AnimatorListenerAdapter implements AbstractC4328.InterfaceC4334, C4280.InterfaceC4281 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final View f11721;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final int f11722;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final ViewGroup f11723;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final boolean f11724;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private boolean f11725;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        boolean f11726 = false;

        C4268(View view, int i, boolean z) {
            this.f11721 = view;
            this.f11722 = i;
            this.f11723 = (ViewGroup) view.getParent();
            this.f11724 = z;
            m9579(true);
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private void m9578() {
            if (!this.f11726) {
                C4337.m9708(this.f11721, this.f11722);
                ViewGroup viewGroup = this.f11723;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m9579(false);
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private void m9579(boolean z) {
            ViewGroup viewGroup;
            if (!this.f11724 || this.f11725 == z || (viewGroup = this.f11723) == null) {
                return;
            }
            this.f11725 = z;
            C4301.m9617(viewGroup, z);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f11726 = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m9578();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, p130.C4280.InterfaceC4281
        public void onAnimationPause(Animator animator) {
            if (this.f11726) {
                return;
            }
            C4337.m9708(this.f11721, this.f11722);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, p130.C4280.InterfaceC4281
        public void onAnimationResume(Animator animator) {
            if (this.f11726) {
                return;
            }
            C4337.m9708(this.f11721, 0);
        }

        @Override // p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʽ */
        public void mo9575(AbstractC4328 abstractC4328) {
            m9579(false);
        }

        @Override // p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʾ */
        public void mo9576(AbstractC4328 abstractC4328) {
            m9578();
            abstractC4328.mo9677(this);
        }

        @Override // p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʿ */
        public void mo9577(AbstractC4328 abstractC4328) {
            m9579(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo9580(AbstractC4328 abstractC4328) {
        }

        @Override // p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void mo9581(AbstractC4328 abstractC4328) {
        }
    }
}
