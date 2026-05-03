package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.ref.WeakReference;
import p052.C2794;

/* JADX INFO: loaded from: classes.dex */
public final class ViewStubCompat extends View {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f808;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f809;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private WeakReference<View> f810;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private LayoutInflater f811;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ViewStubCompat$ʻ, reason: contains not printable characters */
    public interface InterfaceC0183 {
    }

    public ViewStubCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    public int getInflatedId() {
        return this.f809;
    }

    public LayoutInflater getLayoutInflater() {
        return this.f811;
    }

    public int getLayoutResource() {
        return this.f808;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int i) {
        this.f809 = i;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.f811 = layoutInflater;
    }

    public void setLayoutResource(int i) {
        this.f808 = i;
    }

    public void setOnInflateListener(InterfaceC0183 interfaceC0183) {
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        WeakReference<View> weakReference = this.f810;
        if (weakReference != null) {
            View view = weakReference.get();
            if (view == null) {
                throw new IllegalStateException("setVisibility called on un-referenced view");
            }
            view.setVisibility(i);
            return;
        }
        super.setVisibility(i);
        if (i == 0 || i == 4) {
            m689();
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public View m689() {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        }
        if (this.f808 == 0) {
            throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        LayoutInflater layoutInflaterFrom = this.f811;
        if (layoutInflaterFrom == null) {
            layoutInflaterFrom = LayoutInflater.from(getContext());
        }
        View viewInflate = layoutInflaterFrom.inflate(this.f808, viewGroup, false);
        int i = this.f809;
        if (i != -1) {
            viewInflate.setId(i);
        }
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(viewInflate, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(viewInflate, iIndexOfChild);
        }
        this.f810 = new WeakReference<>(viewInflate);
        return viewInflate;
    }

    public ViewStubCompat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f808 = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2794.f8104, i, 0);
        this.f809 = typedArrayObtainStyledAttributes.getResourceId(C2794.f8108, -1);
        this.f808 = typedArrayObtainStyledAttributes.getResourceId(C2794.f8107, 0);
        setId(typedArrayObtainStyledAttributes.getResourceId(C2794.f8106, -1));
        typedArrayObtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }
}
