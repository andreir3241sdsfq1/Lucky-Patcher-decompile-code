package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import p028.C2377;
import p028.C2426;
import p028.InterfaceC2368;
import p053.C2804;
import p053.C2805;

/* JADX INFO: renamed from: com.google.android.material.internal.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1157 extends FrameLayout {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    Drawable f4037;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    Rect f4038;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private Rect f4039;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private boolean f4040;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean f4041;

    /* JADX INFO: renamed from: com.google.android.material.internal.ˏ$ʻ, reason: contains not printable characters */
    class C1158 implements InterfaceC2368 {
        C1158() {
        }

        @Override // p028.InterfaceC2368
        /* JADX INFO: renamed from: ʻ */
        public C2426 mo271(View view, C2426 c2426) {
            C1157 c1157 = C1157.this;
            if (c1157.f4038 == null) {
                c1157.f4038 = new Rect();
            }
            C1157.this.f4038.set(c2426.m6480(), c2426.m6482(), c2426.m6481(), c2426.m6479());
            C1157.this.mo4524(c2426);
            C1157.this.setWillNotDraw(!c2426.m6483() || C1157.this.f4037 == null);
            C2377.m6306(C1157.this);
            return c2426.m6476();
        }
    }

    public C1157(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f4038 == null || this.f4037 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.f4040) {
            this.f4039.set(0, 0, width, this.f4038.top);
            this.f4037.setBounds(this.f4039);
            this.f4037.draw(canvas);
        }
        if (this.f4041) {
            this.f4039.set(0, height - this.f4038.bottom, width, height);
            this.f4037.setBounds(this.f4039);
            this.f4037.draw(canvas);
        }
        Rect rect = this.f4039;
        Rect rect2 = this.f4038;
        rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
        this.f4037.setBounds(this.f4039);
        this.f4037.draw(canvas);
        Rect rect3 = this.f4039;
        Rect rect4 = this.f4038;
        rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
        this.f4037.setBounds(this.f4039);
        this.f4037.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f4037;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f4037;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z) {
        this.f4041 = z;
    }

    public void setDrawTopInsetForeground(boolean z) {
        this.f4040 = z;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.f4037 = drawable;
    }

    public C1157(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4039 = new Rect();
        this.f4040 = true;
        this.f4041 = true;
        TypedArray typedArrayM4559 = C1170.m4559(context, attributeSet, C2805.f8564, i, C2804.f8323, new int[0]);
        this.f4037 = typedArrayM4559.getDrawable(C2805.f8565);
        typedArrayM4559.recycle();
        setWillNotDraw(true);
        C2377.m6328(this, new C1158());
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected void mo4524(C2426 c2426) {
    }
}
