package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.widget.InterfaceC0568;
import p028.InterfaceC2475;

/* JADX INFO: renamed from: androidx.appcompat.widget.ᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0349 extends ImageView implements InterfaceC2475, InterfaceC0568 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C0326 f1191;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C0347 f1192;

    public C0349(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0326 c0326 = this.f1191;
        if (c0326 != null) {
            c0326.m1098();
        }
        C0347 c0347 = this.f1192;
        if (c0347 != null) {
            c0347.m1147();
        }
    }

    @Override // p028.InterfaceC2475
    public ColorStateList getSupportBackgroundTintList() {
        C0326 c0326 = this.f1191;
        if (c0326 != null) {
            return c0326.m1099();
        }
        return null;
    }

    @Override // p028.InterfaceC2475
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0326 c0326 = this.f1191;
        if (c0326 != null) {
            return c0326.m1100();
        }
        return null;
    }

    @Override // androidx.core.widget.InterfaceC0568
    public ColorStateList getSupportImageTintList() {
        C0347 c0347 = this.f1192;
        if (c0347 != null) {
            return c0347.m1148();
        }
        return null;
    }

    @Override // androidx.core.widget.InterfaceC0568
    public PorterDuff.Mode getSupportImageTintMode() {
        C0347 c0347 = this.f1192;
        if (c0347 != null) {
            return c0347.m1149();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f1192.m1150() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0326 c0326 = this.f1191;
        if (c0326 != null) {
            c0326.m1102(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0326 c0326 = this.f1191;
        if (c0326 != null) {
            c0326.m1103(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0347 c0347 = this.f1192;
        if (c0347 != null) {
            c0347.m1147();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        C0347 c0347 = this.f1192;
        if (c0347 != null) {
            c0347.m1147();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        C0347 c0347 = this.f1192;
        if (c0347 != null) {
            c0347.m1152(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0347 c0347 = this.f1192;
        if (c0347 != null) {
            c0347.m1147();
        }
    }

    @Override // p028.InterfaceC2475
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0326 c0326 = this.f1191;
        if (c0326 != null) {
            c0326.m1105(colorStateList);
        }
    }

    @Override // p028.InterfaceC2475
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0326 c0326 = this.f1191;
        if (c0326 != null) {
            c0326.m1106(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC0568
    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0347 c0347 = this.f1192;
        if (c0347 != null) {
            c0347.m1153(colorStateList);
        }
    }

    @Override // androidx.core.widget.InterfaceC0568
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0347 c0347 = this.f1192;
        if (c0347 != null) {
            c0347.m1154(mode);
        }
    }

    public C0349(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C0349(Context context, AttributeSet attributeSet, int i) {
        super(C0295.m1012(context), attributeSet, i);
        C0293.m1005(this, getContext());
        C0326 c0326 = new C0326(this);
        this.f1191 = c0326;
        c0326.m1101(attributeSet, i);
        C0347 c0347 = new C0347(this);
        this.f1192 = c0347;
        c0347.m1151(attributeSet, i);
    }
}
