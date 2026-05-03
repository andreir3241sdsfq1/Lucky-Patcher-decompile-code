package androidx.appcompat.app;

import android.util.AttributeSet;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Deque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: androidx.appcompat.app.ﹳ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0112 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Deque<WeakReference<XmlPullParser>> f385 = new ArrayDeque();

    C0112() {
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static boolean m339(XmlPullParser xmlPullParser) {
        if (xmlPullParser == null) {
            return true;
        }
        try {
            if (xmlPullParser.getEventType() != 3) {
                return xmlPullParser.getEventType() == 1;
            }
            return true;
        } catch (XmlPullParserException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static XmlPullParser m340(Deque<WeakReference<XmlPullParser>> deque) {
        while (!deque.isEmpty()) {
            XmlPullParser xmlPullParser = deque.peek().get();
            if (!m339(xmlPullParser)) {
                return xmlPullParser;
            }
            deque.pop();
        }
        return null;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static boolean m341(XmlPullParser xmlPullParser, XmlPullParser xmlPullParser2) {
        if (xmlPullParser2 == null || xmlPullParser == xmlPullParser2) {
            return false;
        }
        try {
            if (xmlPullParser2.getEventType() == 2) {
                return "include".equals(xmlPullParser2.getName());
            }
            return false;
        } catch (XmlPullParserException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    boolean m342(AttributeSet attributeSet) {
        if (!(attributeSet instanceof XmlPullParser)) {
            return false;
        }
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        if (xmlPullParser.getDepth() != 1) {
            return false;
        }
        XmlPullParser xmlPullParserM340 = m340(this.f385);
        this.f385.push(new WeakReference<>(xmlPullParser));
        return m341(xmlPullParser, xmlPullParserM340);
    }
}
