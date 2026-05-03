package p122;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import p122.C4170;

/* JADX INFO: renamed from: ــ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4167 extends BaseAdapter implements Filterable, C4170.InterfaceC4171 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected boolean f11279;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected boolean f11280;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected Cursor f11281;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected Context f11282;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    protected int f11283;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    protected C4168 f11284;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    protected DataSetObserver f11285;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    protected C4170 f11286;

    /* JADX INFO: renamed from: ــ.ʻ$ʻ, reason: contains not printable characters */
    private class C4168 extends ContentObserver {
        C4168() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            AbstractC4167.this.m9290();
        }
    }

    /* JADX INFO: renamed from: ــ.ʻ$ʼ, reason: contains not printable characters */
    private class C4169 extends DataSetObserver {
        C4169() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            AbstractC4167 abstractC4167 = AbstractC4167.this;
            abstractC4167.f11279 = true;
            abstractC4167.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            AbstractC4167 abstractC4167 = AbstractC4167.this;
            abstractC4167.f11279 = false;
            abstractC4167.notifyDataSetInvalidated();
        }
    }

    public AbstractC4167(Context context, Cursor cursor, boolean z) {
        m9288(context, cursor, z ? 1 : 2);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f11279 || (cursor = this.f11281) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.f11279) {
            return null;
        }
        this.f11281.moveToPosition(i);
        if (view == null) {
            view = mo9289(this.f11282, this.f11281, viewGroup);
        }
        mo1000(view, this.f11282, this.f11281);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f11286 == null) {
            this.f11286 = new C4170(this);
        }
        return this.f11286;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.f11279 || (cursor = this.f11281) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.f11281;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (this.f11279 && (cursor = this.f11281) != null && cursor.moveToPosition(i)) {
            return this.f11281.getLong(this.f11283);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.f11279) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f11281.moveToPosition(i)) {
            if (view == null) {
                view = mo1001(this.f11282, this.f11281, viewGroup);
            }
            mo1000(view, this.f11282, this.f11281);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i);
    }

    /* JADX INFO: renamed from: ʻ */
    public abstract CharSequence mo997(Cursor cursor);

    /* JADX INFO: renamed from: ʼ */
    public void mo998(Cursor cursor) {
        Cursor cursorM9291 = m9291(cursor);
        if (cursorM9291 != null) {
            cursorM9291.close();
        }
    }

    @Override // p122.C4170.InterfaceC4171
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Cursor mo9287() {
        return this.f11281;
    }

    /* JADX INFO: renamed from: ʿ */
    public abstract void mo1000(View view, Context context, Cursor cursor);

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    void m9288(Context context, Cursor cursor, int i) {
        if ((i & 1) == 1) {
            i |= 2;
            this.f11280 = true;
        } else {
            this.f11280 = false;
        }
        boolean z = cursor != null;
        this.f11281 = cursor;
        this.f11279 = z;
        this.f11282 = context;
        this.f11283 = z ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i & 2) == 2) {
            this.f11284 = new C4168();
            this.f11285 = new C4169();
        } else {
            this.f11284 = null;
            this.f11285 = null;
        }
        if (z) {
            C4168 c4168 = this.f11284;
            if (c4168 != null) {
                cursor.registerContentObserver(c4168);
            }
            DataSetObserver dataSetObserver = this.f11285;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public abstract View mo9289(Context context, Cursor cursor, ViewGroup viewGroup);

    /* JADX INFO: renamed from: ˉ */
    public abstract View mo1001(Context context, Cursor cursor, ViewGroup viewGroup);

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    protected void m9290() {
        Cursor cursor;
        if (!this.f11280 || (cursor = this.f11281) == null || cursor.isClosed()) {
            return;
        }
        this.f11279 = this.f11281.requery();
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public Cursor m9291(Cursor cursor) {
        Cursor cursor2 = this.f11281;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C4168 c4168 = this.f11284;
            if (c4168 != null) {
                cursor2.unregisterContentObserver(c4168);
            }
            DataSetObserver dataSetObserver = this.f11285;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f11281 = cursor;
        if (cursor != null) {
            C4168 c41682 = this.f11284;
            if (c41682 != null) {
                cursor.registerContentObserver(c41682);
            }
            DataSetObserver dataSetObserver2 = this.f11285;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f11283 = cursor.getColumnIndexOrThrow("_id");
            this.f11279 = true;
            notifyDataSetChanged();
        } else {
            this.f11283 = -1;
            this.f11279 = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }
}
