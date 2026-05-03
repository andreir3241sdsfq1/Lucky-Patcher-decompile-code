package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import p107.InterfaceC4080;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: androidx.appcompat.view.menu.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0134 implements InterfaceC4080, InterfaceC0137, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private Rect f554;

    AbstractC0134() {
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    protected static boolean m510(C0128 c0128) {
        int size = c0128.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = c0128.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    protected static int m511(ListAdapter listAdapter, ViewGroup viewGroup, Context context, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        View view = null;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = listAdapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            if (viewGroup == null) {
                viewGroup = new FrameLayout(context);
            }
            view = listAdapter.getView(i4, view, viewGroup);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i) {
                return i;
            }
            if (measuredWidth > i2) {
                i2 = measuredWidth;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    protected static C0127 m512(ListAdapter listAdapter) {
        return listAdapter instanceof HeaderViewListAdapter ? (C0127) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C0127) listAdapter;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        m512(listAdapter).f485.m454((MenuItem) listAdapter.getItem(i), this, mo399() ? 0 : 4);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʽ */
    public int mo370() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˆ */
    public void mo371(Context context, C0128 c0128) {
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˊ */
    public boolean mo373(C0128 c0128, C0132 c0132) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˋ */
    public boolean mo374(C0128 c0128, C0132 c0132) {
        return false;
    }

    /* JADX INFO: renamed from: ـ */
    public abstract void mo398(C0128 c0128);

    /* JADX INFO: renamed from: ٴ */
    protected boolean mo399() {
        return true;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public Rect m513() {
        return this.f554;
    }

    /* JADX INFO: renamed from: ᵎ */
    public abstract void mo400(View view);

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public void m514(Rect rect) {
        this.f554 = rect;
    }

    /* JADX INFO: renamed from: ᵢ */
    public abstract void mo401(boolean z);

    /* JADX INFO: renamed from: ⁱ */
    public abstract void mo402(int i);

    /* JADX INFO: renamed from: ﹳ */
    public abstract void mo403(int i);

    /* JADX INFO: renamed from: ﹶ */
    public abstract void mo404(PopupWindow.OnDismissListener onDismissListener);

    /* JADX INFO: renamed from: ﾞ */
    public abstract void mo405(boolean z);

    /* JADX INFO: renamed from: ﾞﾞ */
    public abstract void mo406(int i);
}
