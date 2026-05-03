package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.widget.InterfaceC0525;
import java.lang.ref.WeakReference;
import p028.C2377;
import p052.C2794;
import p082.C2988;
import p135.C4405;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʻˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0191 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final TextView f823;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private C0296 f824;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private C0296 f825;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private C0296 f826;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private C0296 f827;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private C0296 f828;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private C0296 f829;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private C0296 f830;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final C0214 f831;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f832 = 0;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f833 = -1;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private Typeface f834;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private boolean f835;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʻˆ$ʻ, reason: contains not printable characters */
    class C0192 extends C4405.AbstractC4406 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f836;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f837;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ WeakReference f838;

        C0192(int i, int i2, WeakReference weakReference) {
            this.f836 = i;
            this.f837 = i2;
            this.f838 = weakReference;
        }

        @Override // p135.C4405.AbstractC4406
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public void mo731(int i) {
        }

        @Override // p135.C4405.AbstractC4406
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public void mo732(Typeface typeface) {
            int i;
            if (Build.VERSION.SDK_INT >= 28 && (i = this.f836) != -1) {
                typeface = Typeface.create(typeface, i, (this.f837 & 2) != 0);
            }
            C0191.this.m719(this.f838, typeface);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʻˆ$ʼ, reason: contains not printable characters */
    class RunnableC0193 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ TextView f840;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Typeface f841;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ int f842;

        RunnableC0193(TextView textView, Typeface typeface, int i) {
            this.f840 = textView;
            this.f841 = typeface;
            this.f842 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f840.setTypeface(this.f841, this.f842);
        }
    }

    C0191(TextView textView) {
        this.f823 = textView;
        this.f831 = new C0214(textView);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m702(Drawable drawable, C0296 c0296) {
        if (drawable == null || c0296 == null) {
            return;
        }
        C0336.m1124(drawable, c0296, this.f823.getDrawableState());
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private void m703(Context context, C0298 c0298) {
        String strM1031;
        this.f832 = c0298.m1027(C2794.f8054, this.f832);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            int iM1027 = c0298.m1027(C2794.f8059, -1);
            this.f833 = iM1027;
            if (iM1027 != -1) {
                this.f832 &= 2;
            }
        }
        int i2 = C2794.f8058;
        if (!c0298.m1035(i2) && !c0298.m1035(C2794.f8060)) {
            int i3 = C2794.f8053;
            if (c0298.m1035(i3)) {
                this.f835 = false;
                int iM10272 = c0298.m1027(i3, 1);
                if (iM10272 == 1) {
                    this.f834 = Typeface.SANS_SERIF;
                    return;
                } else if (iM10272 == 2) {
                    this.f834 = Typeface.SERIF;
                    return;
                } else {
                    if (iM10272 != 3) {
                        return;
                    }
                    this.f834 = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f834 = null;
        int i4 = C2794.f8060;
        if (c0298.m1035(i4)) {
            i2 = i4;
        }
        int i5 = this.f833;
        int i6 = this.f832;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM1026 = c0298.m1026(i2, this.f832, new C0192(i5, i6, new WeakReference(this.f823)));
                if (typefaceM1026 != null) {
                    if (i < 28 || this.f833 == -1) {
                        this.f834 = typefaceM1026;
                    } else {
                        this.f834 = Typeface.create(Typeface.create(typefaceM1026, 0), this.f833, (this.f832 & 2) != 0);
                    }
                }
                this.f835 = this.f834 == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f834 != null || (strM1031 = c0298.m1031(i2)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f833 == -1) {
            this.f834 = Typeface.create(strM1031, this.f832);
        } else {
            this.f834 = Typeface.create(Typeface.create(strM1031, 0), this.f833, (this.f832 & 2) != 0);
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static C0296 m704(Context context, C0336 c0336, int i) {
        ColorStateList colorStateListM1127 = c0336.m1127(context, i);
        if (colorStateListM1127 == null) {
            return null;
        }
        C0296 c0296 = new C0296();
        c0296.f1064 = true;
        c0296.f1061 = colorStateListM1127;
        return c0296;
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private void m705(int i, float f) {
        this.f831.m783(i, f);
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private void m706(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        Drawable[] compoundDrawablesRelative;
        Drawable drawable7;
        int i = Build.VERSION.SDK_INT;
        if (i >= 17 && (drawable5 != null || drawable6 != null)) {
            Drawable[] compoundDrawablesRelative2 = this.f823.getCompoundDrawablesRelative();
            TextView textView = this.f823;
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative2[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative2[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        if (i >= 17 && ((drawable7 = (compoundDrawablesRelative = this.f823.getCompoundDrawablesRelative())[0]) != null || compoundDrawablesRelative[2] != null)) {
            TextView textView2 = this.f823;
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            Drawable drawable8 = compoundDrawablesRelative[2];
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, drawable8, drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f823.getCompoundDrawables();
        TextView textView3 = this.f823;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private void m707() {
        C0296 c0296 = this.f830;
        this.f824 = c0296;
        this.f825 = c0296;
        this.f826 = c0296;
        this.f827 = c0296;
        this.f828 = c0296;
        this.f829 = c0296;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void m708() {
        if (this.f824 != null || this.f825 != null || this.f826 != null || this.f827 != null) {
            Drawable[] compoundDrawables = this.f823.getCompoundDrawables();
            m702(compoundDrawables[0], this.f824);
            m702(compoundDrawables[1], this.f825);
            m702(compoundDrawables[2], this.f826);
            m702(compoundDrawables[3], this.f827);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            if (this.f828 == null && this.f829 == null) {
                return;
            }
            Drawable[] compoundDrawablesRelative = this.f823.getCompoundDrawablesRelative();
            m702(compoundDrawablesRelative[0], this.f828);
            m702(compoundDrawablesRelative[2], this.f829);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    void m709() {
        this.f831.m770();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    int m710() {
        return this.f831.m772();
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    int m711() {
        return this.f831.m773();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    int m712() {
        return this.f831.m774();
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    int[] m713() {
        return this.f831.m775();
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    int m714() {
        return this.f831.m776();
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    ColorStateList m715() {
        C0296 c0296 = this.f830;
        if (c0296 != null) {
            return c0296.f1061;
        }
        return null;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    PorterDuff.Mode m716() {
        C0296 c0296 = this.f830;
        if (c0296 != null) {
            return c0296.f1062;
        }
        return null;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    boolean m717() {
        return this.f831.m778();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a8  */
    @android.annotation.SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m718(android.util.AttributeSet r24, int r25) {
        /*
            Method dump skipped, instruction units count: 796
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0191.m718(android.util.AttributeSet, int):void");
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    void m719(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f835) {
            this.f834 = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (C2377.m6373(textView)) {
                    textView.post(new RunnableC0193(textView, typeface, this.f832));
                } else {
                    textView.setTypeface(typeface, this.f832);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    void m720(boolean z, int i, int i2, int i3, int i4) {
        if (InterfaceC0525.f2028) {
            return;
        }
        m709();
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    void m721() {
        m708();
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    void m722(Context context, int i) {
        String strM1031;
        ColorStateList colorStateListM1019;
        ColorStateList colorStateListM10192;
        ColorStateList colorStateListM10193;
        C0298 c0298M1014 = C0298.m1014(context, i, C2794.f8050);
        int i2 = C2794.f8062;
        if (c0298M1014.m1035(i2)) {
            m725(c0298M1014.m1017(i2, false));
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 23) {
            int i4 = C2794.f8055;
            if (c0298M1014.m1035(i4) && (colorStateListM10193 = c0298M1014.m1019(i4)) != null) {
                this.f823.setTextColor(colorStateListM10193);
            }
            int i5 = C2794.f8057;
            if (c0298M1014.m1035(i5) && (colorStateListM10192 = c0298M1014.m1019(i5)) != null) {
                this.f823.setLinkTextColor(colorStateListM10192);
            }
            int i6 = C2794.f8056;
            if (c0298M1014.m1035(i6) && (colorStateListM1019 = c0298M1014.m1019(i6)) != null) {
                this.f823.setHintTextColor(colorStateListM1019);
            }
        }
        int i7 = C2794.f8052;
        if (c0298M1014.m1035(i7) && c0298M1014.m1022(i7, -1) == 0) {
            this.f823.setTextSize(0, 0.0f);
        }
        m703(context, c0298M1014);
        if (i3 >= 26) {
            int i8 = C2794.f8061;
            if (c0298M1014.m1035(i8) && (strM1031 = c0298M1014.m1031(i8)) != null) {
                this.f823.setFontVariationSettings(strM1031);
            }
        }
        c0298M1014.m1036();
        Typeface typeface = this.f834;
        if (typeface != null) {
            this.f823.setTypeface(typeface, this.f832);
        }
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    void m723(int i, float f) {
        if (InterfaceC0525.f2028 || m717()) {
            return;
        }
        m705(i, f);
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    void m724(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        C2988.m7982(editorInfo, textView.getText());
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    void m725(boolean z) {
        this.f823.setAllCaps(z);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    void m726(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        this.f831.m780(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    void m727(int[] iArr, int i) throws IllegalArgumentException {
        this.f831.m781(iArr, i);
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    void m728(int i) {
        this.f831.m782(i);
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    void m729(ColorStateList colorStateList) {
        if (this.f830 == null) {
            this.f830 = new C0296();
        }
        C0296 c0296 = this.f830;
        c0296.f1061 = colorStateList;
        c0296.f1064 = colorStateList != null;
        m707();
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    void m730(PorterDuff.Mode mode) {
        if (this.f830 == null) {
            this.f830 = new C0296();
        }
        C0296 c0296 = this.f830;
        c0296.f1062 = mode;
        c0296.f1063 = mode != null;
        m707();
    }
}
