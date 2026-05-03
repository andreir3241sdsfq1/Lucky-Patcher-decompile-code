package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p115.C4129;
import p135.C4413;
import p139.C4470;

/* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0887 extends AbstractC0898 implements Animatable {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private C0889 f3134;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private Context f3135;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private ArgbEvaluator f3136;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private Animator.AnimatorListener f3137;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    ArrayList<Object> f3138;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    final Drawable.Callback f3139;

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.ˆ$ʻ, reason: contains not printable characters */
    class C0888 implements Drawable.Callback {
        C0888() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            C0887.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            C0887.this.scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            C0887.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.ˆ$ʼ, reason: contains not printable characters */
    private static class C0889 extends Drawable.ConstantState {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f3141;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        C0899 f3142;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        AnimatorSet f3143;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        ArrayList<Animator> f3144;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        C4129<Animator, String> f3145;

        public C0889(Context context, C0889 c0889, Drawable.Callback callback, Resources resources) {
            if (c0889 != null) {
                this.f3141 = c0889.f3141;
                C0899 c0899 = c0889.f3142;
                if (c0899 != null) {
                    Drawable.ConstantState constantState = c0899.getConstantState();
                    if (resources != null) {
                        this.f3142 = (C0899) constantState.newDrawable(resources);
                    } else {
                        this.f3142 = (C0899) constantState.newDrawable();
                    }
                    C0899 c08992 = (C0899) this.f3142.mutate();
                    this.f3142 = c08992;
                    c08992.setCallback(callback);
                    this.f3142.setBounds(c0889.f3142.getBounds());
                    this.f3142.m3453(false);
                }
                ArrayList<Animator> arrayList = c0889.f3144;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f3144 = new ArrayList<>(size);
                    this.f3145 = new C4129<>(size);
                    for (int i = 0; i < size; i++) {
                        Animator animator = c0889.f3144.get(i);
                        Animator animatorClone = animator.clone();
                        String str = c0889.f3145.get(animator);
                        animatorClone.setTarget(this.f3142.m3452(str));
                        this.f3144.add(animatorClone);
                        this.f3145.put(animatorClone, str);
                    }
                    m3415();
                }
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f3141;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void m3415() {
            if (this.f3143 == null) {
                this.f3143 = new AnimatorSet();
            }
            this.f3143.playTogether(this.f3144);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    C0887() {
        this(null, null, null);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static C0887 m3412(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C0887 c0887 = new C0887(context);
        c0887.inflate(resources, xmlPullParser, attributeSet, theme);
        return c0887;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m3413(String str, Animator animator) {
        animator.setTarget(this.f3134.f3142.m3452(str));
        if (Build.VERSION.SDK_INT < 21) {
            m3414(animator);
        }
        C0889 c0889 = this.f3134;
        if (c0889.f3144 == null) {
            c0889.f3144 = new ArrayList<>();
            this.f3134.f3145 = new C4129<>();
        }
        this.f3134.f3144.add(animator);
        this.f3134.f3145.put(animator, str);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m3414(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i = 0; i < childAnimations.size(); i++) {
                m3414(childAnimations.get(i));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if ("fillColor".equals(propertyName) || "strokeColor".equals(propertyName)) {
                if (this.f3136 == null) {
                    this.f3136 = new ArgbEvaluator();
                }
                objectAnimator.setEvaluator(this.f3136);
            }
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            C4470.m10012(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            return C4470.m10013(drawable);
        }
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f3134.f3142.draw(canvas);
        if (this.f3134.f3143.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f3151;
        return drawable != null ? C4470.m10015(drawable) : this.f3134.f3142.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f3151;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f3134.f3141;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f3151;
        return drawable != null ? C4470.m10016(drawable) : this.f3134.f3142.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f3151 == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new C0890(this.f3151.getConstantState());
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f3151;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f3134.f3142.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f3151;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f3134.f3142.getIntrinsicWidth();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f3151;
        return drawable != null ? drawable.getOpacity() : this.f3134.f3142.getOpacity();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            C4470.m10018(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayM9859 = C4413.m9859(resources, theme, attributeSet, C0882.f3126);
                    int resourceId = typedArrayM9859.getResourceId(0, 0);
                    if (resourceId != 0) {
                        C0899 c0899M3446 = C0899.m3446(resources, resourceId, theme);
                        c0899M3446.m3453(false);
                        c0899M3446.setCallback(this.f3139);
                        C0899 c0899 = this.f3134.f3142;
                        if (c0899 != null) {
                            c0899.setCallback(null);
                        }
                        this.f3134.f3142 = c0899M3446;
                    }
                    typedArrayM9859.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, C0882.f3127);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f3135;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        m3413(string, C0894.m3428(context, resourceId2));
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f3134.m3415();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f3151;
        return drawable != null ? C4470.m10019(drawable) : this.f3134.f3142.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f3151;
        return drawable != null ? C0883.m3408(drawable).isRunning() : this.f3134.f3143.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f3151;
        return drawable != null ? drawable.isStateful() : this.f3134.f3142.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f3134.f3142.setBounds(rect);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        Drawable drawable = this.f3151;
        return drawable != null ? drawable.setLevel(i) : this.f3134.f3142.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f3151;
        return drawable != null ? drawable.setState(iArr) : this.f3134.f3142.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.f3134.f3142.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            C4470.m10021(drawable, z);
        } else {
            this.f3134.f3142.setAutoMirrored(z);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC0898, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTint(int i) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            C4470.m10025(drawable, i);
        } else {
            this.f3134.f3142.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            C4470.m10026(drawable, colorStateList);
        } else {
            this.f3134.f3142.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            C4470.m10027(drawable, mode);
        } else {
            this.f3134.f3142.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.f3134.f3142.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            C0883.m3408(drawable).start();
        } else {
            if (this.f3134.f3143.isStarted()) {
                return;
            }
            this.f3134.f3143.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            C0883.m3408(drawable).stop();
        } else {
            this.f3134.f3143.end();
        }
    }

    private C0887(Context context) {
        this(context, null, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f3151;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f3134.f3142.setColorFilter(colorFilter);
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.ˆ$ʽ, reason: contains not printable characters */
    private static class C0890 extends Drawable.ConstantState {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final Drawable.ConstantState f3146;

        public C0890(Drawable.ConstantState constantState) {
            this.f3146 = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f3146.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f3146.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C0887 c0887 = new C0887();
            Drawable drawableNewDrawable = this.f3146.newDrawable();
            c0887.f3151 = drawableNewDrawable;
            drawableNewDrawable.setCallback(c0887.f3139);
            return c0887;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C0887 c0887 = new C0887();
            Drawable drawableNewDrawable = this.f3146.newDrawable(resources);
            c0887.f3151 = drawableNewDrawable;
            drawableNewDrawable.setCallback(c0887.f3139);
            return c0887;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C0887 c0887 = new C0887();
            Drawable drawableNewDrawable = this.f3146.newDrawable(resources, theme);
            c0887.f3151 = drawableNewDrawable;
            drawableNewDrawable.setCallback(c0887.f3139);
            return c0887;
        }
    }

    private C0887(Context context, C0889 c0889, Resources resources) {
        this.f3136 = null;
        this.f3137 = null;
        this.f3138 = null;
        C0888 c0888 = new C0888();
        this.f3139 = c0888;
        this.f3135 = context;
        if (c0889 != null) {
            this.f3134 = c0889;
        } else {
            this.f3134 = new C0889(context, c0889, c0888, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
