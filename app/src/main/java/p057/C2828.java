package p057;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.C0330;
import androidx.core.widget.C0535;
import com.google.android.material.internal.C1170;
import p053.C2796;
import p053.C2804;
import p053.C2805;
import p060.C2841;
import p068.C2852;
import p073.C2903;

/* JADX INFO: renamed from: ʽʿ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2828 extends C0330 {

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static final int f8754 = C2804.f8331;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static final int[][] f8755 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private ColorStateList f8756;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean f8757;

    public C2828(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2796.f8149);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f8756 == null) {
            int[][] iArr = f8755;
            int[] iArr2 = new int[iArr.length];
            int iM7571 = C2841.m7571(this, C2796.f8154);
            int iM75712 = C2841.m7571(this, C2796.f8159);
            int iM75713 = C2841.m7571(this, C2796.f8156);
            iArr2[0] = C2841.m7574(iM75712, iM7571, 1.0f);
            iArr2[1] = C2841.m7574(iM75712, iM75713, 0.54f);
            iArr2[2] = C2841.m7574(iM75712, iM75713, 0.38f);
            iArr2[3] = C2841.m7574(iM75712, iM75713, 0.38f);
            this.f8756 = new ColorStateList(iArr, iArr2);
        }
        return this.f8756;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f8757 && C0535.m1659(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f8757 = z;
        if (z) {
            C0535.m1660(this, getMaterialThemeColorsTintList());
        } else {
            C0535.m1660(this, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2828(Context context, AttributeSet attributeSet, int i) {
        int i2 = f8754;
        super(C2903.m7826(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayM4559 = C1170.m4559(context2, attributeSet, C2805.f8493, i, i2, new int[0]);
        int i3 = C2805.f8495;
        if (typedArrayM4559.hasValue(i3)) {
            C0535.m1660(this, C2852.m7593(context2, typedArrayM4559, i3));
        }
        this.f8757 = typedArrayM4559.getBoolean(C2805.f8496, false);
        typedArrayM4559.recycle();
    }
}
