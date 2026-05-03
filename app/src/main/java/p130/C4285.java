package p130;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;
import p028.C2377;

/* JADX INFO: renamed from: ᵎᵎ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4285 extends AbstractC4328 {

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private static final String[] f11739 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private static final Property<Drawable, PointF> f11741 = new C4287(PointF.class, "boundsOrigin");

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private static final Property<C4296, PointF> f11740 = new C4288(PointF.class, "topLeft");

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    private static final Property<C4296, PointF> f11742 = new C4289(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private static final Property<View, PointF> f11745 = new C4290(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    private static final Property<View, PointF> f11743 = new C4291(PointF.class, "topLeft");

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private static final Property<View, PointF> f11744 = new C4292(PointF.class, "position");

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private static C4324 f11746 = new C4324();

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private int[] f11748 = new int[2];

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private boolean f11747 = false;

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private boolean f11749 = false;

    /* JADX INFO: renamed from: ᵎᵎ.ˆ$ʻ, reason: contains not printable characters */
    class C4286 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ViewGroup f11750;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ BitmapDrawable f11751;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ View f11752;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ float f11753;

        C4286(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f) {
            this.f11750 = viewGroup;
            this.f11751 = bitmapDrawable;
            this.f11752 = view;
            this.f11753 = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4337.m9702(this.f11750).mo9624(this.f11751);
            C4337.m9707(this.f11752, this.f11753);
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ˆ$ʼ, reason: contains not printable characters */
    static class C4287 extends Property<Drawable, PointF> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private Rect f11755;

        C4287(Class cls, String str) {
            super(cls, str);
            this.f11755 = new Rect();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f11755);
            Rect rect = this.f11755;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f11755);
            this.f11755.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f11755);
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ˆ$ʽ, reason: contains not printable characters */
    static class C4288 extends Property<C4296, PointF> {
        C4288(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PointF get(C4296 c4296) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void set(C4296 c4296, PointF pointF) {
            c4296.m9612(pointF);
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ˆ$ʾ, reason: contains not printable characters */
    static class C4289 extends Property<C4296, PointF> {
        C4289(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PointF get(C4296 c4296) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void set(C4296 c4296, PointF pointF) {
            c4296.m9611(pointF);
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ˆ$ʿ, reason: contains not printable characters */
    static class C4290 extends Property<View, PointF> {
        C4290(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            C4337.m9706(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ˆ$ˆ, reason: contains not printable characters */
    static class C4291 extends Property<View, PointF> {
        C4291(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            C4337.m9706(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ˆ$ˈ, reason: contains not printable characters */
    static class C4292 extends Property<View, PointF> {
        C4292(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            C4337.m9706(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ˆ$ˉ, reason: contains not printable characters */
    class C4293 extends AnimatorListenerAdapter {
        private C4296 mViewBounds;

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C4296 f11756;

        C4293(C4296 c4296) {
            this.f11756 = c4296;
            this.mViewBounds = c4296;
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ˆ$ˊ, reason: contains not printable characters */
    class C4294 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private boolean f11758;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f11759;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ Rect f11760;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ int f11761;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ int f11762;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ int f11763;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        final /* synthetic */ int f11764;

        C4294(View view, Rect rect, int i, int i2, int i3, int i4) {
            this.f11759 = view;
            this.f11760 = rect;
            this.f11761 = i;
            this.f11762 = i2;
            this.f11763 = i3;
            this.f11764 = i4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f11758 = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f11758) {
                return;
            }
            C2377.m6321(this.f11759, this.f11760);
            C4337.m9706(this.f11759, this.f11761, this.f11762, this.f11763, this.f11764);
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ˆ$ˋ, reason: contains not printable characters */
    class C4295 extends C4336 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean f11766 = false;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ViewGroup f11767;

        C4295(ViewGroup viewGroup) {
            this.f11767 = viewGroup;
        }

        @Override // p130.C4336, p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʼ */
        public void mo9581(AbstractC4328 abstractC4328) {
            C4301.m9617(this.f11767, false);
            this.f11766 = true;
        }

        @Override // p130.C4336, p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʽ */
        public void mo9575(AbstractC4328 abstractC4328) {
            C4301.m9617(this.f11767, false);
        }

        @Override // p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʾ */
        public void mo9576(AbstractC4328 abstractC4328) {
            if (!this.f11766) {
                C4301.m9617(this.f11767, false);
            }
            abstractC4328.mo9677(this);
        }

        @Override // p130.C4336, p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʿ */
        public void mo9577(AbstractC4328 abstractC4328) {
            C4301.m9617(this.f11767, true);
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ˆ$ˎ, reason: contains not printable characters */
    private static class C4296 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private int f11769;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private int f11770;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private int f11771;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private int f11772;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private View f11773;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private int f11774;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private int f11775;

        C4296(View view) {
            this.f11773 = view;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private void m9610() {
            C4337.m9706(this.f11773, this.f11769, this.f11770, this.f11771, this.f11772);
            this.f11774 = 0;
            this.f11775 = 0;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m9611(PointF pointF) {
            this.f11771 = Math.round(pointF.x);
            this.f11772 = Math.round(pointF.y);
            int i = this.f11775 + 1;
            this.f11775 = i;
            if (this.f11774 == i) {
                m9610();
            }
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        void m9612(PointF pointF) {
            this.f11769 = Math.round(pointF.x);
            this.f11770 = Math.round(pointF.y);
            int i = this.f11774 + 1;
            this.f11774 = i;
            if (i == this.f11775) {
                m9610();
            }
        }
    }

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    private void m9596(C4258 c4258) {
        View view = c4258.f11705;
        if (!C2377.m6375(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        c4258.f11704.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        c4258.f11704.put("android:changeBounds:parent", c4258.f11705.getParent());
        if (this.f11749) {
            c4258.f11705.getLocationInWindow(this.f11748);
            c4258.f11704.put("android:changeBounds:windowX", Integer.valueOf(this.f11748[0]));
            c4258.f11704.put("android:changeBounds:windowY", Integer.valueOf(this.f11748[1]));
        }
        if (this.f11747) {
            c4258.f11704.put("android:changeBounds:clip", C2377.m6372(view));
        }
    }

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    private boolean m9597(View view, View view2) {
        if (!this.f11749) {
            return true;
        }
        C4258 c4258M9687 = m9687(view, true);
        if (c4258M9687 == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == c4258M9687.f11705) {
            return true;
        }
        return false;
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ʽʽ */
    public String[] mo9570() {
        return f11739;
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ˈ */
    public void mo9572(C4258 c4258) {
        m9596(c4258);
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ˋ */
    public void mo9573(C4258 c4258) {
        m9596(c4258);
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: י */
    public Animator mo9574(ViewGroup viewGroup, C4258 c4258, C4258 c42582) {
        int i;
        View view;
        int i2;
        ObjectAnimator objectAnimator;
        Animator animatorM9700;
        if (c4258 == null || c42582 == null) {
            return null;
        }
        Map<String, Object> map = c4258.f11704;
        Map<String, Object> map2 = c42582.f11704;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = c42582.f11705;
        if (!m9597(viewGroup2, viewGroup3)) {
            int iIntValue = ((Integer) c4258.f11704.get("android:changeBounds:windowX")).intValue();
            int iIntValue2 = ((Integer) c4258.f11704.get("android:changeBounds:windowY")).intValue();
            int iIntValue3 = ((Integer) c42582.f11704.get("android:changeBounds:windowX")).intValue();
            int iIntValue4 = ((Integer) c42582.f11704.get("android:changeBounds:windowY")).intValue();
            if (iIntValue == iIntValue3 && iIntValue2 == iIntValue4) {
                return null;
            }
            viewGroup.getLocationInWindow(this.f11748);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
            view2.draw(new Canvas(bitmapCreateBitmap));
            BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            float fM9703 = C4337.m9703(view2);
            C4337.m9707(view2, 0.0f);
            C4337.m9702(viewGroup).mo9623(bitmapDrawable);
            AbstractC4314 abstractC4314M9691 = m9691();
            int[] iArr = this.f11748;
            int i3 = iArr[0];
            int i4 = iArr[1];
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, C4320.m9642(f11741, abstractC4314M9691.mo9635(iIntValue - i3, iIntValue2 - i4, iIntValue3 - i3, iIntValue4 - i4)));
            objectAnimatorOfPropertyValuesHolder.addListener(new C4286(viewGroup, bitmapDrawable, view2, fM9703));
            return objectAnimatorOfPropertyValuesHolder;
        }
        Rect rect = (Rect) c4258.f11704.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) c42582.f11704.get("android:changeBounds:bounds");
        int i5 = rect.left;
        int i6 = rect2.left;
        int i7 = rect.top;
        int i8 = rect2.top;
        int i9 = rect.right;
        int i10 = rect2.right;
        int i11 = rect.bottom;
        int i12 = rect2.bottom;
        int i13 = i9 - i5;
        int i14 = i11 - i7;
        int i15 = i10 - i6;
        int i16 = i12 - i8;
        Rect rect3 = (Rect) c4258.f11704.get("android:changeBounds:clip");
        Rect rect4 = (Rect) c42582.f11704.get("android:changeBounds:clip");
        if ((i13 == 0 || i14 == 0) && (i15 == 0 || i16 == 0)) {
            i = 0;
        } else {
            i = (i5 == i6 && i7 == i8) ? 0 : 1;
            if (i9 != i10 || i11 != i12) {
                i++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i++;
        }
        if (i <= 0) {
            return null;
        }
        if (this.f11747) {
            view = view2;
            C4337.m9706(view, i5, i7, Math.max(i13, i15) + i5, Math.max(i14, i16) + i7);
            ObjectAnimator objectAnimatorM9632 = (i5 == i6 && i7 == i8) ? null : C4311.m9632(view, f11744, m9691().mo9635(i5, i7, i6, i8));
            if (rect3 == null) {
                i2 = 0;
                rect3 = new Rect(0, 0, i13, i14);
            } else {
                i2 = 0;
            }
            Rect rect5 = rect4 == null ? new Rect(i2, i2, i15, i16) : rect4;
            if (rect3.equals(rect5)) {
                objectAnimator = null;
            } else {
                C2377.m6321(view, rect3);
                C4324 c4324 = f11746;
                Object[] objArr = new Object[2];
                objArr[i2] = rect3;
                objArr[1] = rect5;
                ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", c4324, objArr);
                objectAnimatorOfObject.addListener(new C4294(view, rect4, i6, i8, i10, i12));
                objectAnimator = objectAnimatorOfObject;
            }
            animatorM9700 = C4335.m9700(objectAnimatorM9632, objectAnimator);
        } else {
            view = view2;
            C4337.m9706(view, i5, i7, i9, i11);
            if (i != 2) {
                animatorM9700 = (i5 == i6 && i7 == i8) ? C4311.m9632(view, f11745, m9691().mo9635(i9, i11, i10, i12)) : C4311.m9632(view, f11743, m9691().mo9635(i5, i7, i6, i8));
            } else if (i13 == i15 && i14 == i16) {
                animatorM9700 = C4311.m9632(view, f11744, m9691().mo9635(i5, i7, i6, i8));
            } else {
                C4296 c4296 = new C4296(view);
                ObjectAnimator objectAnimatorM96322 = C4311.m9632(c4296, f11740, m9691().mo9635(i5, i7, i6, i8));
                ObjectAnimator objectAnimatorM96323 = C4311.m9632(c4296, f11742, m9691().mo9635(i9, i11, i10, i12));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorM96322, objectAnimatorM96323);
                animatorSet.addListener(new C4293(c4296));
                animatorM9700 = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            C4301.m9617(viewGroup4, true);
            mo9660(new C4295(viewGroup4));
        }
        return animatorM9700;
    }
}
