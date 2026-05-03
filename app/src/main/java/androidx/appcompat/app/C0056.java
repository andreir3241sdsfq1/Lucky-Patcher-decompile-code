package androidx.appcompat.app;

import android.R;
import android.app.ActionBar;
import android.app.Activity;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: androidx.appcompat.app.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0056 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final int[] f245 = {R.attr.homeAsUpIndicator};

    /* JADX INFO: renamed from: androidx.appcompat.app.ʿ$ʻ, reason: contains not printable characters */
    static class C0057 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public Method f246;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public Method f247;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public ImageView f248;

        C0057(Activity activity) {
            try {
                this.f246 = ActionBar.class.getDeclaredMethod("setHomeAsUpIndicator", Drawable.class);
                this.f247 = ActionBar.class.getDeclaredMethod("setHomeActionContentDescription", Integer.TYPE);
            } catch (NoSuchMethodException unused) {
                View viewFindViewById = activity.findViewById(R.id.home);
                if (viewFindViewById == null) {
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
                if (viewGroup.getChildCount() != 2) {
                    return;
                }
                View childAt = viewGroup.getChildAt(0);
                childAt = childAt.getId() == 16908332 ? viewGroup.getChildAt(1) : childAt;
                if (childAt instanceof ImageView) {
                    this.f248 = (ImageView) childAt;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static Drawable m166(Activity activity) {
        TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(f245);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        return drawable;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static C0057 m167(C0057 c0057, Activity activity, int i) {
        if (c0057 == null) {
            c0057 = new C0057(activity);
        }
        if (c0057.f246 != null) {
            try {
                ActionBar actionBar = activity.getActionBar();
                c0057.f247.invoke(actionBar, Integer.valueOf(i));
                if (Build.VERSION.SDK_INT <= 19) {
                    actionBar.setSubtitle(actionBar.getSubtitle());
                }
            } catch (Exception e) {
                Log.w("ActionBarDrawerToggleHC", "Couldn't set content description via JB-MR2 API", e);
            }
        }
        return c0057;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static C0057 m168(Activity activity, Drawable drawable, int i) {
        C0057 c0057 = new C0057(activity);
        if (c0057.f246 != null) {
            try {
                ActionBar actionBar = activity.getActionBar();
                c0057.f246.invoke(actionBar, drawable);
                c0057.f247.invoke(actionBar, Integer.valueOf(i));
            } catch (Exception e) {
                Log.w("ActionBarDrawerToggleHC", "Couldn't set home-as-up indicator via JB-MR2 API", e);
            }
        } else {
            ImageView imageView = c0057.f248;
            if (imageView != null) {
                imageView.setImageDrawable(drawable);
            } else {
                Log.w("ActionBarDrawerToggleHC", "Couldn't set home-as-up indicator");
            }
        }
        return c0057;
    }
}
