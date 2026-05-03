package androidx.appcompat.app;

import android.R;
import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.C0056;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import p101.C3963;

/* JADX INFO: renamed from: androidx.appcompat.app.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0043 implements DrawerLayout.InterfaceC0576 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final InterfaceC0045 f189;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final DrawerLayout f190;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private C3963 f191;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f192;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private Drawable f193;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    boolean f194;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final int f195;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final int f196;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    View.OnClickListener f197;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean f198;

    /* JADX INFO: renamed from: androidx.appcompat.app.ʼ$ʻ, reason: contains not printable characters */
    class ViewOnClickListenerC0044 implements View.OnClickListener {
        ViewOnClickListenerC0044() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C0043 c0043 = C0043.this;
            if (c0043.f194) {
                c0043.m115();
                return;
            }
            View.OnClickListener onClickListener = c0043.f197;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ʼ$ʼ, reason: contains not printable characters */
    public interface InterfaceC0045 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void mo116(int i);

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void mo117(Drawable drawable, int i);

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        Context mo118();

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        boolean mo119();

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        Drawable mo120();
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ʼ$ʽ, reason: contains not printable characters */
    public interface InterfaceC0046 {
        InterfaceC0045 getDrawerToggleDelegate();
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ʼ$ʾ, reason: contains not printable characters */
    private static class C0047 implements InterfaceC0045 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final Activity f200;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private C0056.C0057 f201;

        C0047(Activity activity) {
            this.f200 = activity;
        }

        @Override // androidx.appcompat.app.C0043.InterfaceC0045
        /* JADX INFO: renamed from: ʻ */
        public void mo116(int i) {
            if (Build.VERSION.SDK_INT < 18) {
                this.f201 = C0056.m167(this.f201, this.f200, i);
                return;
            }
            ActionBar actionBar = this.f200.getActionBar();
            if (actionBar != null) {
                actionBar.setHomeActionContentDescription(i);
            }
        }

        @Override // androidx.appcompat.app.C0043.InterfaceC0045
        /* JADX INFO: renamed from: ʼ */
        public void mo117(Drawable drawable, int i) {
            ActionBar actionBar = this.f200.getActionBar();
            if (actionBar != null) {
                if (Build.VERSION.SDK_INT >= 18) {
                    actionBar.setHomeAsUpIndicator(drawable);
                    actionBar.setHomeActionContentDescription(i);
                } else {
                    actionBar.setDisplayShowHomeEnabled(true);
                    this.f201 = C0056.m168(this.f200, drawable, i);
                    actionBar.setDisplayShowHomeEnabled(false);
                }
            }
        }

        @Override // androidx.appcompat.app.C0043.InterfaceC0045
        /* JADX INFO: renamed from: ʽ */
        public Context mo118() {
            ActionBar actionBar = this.f200.getActionBar();
            return actionBar != null ? actionBar.getThemedContext() : this.f200;
        }

        @Override // androidx.appcompat.app.C0043.InterfaceC0045
        /* JADX INFO: renamed from: ʾ */
        public boolean mo119() {
            ActionBar actionBar = this.f200.getActionBar();
            return (actionBar == null || (actionBar.getDisplayOptions() & 4) == 0) ? false : true;
        }

        @Override // androidx.appcompat.app.C0043.InterfaceC0045
        /* JADX INFO: renamed from: ʿ */
        public Drawable mo120() {
            if (Build.VERSION.SDK_INT < 18) {
                return C0056.m166(this.f200);
            }
            TypedArray typedArrayObtainStyledAttributes = mo118().obtainStyledAttributes(null, new int[]{R.attr.homeAsUpIndicator}, R.attr.actionBarStyle, 0);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            typedArrayObtainStyledAttributes.recycle();
            return drawable;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ʼ$ʿ, reason: contains not printable characters */
    static class C0048 implements InterfaceC0045 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final Toolbar f202;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final Drawable f203;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final CharSequence f204;

        C0048(Toolbar toolbar) {
            this.f202 = toolbar;
            this.f203 = toolbar.getNavigationIcon();
            this.f204 = toolbar.getNavigationContentDescription();
        }

        @Override // androidx.appcompat.app.C0043.InterfaceC0045
        /* JADX INFO: renamed from: ʻ */
        public void mo116(int i) {
            if (i == 0) {
                this.f202.setNavigationContentDescription(this.f204);
            } else {
                this.f202.setNavigationContentDescription(i);
            }
        }

        @Override // androidx.appcompat.app.C0043.InterfaceC0045
        /* JADX INFO: renamed from: ʼ */
        public void mo117(Drawable drawable, int i) {
            this.f202.setNavigationIcon(drawable);
            mo116(i);
        }

        @Override // androidx.appcompat.app.C0043.InterfaceC0045
        /* JADX INFO: renamed from: ʽ */
        public Context mo118() {
            return this.f202.getContext();
        }

        @Override // androidx.appcompat.app.C0043.InterfaceC0045
        /* JADX INFO: renamed from: ʾ */
        public boolean mo119() {
            return true;
        }

        @Override // androidx.appcompat.app.C0043.InterfaceC0045
        /* JADX INFO: renamed from: ʿ */
        public Drawable mo120() {
            return this.f203;
        }
    }

    public C0043(Activity activity, DrawerLayout drawerLayout, Toolbar toolbar, int i, int i2) {
        this(activity, toolbar, drawerLayout, null, i, i2);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private void m106(float f) {
        if (f == 1.0f) {
            this.f191.m8709(true);
        } else if (f == 0.0f) {
            this.f191.m8709(false);
        }
        this.f191.m8707(f);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.InterfaceC0576
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void mo107(int i) {
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.InterfaceC0576
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void mo108(View view) {
        m106(1.0f);
        if (this.f194) {
            m112(this.f196);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.InterfaceC0576
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void mo109(View view, float f) {
        if (this.f192) {
            m106(Math.min(1.0f, Math.max(0.0f, f)));
        } else {
            m106(0.0f);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.InterfaceC0576
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void mo110(View view) {
        m106(0.0f);
        if (this.f194) {
            m112(this.f195);
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    Drawable m111() {
        return this.f189.mo120();
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    void m112(int i) {
        this.f189.mo116(i);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    void m113(Drawable drawable, int i) {
        if (!this.f198 && !this.f189.mo119()) {
            Log.w("ActionBarDrawerToggle", "DrawerToggle may not show up because NavigationIcon is not visible. You may need to call actionbar.setDisplayHomeAsUpEnabled(true);");
            this.f198 = true;
        }
        this.f189.mo117(drawable, i);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m114() {
        if (this.f190.m1738(8388611)) {
            m106(1.0f);
        } else {
            m106(0.0f);
        }
        if (this.f194) {
            m113(this.f191, this.f190.m1738(8388611) ? this.f196 : this.f195);
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    void m115() {
        int iM1764 = this.f190.m1764(8388611);
        if (this.f190.m1746(8388611) && iM1764 != 2) {
            this.f190.m1743(8388611);
        } else if (iM1764 != 1) {
            this.f190.m1749(8388611);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    C0043(Activity activity, Toolbar toolbar, DrawerLayout drawerLayout, C3963 c3963, int i, int i2) {
        this.f192 = true;
        this.f194 = true;
        this.f198 = false;
        if (toolbar != null) {
            this.f189 = new C0048(toolbar);
            toolbar.setNavigationOnClickListener(new ViewOnClickListenerC0044());
        } else if (activity instanceof InterfaceC0046) {
            this.f189 = ((InterfaceC0046) activity).getDrawerToggleDelegate();
        } else {
            this.f189 = new C0047(activity);
        }
        this.f190 = drawerLayout;
        this.f195 = i;
        this.f196 = i2;
        if (c3963 == null) {
            this.f191 = new C3963(this.f189.mo118());
        } else {
            this.f191 = c3963;
        }
        this.f193 = m111();
    }
}
