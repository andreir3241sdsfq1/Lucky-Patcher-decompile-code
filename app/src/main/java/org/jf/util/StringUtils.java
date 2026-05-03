package org.jf.util;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public class StringUtils {
    /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String escapeString(java.lang.String r6) {
        /*
            int r0 = r6.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r2 = r0 * 3
            int r2 = r2 / 2
            r1.<init>(r2)
            r2 = 0
        Le:
            if (r2 >= r0) goto L82
            char r3 = r6.charAt(r2)
            r4 = 32
            r5 = 127(0x7f, float:1.78E-43)
            if (r3 < r4) goto L2f
            if (r3 >= r5) goto L2f
            r4 = 39
            r5 = 92
            if (r3 == r4) goto L28
            r4 = 34
            if (r3 == r4) goto L28
            if (r3 != r5) goto L2b
        L28:
            r1.append(r5)
        L2b:
            r1.append(r3)
            goto L7f
        L2f:
            if (r3 > r5) goto L50
            r4 = 9
            if (r3 == r4) goto L4a
            r4 = 10
            if (r3 == r4) goto L44
            r4 = 13
            if (r3 == r4) goto L3e
            goto L50
        L3e:
            java.lang.String r3 = "\\r"
            r1.append(r3)
            goto L7f
        L44:
            java.lang.String r3 = "\\n"
            r1.append(r3)
            goto L7f
        L4a:
            java.lang.String r3 = "\\t"
            r1.append(r3)
            goto L7f
        L50:
            java.lang.String r4 = "\\u"
            r1.append(r4)
            int r4 = r3 >> 12
            r5 = 16
            char r4 = java.lang.Character.forDigit(r4, r5)
            r1.append(r4)
            int r4 = r3 >> 8
            r4 = r4 & 15
            char r4 = java.lang.Character.forDigit(r4, r5)
            r1.append(r4)
            int r4 = r3 >> 4
            r4 = r4 & 15
            char r4 = java.lang.Character.forDigit(r4, r5)
            r1.append(r4)
            r3 = r3 & 15
            char r3 = java.lang.Character.forDigit(r3, r5)
            r1.append(r3)
        L7f:
            int r2 = r2 + 1
            goto Le
        L82:
            java.lang.String r6 = r1.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jf.util.StringUtils.escapeString(java.lang.String):java.lang.String");
    }

    public static void writeEscapedChar(Writer writer, char c) throws IOException {
        if (c >= ' ' && c < 127) {
            if (c == '\'' || c == '\"' || c == '\\') {
                writer.write(92);
            }
            writer.write(c);
            return;
        }
        if (c <= 127) {
            if (c == '\t') {
                writer.write("\\t");
                return;
            } else if (c == '\n') {
                writer.write("\\n");
                return;
            } else if (c == '\r') {
                writer.write("\\r");
                return;
            }
        }
        writer.write("\\u");
        writer.write(Character.forDigit(c >> '\f', 16));
        writer.write(Character.forDigit((c >> '\b') & 15, 16));
        writer.write(Character.forDigit((c >> 4) & 15, 16));
        writer.write(Character.forDigit(c & 15, 16));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void writeEscapedString(java.io.Writer r4, java.lang.String r5) throws java.io.IOException {
        /*
            r0 = 0
        L1:
            int r1 = r5.length()
            if (r0 >= r1) goto L79
            char r1 = r5.charAt(r0)
            r2 = 32
            r3 = 127(0x7f, float:1.78E-43)
            if (r1 < r2) goto L26
            if (r1 >= r3) goto L26
            r2 = 39
            r3 = 92
            if (r1 == r2) goto L1f
            r2 = 34
            if (r1 == r2) goto L1f
            if (r1 != r3) goto L22
        L1f:
            r4.write(r3)
        L22:
            r4.write(r1)
            goto L76
        L26:
            if (r1 > r3) goto L47
            r2 = 9
            if (r1 == r2) goto L41
            r2 = 10
            if (r1 == r2) goto L3b
            r2 = 13
            if (r1 == r2) goto L35
            goto L47
        L35:
            java.lang.String r1 = "\\r"
            r4.write(r1)
            goto L76
        L3b:
            java.lang.String r1 = "\\n"
            r4.write(r1)
            goto L76
        L41:
            java.lang.String r1 = "\\t"
            r4.write(r1)
            goto L76
        L47:
            java.lang.String r2 = "\\u"
            r4.write(r2)
            int r2 = r1 >> 12
            r3 = 16
            char r2 = java.lang.Character.forDigit(r2, r3)
            r4.write(r2)
            int r2 = r1 >> 8
            r2 = r2 & 15
            char r2 = java.lang.Character.forDigit(r2, r3)
            r4.write(r2)
            int r2 = r1 >> 4
            r2 = r2 & 15
            char r2 = java.lang.Character.forDigit(r2, r3)
            r4.write(r2)
            r1 = r1 & 15
            char r1 = java.lang.Character.forDigit(r1, r3)
            r4.write(r1)
        L76:
            int r0 = r0 + 1
            goto L1
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jf.util.StringUtils.writeEscapedString(java.io.Writer, java.lang.String):void");
    }
}
