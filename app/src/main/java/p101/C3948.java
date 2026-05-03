package p101;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.widget.C0257;
import androidx.vectordrawable.graphics.drawable.C0887;
import androidx.vectordrawable.graphics.drawable.C0899;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p101.C3957;
import p101.C3964;
import p103.C4042;
import p115.C4134;
import p115.C4143;
import p135.C4413;
import p139.InterfaceC4450;

/* JADX INFO: renamed from: ʿ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedAPI"})
public class C3948 extends C3964 implements InterfaceC4450 {

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private C3951 f10727;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private AbstractC3955 f10728;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private int f10729;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private int f10730;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private boolean f10731;

    /* JADX INFO: renamed from: ʿ.ʽ$ʼ, reason: contains not printable characters */
    private static class C3950 extends AbstractC3955 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final Animatable f10732;

        C3950(Animatable animatable) {
            super();
            this.f10732 = animatable;
        }

        @Override // p101.C3948.AbstractC3955
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void mo8649() {
            this.f10732.start();
        }

        @Override // p101.C3948.AbstractC3955
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public void mo8650() {
            this.f10732.stop();
        }
    }

    /* JADX INFO: renamed from: ʿ.ʽ$ʽ, reason: contains not printable characters */
    static class C3951 extends C3964.C3965 {

        /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
        C4134<Long> f10733;

        /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
        C4143<Integer> f10734;

        C3951(C3951 c3951, C3948 c3948, Resources resources) {
            super(c3951, c3948, resources);
            if (c3951 != null) {
                this.f10733 = c3951.f10733;
                this.f10734 = c3951.f10734;
            } else {
                this.f10733 = new C4134<>();
                this.f10734 = new C4143<>();
            }
        }

        /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
        private static long m8651(int i, int i2) {
            return ((long) i2) | (((long) i) << 32);
        }

        @Override // p101.C3964.C3965, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C3948(this, null);
        }

        /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
        int m8652(int i, int i2, Drawable drawable, boolean z) {
            int iM8679 = super.m8679(drawable);
            long jM8651 = m8651(i, i2);
            long j = z ? 8589934592L : 0L;
            long j2 = iM8679;
            this.f10733.m9127(jM8651, Long.valueOf(j2 | j));
            if (z) {
                this.f10733.m9127(m8651(i2, i), Long.valueOf(4294967296L | j2 | j));
            }
            return iM8679;
        }

        /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
        int m8653(int i) {
            if (i < 0) {
                return 0;
            }
            return this.f10734.m9175(i, 0).intValue();
        }

        /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
        int m8654(int i, int i2) {
            return (int) this.f10733.m9131(m8651(i, i2), -1L).longValue();
        }

        /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
        int m8655(int[] iArr) {
            int iM8711 = super.m8711(iArr);
            return iM8711 >= 0 ? iM8711 : super.m8711(StateSet.WILD_CARD);
        }

        /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
        boolean m8656(int i, int i2) {
            return (this.f10733.m9131(m8651(i, i2), -1L).longValue() & 8589934592L) != 0;
        }

        /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
        boolean m8657(int i, int i2) {
            return (this.f10733.m9131(m8651(i, i2), -1L).longValue() & 4294967296L) != 0;
        }

        @Override // p101.C3964.C3965, p101.C3957.AbstractC3961
        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        void mo8658() {
            this.f10733 = this.f10733.clone();
            this.f10734 = this.f10734.clone();
        }

        /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
        int m8659(int[] iArr, Drawable drawable, int i) {
            int iM8712 = super.m8712(iArr, drawable);
            this.f10734.m9178(iM8712, Integer.valueOf(i));
            return iM8712;
        }

        @Override // p101.C3964.C3965, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C3948(this, resources);
        }
    }

    /* JADX INFO: renamed from: ʿ.ʽ$ʾ, reason: contains not printable characters */
    private static class C3952 extends AbstractC3955 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final C0887 f10735;

        C3952(C0887 c0887) {
            super();
            this.f10735 = c0887;
        }

        @Override // p101.C3948.AbstractC3955
        /* JADX INFO: renamed from: ʽ */
        public void mo8649() {
            this.f10735.start();
        }

        @Override // p101.C3948.AbstractC3955
        /* JADX INFO: renamed from: ʾ */
        public void mo8650() {
            this.f10735.stop();
        }
    }

    /* JADX INFO: renamed from: ʿ.ʽ$ʿ, reason: contains not printable characters */
    private static class C3953 extends AbstractC3955 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final ObjectAnimator f10736;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final boolean f10737;

        C3953(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            C3954 c3954 = new C3954(animationDrawable, z);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            if (Build.VERSION.SDK_INT >= 18) {
                objectAnimatorOfInt.setAutoCancel(true);
            }
            objectAnimatorOfInt.setDuration(c3954.m8662());
            objectAnimatorOfInt.setInterpolator(c3954);
            this.f10737 = z2;
            this.f10736 = objectAnimatorOfInt;
        }

        @Override // p101.C3948.AbstractC3955
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public boolean mo8660() {
            return this.f10737;
        }

        @Override // p101.C3948.AbstractC3955
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void mo8661() {
            this.f10736.reverse();
        }

        @Override // p101.C3948.AbstractC3955
        /* JADX INFO: renamed from: ʽ */
        public void mo8649() {
            this.f10736.start();
        }

        @Override // p101.C3948.AbstractC3955
        /* JADX INFO: renamed from: ʾ */
        public void mo8650() {
            this.f10736.cancel();
        }
    }

    /* JADX INFO: renamed from: ʿ.ʽ$ˆ, reason: contains not printable characters */
    private static class C3954 implements TimeInterpolator {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private int[] f10738;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private int f10739;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private int f10740;

        C3954(AnimationDrawable animationDrawable, boolean z) {
            m8663(animationDrawable, z);
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = (int) ((f * this.f10740) + 0.5f);
            int i2 = this.f10739;
            int[] iArr = this.f10738;
            int i3 = 0;
            while (i3 < i2) {
                int i4 = iArr[i3];
                if (i < i4) {
                    break;
                }
                i -= i4;
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.f10740 : 0.0f);
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int m8662() {
            return this.f10740;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int m8663(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f10739 = numberOfFrames;
            int[] iArr = this.f10738;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f10738 = new int[numberOfFrames];
            }
            int[] iArr2 = this.f10738;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.f10740 = i;
            return i;
        }
    }

    public C3948() {
        this(null, null);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public static C3948 m8637(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            C3948 c3948 = new C3948();
            c3948.m8648(context, resources, xmlPullParser, attributeSet, theme);
            return c3948;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private void m8638(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth) {
                if (xmlPullParser.getName().equals("item")) {
                    m8640(context, resources, xmlPullParser, attributeSet, theme);
                } else if (xmlPullParser.getName().equals("transition")) {
                    m8641(context, resources, xmlPullParser, attributeSet, theme);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private void m8639() {
        onStateChange(getState());
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private int m8640(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayM9859 = C4413.m9859(resources, theme, attributeSet, C4042.f10870);
        int resourceId = typedArrayM9859.getResourceId(C4042.f10871, 0);
        int resourceId2 = typedArrayM9859.getResourceId(C4042.f10872, -1);
        Drawable drawableM923 = resourceId2 > 0 ? C0257.m914().m923(context, resourceId2) : null;
        typedArrayM9859.recycle();
        int[] iArrM8710 = m8710(attributeSet);
        if (drawableM923 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            drawableM923 = xmlPullParser.getName().equals("vector") ? C0899.m3447(resources, xmlPullParser, attributeSet, theme) : Build.VERSION.SDK_INT >= 21 ? Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
        }
        if (drawableM923 != null) {
            return this.f10727.m8659(iArrM8710, drawableM923, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private int m8641(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayM9859 = C4413.m9859(resources, theme, attributeSet, C4042.f10873);
        int resourceId = typedArrayM9859.getResourceId(C4042.f10876, -1);
        int resourceId2 = typedArrayM9859.getResourceId(C4042.f10875, -1);
        int resourceId3 = typedArrayM9859.getResourceId(C4042.f10874, -1);
        Drawable drawableM923 = resourceId3 > 0 ? C0257.m914().m923(context, resourceId3) : null;
        boolean z = typedArrayM9859.getBoolean(C4042.f10877, false);
        typedArrayM9859.recycle();
        if (drawableM923 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            drawableM923 = xmlPullParser.getName().equals("animated-vector") ? C0887.m3412(context, resources, xmlPullParser, attributeSet, theme) : Build.VERSION.SDK_INT >= 21 ? Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
        }
        if (drawableM923 == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        }
        if (resourceId != -1 && resourceId2 != -1) {
            return this.f10727.m8652(resourceId, resourceId2, drawableM923, z);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private boolean m8642(int i) {
        int iM8669;
        int iM8654;
        AbstractC3955 c3950;
        AbstractC3955 abstractC3955 = this.f10728;
        if (abstractC3955 == null) {
            iM8669 = m8669();
        } else {
            if (i == this.f10729) {
                return true;
            }
            if (i == this.f10730 && abstractC3955.mo8660()) {
                abstractC3955.mo8661();
                this.f10729 = this.f10730;
                this.f10730 = i;
                return true;
            }
            iM8669 = this.f10729;
            abstractC3955.mo8650();
        }
        this.f10728 = null;
        this.f10730 = -1;
        this.f10729 = -1;
        C3951 c3951 = this.f10727;
        int iM8653 = c3951.m8653(iM8669);
        int iM86532 = c3951.m8653(i);
        if (iM86532 == 0 || iM8653 == 0 || (iM8654 = c3951.m8654(iM8653, iM86532)) < 0) {
            return false;
        }
        boolean zM8656 = c3951.m8656(iM8653, iM86532);
        m8670(iM8654);
        Object current = getCurrent();
        if (current instanceof AnimationDrawable) {
            c3950 = new C3953((AnimationDrawable) current, c3951.m8657(iM8653, iM86532), zM8656);
        } else {
            if (!(current instanceof C0887)) {
                if (current instanceof Animatable) {
                    c3950 = new C3950((Animatable) current);
                }
                return false;
            }
            c3950 = new C3952((C0887) current);
        }
        c3950.mo8649();
        this.f10728 = c3950;
        this.f10730 = iM8669;
        this.f10729 = i;
        return true;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private void m8643(TypedArray typedArray) {
        C3951 c3951 = this.f10727;
        if (Build.VERSION.SDK_INT >= 21) {
            c3951.f10761 |= typedArray.getChangingConfigurations();
        }
        c3951.m8699(typedArray.getBoolean(C4042.f10866, c3951.f10769));
        c3951.m8695(typedArray.getBoolean(C4042.f10867, c3951.f10772));
        c3951.m8696(typedArray.getInt(C4042.f10868, c3951.f10779));
        c3951.m8697(typedArray.getInt(C4042.f10869, c3951.f10781));
        setDither(typedArray.getBoolean(C4042.f10864, c3951.f10787));
    }

    @Override // p101.C3964, p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean canApplyTheme() {
        return super.canApplyTheme();
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void draw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getChangingConfigurations() {
        return super.getChangingConfigurations();
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getHotspotBounds(Rect rect) {
        super.getHotspotBounds(rect);
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicHeight() {
        return super.getIntrinsicHeight();
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicWidth() {
        return super.getIntrinsicWidth();
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getOutline(Outline outline) {
        super.getOutline(outline);
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean isAutoMirrored() {
        return super.isAutoMirrored();
    }

    @Override // p101.C3964, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        AbstractC3955 abstractC3955 = this.f10728;
        if (abstractC3955 != null) {
            abstractC3955.mo8650();
            this.f10728 = null;
            m8670(this.f10729);
            this.f10729 = -1;
            this.f10730 = -1;
        }
    }

    @Override // p101.C3964, p101.C3957, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f10731 && super.mutate() == this) {
            this.f10727.mo8658();
            this.f10731 = true;
        }
        return this;
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean onLayoutDirectionChanged(int i) {
        return super.onLayoutDirectionChanged(i);
    }

    @Override // p101.C3964, p101.C3957, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int iM8655 = this.f10727.m8655(iArr);
        boolean z = iM8655 != m8669() && (m8642(iM8655) || m8670(iM8655));
        Drawable current = getCurrent();
        return current != null ? z | current.setState(iArr) : z;
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        super.scheduleDrawable(drawable, runnable, j);
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAutoMirrored(boolean z) {
        super.setAutoMirrored(z);
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setDither(boolean z) {
        super.setDither(z);
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable, p139.InterfaceC4450
    public /* bridge */ /* synthetic */ void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable, p139.InterfaceC4450
    public /* bridge */ /* synthetic */ void setTintMode(PorterDuff.Mode mode) {
        super.setTintMode(mode);
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        AbstractC3955 abstractC3955 = this.f10728;
        if (abstractC3955 != null && (visible || z2)) {
            if (z) {
                abstractC3955.mo8649();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        super.unscheduleDrawable(drawable, runnable);
    }

    @Override // p101.C3964, p101.C3957
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    void mo8645(C3957.AbstractC3961 abstractC3961) {
        super.mo8645(abstractC3961);
        if (abstractC3961 instanceof C3951) {
            this.f10727 = (C3951) abstractC3961;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p101.C3964
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C3951 mo8644() {
        return new C3951(this.f10727, this, null);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public void m8648(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayM9859 = C4413.m9859(resources, theme, attributeSet, C4042.f10863);
        setVisible(typedArrayM9859.getBoolean(C4042.f10865, true), true);
        m8643(typedArrayM9859);
        m8671(resources);
        typedArrayM9859.recycle();
        m8638(context, resources, xmlPullParser, attributeSet, theme);
        m8639();
    }

    C3948(C3951 c3951, Resources resources) {
        super(null);
        this.f10729 = -1;
        this.f10730 = -1;
        mo8645(new C3951(c3951, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* JADX INFO: renamed from: ʿ.ʽ$ˈ, reason: contains not printable characters */
    private static abstract class AbstractC3955 {
        private AbstractC3955() {
        }

        /* JADX INFO: renamed from: ʻ */
        public boolean mo8660() {
            return false;
        }

        /* JADX INFO: renamed from: ʽ */
        public abstract void mo8649();

        /* JADX INFO: renamed from: ʾ */
        public abstract void mo8650();

        /* JADX INFO: renamed from: ʼ */
        public void mo8661() {
        }
    }
}
