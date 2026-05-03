package com.google.android.material.textfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.Filterable;
import android.widget.ListAdapter;
import androidx.appcompat.widget.C0240;
import androidx.appcompat.widget.C0324;
import com.google.android.material.internal.C1139;
import com.google.android.material.internal.C1170;
import p053.C2796;
import p053.C2804;
import p053.C2805;
import p073.C2903;

/* JADX INFO: renamed from: com.google.android.material.textfield.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1234 extends C0324 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final C0240 f4294;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final AccessibilityManager f4295;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final Rect f4296;

    /* JADX INFO: renamed from: com.google.android.material.textfield.ˎ$ʻ, reason: contains not printable characters */
    class C1235 implements AdapterView.OnItemClickListener {
        C1235() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C1234.this.m4787(i < 0 ? C1234.this.f4294.m893() : C1234.this.getAdapter().getItem(i));
            AdapterView.OnItemClickListener onItemClickListener = C1234.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i < 0) {
                    view = C1234.this.f4294.m896();
                    i = C1234.this.f4294.m895();
                    j = C1234.this.f4294.m894();
                }
                onItemClickListener.onItemClick(C1234.this.f4294.mo397(), view, i, j);
            }
            C1234.this.f4294.dismiss();
        }
    }

    public C1234(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2796.f8145);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private TextInputLayout m4785() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int m4786() {
        ListAdapter adapter = getAdapter();
        TextInputLayout textInputLayoutM4785 = m4785();
        int i = 0;
        if (adapter == null || textInputLayoutM4785 == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMin = Math.min(adapter.getCount(), Math.max(0, this.f4294.m895()) + 15);
        View view = null;
        int iMax = 0;
        for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
            int itemViewType = adapter.getItemViewType(iMax2);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = adapter.getView(iMax2, view, textInputLayoutM4785);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        Drawable drawableM880 = this.f4294.m880();
        if (drawableM880 != null) {
            drawableM880.getPadding(this.f4296);
            Rect rect = this.f4296;
            iMax += rect.left + rect.right;
        }
        return iMax + textInputLayoutM4785.getEndIconView().getMeasuredWidth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public <T extends ListAdapter & Filterable> void m4787(Object obj) {
        if (Build.VERSION.SDK_INT >= 17) {
            setText(convertSelectionToString(obj), false);
            return;
        }
        ListAdapter adapter = getAdapter();
        setAdapter(null);
        setText(convertSelectionToString(obj));
        setAdapter(adapter);
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutM4785 = m4785();
        return (textInputLayoutM4785 == null || !textInputLayoutM4785.m4676()) ? super.getHint() : textInputLayoutM4785.getHint();
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutM4785 = m4785();
        if (textInputLayoutM4785 != null && textInputLayoutM4785.m4676() && super.getHint() == null && C1139.m4478()) {
            setHint("");
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m4786()), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t) {
        super.setAdapter(t);
        this.f4294.mo885(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        AccessibilityManager accessibilityManager = this.f4295;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            super.showDropDown();
        } else {
            this.f4294.mo395();
        }
    }

    public C1234(Context context, AttributeSet attributeSet, int i) {
        super(C2903.m7826(context, attributeSet, i, 0), attributeSet, i);
        this.f4296 = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayM4559 = C1170.m4559(context2, attributeSet, C2805.f8443, i, C2804.f8318, new int[0]);
        int i2 = C2805.f8444;
        if (typedArrayM4559.hasValue(i2) && typedArrayM4559.getInt(i2, 0) == 0) {
            setKeyListener(null);
        }
        this.f4295 = (AccessibilityManager) context2.getSystemService("accessibility");
        C0240 c0240 = new C0240(context2);
        this.f4294 = c0240;
        c0240.m878(true);
        c0240.m870(this);
        c0240.m875(2);
        c0240.mo885(getAdapter());
        c0240.m881(new C1235());
        typedArrayM4559.recycle();
    }
}
