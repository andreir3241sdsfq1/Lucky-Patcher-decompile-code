package p137;

import android.graphics.Insets;
import android.graphics.Rect;

/* JADX INFO: renamed from: ﹳ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C4422 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final C4422 f11961 = new C4422(0, 0, 0, 0);

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final int f11962;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public final int f11963;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final int f11964;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public final int f11965;

    private C4422(int i, int i2, int i3, int i4) {
        this.f11962 = i;
        this.f11963 = i2;
        this.f11964 = i3;
        this.f11965 = i4;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static C4422 m9889(C4422 c4422, C4422 c44222) {
        return m9890(Math.max(c4422.f11962, c44222.f11962), Math.max(c4422.f11963, c44222.f11963), Math.max(c4422.f11964, c44222.f11964), Math.max(c4422.f11965, c44222.f11965));
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static C4422 m9890(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? f11961 : new C4422(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static C4422 m9891(Rect rect) {
        return m9890(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static C4422 m9892(Insets insets) {
        return m9890(insets.left, insets.top, insets.right, insets.bottom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4422.class != obj.getClass()) {
            return false;
        }
        C4422 c4422 = (C4422) obj;
        return this.f11965 == c4422.f11965 && this.f11962 == c4422.f11962 && this.f11964 == c4422.f11964 && this.f11963 == c4422.f11963;
    }

    public int hashCode() {
        return (((((this.f11962 * 31) + this.f11963) * 31) + this.f11964) * 31) + this.f11965;
    }

    public String toString() {
        return "Insets{left=" + this.f11962 + ", top=" + this.f11963 + ", right=" + this.f11964 + ", bottom=" + this.f11965 + '}';
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public Insets m9893() {
        return Insets.of(this.f11962, this.f11963, this.f11964, this.f11965);
    }
}
