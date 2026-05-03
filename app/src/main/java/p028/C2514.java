package p028;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: ʼʼ.ﾞﾞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2514 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private ViewParent f6724;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private ViewParent f6725;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final View f6726;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f6727;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int[] f6728;

    public C2514(View view) {
        this.f6726 = view;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private boolean m6623(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent viewParentM6624;
        int i6;
        int i7;
        int[] iArr3;
        if (!m6635() || (viewParentM6624 = m6624(i5)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f6726.getLocationInWindow(iArr);
            i6 = iArr[0];
            i7 = iArr[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (iArr2 == null) {
            int[] iArrM6625 = m6625();
            iArrM6625[0] = 0;
            iArrM6625[1] = 0;
            iArr3 = iArrM6625;
        } else {
            iArr3 = iArr2;
        }
        C2415.m6452(viewParentM6624, this.f6726, i, i2, i3, i4, i5, iArr3);
        if (iArr != null) {
            this.f6726.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i6;
            iArr[1] = iArr[1] - i7;
        }
        return true;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private ViewParent m6624(int i) {
        if (i == 0) {
            return this.f6724;
        }
        if (i != 1) {
            return null;
        }
        return this.f6725;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int[] m6625() {
        if (this.f6728 == null) {
            this.f6728 = new int[2];
        }
        return this.f6728;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private void m6626(int i, ViewParent viewParent) {
        if (i == 0) {
            this.f6724 = viewParent;
        } else {
            if (i != 1) {
                return;
            }
            this.f6725 = viewParent;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public boolean m6627(float f, float f2, boolean z) {
        ViewParent viewParentM6624;
        if (!m6635() || (viewParentM6624 = m6624(0)) == null) {
            return false;
        }
        return C2415.m6449(viewParentM6624, this.f6726, f, f2, z);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean m6628(float f, float f2) {
        ViewParent viewParentM6624;
        if (!m6635() || (viewParentM6624 = m6624(0)) == null) {
            return false;
        }
        return C2415.m6450(viewParentM6624, this.f6726, f, f2);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public boolean m6629(int i, int i2, int[] iArr, int[] iArr2) {
        return m6630(i, i2, iArr, iArr2, 0);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public boolean m6630(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent viewParentM6624;
        int i4;
        int i5;
        if (!m6635() || (viewParentM6624 = m6624(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        if (iArr2 != null) {
            this.f6726.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            iArr = m6625();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        C2415.m6451(viewParentM6624, this.f6726, i, i2, iArr, i3);
        if (iArr2 != null) {
            this.f6726.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m6631(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        m6623(i, i2, i3, i4, iArr, i5, iArr2);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public boolean m6632(int i, int i2, int i3, int i4, int[] iArr) {
        return m6623(i, i2, i3, i4, iArr, 0, null);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public boolean m6633() {
        return m6634(0);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public boolean m6634(int i) {
        return m6624(i) != null;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public boolean m6635() {
        return this.f6727;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m6636(boolean z) {
        if (this.f6727) {
            C2377.m6334(this.f6726);
        }
        this.f6727 = z;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public boolean m6637(int i) {
        return m6638(i, 0);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public boolean m6638(int i, int i2) {
        if (m6634(i2)) {
            return true;
        }
        if (!m6635()) {
            return false;
        }
        View view = this.f6726;
        for (ViewParent parent = this.f6726.getParent(); parent != null; parent = parent.getParent()) {
            if (C2415.m6454(parent, view, this.f6726, i, i2)) {
                m6626(i2, parent);
                C2415.m6453(parent, view, this.f6726, i, i2);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public void m6639() {
        m6640(0);
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public void m6640(int i) {
        ViewParent viewParentM6624 = m6624(i);
        if (viewParentM6624 != null) {
            C2415.m6455(viewParentM6624, this.f6726, i);
            m6626(i, null);
        }
    }
}
