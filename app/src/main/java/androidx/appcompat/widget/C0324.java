package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import androidx.core.widget.C0563;
import p028.InterfaceC2475;
import p052.C2785;
import p078.C2966;

/* JADX INFO: renamed from: androidx.appcompat.widget.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0324 extends AutoCompleteTextView implements InterfaceC2475 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static final int[] f1144 = {R.attr.popupBackground};

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C0326 f1145;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C0191 f1146;

    public C0324(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2785.f7727);
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0326 c0326 = this.f1145;
        if (c0326 != null) {
            c0326.m1098();
        }
        C0191 c0191 = this.f1146;
        if (c0191 != null) {
            c0191.m708();
        }
    }

    @Override // p028.InterfaceC2475
    public ColorStateList getSupportBackgroundTintList() {
        C0326 c0326 = this.f1145;
        if (c0326 != null) {
            return c0326.m1099();
        }
        return null;
    }

    @Override // p028.InterfaceC2475
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0326 c0326 = this.f1145;
        if (c0326 != null) {
            return c0326.m1100();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return C0341.m1140(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0326 c0326 = this.f1145;
        if (c0326 != null) {
            c0326.m1102(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0326 c0326 = this.f1145;
        if (c0326 != null) {
            c0326.m1103(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0563.m1709(this, callback));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(C2966.m7943(getContext(), i));
    }

    @Override // p028.InterfaceC2475
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0326 c0326 = this.f1145;
        if (c0326 != null) {
            c0326.m1105(colorStateList);
        }
    }

    @Override // p028.InterfaceC2475
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0326 c0326 = this.f1145;
        if (c0326 != null) {
            c0326.m1106(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0191 c0191 = this.f1146;
        if (c0191 != null) {
            c0191.m722(context, i);
        }
    }

    public C0324(Context context, AttributeSet attributeSet, int i) {
        super(C0295.m1012(context), attributeSet, i);
        C0293.m1005(this, getContext());
        C0298 c0298M1016 = C0298.m1016(getContext(), attributeSet, f1144, i, 0);
        if (c0298M1016.m1035(0)) {
            setDropDownBackgroundDrawable(c0298M1016.m1023(0));
        }
        c0298M1016.m1036();
        C0326 c0326 = new C0326(this);
        this.f1145 = c0326;
        c0326.m1101(attributeSet, i);
        C0191 c0191 = new C0191(this);
        this.f1146 = c0191;
        c0191.m718(attributeSet, i);
        c0191.m708();
    }
}
