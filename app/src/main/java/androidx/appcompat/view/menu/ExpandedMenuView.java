package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.view.menu.C0128;
import androidx.appcompat.widget.C0298;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements C0128.InterfaceC0130, InterfaceC0139, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static final int[] f406 = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private C0128 f407;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f408;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    public int getWindowAnimations() {
        return this.f408;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        mo360((C0132) getAdapter().getItem(i));
    }

    @Override // androidx.appcompat.view.menu.C0128.InterfaceC0130
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public boolean mo360(C0132 c0132) {
        return this.f407.m455(c0132, 0);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0139
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void mo361(C0128 c0128) {
        this.f407 = c0128;
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C0298 c0298M1016 = C0298.m1016(context, attributeSet, f406, i, 0);
        if (c0298M1016.m1035(0)) {
            setBackgroundDrawable(c0298M1016.m1023(0));
        }
        if (c0298M1016.m1035(1)) {
            setDivider(c0298M1016.m1023(1));
        }
        c0298M1016.m1036();
    }
}
