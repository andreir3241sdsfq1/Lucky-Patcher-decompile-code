package p001;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import p055.C2820;

/* JADX INFO: renamed from: ʻʻ.ﾞﾞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1862 implements Spannable {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static final Object f5921 = new Object();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Spannable f5922;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C1863 f5923;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final PrecomputedText f5924;

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.f5922.charAt(i);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f5922.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f5922.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f5922.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    @SuppressLint({"NewApi"})
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        return Build.VERSION.SDK_INT >= 29 ? (T[]) this.f5924.getSpans(i, i2, cls) : (T[]) this.f5922.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f5922.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        return this.f5922.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f5924.removeSpan(obj);
        } else {
            this.f5922.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void setSpan(Object obj, int i, int i2, int i3) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f5924.setSpan(obj, i, i2, i3);
        } else {
            this.f5922.setSpan(obj, i, i2, i3);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return this.f5922.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f5922.toString();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public C1863 m5574() {
        return this.f5923;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public PrecomputedText m5575() {
        if (C1835.m5549(this.f5922)) {
            return C1836.m5550(this.f5922);
        }
        return null;
    }

    /* JADX INFO: renamed from: ʻʻ.ﾞﾞ$ʻ, reason: contains not printable characters */
    public static final class C1863 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final TextPaint f5925;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final TextDirectionHeuristic f5926;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final int f5927;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final int f5928;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final PrecomputedText.Params f5929;

        /* JADX INFO: renamed from: ʻʻ.ﾞﾞ$ʻ$ʻ, reason: contains not printable characters */
        public static class C1864 {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            private final TextPaint f5930;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            private TextDirectionHeuristic f5931;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            private int f5932;

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            private int f5933;

            public C1864(TextPaint textPaint) {
                this.f5930 = textPaint;
                int i = Build.VERSION.SDK_INT;
                if (i >= 23) {
                    this.f5932 = 1;
                    this.f5933 = 1;
                } else {
                    this.f5933 = 0;
                    this.f5932 = 0;
                }
                if (i >= 18) {
                    this.f5931 = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                } else {
                    this.f5931 = null;
                }
            }

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            public C1863 m5581() {
                return new C1863(this.f5930, this.f5931, this.f5932, this.f5933);
            }

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            public C1864 m5582(int i) {
                this.f5932 = i;
                return this;
            }

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            public C1864 m5583(int i) {
                this.f5933 = i;
                return this;
            }

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            public C1864 m5584(TextDirectionHeuristic textDirectionHeuristic) {
                this.f5931 = textDirectionHeuristic;
                return this;
            }
        }

        @SuppressLint({"NewApi"})
        C1863(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f5929 = new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f5929 = null;
            }
            this.f5925 = textPaint;
            this.f5926 = textDirectionHeuristic;
            this.f5927 = i;
            this.f5928 = i2;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C1863)) {
                return false;
            }
            C1863 c1863 = (C1863) obj;
            if (m5576(c1863)) {
                return Build.VERSION.SDK_INT < 18 || this.f5926 == c1863.m5579();
            }
            return false;
        }

        public int hashCode() {
            int i = Build.VERSION.SDK_INT;
            return i >= 24 ? C2820.m7545(Float.valueOf(this.f5925.getTextSize()), Float.valueOf(this.f5925.getTextScaleX()), Float.valueOf(this.f5925.getTextSkewX()), Float.valueOf(this.f5925.getLetterSpacing()), Integer.valueOf(this.f5925.getFlags()), this.f5925.getTextLocales(), this.f5925.getTypeface(), Boolean.valueOf(this.f5925.isElegantTextHeight()), this.f5926, Integer.valueOf(this.f5927), Integer.valueOf(this.f5928)) : i >= 21 ? C2820.m7545(Float.valueOf(this.f5925.getTextSize()), Float.valueOf(this.f5925.getTextScaleX()), Float.valueOf(this.f5925.getTextSkewX()), Float.valueOf(this.f5925.getLetterSpacing()), Integer.valueOf(this.f5925.getFlags()), this.f5925.getTextLocale(), this.f5925.getTypeface(), Boolean.valueOf(this.f5925.isElegantTextHeight()), this.f5926, Integer.valueOf(this.f5927), Integer.valueOf(this.f5928)) : i >= 18 ? C2820.m7545(Float.valueOf(this.f5925.getTextSize()), Float.valueOf(this.f5925.getTextScaleX()), Float.valueOf(this.f5925.getTextSkewX()), Integer.valueOf(this.f5925.getFlags()), this.f5925.getTextLocale(), this.f5925.getTypeface(), this.f5926, Integer.valueOf(this.f5927), Integer.valueOf(this.f5928)) : i >= 17 ? C2820.m7545(Float.valueOf(this.f5925.getTextSize()), Float.valueOf(this.f5925.getTextScaleX()), Float.valueOf(this.f5925.getTextSkewX()), Integer.valueOf(this.f5925.getFlags()), this.f5925.getTextLocale(), this.f5925.getTypeface(), this.f5926, Integer.valueOf(this.f5927), Integer.valueOf(this.f5928)) : C2820.m7545(Float.valueOf(this.f5925.getTextSize()), Float.valueOf(this.f5925.getTextScaleX()), Float.valueOf(this.f5925.getTextSkewX()), Integer.valueOf(this.f5925.getFlags()), this.f5925.getTypeface(), this.f5926, Integer.valueOf(this.f5927), Integer.valueOf(this.f5928));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f5925.getTextSize());
            sb.append(", textScaleX=" + this.f5925.getTextScaleX());
            sb.append(", textSkewX=" + this.f5925.getTextSkewX());
            int i = Build.VERSION.SDK_INT;
            if (i >= 21) {
                sb.append(", letterSpacing=" + this.f5925.getLetterSpacing());
                sb.append(", elegantTextHeight=" + this.f5925.isElegantTextHeight());
            }
            if (i >= 24) {
                sb.append(", textLocale=" + this.f5925.getTextLocales());
            } else if (i >= 17) {
                sb.append(", textLocale=" + this.f5925.getTextLocale());
            }
            sb.append(", typeface=" + this.f5925.getTypeface());
            if (i >= 26) {
                sb.append(", variationSettings=" + this.f5925.getFontVariationSettings());
            }
            sb.append(", textDir=" + this.f5926);
            sb.append(", breakStrategy=" + this.f5927);
            sb.append(", hyphenationFrequency=" + this.f5928);
            sb.append("}");
            return sb.toString();
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public boolean m5576(C1863 c1863) {
            int i = Build.VERSION.SDK_INT;
            if ((i >= 23 && (this.f5927 != c1863.m5577() || this.f5928 != c1863.m5578())) || this.f5925.getTextSize() != c1863.m5580().getTextSize() || this.f5925.getTextScaleX() != c1863.m5580().getTextScaleX() || this.f5925.getTextSkewX() != c1863.m5580().getTextSkewX()) {
                return false;
            }
            if ((i >= 21 && (this.f5925.getLetterSpacing() != c1863.m5580().getLetterSpacing() || !TextUtils.equals(this.f5925.getFontFeatureSettings(), c1863.m5580().getFontFeatureSettings()))) || this.f5925.getFlags() != c1863.m5580().getFlags()) {
                return false;
            }
            if (i >= 24) {
                if (!this.f5925.getTextLocales().equals(c1863.m5580().getTextLocales())) {
                    return false;
                }
            } else if (i >= 17 && !this.f5925.getTextLocale().equals(c1863.m5580().getTextLocale())) {
                return false;
            }
            return this.f5925.getTypeface() == null ? c1863.m5580().getTypeface() == null : this.f5925.getTypeface().equals(c1863.m5580().getTypeface());
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public int m5577() {
            return this.f5927;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int m5578() {
            return this.f5928;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public TextDirectionHeuristic m5579() {
            return this.f5926;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public TextPaint m5580() {
            return this.f5925;
        }

        public C1863(PrecomputedText.Params params) {
            this.f5925 = params.getTextPaint();
            this.f5926 = params.getTextDirection();
            this.f5927 = params.getBreakStrategy();
            this.f5928 = params.getHyphenationFrequency();
            this.f5929 = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
