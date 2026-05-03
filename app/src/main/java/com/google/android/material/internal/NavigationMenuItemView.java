package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.C0132;
import androidx.appcompat.view.menu.InterfaceC0139;
import androidx.appcompat.widget.C0235;
import androidx.appcompat.widget.C0303;
import androidx.core.widget.C0563;
import net.lingala.zip4j.util.InternalZipConstants;
import p028.C2377;
import p028.C2447;
import p052.C2785;
import p053.C2798;
import p053.C2799;
import p053.C2800;
import p053.C2802;
import p102.C3968;
import p135.C4405;
import p139.C4470;

/* JADX INFO: loaded from: classes.dex */
public class NavigationMenuItemView extends C1138 implements InterfaceC0139.InterfaceC0140 {

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private static final int[] f3917 = {R.attr.state_checked};

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private ColorStateList f3918;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private Drawable f3919;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private boolean f3920;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private final C2447 f3921;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private FrameLayout f3922;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private C0132 f3923;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private int f3924;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private boolean f3925;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    boolean f3926;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private final CheckedTextView f3927;

    /* JADX INFO: renamed from: com.google.android.material.internal.NavigationMenuItemView$ʻ, reason: contains not printable characters */
    class C1131 extends C2447 {
        C1131() {
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˈ */
        public void mo1609(View view, C3968 c3968) {
            super.mo1609(view, c3968);
            c3968.m8732(NavigationMenuItemView.this.f3926);
        }
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f3922 == null) {
                this.f3922 = (FrameLayout) ((ViewStub) findViewById(C2800.f8243)).inflate();
            }
            this.f3922.removeAllViews();
            this.f3922.addView(view);
        }
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private StateListDrawable m4405() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(C2785.f7735, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f3917, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private boolean m4406() {
        return this.f3923.getTitle() == null && this.f3923.getIcon() == null && this.f3923.getActionView() != null;
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private void m4407() {
        if (m4406()) {
            this.f3927.setVisibility(8);
            FrameLayout frameLayout = this.f3922;
            if (frameLayout != null) {
                C0235.C0236 c0236 = (C0235.C0236) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) c0236).width = -1;
                this.f3922.setLayoutParams(c0236);
                return;
            }
            return;
        }
        this.f3927.setVisibility(0);
        FrameLayout frameLayout2 = this.f3922;
        if (frameLayout2 != null) {
            C0235.C0236 c02362 = (C0235.C0236) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) c02362).width = -2;
            this.f3922.setLayoutParams(c02362);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0139.InterfaceC0140
    public C0132 getItemData() {
        return this.f3923;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        C0132 c0132 = this.f3923;
        if (c0132 != null && c0132.isCheckable() && this.f3923.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3917);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.f3926 != z) {
            this.f3926 = z;
            this.f3921.mo3340(this.f3927, InternalZipConstants.UFT8_NAMES_FLAG);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        this.f3927.setChecked(z);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, 0, i, 0);
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f3920) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = C4470.m10029(drawable).mutate();
                C4470.m10026(drawable, this.f3918);
            }
            int i = this.f3924;
            drawable.setBounds(0, 0, i, i);
        } else if (this.f3925) {
            if (this.f3919 == null) {
                Drawable drawableM9836 = C4405.m9836(getResources(), C2799.f8236, getContext().getTheme());
                this.f3919 = drawableM9836;
                if (drawableM9836 != null) {
                    int i2 = this.f3924;
                    drawableM9836.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.f3919;
        }
        C0563.m1702(this.f3927, drawable, null, null, null);
    }

    public void setIconPadding(int i) {
        this.f3927.setCompoundDrawablePadding(i);
    }

    public void setIconSize(int i) {
        this.f3924 = i;
    }

    void setIconTintList(ColorStateList colorStateList) {
        this.f3918 = colorStateList;
        this.f3920 = colorStateList != null;
        C0132 c0132 = this.f3923;
        if (c0132 != null) {
            setIcon(c0132.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.f3927.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.f3925 = z;
    }

    public void setTextAppearance(int i) {
        C0563.m1707(this.f3927, i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f3927.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f3927.setText(charSequence);
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public void m4408() {
        FrameLayout frameLayout = this.f3922;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.f3927.setCompoundDrawables(null, null, null, null);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0139.InterfaceC0140
    /* JADX INFO: renamed from: ʾ */
    public boolean mo354() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0139.InterfaceC0140
    /* JADX INFO: renamed from: ʿ */
    public void mo355(C0132 c0132, int i) {
        this.f3923 = c0132;
        if (c0132.getItemId() > 0) {
            setId(c0132.getItemId());
        }
        setVisibility(c0132.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            C2377.m6318(this, m4405());
        }
        setCheckable(c0132.isCheckable());
        setChecked(c0132.isChecked());
        setEnabled(c0132.isEnabled());
        setTitle(c0132.getTitle());
        setIcon(c0132.getIcon());
        setActionView(c0132.getActionView());
        setContentDescription(c0132.getContentDescription());
        C0303.m1049(this, c0132.getTooltipText());
        m4407();
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1131 c1131 = new C1131();
        this.f3921 = c1131;
        setOrientation(0);
        LayoutInflater.from(context).inflate(C2802.f8284, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(C2798.f8191));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(C2800.f8245);
        this.f3927 = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        C2377.m6315(checkedTextView, c1131);
    }
}
