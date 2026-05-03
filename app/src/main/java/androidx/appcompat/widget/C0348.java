package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import p028.C2377;
import p052.C2794;
import p139.C4470;

/* JADX INFO: renamed from: androidx.appcompat.widget.ᐧᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0348 extends C0355 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final SeekBar f1185;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private Drawable f1186;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private ColorStateList f1187;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private PorterDuff.Mode f1188;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private boolean f1189;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f1190;

    C0348(SeekBar seekBar) {
        super(seekBar);
        this.f1187 = null;
        this.f1188 = null;
        this.f1189 = false;
        this.f1190 = false;
        this.f1185 = seekBar;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private void m1155() {
        Drawable drawable = this.f1186;
        if (drawable != null) {
            if (this.f1189 || this.f1190) {
                Drawable drawableM10029 = C4470.m10029(drawable.mutate());
                this.f1186 = drawableM10029;
                if (this.f1189) {
                    C4470.m10026(drawableM10029, this.f1187);
                }
                if (this.f1190) {
                    C4470.m10027(this.f1186, this.f1188);
                }
                if (this.f1186.isStateful()) {
                    this.f1186.setState(this.f1185.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.C0355
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    void mo1156(AttributeSet attributeSet, int i) {
        super.mo1156(attributeSet, i);
        Context context = this.f1185.getContext();
        int[] iArr = C2794.f8136;
        C0298 c0298M1016 = C0298.m1016(context, attributeSet, iArr, i, 0);
        SeekBar seekBar = this.f1185;
        C2377.m6313(seekBar, seekBar.getContext(), iArr, attributeSet, c0298M1016.m1034(), i, 0);
        Drawable drawableM1024 = c0298M1016.m1024(C2794.f8122);
        if (drawableM1024 != null) {
            this.f1185.setThumb(drawableM1024);
        }
        m1160(c0298M1016.m1023(C2794.f8138));
        int i2 = C2794.f7891;
        if (c0298M1016.m1035(i2)) {
            this.f1188 = C0224.m818(c0298M1016.m1027(i2, -1), this.f1188);
            this.f1190 = true;
        }
        int i3 = C2794.f7890;
        if (c0298M1016.m1035(i3)) {
            this.f1187 = c0298M1016.m1019(i3);
            this.f1189 = true;
        }
        c0298M1016.m1036();
        m1155();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    void m1157(Canvas canvas) {
        if (this.f1186 != null) {
            int max = this.f1185.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f1186.getIntrinsicWidth();
                int intrinsicHeight = this.f1186.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f1186.setBounds(-i, -i2, i, i2);
                float width = ((this.f1185.getWidth() - this.f1185.getPaddingLeft()) - this.f1185.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f1185.getPaddingLeft(), this.f1185.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.f1186.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    void m1158() {
        Drawable drawable = this.f1186;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1185.getDrawableState())) {
            this.f1185.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    void m1159() {
        Drawable drawable = this.f1186;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    void m1160(Drawable drawable) {
        Drawable drawable2 = this.f1186;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1186 = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1185);
            C4470.m10024(drawable, C2377.m6297(this.f1185));
            if (drawable.isStateful()) {
                drawable.setState(this.f1185.getDrawableState());
            }
            m1155();
        }
        this.f1185.invalidate();
    }
}
