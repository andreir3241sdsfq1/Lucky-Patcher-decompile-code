package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʽﾞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0308 extends Resources {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static boolean f1111 = false;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final WeakReference<Context> f1112;

    public C0308(Context context, Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.f1112 = new WeakReference<>(context);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static boolean m1063() {
        return f1111;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static boolean m1064() {
        return m1063() && Build.VERSION.SDK_INT <= 20;
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Context context = this.f1112.get();
        return context != null ? C0257.m914().m928(context, this, i) : super.getDrawable(i);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final Drawable m1065(int i) {
        return super.getDrawable(i);
    }
}
