package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.core.widget.C0550;
import androidx.core.widget.C0563;
import p028.C2377;
import p028.C2473;
import p028.InterfaceC2452;
import p028.InterfaceC2475;
import p052.C2785;
import p082.C2988;
import p082.C2990;

/* JADX INFO: renamed from: androidx.appcompat.widget.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0339 extends EditText implements InterfaceC2475, InterfaceC2452 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C0326 f1175;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C0191 f1176;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final C0354 f1177;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final C0550 f1178;

    public C0339(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2785.f7699);
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0326 c0326 = this.f1175;
        if (c0326 != null) {
            c0326.m1098();
        }
        C0191 c0191 = this.f1176;
        if (c0191 != null) {
            c0191.m708();
        }
    }

    @Override // p028.InterfaceC2475
    public ColorStateList getSupportBackgroundTintList() {
        C0326 c0326 = this.f1175;
        if (c0326 != null) {
            return c0326.m1099();
        }
        return null;
    }

    @Override // p028.InterfaceC2475
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0326 c0326 = this.f1175;
        if (c0326 != null) {
            return c0326.m1100();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C0354 c0354;
        return (Build.VERSION.SDK_INT >= 28 || (c0354 = this.f1177) == null) ? super.getTextClassifier() : c0354.m1165();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f1176.m724(this, inputConnectionOnCreateInputConnection, editorInfo);
        InputConnection inputConnectionM1140 = C0341.m1140(inputConnectionOnCreateInputConnection, editorInfo, this);
        String[] strArrM6341 = C2377.m6341(this);
        if (inputConnectionM1140 == null || strArrM6341 == null) {
            return inputConnectionM1140;
        }
        C2988.m7980(editorInfo, strArrM6341);
        return C2990.m7986(inputConnectionM1140, editorInfo, C0363.m1176(this));
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        if (C0363.m1177(this, dragEvent)) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (C0363.m1178(this, i)) {
            return true;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0326 c0326 = this.f1175;
        if (c0326 != null) {
            c0326.m1102(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0326 c0326 = this.f1175;
        if (c0326 != null) {
            c0326.m1103(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0563.m1709(this, callback));
    }

    @Override // p028.InterfaceC2475
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0326 c0326 = this.f1175;
        if (c0326 != null) {
            c0326.m1105(colorStateList);
        }
    }

    @Override // p028.InterfaceC2475
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0326 c0326 = this.f1175;
        if (c0326 != null) {
            c0326.m1106(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0191 c0191 = this.f1176;
        if (c0191 != null) {
            c0191.m722(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C0354 c0354;
        if (Build.VERSION.SDK_INT >= 28 || (c0354 = this.f1177) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c0354.m1166(textClassifier);
        }
    }

    @Override // p028.InterfaceC2452
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public C2473 mo1138(C2473 c2473) {
        return this.f1178.mo1683(this, c2473);
    }

    public C0339(Context context, AttributeSet attributeSet, int i) {
        super(C0295.m1012(context), attributeSet, i);
        C0293.m1005(this, getContext());
        C0326 c0326 = new C0326(this);
        this.f1175 = c0326;
        c0326.m1101(attributeSet, i);
        C0191 c0191 = new C0191(this);
        this.f1176 = c0191;
        c0191.m718(attributeSet, i);
        c0191.m708();
        this.f1177 = new C0354(this);
        this.f1178 = new C0550();
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }
}
