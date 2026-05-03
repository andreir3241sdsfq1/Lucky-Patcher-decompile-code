package androidx.core.widget;

import android.widget.ListView;

/* JADX INFO: renamed from: androidx.core.widget.ـ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0553 extends AbstractViewOnTouchListenerC0521 {

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private final ListView f2031;

    public C0553(ListView listView) {
        super(listView);
        this.f2031 = listView;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC0521
    /* JADX INFO: renamed from: ʻ */
    public boolean mo1620(int i) {
        return false;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC0521
    /* JADX INFO: renamed from: ʼ */
    public boolean mo1621(int i) {
        ListView listView = this.f2031;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i2 = firstVisiblePosition + childCount;
        if (i > 0) {
            if (i2 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC0521
    /* JADX INFO: renamed from: ˋ */
    public void mo1623(int i, int i2) {
        C0556.m1688(this.f2031, i2);
    }
}
