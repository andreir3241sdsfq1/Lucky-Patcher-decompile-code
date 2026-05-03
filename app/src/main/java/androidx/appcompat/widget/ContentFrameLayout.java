package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import p028.C2377;

/* JADX INFO: loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private TypedValue f675;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private TypedValue f676;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private TypedValue f677;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private TypedValue f678;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private TypedValue f679;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private TypedValue f680;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final Rect f681;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private InterfaceC0156 f682;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ContentFrameLayout$ʻ, reason: contains not printable characters */
    public interface InterfaceC0156 {
        void onDetachedFromWindow();

        /* JADX INFO: renamed from: ʻ */
        void mo273();
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f679 == null) {
            this.f679 = new TypedValue();
        }
        return this.f679;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f680 == null) {
            this.f680 = new TypedValue();
        }
        return this.f680;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f677 == null) {
            this.f677 = new TypedValue();
        }
        return this.f677;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f678 == null) {
            this.f678 = new TypedValue();
        }
        return this.f678;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f675 == null) {
            this.f675 = new TypedValue();
        }
        return this.f675;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f676 == null) {
            this.f676 = new TypedValue();
        }
        return this.f676;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC0156 interfaceC0156 = this.f682;
        if (interfaceC0156 != null) {
            interfaceC0156.mo273();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC0156 interfaceC0156 = this.f682;
        if (interfaceC0156 != null) {
            interfaceC0156.onDetachedFromWindow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00db  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(InterfaceC0156 interfaceC0156) {
        this.f682 = interfaceC0156;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m592(Rect rect) {
        fitSystemWindows(rect);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m593(int i, int i2, int i3, int i4) {
        this.f681.set(i, i2, i3, i4);
        if (C2377.m6375(this)) {
            requestLayout();
        }
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f681 = new Rect();
    }
}
