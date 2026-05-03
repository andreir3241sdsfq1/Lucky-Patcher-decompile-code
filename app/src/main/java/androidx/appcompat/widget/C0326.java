package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import p028.C2377;
import p052.C2794;

/* JADX INFO: renamed from: androidx.appcompat.widget.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0326 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final View f1147;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private C0296 f1150;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private C0296 f1151;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private C0296 f1152;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f1149 = -1;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C0336 f1148 = C0336.m1121();

    C0326(View view) {
        this.f1147 = view;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private boolean m1096(Drawable drawable) {
        if (this.f1152 == null) {
            this.f1152 = new C0296();
        }
        C0296 c0296 = this.f1152;
        c0296.m1013();
        ColorStateList colorStateListM6368 = C2377.m6368(this.f1147);
        if (colorStateListM6368 != null) {
            c0296.f1064 = true;
            c0296.f1061 = colorStateListM6368;
        }
        PorterDuff.Mode modeM6370 = C2377.m6370(this.f1147);
        if (modeM6370 != null) {
            c0296.f1063 = true;
            c0296.f1062 = modeM6370;
        }
        if (!c0296.f1064 && !c0296.f1063) {
            return false;
        }
        C0336.m1124(drawable, c0296, this.f1147.getDrawableState());
        return true;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean m1097() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f1150 != null : i == 21;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void m1098() {
        Drawable background = this.f1147.getBackground();
        if (background != null) {
            if (m1097() && m1096(background)) {
                return;
            }
            C0296 c0296 = this.f1151;
            if (c0296 != null) {
                C0336.m1124(background, c0296, this.f1147.getDrawableState());
                return;
            }
            C0296 c02962 = this.f1150;
            if (c02962 != null) {
                C0336.m1124(background, c02962, this.f1147.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    ColorStateList m1099() {
        C0296 c0296 = this.f1151;
        if (c0296 != null) {
            return c0296.f1061;
        }
        return null;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    PorterDuff.Mode m1100() {
        C0296 c0296 = this.f1151;
        if (c0296 != null) {
            return c0296.f1062;
        }
        return null;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    void m1101(AttributeSet attributeSet, int i) {
        Context context = this.f1147.getContext();
        int[] iArr = C2794.f8100;
        C0298 c0298M1016 = C0298.m1016(context, attributeSet, iArr, i, 0);
        View view = this.f1147;
        C2377.m6313(view, view.getContext(), iArr, attributeSet, c0298M1016.m1034(), i, 0);
        try {
            int i2 = C2794.f8101;
            if (c0298M1016.m1035(i2)) {
                this.f1149 = c0298M1016.m1030(i2, -1);
                ColorStateList colorStateListM1127 = this.f1148.m1127(this.f1147.getContext(), this.f1149);
                if (colorStateListM1127 != null) {
                    m1104(colorStateListM1127);
                }
            }
            int i3 = C2794.f8102;
            if (c0298M1016.m1035(i3)) {
                C2377.m6319(this.f1147, c0298M1016.m1019(i3));
            }
            int i4 = C2794.f8103;
            if (c0298M1016.m1035(i4)) {
                C2377.m6320(this.f1147, C0224.m818(c0298M1016.m1027(i4, -1), null));
            }
            c0298M1016.m1036();
        } catch (Throwable th) {
            c0298M1016.m1036();
            throw th;
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    void m1102(Drawable drawable) {
        this.f1149 = -1;
        m1104(null);
        m1098();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    void m1103(int i) {
        this.f1149 = i;
        C0336 c0336 = this.f1148;
        m1104(c0336 != null ? c0336.m1127(this.f1147.getContext(), i) : null);
        m1098();
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    void m1104(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1150 == null) {
                this.f1150 = new C0296();
            }
            C0296 c0296 = this.f1150;
            c0296.f1061 = colorStateList;
            c0296.f1064 = true;
        } else {
            this.f1150 = null;
        }
        m1098();
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    void m1105(ColorStateList colorStateList) {
        if (this.f1151 == null) {
            this.f1151 = new C0296();
        }
        C0296 c0296 = this.f1151;
        c0296.f1061 = colorStateList;
        c0296.f1064 = true;
        m1098();
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    void m1106(PorterDuff.Mode mode) {
        if (this.f1151 == null) {
            this.f1151 = new C0296();
        }
        C0296 c0296 = this.f1151;
        c0296.f1062 = mode;
        c0296.f1063 = true;
        m1098();
    }
}
