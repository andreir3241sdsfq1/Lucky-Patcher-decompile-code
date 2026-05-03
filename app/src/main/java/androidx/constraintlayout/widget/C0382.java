package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.util.ArrayList;
import net.lingala.zip4j.util.InternalZipConstants;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0382 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final ConstraintLayout f1336;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    int f1337 = -1;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    int f1338 = -1;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private SparseArray<C0383> f1339 = new SparseArray<>();

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private SparseArray<C0391> f1340 = new SparseArray<>();

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ˋ$ʻ, reason: contains not printable characters */
    static class C0383 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f1341;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        ArrayList<C0384> f1342 = new ArrayList<>();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f1343;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        C0391 f1344;

        public C0383(Context context, XmlPullParser xmlPullParser) {
            this.f1343 = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0402.f1730);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == C0402.f1731) {
                    this.f1341 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1341);
                } else if (index == C0402.f1732) {
                    this.f1343 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1343);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f1343);
                    context.getResources().getResourceName(this.f1343);
                    if ("layout".equals(resourceTypeName)) {
                        C0391 c0391 = new C0391();
                        this.f1344 = c0391;
                        c0391.m1251(context, this.f1343);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m1234(C0384 c0384) {
            this.f1342.add(c0384);
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ˋ$ʼ, reason: contains not printable characters */
    static class C0384 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        float f1345;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        float f1346;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        float f1347;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        float f1348;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        int f1349;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        C0391 f1350;

        public C0384(Context context, XmlPullParser xmlPullParser) {
            this.f1345 = Float.NaN;
            this.f1346 = Float.NaN;
            this.f1347 = Float.NaN;
            this.f1348 = Float.NaN;
            this.f1349 = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0402.f1753);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == C0402.f1754) {
                    this.f1349 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1349);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f1349);
                    context.getResources().getResourceName(this.f1349);
                    if ("layout".equals(resourceTypeName)) {
                        C0391 c0391 = new C0391();
                        this.f1350 = c0391;
                        c0391.m1251(context, this.f1349);
                    }
                } else if (index == C0402.f1756) {
                    this.f1348 = typedArrayObtainStyledAttributes.getDimension(index, this.f1348);
                } else if (index == C0402.f1757) {
                    this.f1346 = typedArrayObtainStyledAttributes.getDimension(index, this.f1346);
                } else if (index == C0402.f1758) {
                    this.f1347 = typedArrayObtainStyledAttributes.getDimension(index, this.f1347);
                } else if (index == C0402.f1759) {
                    this.f1345 = typedArrayObtainStyledAttributes.getDimension(index, this.f1345);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    C0382(Context context, ConstraintLayout constraintLayout, int i) {
        this.f1336 = constraintLayout;
        m1231(context, i);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m1231(android.content.Context r8, int r9) {
        /*
            r7 = this;
            android.content.res.Resources r0 = r8.getResources()
            android.content.res.XmlResourceParser r9 = r0.getXml(r9)
            int r0 = r9.getEventType()     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            r1 = 0
        Ld:
            r2 = 1
            if (r0 == r2) goto Lab
            if (r0 == 0) goto L9b
            r3 = 2
            if (r0 == r3) goto L17
            goto L9e
        L17:
            java.lang.String r0 = r9.getName()     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            int r4 = r0.hashCode()     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            r5 = 4
            r6 = 3
            switch(r4) {
                case -1349929691: goto L53;
                case 80204913: goto L49;
                case 1382829617: goto L3f;
                case 1657696882: goto L35;
                case 1901439077: goto L25;
                default: goto L24;
            }     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
        L24:
            goto L5d
        L25:
            java.lang.String r4 = "Variant"
            boolean r4 = r0.equals(r4)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            if (r4 == 0) goto L5d
            r4 = 3
            goto L5e
        L2f:
            r8 = move-exception
            goto La4
        L32:
            r8 = move-exception
            goto La8
        L35:
            java.lang.String r4 = "layoutDescription"
            boolean r4 = r0.equals(r4)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            if (r4 == 0) goto L5d
            r4 = 0
            goto L5e
        L3f:
            java.lang.String r4 = "StateSet"
            boolean r4 = r0.equals(r4)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            if (r4 == 0) goto L5d
            r4 = 1
            goto L5e
        L49:
            java.lang.String r4 = "State"
            boolean r4 = r0.equals(r4)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            if (r4 == 0) goto L5d
            r4 = 2
            goto L5e
        L53:
            java.lang.String r4 = "ConstraintSet"
            boolean r4 = r0.equals(r4)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            if (r4 == 0) goto L5d
            r4 = 4
            goto L5e
        L5d:
            r4 = -1
        L5e:
            if (r4 == 0) goto L9e
            if (r4 == r2) goto L9e
            if (r4 == r3) goto L8e
            if (r4 == r6) goto L83
            if (r4 == r5) goto L7f
            java.lang.String r2 = "ConstraintLayoutStates"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            r3.<init>()     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            java.lang.String r4 = "unknown tag "
            r3.append(r4)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            r3.append(r0)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            java.lang.String r0 = r3.toString()     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            android.util.Log.v(r2, r0)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            goto L9e
        L7f:
            r7.m1232(r8, r9)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            goto L9e
        L83:
            androidx.constraintlayout.widget.ˋ$ʼ r0 = new androidx.constraintlayout.widget.ˋ$ʼ     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            r0.<init>(r8, r9)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            if (r1 == 0) goto L9e
            r1.m1234(r0)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            goto L9e
        L8e:
            androidx.constraintlayout.widget.ˋ$ʻ r1 = new androidx.constraintlayout.widget.ˋ$ʻ     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            r1.<init>(r8, r9)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            android.util.SparseArray<androidx.constraintlayout.widget.ˋ$ʻ> r0 = r7.f1339     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            int r2 = r1.f1341     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            r0.put(r2, r1)     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            goto L9e
        L9b:
            r9.getName()     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
        L9e:
            int r0 = r9.next()     // Catch: java.io.IOException -> L2f org.xmlpull.v1.XmlPullParserException -> L32
            goto Ld
        La4:
            r8.printStackTrace()
            goto Lab
        La8:
            r8.printStackTrace()
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.C0382.m1231(android.content.Context, int):void");
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m1232(Context context, XmlPullParser xmlPullParser) {
        C0391 c0391 = new C0391();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if ("id".equals(xmlPullParser.getAttributeName(i))) {
                String attributeValue = xmlPullParser.getAttributeValue(i);
                int identifier = attributeValue.contains(InternalZipConstants.ZIP_FILE_SEPARATOR) ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                c0391.m1256(context, xmlPullParser);
                this.f1340.put(identifier, c0391);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m1233(AbstractC0399 abstractC0399) {
    }
}
