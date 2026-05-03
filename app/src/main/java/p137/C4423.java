package p137;

import android.graphics.Path;
import android.util.Log;
import java.util.ArrayList;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ﹳ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4423 {

    /* JADX INFO: renamed from: ﹳ.ˉ$ʻ, reason: contains not printable characters */
    private static class C4424 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f11966;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        boolean f11967;

        C4424() {
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static void m9894(ArrayList<C4425> arrayList, char c, float[] fArr) {
        arrayList.add(new C4425(c, fArr));
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static boolean m9895(C4425[] c4425Arr, C4425[] c4425Arr2) {
        if (c4425Arr == null || c4425Arr2 == null || c4425Arr.length != c4425Arr2.length) {
            return false;
        }
        for (int i = 0; i < c4425Arr.length; i++) {
            C4425 c4425 = c4425Arr[i];
            char c = c4425.f11968;
            C4425 c44252 = c4425Arr2[i];
            if (c != c44252.f11968 || c4425.f11969.length != c44252.f11969.length) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static float[] m9896(float[] fArr, int i, int i2) {
        if (i > i2) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i < 0 || i > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i3 = i2 - i;
        int iMin = Math.min(i3, length - i);
        float[] fArr2 = new float[i3];
        System.arraycopy(fArr, i, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static C4425[] m9897(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 1;
        int i2 = 0;
        while (i < str.length()) {
            int iM9902 = m9902(str, i);
            String strTrim = str.substring(i2, iM9902).trim();
            if (strTrim.length() > 0) {
                m9894(arrayList, strTrim.charAt(0), m9901(strTrim));
            }
            i2 = iM9902;
            i = iM9902 + 1;
        }
        if (i - i2 == 1 && i2 < str.length()) {
            m9894(arrayList, str.charAt(i2), new float[0]);
        }
        return (C4425[]) arrayList.toArray(new C4425[arrayList.size()]);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static Path m9898(String str) {
        Path path = new Path();
        C4425[] c4425ArrM9897 = m9897(str);
        if (c4425ArrM9897 == null) {
            return null;
        }
        try {
            C4425.m9907(c4425ArrM9897, path);
            return path;
        } catch (RuntimeException e) {
            throw new RuntimeException("Error in parsing " + str, e);
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static C4425[] m9899(C4425[] c4425Arr) {
        if (c4425Arr == null) {
            return null;
        }
        C4425[] c4425Arr2 = new C4425[c4425Arr.length];
        for (int i = 0; i < c4425Arr.length; i++) {
            c4425Arr2[i] = new C4425(c4425Arr[i]);
        }
        return c4425Arr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0039 A[LOOP:0: B:3:0x0007->B:24:0x0039, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003c A[SYNTHETIC] */
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m9900(java.lang.String r8, int r9, p137.C4423.C4424 r10) {
        /*
            r0 = 0
            r10.f11967 = r0
            r1 = r9
            r2 = 0
            r3 = 0
            r4 = 0
        L7:
            int r5 = r8.length()
            if (r1 >= r5) goto L3c
            char r5 = r8.charAt(r1)
            r6 = 32
            r7 = 1
            if (r5 == r6) goto L29
            r6 = 69
            if (r5 == r6) goto L35
            r6 = 101(0x65, float:1.42E-43)
            if (r5 == r6) goto L35
            switch(r5) {
                case 44: goto L29;
                case 45: goto L2c;
                case 46: goto L22;
                default: goto L21;
            }
        L21:
            goto L33
        L22:
            if (r3 != 0) goto L27
            r2 = 0
            r3 = 1
            goto L36
        L27:
            r10.f11967 = r7
        L29:
            r2 = 0
            r4 = 1
            goto L36
        L2c:
            if (r1 == r9) goto L33
            if (r2 != 0) goto L33
            r10.f11967 = r7
            goto L29
        L33:
            r2 = 0
            goto L36
        L35:
            r2 = 1
        L36:
            if (r4 == 0) goto L39
            goto L3c
        L39:
            int r1 = r1 + 1
            goto L7
        L3c:
            r10.f11966 = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p137.C4423.m9900(java.lang.String, int, ﹳ.ˉ$ʻ):void");
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static float[] m9901(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            C4424 c4424 = new C4424();
            int length = str.length();
            int i = 1;
            int i2 = 0;
            while (i < length) {
                m9900(str, i, c4424);
                int i3 = c4424.f11966;
                if (i < i3) {
                    fArr[i2] = Float.parseFloat(str.substring(i, i3));
                    i2++;
                }
                i = c4424.f11967 ? i3 : i3 + 1;
            }
            return m9896(fArr, 0, i2);
        } catch (NumberFormatException e) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int m9902(String str, int i) {
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (((cCharAt - 'A') * (cCharAt - 'Z') <= 0 || (cCharAt - 'a') * (cCharAt - 'z') <= 0) && cCharAt != 'e' && cCharAt != 'E') {
                return i;
            }
            i++;
        }
        return i;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static void m9903(C4425[] c4425Arr, C4425[] c4425Arr2) {
        for (int i = 0; i < c4425Arr2.length; i++) {
            c4425Arr[i].f11968 = c4425Arr2[i].f11968;
            int i2 = 0;
            while (true) {
                float[] fArr = c4425Arr2[i].f11969;
                if (i2 < fArr.length) {
                    c4425Arr[i].f11969[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ﹳ.ˉ$ʼ, reason: contains not printable characters */
    public static class C4425 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public char f11968;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public float[] f11969;

        C4425(char c, float[] fArr) {
            this.f11968 = c;
            this.f11969 = fArr;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private static void m9904(Path path, float[] fArr, char c, char c2, float[] fArr2) {
            int i;
            int i2;
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            float f7;
            float f8;
            char c3 = c2;
            float f9 = fArr[0];
            float f10 = fArr[1];
            float f11 = fArr[2];
            float f12 = fArr[3];
            float f13 = fArr[4];
            float f14 = fArr[5];
            switch (c3) {
                case 'A':
                case 'a':
                    i = 7;
                    break;
                case 'C':
                case 'c':
                    i = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case R.styleable.AppCompatTheme_windowActionBarOverlay /* 118 */:
                    i = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i = 2;
                    break;
                case 'Q':
                case 'S':
                case R.styleable.AppCompatTheme_toolbarStyle /* 113 */:
                case R.styleable.AppCompatTheme_tooltipFrameBackground /* 115 */:
                    i = 4;
                    break;
                case 'Z':
                case R.styleable.AppCompatTheme_windowFixedWidthMajor /* 122 */:
                    path.close();
                    path.moveTo(f13, f14);
                    f9 = f13;
                    f11 = f9;
                    f10 = f14;
                    f12 = f10;
                    i = 2;
                    break;
            }
            float f15 = f9;
            float f16 = f10;
            float f17 = f13;
            float f18 = f14;
            int i3 = 0;
            char c4 = c;
            while (i3 < fArr2.length) {
                if (c3 != 'A') {
                    if (c3 == 'C') {
                        i2 = i3;
                        int i4 = i2 + 2;
                        int i5 = i2 + 3;
                        int i6 = i2 + 4;
                        int i7 = i2 + 5;
                        path.cubicTo(fArr2[i2], fArr2[i2 + 1], fArr2[i4], fArr2[i5], fArr2[i6], fArr2[i7]);
                        f15 = fArr2[i6];
                        float f19 = fArr2[i7];
                        float f20 = fArr2[i4];
                        float f21 = fArr2[i5];
                        f16 = f19;
                        f12 = f21;
                        f11 = f20;
                    } else if (c3 == 'H') {
                        i2 = i3;
                        path.lineTo(fArr2[i2], f16);
                        f15 = fArr2[i2];
                    } else if (c3 == 'Q') {
                        i2 = i3;
                        int i8 = i2 + 1;
                        int i9 = i2 + 2;
                        int i10 = i2 + 3;
                        path.quadTo(fArr2[i2], fArr2[i8], fArr2[i9], fArr2[i10]);
                        float f22 = fArr2[i2];
                        float f23 = fArr2[i8];
                        f15 = fArr2[i9];
                        f16 = fArr2[i10];
                        f11 = f22;
                        f12 = f23;
                    } else if (c3 == 'V') {
                        i2 = i3;
                        path.lineTo(f15, fArr2[i2]);
                        f16 = fArr2[i2];
                    } else if (c3 != 'a') {
                        if (c3 != 'c') {
                            if (c3 == 'h') {
                                path.rLineTo(fArr2[i3], 0.0f);
                                f15 += fArr2[i3];
                            } else if (c3 != 'q') {
                                if (c3 == 'v') {
                                    path.rLineTo(0.0f, fArr2[i3]);
                                    f4 = fArr2[i3];
                                } else if (c3 == 'L') {
                                    int i11 = i3 + 1;
                                    path.lineTo(fArr2[i3], fArr2[i11]);
                                    f15 = fArr2[i3];
                                    f16 = fArr2[i11];
                                } else if (c3 == 'M') {
                                    f15 = fArr2[i3];
                                    f16 = fArr2[i3 + 1];
                                    if (i3 > 0) {
                                        path.lineTo(f15, f16);
                                    } else {
                                        path.moveTo(f15, f16);
                                        i2 = i3;
                                        f18 = f16;
                                        f17 = f15;
                                    }
                                } else if (c3 == 'S') {
                                    if (c4 == 'c' || c4 == 's' || c4 == 'C' || c4 == 'S') {
                                        f15 = (f15 * 2.0f) - f11;
                                        f16 = (f16 * 2.0f) - f12;
                                    }
                                    float f24 = f16;
                                    float f25 = f15;
                                    int i12 = i3 + 1;
                                    int i13 = i3 + 2;
                                    int i14 = i3 + 3;
                                    path.cubicTo(f25, f24, fArr2[i3], fArr2[i12], fArr2[i13], fArr2[i14]);
                                    f = fArr2[i3];
                                    f2 = fArr2[i12];
                                    f15 = fArr2[i13];
                                    f16 = fArr2[i14];
                                    f11 = f;
                                    f12 = f2;
                                } else if (c3 == 'T') {
                                    if (c4 == 'q' || c4 == 't' || c4 == 'Q' || c4 == 'T') {
                                        f15 = (f15 * 2.0f) - f11;
                                        f16 = (f16 * 2.0f) - f12;
                                    }
                                    int i15 = i3 + 1;
                                    path.quadTo(f15, f16, fArr2[i3], fArr2[i15]);
                                    i2 = i3;
                                    f12 = f16;
                                    f11 = f15;
                                    f15 = fArr2[i3];
                                    f16 = fArr2[i15];
                                } else if (c3 == 'l') {
                                    int i16 = i3 + 1;
                                    path.rLineTo(fArr2[i3], fArr2[i16]);
                                    f15 += fArr2[i3];
                                    f4 = fArr2[i16];
                                } else if (c3 == 'm') {
                                    float f26 = fArr2[i3];
                                    f15 += f26;
                                    float f27 = fArr2[i3 + 1];
                                    f16 += f27;
                                    if (i3 > 0) {
                                        path.rLineTo(f26, f27);
                                    } else {
                                        path.rMoveTo(f26, f27);
                                        i2 = i3;
                                        f18 = f16;
                                        f17 = f15;
                                    }
                                } else if (c3 == 's') {
                                    if (c4 == 'c' || c4 == 's' || c4 == 'C' || c4 == 'S') {
                                        float f28 = f15 - f11;
                                        f5 = f16 - f12;
                                        f6 = f28;
                                    } else {
                                        f6 = 0.0f;
                                        f5 = 0.0f;
                                    }
                                    int i17 = i3 + 1;
                                    int i18 = i3 + 2;
                                    int i19 = i3 + 3;
                                    path.rCubicTo(f6, f5, fArr2[i3], fArr2[i17], fArr2[i18], fArr2[i19]);
                                    f = fArr2[i3] + f15;
                                    f2 = fArr2[i17] + f16;
                                    f15 += fArr2[i18];
                                    f3 = fArr2[i19];
                                } else if (c3 == 't') {
                                    if (c4 == 'q' || c4 == 't' || c4 == 'Q' || c4 == 'T') {
                                        f7 = f15 - f11;
                                        f8 = f16 - f12;
                                    } else {
                                        f8 = 0.0f;
                                        f7 = 0.0f;
                                    }
                                    int i20 = i3 + 1;
                                    path.rQuadTo(f7, f8, fArr2[i3], fArr2[i20]);
                                    float f29 = f7 + f15;
                                    float f30 = f8 + f16;
                                    f15 += fArr2[i3];
                                    f16 += fArr2[i20];
                                    f12 = f30;
                                    f11 = f29;
                                }
                                f16 += f4;
                            } else {
                                int i21 = i3 + 1;
                                int i22 = i3 + 2;
                                int i23 = i3 + 3;
                                path.rQuadTo(fArr2[i3], fArr2[i21], fArr2[i22], fArr2[i23]);
                                f = fArr2[i3] + f15;
                                f2 = fArr2[i21] + f16;
                                f15 += fArr2[i22];
                                f3 = fArr2[i23];
                            }
                            i2 = i3;
                        } else {
                            int i24 = i3 + 2;
                            int i25 = i3 + 3;
                            int i26 = i3 + 4;
                            int i27 = i3 + 5;
                            path.rCubicTo(fArr2[i3], fArr2[i3 + 1], fArr2[i24], fArr2[i25], fArr2[i26], fArr2[i27]);
                            f = fArr2[i24] + f15;
                            f2 = fArr2[i25] + f16;
                            f15 += fArr2[i26];
                            f3 = fArr2[i27];
                        }
                        f16 += f3;
                        f11 = f;
                        f12 = f2;
                        i2 = i3;
                    } else {
                        int i28 = i3 + 5;
                        int i29 = i3 + 6;
                        i2 = i3;
                        m9906(path, f15, f16, fArr2[i28] + f15, fArr2[i29] + f16, fArr2[i3], fArr2[i3 + 1], fArr2[i3 + 2], fArr2[i3 + 3] != 0.0f, fArr2[i3 + 4] != 0.0f);
                        f15 += fArr2[i28];
                        f16 += fArr2[i29];
                    }
                    i3 = i2 + i;
                    c4 = c2;
                    c3 = c4;
                } else {
                    i2 = i3;
                    int i30 = i2 + 5;
                    int i31 = i2 + 6;
                    m9906(path, f15, f16, fArr2[i30], fArr2[i31], fArr2[i2], fArr2[i2 + 1], fArr2[i2 + 2], fArr2[i2 + 3] != 0.0f, fArr2[i2 + 4] != 0.0f);
                    f15 = fArr2[i30];
                    f16 = fArr2[i31];
                }
                f12 = f16;
                f11 = f15;
                i3 = i2 + i;
                c4 = c2;
                c3 = c4;
            }
            fArr[0] = f15;
            fArr[1] = f16;
            fArr[2] = f11;
            fArr[3] = f12;
            fArr[4] = f17;
            fArr[5] = f18;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private static void m9905(Path path, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
            double d10 = d3;
            int iCeil = (int) Math.ceil(Math.abs((d9 * 4.0d) / 3.141592653589793d));
            double dCos = Math.cos(d7);
            double dSin = Math.sin(d7);
            double dCos2 = Math.cos(d8);
            double dSin2 = Math.sin(d8);
            double d11 = -d10;
            double d12 = d11 * dCos;
            double d13 = d4 * dSin;
            double d14 = (d12 * dSin2) - (d13 * dCos2);
            double d15 = d11 * dSin;
            double d16 = d4 * dCos;
            double d17 = (dSin2 * d15) + (dCos2 * d16);
            double d18 = iCeil;
            Double.isNaN(d18);
            double d19 = d9 / d18;
            double d20 = d8;
            double d21 = d17;
            double d22 = d14;
            int i = 0;
            double d23 = d5;
            double d24 = d6;
            while (i < iCeil) {
                double d25 = d20 + d19;
                double dSin3 = Math.sin(d25);
                double dCos3 = Math.cos(d25);
                double d26 = (d + ((d10 * dCos) * dCos3)) - (d13 * dSin3);
                double d27 = d2 + (d10 * dSin * dCos3) + (d16 * dSin3);
                double d28 = (d12 * dSin3) - (d13 * dCos3);
                double d29 = (dSin3 * d15) + (dCos3 * d16);
                double d30 = d25 - d20;
                double dTan = Math.tan(d30 / 2.0d);
                double dSin4 = (Math.sin(d30) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
                double d31 = d23 + (d22 * dSin4);
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d31, (float) (d24 + (d21 * dSin4)), (float) (d26 - (dSin4 * d28)), (float) (d27 - (dSin4 * d29)), (float) d26, (float) d27);
                i++;
                d19 = d19;
                dSin = dSin;
                d23 = d26;
                d15 = d15;
                dCos = dCos;
                d20 = d25;
                d21 = d29;
                d22 = d28;
                iCeil = iCeil;
                d24 = d27;
                d10 = d3;
            }
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private static void m9906(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, boolean z2) {
            double d;
            double d2;
            double radians = Math.toRadians(f7);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d3 = f;
            Double.isNaN(d3);
            double d4 = d3 * dCos;
            double d5 = f2;
            Double.isNaN(d5);
            double d6 = f5;
            Double.isNaN(d6);
            double d7 = (d4 + (d5 * dSin)) / d6;
            double d8 = -f;
            Double.isNaN(d8);
            Double.isNaN(d5);
            double d9 = (d8 * dSin) + (d5 * dCos);
            double d10 = f6;
            Double.isNaN(d10);
            double d11 = d9 / d10;
            double d12 = f3;
            Double.isNaN(d12);
            double d13 = f4;
            Double.isNaN(d13);
            Double.isNaN(d6);
            double d14 = ((d12 * dCos) + (d13 * dSin)) / d6;
            double d15 = -f3;
            Double.isNaN(d15);
            Double.isNaN(d13);
            Double.isNaN(d10);
            double d16 = ((d15 * dSin) + (d13 * dCos)) / d10;
            double d17 = d7 - d14;
            double d18 = d11 - d16;
            double d19 = (d7 + d14) / 2.0d;
            double d20 = (d11 + d16) / 2.0d;
            double d21 = (d17 * d17) + (d18 * d18);
            if (d21 == 0.0d) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d22 = (1.0d / d21) - 0.25d;
            if (d22 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d21);
                float fSqrt = (float) (Math.sqrt(d21) / 1.99999d);
                m9906(path, f, f2, f3, f4, f5 * fSqrt, f6 * fSqrt, f7, z, z2);
                return;
            }
            double dSqrt = Math.sqrt(d22);
            double d23 = d17 * dSqrt;
            double d24 = dSqrt * d18;
            if (z == z2) {
                d = d19 - d24;
                d2 = d20 + d23;
            } else {
                d = d19 + d24;
                d2 = d20 - d23;
            }
            double dAtan2 = Math.atan2(d11 - d2, d7 - d);
            double dAtan22 = Math.atan2(d16 - d2, d14 - d) - dAtan2;
            if (z2 != (dAtan22 >= 0.0d)) {
                dAtan22 = dAtan22 > 0.0d ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
            }
            Double.isNaN(d6);
            double d25 = d * d6;
            Double.isNaN(d10);
            double d26 = d2 * d10;
            m9905(path, (d25 * dCos) - (d26 * dSin), (d25 * dSin) + (d26 * dCos), d6, d10, d3, d5, radians, dAtan2, dAtan22);
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public static void m9907(C4425[] c4425Arr, Path path) {
            float[] fArr = new float[6];
            char c = 'm';
            for (int i = 0; i < c4425Arr.length; i++) {
                C4425 c4425 = c4425Arr[i];
                m9904(path, fArr, c, c4425.f11968, c4425.f11969);
                c = c4425Arr[i].f11968;
            }
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public void m9908(C4425 c4425, C4425 c44252, float f) {
            this.f11968 = c4425.f11968;
            int i = 0;
            while (true) {
                float[] fArr = c4425.f11969;
                if (i >= fArr.length) {
                    return;
                }
                this.f11969[i] = (fArr[i] * (1.0f - f)) + (c44252.f11969[i] * f);
                i++;
            }
        }

        C4425(C4425 c4425) {
            this.f11968 = c4425.f11968;
            float[] fArr = c4425.f11969;
            this.f11969 = C4423.m9896(fArr, 0, fArr.length);
        }
    }
}
