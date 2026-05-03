package org.jf.dexlib2.util;

import com.google.common.collect.C1398;
import com.google.common.collect.C1465;
import java.io.IOException;
import java.io.Writer;
import java.util.List;
import java.util.TreeMap;
import org.jf.util.Hex;
import org.jf.util.TwoColumnOutput;
import p077.C2956;

/* JADX INFO: loaded from: classes.dex */
public class AnnotatedBytes {
    private int cursor;
    private int indentLevel;
    private int outputWidth;
    private TreeMap<Integer, AnnotationEndpoint> annotatations = C1398.m5086();
    private int hexCols = 8;
    private int startLimit = -1;
    private int endLimit = -1;

    private static class AnnotationEndpoint {
        public final List<AnnotationItem> pointAnnotations;
        public AnnotationItem rangeAnnotation;

        private AnnotationEndpoint() {
            this.pointAnnotations = C1465.m5258();
            this.rangeAnnotation = null;
        }
    }

    private static class AnnotationItem {
        public final String annotation;
        public final int indentLevel;

        public AnnotationItem(int i, String str) {
            this.indentLevel = i;
            this.annotation = str;
        }
    }

    public AnnotatedBytes(int i) {
        this.outputWidth = i;
    }

    private String formatAnnotation(int i, String str) {
        return formatAnnotation(i, this.annotatations.higherKey(Integer.valueOf(i)), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void annotate(int r10, java.lang.String r11, java.lang.Object... r12) {
        /*
            Method dump skipped, instruction units count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jf.dexlib2.util.AnnotatedBytes.annotate(int, java.lang.String, java.lang.Object[]):void");
    }

    public void annotateTo(int i, String str, Object... objArr) {
        annotate(i - this.cursor, str, objArr);
    }

    public void clearLimit() {
        this.startLimit = -1;
        this.endLimit = -1;
    }

    public void deindent() {
        int i = this.indentLevel - 1;
        this.indentLevel = i;
        if (i < 0) {
            this.indentLevel = 0;
        }
    }

    public int getAnnotationWidth() {
        int i = this.hexCols;
        return this.outputWidth - (((i * 2) + 8) + (i / 2));
    }

    public int getCursor() {
        return this.cursor;
    }

    public void indent() {
        this.indentLevel++;
    }

    public void moveBy(int i) {
        this.cursor += i;
    }

    public void moveTo(int i) {
        this.cursor = i;
    }

    public void setLimit(int i, int i2) {
        this.startLimit = i;
        this.endLimit = i2;
    }

    public void writeAnnotations(Writer writer, byte[] bArr, int i) throws IOException {
        int annotationWidth = getAnnotationWidth();
        int i2 = (this.outputWidth - annotationWidth) - 1;
        String strM7926 = C2956.m7926(" ", 1000);
        TwoColumnOutput twoColumnOutput = new TwoColumnOutput(writer, i2, annotationWidth, "|");
        Integer[] numArr = (Integer[]) this.annotatations.keySet().toArray(new Integer[this.annotatations.size()]);
        AnnotationEndpoint[] annotationEndpointArr = (AnnotationEndpoint[]) this.annotatations.values().toArray(new AnnotationEndpoint[this.annotatations.size()]);
        int i3 = 0;
        while (true) {
            String str = "";
            if (i3 >= numArr.length - 1) {
                break;
            }
            int iIntValue = numArr[i3].intValue();
            int i4 = i3 + 1;
            int iIntValue2 = numArr[i4].intValue();
            AnnotationEndpoint annotationEndpoint = annotationEndpointArr[i3];
            for (AnnotationItem annotationItem : annotationEndpoint.pointAnnotations) {
                twoColumnOutput.write("", strM7926.substring(0, annotationItem.indentLevel * 2) + annotationItem.annotation);
            }
            AnnotationItem annotationItem2 = annotationEndpoint.rangeAnnotation;
            if (annotationItem2 != null) {
                str = strM7926.substring(0, annotationItem2.indentLevel * 2) + annotationItem2.annotation;
            }
            int i5 = iIntValue + i;
            twoColumnOutput.write(Hex.dump(bArr, i5, iIntValue2 - iIntValue, i5, this.hexCols, 6), str);
            i3 = i4;
        }
        int iIntValue3 = numArr[numArr.length - 1].intValue();
        if (iIntValue3 < bArr.length) {
            int i6 = iIntValue3 + i;
            twoColumnOutput.write(Hex.dump(bArr, i6, (bArr.length - i) - iIntValue3, i6, this.hexCols, 6), "");
        }
    }

    private String formatAnnotation(int i, Integer num, String str) {
        return num != null ? String.format("[0x%x, 0x%x) \"%s\"", Integer.valueOf(i), num, str) : String.format("[0x%x, ) \"%s\"", Integer.valueOf(i), str);
    }
}
