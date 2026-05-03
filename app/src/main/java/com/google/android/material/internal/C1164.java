package com.google.android.material.internal;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import java.lang.reflect.Constructor;
import p055.C2825;

/* JADX INFO: renamed from: com.google.android.material.internal.ٴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1164 {

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    static final int f4050;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private static boolean f4051;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private static Constructor<StaticLayout> f4052;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private static Object f4053;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private CharSequence f4054;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final TextPaint f4055;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final int f4056;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f4058;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f4065;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f4057 = 0;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private Layout.Alignment f4059 = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f4060 = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private float f4061 = 0.0f;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private float f4062 = 1.0f;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f4063 = f4050;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean f4064 = true;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private TextUtils.TruncateAt f4066 = null;

    /* JADX INFO: renamed from: com.google.android.material.internal.ٴ$ʻ, reason: contains not printable characters */
    static class C1165 extends Exception {
        C1165(Throwable th) {
            super("Error thrown initializing StaticLayout " + th.getMessage(), th);
        }
    }

    static {
        f4050 = Build.VERSION.SDK_INT >= 23 ? 1 : 0;
    }

    private C1164(CharSequence charSequence, TextPaint textPaint, int i) {
        this.f4054 = charSequence;
        this.f4055 = textPaint;
        this.f4056 = i;
        this.f4058 = charSequence.length();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m4532() throws C1165 {
        Class<?> clsM4531;
        if (f4051) {
            return;
        }
        try {
            boolean z = this.f4065 && Build.VERSION.SDK_INT >= 23;
            if (Build.VERSION.SDK_INT >= 18) {
                clsM4531 = C1163.m4531();
                f4053 = z ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            } else {
                ClassLoader classLoader = C1164.class.getClassLoader();
                String str = this.f4065 ? "RTL" : "LTR";
                Class<?> clsLoadClass = classLoader.loadClass("android.text.TextDirectionHeuristic");
                Class<?> clsLoadClass2 = classLoader.loadClass("android.text.TextDirectionHeuristics");
                f4053 = clsLoadClass2.getField(str).get(clsLoadClass2);
                clsM4531 = clsLoadClass;
            }
            Class cls = Integer.TYPE;
            Class cls2 = Float.TYPE;
            Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, clsM4531, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
            f4052 = declaredConstructor;
            declaredConstructor.setAccessible(true);
            f4051 = true;
        } catch (Exception e) {
            throw new C1165(e);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static C1164 m4533(CharSequence charSequence, TextPaint textPaint, int i) {
        return new C1164(charSequence, textPaint, i);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public StaticLayout m4534() throws C1165 {
        if (this.f4054 == null) {
            this.f4054 = "";
        }
        int iMax = Math.max(0, this.f4056);
        CharSequence charSequenceEllipsize = this.f4054;
        if (this.f4060 == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f4055, iMax, this.f4066);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f4058);
        this.f4058 = iMin;
        if (Build.VERSION.SDK_INT < 23) {
            m4532();
            try {
                return (StaticLayout) ((Constructor) C2825.m7553(f4052)).newInstance(charSequenceEllipsize, Integer.valueOf(this.f4057), Integer.valueOf(this.f4058), this.f4055, Integer.valueOf(iMax), this.f4059, C2825.m7553(f4053), Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.f4064), null, Integer.valueOf(iMax), Integer.valueOf(this.f4060));
            } catch (Exception e) {
                throw new C1165(e);
            }
        }
        if (this.f4065 && this.f4060 == 1) {
            this.f4059 = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f4057, iMin, this.f4055, iMax);
        builderObtain.setAlignment(this.f4059);
        builderObtain.setIncludePad(this.f4064);
        builderObtain.setTextDirection(this.f4065 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f4066;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f4060);
        float f = this.f4061;
        if (f != 0.0f || this.f4062 != 1.0f) {
            builderObtain.setLineSpacing(f, this.f4062);
        }
        if (this.f4060 > 1) {
            builderObtain.setHyphenationFrequency(this.f4063);
        }
        return builderObtain.build();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public C1164 m4535(Layout.Alignment alignment) {
        this.f4059 = alignment;
        return this;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public C1164 m4536(TextUtils.TruncateAt truncateAt) {
        this.f4066 = truncateAt;
        return this;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public C1164 m4537(int i) {
        this.f4063 = i;
        return this;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public C1164 m4538(boolean z) {
        this.f4064 = z;
        return this;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public C1164 m4539(boolean z) {
        this.f4065 = z;
        return this;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public C1164 m4540(float f, float f2) {
        this.f4061 = f;
        this.f4062 = f2;
        return this;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public C1164 m4541(int i) {
        this.f4060 = i;
        return this;
    }
}
