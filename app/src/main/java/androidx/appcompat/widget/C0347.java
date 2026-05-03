package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.widget.C0549;
import p028.C2377;
import p052.C2794;
import p078.C2966;

/* JADX INFO: renamed from: androidx.appcompat.widget.ᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0347 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final ImageView f1181;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private C0296 f1182;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private C0296 f1183;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private C0296 f1184;

    public C0347(ImageView imageView) {
        this.f1181 = imageView;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private boolean m1145(Drawable drawable) {
        if (this.f1184 == null) {
            this.f1184 = new C0296();
        }
        C0296 c0296 = this.f1184;
        c0296.m1013();
        ColorStateList colorStateListM1675 = C0549.m1675(this.f1181);
        if (colorStateListM1675 != null) {
            c0296.f1064 = true;
            c0296.f1061 = colorStateListM1675;
        }
        PorterDuff.Mode modeM1676 = C0549.m1676(this.f1181);
        if (modeM1676 != null) {
            c0296.f1063 = true;
            c0296.f1062 = modeM1676;
        }
        if (!c0296.f1064 && !c0296.f1063) {
            return false;
        }
        C0336.m1124(drawable, c0296, this.f1181.getDrawableState());
        return true;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean m1146() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f1182 != null : i == 21;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void m1147() {
        Drawable drawable = this.f1181.getDrawable();
        if (drawable != null) {
            C0224.m816(drawable);
        }
        if (drawable != null) {
            if (m1146() && m1145(drawable)) {
                return;
            }
            C0296 c0296 = this.f1183;
            if (c0296 != null) {
                C0336.m1124(drawable, c0296, this.f1181.getDrawableState());
                return;
            }
            C0296 c02962 = this.f1182;
            if (c02962 != null) {
                C0336.m1124(drawable, c02962, this.f1181.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    ColorStateList m1148() {
        C0296 c0296 = this.f1183;
        if (c0296 != null) {
            return c0296.f1061;
        }
        return null;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    PorterDuff.Mode m1149() {
        C0296 c0296 = this.f1183;
        if (c0296 != null) {
            return c0296.f1062;
        }
        return null;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    boolean m1150() {
        return Build.VERSION.SDK_INT < 21 || !C0345.m1143(this.f1181.getBackground());
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m1151(AttributeSet attributeSet, int i) {
        int iM1030;
        Context context = this.f1181.getContext();
        int[] iArr = C2794.f8118;
        C0298 c0298M1016 = C0298.m1016(context, attributeSet, iArr, i, 0);
        ImageView imageView = this.f1181;
        C2377.m6313(imageView, imageView.getContext(), iArr, attributeSet, c0298M1016.m1034(), i, 0);
        try {
            Drawable drawable = this.f1181.getDrawable();
            if (drawable == null && (iM1030 = c0298M1016.m1030(C2794.f8128, -1)) != -1 && (drawable = C2966.m7943(this.f1181.getContext(), iM1030)) != null) {
                this.f1181.setImageDrawable(drawable);
            }
            if (drawable != null) {
                C0224.m816(drawable);
            }
            int i2 = C2794.f8132;
            if (c0298M1016.m1035(i2)) {
                C0549.m1677(this.f1181, c0298M1016.m1019(i2));
            }
            int i3 = C2794.f8134;
            if (c0298M1016.m1035(i3)) {
                C0549.m1678(this.f1181, C0224.m818(c0298M1016.m1027(i3, -1), null));
            }
            c0298M1016.m1036();
        } catch (Throwable th) {
            c0298M1016.m1036();
            throw th;
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m1152(int i) {
        if (i != 0) {
            Drawable drawableM7943 = C2966.m7943(this.f1181.getContext(), i);
            if (drawableM7943 != null) {
                C0224.m816(drawableM7943);
            }
            this.f1181.setImageDrawable(drawableM7943);
        } else {
            this.f1181.setImageDrawable(null);
        }
        m1147();
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    void m1153(ColorStateList colorStateList) {
        if (this.f1183 == null) {
            this.f1183 = new C0296();
        }
        C0296 c0296 = this.f1183;
        c0296.f1061 = colorStateList;
        c0296.f1064 = true;
        m1147();
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    void m1154(PorterDuff.Mode mode) {
        if (this.f1183 == null) {
            this.f1183 = new C0296();
        }
        C0296 c0296 = this.f1183;
        c0296.f1062 = mode;
        c0296.f1063 = true;
        m1147();
    }
}
