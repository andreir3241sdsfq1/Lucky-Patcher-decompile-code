package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.InterfaceC0137;
import androidx.appcompat.view.menu.InterfaceC0139;
import java.util.ArrayList;
import p052.C2791;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0125 implements InterfaceC0137, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    Context f473;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    LayoutInflater f474;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    C0128 f475;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    ExpandedMenuView f476;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    int f477;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    int f478;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    int f479;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private InterfaceC0137.InterfaceC0138 f480;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    C0126 f481;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f482;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ʽ$ʻ, reason: contains not printable characters */
    private class C0126 extends BaseAdapter {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private int f483 = -1;

        public C0126() {
            m414();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = C0125.this.f475.m465().size() - C0125.this.f477;
            return this.f483 < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                C0125 c0125 = C0125.this;
                view = c0125.f474.inflate(c0125.f479, viewGroup, false);
            }
            ((InterfaceC0139.InterfaceC0140) view).mo355(getItem(i), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            m414();
            super.notifyDataSetChanged();
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m414() {
            C0132 c0132M476 = C0125.this.f475.m476();
            if (c0132M476 != null) {
                ArrayList<C0132> arrayListM465 = C0125.this.f475.m465();
                int size = arrayListM465.size();
                for (int i = 0; i < size; i++) {
                    if (arrayListM465.get(i) == c0132M476) {
                        this.f483 = i;
                        return;
                    }
                }
            }
            this.f483 = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C0132 getItem(int i) {
            ArrayList<C0132> arrayListM465 = C0125.this.f475.m465();
            int i2 = i + C0125.this.f477;
            int i3 = this.f483;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return arrayListM465.get(i2);
        }
    }

    public C0125(Context context, int i) {
        this(i, 0);
        this.f473 = context;
        this.f474 = LayoutInflater.from(context);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f475.m454(this.f481.getItem(i), this, 0);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʻ */
    public void mo368(C0128 c0128, boolean z) {
        InterfaceC0137.InterfaceC0138 interfaceC0138 = this.f480;
        if (interfaceC0138 != null) {
            interfaceC0138.mo275(c0128, z);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public ListAdapter m410() {
        if (this.f481 == null) {
            this.f481 = new C0126();
        }
        return this.f481;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʽ */
    public int mo370() {
        return this.f482;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʾ */
    public boolean mo393() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʿ */
    public Parcelable mo394() {
        if (this.f476 == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        m413(bundle);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˆ */
    public void mo371(Context context, C0128 c0128) {
        if (this.f478 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f478);
            this.f473 = contextThemeWrapper;
            this.f474 = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f473 != null) {
            this.f473 = context;
            if (this.f474 == null) {
                this.f474 = LayoutInflater.from(context);
            }
        }
        this.f475 = c0128;
        C0126 c0126 = this.f481;
        if (c0126 != null) {
            c0126.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public InterfaceC0139 m411(ViewGroup viewGroup) {
        if (this.f476 == null) {
            this.f476 = (ExpandedMenuView) this.f474.inflate(C2791.f7857, viewGroup, false);
            if (this.f481 == null) {
                this.f481 = new C0126();
            }
            this.f476.setAdapter((ListAdapter) this.f481);
            this.f476.setOnItemClickListener(this);
        }
        return this.f476;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˉ */
    public void mo396(Parcelable parcelable) {
        m412((Bundle) parcelable);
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

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˎ */
    public void mo375(InterfaceC0137.InterfaceC0138 interfaceC0138) {
        this.f480 = interfaceC0138;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m412(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f476.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˑ */
    public boolean mo377(SubMenuC0144 subMenuC0144) {
        if (!subMenuC0144.hasVisibleItems()) {
            return false;
        }
        new DialogInterfaceOnKeyListenerC0131(subMenuC0144).m481(null);
        InterfaceC0137.InterfaceC0138 interfaceC0138 = this.f480;
        if (interfaceC0138 == null) {
            return true;
        }
        interfaceC0138.mo276(subMenuC0144);
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: י */
    public void mo378(boolean z) {
        C0126 c0126 = this.f481;
        if (c0126 != null) {
            c0126.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public void m413(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f476;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    public C0125(int i, int i2) {
        this.f479 = i;
        this.f478 = i2;
    }
}
