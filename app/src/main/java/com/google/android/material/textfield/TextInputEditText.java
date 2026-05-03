package com.google.android.material.textfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.appcompat.widget.C0339;
import com.google.android.material.internal.C1139;
import com.google.android.material.internal.C1170;
import p053.C2796;
import p053.C2798;
import p053.C2800;
import p053.C2804;
import p053.C2805;
import p073.C2903;

/* JADX INFO: loaded from: classes.dex */
public class TextInputEditText extends C0339 {

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final Rect f4116;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private boolean f4117;

    public TextInputEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2796.f8160);
    }

    private CharSequence getHintFromLayout() {
        TextInputLayout textInputLayout = getTextInputLayout();
        if (textInputLayout != null) {
            return textInputLayout.getHint();
        }
        return null;
    }

    private TextInputLayout getTextInputLayout() {
        for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private String m4596(TextInputLayout textInputLayout) {
        Editable text = getText();
        CharSequence hint = textInputLayout.getHint();
        boolean z = !TextUtils.isEmpty(text);
        boolean z2 = !TextUtils.isEmpty(hint);
        if (Build.VERSION.SDK_INT >= 17) {
            setLabelFor(C2800.f8250);
        }
        String str = "";
        String string = z2 ? hint.toString() : "";
        if (!z) {
            return !TextUtils.isEmpty(string) ? string : "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append((Object) text);
        if (!TextUtils.isEmpty(string)) {
            str = ", " + string;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        super.getFocusedRect(rect);
        TextInputLayout textInputLayout = getTextInputLayout();
        if (textInputLayout == null || !this.f4117 || rect == null) {
            return;
        }
        textInputLayout.getFocusedRect(this.f4116);
        rect.bottom = this.f4116.bottom;
    }

    @Override // android.view.View
    public boolean getGlobalVisibleRect(Rect rect, Point point) {
        boolean globalVisibleRect = super.getGlobalVisibleRect(rect, point);
        TextInputLayout textInputLayout = getTextInputLayout();
        if (textInputLayout != null && this.f4117 && rect != null) {
            textInputLayout.getGlobalVisibleRect(this.f4116, point);
            rect.bottom = this.f4116.bottom;
        }
        return globalVisibleRect;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayout = getTextInputLayout();
        return (textInputLayout == null || !textInputLayout.m4676()) ? super.getHint() : textInputLayout.getHint();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayout = getTextInputLayout();
        if (textInputLayout != null && textInputLayout.m4676() && super.getHint() == null && C1139.m4478()) {
            setHint("");
        }
    }

    @Override // androidx.appcompat.widget.C0339, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && editorInfo.hintText == null) {
            editorInfo.hintText = getHintFromLayout();
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        TextInputLayout textInputLayout = getTextInputLayout();
        if (Build.VERSION.SDK_INT >= 23 || textInputLayout == null) {
            return;
        }
        accessibilityNodeInfo.setText(m4596(textInputLayout));
    }

    @Override // android.view.View
    public boolean requestRectangleOnScreen(Rect rect) {
        boolean zRequestRectangleOnScreen = super.requestRectangleOnScreen(rect);
        TextInputLayout textInputLayout = getTextInputLayout();
        if (textInputLayout != null && this.f4117) {
            this.f4116.set(0, textInputLayout.getHeight() - getResources().getDimensionPixelOffset(C2798.f8202), textInputLayout.getWidth(), textInputLayout.getHeight());
            textInputLayout.requestRectangleOnScreen(this.f4116, true);
        }
        return zRequestRectangleOnScreen;
    }

    public void setTextInputLayoutFocusedRectEnabled(boolean z) {
        this.f4117 = z;
    }

    public TextInputEditText(Context context, AttributeSet attributeSet, int i) {
        super(C2903.m7826(context, attributeSet, i, 0), attributeSet, i);
        this.f4116 = new Rect();
        TypedArray typedArrayM4559 = C1170.m4559(context, attributeSet, C2805.f8619, i, C2804.f8324, new int[0]);
        setTextInputLayoutFocusedRectEnabled(typedArrayM4559.getBoolean(C2805.f8620, false));
        typedArrayM4559.recycle();
    }
}
