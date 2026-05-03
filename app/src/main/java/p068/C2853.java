package p068;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.util.Log;
import p053.C2805;
import p135.C4405;

/* JADX INFO: renamed from: ʽٴ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2853 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final ColorStateList f8782;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public final ColorStateList f8783;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final ColorStateList f8784;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public final ColorStateList f8785;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public final String f8786;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public final int f8787;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public final int f8788;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public final boolean f8789;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final float f8790;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final float f8791;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final float f8792;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final boolean f8793;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public final float f8794;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public float f8795;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private final int f8796;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private boolean f8797 = false;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private Typeface f8798;

    /* JADX INFO: renamed from: ʽٴ.ʾ$ʻ, reason: contains not printable characters */
    class C2854 extends C4405.AbstractC4406 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ AbstractC2857 f8799;

        C2854(AbstractC2857 abstractC2857) {
            this.f8799 = abstractC2857;
        }

        @Override // p135.C4405.AbstractC4406
        /* JADX INFO: renamed from: ʾ */
        public void mo731(int i) {
            C2853.this.f8797 = true;
            this.f8799.mo3951(i);
        }

        @Override // p135.C4405.AbstractC4406
        /* JADX INFO: renamed from: ʿ */
        public void mo732(Typeface typeface) {
            C2853 c2853 = C2853.this;
            c2853.f8798 = Typeface.create(typeface, c2853.f8787);
            C2853.this.f8797 = true;
            this.f8799.mo3952(C2853.this.f8798, false);
        }
    }

    /* JADX INFO: renamed from: ʽٴ.ʾ$ʼ, reason: contains not printable characters */
    class C2855 extends AbstractC2857 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ TextPaint f8801;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ AbstractC2857 f8802;

        C2855(TextPaint textPaint, AbstractC2857 abstractC2857) {
            this.f8801 = textPaint;
            this.f8802 = abstractC2857;
        }

        @Override // p068.AbstractC2857
        /* JADX INFO: renamed from: ʻ */
        public void mo3951(int i) {
            this.f8802.mo3951(i);
        }

        @Override // p068.AbstractC2857
        /* JADX INFO: renamed from: ʼ */
        public void mo3952(Typeface typeface, boolean z) {
            C2853.this.m7612(this.f8801, typeface);
            this.f8802.mo3952(typeface, z);
        }
    }

    public C2853(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, C2805.f8604);
        this.f8795 = typedArrayObtainStyledAttributes.getDimension(C2805.f8605, 0.0f);
        this.f8782 = C2852.m7593(context, typedArrayObtainStyledAttributes, C2805.f8608);
        this.f8783 = C2852.m7593(context, typedArrayObtainStyledAttributes, C2805.f8610);
        this.f8784 = C2852.m7593(context, typedArrayObtainStyledAttributes, C2805.f8611);
        this.f8787 = typedArrayObtainStyledAttributes.getInt(C2805.f8607, 0);
        this.f8788 = typedArrayObtainStyledAttributes.getInt(C2805.f8606, 1);
        int iM7597 = C2852.m7597(typedArrayObtainStyledAttributes, C2805.f8617, C2805.f8616);
        this.f8796 = typedArrayObtainStyledAttributes.getResourceId(iM7597, 0);
        this.f8786 = typedArrayObtainStyledAttributes.getString(iM7597);
        this.f8789 = typedArrayObtainStyledAttributes.getBoolean(C2805.f8618, false);
        this.f8785 = C2852.m7593(context, typedArrayObtainStyledAttributes, C2805.f8612);
        this.f8790 = typedArrayObtainStyledAttributes.getFloat(C2805.f8613, 0.0f);
        this.f8791 = typedArrayObtainStyledAttributes.getFloat(C2805.f8614, 0.0f);
        this.f8792 = typedArrayObtainStyledAttributes.getFloat(C2805.f8615, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        if (Build.VERSION.SDK_INT < 21) {
            this.f8793 = false;
            this.f8794 = 0.0f;
            return;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i, C2805.f8504);
        int i2 = C2805.f8505;
        this.f8793 = typedArrayObtainStyledAttributes2.hasValue(i2);
        this.f8794 = typedArrayObtainStyledAttributes2.getFloat(i2, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m7604() {
        String str;
        if (this.f8798 == null && (str = this.f8786) != null) {
            this.f8798 = Typeface.create(str, this.f8787);
        }
        if (this.f8798 == null) {
            int i = this.f8788;
            if (i == 1) {
                this.f8798 = Typeface.SANS_SERIF;
            } else if (i == 2) {
                this.f8798 = Typeface.SERIF;
            } else if (i != 3) {
                this.f8798 = Typeface.DEFAULT;
            } else {
                this.f8798 = Typeface.MONOSPACE;
            }
            this.f8798 = Typeface.create(this.f8798, this.f8787);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean m7605(Context context) {
        if (C2856.m7613()) {
            return true;
        }
        int i = this.f8796;
        return (i != 0 ? C4405.m9835(context, i) : null) != null;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public Typeface m7606() {
        m7604();
        return this.f8798;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public Typeface m7607(Context context) {
        if (this.f8797) {
            return this.f8798;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM9837 = C4405.m9837(context, this.f8796);
                this.f8798 = typefaceM9837;
                if (typefaceM9837 != null) {
                    this.f8798 = Typeface.create(typefaceM9837, this.f8787);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e) {
                Log.d("TextAppearance", "Error loading font " + this.f8786, e);
            }
        }
        m7604();
        this.f8797 = true;
        return this.f8798;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m7608(Context context, TextPaint textPaint, AbstractC2857 abstractC2857) {
        m7612(textPaint, m7606());
        m7609(context, new C2855(textPaint, abstractC2857));
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m7609(Context context, AbstractC2857 abstractC2857) {
        if (m7605(context)) {
            m7607(context);
        } else {
            m7604();
        }
        int i = this.f8796;
        if (i == 0) {
            this.f8797 = true;
        }
        if (this.f8797) {
            abstractC2857.mo3952(this.f8798, true);
            return;
        }
        try {
            C4405.m9839(context, i, new C2854(abstractC2857), null);
        } catch (Resources.NotFoundException unused) {
            this.f8797 = true;
            abstractC2857.mo3951(1);
        } catch (Exception e) {
            Log.d("TextAppearance", "Error loading font " + this.f8786, e);
            this.f8797 = true;
            abstractC2857.mo3951(-3);
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m7610(Context context, TextPaint textPaint, AbstractC2857 abstractC2857) {
        m7611(context, textPaint, abstractC2857);
        ColorStateList colorStateList = this.f8782;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f = this.f8792;
        float f2 = this.f8790;
        float f3 = this.f8791;
        ColorStateList colorStateList2 = this.f8785;
        textPaint.setShadowLayer(f, f2, f3, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m7611(Context context, TextPaint textPaint, AbstractC2857 abstractC2857) {
        if (m7605(context)) {
            m7612(textPaint, m7607(context));
        } else {
            m7608(context, textPaint, abstractC2857);
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m7612(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int style = (typeface.getStyle() ^ (-1)) & this.f8787;
        textPaint.setFakeBoldText((style & 1) != 0);
        textPaint.setTextSkewX((style & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f8795);
        if (Build.VERSION.SDK_INT < 21 || !this.f8793) {
            return;
        }
        textPaint.setLetterSpacing(this.f8794);
    }
}
