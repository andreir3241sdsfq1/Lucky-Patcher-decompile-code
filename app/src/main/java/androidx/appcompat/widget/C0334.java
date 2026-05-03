package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.core.widget.C0535;
import p028.C2377;
import p052.C2794;
import p078.C2966;
import p139.C4470;

/* JADX INFO: renamed from: androidx.appcompat.widget.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0334 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final CompoundButton f1160;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private ColorStateList f1161 = null;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private PorterDuff.Mode f1162 = null;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f1163 = false;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private boolean f1164 = false;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean f1165;

    C0334(CompoundButton compoundButton) {
        this.f1160 = compoundButton;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    void m1111() {
        Drawable drawableM1658 = C0535.m1658(this.f1160);
        if (drawableM1658 != null) {
            if (this.f1163 || this.f1164) {
                Drawable drawableMutate = C4470.m10029(drawableM1658).mutate();
                if (this.f1163) {
                    C4470.m10026(drawableMutate, this.f1161);
                }
                if (this.f1164) {
                    C4470.m10027(drawableMutate, this.f1162);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f1160.getDrawableState());
                }
                this.f1160.setButtonDrawable(drawableMutate);
            }
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    int m1112(int i) {
        Drawable drawableM1658;
        return (Build.VERSION.SDK_INT >= 17 || (drawableM1658 = C0535.m1658(this.f1160)) == null) ? i : i + drawableM1658.getIntrinsicWidth();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    ColorStateList m1113() {
        return this.f1161;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    PorterDuff.Mode m1114() {
        return this.f1162;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    void m1115(AttributeSet attributeSet, int i) {
        int i2;
        int iM1030;
        int iM10302;
        Context context = this.f1160.getContext();
        int[] iArr = C2794.f7937;
        C0298 c0298M1016 = C0298.m1016(context, attributeSet, iArr, i, 0);
        CompoundButton compoundButton = this.f1160;
        C2377.m6313(compoundButton, compoundButton.getContext(), iArr, attributeSet, c0298M1016.m1034(), i, 0);
        try {
            int i3 = C2794.f7939;
            if (!c0298M1016.m1035(i3) || (iM10302 = c0298M1016.m1030(i3, 0)) == 0) {
                i2 = C2794.f7938;
                if (c0298M1016.m1035(i2) && (iM1030 = c0298M1016.m1030(i2, 0)) != 0) {
                    CompoundButton compoundButton2 = this.f1160;
                    compoundButton2.setButtonDrawable(C2966.m7943(compoundButton2.getContext(), iM1030));
                }
            } else {
                try {
                    CompoundButton compoundButton3 = this.f1160;
                    compoundButton3.setButtonDrawable(C2966.m7943(compoundButton3.getContext(), iM10302));
                } catch (Resources.NotFoundException unused) {
                    i2 = C2794.f7938;
                    if (c0298M1016.m1035(i2)) {
                        CompoundButton compoundButton22 = this.f1160;
                        compoundButton22.setButtonDrawable(C2966.m7943(compoundButton22.getContext(), iM1030));
                    }
                }
            }
            int i4 = C2794.f7941;
            if (c0298M1016.m1035(i4)) {
                C0535.m1660(this.f1160, c0298M1016.m1019(i4));
            }
            int i5 = C2794.f7942;
            if (c0298M1016.m1035(i5)) {
                C0535.m1661(this.f1160, C0224.m818(c0298M1016.m1027(i5, -1), null));
            }
        } finally {
            c0298M1016.m1036();
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    void m1116() {
        if (this.f1165) {
            this.f1165 = false;
        } else {
            this.f1165 = true;
            m1111();
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    void m1117(ColorStateList colorStateList) {
        this.f1161 = colorStateList;
        this.f1163 = true;
        m1111();
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    void m1118(PorterDuff.Mode mode) {
        this.f1162 = mode;
        this.f1164 = true;
        m1111();
    }
}
