package com.google.android.material.transformation;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.transformation.FabTransformationBehavior;
import java.util.HashMap;
import java.util.Map;
import p028.C2377;
import p053.C2795;
import p054.C2813;
import p054.C2815;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private Map<View, Integer> f4401;

    public FabTransformationSheetBehavior() {
    }

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    private void m4881(View view, boolean z) {
        ViewParent parent = view.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (Build.VERSION.SDK_INT >= 16 && z) {
                this.f4401 = new HashMap(childCount);
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                boolean z2 = (childAt.getLayoutParams() instanceof CoordinatorLayout.C0410) && (((CoordinatorLayout.C0410) childAt.getLayoutParams()).m1361() instanceof FabTransformationScrimBehavior);
                if (childAt != view && !z2) {
                    if (z) {
                        if (Build.VERSION.SDK_INT >= 16) {
                            this.f4401.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        }
                        C2377.m6326(childAt, 4);
                    } else {
                        Map<View, Integer> map = this.f4401;
                        if (map != null && map.containsKey(childAt)) {
                            C2377.m6326(childAt, this.f4401.get(childAt).intValue());
                        }
                    }
                }
            }
            if (z) {
                return;
            }
            this.f4401 = null;
        }
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    /* JADX INFO: renamed from: ʻˉ */
    protected FabTransformationBehavior.C1280 mo4879(Context context, boolean z) {
        int i = z ? C2795.f8144 : C2795.f8143;
        FabTransformationBehavior.C1280 c1280 = new FabTransformationBehavior.C1280();
        c1280.f4394 = C2813.m7526(context, i);
        c1280.f4395 = new C2815(17, 0.0f, 0.0f);
        return c1280;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    /* JADX INFO: renamed from: ــ */
    protected boolean mo4855(View view, View view2, boolean z, boolean z2) {
        m4881(view2, z);
        return super.mo4855(view, view2, z, z2);
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
