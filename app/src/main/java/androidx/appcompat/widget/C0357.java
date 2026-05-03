package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.RadioButton;
import androidx.core.widget.InterfaceC0561;
import p028.InterfaceC2475;
import p052.C2785;
import p078.C2966;

/* JADX INFO: renamed from: androidx.appcompat.widget.ⁱ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0357 extends RadioButton implements InterfaceC0561, InterfaceC2475 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C0334 f1203;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C0326 f1204;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final C0191 f1205;

    public C0357(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2785.f7709);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0326 c0326 = this.f1204;
        if (c0326 != null) {
            c0326.m1098();
        }
        C0191 c0191 = this.f1205;
        if (c0191 != null) {
            c0191.m708();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        C0334 c0334 = this.f1203;
        return c0334 != null ? c0334.m1112(compoundPaddingLeft) : compoundPaddingLeft;
    }

    @Override // p028.InterfaceC2475
    public ColorStateList getSupportBackgroundTintList() {
        C0326 c0326 = this.f1204;
        if (c0326 != null) {
            return c0326.m1099();
        }
        return null;
    }

    @Override // p028.InterfaceC2475
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0326 c0326 = this.f1204;
        if (c0326 != null) {
            return c0326.m1100();
        }
        return null;
    }

    @Override // androidx.core.widget.InterfaceC0561
    public ColorStateList getSupportButtonTintList() {
        C0334 c0334 = this.f1203;
        if (c0334 != null) {
            return c0334.m1113();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C0334 c0334 = this.f1203;
        if (c0334 != null) {
            return c0334.m1114();
        }
        return null;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0326 c0326 = this.f1204;
        if (c0326 != null) {
            c0326.m1102(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0326 c0326 = this.f1204;
        if (c0326 != null) {
            c0326.m1103(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C0334 c0334 = this.f1203;
        if (c0334 != null) {
            c0334.m1116();
        }
    }

    @Override // p028.InterfaceC2475
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0326 c0326 = this.f1204;
        if (c0326 != null) {
            c0326.m1105(colorStateList);
        }
    }

    @Override // p028.InterfaceC2475
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0326 c0326 = this.f1204;
        if (c0326 != null) {
            c0326.m1106(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC0561
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C0334 c0334 = this.f1203;
        if (c0334 != null) {
            c0334.m1117(colorStateList);
        }
    }

    @Override // androidx.core.widget.InterfaceC0561
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C0334 c0334 = this.f1203;
        if (c0334 != null) {
            c0334.m1118(mode);
        }
    }

    public C0357(Context context, AttributeSet attributeSet, int i) {
        super(C0295.m1012(context), attributeSet, i);
        C0293.m1005(this, getContext());
        C0334 c0334 = new C0334(this);
        this.f1203 = c0334;
        c0334.m1115(attributeSet, i);
        C0326 c0326 = new C0326(this);
        this.f1204 = c0326;
        c0326.m1101(attributeSet, i);
        C0191 c0191 = new C0191(this);
        this.f1205 = c0191;
        c0191.m718(attributeSet, i);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(C2966.m7943(getContext(), i));
    }
}
