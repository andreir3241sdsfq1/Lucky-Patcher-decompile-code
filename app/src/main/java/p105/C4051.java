package p105;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import p052.C2793;

/* JADX INFO: renamed from: ˈ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4051 extends ContextWrapper {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f10890;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private Resources.Theme f10891;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private LayoutInflater f10892;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private Configuration f10893;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private Resources f10894;

    public C4051() {
        super(null);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private Resources m8884() {
        if (this.f10894 == null) {
            Configuration configuration = this.f10893;
            if (configuration == null) {
                this.f10894 = super.getResources();
            } else if (Build.VERSION.SDK_INT >= 17) {
                this.f10894 = createConfigurationContext(configuration).getResources();
            } else {
                Resources resources = super.getResources();
                Configuration configuration2 = new Configuration(resources.getConfiguration());
                configuration2.updateFrom(this.f10893);
                this.f10894 = new Resources(resources.getAssets(), resources.getDisplayMetrics(), configuration2);
            }
        }
        return this.f10894;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m8885() {
        boolean z = this.f10891 == null;
        if (z) {
            this.f10891 = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f10891.setTo(theme);
            }
        }
        m8888(this.f10891, this.f10890, z);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m8884();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f10892 == null) {
            this.f10892 = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f10892;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f10891;
        if (theme != null) {
            return theme;
        }
        if (this.f10890 == 0) {
            this.f10890 = C2793.f7887;
        }
        m8885();
        return this.f10891;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.f10890 != i) {
            this.f10890 = i;
            m8885();
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8886(Configuration configuration) {
        if (this.f10894 != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f10893 != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f10893 = new Configuration(configuration);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int m8887() {
        return this.f10890;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected void m8888(Resources.Theme theme, int i, boolean z) {
        theme.applyStyle(i, true);
    }

    public C4051(Context context, int i) {
        super(context);
        this.f10890 = i;
    }

    public C4051(Context context, Resources.Theme theme) {
        super(context);
        this.f10891 = theme;
    }
}
