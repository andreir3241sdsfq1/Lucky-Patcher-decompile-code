package p135;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.Base64;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p128.C4238;
import p129.C4256;

/* JADX INFO: renamed from: ⁱ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4397 {

    /* JADX INFO: renamed from: ⁱ.ʾ$ʻ, reason: contains not printable characters */
    public interface InterfaceC4398 {
    }

    /* JADX INFO: renamed from: ⁱ.ʾ$ʼ, reason: contains not printable characters */
    public static final class C4399 implements InterfaceC4398 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final C4400[] f11935;

        public C4399(C4400[] c4400Arr) {
            this.f11935 = c4400Arr;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public C4400[] m9817() {
            return this.f11935;
        }
    }

    /* JADX INFO: renamed from: ⁱ.ʾ$ʽ, reason: contains not printable characters */
    public static final class C4400 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final String f11936;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private int f11937;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private boolean f11938;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private String f11939;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private int f11940;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private int f11941;

        public C4400(String str, int i, boolean z, String str2, int i2, int i3) {
            this.f11936 = str;
            this.f11937 = i;
            this.f11938 = z;
            this.f11939 = str2;
            this.f11940 = i2;
            this.f11941 = i3;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public String m9818() {
            return this.f11936;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public int m9819() {
            return this.f11941;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int m9820() {
            return this.f11940;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public String m9821() {
            return this.f11939;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public int m9822() {
            return this.f11937;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public boolean m9823() {
            return this.f11938;
        }
    }

    /* JADX INFO: renamed from: ⁱ.ʾ$ʾ, reason: contains not printable characters */
    public static final class C4401 implements InterfaceC4398 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final C4238 f11942;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final int f11943;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final int f11944;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final String f11945;

        public C4401(C4238 c4238, int i, int i2, String str) {
            this.f11942 = c4238;
            this.f11944 = i;
            this.f11943 = i2;
            this.f11945 = str;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public int m9824() {
            return this.f11944;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public C4238 m9825() {
            return this.f11942;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public String m9826() {
            return this.f11945;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public int m9827() {
            return this.f11943;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int m9809(TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return typedArray.getType(i);
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i, typedValue);
        return typedValue.type;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static InterfaceC4398 m9810(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m9812(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static List<List<byte[]>> m9811(Resources resources, int i) {
        if (i == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (m9809(typedArrayObtainTypedArray, 0) == 1) {
                for (int i2 = 0; i2 < typedArrayObtainTypedArray.length(); i2++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        arrayList.add(m9816(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(m9816(resources.getStringArray(i)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static InterfaceC4398 m9812(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return m9813(xmlPullParser, resources);
        }
        m9815(xmlPullParser);
        return null;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static InterfaceC4398 m9813(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C4256.f11673);
        String string = typedArrayObtainAttributes.getString(C4256.f11675);
        String string2 = typedArrayObtainAttributes.getString(C4256.f11683);
        String string3 = typedArrayObtainAttributes.getString(C4256.f11685);
        int resourceId = typedArrayObtainAttributes.getResourceId(C4256.f11677, 0);
        int integer = typedArrayObtainAttributes.getInteger(C4256.f11679, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(C4256.f11681, 500);
        String string4 = typedArrayObtainAttributes.getString(C4256.f11686);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                m9815(xmlPullParser);
            }
            return new C4401(new C4238(string, string2, string3, m9811(resources, resourceId)), integer, integer2, string4);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(m9814(xmlPullParser, resources));
                } else {
                    m9815(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C4399((C4400[]) arrayList.toArray(new C4400[arrayList.size()]));
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static C4400 m9814(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C4256.f11687);
        int i = C4256.f11699;
        if (!typedArrayObtainAttributes.hasValue(i)) {
            i = C4256.f11689;
        }
        int i2 = typedArrayObtainAttributes.getInt(i, 400);
        int i3 = C4256.f11697;
        if (!typedArrayObtainAttributes.hasValue(i3)) {
            i3 = C4256.f11691;
        }
        boolean z = 1 == typedArrayObtainAttributes.getInt(i3, 0);
        int i4 = C4256.f11700;
        if (!typedArrayObtainAttributes.hasValue(i4)) {
            i4 = C4256.f11692;
        }
        int i5 = C4256.f11698;
        if (!typedArrayObtainAttributes.hasValue(i5)) {
            i5 = C4256.f11694;
        }
        String string = typedArrayObtainAttributes.getString(i5);
        int i6 = typedArrayObtainAttributes.getInt(i4, 0);
        int i7 = C4256.f11696;
        if (!typedArrayObtainAttributes.hasValue(i7)) {
            i7 = C4256.f11688;
        }
        int resourceId = typedArrayObtainAttributes.getResourceId(i7, 0);
        String string2 = typedArrayObtainAttributes.getString(i7);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            m9815(xmlPullParser);
        }
        return new C4400(string2, i2, z, string, i6, resourceId);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static void m9815(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static List<byte[]> m9816(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
