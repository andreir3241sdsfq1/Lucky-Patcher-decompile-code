package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p135.C4413;
import p137.C4423;

/* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0894 {

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.ˋ$ʻ, reason: contains not printable characters */
    private static class C0895 implements TypeEvaluator<C4423.C4425[]> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private C4423.C4425[] f3147;

        C0895() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C4423.C4425[] evaluate(float f, C4423.C4425[] c4425Arr, C4423.C4425[] c4425Arr2) {
            if (!C4423.m9895(c4425Arr, c4425Arr2)) {
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!C4423.m9895(this.f3147, c4425Arr)) {
                this.f3147 = C4423.m9899(c4425Arr);
            }
            for (int i = 0; i < c4425Arr.length; i++) {
                this.f3147[i].m9908(c4425Arr[i], c4425Arr2[i], f);
            }
            return this.f3147;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static Animator m3420(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, float f) throws XmlPullParserException, IOException {
        return m3421(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser), null, 0, f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dd, code lost:
    
        if (r23 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00df, code lost:
    
        if (r13 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e1, code lost:
    
        r1 = new android.animation.Animator[r13.size()];
        r2 = r13.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ef, code lost:
    
        if (r2.hasNext() == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f1, code lost:
    
        r1[r14] = (android.animation.Animator) r2.next();
        r14 = r14 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00fd, code lost:
    
        if (r24 != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ff, code lost:
    
        r23.playTogether(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0103, code lost:
    
        r23.playSequentially(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0106, code lost:
    
        return r0;
     */
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.animation.Animator m3421(android.content.Context r18, android.content.res.Resources r19, android.content.res.Resources.Theme r20, org.xmlpull.v1.XmlPullParser r21, android.util.AttributeSet r22, android.animation.AnimatorSet r23, int r24, float r25) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.C0894.m3421(android.content.Context, android.content.res.Resources, android.content.res.Resources$Theme, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.animation.AnimatorSet, int, float):android.animation.Animator");
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static Keyframe m3422(Keyframe keyframe, float f) {
        return keyframe.getType() == Float.TYPE ? Keyframe.ofFloat(f) : keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f) : Keyframe.ofObject(f);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static void m3423(Keyframe[] keyframeArr, float f, int i, int i2) {
        float f2 = f / ((i2 - i) + 2);
        while (i <= i2) {
            keyframeArr[i].setFraction(keyframeArr[i - 1].getFraction() + f2);
            i++;
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static PropertyValuesHolder m3424(TypedArray typedArray, int i, int i2, int i3, String str) {
        PropertyValuesHolder propertyValuesHolderOfFloat;
        PropertyValuesHolder propertyValuesHolderOfObject;
        TypedValue typedValuePeekValue = typedArray.peekValue(i2);
        boolean z = typedValuePeekValue != null;
        int i4 = z ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i3);
        boolean z2 = typedValuePeekValue2 != null;
        int i5 = z2 ? typedValuePeekValue2.type : 0;
        if (i == 4) {
            i = ((z && m3427(i4)) || (z2 && m3427(i5))) ? 3 : 0;
        }
        boolean z3 = i == 0;
        PropertyValuesHolder propertyValuesHolderOfInt = null;
        if (i != 2) {
            C0896 c0896M3440 = i == 3 ? C0896.m3440() : null;
            if (z3) {
                if (z) {
                    float dimension = i4 == 5 ? typedArray.getDimension(i2, 0.0f) : typedArray.getFloat(i2, 0.0f);
                    if (z2) {
                        propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
                    } else {
                        propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension);
                    }
                } else {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
                }
                propertyValuesHolderOfInt = propertyValuesHolderOfFloat;
            } else if (z) {
                int dimension2 = i4 == 5 ? (int) typedArray.getDimension(i2, 0.0f) : m3427(i4) ? typedArray.getColor(i2, 0) : typedArray.getInt(i2, 0);
                if (z2) {
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, dimension2, i5 == 5 ? (int) typedArray.getDimension(i3, 0.0f) : m3427(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0));
                } else {
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, dimension2);
                }
            } else if (z2) {
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, i5 == 5 ? (int) typedArray.getDimension(i3, 0.0f) : m3427(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0));
            }
            if (propertyValuesHolderOfInt == null || c0896M3440 == null) {
                return propertyValuesHolderOfInt;
            }
            propertyValuesHolderOfInt.setEvaluator(c0896M3440);
            return propertyValuesHolderOfInt;
        }
        String string = typedArray.getString(i2);
        String string2 = typedArray.getString(i3);
        C4423.C4425[] c4425ArrM9897 = C4423.m9897(string);
        C4423.C4425[] c4425ArrM98972 = C4423.m9897(string2);
        if (c4425ArrM9897 == null && c4425ArrM98972 == null) {
            return null;
        }
        if (c4425ArrM9897 == null) {
            if (c4425ArrM98972 != null) {
                return PropertyValuesHolder.ofObject(str, new C0895(), c4425ArrM98972);
            }
            return null;
        }
        C0895 c0895 = new C0895();
        if (c4425ArrM98972 == null) {
            propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, c0895, c4425ArrM9897);
        } else {
            if (!C4423.m9895(c4425ArrM9897, c4425ArrM98972)) {
                throw new InflateException(" Can't morph from " + string + " to " + string2);
            }
            propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, c0895, c4425ArrM9897, c4425ArrM98972);
        }
        return propertyValuesHolderOfObject;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static int m3425(TypedArray typedArray, int i, int i2) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        boolean z = typedValuePeekValue != null;
        int i3 = z ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i2);
        boolean z2 = typedValuePeekValue2 != null;
        return ((z && m3427(i3)) || (z2 && m3427(z2 ? typedValuePeekValue2.type : 0))) ? 3 : 0;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static int m3426(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray typedArrayM9859 = C4413.m9859(resources, theme, attributeSet, C0882.f3131);
        int i = 0;
        TypedValue typedValueM9860 = C4413.m9860(typedArrayM9859, xmlPullParser, "value", 0);
        if (typedValueM9860 != null && m3427(typedValueM9860.type)) {
            i = 3;
        }
        typedArrayM9859.recycle();
        return i;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static boolean m3427(int i) {
        return i >= 28 && i <= 31;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static Animator m3428(Context context, int i) throws Resources.NotFoundException {
        return Build.VERSION.SDK_INT >= 24 ? AnimatorInflater.loadAnimator(context, i) : m3429(context, context.getResources(), context.getTheme(), i);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static Animator m3429(Context context, Resources resources, Resources.Theme theme, int i) throws Resources.NotFoundException {
        return m3430(context, resources, theme, i, 1.0f);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static Animator m3430(Context context, Resources resources, Resources.Theme theme, int i, float f) throws Resources.NotFoundException {
        XmlResourceParser animation = null;
        try {
            try {
                try {
                    animation = resources.getAnimation(i);
                    return m3420(context, resources, theme, animation, f);
                } catch (XmlPullParserException e) {
                    Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i));
                    notFoundException.initCause(e);
                    throw notFoundException;
                }
            } catch (IOException e2) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i));
                notFoundException2.initCause(e2);
                throw notFoundException2;
            }
        } finally {
            if (animation != null) {
                animation.close();
            }
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static ValueAnimator m3431(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
        TypedArray typedArrayM9859 = C4413.m9859(resources, theme, attributeSet, C0882.f3128);
        TypedArray typedArrayM98592 = C4413.m9859(resources, theme, attributeSet, C0882.f3132);
        if (valueAnimator == null) {
            valueAnimator = new ValueAnimator();
        }
        m3436(valueAnimator, typedArrayM9859, typedArrayM98592, f, xmlPullParser);
        int iM9856 = C4413.m9856(typedArrayM9859, xmlPullParser, "interpolator", 0, 0);
        if (iM9856 > 0) {
            valueAnimator.setInterpolator(C0893.m3419(context, iM9856));
        }
        typedArrayM9859.recycle();
        if (typedArrayM98592 != null) {
            typedArrayM98592.recycle();
        }
        return valueAnimator;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private static Keyframe m3432(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, int i, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        TypedArray typedArrayM9859 = C4413.m9859(resources, theme, attributeSet, C0882.f3131);
        float fM9854 = C4413.m9854(typedArrayM9859, xmlPullParser, "fraction", 3, -1.0f);
        TypedValue typedValueM9860 = C4413.m9860(typedArrayM9859, xmlPullParser, "value", 0);
        boolean z = typedValueM9860 != null;
        if (i == 4) {
            i = (z && m3427(typedValueM9860.type)) ? 3 : 0;
        }
        Keyframe keyframeOfInt = z ? i != 0 ? (i == 1 || i == 3) ? Keyframe.ofInt(fM9854, C4413.m9855(typedArrayM9859, xmlPullParser, "value", 0, 0)) : null : Keyframe.ofFloat(fM9854, C4413.m9854(typedArrayM9859, xmlPullParser, "value", 0, 0.0f)) : i == 0 ? Keyframe.ofFloat(fM9854) : Keyframe.ofInt(fM9854);
        int iM9856 = C4413.m9856(typedArrayM9859, xmlPullParser, "interpolator", 1, 0);
        if (iM9856 > 0) {
            keyframeOfInt.setInterpolator(C0893.m3419(context, iM9856));
        }
        typedArrayM9859.recycle();
        return keyframeOfInt;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private static ObjectAnimator m3433(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, float f, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        m3431(context, resources, theme, attributeSet, objectAnimator, f, xmlPullParser);
        return objectAnimator;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private static PropertyValuesHolder m3434(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, String str, int i) throws XmlPullParserException, IOException {
        int size;
        PropertyValuesHolder propertyValuesHolderOfKeyframe = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                break;
            }
            if (xmlPullParser.getName().equals("keyframe")) {
                if (i == 4) {
                    i = m3426(resources, theme, Xml.asAttributeSet(xmlPullParser), xmlPullParser);
                }
                Keyframe keyframeM3432 = m3432(context, resources, theme, Xml.asAttributeSet(xmlPullParser), i, xmlPullParser);
                if (keyframeM3432 != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(keyframeM3432);
                }
                xmlPullParser.next();
            }
        }
        if (arrayList != null && (size = arrayList.size()) > 0) {
            Keyframe keyframe = (Keyframe) arrayList.get(0);
            Keyframe keyframe2 = (Keyframe) arrayList.get(size - 1);
            float fraction = keyframe2.getFraction();
            if (fraction < 1.0f) {
                if (fraction < 0.0f) {
                    keyframe2.setFraction(1.0f);
                } else {
                    arrayList.add(arrayList.size(), m3422(keyframe2, 1.0f));
                    size++;
                }
            }
            float fraction2 = keyframe.getFraction();
            if (fraction2 != 0.0f) {
                if (fraction2 < 0.0f) {
                    keyframe.setFraction(0.0f);
                } else {
                    arrayList.add(0, m3422(keyframe, 0.0f));
                    size++;
                }
            }
            Keyframe[] keyframeArr = new Keyframe[size];
            arrayList.toArray(keyframeArr);
            for (int i2 = 0; i2 < size; i2++) {
                Keyframe keyframe3 = keyframeArr[i2];
                if (keyframe3.getFraction() < 0.0f) {
                    if (i2 == 0) {
                        keyframe3.setFraction(0.0f);
                    } else {
                        int i3 = size - 1;
                        if (i2 == i3) {
                            keyframe3.setFraction(1.0f);
                        } else {
                            int i4 = i2;
                            for (int i5 = i2 + 1; i5 < i3 && keyframeArr[i5].getFraction() < 0.0f; i5++) {
                                i4 = i5;
                            }
                            m3423(keyframeArr, keyframeArr[i4 + 1].getFraction() - keyframeArr[i2 - 1].getFraction(), i2, i4);
                        }
                    }
                }
            }
            propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(str, keyframeArr);
            if (i == 3) {
                propertyValuesHolderOfKeyframe.setEvaluator(C0896.m3440());
            }
        }
        return propertyValuesHolderOfKeyframe;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private static PropertyValuesHolder[] m3435(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int i;
        PropertyValuesHolder[] propertyValuesHolderArr = null;
        ArrayList arrayList = null;
        while (true) {
            int eventType = xmlPullParser.getEventType();
            if (eventType == 3 || eventType == 1) {
                break;
            }
            if (eventType != 2) {
                xmlPullParser.next();
            } else {
                if (xmlPullParser.getName().equals("propertyValuesHolder")) {
                    TypedArray typedArrayM9859 = C4413.m9859(resources, theme, attributeSet, C0882.f3130);
                    String strM9857 = C4413.m9857(typedArrayM9859, xmlPullParser, "propertyName", 3);
                    int iM9855 = C4413.m9855(typedArrayM9859, xmlPullParser, "valueType", 2, 4);
                    PropertyValuesHolder propertyValuesHolderM3434 = m3434(context, resources, theme, xmlPullParser, strM9857, iM9855);
                    if (propertyValuesHolderM3434 == null) {
                        propertyValuesHolderM3434 = m3424(typedArrayM9859, iM9855, 0, 1, strM9857);
                    }
                    if (propertyValuesHolderM3434 != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(propertyValuesHolderM3434);
                    }
                    typedArrayM9859.recycle();
                }
                xmlPullParser.next();
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            propertyValuesHolderArr = new PropertyValuesHolder[size];
            for (i = 0; i < size; i++) {
                propertyValuesHolderArr[i] = (PropertyValuesHolder) arrayList.get(i);
            }
        }
        return propertyValuesHolderArr;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private static void m3436(ValueAnimator valueAnimator, TypedArray typedArray, TypedArray typedArray2, float f, XmlPullParser xmlPullParser) {
        long jM9855 = C4413.m9855(typedArray, xmlPullParser, "duration", 1, 300);
        long jM98552 = C4413.m9855(typedArray, xmlPullParser, "startOffset", 2, 0);
        int iM9855 = C4413.m9855(typedArray, xmlPullParser, "valueType", 7, 4);
        if (C4413.m9858(xmlPullParser, "valueFrom") && C4413.m9858(xmlPullParser, "valueTo")) {
            if (iM9855 == 4) {
                iM9855 = m3425(typedArray, 5, 6);
            }
            PropertyValuesHolder propertyValuesHolderM3424 = m3424(typedArray, iM9855, 5, 6, "");
            if (propertyValuesHolderM3424 != null) {
                valueAnimator.setValues(propertyValuesHolderM3424);
            }
        }
        valueAnimator.setDuration(jM9855);
        valueAnimator.setStartDelay(jM98552);
        valueAnimator.setRepeatCount(C4413.m9855(typedArray, xmlPullParser, "repeatCount", 3, 0));
        valueAnimator.setRepeatMode(C4413.m9855(typedArray, xmlPullParser, "repeatMode", 4, 1));
        if (typedArray2 != null) {
            m3437(valueAnimator, typedArray2, iM9855, f, xmlPullParser);
        }
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private static void m3437(ValueAnimator valueAnimator, TypedArray typedArray, int i, float f, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator;
        String strM9857 = C4413.m9857(typedArray, xmlPullParser, "pathData", 1);
        if (strM9857 == null) {
            objectAnimator.setPropertyName(C4413.m9857(typedArray, xmlPullParser, "propertyName", 0));
            return;
        }
        String strM98572 = C4413.m9857(typedArray, xmlPullParser, "propertyXName", 2);
        String strM98573 = C4413.m9857(typedArray, xmlPullParser, "propertyYName", 3);
        if (i != 2) {
        }
        if (strM98572 != null || strM98573 != null) {
            m3438(C4423.m9898(strM9857), objectAnimator, f * 0.5f, strM98572, strM98573);
            return;
        }
        throw new InflateException(typedArray.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private static void m3438(Path path, ObjectAnimator objectAnimator, float f, String str, String str2) {
        int i = 1;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        ArrayList arrayList = new ArrayList();
        float f2 = 0.0f;
        arrayList.add(Float.valueOf(0.0f));
        float length = 0.0f;
        do {
            length += pathMeasure.getLength();
            arrayList.add(Float.valueOf(length));
        } while (pathMeasure.nextContour());
        PathMeasure pathMeasure2 = new PathMeasure(path, false);
        int iMin = Math.min(100, ((int) (length / f)) + 1);
        float[] fArr = new float[iMin];
        float[] fArr2 = new float[iMin];
        float[] fArr3 = new float[2];
        float f3 = length / (iMin - 1);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= iMin) {
                break;
            }
            pathMeasure2.getPosTan(f2 - ((Float) arrayList.get(i3)).floatValue(), fArr3, null);
            fArr[i2] = fArr3[0];
            fArr2[i2] = fArr3[1];
            f2 += f3;
            int i4 = i3 + 1;
            if (i4 < arrayList.size() && f2 > ((Float) arrayList.get(i4)).floatValue()) {
                pathMeasure2.nextContour();
                i3 = i4;
            }
            i = 1;
            i2++;
        }
        PropertyValuesHolder propertyValuesHolderOfFloat = str != null ? PropertyValuesHolder.ofFloat(str, fArr) : null;
        PropertyValuesHolder propertyValuesHolderOfFloat2 = str2 != null ? PropertyValuesHolder.ofFloat(str2, fArr2) : null;
        if (propertyValuesHolderOfFloat == null) {
            PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[i];
            propertyValuesHolderArr[0] = propertyValuesHolderOfFloat2;
            objectAnimator.setValues(propertyValuesHolderArr);
        } else if (propertyValuesHolderOfFloat2 == null) {
            PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[i];
            propertyValuesHolderArr2[0] = propertyValuesHolderOfFloat;
            objectAnimator.setValues(propertyValuesHolderArr2);
        } else {
            PropertyValuesHolder[] propertyValuesHolderArr3 = new PropertyValuesHolder[2];
            propertyValuesHolderArr3[0] = propertyValuesHolderOfFloat;
            propertyValuesHolderArr3[i] = propertyValuesHolderOfFloat2;
            objectAnimator.setValues(propertyValuesHolderArr3);
        }
    }
}
