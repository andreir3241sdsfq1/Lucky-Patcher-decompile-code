package p071;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import p053.C2805;

/* JADX INFO: renamed from: ʽᵎ.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2879 {

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public static final InterfaceC2866 f8887 = new C2877(0.5f);

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    C2867 f8888;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    C2867 f8889;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    C2867 f8890;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    C2867 f8891;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    InterfaceC2866 f8892;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    InterfaceC2866 f8893;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    InterfaceC2866 f8894;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    InterfaceC2866 f8895;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    C2869 f8896;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    C2869 f8897;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    C2869 f8898;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    C2869 f8899;

    /* JADX INFO: renamed from: ʽᵎ.ˑ$ʽ, reason: contains not printable characters */
    public interface InterfaceC2882 {
        /* JADX INFO: renamed from: ʻ */
        InterfaceC2866 mo7689(InterfaceC2866 interfaceC2866);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static C2881 m7696() {
        return new C2881();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static C2881 m7697(Context context, int i, int i2) {
        return m7698(context, i, i2, 0);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static C2881 m7698(Context context, int i, int i2, int i3) {
        return m7699(context, i, i2, new C2864(i3));
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static C2881 m7699(Context context, int i, int i2, InterfaceC2866 interfaceC2866) {
        if (i2 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
            i = i2;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, C2805.f8569);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(C2805.f8570, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(C2805.f8574, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(C2805.f8575, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(C2805.f8573, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(C2805.f8571, i3);
            InterfaceC2866 interfaceC2866M7703 = m7703(typedArrayObtainStyledAttributes, C2805.f8576, interfaceC2866);
            InterfaceC2866 interfaceC2866M77032 = m7703(typedArrayObtainStyledAttributes, C2805.f8579, interfaceC2866M7703);
            InterfaceC2866 interfaceC2866M77033 = m7703(typedArrayObtainStyledAttributes, C2805.f8580, interfaceC2866M7703);
            InterfaceC2866 interfaceC2866M77034 = m7703(typedArrayObtainStyledAttributes, C2805.f8578, interfaceC2866M7703);
            return new C2881().m7751(i4, interfaceC2866M77032).m7734(i5, interfaceC2866M77033).m7747(i6, interfaceC2866M77034).m7741(i7, m7703(typedArrayObtainStyledAttributes, C2805.f8577, interfaceC2866M7703));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static C2881 m7700(Context context, AttributeSet attributeSet, int i, int i2) {
        return m7701(context, attributeSet, i, i2, 0);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static C2881 m7701(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        return m7702(context, attributeSet, i, i2, new C2864(i3));
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static C2881 m7702(Context context, AttributeSet attributeSet, int i, int i2, InterfaceC2866 interfaceC2866) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2805.f8500, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C2805.f8502, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(C2805.f8503, 0);
        typedArrayObtainStyledAttributes.recycle();
        return m7699(context, resourceId, resourceId2, interfaceC2866);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private static InterfaceC2866 m7703(TypedArray typedArray, int i, InterfaceC2866 interfaceC2866) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue == null) {
            return interfaceC2866;
        }
        int i2 = typedValuePeekValue.type;
        return i2 == 5 ? new C2864(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics())) : i2 == 6 ? new C2877(typedValuePeekValue.getFraction(1.0f, 1.0f)) : interfaceC2866;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public C2869 m7704() {
        return this.f8898;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public C2867 m7705() {
        return this.f8891;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public InterfaceC2866 m7706() {
        return this.f8895;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public C2867 m7707() {
        return this.f8890;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public InterfaceC2866 m7708() {
        return this.f8894;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public C2869 m7709() {
        return this.f8899;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public C2869 m7710() {
        return this.f8897;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public C2869 m7711() {
        return this.f8896;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public C2867 m7712() {
        return this.f8888;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public InterfaceC2866 m7713() {
        return this.f8892;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public C2867 m7714() {
        return this.f8889;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public InterfaceC2866 m7715() {
        return this.f8893;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public boolean m7716(RectF rectF) {
        boolean z = this.f8899.getClass().equals(C2869.class) && this.f8897.getClass().equals(C2869.class) && this.f8896.getClass().equals(C2869.class) && this.f8898.getClass().equals(C2869.class);
        float fMo7622 = this.f8892.mo7622(rectF);
        return z && ((this.f8893.mo7622(rectF) > fMo7622 ? 1 : (this.f8893.mo7622(rectF) == fMo7622 ? 0 : -1)) == 0 && (this.f8895.mo7622(rectF) > fMo7622 ? 1 : (this.f8895.mo7622(rectF) == fMo7622 ? 0 : -1)) == 0 && (this.f8894.mo7622(rectF) > fMo7622 ? 1 : (this.f8894.mo7622(rectF) == fMo7622 ? 0 : -1)) == 0) && ((this.f8889 instanceof C2878) && (this.f8888 instanceof C2878) && (this.f8890 instanceof C2878) && (this.f8891 instanceof C2878));
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public C2881 m7717() {
        return new C2881(this);
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public C2879 m7718(float f) {
        return m7717().m7739(f).m7738();
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public C2879 m7719(InterfaceC2866 interfaceC2866) {
        return m7717().m7740(interfaceC2866).m7738();
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public C2879 m7720(InterfaceC2882 interfaceC2882) {
        return m7717().m7744(interfaceC2882.mo7689(m7713())).m7737(interfaceC2882.mo7689(m7715())).m7746(interfaceC2882.mo7689(m7706())).m7750(interfaceC2882.mo7689(m7708())).m7738();
    }

    private C2879(C2881 c2881) {
        this.f8888 = c2881.f8900;
        this.f8889 = c2881.f8901;
        this.f8890 = c2881.f8902;
        this.f8891 = c2881.f8903;
        this.f8892 = c2881.f8904;
        this.f8893 = c2881.f8905;
        this.f8894 = c2881.f8906;
        this.f8895 = c2881.f8907;
        this.f8896 = c2881.f8908;
        this.f8897 = c2881.f8909;
        this.f8898 = c2881.f8910;
        this.f8899 = c2881.f8911;
    }

    /* JADX INFO: renamed from: ʽᵎ.ˑ$ʼ, reason: contains not printable characters */
    public static final class C2881 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private C2867 f8900;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private C2867 f8901;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private C2867 f8902;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private C2867 f8903;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private InterfaceC2866 f8904;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private InterfaceC2866 f8905;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private InterfaceC2866 f8906;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private InterfaceC2866 f8907;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private C2869 f8908;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private C2869 f8909;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private C2869 f8910;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private C2869 f8911;

        public C2881() {
            this.f8900 = C2876.m7691();
            this.f8901 = C2876.m7691();
            this.f8902 = C2876.m7691();
            this.f8903 = C2876.m7691();
            this.f8904 = new C2864(0.0f);
            this.f8905 = new C2864(0.0f);
            this.f8906 = new C2864(0.0f);
            this.f8907 = new C2864(0.0f);
            this.f8908 = C2876.m7692();
            this.f8909 = C2876.m7692();
            this.f8910 = C2876.m7692();
            this.f8911 = C2876.m7692();
        }

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        private static float m7733(C2867 c2867) {
            if (c2867 instanceof C2878) {
                return ((C2878) c2867).f8886;
            }
            if (c2867 instanceof C2868) {
                return ((C2868) c2867).f8835;
            }
            return -1.0f;
        }

        /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
        public C2881 m7734(int i, InterfaceC2866 interfaceC2866) {
            return m7736(C2876.m7690(i)).m7737(interfaceC2866);
        }

        /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
        public C2881 m7735(float f) {
            this.f8905 = new C2864(f);
            return this;
        }

        /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
        public C2881 m7736(C2867 c2867) {
            this.f8901 = c2867;
            float fM7733 = m7733(c2867);
            if (fM7733 != -1.0f) {
                m7735(fM7733);
            }
            return this;
        }

        /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
        public C2881 m7737(InterfaceC2866 interfaceC2866) {
            this.f8905 = interfaceC2866;
            return this;
        }

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public C2879 m7738() {
            return new C2879(this);
        }

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        public C2881 m7739(float f) {
            return m7742(f).m7735(f).m7749(f).m7745(f);
        }

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        public C2881 m7740(InterfaceC2866 interfaceC2866) {
            return m7744(interfaceC2866).m7737(interfaceC2866).m7750(interfaceC2866).m7746(interfaceC2866);
        }

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        public C2881 m7741(int i, InterfaceC2866 interfaceC2866) {
            return m7743(C2876.m7690(i)).m7746(interfaceC2866);
        }

        /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
        public C2881 m7742(float f) {
            this.f8904 = new C2864(f);
            return this;
        }

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        public C2881 m7743(C2867 c2867) {
            this.f8903 = c2867;
            float fM7733 = m7733(c2867);
            if (fM7733 != -1.0f) {
                m7745(fM7733);
            }
            return this;
        }

        /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
        public C2881 m7744(InterfaceC2866 interfaceC2866) {
            this.f8904 = interfaceC2866;
            return this;
        }

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        public C2881 m7745(float f) {
            this.f8907 = new C2864(f);
            return this;
        }

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        public C2881 m7746(InterfaceC2866 interfaceC2866) {
            this.f8907 = interfaceC2866;
            return this;
        }

        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        public C2881 m7747(int i, InterfaceC2866 interfaceC2866) {
            return m7748(C2876.m7690(i)).m7750(interfaceC2866);
        }

        /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
        public C2881 m7748(C2867 c2867) {
            this.f8902 = c2867;
            float fM7733 = m7733(c2867);
            if (fM7733 != -1.0f) {
                m7749(fM7733);
            }
            return this;
        }

        /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
        public C2881 m7749(float f) {
            this.f8906 = new C2864(f);
            return this;
        }

        /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
        public C2881 m7750(InterfaceC2866 interfaceC2866) {
            this.f8906 = interfaceC2866;
            return this;
        }

        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        public C2881 m7751(int i, InterfaceC2866 interfaceC2866) {
            return m7752(C2876.m7690(i)).m7744(interfaceC2866);
        }

        /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
        public C2881 m7752(C2867 c2867) {
            this.f8900 = c2867;
            float fM7733 = m7733(c2867);
            if (fM7733 != -1.0f) {
                m7742(fM7733);
            }
            return this;
        }

        public C2881(C2879 c2879) {
            this.f8900 = C2876.m7691();
            this.f8901 = C2876.m7691();
            this.f8902 = C2876.m7691();
            this.f8903 = C2876.m7691();
            this.f8904 = new C2864(0.0f);
            this.f8905 = new C2864(0.0f);
            this.f8906 = new C2864(0.0f);
            this.f8907 = new C2864(0.0f);
            this.f8908 = C2876.m7692();
            this.f8909 = C2876.m7692();
            this.f8910 = C2876.m7692();
            this.f8911 = C2876.m7692();
            this.f8900 = c2879.f8888;
            this.f8901 = c2879.f8889;
            this.f8902 = c2879.f8890;
            this.f8903 = c2879.f8891;
            this.f8904 = c2879.f8892;
            this.f8905 = c2879.f8893;
            this.f8906 = c2879.f8894;
            this.f8907 = c2879.f8895;
            this.f8908 = c2879.f8896;
            this.f8909 = c2879.f8897;
            this.f8910 = c2879.f8898;
            this.f8911 = c2879.f8899;
        }
    }

    public C2879() {
        this.f8888 = C2876.m7691();
        this.f8889 = C2876.m7691();
        this.f8890 = C2876.m7691();
        this.f8891 = C2876.m7691();
        this.f8892 = new C2864(0.0f);
        this.f8893 = new C2864(0.0f);
        this.f8894 = new C2864(0.0f);
        this.f8895 = new C2864(0.0f);
        this.f8896 = C2876.m7692();
        this.f8897 = C2876.m7692();
        this.f8898 = C2876.m7692();
        this.f8899 = C2876.m7692();
    }
}
