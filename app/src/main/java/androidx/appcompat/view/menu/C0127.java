package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.InterfaceC0139;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0127 extends BaseAdapter {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    C0128 f485;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f486 = -1;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f487;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final boolean f488;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final LayoutInflater f489;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final int f490;

    public C0127(C0128 c0128, LayoutInflater layoutInflater, boolean z, int i) {
        this.f488 = z;
        this.f489 = layoutInflater;
        this.f485 = c0128;
        this.f490 = i;
        m416();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f486 < 0 ? (this.f488 ? this.f485.m465() : this.f485.m444()).size() : r0.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f489.inflate(this.f490, viewGroup, false);
        }
        int groupId = getItem(i).getGroupId();
        int i2 = i - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f485.mo460() && groupId != (i2 >= 0 ? getItem(i2).getGroupId() : groupId));
        InterfaceC0139.InterfaceC0140 interfaceC0140 = (InterfaceC0139.InterfaceC0140) view;
        if (this.f487) {
            listMenuItemView.setForceShowIcon(true);
        }
        interfaceC0140.mo355(getItem(i), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        m416();
        super.notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    void m416() {
        C0132 c0132M476 = this.f485.m476();
        if (c0132M476 != null) {
            ArrayList<C0132> arrayListM465 = this.f485.m465();
            int size = arrayListM465.size();
            for (int i = 0; i < size; i++) {
                if (arrayListM465.get(i) == c0132M476) {
                    this.f486 = i;
                    return;
                }
            }
        }
        this.f486 = -1;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public C0128 m417() {
        return this.f485;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0132 getItem(int i) {
        ArrayList<C0132> arrayListM465 = this.f488 ? this.f485.m465() : this.f485.m444();
        int i2 = this.f486;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return arrayListM465.get(i);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m419(boolean z) {
        this.f487 = z;
    }
}
