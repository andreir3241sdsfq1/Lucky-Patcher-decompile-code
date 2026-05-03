package p085;

import android.content.Context;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import java.util.List;

/* JADX INFO: renamed from: ʾˈ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3025<Object> extends ArrayAdapter<Object> implements Filterable {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public List<Object> f9107;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private Context f9108;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public List<Object> f9109;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f9110;

    public C3025(Context context, int i, List<Object> list) {
        super(context, i, list);
        this.f9110 = i;
        this.f9107 = list;
        this.f9108 = context;
        this.f9109 = list;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        return this.f9107.size();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Filterable
    public Filter getFilter() {
        throw null;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public Object getItem(int i) {
        return this.f9107.get(i);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public long getItemId(int i) {
        return this.f9107.get(i).hashCode();
    }
}
