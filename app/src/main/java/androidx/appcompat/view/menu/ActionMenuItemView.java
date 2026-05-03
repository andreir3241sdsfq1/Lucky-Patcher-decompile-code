package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.view.menu.C0128;
import androidx.appcompat.view.menu.InterfaceC0139;
import androidx.appcompat.widget.AbstractViewOnTouchListenerC0232;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.C0194;
import androidx.appcompat.widget.C0303;
import p052.C2794;
import p107.InterfaceC4080;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends C0194 implements InterfaceC0139.InterfaceC0140, View.OnClickListener, ActionMenuView.InterfaceC0151 {

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    C0132 f394;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private CharSequence f395;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private Drawable f396;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    C0128.InterfaceC0130 f397;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private AbstractViewOnTouchListenerC0232 f398;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    AbstractC0117 f399;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private boolean f400;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private boolean f401;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private int f402;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private int f403;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private int f404;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ActionMenuItemView$ʻ, reason: contains not printable characters */
    private class C0116 extends AbstractViewOnTouchListenerC0232 {
        public C0116() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0232
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public InterfaceC4080 mo357() {
            AbstractC0117 abstractC0117 = ActionMenuItemView.this.f399;
            if (abstractC0117 != null) {
                return abstractC0117.mo359();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0232
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        protected boolean mo358() {
            InterfaceC4080 interfaceC4080Mo357;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            C0128.InterfaceC0130 interfaceC0130 = actionMenuItemView.f397;
            return interfaceC0130 != null && interfaceC0130.mo360(actionMenuItemView.f394) && (interfaceC4080Mo357 = mo357()) != null && interfaceC4080Mo357.mo392();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ActionMenuItemView$ʼ, reason: contains not printable characters */
    public static abstract class AbstractC0117 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public abstract InterfaceC4080 mo359();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private boolean m350() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        return i >= 480 || (i >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private void m351() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f395);
        if (this.f396 != null && (!this.f394.m501() || (!this.f400 && !this.f401))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.f395 : null);
        CharSequence contentDescription = this.f394.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z3 ? null : this.f394.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f394.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            C0303.m1049(this, z3 ? null : this.f394.getTitle());
        } else {
            C0303.m1049(this, tooltipText);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0139.InterfaceC0140
    public C0132 getItemData() {
        return this.f394;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C0128.InterfaceC0130 interfaceC0130 = this.f397;
        if (interfaceC0130 != null) {
            interfaceC0130.mo360(this.f394);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f400 = m350();
        m351();
    }

    @Override // androidx.appcompat.widget.C0194, android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        boolean zM356 = m356();
        if (zM356 && (i3 = this.f403) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.f402) : this.f402;
        if (mode != 1073741824 && this.f402 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (zM356 || this.f396 == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f396.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractViewOnTouchListenerC0232 abstractViewOnTouchListenerC0232;
        if (this.f394.hasSubMenu() && (abstractViewOnTouchListenerC0232 = this.f398) != null && abstractViewOnTouchListenerC0232.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if (this.f401 != z) {
            this.f401 = z;
            C0132 c0132 = this.f394;
            if (c0132 != null) {
                c0132.m486();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f396 = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.f404;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        m351();
    }

    public void setItemInvoker(C0128.InterfaceC0130 interfaceC0130) {
        this.f397 = interfaceC0130;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        this.f403 = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(AbstractC0117 abstractC0117) {
        this.f399 = abstractC0117;
    }

    public void setTitle(CharSequence charSequence) {
        this.f395 = charSequence;
        m351();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0151
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public boolean mo352() {
        return m356();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0151
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean mo353() {
        return m356() && this.f394.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0139.InterfaceC0140
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public boolean mo354() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0139.InterfaceC0140
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void mo355(C0132 c0132, int i) {
        this.f394 = c0132;
        setIcon(c0132.getIcon());
        setTitle(c0132.m490(this));
        setId(c0132.getItemId());
        setVisibility(c0132.isVisible() ? 0 : 8);
        setEnabled(c0132.isEnabled());
        if (c0132.hasSubMenu() && this.f398 == null) {
            this.f398 = new C0116();
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public boolean m356() {
        return !TextUtils.isEmpty(getText());
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Resources resources = context.getResources();
        this.f400 = m350();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2794.f8133, i, 0);
        this.f402 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C2794.f8135, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f404 = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f403 = -1;
        setSaveEnabled(false);
    }
}
