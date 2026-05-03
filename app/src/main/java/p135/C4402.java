package p135;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p129.C4256;

/* JADX INFO: renamed from: ⁱ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C4402 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static C4403 m9828(C4403 c4403, int i, int i2, boolean z, int i3) {
        return c4403 != null ? c4403 : z ? new C4403(i, i3, i2) : new C4403(i, i2);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static Shader m9829(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayM9859 = C4413.m9859(resources, theme, attributeSet, C4256.f11701);
        float fM9854 = C4413.m9854(typedArrayM9859, xmlPullParser, "startX", C4256.f11672, 0.0f);
        float fM98542 = C4413.m9854(typedArrayM9859, xmlPullParser, "startY", C4256.f11690, 0.0f);
        float fM98543 = C4413.m9854(typedArrayM9859, xmlPullParser, "endX", C4256.f11676, 0.0f);
        float fM98544 = C4413.m9854(typedArrayM9859, xmlPullParser, "endY", C4256.f11680, 0.0f);
        float fM98545 = C4413.m9854(typedArrayM9859, xmlPullParser, "centerX", C4256.f11695, 0.0f);
        float fM98546 = C4413.m9854(typedArrayM9859, xmlPullParser, "centerY", C4256.f11666, 0.0f);
        int iM9855 = C4413.m9855(typedArrayM9859, xmlPullParser, "type", C4256.f11693, 0);
        int iM9850 = C4413.m9850(typedArrayM9859, xmlPullParser, "startColor", C4256.f11702, 0);
        boolean zM9858 = C4413.m9858(xmlPullParser, "centerColor");
        int iM98502 = C4413.m9850(typedArrayM9859, xmlPullParser, "centerColor", C4256.f11674, 0);
        int iM98503 = C4413.m9850(typedArrayM9859, xmlPullParser, "endColor", C4256.f11703, 0);
        int iM98552 = C4413.m9855(typedArrayM9859, xmlPullParser, "tileMode", C4256.f11668, 0);
        float fM98547 = C4413.m9854(typedArrayM9859, xmlPullParser, "gradientRadius", C4256.f11670, 0.0f);
        typedArrayM9859.recycle();
        C4403 c4403M9828 = m9828(m9830(resources, xmlPullParser, attributeSet, theme), iM9850, iM98503, zM9858, iM98502);
        if (iM9855 != 1) {
            return iM9855 != 2 ? new LinearGradient(fM9854, fM98542, fM98543, fM98544, c4403M9828.f11946, c4403M9828.f11947, m9831(iM98552)) : new SweepGradient(fM98545, fM98546, c4403M9828.f11946, c4403M9828.f11947);
        }
        if (fM98547 > 0.0f) {
            return new RadialGradient(fM98545, fM98546, fM98547, c4403M9828.f11946, c4403M9828.f11947, m9831(iM98552));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0085, code lost:
    
        if (r4.size() <= 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008c, code lost:
    
        return new p135.C4402.C4403(r4, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008d, code lost:
    
        return null;
     */
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static p135.C4402.C4403 m9830(android.content.res.Resources r9, org.xmlpull.v1.XmlPullParser r10, android.util.AttributeSet r11, android.content.res.Resources.Theme r12) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            int r0 = r10.getDepth()
            r1 = 1
            int r0 = r0 + r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 20
            r2.<init>(r3)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r3)
        L12:
            int r3 = r10.next()
            if (r3 == r1) goto L81
            int r5 = r10.getDepth()
            if (r5 >= r0) goto L21
            r6 = 3
            if (r3 == r6) goto L81
        L21:
            r6 = 2
            if (r3 == r6) goto L25
            goto L12
        L25:
            if (r5 > r0) goto L12
            java.lang.String r3 = r10.getName()
            java.lang.String r5 = "item"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L34
            goto L12
        L34:
            int[] r3 = p129.C4256.f11678
            android.content.res.TypedArray r3 = p135.C4413.m9859(r9, r12, r11, r3)
            int r5 = p129.C4256.f11684
            boolean r6 = r3.hasValue(r5)
            int r7 = p129.C4256.f11682
            boolean r8 = r3.hasValue(r7)
            if (r6 == 0) goto L66
            if (r8 == 0) goto L66
            r6 = 0
            int r5 = r3.getColor(r5, r6)
            r6 = 0
            float r6 = r3.getFloat(r7, r6)
            r3.recycle()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r4.add(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r6)
            r2.add(r3)
            goto L12
        L66:
            org.xmlpull.v1.XmlPullParserException r9 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r10 = r10.getPositionDescription()
            r11.append(r10)
            java.lang.String r10 = ": <item> tag requires a 'color' attribute and a 'offset' attribute!"
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            r9.<init>(r10)
            throw r9
        L81:
            int r9 = r4.size()
            if (r9 <= 0) goto L8d
            ⁱ.ʿ$ʻ r9 = new ⁱ.ʿ$ʻ
            r9.<init>(r4, r2)
            return r9
        L8d:
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p135.C4402.m9830(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):ⁱ.ʿ$ʻ");
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static Shader.TileMode m9831(int i) {
        return i != 1 ? i != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT;
    }

    /* JADX INFO: renamed from: ⁱ.ʿ$ʻ, reason: contains not printable characters */
    static final class C4403 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final int[] f11946;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final float[] f11947;

        C4403(List<Integer> list, List<Float> list2) {
            int size = list.size();
            this.f11946 = new int[size];
            this.f11947 = new float[size];
            for (int i = 0; i < size; i++) {
                this.f11946[i] = list.get(i).intValue();
                this.f11947[i] = list2.get(i).floatValue();
            }
        }

        C4403(int i, int i2) {
            this.f11946 = new int[]{i, i2};
            this.f11947 = new float[]{0.0f, 1.0f};
        }

        C4403(int i, int i2, int i3) {
            this.f11946 = new int[]{i, i2, i3};
            this.f11947 = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
