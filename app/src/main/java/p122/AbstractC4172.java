package p122;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: ــ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4172 extends AbstractC4167 {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f11290;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f11291;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private LayoutInflater f11292;

    @Deprecated
    public AbstractC4172(Context context, int i, Cursor cursor, boolean z) {
        super(context, cursor, z);
        this.f11291 = i;
        this.f11290 = i;
        this.f11292 = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // p122.AbstractC4167
    /* JADX INFO: renamed from: ˈ */
    public View mo9289(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f11292.inflate(this.f11291, viewGroup, false);
    }

    @Override // p122.AbstractC4167
    /* JADX INFO: renamed from: ˉ */
    public View mo1001(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f11292.inflate(this.f11290, viewGroup, false);
    }
}
