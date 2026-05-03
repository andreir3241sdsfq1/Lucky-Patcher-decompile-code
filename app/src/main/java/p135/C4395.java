package p135;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: ⁱ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C4395 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Shader f11932;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final ColorStateList f11933;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f11934;

    private C4395(Shader shader, ColorStateList colorStateList, int i) {
        this.f11932 = shader;
        this.f11933 = colorStateList;
        this.f11934 = i;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static C4395 m9796(Resources resources, int i, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.hashCode();
        if (name.equals("gradient")) {
            return m9799(C4402.m9829(resources, xml, attributeSetAsAttributeSet, theme));
        }
        if (name.equals("selector")) {
            return m9798(C4394.m9791(resources, xml, attributeSetAsAttributeSet, theme));
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static C4395 m9797(int i) {
        return new C4395(null, null, i);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static C4395 m9798(ColorStateList colorStateList) {
        return new C4395(null, colorStateList, colorStateList.getDefaultColor());
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static C4395 m9799(Shader shader) {
        return new C4395(shader, null, 0);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static C4395 m9800(Resources resources, int i, Resources.Theme theme) {
        try {
            return m9796(resources, i, theme);
        } catch (Exception e) {
            Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public int m9801() {
        return this.f11934;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public Shader m9802() {
        return this.f11932;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public boolean m9803() {
        return this.f11932 != null;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public boolean m9804() {
        ColorStateList colorStateList;
        return this.f11932 == null && (colorStateList = this.f11933) != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public boolean m9805(int[] iArr) {
        if (m9804()) {
            ColorStateList colorStateList = this.f11933;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.f11934) {
                this.f11934 = colorForState;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m9806(int i) {
        this.f11934 = i;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public boolean m9807() {
        return m9803() || this.f11934 != 0;
    }
}
