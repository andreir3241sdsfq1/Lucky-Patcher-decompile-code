package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ToggleButton;
import p028.InterfaceC2475;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʼʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0221 extends ToggleButton implements InterfaceC2475 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C0326 f863;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C0191 f864;

    public C0221(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyleToggle);
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0326 c0326 = this.f863;
        if (c0326 != null) {
            c0326.m1098();
        }
        C0191 c0191 = this.f864;
        if (c0191 != null) {
            c0191.m708();
        }
    }

    @Override // p028.InterfaceC2475
    public ColorStateList getSupportBackgroundTintList() {
        C0326 c0326 = this.f863;
        if (c0326 != null) {
            return c0326.m1099();
        }
        return null;
    }

    @Override // p028.InterfaceC2475
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0326 c0326 = this.f863;
        if (c0326 != null) {
            return c0326.m1100();
        }
        return null;
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0326 c0326 = this.f863;
        if (c0326 != null) {
            c0326.m1102(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0326 c0326 = this.f863;
        if (c0326 != null) {
            c0326.m1103(i);
        }
    }

    @Override // p028.InterfaceC2475
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0326 c0326 = this.f863;
        if (c0326 != null) {
            c0326.m1105(colorStateList);
        }
    }

    @Override // p028.InterfaceC2475
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0326 c0326 = this.f863;
        if (c0326 != null) {
            c0326.m1106(mode);
        }
    }

    public C0221(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C0293.m1005(this, getContext());
        C0326 c0326 = new C0326(this);
        this.f863 = c0326;
        c0326.m1101(attributeSet, i);
        C0191 c0191 = new C0191(this);
        this.f864 = c0191;
        c0191.m718(attributeSet, i);
    }
}
