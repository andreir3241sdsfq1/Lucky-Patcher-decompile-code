package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.C0128;
import androidx.appcompat.view.menu.C0132;
import androidx.appcompat.view.menu.InterfaceC0137;
import androidx.appcompat.view.menu.InterfaceC0139;
import androidx.appcompat.view.menu.SubMenuC0144;
import androidx.recyclerview.widget.C0863;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import p028.C2377;
import p028.C2426;
import p053.C2798;
import p053.C2802;
import p102.C3968;

/* JADX INFO: renamed from: com.google.android.material.internal.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1141 implements InterfaceC0137 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private NavigationMenuView f4005;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    LinearLayout f4006;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private InterfaceC0137.InterfaceC0138 f4007;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    C0128 f4008;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int f4009;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    C1144 f4010;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    LayoutInflater f4011;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    int f4012;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    boolean f4013;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    ColorStateList f4014;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    ColorStateList f4015;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    Drawable f4016;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    int f4017;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    int f4018;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    int f4019;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    boolean f4020;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private int f4022;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private int f4023;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    int f4024;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    boolean f4021 = true;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private int f4025 = -1;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    final View.OnClickListener f4026 = new ViewOnClickListenerC1142();

    /* JADX INFO: renamed from: com.google.android.material.internal.ˊ$ʻ, reason: contains not printable characters */
    class ViewOnClickListenerC1142 implements View.OnClickListener {
        ViewOnClickListenerC1142() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z = true;
            C1141.this.m4488(true);
            C0132 itemData = ((NavigationMenuItemView) view).getItemData();
            C1141 c1141 = C1141.this;
            boolean zM454 = c1141.f4008.m454(itemData, c1141, 0);
            if (itemData != null && itemData.isCheckable() && zM454) {
                C1141.this.f4010.m4510(itemData);
            } else {
                z = false;
            }
            C1141.this.m4488(false);
            if (z) {
                C1141.this.mo378(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.ˊ$ʼ, reason: contains not printable characters */
    private static class C1143 extends AbstractC1153 {
        public C1143(View view) {
            super(view);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.ˊ$ʽ, reason: contains not printable characters */
    private class C1144 extends RecyclerView.AbstractC0785<AbstractC1153> {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final ArrayList<InterfaceC1146> f4028 = new ArrayList<>();

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private C0132 f4029;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private boolean f4030;

        C1144() {
            m4506();
        }

        /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
        private void m4506() {
            if (this.f4030) {
                return;
            }
            this.f4030 = true;
            this.f4028.clear();
            this.f4028.add(new C1145());
            int size = C1141.this.f4008.m444().size();
            int i = -1;
            boolean z = false;
            int size2 = 0;
            for (int i2 = 0; i2 < size; i2++) {
                C0132 c0132 = C1141.this.f4008.m444().get(i2);
                if (c0132.isChecked()) {
                    m4510(c0132);
                }
                if (c0132.isCheckable()) {
                    c0132.m503(false);
                }
                if (c0132.hasSubMenu()) {
                    SubMenu subMenu = c0132.getSubMenu();
                    if (subMenu.hasVisibleItems()) {
                        if (i2 != 0) {
                            this.f4028.add(new C1147(C1141.this.f4024, 0));
                        }
                        this.f4028.add(new C1148(c0132));
                        int size3 = this.f4028.size();
                        int size4 = subMenu.size();
                        boolean z2 = false;
                        for (int i3 = 0; i3 < size4; i3++) {
                            C0132 c01322 = (C0132) subMenu.getItem(i3);
                            if (c01322.isVisible()) {
                                if (!z2 && c01322.getIcon() != null) {
                                    z2 = true;
                                }
                                if (c01322.isCheckable()) {
                                    c01322.m503(false);
                                }
                                if (c0132.isChecked()) {
                                    m4510(c0132);
                                }
                                this.f4028.add(new C1148(c01322));
                            }
                        }
                        if (z2) {
                            m4507(size3, this.f4028.size());
                        }
                    }
                } else {
                    int groupId = c0132.getGroupId();
                    if (groupId != i) {
                        size2 = this.f4028.size();
                        z = c0132.getIcon() != null;
                        if (i2 != 0) {
                            size2++;
                            ArrayList<InterfaceC1146> arrayList = this.f4028;
                            int i4 = C1141.this.f4024;
                            arrayList.add(new C1147(i4, i4));
                        }
                    } else if (!z && c0132.getIcon() != null) {
                        m4507(size2, this.f4028.size());
                        z = true;
                    }
                    C1148 c1148 = new C1148(c0132);
                    c1148.f4035 = z;
                    this.f4028.add(c1148);
                    i = groupId;
                }
            }
            this.f4030 = false;
        }

        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        private void m4507(int i, int i2) {
            while (i < i2) {
                ((C1148) this.f4028.get(i)).f4035 = true;
                i++;
            }
        }

        /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
        public void m4508(Bundle bundle) {
            C0132 c0132M4520;
            View actionView;
            C1155 c1155;
            C0132 c0132M45202;
            int i = bundle.getInt("android:menu:checked", 0);
            if (i != 0) {
                this.f4030 = true;
                int size = this.f4028.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    }
                    InterfaceC1146 interfaceC1146 = this.f4028.get(i2);
                    if ((interfaceC1146 instanceof C1148) && (c0132M45202 = ((C1148) interfaceC1146).m4520()) != null && c0132M45202.getItemId() == i) {
                        m4510(c0132M45202);
                        break;
                    }
                    i2++;
                }
                this.f4030 = false;
                m4506();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:action_views");
            if (sparseParcelableArray != null) {
                int size2 = this.f4028.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    InterfaceC1146 interfaceC11462 = this.f4028.get(i3);
                    if ((interfaceC11462 instanceof C1148) && (c0132M4520 = ((C1148) interfaceC11462).m4520()) != null && (actionView = c0132M4520.getActionView()) != null && (c1155 = (C1155) sparseParcelableArray.get(c0132M4520.getItemId())) != null) {
                        actionView.restoreHierarchyState(c1155);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
        public void m4509(boolean z) {
            this.f4030 = z;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0785
        /* JADX INFO: renamed from: ʽ */
        public int mo2818() {
            return this.f4028.size();
        }

        /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
        public void m4510(C0132 c0132) {
            if (this.f4029 == c0132 || !c0132.isCheckable()) {
                return;
            }
            C0132 c01322 = this.f4029;
            if (c01322 != null) {
                c01322.setChecked(false);
            }
            this.f4029 = c0132;
            c0132.setChecked(true);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0785
        /* JADX INFO: renamed from: ʾ */
        public long mo2819(int i) {
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0785
        /* JADX INFO: renamed from: ʿ */
        public int mo2820(int i) {
            InterfaceC1146 interfaceC1146 = this.f4028.get(i);
            if (interfaceC1146 instanceof C1147) {
                return 2;
            }
            if (interfaceC1146 instanceof C1145) {
                return 3;
            }
            if (interfaceC1146 instanceof C1148) {
                return ((C1148) interfaceC1146).m4520().hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
        public void m4511() {
            m4506();
            m2823();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0785
        /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo2832(AbstractC1153 abstractC1153) {
            if (abstractC1153 instanceof C1150) {
                ((NavigationMenuItemView) abstractC1153.f2779).m4408();
            }
        }

        /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
        public Bundle m4513() {
            Bundle bundle = new Bundle();
            C0132 c0132 = this.f4029;
            if (c0132 != null) {
                bundle.putInt("android:menu:checked", c0132.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.f4028.size();
            for (int i = 0; i < size; i++) {
                InterfaceC1146 interfaceC1146 = this.f4028.get(i);
                if (interfaceC1146 instanceof C1148) {
                    C0132 c0132M4520 = ((C1148) interfaceC1146).m4520();
                    View actionView = c0132M4520 != null ? c0132M4520.getActionView() : null;
                    if (actionView != null) {
                        C1155 c1155 = new C1155();
                        actionView.saveHierarchyState(c1155);
                        sparseArray.put(c0132M4520.getItemId(), c1155);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:action_views", sparseArray);
            return bundle;
        }

        /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
        public C0132 m4514() {
            return this.f4029;
        }

        /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
        int m4515() {
            int i = C1141.this.f4006.getChildCount() == 0 ? 0 : 1;
            for (int i2 = 0; i2 < C1141.this.f4010.mo2818(); i2++) {
                if (C1141.this.f4010.mo2820(i2) == 0) {
                    i++;
                }
            }
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0785
        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo2825(AbstractC1153 abstractC1153, int i) {
            int iMo2820 = mo2820(i);
            if (iMo2820 != 0) {
                if (iMo2820 == 1) {
                    ((TextView) abstractC1153.f2779).setText(((C1148) this.f4028.get(i)).m4520().getTitle());
                    return;
                } else {
                    if (iMo2820 != 2) {
                        return;
                    }
                    C1147 c1147 = (C1147) this.f4028.get(i);
                    abstractC1153.f2779.setPadding(0, c1147.m4519(), 0, c1147.m4518());
                    return;
                }
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) abstractC1153.f2779;
            navigationMenuItemView.setIconTintList(C1141.this.f4015);
            C1141 c1141 = C1141.this;
            if (c1141.f4013) {
                navigationMenuItemView.setTextAppearance(c1141.f4012);
            }
            ColorStateList colorStateList = C1141.this.f4014;
            if (colorStateList != null) {
                navigationMenuItemView.setTextColor(colorStateList);
            }
            Drawable drawable = C1141.this.f4016;
            C2377.m6318(navigationMenuItemView, drawable != null ? drawable.getConstantState().newDrawable() : null);
            C1148 c1148 = (C1148) this.f4028.get(i);
            navigationMenuItemView.setNeedsEmptyIcon(c1148.f4035);
            navigationMenuItemView.setHorizontalPadding(C1141.this.f4017);
            navigationMenuItemView.setIconPadding(C1141.this.f4018);
            C1141 c11412 = C1141.this;
            if (c11412.f4020) {
                navigationMenuItemView.setIconSize(c11412.f4019);
            }
            navigationMenuItemView.setMaxLines(C1141.this.f4022);
            navigationMenuItemView.mo355(c1148.m4520(), 0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0785
        /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AbstractC1153 mo2827(ViewGroup viewGroup, int i) {
            if (i == 0) {
                C1141 c1141 = C1141.this;
                return new C1150(c1141.f4011, viewGroup, c1141.f4026);
            }
            if (i == 1) {
                return new C1152(C1141.this.f4011, viewGroup);
            }
            if (i == 2) {
                return new C1151(C1141.this.f4011, viewGroup);
            }
            if (i != 3) {
                return null;
            }
            return new C1143(C1141.this.f4006);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.ˊ$ʾ, reason: contains not printable characters */
    private static class C1145 implements InterfaceC1146 {
        C1145() {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.ˊ$ʿ, reason: contains not printable characters */
    private interface InterfaceC1146 {
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.ˊ$ˆ, reason: contains not printable characters */
    private static class C1147 implements InterfaceC1146 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final int f4032;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final int f4033;

        public C1147(int i, int i2) {
            this.f4032 = i;
            this.f4033 = i2;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public int m4518() {
            return this.f4033;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public int m4519() {
            return this.f4032;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.ˊ$ˈ, reason: contains not printable characters */
    private static class C1148 implements InterfaceC1146 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final C0132 f4034;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        boolean f4035;

        C1148(C0132 c0132) {
            this.f4034 = c0132;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public C0132 m4520() {
            return this.f4034;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.ˊ$ˉ, reason: contains not printable characters */
    private class C1149 extends C0863 {
        C1149(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // androidx.recyclerview.widget.C0863, p028.C2447
        /* JADX INFO: renamed from: ˈ */
        public void mo1609(View view, C3968 c3968) {
            super.mo1609(view, c3968);
            c3968.m8736(C3968.C3970.m8799(C1141.this.f4010.m4515(), 0, false));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.ˊ$ˊ, reason: contains not printable characters */
    private static class C1150 extends AbstractC1153 {
        public C1150(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(C2802.f8279, viewGroup, false));
            this.f2779.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.ˊ$ˋ, reason: contains not printable characters */
    private static class C1151 extends AbstractC1153 {
        public C1151(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C2802.f8281, viewGroup, false));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.ˊ$ˎ, reason: contains not printable characters */
    private static class C1152 extends AbstractC1153 {
        public C1152(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C2802.f8282, viewGroup, false));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.ˊ$ˏ, reason: contains not printable characters */
    private static abstract class AbstractC1153 extends RecyclerView.AbstractC0781 {
        public AbstractC1153(View view) {
            super(view);
        }
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private void m4480() {
        int i = (this.f4006.getChildCount() == 0 && this.f4021) ? this.f4023 : 0;
        NavigationMenuView navigationMenuView = this.f4005;
        navigationMenuView.setPadding(0, i, 0, navigationMenuView.getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʻ */
    public void mo368(C0128 c0128, boolean z) {
        InterfaceC0137.InterfaceC0138 interfaceC0138 = this.f4007;
        if (interfaceC0138 != null) {
            interfaceC0138.mo275(c0128, z);
        }
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public void m4481(int i) {
        this.f4017 = i;
        mo378(false);
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public void m4482(int i) {
        if (this.f4019 != i) {
            this.f4019 = i;
            this.f4020 = true;
            mo378(false);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʽ */
    public int mo370() {
        return this.f4009;
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public void m4483(int i) {
        this.f4018 = i;
        mo378(false);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʾ */
    public boolean mo393() {
        return false;
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public void m4484(int i) {
        this.f4022 = i;
        mo378(false);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʿ */
    public Parcelable mo394() {
        Bundle bundle = new Bundle();
        if (this.f4005 != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f4005.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        C1144 c1144 = this.f4010;
        if (c1144 != null) {
            bundle.putBundle("android:menu:adapter", c1144.m4513());
        }
        if (this.f4006 != null) {
            SparseArray<Parcelable> sparseArray2 = new SparseArray<>();
            this.f4006.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray2);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public void m4485(ColorStateList colorStateList) {
        this.f4015 = colorStateList;
        mo378(false);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˆ */
    public void mo371(Context context, C0128 c0128) {
        this.f4011 = LayoutInflater.from(context);
        this.f4008 = c0128;
        this.f4024 = context.getResources().getDimensionPixelOffset(C2798.f8193);
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public void m4486(ColorStateList colorStateList) {
        this.f4014 = colorStateList;
        mo378(false);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m4487(View view) {
        this.f4006.addView(view);
        NavigationMenuView navigationMenuView = this.f4005;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public void m4488(boolean z) {
        C1144 c1144 = this.f4010;
        if (c1144 != null) {
            c1144.m4509(z);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˉ */
    public void mo396(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f4005.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                this.f4010.m4508(bundle2);
            }
            SparseArray<Parcelable> sparseParcelableArray2 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray2 != null) {
                this.f4006.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public void m4489(int i) {
        this.f4025 = i;
        NavigationMenuView navigationMenuView = this.f4005;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(i);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˊ */
    public boolean mo373(C0128 c0128, C0132 c0132) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˋ */
    public boolean mo374(C0128 c0128, C0132 c0132) {
        return false;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m4490(C2426 c2426) {
        int iM6482 = c2426.m6482();
        if (this.f4023 != iM6482) {
            this.f4023 = iM6482;
            m4480();
        }
        NavigationMenuView navigationMenuView = this.f4005;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, c2426.m6479());
        C2377.m6346(this.f4006, c2426);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˑ */
    public boolean mo377(SubMenuC0144 subMenuC0144) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: י */
    public void mo378(boolean z) {
        C1144 c1144 = this.f4010;
        if (c1144 != null) {
            c1144.m4511();
        }
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public C0132 m4491() {
        return this.f4010.m4514();
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public void m4492(int i) {
        this.f4012 = i;
        this.f4013 = true;
        mo378(false);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public int m4493() {
        return this.f4006.getChildCount();
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public Drawable m4494() {
        return this.f4016;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public void m4495(int i) {
        this.f4009 = i;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public int m4496() {
        return this.f4017;
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public void m4497(Drawable drawable) {
        this.f4016 = drawable;
        mo378(false);
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public int m4498() {
        return this.f4018;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public int m4499() {
        return this.f4022;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public ColorStateList m4500() {
        return this.f4014;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public ColorStateList m4501() {
        return this.f4015;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public InterfaceC0139 m4502(ViewGroup viewGroup) {
        if (this.f4005 == null) {
            NavigationMenuView navigationMenuView = (NavigationMenuView) this.f4011.inflate(C2802.f8283, viewGroup, false);
            this.f4005 = navigationMenuView;
            navigationMenuView.setAccessibilityDelegateCompat(new C1149(this.f4005));
            if (this.f4010 == null) {
                this.f4010 = new C1144();
            }
            int i = this.f4025;
            if (i != -1) {
                this.f4005.setOverScrollMode(i);
            }
            this.f4006 = (LinearLayout) this.f4011.inflate(C2802.f8280, (ViewGroup) this.f4005, false);
            this.f4005.setAdapter(this.f4010);
        }
        return this.f4005;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public View m4503(int i) {
        View viewInflate = this.f4011.inflate(i, (ViewGroup) this.f4006, false);
        m4487(viewInflate);
        return viewInflate;
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public void m4504(boolean z) {
        if (this.f4021 != z) {
            this.f4021 = z;
            m4480();
        }
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public void m4505(C0132 c0132) {
        this.f4010.m4510(c0132);
    }
}
