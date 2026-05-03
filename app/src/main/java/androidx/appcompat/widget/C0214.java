package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import p028.C2377;
import p052.C2794;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʼʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0214 {

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static final RectF f849 = new RectF();

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    @SuppressLint({"BanConcurrentHashMap"})
    private static ConcurrentHashMap<String, Method> f850 = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    @SuppressLint({"BanConcurrentHashMap"})
    private static ConcurrentHashMap<String, Field> f851 = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f852 = 0;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean f853 = false;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private float f854 = -1.0f;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private float f855 = -1.0f;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private float f856 = -1.0f;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int[] f857 = new int[0];

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private boolean f858 = false;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private TextPaint f859;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final TextView f860;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final Context f861;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private final C0217 f862;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʼʻ$ʻ, reason: contains not printable characters */
    private static class C0215 extends C0217 {
        C0215() {
        }

        @Override // androidx.appcompat.widget.C0214.C0217
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void mo784(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(C0211.m750(C0214.m766(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR)));
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʼʻ$ʼ, reason: contains not printable characters */
    private static class C0216 extends C0215 {
        C0216() {
        }

        @Override // androidx.appcompat.widget.C0214.C0215, androidx.appcompat.widget.C0214.C0217
        /* JADX INFO: renamed from: ʻ */
        void mo784(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.C0214.C0217
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        boolean mo785(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʼʻ$ʽ, reason: contains not printable characters */
    private static class C0217 {
        C0217() {
        }

        /* JADX INFO: renamed from: ʻ */
        void mo784(StaticLayout.Builder builder, TextView textView) {
        }

        /* JADX INFO: renamed from: ʼ */
        boolean mo785(TextView textView) {
            return ((Boolean) C0214.m766(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    C0214(TextView textView) {
        this.f860 = textView;
        this.f861 = textView.getContext();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            this.f862 = new C0216();
        } else if (i >= 23) {
            this.f862 = new C0215();
        } else {
            this.f862 = new C0217();
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static <T> T m753(Object obj, String str, T t) {
        try {
            Field fieldM763 = m763(str);
            return fieldM763 == null ? t : (T) fieldM763.get(obj);
        } catch (IllegalAccessException e) {
            Log.w("ACTVAutoSizeHelper", "Failed to access TextView#" + str + " member", e);
            return t;
        }
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private boolean m754(int i, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f860.getText();
        TransformationMethod transformationMethod = this.f860.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f860)) != null) {
            text = transformation;
        }
        int maxLines = Build.VERSION.SDK_INT >= 16 ? this.f860.getMaxLines() : -1;
        m777(i);
        StaticLayout staticLayoutM771 = m771(text, (Layout.Alignment) m766(this.f860, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutM771.getLineCount() <= maxLines && staticLayoutM771.getLineEnd(staticLayoutM771.getLineCount() - 1) == text.length())) && ((float) staticLayoutM771.getHeight()) <= rectF.bottom;
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private void m755(float f, float f2, float f3) throws IllegalArgumentException {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f + "px) is less or equal to (0px)");
        }
        if (f2 <= f) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f2 + "px) is less or equal to minimum auto-size text size (" + f + "px)");
        }
        if (f3 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f3 + "px) is less or equal to (0px)");
        }
        this.f852 = 1;
        this.f855 = f;
        this.f856 = f2;
        this.f854 = f3;
        this.f858 = false;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int[] m756(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (i > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i)) < 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private boolean m757() {
        return !(this.f860 instanceof C0339);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m758() {
        this.f852 = 0;
        this.f855 = -1.0f;
        this.f856 = -1.0f;
        this.f854 = -1.0f;
        this.f857 = new int[0];
        this.f853 = false;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private StaticLayout m759(CharSequence charSequence, Layout.Alignment alignment, int i, int i2) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.f859, i);
        StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(this.f860.getLineSpacingExtra(), this.f860.getLineSpacingMultiplier()).setIncludePad(this.f860.getIncludeFontPadding()).setBreakStrategy(this.f860.getBreakStrategy()).setHyphenationFrequency(this.f860.getHyphenationFrequency());
        if (i2 == -1) {
            i2 = Integer.MAX_VALUE;
        }
        hyphenationFrequency.setMaxLines(i2);
        try {
            this.f862.mo784(builderObtain, this.f860);
        } catch (ClassCastException unused) {
            Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
        }
        return builderObtain.build();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private StaticLayout m760(CharSequence charSequence, Layout.Alignment alignment, int i) {
        return new StaticLayout(charSequence, this.f859, i, alignment, ((Float) m753(this.f860, "mSpacingMult", Float.valueOf(1.0f))).floatValue(), ((Float) m753(this.f860, "mSpacingAdd", Float.valueOf(0.0f))).floatValue(), ((Boolean) m753(this.f860, "mIncludePad", Boolean.TRUE)).booleanValue());
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private StaticLayout m761(CharSequence charSequence, Layout.Alignment alignment, int i) {
        return new StaticLayout(charSequence, this.f859, i, alignment, this.f860.getLineSpacingMultiplier(), this.f860.getLineSpacingExtra(), this.f860.getIncludeFontPadding());
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int m762(RectF rectF) {
        int length = this.f857.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i = 1;
        int i2 = length - 1;
        int i3 = 0;
        while (i <= i2) {
            int i4 = (i + i2) / 2;
            if (m754(this.f857[i4], rectF)) {
                int i5 = i4 + 1;
                i3 = i;
                i = i5;
            } else {
                i3 = i4 - 1;
                i2 = i3;
            }
        }
        return this.f857[i3];
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private static Field m763(String str) {
        try {
            Field declaredField = f851.get(str);
            if (declaredField == null && (declaredField = TextView.class.getDeclaredField(str)) != null) {
                declaredField.setAccessible(true);
                f851.put(str, declaredField);
            }
            return declaredField;
        } catch (NoSuchFieldException e) {
            Log.w("ACTVAutoSizeHelper", "Failed to access TextView#" + str + " member", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private static Method m764(String str) {
        try {
            Method declaredMethod = f850.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, null)) != null) {
                declaredMethod.setAccessible(true);
                f850.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private void m765(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i = 0; i < length; i++) {
                iArr[i] = typedArray.getDimensionPixelSize(i, -1);
            }
            this.f857 = m756(iArr);
            m767();
        }
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    static <T> T m766(Object obj, String str, T t) {
        try {
            return (T) m764(str).invoke(obj, null);
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e);
            return t;
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private boolean m767() {
        boolean z = this.f857.length > 0;
        this.f858 = z;
        if (z) {
            this.f852 = 1;
            this.f855 = r0[0];
            this.f856 = r0[r1 - 1];
            this.f854 = -1.0f;
        }
        return z;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private void m768(float f) {
        if (f != this.f860.getPaint().getTextSize()) {
            this.f860.getPaint().setTextSize(f);
            boolean zIsInLayout = Build.VERSION.SDK_INT >= 18 ? this.f860.isInLayout() : false;
            if (this.f860.getLayout() != null) {
                this.f853 = false;
                try {
                    Method methodM764 = m764("nullLayouts");
                    if (methodM764 != null) {
                        methodM764.invoke(this.f860, null);
                    }
                } catch (Exception e) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e);
                }
                if (zIsInLayout) {
                    this.f860.forceLayout();
                } else {
                    this.f860.requestLayout();
                }
                this.f860.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private boolean m769() {
        if (m757() && this.f852 == 1) {
            if (!this.f858 || this.f857.length == 0) {
                int iFloor = ((int) Math.floor((this.f856 - this.f855) / this.f854)) + 1;
                int[] iArr = new int[iFloor];
                for (int i = 0; i < iFloor; i++) {
                    iArr[i] = Math.round(this.f855 + (i * this.f854));
                }
                this.f857 = m756(iArr);
            }
            this.f853 = true;
        } else {
            this.f853 = false;
        }
        return this.f853;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void m770() {
        if (m778()) {
            if (this.f853) {
                if (this.f860.getMeasuredHeight() <= 0 || this.f860.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f862.mo785(this.f860) ? 1048576 : (this.f860.getMeasuredWidth() - this.f860.getTotalPaddingLeft()) - this.f860.getTotalPaddingRight();
                int height = (this.f860.getHeight() - this.f860.getCompoundPaddingBottom()) - this.f860.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f849;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fM762 = m762(rectF);
                        if (fM762 != this.f860.getTextSize()) {
                            m783(0, fM762);
                        }
                    } finally {
                    }
                }
            }
            this.f853 = true;
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    StaticLayout m771(CharSequence charSequence, Layout.Alignment alignment, int i, int i2) {
        int i3 = Build.VERSION.SDK_INT;
        return i3 >= 23 ? m759(charSequence, alignment, i, i2) : i3 >= 16 ? m761(charSequence, alignment, i) : m760(charSequence, alignment, i);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    int m772() {
        return Math.round(this.f856);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    int m773() {
        return Math.round(this.f855);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    int m774() {
        return Math.round(this.f854);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    int[] m775() {
        return this.f857;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    int m776() {
        return this.f852;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    void m777(int i) {
        TextPaint textPaint = this.f859;
        if (textPaint == null) {
            this.f859 = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f859.set(this.f860.getPaint());
        this.f859.setTextSize(i);
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    boolean m778() {
        return m757() && this.f852 != 0;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    void m779(AttributeSet attributeSet, int i) {
        int resourceId;
        Context context = this.f861;
        int[] iArr = C2794.f7900;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        TextView textView = this.f860;
        C2377.m6313(textView, textView.getContext(), iArr, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        int i2 = C2794.f7905;
        if (typedArrayObtainStyledAttributes.hasValue(i2)) {
            this.f852 = typedArrayObtainStyledAttributes.getInt(i2, 0);
        }
        int i3 = C2794.f7904;
        float dimension = typedArrayObtainStyledAttributes.hasValue(i3) ? typedArrayObtainStyledAttributes.getDimension(i3, -1.0f) : -1.0f;
        int i4 = C2794.f7902;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(i4) ? typedArrayObtainStyledAttributes.getDimension(i4, -1.0f) : -1.0f;
        int i5 = C2794.f7901;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(i5) ? typedArrayObtainStyledAttributes.getDimension(i5, -1.0f) : -1.0f;
        int i6 = C2794.f7903;
        if (typedArrayObtainStyledAttributes.hasValue(i6) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(i6, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            m765(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!m757()) {
            this.f852 = 0;
            return;
        }
        if (this.f852 == 1) {
            if (!this.f858) {
                DisplayMetrics displayMetrics = this.f861.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                m755(dimension2, dimension3, dimension);
            }
            m769();
        }
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    void m780(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (m757()) {
            DisplayMetrics displayMetrics = this.f861.getResources().getDisplayMetrics();
            m755(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (m769()) {
                m770();
            }
        }
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    void m781(int[] iArr, int i) throws IllegalArgumentException {
        if (m757()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f861.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArrCopyOf[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                this.f857 = m756(iArrCopyOf);
                if (!m767()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f858 = false;
            }
            if (m769()) {
                m770();
            }
        }
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    void m782(int i) {
        if (m757()) {
            if (i == 0) {
                m758();
                return;
            }
            if (i != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i);
            }
            DisplayMetrics displayMetrics = this.f861.getResources().getDisplayMetrics();
            m755(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (m769()) {
                m770();
            }
        }
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    void m783(int i, float f) {
        Context context = this.f861;
        m768(TypedValue.applyDimension(i, f, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
