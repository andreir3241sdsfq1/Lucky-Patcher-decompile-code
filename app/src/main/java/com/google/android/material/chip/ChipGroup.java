package com.google.android.material.chip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import com.google.android.material.internal.C1137;
import com.google.android.material.internal.C1170;
import java.util.ArrayList;
import java.util.List;
import p028.C2377;
import p053.C2796;
import p053.C2804;
import p053.C2805;
import p073.C2903;
import p102.C3968;

/* JADX INFO: loaded from: classes.dex */
public class ChipGroup extends C1137 {

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private static final int f3608 = C2804.f8329;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int f3609;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f3610;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private boolean f3611;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f3612;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final C1032 f3613;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private ViewGroupOnHierarchyChangeListenerC1035 f3614;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int f3615;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private boolean f3616;

    /* JADX INFO: renamed from: com.google.android.material.chip.ChipGroup$ʼ, reason: contains not printable characters */
    private class C1032 implements CompoundButton.OnCheckedChangeListener {
        private C1032() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (ChipGroup.this.f3616) {
                return;
            }
            if (ChipGroup.this.getCheckedChipIds().isEmpty() && ChipGroup.this.f3612) {
                ChipGroup.this.m3968(compoundButton.getId(), true);
                ChipGroup.this.m3967(compoundButton.getId(), false);
                return;
            }
            int id = compoundButton.getId();
            if (!z) {
                if (ChipGroup.this.f3615 == id) {
                    ChipGroup.this.setCheckedId(-1);
                }
            } else {
                if (ChipGroup.this.f3615 != -1 && ChipGroup.this.f3615 != id && ChipGroup.this.f3611) {
                    ChipGroup chipGroup = ChipGroup.this;
                    chipGroup.m3968(chipGroup.f3615, false);
                }
                ChipGroup.this.setCheckedId(id);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.chip.ChipGroup$ʽ, reason: contains not printable characters */
    public static class C1033 extends ViewGroup.MarginLayoutParams {
        public C1033(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C1033(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C1033(int i, int i2) {
            super(i, i2);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.chip.ChipGroup$ʾ, reason: contains not printable characters */
    public interface InterfaceC1034 {
    }

    /* JADX INFO: renamed from: com.google.android.material.chip.ChipGroup$ʿ, reason: contains not printable characters */
    private class ViewGroupOnHierarchyChangeListenerC1035 implements ViewGroup.OnHierarchyChangeListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private ViewGroup.OnHierarchyChangeListener f3618;

        private ViewGroupOnHierarchyChangeListenerC1035() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                if (view2.getId() == -1) {
                    view2.setId(C2377.m6352());
                }
                Chip chip = (Chip) view2;
                if (chip.isChecked()) {
                    ((ChipGroup) view).m3970(chip.getId());
                }
                chip.setOnCheckedChangeListenerInternal(ChipGroup.this.f3613);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f3618;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                ((Chip) view2).setOnCheckedChangeListenerInternal(null);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f3618;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public ChipGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2796.f8151);
    }

    private int getChipCount() {
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof Chip) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckedId(int i) {
        m3967(i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public void m3967(int i, boolean z) {
        this.f3615 = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public void m3968(int i, boolean z) {
        View viewFindViewById = findViewById(i);
        if (viewFindViewById instanceof Chip) {
            this.f3616 = true;
            ((Chip) viewFindViewById).setChecked(z);
            this.f3616 = false;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof Chip) {
            Chip chip = (Chip) view;
            if (chip.isChecked()) {
                int i2 = this.f3615;
                if (i2 != -1 && this.f3611) {
                    m3968(i2, false);
                }
                setCheckedId(chip.getId());
            }
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C1033);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1033(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1033(getContext(), attributeSet);
    }

    public int getCheckedChipId() {
        if (this.f3611) {
            return this.f3615;
        }
        return -1;
    }

    public List<Integer> getCheckedChipIds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof Chip) && ((Chip) childAt).isChecked()) {
                arrayList.add(Integer.valueOf(childAt.getId()));
                if (this.f3611) {
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    public int getChipSpacingHorizontal() {
        return this.f3609;
    }

    public int getChipSpacingVertical() {
        return this.f3610;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i = this.f3615;
        if (i != -1) {
            m3968(i, true);
            setCheckedId(this.f3615);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C3968.m8714(accessibilityNodeInfo).m8736(C3968.C3970.m8800(getRowCount(), mo3969() ? getChipCount() : -1, false, m3973() ? 1 : 2));
    }

    public void setChipSpacing(int i) {
        setChipSpacingHorizontal(i);
        setChipSpacingVertical(i);
    }

    public void setChipSpacingHorizontal(int i) {
        if (this.f3609 != i) {
            this.f3609 = i;
            setItemSpacing(i);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(int i) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingResource(int i) {
        setChipSpacing(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingVertical(int i) {
        if (this.f3610 != i) {
            this.f3610 = i;
            setLineSpacing(i);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(int i) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    public void setOnCheckedChangeListener(InterfaceC1034 interfaceC1034) {
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f3614.f3618 = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z) {
        this.f3612 = z;
    }

    @Deprecated
    public void setShowDividerHorizontal(int i) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Override // com.google.android.material.internal.C1137
    public void setSingleLine(boolean z) {
        super.setSingleLine(z);
    }

    public void setSingleSelection(boolean z) {
        if (this.f3611 != z) {
            this.f3611 = z;
            m3971();
        }
    }

    @Override // com.google.android.material.internal.C1137
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public boolean mo3969() {
        return super.mo3969();
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m3970(int i) {
        int i2 = this.f3615;
        if (i == i2) {
            return;
        }
        if (i2 != -1 && this.f3611) {
            m3968(i2, false);
        }
        if (i != -1) {
            m3968(i, true);
        }
        setCheckedId(i);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public void m3971() {
        this.f3616 = true;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof Chip) {
                ((Chip) childAt).setChecked(false);
            }
        }
        this.f3616 = false;
        setCheckedId(-1);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    int m3972(View view) {
        if (!(view instanceof Chip)) {
            return -1;
        }
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof Chip) {
                if (((Chip) getChildAt(i2)) == view) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public boolean m3973() {
        return this.f3611;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ChipGroup(Context context, AttributeSet attributeSet, int i) {
        int i2 = f3608;
        super(C2903.m7826(context, attributeSet, i, i2), attributeSet, i);
        this.f3613 = new C1032();
        this.f3614 = new ViewGroupOnHierarchyChangeListenerC1035();
        this.f3615 = -1;
        this.f3616 = false;
        TypedArray typedArrayM4559 = C1170.m4559(getContext(), attributeSet, C2805.f8378, i, i2, new int[0]);
        int dimensionPixelOffset = typedArrayM4559.getDimensionPixelOffset(C2805.f8380, 0);
        setChipSpacingHorizontal(typedArrayM4559.getDimensionPixelOffset(C2805.f8381, dimensionPixelOffset));
        setChipSpacingVertical(typedArrayM4559.getDimensionPixelOffset(C2805.f8382, dimensionPixelOffset));
        setSingleLine(typedArrayM4559.getBoolean(C2805.f8384, false));
        setSingleSelection(typedArrayM4559.getBoolean(C2805.f8385, false));
        setSelectionRequired(typedArrayM4559.getBoolean(C2805.f8383, false));
        int resourceId = typedArrayM4559.getResourceId(C2805.f8379, -1);
        if (resourceId != -1) {
            this.f3615 = resourceId;
        }
        typedArrayM4559.recycle();
        super.setOnHierarchyChangeListener(this.f3614);
        C2377.m6326(this, 1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C1033(layoutParams);
    }

    public void setSingleLine(int i) {
        setSingleLine(getResources().getBoolean(i));
    }

    public void setSingleSelection(int i) {
        setSingleSelection(getResources().getBoolean(i));
    }
}
