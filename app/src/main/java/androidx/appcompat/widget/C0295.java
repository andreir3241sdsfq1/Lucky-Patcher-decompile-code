package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʽٴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0295 extends ContextWrapper {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final Object f1057 = new Object();

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static ArrayList<WeakReference<C0295>> f1058;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Resources f1059;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Resources.Theme f1060;

    private C0295(Context context) {
        super(context);
        if (!C0308.m1064()) {
            this.f1059 = new C0297(this, context.getResources());
            this.f1060 = null;
            return;
        }
        C0308 c0308 = new C0308(this, context.getResources());
        this.f1059 = c0308;
        Resources.Theme themeNewTheme = c0308.newTheme();
        this.f1060 = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static boolean m1011(Context context) {
        if ((context instanceof C0295) || (context.getResources() instanceof C0297) || (context.getResources() instanceof C0308)) {
            return false;
        }
        return Build.VERSION.SDK_INT < 21 || C0308.m1064();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static Context m1012(Context context) {
        if (!m1011(context)) {
            return context;
        }
        synchronized (f1057) {
            try {
                ArrayList<WeakReference<C0295>> arrayList = f1058;
                if (arrayList == null) {
                    f1058 = new ArrayList<>();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference<C0295> weakReference = f1058.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f1058.remove(size);
                        }
                    }
                    for (int size2 = f1058.size() - 1; size2 >= 0; size2--) {
                        WeakReference<C0295> weakReference2 = f1058.get(size2);
                        C0295 c0295 = weakReference2 != null ? weakReference2.get() : null;
                        if (c0295 != null && c0295.getBaseContext() == context) {
                            return c0295;
                        }
                    }
                }
                C0295 c02952 = new C0295(context);
                f1058.add(new WeakReference<>(c02952));
                return c02952;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f1059.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f1059;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1060;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        Resources.Theme theme = this.f1060;
        if (theme == null) {
            super.setTheme(i);
        } else {
            theme.applyStyle(i, true);
        }
    }
}
