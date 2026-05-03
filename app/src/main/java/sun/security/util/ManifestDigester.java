package sun.security.util;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ManifestDigester {
    public static final String MF_MAIN_ATTRS = "Manifest-Main-Attributes";
    private HashMap<String, Entry> entries = new HashMap<>();
    private byte[] rawBytes;

    public static class Entry {
        int length;
        int lengthWithBlankLine;
        int offset;
        boolean oldStyle;
        byte[] rawBytes;

        public Entry(int i, int i2, int i3, byte[] bArr) {
            this.offset = i;
            this.length = i2;
            this.lengthWithBlankLine = i3;
            this.rawBytes = bArr;
        }

        private void doOldStyle(MessageDigest messageDigest, byte[] bArr, int i, int i2) {
            int i3 = i2 + i;
            int i4 = i;
            byte b = -1;
            while (i < i3) {
                if (bArr[i] == 13 && b == 32) {
                    messageDigest.update(bArr, i4, (i - i4) - 1);
                    i4 = i;
                }
                b = bArr[i];
                i++;
            }
            messageDigest.update(bArr, i4, i - i4);
        }

        public byte[] digest(MessageDigest messageDigest) {
            messageDigest.reset();
            if (this.oldStyle) {
                doOldStyle(messageDigest, this.rawBytes, this.offset, this.lengthWithBlankLine);
            } else {
                messageDigest.update(this.rawBytes, this.offset, this.lengthWithBlankLine);
            }
            return messageDigest.digest();
        }

        public byte[] digestWorkaround(MessageDigest messageDigest) {
            messageDigest.reset();
            messageDigest.update(this.rawBytes, this.offset, this.length);
            return messageDigest.digest();
        }
    }

    static class Position {
        int endOfFirstLine;
        int endOfSection;
        int startOfNext;

        Position() {
        }
    }

    public ManifestDigester(byte[] bArr) {
        this.rawBytes = bArr;
        new ByteArrayOutputStream();
        Position position = new Position();
        if (findSection(0, position)) {
            this.entries.put(MF_MAIN_ATTRS, new Entry(0, position.endOfSection + 1, position.startOfNext, this.rawBytes));
            for (int i = position.startOfNext; findSection(i, position); i = position.startOfNext) {
                int i2 = position.endOfFirstLine - i;
                int i3 = i2 + 1;
                int i4 = (position.endOfSection - i) + 1;
                int i5 = position.startOfNext - i;
                if (i3 > 6 && isNameAttr(bArr, i)) {
                    StringBuilder sb = new StringBuilder();
                    try {
                        sb.append(new String(bArr, i + 6, i2 - 5, "UTF8"));
                        int i6 = i3 + i;
                        i6 = i6 - i < i4 ? bArr[i6] == 13 ? i6 + 2 : i6 + 1 : i6;
                        while (i6 - i < i4) {
                            int i7 = i6 + 1;
                            if (bArr[i6] != 32) {
                                break;
                            }
                            i6 = i7;
                            while (true) {
                                if (i6 - i >= i4) {
                                    break;
                                }
                                int i8 = i6 + 1;
                                if (bArr[i6] == 10) {
                                    i6 = i8;
                                    break;
                                }
                                i6 = i8;
                            }
                            if (bArr[i6 - 1] != 10) {
                                return;
                            } else {
                                sb.append(new String(bArr, i7, bArr[i6 + (-2)] == 13 ? (i6 - i7) - 2 : (i6 - i7) - 1, "UTF8"));
                            }
                        }
                        this.entries.put(sb.toString(), new Entry(i, i4, i5, this.rawBytes));
                    } catch (UnsupportedEncodingException unused) {
                        throw new IllegalStateException("UTF8 not available on platform");
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean findSection(int r11, sun.security.util.ManifestDigester.Position r12) {
        /*
            r10 = this;
            byte[] r0 = r10.rawBytes
            int r0 = r0.length
            r1 = -1
            r12.endOfFirstLine = r1
            r2 = 1
            r3 = r11
            r4 = 1
        L9:
            r5 = 0
            if (r11 >= r0) goto L4a
            byte[] r6 = r10.rawBytes
            r7 = r6[r11]
            r8 = 10
            if (r7 == r8) goto L2b
            r9 = 13
            if (r7 == r9) goto L1a
            r4 = 0
            goto L3c
        L1a:
            int r5 = r12.endOfFirstLine
            if (r5 != r1) goto L22
            int r5 = r11 + (-1)
            r12.endOfFirstLine = r5
        L22:
            if (r11 >= r0) goto L2b
            int r5 = r11 + 1
            r6 = r6[r5]
            if (r6 != r8) goto L2b
            r11 = r5
        L2b:
            int r5 = r12.endOfFirstLine
            if (r5 != r1) goto L33
            int r5 = r11 + (-1)
            r12.endOfFirstLine = r5
        L33:
            if (r4 != 0) goto L3e
            int r4 = r0 + (-1)
            if (r11 != r4) goto L3a
            goto L3e
        L3a:
            r3 = r11
            r4 = 1
        L3c:
            int r11 = r11 + r2
            goto L9
        L3e:
            int r0 = r0 - r2
            if (r11 != r0) goto L44
            r12.endOfSection = r11
            goto L46
        L44:
            r12.endOfSection = r3
        L46:
            int r11 = r11 + r2
            r12.startOfNext = r11
            return r2
        L4a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: sun.security.util.ManifestDigester.findSection(int, sun.security.util.ManifestDigester$Position):boolean");
    }

    private boolean isNameAttr(byte[] bArr, int i) {
        byte b;
        byte b2;
        byte b3;
        byte b4 = bArr[i];
        return (b4 == 78 || b4 == 110) && ((b = bArr[i + 1]) == 97 || b == 65) && (((b2 = bArr[i + 2]) == 109 || b2 == 77) && (((b3 = bArr[i + 3]) == 101 || b3 == 69) && bArr[i + 4] == 58 && bArr[i + 5] == 32));
    }

    public Entry get(String str, boolean z) {
        Entry entry = this.entries.get(str);
        if (entry != null) {
            entry.oldStyle = z;
        }
        return entry;
    }

    public byte[] manifestDigest(MessageDigest messageDigest) {
        messageDigest.reset();
        byte[] bArr = this.rawBytes;
        messageDigest.update(bArr, 0, bArr.length);
        return messageDigest.digest();
    }
}
