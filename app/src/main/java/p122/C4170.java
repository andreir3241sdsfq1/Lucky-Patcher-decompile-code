package p122;

import android.database.Cursor;
import android.widget.Filter;

/* JADX INFO: renamed from: ــ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4170 extends Filter {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    InterfaceC4171 f11289;

    /* JADX INFO: renamed from: ــ.ʼ$ʻ, reason: contains not printable characters */
    interface InterfaceC4171 {
        /* JADX INFO: renamed from: ʻ */
        CharSequence mo997(Cursor cursor);

        /* JADX INFO: renamed from: ʼ */
        void mo998(Cursor cursor);

        /* JADX INFO: renamed from: ʽ */
        Cursor mo9287();

        /* JADX INFO: renamed from: ʾ */
        Cursor mo999(CharSequence charSequence);
    }

    C4170(InterfaceC4171 interfaceC4171) {
        this.f11289 = interfaceC4171;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.f11289.mo997((Cursor) obj);
    }

    @Override // android.widget.Filter
    protected Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorMo999 = this.f11289.mo999(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorMo999 != null) {
            filterResults.count = cursorMo999.getCount();
            filterResults.values = cursorMo999;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor cursorMo9287 = this.f11289.mo9287();
        Object obj = filterResults.values;
        if (obj == null || obj == cursorMo9287) {
            return;
        }
        this.f11289.mo998((Cursor) obj);
    }
}
