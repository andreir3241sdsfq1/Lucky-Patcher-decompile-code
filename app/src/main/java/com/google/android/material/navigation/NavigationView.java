package com.google.android.material.navigation;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.C0128;
import androidx.appcompat.view.menu.C0132;
import androidx.appcompat.widget.C0298;
import com.google.android.material.internal.C1135;
import com.google.android.material.internal.C1140;
import com.google.android.material.internal.C1141;
import com.google.android.material.internal.C1157;
import com.google.android.material.internal.C1170;
import p028.C2377;
import p028.C2426;
import p052.C2785;
import p053.C2796;
import p053.C2804;
import p053.C2805;
import p068.C2852;
import p071.C2872;
import p071.C2876;
import p071.C2879;
import p073.C2903;
import p078.C2966;
import p104.AbstractC4043;
import p105.C4055;
import p131.C4362;

/* JADX INFO: loaded from: classes.dex */
public class NavigationView extends C1157 {

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private static final int[] f4083 = {R.attr.state_checked};

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private static final int[] f4084 = {-16842910};

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private static final int f4085 = C2804.f8322;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final C1140 f4086;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final C1141 f4087;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final int f4088;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final int[] f4089;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private MenuInflater f4090;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private ViewTreeObserver.OnGlobalLayoutListener f4091;

    /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationView$ʻ, reason: contains not printable characters */
    class C1178 implements C0128.InterfaceC0129 {
        C1178() {
        }

        @Override // androidx.appcompat.view.menu.C0128.InterfaceC0129
        /* JADX INFO: renamed from: ʻ */
        public boolean mo148(C0128 c0128, MenuItem menuItem) {
            NavigationView.this.getClass();
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0128.InterfaceC0129
        /* JADX INFO: renamed from: ʼ */
        public void mo149(C0128 c0128) {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationView$ʼ, reason: contains not printable characters */
    class ViewTreeObserverOnGlobalLayoutListenerC1179 implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserverOnGlobalLayoutListenerC1179() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            NavigationView navigationView = NavigationView.this;
            navigationView.getLocationOnScreen(navigationView.f4089);
            boolean z = NavigationView.this.f4089[1] == 0;
            NavigationView.this.f4087.m4504(z);
            NavigationView.this.setDrawTopInsetForeground(z);
            Activity activityM4471 = C1135.m4471(NavigationView.this.getContext());
            if (activityM4471 == null || Build.VERSION.SDK_INT < 21) {
                return;
            }
            NavigationView.this.setDrawBottomInsetForeground((activityM4471.findViewById(R.id.content).getHeight() == NavigationView.this.getHeight()) && (Color.alpha(activityM4471.getWindow().getNavigationBarColor()) != 0));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationView$ʽ, reason: contains not printable characters */
    public interface InterfaceC1180 {
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2796.f8171);
    }

    private MenuInflater getMenuInflater() {
        if (this.f4090 == null) {
            this.f4090 = new C4055(getContext());
        }
        return this.f4090;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private ColorStateList m4573(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListM7942 = C2966.m7942(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(C2785.f7737, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = colorStateListM7942.getDefaultColor();
        int[] iArr = f4084;
        return new ColorStateList(new int[][]{iArr, f4083, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateListM7942.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final Drawable m4574(C0298 c0298) {
        C2872 c2872 = new C2872(C2879.m7697(getContext(), c0298.m1030(C2805.f8542, 0), c0298.m1030(C2805.f8543, 0)).m7738());
        c2872.m7673(C2852.m7594(getContext(), c0298, C2805.f8544));
        return new InsetDrawable((Drawable) c2872, c0298.m1022(C2805.f8548, 0), c0298.m1022(C2805.f8549, 0), c0298.m1022(C2805.f8547, 0), c0298.m1022(C2805.f8545, 0));
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean m4575(C0298 c0298) {
        return c0298.m1035(C2805.f8542) || c0298.m1035(C2805.f8543);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m4576() {
        this.f4091 = new ViewTreeObserverOnGlobalLayoutListenerC1179();
        getViewTreeObserver().addOnGlobalLayoutListener(this.f4091);
    }

    public MenuItem getCheckedItem() {
        return this.f4087.m4491();
    }

    public int getHeaderCount() {
        return this.f4087.m4493();
    }

    public Drawable getItemBackground() {
        return this.f4087.m4494();
    }

    public int getItemHorizontalPadding() {
        return this.f4087.m4496();
    }

    public int getItemIconPadding() {
        return this.f4087.m4498();
    }

    public ColorStateList getItemIconTintList() {
        return this.f4087.m4501();
    }

    public int getItemMaxLines() {
        return this.f4087.m4499();
    }

    public ColorStateList getItemTextColor() {
        return this.f4087.m4500();
    }

    public Menu getMenu() {
        return this.f4086;
    }

    @Override // com.google.android.material.internal.C1157, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2876.m7694(this);
    }

    @Override // com.google.android.material.internal.C1157, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT < 16) {
            getViewTreeObserver().removeGlobalOnLayoutListener(this.f4091);
        } else {
            getViewTreeObserver().removeOnGlobalLayoutListener(this.f4091);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), this.f4088), 1073741824);
        } else if (mode == 0) {
            i = View.MeasureSpec.makeMeasureSpec(this.f4088, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C1181)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1181 c1181 = (C1181) parcelable;
        super.onRestoreInstanceState(c1181.m8868());
        this.f4086.m467(c1181.f4094);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C1181 c1181 = new C1181(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        c1181.f4094 = bundle;
        this.f4086.m473(bundle);
        return c1181;
    }

    public void setCheckedItem(int i) {
        MenuItem menuItemFindItem = this.f4086.findItem(i);
        if (menuItemFindItem != null) {
            this.f4087.m4505((C0132) menuItemFindItem);
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            super.setElevation(f);
        }
        C2876.m7693(this, f);
    }

    public void setItemBackground(Drawable drawable) {
        this.f4087.m4497(drawable);
    }

    public void setItemBackgroundResource(int i) {
        setItemBackground(C4362.m9749(getContext(), i));
    }

    public void setItemHorizontalPadding(int i) {
        this.f4087.m4481(i);
    }

    public void setItemHorizontalPaddingResource(int i) {
        this.f4087.m4481(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconPadding(int i) {
        this.f4087.m4483(i);
    }

    public void setItemIconPaddingResource(int i) {
        this.f4087.m4483(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconSize(int i) {
        this.f4087.m4482(i);
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f4087.m4485(colorStateList);
    }

    public void setItemMaxLines(int i) {
        this.f4087.m4484(i);
    }

    public void setItemTextAppearance(int i) {
        this.f4087.m4492(i);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f4087.m4486(colorStateList);
    }

    public void setNavigationItemSelectedListener(InterfaceC1180 interfaceC1180) {
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        super.setOverScrollMode(i);
        C1141 c1141 = this.f4087;
        if (c1141 != null) {
            c1141.m4489(i);
        }
    }

    @Override // com.google.android.material.internal.C1157
    /* JADX INFO: renamed from: ʻ */
    protected void mo4524(C2426 c2426) {
        this.f4087.m4490(c2426);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public View m4577(int i) {
        return this.f4087.m4503(i);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m4578(int i) {
        this.f4087.m4488(true);
        getMenuInflater().inflate(i, this.f4086);
        this.f4087.m4488(false);
        this.f4087.mo378(false);
    }

    /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationView$ʾ, reason: contains not printable characters */
    public static class C1181 extends AbstractC4043 {
        public static final Parcelable.Creator<C1181> CREATOR = new C1182();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public Bundle f4094;

        /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationView$ʾ$ʻ, reason: contains not printable characters */
        static class C1182 implements Parcelable.ClassLoaderCreator<C1181> {
            C1182() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1181 createFromParcel(Parcel parcel) {
                return new C1181(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1181 createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C1181(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1181[] newArray(int i) {
                return new C1181[i];
            }
        }

        public C1181(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4094 = parcel.readBundle(classLoader);
        }

        @Override // p104.AbstractC4043, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.f4094);
        }

        public C1181(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NavigationView(Context context, AttributeSet attributeSet, int i) {
        int iM1030;
        boolean z;
        int i2 = f4085;
        super(C2903.m7826(context, attributeSet, i, i2), attributeSet, i);
        C1141 c1141 = new C1141();
        this.f4087 = c1141;
        this.f4089 = new int[2];
        Context context2 = getContext();
        C1140 c1140 = new C1140(context2);
        this.f4086 = c1140;
        C0298 c0298M4560 = C1170.m4560(context2, attributeSet, C2805.f8530, i, i2, new int[0]);
        int i3 = C2805.f8531;
        if (c0298M4560.m1035(i3)) {
            C2377.m6318(this, c0298M4560.m1023(i3));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            C2879 c2879M7738 = C2879.m7700(context2, attributeSet, i, i2).m7738();
            Drawable background = getBackground();
            C2872 c2872 = new C2872(c2879M7738);
            if (background instanceof ColorDrawable) {
                c2872.m7673(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            c2872.m7667(context2);
            C2377.m6318(this, c2872);
        }
        if (c0298M4560.m1035(C2805.f8534)) {
            setElevation(c0298M4560.m1022(r12, 0));
        }
        setFitsSystemWindows(c0298M4560.m1017(C2805.f8532, false));
        this.f4088 = c0298M4560.m1022(C2805.f8533, 0);
        int i4 = C2805.f8540;
        ColorStateList colorStateListM1019 = c0298M4560.m1035(i4) ? c0298M4560.m1019(i4) : m4573(R.attr.textColorSecondary);
        int i5 = C2805.f8550;
        if (c0298M4560.m1035(i5)) {
            iM1030 = c0298M4560.m1030(i5, 0);
            z = true;
        } else {
            iM1030 = 0;
            z = false;
        }
        int i6 = C2805.f8539;
        if (c0298M4560.m1035(i6)) {
            setItemIconSize(c0298M4560.m1022(i6, 0));
        }
        int i7 = C2805.f8551;
        ColorStateList colorStateListM10192 = c0298M4560.m1035(i7) ? c0298M4560.m1019(i7) : null;
        if (!z && colorStateListM10192 == null) {
            colorStateListM10192 = m4573(R.attr.textColorPrimary);
        }
        Drawable drawableM1023 = c0298M4560.m1023(C2805.f8536);
        if (drawableM1023 == null && m4575(c0298M4560)) {
            drawableM1023 = m4574(c0298M4560);
        }
        int i8 = C2805.f8537;
        if (c0298M4560.m1035(i8)) {
            c1141.m4481(c0298M4560.m1022(i8, 0));
        }
        int iM1022 = c0298M4560.m1022(C2805.f8538, 0);
        setItemMaxLines(c0298M4560.m1027(C2805.f8541, 1));
        c1140.mo475(new C1178());
        c1141.m4495(1);
        c1141.mo371(context2, c1140);
        c1141.m4485(colorStateListM1019);
        c1141.m4489(getOverScrollMode());
        if (z) {
            c1141.m4492(iM1030);
        }
        c1141.m4486(colorStateListM10192);
        c1141.m4497(drawableM1023);
        c1141.m4483(iM1022);
        c1140.m440(c1141);
        addView((View) c1141.m4502(this));
        int i9 = C2805.f8552;
        if (c0298M4560.m1035(i9)) {
            m4578(c0298M4560.m1030(i9, 0));
        }
        int i10 = C2805.f8535;
        if (c0298M4560.m1035(i10)) {
            m4577(c0298M4560.m1030(i10, 0));
        }
        c0298M4560.m1036();
        m4576();
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem menuItemFindItem = this.f4086.findItem(menuItem.getItemId());
        if (menuItemFindItem != null) {
            this.f4087.m4505((C0132) menuItemFindItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
