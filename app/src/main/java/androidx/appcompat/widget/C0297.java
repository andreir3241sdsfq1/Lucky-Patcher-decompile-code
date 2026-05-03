package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʽᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0297 extends C0282 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final WeakReference<Context> f1065;

    public C0297(Context context, Resources resources) {
        super(resources);
        this.f1065 = new WeakReference<>(context);
    }

    @Override // androidx.appcompat.widget.C0282, android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Drawable drawable = super.getDrawable(i);
        Context context = this.f1065.get();
        if (drawable != null && context != null) {
            C0257.m914().m930(context, i, drawable);
        }
        return drawable;
    }
}
