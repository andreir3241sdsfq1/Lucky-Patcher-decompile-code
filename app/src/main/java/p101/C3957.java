package p101;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import p139.C4470;

/* JADX INFO: renamed from: ʿ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C3957 extends Drawable implements Drawable.Callback {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private AbstractC3961 f10741;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private Rect f10742;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private Drawable f10743;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private Drawable f10744;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private boolean f10746;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f10748;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private Runnable f10749;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private long f10750;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private long f10751;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private C3960 f10752;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int f10745 = 255;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f10747 = -1;

    /* JADX INFO: renamed from: ʿ.ʿ$ʻ, reason: contains not printable characters */
    class RunnableC3958 implements Runnable {
        RunnableC3958() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3957.this.m8668(true);
            C3957.this.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: ʿ.ʿ$ʼ, reason: contains not printable characters */
    private static class C3959 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static boolean m8672(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public static void m8673(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public static Resources m8674(Resources.Theme theme) {
            return theme.getResources();
        }
    }

    /* JADX INFO: renamed from: ʿ.ʿ$ʾ, reason: contains not printable characters */
    static abstract class AbstractC3961 extends Drawable.ConstantState {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final C3957 f10755;

        /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
        boolean f10756;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        Resources f10757;

        /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
        boolean f10758;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f10759;

        /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
        ColorFilter f10760;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f10761;

        /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
        PorterDuff.Mode f10762;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        int f10763;

        /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
        ColorStateList f10764;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        SparseArray<Drawable.ConstantState> f10765;

        /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
        boolean f10766;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        Drawable[] f10767;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        int f10768;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        boolean f10769;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        boolean f10770;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        Rect f10771;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        boolean f10772;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        boolean f10773;

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        int f10774;

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        int f10775;

        /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
        boolean f10776;

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        int f10777;

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        int f10778;

        /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
        int f10779;

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        boolean f10780;

        /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
        int f10781;

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        int f10782;

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        boolean f10783;

        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        boolean f10784;

        /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
        boolean f10785;

        /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
        boolean f10786;

        /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
        boolean f10787;

        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        boolean f10788;

        /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
        int f10789;

        AbstractC3961(AbstractC3961 abstractC3961, C3957 c3957, Resources resources) {
            this.f10769 = false;
            this.f10772 = false;
            this.f10787 = true;
            this.f10779 = 0;
            this.f10781 = 0;
            this.f10755 = c3957;
            this.f10757 = resources != null ? resources : abstractC3961 != null ? abstractC3961.f10757 : null;
            int iM8667 = C3957.m8667(resources, abstractC3961 != null ? abstractC3961.f10759 : 0);
            this.f10759 = iM8667;
            if (abstractC3961 == null) {
                this.f10767 = new Drawable[10];
                this.f10768 = 0;
                return;
            }
            this.f10761 = abstractC3961.f10761;
            this.f10763 = abstractC3961.f10763;
            this.f10785 = true;
            this.f10786 = true;
            this.f10769 = abstractC3961.f10769;
            this.f10772 = abstractC3961.f10772;
            this.f10787 = abstractC3961.f10787;
            this.f10788 = abstractC3961.f10788;
            this.f10789 = abstractC3961.f10789;
            this.f10779 = abstractC3961.f10779;
            this.f10781 = abstractC3961.f10781;
            this.f10756 = abstractC3961.f10756;
            this.f10760 = abstractC3961.f10760;
            this.f10758 = abstractC3961.f10758;
            this.f10764 = abstractC3961.f10764;
            this.f10762 = abstractC3961.f10762;
            this.f10776 = abstractC3961.f10776;
            this.f10766 = abstractC3961.f10766;
            if (abstractC3961.f10759 == iM8667) {
                if (abstractC3961.f10770) {
                    this.f10771 = abstractC3961.f10771 != null ? new Rect(abstractC3961.f10771) : null;
                    this.f10770 = true;
                }
                if (abstractC3961.f10773) {
                    this.f10774 = abstractC3961.f10774;
                    this.f10775 = abstractC3961.f10775;
                    this.f10777 = abstractC3961.f10777;
                    this.f10778 = abstractC3961.f10778;
                    this.f10773 = true;
                }
            }
            if (abstractC3961.f10780) {
                this.f10782 = abstractC3961.f10782;
                this.f10780 = true;
            }
            if (abstractC3961.f10783) {
                this.f10784 = abstractC3961.f10784;
                this.f10783 = true;
            }
            Drawable[] drawableArr = abstractC3961.f10767;
            this.f10767 = new Drawable[drawableArr.length];
            this.f10768 = abstractC3961.f10768;
            SparseArray<Drawable.ConstantState> sparseArray = abstractC3961.f10765;
            if (sparseArray != null) {
                this.f10765 = sparseArray.clone();
            } else {
                this.f10765 = new SparseArray<>(this.f10768);
            }
            int i = this.f10768;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f10765.put(i2, constantState);
                    } else {
                        this.f10767[i2] = drawableArr[i2];
                    }
                }
            }
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private void m8677() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f10765;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    this.f10767[this.f10765.keyAt(i)] = m8678(this.f10765.valueAt(i).newDrawable(this.f10757));
                }
                this.f10765 = null;
            }
        }

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        private Drawable m8678(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                C4470.m10024(drawable, this.f10789);
            }
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setCallback(this.f10755);
            return drawableMutate;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i = this.f10768;
            Drawable[] drawableArr = this.f10767;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f10765.get(i2);
                    if (constantState != null && C3959.m8672(constantState)) {
                        return true;
                    }
                } else if (C4470.m10013(drawable)) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f10761 | this.f10763;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public final int m8679(Drawable drawable) {
            int i = this.f10768;
            if (i >= this.f10767.length) {
                mo8692(i, i + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f10755);
            this.f10767[i] = drawable;
            this.f10768++;
            this.f10763 = drawable.getChangingConfigurations() | this.f10763;
            m8693();
            this.f10771 = null;
            this.f10770 = false;
            this.f10773 = false;
            this.f10785 = false;
            return i;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final void m8680(Resources.Theme theme) {
            if (theme != null) {
                m8677();
                int i = this.f10768;
                Drawable[] drawableArr = this.f10767;
                for (int i2 = 0; i2 < i; i2++) {
                    Drawable drawable = drawableArr[i2];
                    if (drawable != null && C4470.m10013(drawable)) {
                        C4470.m10012(drawableArr[i2], theme);
                        this.f10763 |= drawableArr[i2].getChangingConfigurations();
                    }
                }
                m8700(C3959.m8674(theme));
            }
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public boolean m8681() {
            if (this.f10785) {
                return this.f10786;
            }
            m8677();
            this.f10785 = true;
            int i = this.f10768;
            Drawable[] drawableArr = this.f10767;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getConstantState() == null) {
                    this.f10786 = false;
                    return false;
                }
            }
            this.f10786 = true;
            return true;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        protected void m8682() {
            this.f10773 = true;
            m8677();
            int i = this.f10768;
            Drawable[] drawableArr = this.f10767;
            this.f10775 = -1;
            this.f10774 = -1;
            this.f10778 = 0;
            this.f10777 = 0;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f10774) {
                    this.f10774 = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f10775) {
                    this.f10775 = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f10777) {
                    this.f10777 = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f10778) {
                    this.f10778 = minimumHeight;
                }
            }
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final int m8683() {
            return this.f10767.length;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public final Drawable m8684(int i) {
            int iIndexOfKey;
            Drawable drawable = this.f10767[i];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f10765;
            if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i)) < 0) {
                return null;
            }
            Drawable drawableM8678 = m8678(this.f10765.valueAt(iIndexOfKey).newDrawable(this.f10757));
            this.f10767[i] = drawableM8678;
            this.f10765.removeAt(iIndexOfKey);
            if (this.f10765.size() == 0) {
                this.f10765 = null;
            }
            return drawableM8678;
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public final int m8685() {
            return this.f10768;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public final int m8686() {
            if (!this.f10773) {
                m8682();
            }
            return this.f10775;
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public final int m8687() {
            if (!this.f10773) {
                m8682();
            }
            return this.f10778;
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public final int m8688() {
            if (!this.f10773) {
                m8682();
            }
            return this.f10777;
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public final Rect m8689() {
            Rect rect = null;
            if (this.f10769) {
                return null;
            }
            Rect rect2 = this.f10771;
            if (rect2 != null || this.f10770) {
                return rect2;
            }
            m8677();
            Rect rect3 = new Rect();
            int i = this.f10768;
            Drawable[] drawableArr = this.f10767;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i3 = rect3.left;
                    if (i3 > rect.left) {
                        rect.left = i3;
                    }
                    int i4 = rect3.top;
                    if (i4 > rect.top) {
                        rect.top = i4;
                    }
                    int i5 = rect3.right;
                    if (i5 > rect.right) {
                        rect.right = i5;
                    }
                    int i6 = rect3.bottom;
                    if (i6 > rect.bottom) {
                        rect.bottom = i6;
                    }
                }
            }
            this.f10770 = true;
            this.f10771 = rect;
            return rect;
        }

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public final int m8690() {
            if (!this.f10773) {
                m8682();
            }
            return this.f10774;
        }

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        public final int m8691() {
            if (this.f10780) {
                return this.f10782;
            }
            m8677();
            int i = this.f10768;
            Drawable[] drawableArr = this.f10767;
            int opacity = i > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i2 = 1; i2 < i; i2++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i2].getOpacity());
            }
            this.f10782 = opacity;
            this.f10780 = true;
            return opacity;
        }

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        public void mo8692(int i, int i2) {
            Drawable[] drawableArr = new Drawable[i2];
            Drawable[] drawableArr2 = this.f10767;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i);
            }
            this.f10767 = drawableArr;
        }

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        void m8693() {
            this.f10780 = false;
            this.f10783 = false;
        }

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        public final boolean m8694() {
            return this.f10772;
        }

        /* JADX INFO: renamed from: ᴵ */
        abstract void mo8658();

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        public final void m8695(boolean z) {
            this.f10772 = z;
        }

        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        public final void m8696(int i) {
            this.f10779 = i;
        }

        /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
        public final void m8697(int i) {
            this.f10781 = i;
        }

        /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
        final boolean m8698(int i, int i2) {
            int i3 = this.f10768;
            Drawable[] drawableArr = this.f10767;
            boolean z = false;
            for (int i4 = 0; i4 < i3; i4++) {
                Drawable drawable = drawableArr[i4];
                if (drawable != null) {
                    boolean zM10024 = Build.VERSION.SDK_INT >= 23 ? C4470.m10024(drawable, i) : false;
                    if (i4 == i2) {
                        z = zM10024;
                    }
                }
            }
            this.f10789 = i;
            return z;
        }

        /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
        public final void m8699(boolean z) {
            this.f10769 = z;
        }

        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        final void m8700(Resources resources) {
            if (resources != null) {
                this.f10757 = resources;
                int iM8667 = C3957.m8667(resources, this.f10759);
                int i = this.f10759;
                this.f10759 = iM8667;
                if (i != iM8667) {
                    this.f10773 = false;
                    this.f10770 = false;
                }
            }
        }
    }

    C3957() {
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m8665(Drawable drawable) {
        if (this.f10752 == null) {
            this.f10752 = new C3960();
        }
        drawable.setCallback(this.f10752.m8676(drawable.getCallback()));
        try {
            if (this.f10741.f10779 <= 0 && this.f10746) {
                drawable.setAlpha(this.f10745);
            }
            AbstractC3961 abstractC3961 = this.f10741;
            if (abstractC3961.f10758) {
                drawable.setColorFilter(abstractC3961.f10760);
            } else {
                if (abstractC3961.f10776) {
                    C4470.m10026(drawable, abstractC3961.f10764);
                }
                AbstractC3961 abstractC39612 = this.f10741;
                if (abstractC39612.f10766) {
                    C4470.m10027(drawable, abstractC39612.f10762);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f10741.f10787);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            int i = Build.VERSION.SDK_INT;
            if (i >= 23) {
                C4470.m10024(drawable, C4470.m10017(this));
            }
            if (i >= 19) {
                C4470.m10021(drawable, this.f10741.f10756);
            }
            Rect rect = this.f10742;
            if (i >= 21 && rect != null) {
                C4470.m10023(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
            drawable.setCallback(this.f10752.m8675());
        } catch (Throwable th) {
            drawable.setCallback(this.f10752.m8675());
            throw th;
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private boolean m8666() {
        return isAutoMirrored() && C4470.m10017(this) == 1;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    static int m8667(Resources resources, int i) {
        if (resources != null) {
            i = resources.getDisplayMetrics().densityDpi;
        }
        if (i == 0) {
            return 160;
        }
        return i;
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f10741.m8680(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f10741.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f10743;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f10744;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f10745;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f10741.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f10741.m8681()) {
            return null;
        }
        this.f10741.f10761 = getChangingConfigurations();
        return this.f10741;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f10743;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f10742;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f10741.m8694()) {
            return this.f10741.m8686();
        }
        Drawable drawable = this.f10743;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f10741.m8694()) {
            return this.f10741.m8690();
        }
        Drawable drawable = this.f10743;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f10741.m8694()) {
            return this.f10741.m8687();
        }
        Drawable drawable = this.f10743;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f10741.m8694()) {
            return this.f10741.m8688();
        }
        Drawable drawable = this.f10743;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f10743;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f10741.m8691();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f10743;
        if (drawable != null) {
            C3959.m8673(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect rectM8689 = this.f10741.m8689();
        if (rectM8689 != null) {
            rect.set(rectM8689);
            padding = (rectM8689.right | ((rectM8689.left | rectM8689.top) | rectM8689.bottom)) != 0;
        } else {
            Drawable drawable = this.f10743;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (m8666()) {
            int i = rect.left;
            rect.left = rect.right;
            rect.right = i;
        }
        return padding;
    }

    public void invalidateDrawable(Drawable drawable) {
        AbstractC3961 abstractC3961 = this.f10741;
        if (abstractC3961 != null) {
            abstractC3961.m8693();
        }
        if (drawable != this.f10743 || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f10741.f10756;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z;
        Drawable drawable = this.f10744;
        boolean z2 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f10744 = null;
            z = true;
        } else {
            z = false;
        }
        Drawable drawable2 = this.f10743;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f10746) {
                this.f10743.setAlpha(this.f10745);
            }
        }
        if (this.f10751 != 0) {
            this.f10751 = 0L;
            z = true;
        }
        if (this.f10750 != 0) {
            this.f10750 = 0L;
        } else {
            z2 = z;
        }
        if (z2) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f10748 && super.mutate() == this) {
            AbstractC3961 abstractC3961Mo8644 = mo8644();
            abstractC3961Mo8644.mo8658();
            mo8645(abstractC3961Mo8644);
            this.f10748 = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f10744;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f10743;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        return this.f10741.m8698(i, m8669());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        Drawable drawable = this.f10744;
        if (drawable != null) {
            return drawable.setLevel(i);
        }
        Drawable drawable2 = this.f10743;
        if (drawable2 != null) {
            return drawable2.setLevel(i);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f10744;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f10743;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        if (drawable != this.f10743 || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f10746 && this.f10745 == i) {
            return;
        }
        this.f10746 = true;
        this.f10745 = i;
        Drawable drawable = this.f10743;
        if (drawable != null) {
            if (this.f10750 == 0) {
                drawable.setAlpha(i);
            } else {
                m8668(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        AbstractC3961 abstractC3961 = this.f10741;
        if (abstractC3961.f10756 != z) {
            abstractC3961.f10756 = z;
            Drawable drawable = this.f10743;
            if (drawable != null) {
                C4470.m10021(drawable, z);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        AbstractC3961 abstractC3961 = this.f10741;
        abstractC3961.f10758 = true;
        if (abstractC3961.f10760 != colorFilter) {
            abstractC3961.f10760 = colorFilter;
            Drawable drawable = this.f10743;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        AbstractC3961 abstractC3961 = this.f10741;
        if (abstractC3961.f10787 != z) {
            abstractC3961.f10787 = z;
            Drawable drawable = this.f10743;
            if (drawable != null) {
                drawable.setDither(z);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        Drawable drawable = this.f10743;
        if (drawable != null) {
            C4470.m10022(drawable, f, f2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        Rect rect = this.f10742;
        if (rect == null) {
            this.f10742 = new Rect(i, i2, i3, i4);
        } else {
            rect.set(i, i2, i3, i4);
        }
        Drawable drawable = this.f10743;
        if (drawable != null) {
            C4470.m10023(drawable, i, i2, i3, i4);
        }
    }

    @Override // android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTintList(ColorStateList colorStateList) {
        AbstractC3961 abstractC3961 = this.f10741;
        abstractC3961.f10776 = true;
        if (abstractC3961.f10764 != colorStateList) {
            abstractC3961.f10764 = colorStateList;
            C4470.m10026(this.f10743, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTintMode(PorterDuff.Mode mode) {
        AbstractC3961 abstractC3961 = this.f10741;
        abstractC3961.f10766 = true;
        if (abstractC3961.f10762 != mode) {
            abstractC3961.f10762 = mode;
            C4470.m10027(this.f10743, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.f10744;
        if (drawable != null) {
            drawable.setVisible(z, z2);
        }
        Drawable drawable2 = this.f10743;
        if (drawable2 != null) {
            drawable2.setVisible(z, z2);
        }
        return visible;
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f10743 || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m8668(boolean r14) {
        /*
            r13 = this;
            r0 = 1
            r13.f10746 = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f10743
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r8 = 0
            if (r3 == 0) goto L38
            long r9 = r13.f10750
            int r11 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r11 == 0) goto L3a
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L22
            int r9 = r13.f10745
            r3.setAlpha(r9)
            r13.f10750 = r6
            goto L3a
        L22:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r10 = (int) r9
            ʿ.ʿ$ʾ r9 = r13.f10741
            int r9 = r9.f10779
            int r10 = r10 / r9
            int r9 = 255 - r10
            int r10 = r13.f10745
            int r9 = r9 * r10
            int r9 = r9 / 255
            r3.setAlpha(r9)
            r3 = 1
            goto L3b
        L38:
            r13.f10750 = r6
        L3a:
            r3 = 0
        L3b:
            android.graphics.drawable.Drawable r9 = r13.f10744
            if (r9 == 0) goto L65
            long r10 = r13.f10751
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 == 0) goto L67
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L52
            r9.setVisible(r8, r8)
            r0 = 0
            r13.f10744 = r0
            r13.f10751 = r6
            goto L67
        L52:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            ʿ.ʿ$ʾ r4 = r13.f10741
            int r4 = r4.f10781
            int r3 = r3 / r4
            int r4 = r13.f10745
            int r3 = r3 * r4
            int r3 = r3 / 255
            r9.setAlpha(r3)
            goto L68
        L65:
            r13.f10751 = r6
        L67:
            r0 = r3
        L68:
            if (r14 == 0) goto L74
            if (r0 == 0) goto L74
            java.lang.Runnable r14 = r13.f10749
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p101.C3957.m8668(boolean):void");
    }

    /* JADX INFO: renamed from: ʼ */
    AbstractC3961 mo8644() {
        throw null;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    int m8669() {
        return this.f10747;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean m8670(int r10) {
        /*
            r9 = this;
            int r0 = r9.f10747
            r1 = 0
            if (r10 != r0) goto L6
            return r1
        L6:
            long r2 = android.os.SystemClock.uptimeMillis()
            ʿ.ʿ$ʾ r0 = r9.f10741
            int r0 = r0.f10781
            r4 = 0
            r5 = 0
            if (r0 <= 0) goto L2e
            android.graphics.drawable.Drawable r0 = r9.f10744
            if (r0 == 0) goto L1a
            r0.setVisible(r1, r1)
        L1a:
            android.graphics.drawable.Drawable r0 = r9.f10743
            if (r0 == 0) goto L29
            r9.f10744 = r0
            ʿ.ʿ$ʾ r0 = r9.f10741
            int r0 = r0.f10781
            long r0 = (long) r0
            long r0 = r0 + r2
            r9.f10751 = r0
            goto L35
        L29:
            r9.f10744 = r4
            r9.f10751 = r5
            goto L35
        L2e:
            android.graphics.drawable.Drawable r0 = r9.f10743
            if (r0 == 0) goto L35
            r0.setVisible(r1, r1)
        L35:
            if (r10 < 0) goto L55
            ʿ.ʿ$ʾ r0 = r9.f10741
            int r1 = r0.f10768
            if (r10 >= r1) goto L55
            android.graphics.drawable.Drawable r0 = r0.m8684(r10)
            r9.f10743 = r0
            r9.f10747 = r10
            if (r0 == 0) goto L5a
            ʿ.ʿ$ʾ r10 = r9.f10741
            int r10 = r10.f10779
            if (r10 <= 0) goto L51
            long r7 = (long) r10
            long r2 = r2 + r7
            r9.f10750 = r2
        L51:
            r9.m8665(r0)
            goto L5a
        L55:
            r9.f10743 = r4
            r10 = -1
            r9.f10747 = r10
        L5a:
            long r0 = r9.f10750
            r10 = 1
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 != 0) goto L67
            long r0 = r9.f10751
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 == 0) goto L79
        L67:
            java.lang.Runnable r0 = r9.f10749
            if (r0 != 0) goto L73
            ʿ.ʿ$ʻ r0 = new ʿ.ʿ$ʻ
            r0.<init>()
            r9.f10749 = r0
            goto L76
        L73:
            r9.unscheduleSelf(r0)
        L76:
            r9.m8668(r10)
        L79:
            r9.invalidateSelf()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p101.C3957.m8670(int):boolean");
    }

    /* JADX INFO: renamed from: ˉ */
    void mo8645(AbstractC3961 abstractC3961) {
        this.f10741 = abstractC3961;
        int i = this.f10747;
        if (i >= 0) {
            Drawable drawableM8684 = abstractC3961.m8684(i);
            this.f10743 = drawableM8684;
            if (drawableM8684 != null) {
                m8665(drawableM8684);
            }
        }
        this.f10744 = null;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final void m8671(Resources resources) {
        this.f10741.m8700(resources);
    }

    /* JADX INFO: renamed from: ʿ.ʿ$ʽ, reason: contains not printable characters */
    static class C3960 implements Drawable.Callback {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private Drawable.Callback f10754;

        C3960() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            Drawable.Callback callback = this.f10754;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f10754;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public Drawable.Callback m8675() {
            Drawable.Callback callback = this.f10754;
            this.f10754 = null;
            return callback;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public C3960 m8676(Drawable.Callback callback) {
            this.f10754 = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }
    }
}
