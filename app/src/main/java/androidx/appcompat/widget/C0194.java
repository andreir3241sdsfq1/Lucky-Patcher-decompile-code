package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.core.widget.C0563;
import androidx.core.widget.InterfaceC0525;
import androidx.core.widget.InterfaceC0566;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p001.C1862;
import p028.InterfaceC2475;
import p078.C2966;
import p137.C4426;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʻˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0194 extends TextView implements InterfaceC2475, InterfaceC0566, InterfaceC0525 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C0326 f844;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C0191 f845;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final C0354 f846;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private boolean f847;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private Future<C1862> f848;

    public C0194(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m733() {
        Future<C1862> future = this.f848;
        if (future != null) {
            try {
                this.f848 = null;
                C0563.m1706(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0326 c0326 = this.f844;
        if (c0326 != null) {
            c0326.m1098();
        }
        C0191 c0191 = this.f845;
        if (c0191 != null) {
            c0191.m708();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (InterfaceC0525.f2028) {
            return super.getAutoSizeMaxTextSize();
        }
        C0191 c0191 = this.f845;
        if (c0191 != null) {
            return c0191.m710();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (InterfaceC0525.f2028) {
            return super.getAutoSizeMinTextSize();
        }
        C0191 c0191 = this.f845;
        if (c0191 != null) {
            return c0191.m711();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (InterfaceC0525.f2028) {
            return super.getAutoSizeStepGranularity();
        }
        C0191 c0191 = this.f845;
        if (c0191 != null) {
            return c0191.m712();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (InterfaceC0525.f2028) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C0191 c0191 = this.f845;
        return c0191 != null ? c0191.m713() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (InterfaceC0525.f2028) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C0191 c0191 = this.f845;
        if (c0191 != null) {
            return c0191.m714();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return C0563.m1695(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return C0563.m1696(this);
    }

    @Override // p028.InterfaceC2475
    public ColorStateList getSupportBackgroundTintList() {
        C0326 c0326 = this.f844;
        if (c0326 != null) {
            return c0326.m1099();
        }
        return null;
    }

    @Override // p028.InterfaceC2475
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0326 c0326 = this.f844;
        if (c0326 != null) {
            return c0326.m1100();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f845.m715();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f845.m716();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        m733();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C0354 c0354;
        return (Build.VERSION.SDK_INT >= 28 || (c0354 = this.f846) == null) ? super.getTextClassifier() : c0354.m1165();
    }

    public C1862.C1863 getTextMetricsParamsCompat() {
        return C0563.m1699(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f845.m724(this, inputConnectionOnCreateInputConnection, editorInfo);
        return C0341.m1140(inputConnectionOnCreateInputConnection, editorInfo, this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C0191 c0191 = this.f845;
        if (c0191 != null) {
            c0191.m720(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        m733();
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        C0191 c0191 = this.f845;
        if (c0191 == null || InterfaceC0525.f2028 || !c0191.m717()) {
            return;
        }
        this.f845.m709();
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (InterfaceC0525.f2028) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        C0191 c0191 = this.f845;
        if (c0191 != null) {
            c0191.m726(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) throws IllegalArgumentException {
        if (InterfaceC0525.f2028) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        C0191 c0191 = this.f845;
        if (c0191 != null) {
            c0191.m727(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (InterfaceC0525.f2028) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        C0191 c0191 = this.f845;
        if (c0191 != null) {
            c0191.m728(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0326 c0326 = this.f844;
        if (c0326 != null) {
            c0326.m1102(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0326 c0326 = this.f844;
        if (c0326 != null) {
            c0326.m1103(i);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0191 c0191 = this.f845;
        if (c0191 != null) {
            c0191.m721();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0191 c0191 = this.f845;
        if (c0191 != null) {
            c0191.m721();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0191 c0191 = this.f845;
        if (c0191 != null) {
            c0191.m721();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0191 c0191 = this.f845;
        if (c0191 != null) {
            c0191.m721();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0563.m1709(this, callback));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i);
        } else {
            C0563.m1703(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i);
        } else {
            C0563.m1704(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        C0563.m1705(this, i);
    }

    public void setPrecomputedText(C1862 c1862) {
        C0563.m1706(this, c1862);
    }

    @Override // p028.InterfaceC2475
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0326 c0326 = this.f844;
        if (c0326 != null) {
            c0326.m1105(colorStateList);
        }
    }

    @Override // p028.InterfaceC2475
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0326 c0326 = this.f844;
        if (c0326 != null) {
            c0326.m1106(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC0566
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f845.m729(colorStateList);
        this.f845.m708();
    }

    @Override // androidx.core.widget.InterfaceC0566
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f845.m730(mode);
        this.f845.m708();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0191 c0191 = this.f845;
        if (c0191 != null) {
            c0191.m722(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C0354 c0354;
        if (Build.VERSION.SDK_INT >= 28 || (c0354 = this.f846) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c0354.m1166(textClassifier);
        }
    }

    public void setTextFuture(Future<C1862> future) {
        this.f848 = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(C1862.C1863 c1863) {
        C0563.m1708(this, c1863);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (InterfaceC0525.f2028) {
            super.setTextSize(i, f);
            return;
        }
        C0191 c0191 = this.f845;
        if (c0191 != null) {
            c0191.m723(i, f);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i) {
        if (this.f847) {
            return;
        }
        Typeface typefaceM9909 = (typeface == null || i <= 0) ? null : C4426.m9909(getContext(), typeface, i);
        this.f847 = true;
        if (typefaceM9909 != null) {
            typeface = typefaceM9909;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.f847 = false;
        }
    }

    public C0194(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public C0194(Context context, AttributeSet attributeSet, int i) {
        super(C0295.m1012(context), attributeSet, i);
        this.f847 = false;
        C0293.m1005(this, getContext());
        C0326 c0326 = new C0326(this);
        this.f844 = c0326;
        c0326.m1101(attributeSet, i);
        C0191 c0191 = new C0191(this);
        this.f845 = c0191;
        c0191.m718(attributeSet, i);
        c0191.m708();
        this.f846 = new C0354(this);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? C2966.m7943(context, i) : null, i2 != 0 ? C2966.m7943(context, i2) : null, i3 != 0 ? C2966.m7943(context, i3) : null, i4 != 0 ? C2966.m7943(context, i4) : null);
        C0191 c0191 = this.f845;
        if (c0191 != null) {
            c0191.m721();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? C2966.m7943(context, i) : null, i2 != 0 ? C2966.m7943(context, i2) : null, i3 != 0 ? C2966.m7943(context, i3) : null, i4 != 0 ? C2966.m7943(context, i4) : null);
        C0191 c0191 = this.f845;
        if (c0191 != null) {
            c0191.m721();
        }
    }
}
