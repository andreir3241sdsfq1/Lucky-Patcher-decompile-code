package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.C1170;
import com.google.android.material.internal.C1172;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;
import p028.C2377;
import p028.C2447;
import p028.C2495;
import p053.C2796;
import p053.C2804;
import p053.C2805;
import p071.C2864;
import p071.C2879;
import p071.InterfaceC2866;
import p073.C2903;
import p102.C3968;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static final String f3537 = "MaterialButtonToggleGroup";

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private static final int f3538 = C2804.f8334;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final List<C1019> f3539;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C1018 f3540;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final C1021 f3541;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final LinkedHashSet<InterfaceC1020> f3542;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final Comparator<MaterialButton> f3543;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private Integer[] f3544;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private boolean f3545;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f3546;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean f3547;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f3548;

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$ʻ, reason: contains not printable characters */
    class C1016 implements Comparator<MaterialButton> {
        C1016() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
            return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$ʼ, reason: contains not printable characters */
    class C1017 extends C2447 {
        C1017() {
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˈ */
        public void mo1609(View view, C3968 c3968) {
            super.mo1609(view, c3968);
            c3968.m8737(C3968.C3971.m8801(0, 1, MaterialButtonToggleGroup.this.m3859(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$ʽ, reason: contains not printable characters */
    private class C1018 implements MaterialButton.InterfaceC1012 {
        private C1018() {
        }

        @Override // com.google.android.material.button.MaterialButton.InterfaceC1012
        /* JADX INFO: renamed from: ʻ */
        public void mo3842(MaterialButton materialButton, boolean z) {
            if (MaterialButtonToggleGroup.this.f3545) {
                return;
            }
            if (MaterialButtonToggleGroup.this.f3546) {
                MaterialButtonToggleGroup.this.f3548 = z ? materialButton.getId() : -1;
            }
            if (MaterialButtonToggleGroup.this.m3865(materialButton.getId(), z)) {
                MaterialButtonToggleGroup.this.m3857(materialButton.getId(), materialButton.isChecked());
            }
            MaterialButtonToggleGroup.this.invalidate();
        }

        /* synthetic */ C1018(MaterialButtonToggleGroup materialButtonToggleGroup, C1016 c1016) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$ʾ, reason: contains not printable characters */
    private static class C1019 {

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private static final InterfaceC2866 f3552 = new C2864(0.0f);

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        InterfaceC2866 f3553;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        InterfaceC2866 f3554;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        InterfaceC2866 f3555;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        InterfaceC2866 f3556;

        C1019(InterfaceC2866 interfaceC2866, InterfaceC2866 interfaceC28662, InterfaceC2866 interfaceC28663, InterfaceC2866 interfaceC28664) {
            this.f3553 = interfaceC2866;
            this.f3554 = interfaceC28663;
            this.f3555 = interfaceC28664;
            this.f3556 = interfaceC28662;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static C1019 m3872(C1019 c1019) {
            InterfaceC2866 interfaceC2866 = f3552;
            return new C1019(interfaceC2866, c1019.f3556, interfaceC2866, c1019.f3555);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public static C1019 m3873(C1019 c1019, View view) {
            return C1172.m4567(view) ? m3874(c1019) : m3875(c1019);
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public static C1019 m3874(C1019 c1019) {
            InterfaceC2866 interfaceC2866 = c1019.f3553;
            InterfaceC2866 interfaceC28662 = c1019.f3556;
            InterfaceC2866 interfaceC28663 = f3552;
            return new C1019(interfaceC2866, interfaceC28662, interfaceC28663, interfaceC28663);
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public static C1019 m3875(C1019 c1019) {
            InterfaceC2866 interfaceC2866 = f3552;
            return new C1019(interfaceC2866, interfaceC2866, c1019.f3554, c1019.f3555);
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public static C1019 m3876(C1019 c1019, View view) {
            return C1172.m4567(view) ? m3875(c1019) : m3874(c1019);
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public static C1019 m3877(C1019 c1019) {
            InterfaceC2866 interfaceC2866 = c1019.f3553;
            InterfaceC2866 interfaceC28662 = f3552;
            return new C1019(interfaceC2866, interfaceC28662, c1019.f3554, interfaceC28662);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$ʿ, reason: contains not printable characters */
    public interface InterfaceC1020 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void mo3878(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z);
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$ˆ, reason: contains not printable characters */
    private class C1021 implements MaterialButton.InterfaceC1013 {
        private C1021() {
        }

        @Override // com.google.android.material.button.MaterialButton.InterfaceC1013
        /* JADX INFO: renamed from: ʻ */
        public void mo3843(MaterialButton materialButton, boolean z) {
            MaterialButtonToggleGroup.this.invalidate();
        }

        /* synthetic */ C1021(MaterialButtonToggleGroup materialButtonToggleGroup, C1016 c1016) {
            this();
        }
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2796.f8165);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (m3861(i)) {
                return i;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m3861(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if ((getChildAt(i2) instanceof MaterialButton) && m3861(i2)) {
                i++;
            }
        }
        return i;
    }

    private void setCheckedId(int i) {
        this.f3548 = i;
        m3857(i, true);
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(C2377.m6352());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.m3839(this.f3540);
        materialButton.setOnPressedChangeListenerInternal(this.f3541);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private void m3854() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i = firstVisibleChildIndex + 1; i < getChildCount(); i++) {
            MaterialButton materialButtonM3858 = m3858(i);
            int iMin = Math.min(materialButtonM3858.getStrokeWidth(), m3858(i - 1).getStrokeWidth());
            LinearLayout.LayoutParams layoutParamsM3855 = m3855(materialButtonM3858);
            if (getOrientation() == 0) {
                C2495.m6600(layoutParamsM3855, 0);
                C2495.m6601(layoutParamsM3855, -iMin);
                layoutParamsM3855.topMargin = 0;
            } else {
                layoutParamsM3855.bottomMargin = 0;
                layoutParamsM3855.topMargin = -iMin;
                C2495.m6601(layoutParamsM3855, 0);
            }
            materialButtonM3858.setLayoutParams(layoutParamsM3855);
        }
        m3862(firstVisibleChildIndex);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private LinearLayout.LayoutParams m3855(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private void m3856(int i, boolean z) {
        MaterialButton materialButton = (MaterialButton) findViewById(i);
        if (materialButton != null) {
            materialButton.setChecked(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m3857(int i, boolean z) {
        Iterator<InterfaceC1020> it = this.f3542.iterator();
        while (it.hasNext()) {
            it.next().mo3878(this, i, z);
        }
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private MaterialButton m3858(int i) {
        return (MaterialButton) getChildAt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public int m3859(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) == view) {
                return i;
            }
            if ((getChildAt(i2) instanceof MaterialButton) && m3861(i2)) {
                i++;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private C1019 m3860(int i, int i2, int i3) {
        C1019 c1019 = this.f3539.get(i);
        if (i2 == i3) {
            return c1019;
        }
        boolean z = getOrientation() == 0;
        if (i == i2) {
            return z ? C1019.m3876(c1019, this) : C1019.m3877(c1019);
        }
        if (i == i3) {
            return z ? C1019.m3873(c1019, this) : C1019.m3872(c1019);
        }
        return null;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private boolean m3861(int i) {
        return getChildAt(i).getVisibility() != 8;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private void m3862(int i) {
        if (getChildCount() == 0 || i == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) m3858(i).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            C2495.m6600(layoutParams, 0);
            C2495.m6601(layoutParams, 0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private void m3863(int i, boolean z) {
        View viewFindViewById = findViewById(i);
        if (viewFindViewById instanceof MaterialButton) {
            this.f3545 = true;
            ((MaterialButton) viewFindViewById).setChecked(z);
            this.f3545 = false;
        }
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private static void m3864(C2879.C2881 c2881, C1019 c1019) {
        if (c1019 == null) {
            c2881.m7739(0.0f);
        } else {
            c2881.m7744(c1019.f3553).m7746(c1019.f3556).m7737(c1019.f3554).m7750(c1019.f3555);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public boolean m3865(int i, boolean z) {
        List<Integer> checkedButtonIds = getCheckedButtonIds();
        if (this.f3547 && checkedButtonIds.isEmpty()) {
            m3863(i, true);
            this.f3548 = i;
            return false;
        }
        if (z && this.f3546) {
            checkedButtonIds.remove(Integer.valueOf(i));
            Iterator<Integer> it = checkedButtonIds.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                m3863(iIntValue, false);
                m3857(iIntValue, false);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private void m3866() {
        TreeMap treeMap = new TreeMap(this.f3543);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            treeMap.put(m3858(i), Integer.valueOf(i));
        }
        this.f3544 = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e(f3537, "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        if (materialButton.isChecked()) {
            m3865(materialButton.getId(), true);
            setCheckedId(materialButton.getId());
        }
        C2879 shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f3539.add(new C1019(shapeAppearanceModel.m7713(), shapeAppearanceModel.m7706(), shapeAppearanceModel.m7715(), shapeAppearanceModel.m7708()));
        C2377.m6315(materialButton, new C1017());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        m3866();
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return MaterialButtonToggleGroup.class.getName();
    }

    public int getCheckedButtonId() {
        if (this.f3546) {
            return this.f3548;
        }
        return -1;
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            MaterialButton materialButtonM3858 = m3858(i);
            if (materialButtonM3858.isChecked()) {
                arrayList.add(Integer.valueOf(materialButtonM3858.getId()));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        Integer[] numArr = this.f3544;
        if (numArr != null && i2 < numArr.length) {
            return numArr[i2].intValue();
        }
        Log.w(f3537, "Child order wasn't updated");
        return i2;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i = this.f3548;
        if (i != -1) {
            m3856(i, true);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C3968.m8714(accessibilityNodeInfo).m8736(C3968.C3970.m8800(1, getVisibleButtonCount(), false, m3869() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        m3870();
        m3854();
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            MaterialButton materialButton = (MaterialButton) view;
            materialButton.m3841(this.f3540);
            materialButton.setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f3539.remove(iIndexOfChild);
        }
        m3870();
        m3854();
    }

    public void setSelectionRequired(boolean z) {
        this.f3547 = z;
    }

    public void setSingleSelection(boolean z) {
        if (this.f3546 != z) {
            this.f3546 = z;
            m3868();
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m3867(InterfaceC1020 interfaceC1020) {
        this.f3542.add(interfaceC1020);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m3868() {
        this.f3545 = true;
        for (int i = 0; i < getChildCount(); i++) {
            MaterialButton materialButtonM3858 = m3858(i);
            materialButtonM3858.setChecked(false);
            m3857(materialButtonM3858.getId(), false);
        }
        this.f3545 = false;
        setCheckedId(-1);
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public boolean m3869() {
        return this.f3546;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    void m3870() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i = 0; i < childCount; i++) {
            MaterialButton materialButtonM3858 = m3858(i);
            if (materialButtonM3858.getVisibility() != 8) {
                C2879.C2881 c2881M7717 = materialButtonM3858.getShapeAppearanceModel().m7717();
                m3864(c2881M7717, m3860(i, firstVisibleChildIndex, lastVisibleChildIndex));
                materialButtonM3858.setShapeAppearanceModel(c2881M7717.m7738());
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i) {
        int i2 = f3538;
        super(C2903.m7826(context, attributeSet, i, i2), attributeSet, i);
        this.f3539 = new ArrayList();
        C1016 c1016 = null;
        this.f3540 = new C1018(this, c1016);
        this.f3541 = new C1021(this, c1016);
        this.f3542 = new LinkedHashSet<>();
        this.f3543 = new C1016();
        this.f3545 = false;
        TypedArray typedArrayM4559 = C1170.m4559(getContext(), attributeSet, C2805.f8466, i, i2, new int[0]);
        setSingleSelection(typedArrayM4559.getBoolean(C2805.f8470, false));
        this.f3548 = typedArrayM4559.getResourceId(C2805.f8467, -1);
        this.f3547 = typedArrayM4559.getBoolean(C2805.f8469, false);
        setChildrenDrawingOrderEnabled(true);
        typedArrayM4559.recycle();
        C2377.m6326(this, 1);
    }

    public void setSingleSelection(int i) {
        setSingleSelection(getResources().getBoolean(i));
    }
}
