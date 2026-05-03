package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import p071.C2872;
import p071.C2879;

/* JADX INFO: renamed from: com.google.android.material.textfield.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1214 extends C2872 {

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private final RectF f4233;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private int f4234;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private final Paint f4235;

    C1214() {
        this(null);
    }

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    private void m4698(Canvas canvas) {
        if (m4702(getCallback())) {
            return;
        }
        canvas.restoreToCount(this.f4234);
    }

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    private void m4699(Canvas canvas) {
        Drawable.Callback callback = getCallback();
        if (!m4702(callback)) {
            m4700(canvas);
            return;
        }
        View view = (View) callback;
        if (view.getLayerType() != 2) {
            view.setLayerType(2, null);
        }
    }

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    private void m4700(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f4234 = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        } else {
            this.f4234 = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null, 31);
        }
    }

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    private void m4701() {
        this.f4235.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f4235.setColor(-1);
        this.f4235.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    private boolean m4702(Drawable.Callback callback) {
        return callback instanceof View;
    }

    @Override // p071.C2872, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        m4699(canvas);
        super.draw(canvas);
        canvas.drawRect(this.f4233, this.f4235);
        m4698(canvas);
    }

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    boolean m4703() {
        return !this.f4233.isEmpty();
    }

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    void m4704() {
        m4705(0.0f, 0.0f, 0.0f, 0.0f);
    }

    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    void m4705(float f, float f2, float f3, float f4) {
        RectF rectF = this.f4233;
        if (f == rectF.left && f2 == rectF.top && f3 == rectF.right && f4 == rectF.bottom) {
            return;
        }
        rectF.set(f, f2, f3, f4);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    void m4706(RectF rectF) {
        m4705(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    C1214(C2879 c2879) {
        super(c2879 == null ? new C2879() : c2879);
        this.f4235 = new Paint(1);
        m4701();
        this.f4233 = new RectF();
    }
}
