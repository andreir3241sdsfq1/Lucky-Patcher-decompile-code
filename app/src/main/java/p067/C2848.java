package p067;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.C0357;
import androidx.core.widget.C0535;
import com.google.android.material.internal.C1170;
import p053.C2796;
import p053.C2804;
import p053.C2805;
import p060.C2841;
import p068.C2852;
import p073.C2903;

/* JADX INFO: renamed from: ʽـ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2848 extends C0357 {

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static final int f8775 = C2804.f8332;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static final int[][] f8776 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private ColorStateList f8777;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean f8778;

    public C2848(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2796.f8173);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f8777 == null) {
            int iM7571 = C2841.m7571(this, C2796.f8154);
            int iM75712 = C2841.m7571(this, C2796.f8156);
            int iM75713 = C2841.m7571(this, C2796.f8159);
            int[][] iArr = f8776;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = C2841.m7574(iM75713, iM7571, 1.0f);
            iArr2[1] = C2841.m7574(iM75713, iM75712, 0.54f);
            iArr2[2] = C2841.m7574(iM75713, iM75712, 0.38f);
            iArr2[3] = C2841.m7574(iM75713, iM75712, 0.38f);
            this.f8777 = new ColorStateList(iArr, iArr2);
        }
        return this.f8777;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f8778 && C0535.m1659(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f8778 = z;
        if (z) {
            C0535.m1660(this, getMaterialThemeColorsTintList());
        } else {
            C0535.m1660(this, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2848(Context context, AttributeSet attributeSet, int i) {
        int i2 = f8775;
        super(C2903.m7826(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayM4559 = C1170.m4559(context2, attributeSet, C2805.f8497, i, i2, new int[0]);
        int i3 = C2805.f8498;
        if (typedArrayM4559.hasValue(i3)) {
            C0535.m1660(this, C2852.m7593(context2, typedArrayM4559, i3));
        }
        this.f8778 = typedArrayM4559.getBoolean(C2805.f8499, false);
        typedArrayM4559.recycle();
    }
}
