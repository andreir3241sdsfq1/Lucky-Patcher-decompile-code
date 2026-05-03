package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.app.C0043;
import androidx.appcompat.view.menu.C0125;
import androidx.appcompat.view.menu.C0128;
import androidx.appcompat.view.menu.InterfaceC0137;
import androidx.appcompat.view.menu.InterfaceC0139;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C0298;
import androidx.appcompat.widget.C0308;
import androidx.appcompat.widget.C0310;
import androidx.appcompat.widget.C0336;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.InterfaceC0222;
import androidx.appcompat.widget.InterfaceC0230;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.core.app.C0506;
import androidx.core.widget.C0567;
import androidx.lifecycle.AbstractC0729;
import androidx.lifecycle.InterfaceC0735;
import java.lang.Thread;
import java.util.List;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import org.xmlpull.v1.XmlPullParser;
import p028.C2377;
import p028.C2417;
import p028.C2422;
import p028.C2426;
import p028.C2482;
import p028.C2485;
import p028.InterfaceC2368;
import p052.C2785;
import p052.C2787;
import p052.C2790;
import p052.C2791;
import p052.C2793;
import p052.C2794;
import p055.C2820;
import p078.C2966;
import p105.AbstractC4047;
import p105.C4051;
import p105.C4052;
import p105.C4053;
import p105.C4055;
import p105.WindowCallbackC4064;
import p115.C4142;
import p131.C4362;
import p135.C4405;

/* JADX INFO: renamed from: androidx.appcompat.app.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class LayoutInflaterFactory2C0065 extends AbstractC0064 implements C0128.InterfaceC0129, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    private static final C4142<String, Integer> f257 = new C4142<>();

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    private static final boolean f258;

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    private static final int[] f259;

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    private static final boolean f260;

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    private static final boolean f261;

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    private static boolean f262;

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    boolean f263;

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    private Rect f264;

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    private Rect f265;

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    private C0110 f266;

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    private C0112 f267;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    boolean f268;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    boolean f269;

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private boolean f270;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    final Object f271;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    boolean f272;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    final Context f273;

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private C0089 f274;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    Window f275;

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private boolean f276;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private C0082 f277;

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private boolean f278;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final InterfaceC0063 f279;

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private boolean f280;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    AbstractC0037 f281;

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private boolean f282;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    MenuInflater f283;

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private int f284;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private CharSequence f285;

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    boolean f286;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private InterfaceC0222 f287;

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    private int f288;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private C0075 f289;

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    private boolean f290;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private C0090 f291;

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private C0089[] f292;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    AbstractC4047 f293;

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    private final Runnable f294;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    ActionBarContextView f295;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private boolean f296;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    PopupWindow f297;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    boolean f298;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    Runnable f299;

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private AbstractC0084 f300;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    C2417 f301;

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private boolean f302;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private boolean f303;

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private AbstractC0084 f304;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private boolean f305;

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    boolean f306;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    ViewGroup f307;

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    int f308;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private TextView f309;

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    private boolean f310;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private View f311;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private boolean f312;

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ʻ, reason: contains not printable characters */
    class C0066 implements Thread.UncaughtExceptionHandler {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Thread.UncaughtExceptionHandler f313;

        C0066(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f313 = uncaughtExceptionHandler;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private boolean m270(Throwable th) {
            String message;
            if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
                return false;
            }
            return message.contains("drawable") || message.contains("Drawable");
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            if (!m270(th)) {
                this.f313.uncaughtException(thread, th);
                return;
            }
            Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
            notFoundException.initCause(th.getCause());
            notFoundException.setStackTrace(th.getStackTrace());
            this.f313.uncaughtException(thread, notFoundException);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ʼ, reason: contains not printable characters */
    class RunnableC0067 implements Runnable {
        RunnableC0067() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LayoutInflaterFactory2C0065 layoutInflaterFactory2C0065 = LayoutInflaterFactory2C0065.this;
            if ((layoutInflaterFactory2C0065.f308 & 1) != 0) {
                layoutInflaterFactory2C0065.m269(0);
            }
            LayoutInflaterFactory2C0065 layoutInflaterFactory2C00652 = LayoutInflaterFactory2C0065.this;
            if ((layoutInflaterFactory2C00652.f308 & 4096) != 0) {
                layoutInflaterFactory2C00652.m269(108);
            }
            LayoutInflaterFactory2C0065 layoutInflaterFactory2C00653 = LayoutInflaterFactory2C0065.this;
            layoutInflaterFactory2C00653.f306 = false;
            layoutInflaterFactory2C00653.f308 = 0;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ʽ, reason: contains not printable characters */
    class C0068 implements InterfaceC2368 {
        C0068() {
        }

        @Override // p028.InterfaceC2368
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public C2426 mo271(View view, C2426 c2426) {
            int iM6482 = c2426.m6482();
            int iM260 = LayoutInflaterFactory2C0065.this.m260(c2426, null);
            if (iM6482 != iM260) {
                c2426 = c2426.m6486(c2426.m6480(), iM260, c2426.m6481(), c2426.m6479());
            }
            return C2377.m6301(view, c2426);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ʾ, reason: contains not printable characters */
    class C0069 implements InterfaceC0230.InterfaceC0231 {
        C0069() {
        }

        @Override // androidx.appcompat.widget.InterfaceC0230.InterfaceC0231
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo272(Rect rect) {
            rect.top = LayoutInflaterFactory2C0065.this.m260(null, rect);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ʿ, reason: contains not printable characters */
    class C0070 implements ContentFrameLayout.InterfaceC0156 {
        C0070() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.InterfaceC0156
        public void onDetachedFromWindow() {
            LayoutInflaterFactory2C0065.this.m268();
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.InterfaceC0156
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo273() {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ˆ, reason: contains not printable characters */
    class RunnableC0071 implements Runnable {

        /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ˆ$ʻ, reason: contains not printable characters */
        class C0072 extends C2422 {
            C0072() {
            }

            @Override // p028.InterfaceC2421
            /* JADX INFO: renamed from: ʻ */
            public void mo146(View view) {
                LayoutInflaterFactory2C0065.this.f295.setAlpha(1.0f);
                LayoutInflaterFactory2C0065.this.f301.m6464(null);
                LayoutInflaterFactory2C0065.this.f301 = null;
            }

            @Override // p028.C2422, p028.InterfaceC2421
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            public void mo274(View view) {
                LayoutInflaterFactory2C0065.this.f295.setVisibility(0);
            }
        }

        RunnableC0071() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LayoutInflaterFactory2C0065 layoutInflaterFactory2C0065 = LayoutInflaterFactory2C0065.this;
            layoutInflaterFactory2C0065.f297.showAtLocation(layoutInflaterFactory2C0065.f295, 55, 0, 0);
            LayoutInflaterFactory2C0065.this.m242();
            if (!LayoutInflaterFactory2C0065.this.m258()) {
                LayoutInflaterFactory2C0065.this.f295.setAlpha(1.0f);
                LayoutInflaterFactory2C0065.this.f295.setVisibility(0);
            } else {
                LayoutInflaterFactory2C0065.this.f295.setAlpha(0.0f);
                LayoutInflaterFactory2C0065 layoutInflaterFactory2C00652 = LayoutInflaterFactory2C0065.this;
                layoutInflaterFactory2C00652.f301 = C2377.m6338(layoutInflaterFactory2C00652.f295).m6459(1.0f);
                LayoutInflaterFactory2C0065.this.f301.m6464(new C0072());
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ˈ, reason: contains not printable characters */
    class C0073 extends C2422 {
        C0073() {
        }

        @Override // p028.InterfaceC2421
        /* JADX INFO: renamed from: ʻ */
        public void mo146(View view) {
            LayoutInflaterFactory2C0065.this.f295.setAlpha(1.0f);
            LayoutInflaterFactory2C0065.this.f301.m6464(null);
            LayoutInflaterFactory2C0065.this.f301 = null;
        }

        @Override // p028.C2422, p028.InterfaceC2421
        /* JADX INFO: renamed from: ʼ */
        public void mo274(View view) {
            LayoutInflaterFactory2C0065.this.f295.setVisibility(0);
            LayoutInflaterFactory2C0065.this.f295.sendAccessibilityEvent(32);
            if (LayoutInflaterFactory2C0065.this.f295.getParent() instanceof View) {
                C2377.m6312((View) LayoutInflaterFactory2C0065.this.f295.getParent());
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ˉ, reason: contains not printable characters */
    private class C0074 implements C0043.InterfaceC0045 {
        C0074() {
        }

        @Override // androidx.appcompat.app.C0043.InterfaceC0045
        /* JADX INFO: renamed from: ʻ */
        public void mo116(int i) {
            AbstractC0037 abstractC0037Mo197 = LayoutInflaterFactory2C0065.this.mo197();
            if (abstractC0037Mo197 != null) {
                abstractC0037Mo197.mo89(i);
            }
        }

        @Override // androidx.appcompat.app.C0043.InterfaceC0045
        /* JADX INFO: renamed from: ʼ */
        public void mo117(Drawable drawable, int i) {
            AbstractC0037 abstractC0037Mo197 = LayoutInflaterFactory2C0065.this.mo197();
            if (abstractC0037Mo197 != null) {
                abstractC0037Mo197.mo90(drawable);
                abstractC0037Mo197.mo89(i);
            }
        }

        @Override // androidx.appcompat.app.C0043.InterfaceC0045
        /* JADX INFO: renamed from: ʽ */
        public Context mo118() {
            return LayoutInflaterFactory2C0065.this.m244();
        }

        @Override // androidx.appcompat.app.C0043.InterfaceC0045
        /* JADX INFO: renamed from: ʾ */
        public boolean mo119() {
            AbstractC0037 abstractC0037Mo197 = LayoutInflaterFactory2C0065.this.mo197();
            return (abstractC0037Mo197 == null || (abstractC0037Mo197.mo80() & 4) == 0) ? false : true;
        }

        @Override // androidx.appcompat.app.C0043.InterfaceC0045
        /* JADX INFO: renamed from: ʿ */
        public Drawable mo120() {
            C0298 c0298M1015 = C0298.m1015(mo118(), null, new int[]{C2785.f7703});
            Drawable drawableM1023 = c0298M1015.m1023(0);
            c0298M1015.m1036();
            return drawableM1023;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ˊ, reason: contains not printable characters */
    private final class C0075 implements InterfaceC0137.InterfaceC0138 {
        C0075() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137.InterfaceC0138
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo275(C0128 c0128, boolean z) {
            LayoutInflaterFactory2C0065.this.m262(c0128);
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137.InterfaceC0138
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public boolean mo276(C0128 c0128) {
            Window.Callback callbackM247 = LayoutInflaterFactory2C0065.this.m247();
            if (callbackM247 == null) {
                return true;
            }
            callbackM247.onMenuOpened(108, c0128);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ˋ, reason: contains not printable characters */
    class C0076 implements AbstractC4047.InterfaceC4048 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private AbstractC4047.InterfaceC4048 f323;

        /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ˋ$ʻ, reason: contains not printable characters */
        class C0077 extends C2422 {
            C0077() {
            }

            @Override // p028.InterfaceC2421
            /* JADX INFO: renamed from: ʻ */
            public void mo146(View view) {
                LayoutInflaterFactory2C0065.this.f295.setVisibility(8);
                LayoutInflaterFactory2C0065 layoutInflaterFactory2C0065 = LayoutInflaterFactory2C0065.this;
                PopupWindow popupWindow = layoutInflaterFactory2C0065.f297;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (layoutInflaterFactory2C0065.f295.getParent() instanceof View) {
                    C2377.m6312((View) LayoutInflaterFactory2C0065.this.f295.getParent());
                }
                LayoutInflaterFactory2C0065.this.f295.m538();
                LayoutInflaterFactory2C0065.this.f301.m6464(null);
                LayoutInflaterFactory2C0065 layoutInflaterFactory2C00652 = LayoutInflaterFactory2C0065.this;
                layoutInflaterFactory2C00652.f301 = null;
                C2377.m6312(layoutInflaterFactory2C00652.f307);
            }
        }

        public C0076(AbstractC4047.InterfaceC4048 interfaceC4048) {
            this.f323 = interfaceC4048;
        }

        @Override // p105.AbstractC4047.InterfaceC4048
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public boolean mo277(AbstractC4047 abstractC4047, Menu menu) {
            return this.f323.mo277(abstractC4047, menu);
        }

        @Override // p105.AbstractC4047.InterfaceC4048
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public boolean mo278(AbstractC4047 abstractC4047, Menu menu) {
            C2377.m6312(LayoutInflaterFactory2C0065.this.f307);
            return this.f323.mo278(abstractC4047, menu);
        }

        @Override // p105.AbstractC4047.InterfaceC4048
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void mo279(AbstractC4047 abstractC4047) {
            this.f323.mo279(abstractC4047);
            LayoutInflaterFactory2C0065 layoutInflaterFactory2C0065 = LayoutInflaterFactory2C0065.this;
            if (layoutInflaterFactory2C0065.f297 != null) {
                layoutInflaterFactory2C0065.f275.getDecorView().removeCallbacks(LayoutInflaterFactory2C0065.this.f299);
            }
            LayoutInflaterFactory2C0065 layoutInflaterFactory2C00652 = LayoutInflaterFactory2C0065.this;
            if (layoutInflaterFactory2C00652.f295 != null) {
                layoutInflaterFactory2C00652.m242();
                LayoutInflaterFactory2C0065 layoutInflaterFactory2C00653 = LayoutInflaterFactory2C0065.this;
                layoutInflaterFactory2C00653.f301 = C2377.m6338(layoutInflaterFactory2C00653.f295).m6459(0.0f);
                LayoutInflaterFactory2C0065.this.f301.m6464(new C0077());
            }
            LayoutInflaterFactory2C0065 layoutInflaterFactory2C00654 = LayoutInflaterFactory2C0065.this;
            InterfaceC0063 interfaceC0063 = layoutInflaterFactory2C00654.f279;
            if (interfaceC0063 != null) {
                interfaceC0063.onSupportActionModeFinished(layoutInflaterFactory2C00654.f293);
            }
            LayoutInflaterFactory2C0065 layoutInflaterFactory2C00655 = LayoutInflaterFactory2C0065.this;
            layoutInflaterFactory2C00655.f293 = null;
            C2377.m6312(layoutInflaterFactory2C00655.f307);
        }

        @Override // p105.AbstractC4047.InterfaceC4048
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public boolean mo280(AbstractC4047 abstractC4047, MenuItem menuItem) {
            return this.f323.mo280(abstractC4047, menuItem);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ˎ, reason: contains not printable characters */
    static class C0078 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static Context m281(Context context, Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        static void m282(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            if (configuration.densityDpi != configuration2.densityDpi) {
                configuration3.densityDpi = configuration2.densityDpi;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ˏ, reason: contains not printable characters */
    static class C0079 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static boolean m283(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ˑ, reason: contains not printable characters */
    static class C0080 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static void m284(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$י, reason: contains not printable characters */
    static class C0081 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static void m285(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                configuration3.colorMode |= configuration2.colorMode & 3;
            }
            if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                configuration3.colorMode |= configuration2.colorMode & 12;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ٴ, reason: contains not printable characters */
    private class C0083 extends AbstractC0084 {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final PowerManager f327;

        C0083(Context context) {
            super();
            this.f327 = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.LayoutInflaterFactory2C0065.AbstractC0084
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        IntentFilter mo287() {
            if (Build.VERSION.SDK_INT < 21) {
                return null;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.LayoutInflaterFactory2C0065.AbstractC0084
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int mo288() {
            return (Build.VERSION.SDK_INT < 21 || !C0079.m283(this.f327)) ? 1 : 2;
        }

        @Override // androidx.appcompat.app.LayoutInflaterFactory2C0065.AbstractC0084
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public void mo289() {
            LayoutInflaterFactory2C0065.this.m261();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ᐧ, reason: contains not printable characters */
    abstract class AbstractC0084 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private BroadcastReceiver f329;

        /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ᐧ$ʻ, reason: contains not printable characters */
        class C0085 extends BroadcastReceiver {
            C0085() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                AbstractC0084.this.mo289();
            }
        }

        AbstractC0084() {
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m290() {
            BroadcastReceiver broadcastReceiver = this.f329;
            if (broadcastReceiver != null) {
                try {
                    LayoutInflaterFactory2C0065.this.f273.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f329 = null;
            }
        }

        /* JADX INFO: renamed from: ʼ */
        abstract IntentFilter mo287();

        /* JADX INFO: renamed from: ʽ */
        abstract int mo288();

        /* JADX INFO: renamed from: ʾ */
        abstract void mo289();

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        void m291() {
            m290();
            IntentFilter intentFilterMo287 = mo287();
            if (intentFilterMo287 == null || intentFilterMo287.countActions() == 0) {
                return;
            }
            if (this.f329 == null) {
                this.f329 = new C0085();
            }
            LayoutInflaterFactory2C0065.this.f273.registerReceiver(this.f329, intentFilterMo287);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ᴵ, reason: contains not printable characters */
    private class C0086 extends AbstractC0084 {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final C0041 f332;

        C0086(C0041 c0041) {
            super();
            this.f332 = c0041;
        }

        @Override // androidx.appcompat.app.LayoutInflaterFactory2C0065.AbstractC0084
        /* JADX INFO: renamed from: ʼ */
        IntentFilter mo287() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.LayoutInflaterFactory2C0065.AbstractC0084
        /* JADX INFO: renamed from: ʽ */
        public int mo288() {
            return this.f332.m105() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.LayoutInflaterFactory2C0065.AbstractC0084
        /* JADX INFO: renamed from: ʾ */
        public void mo289() {
            LayoutInflaterFactory2C0065.this.m261();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ᵎ, reason: contains not printable characters */
    private static class C0087 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static void m292(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ᵔ, reason: contains not printable characters */
    private class C0088 extends ContentFrameLayout {
        public C0088(Context context) {
            super(context);
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private boolean m293(int i, int i2) {
            return i < -5 || i2 < -5 || i > getWidth() + 5 || i2 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return LayoutInflaterFactory2C0065.this.m265(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !m293((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            LayoutInflaterFactory2C0065.this.m266(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(C2966.m7943(getContext(), i));
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ᵢ, reason: contains not printable characters */
    protected static final class C0089 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f335;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f336;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f337;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f338;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        int f339;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        int f340;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        ViewGroup f341;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        View f342;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        View f343;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        C0128 f344;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        C0125 f345;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        Context f346;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        boolean f347;

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        boolean f348;

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        boolean f349;

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        public boolean f350;

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        boolean f351 = false;

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        boolean f352;

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        Bundle f353;

        C0089(int i) {
            this.f335 = i;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        InterfaceC0139 m294(InterfaceC0137.InterfaceC0138 interfaceC0138) {
            if (this.f344 == null) {
                return null;
            }
            if (this.f345 == null) {
                C0125 c0125 = new C0125(this.f346, C2791.f7860);
                this.f345 = c0125;
                c0125.mo375(interfaceC0138);
                this.f344.m440(this.f345);
            }
            return this.f345.m411(this.f341);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public boolean m295() {
            if (this.f342 == null) {
                return false;
            }
            return this.f343 != null || this.f345.m410().getCount() > 0;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        void m296(C0128 c0128) {
            C0125 c0125;
            C0128 c01282 = this.f344;
            if (c0128 == c01282) {
                return;
            }
            if (c01282 != null) {
                c01282.m469(this.f345);
            }
            this.f344 = c0128;
            if (c0128 == null || (c0125 = this.f345) == null) {
                return;
            }
            c0128.m440(c0125);
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        void m297(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(C2785.f7698, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                themeNewTheme.applyStyle(i, true);
            }
            themeNewTheme.resolveAttribute(C2785.f7726, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                themeNewTheme.applyStyle(i2, true);
            } else {
                themeNewTheme.applyStyle(C2793.f7885, true);
            }
            C4051 c4051 = new C4051(context, 0);
            c4051.getTheme().setTo(themeNewTheme);
            this.f346 = c4051;
            TypedArray typedArrayObtainStyledAttributes = c4051.obtainStyledAttributes(C2794.f7919);
            this.f336 = typedArrayObtainStyledAttributes.getResourceId(C2794.f7922, 0);
            this.f340 = typedArrayObtainStyledAttributes.getResourceId(C2794.f7921, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ⁱ, reason: contains not printable characters */
    private final class C0090 implements InterfaceC0137.InterfaceC0138 {
        C0090() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137.InterfaceC0138
        /* JADX INFO: renamed from: ʻ */
        public void mo275(C0128 c0128, boolean z) {
            C0128 c0128Mo446 = c0128.mo446();
            boolean z2 = c0128Mo446 != c0128;
            LayoutInflaterFactory2C0065 layoutInflaterFactory2C0065 = LayoutInflaterFactory2C0065.this;
            if (z2) {
                c0128 = c0128Mo446;
            }
            C0089 c0089M243 = layoutInflaterFactory2C0065.m243(c0128);
            if (c0089M243 != null) {
                if (!z2) {
                    LayoutInflaterFactory2C0065.this.m264(c0089M243, z);
                } else {
                    LayoutInflaterFactory2C0065.this.m263(c0089M243.f335, c0089M243, c0128Mo446);
                    LayoutInflaterFactory2C0065.this.m264(c0089M243, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137.InterfaceC0138
        /* JADX INFO: renamed from: ʼ */
        public boolean mo276(C0128 c0128) {
            Window.Callback callbackM247;
            if (c0128 != c0128.mo446()) {
                return true;
            }
            LayoutInflaterFactory2C0065 layoutInflaterFactory2C0065 = LayoutInflaterFactory2C0065.this;
            if (!layoutInflaterFactory2C0065.f298 || (callbackM247 = layoutInflaterFactory2C0065.m247()) == null || LayoutInflaterFactory2C0065.this.f286) {
                return true;
            }
            callbackM247.onMenuOpened(108, c0128);
            return true;
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        boolean z = i < 21;
        f258 = z;
        f259 = new int[]{R.attr.windowBackground};
        f260 = !"robolectric".equals(Build.FINGERPRINT);
        f261 = i >= 17;
        if (!z || f262) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(new C0066(Thread.getDefaultUncaughtExceptionHandler()));
        f262 = true;
    }

    LayoutInflaterFactory2C0065(Activity activity, InterfaceC0063 interfaceC0063) {
        this(activity, null, interfaceC0063, activity);
    }

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    private void m211() {
        if (this.f305) {
            return;
        }
        this.f307 = m241();
        CharSequence charSequenceM246 = m246();
        if (!TextUtils.isEmpty(charSequenceM246)) {
            InterfaceC0222 interfaceC0222 = this.f287;
            if (interfaceC0222 != null) {
                interfaceC0222.setWindowTitle(charSequenceM246);
            } else if (m257() != null) {
                m257().mo92(charSequenceM246);
            } else {
                TextView textView = this.f309;
                if (textView != null) {
                    textView.setText(charSequenceM246);
                }
            }
        }
        m235();
        m256(this.f307);
        this.f305 = true;
        C0089 c0089M245 = m245(0, false);
        if (this.f286) {
            return;
        }
        if (c0089M245 == null || c0089M245.f344 == null) {
            m220(108);
        }
    }

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    private void m212() {
        if (this.f275 == null) {
            Object obj = this.f271;
            if (obj instanceof Activity) {
                m238(((Activity) obj).getWindow());
            }
        }
        if (this.f275 == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    private static Configuration m213(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f = configuration.fontScale;
            float f2 = configuration2.fontScale;
            if (f != f2) {
                configuration3.fontScale = f2;
            }
            int i = configuration.mcc;
            int i2 = configuration2.mcc;
            if (i != i2) {
                configuration3.mcc = i2;
            }
            int i3 = configuration.mnc;
            int i4 = configuration2.mnc;
            if (i3 != i4) {
                configuration3.mnc = i4;
            }
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 24) {
                C0080.m284(configuration, configuration2, configuration3);
            } else if (!C2820.m7544(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i6 = configuration.touchscreen;
            int i7 = configuration2.touchscreen;
            if (i6 != i7) {
                configuration3.touchscreen = i7;
            }
            int i8 = configuration.keyboard;
            int i9 = configuration2.keyboard;
            if (i8 != i9) {
                configuration3.keyboard = i9;
            }
            int i10 = configuration.keyboardHidden;
            int i11 = configuration2.keyboardHidden;
            if (i10 != i11) {
                configuration3.keyboardHidden = i11;
            }
            int i12 = configuration.navigation;
            int i13 = configuration2.navigation;
            if (i12 != i13) {
                configuration3.navigation = i13;
            }
            int i14 = configuration.navigationHidden;
            int i15 = configuration2.navigationHidden;
            if (i14 != i15) {
                configuration3.navigationHidden = i15;
            }
            int i16 = configuration.orientation;
            int i17 = configuration2.orientation;
            if (i16 != i17) {
                configuration3.orientation = i17;
            }
            int i18 = configuration.screenLayout & 15;
            int i19 = configuration2.screenLayout;
            if (i18 != (i19 & 15)) {
                configuration3.screenLayout |= i19 & 15;
            }
            int i20 = configuration.screenLayout & 192;
            int i21 = configuration2.screenLayout;
            if (i20 != (i21 & 192)) {
                configuration3.screenLayout |= i21 & 192;
            }
            int i22 = configuration.screenLayout & 48;
            int i23 = configuration2.screenLayout;
            if (i22 != (i23 & 48)) {
                configuration3.screenLayout |= i23 & 48;
            }
            int i24 = configuration.screenLayout & 768;
            int i25 = configuration2.screenLayout;
            if (i24 != (i25 & 768)) {
                configuration3.screenLayout |= i25 & 768;
            }
            if (i5 >= 26) {
                C0081.m285(configuration, configuration2, configuration3);
            }
            int i26 = configuration.uiMode & 15;
            int i27 = configuration2.uiMode;
            if (i26 != (i27 & 15)) {
                configuration3.uiMode |= i27 & 15;
            }
            int i28 = configuration.uiMode & 48;
            int i29 = configuration2.uiMode;
            if (i28 != (i29 & 48)) {
                configuration3.uiMode |= i29 & 48;
            }
            int i30 = configuration.screenWidthDp;
            int i31 = configuration2.screenWidthDp;
            if (i30 != i31) {
                configuration3.screenWidthDp = i31;
            }
            int i32 = configuration.screenHeightDp;
            int i33 = configuration2.screenHeightDp;
            if (i32 != i33) {
                configuration3.screenHeightDp = i33;
            }
            int i34 = configuration.smallestScreenWidthDp;
            int i35 = configuration2.smallestScreenWidthDp;
            if (i34 != i35) {
                configuration3.smallestScreenWidthDp = i35;
            }
            if (i5 >= 17) {
                C0078.m282(configuration, configuration2, configuration3);
            }
        }
        return configuration3;
    }

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    private AbstractC0084 m214(Context context) {
        if (this.f304 == null) {
            this.f304 = new C0083(context);
        }
        return this.f304;
    }

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    private AbstractC0084 m215(Context context) {
        if (this.f300 == null) {
            this.f300 = new C0086(C0041.m100(context));
        }
        return this.f300;
    }

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    private void m216() {
        m211();
        if (this.f298 && this.f281 == null) {
            Object obj = this.f271;
            if (obj instanceof Activity) {
                this.f281 = new C0050((Activity) this.f271, this.f263);
            } else if (obj instanceof Dialog) {
                this.f281 = new C0050((Dialog) this.f271);
            }
            AbstractC0037 abstractC0037 = this.f281;
            if (abstractC0037 != null) {
                abstractC0037.mo88(this.f310);
            }
        }
    }

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    private boolean m217(C0089 c0089) {
        View view = c0089.f343;
        if (view != null) {
            c0089.f342 = view;
            return true;
        }
        if (c0089.f344 == null) {
            return false;
        }
        if (this.f291 == null) {
            this.f291 = new C0090();
        }
        View view2 = (View) c0089.m294(this.f291);
        c0089.f342 = view2;
        return view2 != null;
    }

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    private boolean m218(C0089 c0089) {
        c0089.m297(m244());
        c0089.f341 = new C0088(c0089.f346);
        c0089.f337 = 81;
        return true;
    }

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    private boolean m219(C0089 c0089) {
        Resources.Theme themeNewTheme;
        Context context = this.f273;
        int i = c0089.f335;
        if ((i == 0 || i == 108) && this.f287 != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(C2785.f7708, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(C2785.f7710, typedValue, true);
            } else {
                theme.resolveAttribute(C2785.f7710, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                C4051 c4051 = new C4051(context, 0);
                c4051.getTheme().setTo(themeNewTheme);
                context = c4051;
            }
        }
        C0128 c0128 = new C0128(context);
        c0128.mo475(this);
        c0089.m296(c0128);
        return true;
    }

    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    private void m220(int i) {
        this.f308 = (1 << i) | this.f308;
        if (this.f306) {
            return;
        }
        C2377.m6307(this.f275.getDecorView(), this.f294);
        this.f306 = true;
    }

    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    private boolean m221() {
        if (!this.f290 && (this.f271 instanceof Activity)) {
            PackageManager packageManager = this.f273.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            try {
                int i = Build.VERSION.SDK_INT;
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.f273, this.f271.getClass()), i >= 29 ? 269221888 : i >= 24 ? 786432 : 0);
                this.f302 = (activityInfo == null || (activityInfo.configChanges & Opcode.JUMBO_OPCODE) == 0) ? false : true;
            } catch (PackageManager.NameNotFoundException e) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                this.f302 = false;
            }
        }
        this.f290 = true;
        return this.f302;
    }

    /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
    private boolean m222(int i, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        C0089 c0089M245 = m245(i, true);
        if (c0089M245.f349) {
            return false;
        }
        return m226(c0089M245, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m223(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            ˈ.ʼ r0 = r4.f293
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            r0 = 1
            androidx.appcompat.app.ˋ$ᵢ r2 = r4.m245(r5, r0)
            if (r5 != 0) goto L43
            androidx.appcompat.widget.ʼˆ r5 = r4.f287
            if (r5 == 0) goto L43
            boolean r5 = r5.mo554()
            if (r5 == 0) goto L43
            android.content.Context r5 = r4.f273
            android.view.ViewConfiguration r5 = android.view.ViewConfiguration.get(r5)
            boolean r5 = r5.hasPermanentMenuKey()
            if (r5 != 0) goto L43
            androidx.appcompat.widget.ʼˆ r5 = r4.f287
            boolean r5 = r5.mo550()
            if (r5 != 0) goto L3c
            boolean r5 = r4.f286
            if (r5 != 0) goto L62
            boolean r5 = r4.m226(r2, r6)
            if (r5 == 0) goto L62
            androidx.appcompat.widget.ʼˆ r5 = r4.f287
            boolean r0 = r5.mo552()
            goto L68
        L3c:
            androidx.appcompat.widget.ʼˆ r5 = r4.f287
            boolean r0 = r5.mo551()
            goto L68
        L43:
            boolean r5 = r2.f349
            if (r5 != 0) goto L64
            boolean r3 = r2.f348
            if (r3 == 0) goto L4c
            goto L64
        L4c:
            boolean r5 = r2.f347
            if (r5 == 0) goto L62
            boolean r5 = r2.f352
            if (r5 == 0) goto L5b
            r2.f347 = r1
            boolean r5 = r4.m226(r2, r6)
            goto L5c
        L5b:
            r5 = 1
        L5c:
            if (r5 == 0) goto L62
            r4.m224(r2, r6)
            goto L68
        L62:
            r0 = 0
            goto L68
        L64:
            r4.m264(r2, r0)
            r0 = r5
        L68:
            if (r0 == 0) goto L85
            android.content.Context r5 = r4.f273
            android.content.Context r5 = r5.getApplicationContext()
            java.lang.String r6 = "audio"
            java.lang.Object r5 = r5.getSystemService(r6)
            android.media.AudioManager r5 = (android.media.AudioManager) r5
            if (r5 == 0) goto L7e
            r5.playSoundEffect(r1)
            goto L85
        L7e:
            java.lang.String r5 = "AppCompatDelegate"
            java.lang.String r6 = "Couldn't get audio manager"
            android.util.Log.w(r5, r6)
        L85:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.LayoutInflaterFactory2C0065.m223(int, android.view.KeyEvent):boolean");
    }

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    private void m224(C0089 c0089, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (c0089.f349 || this.f286) {
            return;
        }
        if (c0089.f335 == 0 && (this.f273.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackM247 = m247();
        if (callbackM247 != null && !callbackM247.onMenuOpened(c0089.f335, c0089.f344)) {
            m264(c0089, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f273.getSystemService("window");
        if (windowManager != null && m226(c0089, keyEvent)) {
            ViewGroup viewGroup = c0089.f341;
            if (viewGroup != null && !c0089.f351) {
                View view = c0089.f343;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                }
                c0089.f348 = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, c0089.f338, c0089.f339, 1002, 8519680, -3);
                layoutParams2.gravity = c0089.f337;
                layoutParams2.windowAnimations = c0089.f340;
                windowManager.addView(c0089.f341, layoutParams2);
                c0089.f349 = true;
            }
            if (viewGroup == null) {
                if (!m218(c0089) || c0089.f341 == null) {
                    return;
                }
            } else if (c0089.f351 && viewGroup.getChildCount() > 0) {
                c0089.f341.removeAllViews();
            }
            if (!m217(c0089) || !c0089.m295()) {
                c0089.f351 = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = c0089.f342.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            c0089.f341.setBackgroundResource(c0089.f336);
            ViewParent parent = c0089.f342.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(c0089.f342);
            }
            c0089.f341.addView(c0089.f342, layoutParams3);
            if (!c0089.f342.hasFocus()) {
                c0089.f342.requestFocus();
            }
            i = -2;
            c0089.f348 = false;
            WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i, -2, c0089.f338, c0089.f339, 1002, 8519680, -3);
            layoutParams22.gravity = c0089.f337;
            layoutParams22.windowAnimations = c0089.f340;
            windowManager.addView(c0089.f341, layoutParams22);
            c0089.f349 = true;
        }
    }

    /* JADX INFO: renamed from: ʼˉ, reason: contains not printable characters */
    private boolean m225(C0089 c0089, int i, KeyEvent keyEvent, int i2) {
        C0128 c0128;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((c0089.f347 || m226(c0089, keyEvent)) && (c0128 = c0089.f344) != null) {
            zPerformShortcut = c0128.performShortcut(i, keyEvent, i2);
        }
        if (zPerformShortcut && (i2 & 1) == 0 && this.f287 == null) {
            m264(c0089, true);
        }
        return zPerformShortcut;
    }

    /* JADX INFO: renamed from: ʼˊ, reason: contains not printable characters */
    private boolean m226(C0089 c0089, KeyEvent keyEvent) {
        InterfaceC0222 interfaceC0222;
        InterfaceC0222 interfaceC02222;
        InterfaceC0222 interfaceC02223;
        if (this.f286) {
            return false;
        }
        if (c0089.f347) {
            return true;
        }
        C0089 c00892 = this.f274;
        if (c00892 != null && c00892 != c0089) {
            m264(c00892, false);
        }
        Window.Callback callbackM247 = m247();
        if (callbackM247 != null) {
            c0089.f343 = callbackM247.onCreatePanelView(c0089.f335);
        }
        int i = c0089.f335;
        boolean z = i == 0 || i == 108;
        if (z && (interfaceC02223 = this.f287) != null) {
            interfaceC02223.mo553();
        }
        if (c0089.f343 == null && (!z || !(m257() instanceof C0098))) {
            C0128 c0128 = c0089.f344;
            if (c0128 == null || c0089.f352) {
                if (c0128 == null && (!m219(c0089) || c0089.f344 == null)) {
                    return false;
                }
                if (z && this.f287 != null) {
                    if (this.f289 == null) {
                        this.f289 = new C0075();
                    }
                    this.f287.mo548(c0089.f344, this.f289);
                }
                c0089.f344.m439();
                if (!callbackM247.onCreatePanelMenu(c0089.f335, c0089.f344)) {
                    c0089.m296(null);
                    if (z && (interfaceC0222 = this.f287) != null) {
                        interfaceC0222.mo548(null, this.f289);
                    }
                    return false;
                }
                c0089.f352 = false;
            }
            c0089.f344.m439();
            Bundle bundle = c0089.f353;
            if (bundle != null) {
                c0089.f344.m458(bundle);
                c0089.f353 = null;
            }
            if (!callbackM247.onPreparePanel(0, c0089.f343, c0089.f344)) {
                if (z && (interfaceC02222 = this.f287) != null) {
                    interfaceC02222.mo548(null, this.f289);
                }
                c0089.f344.m438();
                return false;
            }
            boolean z2 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            c0089.f350 = z2;
            c0089.f344.setQwertyMode(z2);
            c0089.f344.m438();
        }
        c0089.f347 = true;
        c0089.f348 = false;
        this.f274 = c0089;
        return true;
    }

    /* JADX INFO: renamed from: ʼˋ, reason: contains not printable characters */
    private void m227(boolean z) {
        InterfaceC0222 interfaceC0222 = this.f287;
        if (interfaceC0222 == null || !interfaceC0222.mo554() || (ViewConfiguration.get(this.f273).hasPermanentMenuKey() && !this.f287.mo549())) {
            C0089 c0089M245 = m245(0, true);
            c0089M245.f351 = true;
            m264(c0089M245, false);
            m224(c0089M245, null);
            return;
        }
        Window.Callback callbackM247 = m247();
        if (this.f287.mo550() && z) {
            this.f287.mo551();
            if (this.f286) {
                return;
            }
            callbackM247.onPanelClosed(108, m245(0, true).f344);
            return;
        }
        if (callbackM247 == null || this.f286) {
            return;
        }
        if (this.f306 && (this.f308 & 1) != 0) {
            this.f275.getDecorView().removeCallbacks(this.f294);
            this.f294.run();
        }
        C0089 c0089M2452 = m245(0, true);
        C0128 c0128 = c0089M2452.f344;
        if (c0128 == null || c0089M2452.f352 || !callbackM247.onPreparePanel(0, c0089M2452.f343, c0128)) {
            return;
        }
        callbackM247.onMenuOpened(108, c0089M2452.f344);
        this.f287.mo552();
    }

    /* JADX INFO: renamed from: ʼˎ, reason: contains not printable characters */
    private int m228(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i != 9) {
            return i;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    /* JADX INFO: renamed from: ʼˑ, reason: contains not printable characters */
    private boolean m229(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f275.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || C2377.m6373((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    /* JADX INFO: renamed from: ʼـ, reason: contains not printable characters */
    private void m230() {
        if (this.f305) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* JADX INFO: renamed from: ʼٴ, reason: contains not printable characters */
    private ActivityC0060 m231() {
        for (Context baseContext = this.f273; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof ActivityC0060) {
                return (ActivityC0060) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /* JADX INFO: renamed from: ʼᐧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m232(int r7, boolean r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.f273
            r1 = 0
            android.content.res.Configuration r0 = r6.m240(r0, r7, r1)
            boolean r2 = r6.m221()
            android.content.Context r3 = r6.f273
            android.content.res.Resources r3 = r3.getResources()
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.uiMode
            r3 = r3 & 48
            int r0 = r0.uiMode
            r0 = r0 & 48
            r4 = 1
            if (r3 == r0) goto L47
            if (r8 == 0) goto L47
            if (r2 != 0) goto L47
            boolean r8 = r6.f276
            if (r8 == 0) goto L47
            boolean r8 = androidx.appcompat.app.LayoutInflaterFactory2C0065.f260
            if (r8 != 0) goto L30
            boolean r8 = r6.f282
            if (r8 == 0) goto L47
        L30:
            java.lang.Object r8 = r6.f271
            boolean r5 = r8 instanceof android.app.Activity
            if (r5 == 0) goto L47
            android.app.Activity r8 = (android.app.Activity) r8
            boolean r8 = r8.isChild()
            if (r8 != 0) goto L47
            java.lang.Object r8 = r6.f271
            android.app.Activity r8 = (android.app.Activity) r8
            androidx.core.app.C0471.m1471(r8)
            r8 = 1
            goto L48
        L47:
            r8 = 0
        L48:
            if (r8 != 0) goto L50
            if (r3 == r0) goto L50
            r6.m233(r0, r2, r1)
            goto L51
        L50:
            r4 = r8
        L51:
            if (r4 == 0) goto L5e
            java.lang.Object r8 = r6.f271
            boolean r0 = r8 instanceof androidx.appcompat.app.ActivityC0060
            if (r0 == 0) goto L5e
            androidx.appcompat.app.ˈ r8 = (androidx.appcompat.app.ActivityC0060) r8
            r8.onNightModeChanged(r7)
        L5e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.LayoutInflaterFactory2C0065.m232(int, boolean):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ʼᴵ, reason: contains not printable characters */
    private void m233(int i, boolean z, Configuration configuration) {
        Resources resources = this.f273.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i | (resources.getConfiguration().uiMode & (-49));
        resources.updateConfiguration(configuration2, null);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26) {
            C0115.m345(resources);
        }
        int i3 = this.f288;
        if (i3 != 0) {
            this.f273.setTheme(i3);
            if (i2 >= 23) {
                this.f273.getTheme().applyStyle(this.f288, true);
            }
        }
        if (z) {
            Object obj = this.f271;
            if (obj instanceof Activity) {
                Activity activity = (Activity) obj;
                if (activity instanceof InterfaceC0735) {
                    if (((InterfaceC0735) activity).getLifecycle().mo2415().m2420(AbstractC0729.EnumC0732.STARTED)) {
                        activity.onConfigurationChanged(configuration2);
                    }
                } else if (this.f280) {
                    activity.onConfigurationChanged(configuration2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʼᵔ, reason: contains not printable characters */
    private void m234(View view) {
        view.setBackgroundColor((C2377.m6355(view) & ItemType.CLASS_DATA_ITEM) != 0 ? C4362.m9747(this.f273, C2787.f7742) : C4362.m9747(this.f273, C2787.f7741));
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private void m235() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f307.findViewById(R.id.content);
        View decorView = this.f275.getDecorView();
        contentFrameLayout.m593(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f273.obtainStyledAttributes(C2794.f7919);
        typedArrayObtainStyledAttributes.getValue(C2794.f7931, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(C2794.f7932, contentFrameLayout.getMinWidthMinor());
        int i = C2794.f7929;
        if (typedArrayObtainStyledAttributes.hasValue(i)) {
            typedArrayObtainStyledAttributes.getValue(i, contentFrameLayout.getFixedWidthMajor());
        }
        int i2 = C2794.f7930;
        if (typedArrayObtainStyledAttributes.hasValue(i2)) {
            typedArrayObtainStyledAttributes.getValue(i2, contentFrameLayout.getFixedWidthMinor());
        }
        int i3 = C2794.f7927;
        if (typedArrayObtainStyledAttributes.hasValue(i3)) {
            typedArrayObtainStyledAttributes.getValue(i3, contentFrameLayout.getFixedHeightMajor());
        }
        int i4 = C2794.f7928;
        if (typedArrayObtainStyledAttributes.hasValue(i4)) {
            typedArrayObtainStyledAttributes.getValue(i4, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private boolean m236(boolean z) {
        if (this.f286) {
            return false;
        }
        int iM237 = m237();
        boolean zM232 = m232(m249(this.f273, iM237), z);
        if (iM237 == 0) {
            m215(this.f273).m291();
        } else {
            AbstractC0084 abstractC0084 = this.f300;
            if (abstractC0084 != null) {
                abstractC0084.m290();
            }
        }
        if (iM237 == 3) {
            m214(this.f273).m291();
        } else {
            AbstractC0084 abstractC00842 = this.f304;
            if (abstractC00842 != null) {
                abstractC00842.m290();
            }
        }
        return zM232;
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private int m237() {
        int i = this.f284;
        return i != -100 ? i : AbstractC0064.m182();
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private void m238(Window window) {
        if (this.f275 != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof C0082) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        C0082 c0082 = new C0082(callback);
        this.f277 = c0082;
        window.setCallback(c0082);
        C0298 c0298M1015 = C0298.m1015(this.f273, null, f259);
        Drawable drawableM1024 = c0298M1015.m1024(0);
        if (drawableM1024 != null) {
            window.setBackgroundDrawable(drawableM1024);
        }
        c0298M1015.m1036();
        this.f275 = window;
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    private void m239() {
        AbstractC0084 abstractC0084 = this.f300;
        if (abstractC0084 != null) {
            abstractC0084.m290();
        }
        AbstractC0084 abstractC00842 = this.f304;
        if (abstractC00842 != null) {
            abstractC00842.m290();
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private Configuration m240(Context context, int i, Configuration configuration) {
        int i2 = i != 1 ? i != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private ViewGroup m241() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f273.obtainStyledAttributes(C2794.f7919);
        int i = C2794.f7924;
        if (!typedArrayObtainStyledAttributes.hasValue(i)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C2794.f7933, false)) {
            mo202(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(i, false)) {
            mo202(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C2794.f7925, false)) {
            mo202(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C2794.f7926, false)) {
            mo202(10);
        }
        this.f268 = typedArrayObtainStyledAttributes.getBoolean(C2794.f7920, false);
        typedArrayObtainStyledAttributes.recycle();
        m212();
        this.f275.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f273);
        if (this.f272) {
            viewGroup = this.f269 ? (ViewGroup) layoutInflaterFrom.inflate(C2791.f7865, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(C2791.f7864, (ViewGroup) null);
        } else if (this.f268) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(C2791.f7856, (ViewGroup) null);
            this.f263 = false;
            this.f298 = false;
        } else if (this.f298) {
            TypedValue typedValue = new TypedValue();
            this.f273.getTheme().resolveAttribute(C2785.f7708, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C4051(this.f273, typedValue.resourceId) : this.f273).inflate(C2791.f7866, (ViewGroup) null);
            InterfaceC0222 interfaceC0222 = (InterfaceC0222) viewGroup.findViewById(C2790.f7838);
            this.f287 = interfaceC0222;
            interfaceC0222.setWindowCallback(m247());
            if (this.f263) {
                this.f287.mo558(109);
            }
            if (this.f312) {
                this.f287.mo558(2);
            }
            if (this.f296) {
                this.f287.mo558(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f298 + ", windowActionBarOverlay: " + this.f263 + ", android:windowIsFloating: " + this.f268 + ", windowActionModeOverlay: " + this.f269 + ", windowNoTitle: " + this.f272 + " }");
        }
        if (Build.VERSION.SDK_INT >= 21) {
            C2377.m6328(viewGroup, new C0068());
        } else if (viewGroup instanceof InterfaceC0230) {
            ((InterfaceC0230) viewGroup).setOnFitSystemWindowsListener(new C0069());
        }
        if (this.f287 == null) {
            this.f309 = (TextView) viewGroup.findViewById(C2790.f7826);
        }
        C0310.m1069(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(C2790.f7811);
        ViewGroup viewGroup2 = (ViewGroup) this.f275.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f275.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new C0070());
        return viewGroup;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return m267(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.view.menu.C0128.InterfaceC0129
    /* JADX INFO: renamed from: ʻ */
    public boolean mo148(C0128 c0128, MenuItem menuItem) {
        C0089 c0089M243;
        Window.Callback callbackM247 = m247();
        if (callbackM247 == null || this.f286 || (c0089M243 = m243(c0128.mo446())) == null) {
            return false;
        }
        return callbackM247.onMenuItemSelected(c0089M243.f335, menuItem);
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ʻʻ */
    public void mo185(View view) {
        m211();
        ViewGroup viewGroup = (ViewGroup) this.f307.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f277.m8916().onContentChanged();
    }

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    void m242() {
        C2417 c2417 = this.f301;
        if (c2417 != null) {
            c2417.m6460();
        }
    }

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    C0089 m243(Menu menu) {
        C0089[] c0089Arr = this.f292;
        int length = c0089Arr != null ? c0089Arr.length : 0;
        for (int i = 0; i < length; i++) {
            C0089 c0089 = c0089Arr[i];
            if (c0089 != null && c0089.f344 == menu) {
                return c0089;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    final Context m244() {
        AbstractC0037 abstractC0037Mo197 = mo197();
        Context contextMo81 = abstractC0037Mo197 != null ? abstractC0037Mo197.mo81() : null;
        return contextMo81 == null ? this.f273 : contextMo81;
    }

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    protected C0089 m245(int i, boolean z) {
        C0089[] c0089Arr = this.f292;
        if (c0089Arr == null || c0089Arr.length <= i) {
            C0089[] c0089Arr2 = new C0089[i + 1];
            if (c0089Arr != null) {
                System.arraycopy(c0089Arr, 0, c0089Arr2, 0, c0089Arr.length);
            }
            this.f292 = c0089Arr2;
            c0089Arr = c0089Arr2;
        }
        C0089 c0089 = c0089Arr[i];
        if (c0089 != null) {
            return c0089;
        }
        C0089 c00892 = new C0089(i);
        c0089Arr[i] = c00892;
        return c00892;
    }

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    final CharSequence m246() {
        Object obj = this.f271;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f285;
    }

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    final Window.Callback m247() {
        return this.f275.getCallback();
    }

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    public boolean m248() {
        return this.f303;
    }

    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    int m249(Context context, int i) {
        if (i == -100) {
            return -1;
        }
        if (i != -1) {
            if (i == 0) {
                if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return m215(context).mo288();
                }
                return -1;
            }
            if (i != 1 && i != 2) {
                if (i == 3) {
                    return m214(context).mo288();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
    boolean m250() {
        AbstractC4047 abstractC4047 = this.f293;
        if (abstractC4047 != null) {
            abstractC4047.mo150();
            return true;
        }
        AbstractC0037 abstractC0037Mo197 = mo197();
        return abstractC0037Mo197 != null && abstractC0037Mo197.mo78();
    }

    /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
    boolean m251(int i, KeyEvent keyEvent) {
        if (i == 4) {
            this.f278 = (keyEvent.getFlags() & Opcode.VOLATILE_FIELD_ACCESSOR) != 0;
        } else if (i == 82) {
            m222(0, keyEvent);
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
    boolean m252(int i, KeyEvent keyEvent) {
        AbstractC0037 abstractC0037Mo197 = mo197();
        if (abstractC0037Mo197 != null && abstractC0037Mo197.mo85(i, keyEvent)) {
            return true;
        }
        C0089 c0089 = this.f274;
        if (c0089 != null && m225(c0089, keyEvent.getKeyCode(), keyEvent, 1)) {
            C0089 c00892 = this.f274;
            if (c00892 != null) {
                c00892.f348 = true;
            }
            return true;
        }
        if (this.f274 == null) {
            C0089 c0089M245 = m245(0, true);
            m226(c0089M245, keyEvent);
            boolean zM225 = m225(c0089M245, keyEvent.getKeyCode(), keyEvent, 1);
            c0089M245.f347 = false;
            if (zM225) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
    boolean m253(int i, KeyEvent keyEvent) {
        if (i == 4) {
            boolean z = this.f278;
            this.f278 = false;
            C0089 c0089M245 = m245(0, false);
            if (c0089M245 != null && c0089M245.f349) {
                if (!z) {
                    m264(c0089M245, true);
                }
                return true;
            }
            if (m250()) {
                return true;
            }
        } else if (i == 82) {
            m223(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.C0128.InterfaceC0129
    /* JADX INFO: renamed from: ʼ */
    public void mo149(C0128 c0128) {
        m227(true);
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ʼʼ */
    public void mo186(Toolbar toolbar) {
        if (this.f271 instanceof Activity) {
            AbstractC0037 abstractC0037Mo197 = mo197();
            if (abstractC0037Mo197 instanceof C0050) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f283 = null;
            if (abstractC0037Mo197 != null) {
                abstractC0037Mo197.mo84();
            }
            if (toolbar != null) {
                C0098 c0098 = new C0098(toolbar, m246(), this.f277);
                this.f281 = c0098;
                this.f275.setCallback(c0098.m306());
            } else {
                this.f281 = null;
                this.f275.setCallback(this.f277);
            }
            mo200();
        }
    }

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    void m254(int i) {
        AbstractC0037 abstractC0037Mo197;
        if (i != 108 || (abstractC0037Mo197 = mo197()) == null) {
            return;
        }
        abstractC0037Mo197.mo79(true);
    }

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    void m255(int i) {
        if (i == 108) {
            AbstractC0037 abstractC0037Mo197 = mo197();
            if (abstractC0037Mo197 != null) {
                abstractC0037Mo197.mo79(false);
                return;
            }
            return;
        }
        if (i == 0) {
            C0089 c0089M245 = m245(i, true);
            if (c0089M245.f349) {
                m264(c0089M245, false);
            }
        }
    }

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    void m256(ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
    final AbstractC0037 m257() {
        return this.f281;
    }

    /* JADX INFO: renamed from: ʼˏ, reason: contains not printable characters */
    final boolean m258() {
        ViewGroup viewGroup;
        return this.f305 && (viewGroup = this.f307) != null && C2377.m6375(viewGroup);
    }

    /* JADX INFO: renamed from: ʼי, reason: contains not printable characters */
    AbstractC4047 m259(AbstractC4047.InterfaceC4048 interfaceC4048) {
        AbstractC4047 abstractC4047OnWindowStartingSupportActionMode;
        Context c4051;
        InterfaceC0063 interfaceC0063;
        m242();
        AbstractC4047 abstractC4047 = this.f293;
        if (abstractC4047 != null) {
            abstractC4047.mo150();
        }
        if (!(interfaceC4048 instanceof C0076)) {
            interfaceC4048 = new C0076(interfaceC4048);
        }
        InterfaceC0063 interfaceC00632 = this.f279;
        if (interfaceC00632 == null || this.f286) {
            abstractC4047OnWindowStartingSupportActionMode = null;
        } else {
            try {
                abstractC4047OnWindowStartingSupportActionMode = interfaceC00632.onWindowStartingSupportActionMode(interfaceC4048);
            } catch (AbstractMethodError unused) {
                abstractC4047OnWindowStartingSupportActionMode = null;
            }
        }
        if (abstractC4047OnWindowStartingSupportActionMode != null) {
            this.f293 = abstractC4047OnWindowStartingSupportActionMode;
        } else {
            if (this.f295 == null) {
                if (this.f268) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f273.getTheme();
                    theme.resolveAttribute(C2785.f7708, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f273.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        c4051 = new C4051(this.f273, 0);
                        c4051.getTheme().setTo(themeNewTheme);
                    } else {
                        c4051 = this.f273;
                    }
                    this.f295 = new ActionBarContextView(c4051);
                    PopupWindow popupWindow = new PopupWindow(c4051, (AttributeSet) null, C2785.f7714);
                    this.f297 = popupWindow;
                    C0567.m1718(popupWindow, 2);
                    this.f297.setContentView(this.f295);
                    this.f297.setWidth(-1);
                    c4051.getTheme().resolveAttribute(C2785.f7700, typedValue, true);
                    this.f295.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, c4051.getResources().getDisplayMetrics()));
                    this.f297.setHeight(-2);
                    this.f299 = new RunnableC0071();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.f307.findViewById(C2790.f7823);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(m244()));
                        this.f295 = (ActionBarContextView) viewStubCompat.m689();
                    }
                }
            }
            if (this.f295 != null) {
                m242();
                this.f295.m538();
                C4052 c4052 = new C4052(this.f295.getContext(), this.f295, interfaceC4048, this.f297 == null);
                if (interfaceC4048.mo277(c4052, c4052.mo152())) {
                    c4052.mo156();
                    this.f295.m536(c4052);
                    this.f293 = c4052;
                    if (m258()) {
                        this.f295.setAlpha(0.0f);
                        C2417 c2417M6459 = C2377.m6338(this.f295).m6459(1.0f);
                        this.f301 = c2417M6459;
                        c2417M6459.m6464(new C0073());
                    } else {
                        this.f295.setAlpha(1.0f);
                        this.f295.setVisibility(0);
                        this.f295.sendAccessibilityEvent(32);
                        if (this.f295.getParent() instanceof View) {
                            C2377.m6312((View) this.f295.getParent());
                        }
                    }
                    if (this.f297 != null) {
                        this.f275.getDecorView().post(this.f299);
                    }
                } else {
                    this.f293 = null;
                }
            }
        }
        AbstractC4047 abstractC40472 = this.f293;
        if (abstractC40472 != null && (interfaceC0063 = this.f279) != null) {
            interfaceC0063.onSupportActionModeStarted(abstractC40472);
        }
        return this.f293;
    }

    /* JADX INFO: renamed from: ʼᵎ, reason: contains not printable characters */
    final int m260(C2426 c2426, Rect rect) {
        boolean z;
        boolean z2;
        int iM6482 = c2426 != null ? c2426.m6482() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.f295;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f295.getLayoutParams();
            if (this.f295.isShown()) {
                if (this.f264 == null) {
                    this.f264 = new Rect();
                    this.f265 = new Rect();
                }
                Rect rect2 = this.f264;
                Rect rect3 = this.f265;
                if (c2426 == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(c2426.m6480(), c2426.m6482(), c2426.m6481(), c2426.m6479());
                }
                C0310.m1067(this.f307, rect2, rect3);
                int i = rect2.top;
                int i2 = rect2.left;
                int i3 = rect2.right;
                C2426 c2426M6345 = C2377.m6345(this.f307);
                int iM6480 = c2426M6345 == null ? 0 : c2426M6345.m6480();
                int iM6481 = c2426M6345 == null ? 0 : c2426M6345.m6481();
                if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i;
                    marginLayoutParams.leftMargin = i2;
                    marginLayoutParams.rightMargin = i3;
                    z2 = true;
                }
                if (i <= 0 || this.f311 != null) {
                    View view = this.f311;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != iM6480 || marginLayoutParams2.rightMargin != iM6481) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = iM6480;
                            marginLayoutParams2.rightMargin = iM6481;
                            this.f311.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f273);
                    this.f311 = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iM6480;
                    layoutParams.rightMargin = iM6481;
                    this.f307.addView(this.f311, -1, layoutParams);
                }
                View view3 = this.f311;
                z = view3 != null;
                if (z && view3.getVisibility() != 0) {
                    m234(this.f311);
                }
                if (!this.f269 && z) {
                    iM6482 = 0;
                }
                z = z;
                z = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z = false;
            }
            if (z) {
                this.f295.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f311;
        if (view4 != null) {
            view4.setVisibility(z ? 0 : 8);
        }
        return iM6482;
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ʽʽ */
    public void mo187(View view, ViewGroup.LayoutParams layoutParams) {
        m211();
        ViewGroup viewGroup = (ViewGroup) this.f307.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f277.m8916().onContentChanged();
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ʾ */
    public void mo188(View view, ViewGroup.LayoutParams layoutParams) {
        m211();
        ((ViewGroup) this.f307.findViewById(R.id.content)).addView(view, layoutParams);
        this.f277.m8916().onContentChanged();
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ʾʾ */
    public final void mo189(CharSequence charSequence) {
        this.f285 = charSequence;
        InterfaceC0222 interfaceC0222 = this.f287;
        if (interfaceC0222 != null) {
            interfaceC0222.setWindowTitle(charSequence);
            return;
        }
        if (m257() != null) {
            m257().mo92(charSequence);
            return;
        }
        TextView textView = this.f309;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ʿʿ */
    public void mo191(int i) {
        this.f288 = i;
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ˆ */
    public Context mo192(Context context) {
        this.f276 = true;
        int iM249 = m249(context, m237());
        Configuration configurationM213 = null;
        if (f261 && (context instanceof ContextThemeWrapper)) {
            try {
                C0087.m292((ContextThemeWrapper) context, m240(context, iM249, null));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof C4051) {
            try {
                ((C4051) context).m8886(m240(context, iM249, null));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f260) {
            return super.mo192(context);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            Configuration configuration = new Configuration();
            configuration.uiMode = -1;
            configuration.fontScale = 0.0f;
            Configuration configuration2 = C0078.m281(context, configuration).getResources().getConfiguration();
            Configuration configuration3 = context.getResources().getConfiguration();
            configuration2.uiMode = configuration3.uiMode;
            if (!configuration2.equals(configuration3)) {
                configurationM213 = m213(configuration2, configuration3);
            }
        }
        Configuration configurationM240 = m240(context, iM249, configurationM213);
        C4051 c4051 = new C4051(context, C2793.f7886);
        c4051.m8886(configurationM240);
        try {
            if (context.getTheme() != null) {
                C4405.C4409.m9845(c4051.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.mo192(c4051);
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public boolean m261() {
        return m236(true);
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ˊ */
    public <T extends View> T mo193(int i) {
        m211();
        return (T) this.f275.findViewById(i);
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ˎ */
    public final C0043.InterfaceC0045 mo194() {
        return new C0074();
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    void m262(C0128 c0128) {
        if (this.f270) {
            return;
        }
        this.f270 = true;
        this.f287.mo559();
        Window.Callback callbackM247 = m247();
        if (callbackM247 != null && !this.f286) {
            callbackM247.onPanelClosed(108, c0128);
        }
        this.f270 = false;
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ˏ */
    public int mo195() {
        return this.f284;
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    void m263(int i, C0089 c0089, Menu menu) {
        if (menu == null) {
            if (c0089 == null && i >= 0) {
                C0089[] c0089Arr = this.f292;
                if (i < c0089Arr.length) {
                    c0089 = c0089Arr[i];
                }
            }
            if (c0089 != null) {
                menu = c0089.f344;
            }
        }
        if ((c0089 == null || c0089.f349) && !this.f286) {
            this.f277.m8916().onPanelClosed(i, menu);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ˑ */
    public MenuInflater mo196() {
        if (this.f283 == null) {
            m216();
            AbstractC0037 abstractC0037 = this.f281;
            this.f283 = new C4055(abstractC0037 != null ? abstractC0037.mo81() : this.f273);
        }
        return this.f283;
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: י */
    public AbstractC0037 mo197() {
        m216();
        return this.f281;
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    void m264(C0089 c0089, boolean z) {
        ViewGroup viewGroup;
        InterfaceC0222 interfaceC0222;
        if (z && c0089.f335 == 0 && (interfaceC0222 = this.f287) != null && interfaceC0222.mo550()) {
            m262(c0089.f344);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f273.getSystemService("window");
        if (windowManager != null && c0089.f349 && (viewGroup = c0089.f341) != null) {
            windowManager.removeView(viewGroup);
            if (z) {
                m263(c0089.f335, c0089, null);
            }
        }
        c0089.f347 = false;
        c0089.f348 = false;
        c0089.f349 = false;
        c0089.f342 = null;
        c0089.f351 = true;
        if (this.f274 == c0089) {
            this.f274 = null;
        }
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ـ */
    public void mo198() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f273);
        if (layoutInflaterFrom.getFactory() == null) {
            C2485.m6587(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof LayoutInflaterFactory2C0065) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ــ */
    public AbstractC4047 mo199(AbstractC4047.InterfaceC4048 interfaceC4048) {
        InterfaceC0063 interfaceC0063;
        if (interfaceC4048 == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        AbstractC4047 abstractC4047 = this.f293;
        if (abstractC4047 != null) {
            abstractC4047.mo150();
        }
        C0076 c0076 = new C0076(interfaceC4048);
        AbstractC0037 abstractC0037Mo197 = mo197();
        if (abstractC0037Mo197 != null) {
            AbstractC4047 abstractC4047Mo93 = abstractC0037Mo197.mo93(c0076);
            this.f293 = abstractC4047Mo93;
            if (abstractC4047Mo93 != null && (interfaceC0063 = this.f279) != null) {
                interfaceC0063.onSupportActionModeStarted(abstractC4047Mo93);
            }
        }
        if (this.f293 == null) {
            this.f293 = m259(c0076);
        }
        return this.f293;
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ٴ */
    public void mo200() {
        AbstractC0037 abstractC0037Mo197 = mo197();
        if (abstractC0037Mo197 == null || !abstractC0037Mo197.mo82()) {
            m220(0);
        }
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    boolean m265(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f271;
        if (((obj instanceof C2482.InterfaceC2483) || (obj instanceof DialogC0108)) && (decorView = this.f275.getDecorView()) != null && C2482.m6582(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f277.m8916().dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? m251(keyCode, keyEvent) : m253(keyCode, keyEvent);
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ᐧ */
    public void mo201(Configuration configuration) {
        AbstractC0037 abstractC0037Mo197;
        if (this.f298 && this.f305 && (abstractC0037Mo197 = mo197()) != null) {
            abstractC0037Mo197.mo83(configuration);
        }
        C0336.m1121().m1128(this.f273);
        m236(false);
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ᐧᐧ */
    public boolean mo202(int i) {
        int iM228 = m228(i);
        if (this.f272 && iM228 == 108) {
            return false;
        }
        if (this.f298 && iM228 == 1) {
            this.f298 = false;
        }
        if (iM228 == 1) {
            m230();
            this.f272 = true;
            return true;
        }
        if (iM228 == 2) {
            m230();
            this.f312 = true;
            return true;
        }
        if (iM228 == 5) {
            m230();
            this.f296 = true;
            return true;
        }
        if (iM228 == 10) {
            m230();
            this.f269 = true;
            return true;
        }
        if (iM228 == 108) {
            m230();
            this.f298 = true;
            return true;
        }
        if (iM228 != 109) {
            return this.f275.requestFeature(iM228);
        }
        m230();
        this.f263 = true;
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ᴵ */
    public void mo203(Bundle bundle) {
        String strM1512;
        this.f276 = true;
        m236(false);
        m212();
        Object obj = this.f271;
        if (obj instanceof Activity) {
            try {
                strM1512 = C0506.m1512((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strM1512 = null;
            }
            if (strM1512 != null) {
                AbstractC0037 abstractC0037M257 = m257();
                if (abstractC0037M257 == null) {
                    this.f310 = true;
                } else {
                    abstractC0037M257.mo88(true);
                }
            }
            AbstractC0064.m179(this);
        }
        this.f282 = true;
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ᴵᴵ */
    public void mo204(int i) {
        m211();
        ViewGroup viewGroup = (ViewGroup) this.f307.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f273).inflate(i, viewGroup);
        this.f277.m8916().onContentChanged();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ᵎ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo205() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f271
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L9
            androidx.appcompat.app.AbstractC0064.m183(r3)
        L9:
            boolean r0 = r3.f306
            if (r0 == 0) goto L18
            android.view.Window r0 = r3.f275
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.f294
            r0.removeCallbacks(r1)
        L18:
            r0 = 0
            r3.f280 = r0
            r0 = 1
            r3.f286 = r0
            int r0 = r3.f284
            r1 = -100
            if (r0 == r1) goto L48
            java.lang.Object r0 = r3.f271
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L48
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L48
            ˏ.ˈ<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.LayoutInflaterFactory2C0065.f257
            java.lang.Object r1 = r3.f271
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f284
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L57
        L48:
            ˏ.ˈ<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.LayoutInflaterFactory2C0065.f257
            java.lang.Object r1 = r3.f271
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L57:
            androidx.appcompat.app.ʻ r0 = r3.f281
            if (r0 == 0) goto L5e
            r0.mo84()
        L5e:
            r3.m239()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.LayoutInflaterFactory2C0065.mo205():void");
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ᵔ */
    public void mo206(Bundle bundle) {
        m211();
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    void m266(int i) {
        m264(m245(i, true), true);
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ᵢ */
    public void mo207() {
        AbstractC0037 abstractC0037Mo197 = mo197();
        if (abstractC0037Mo197 != null) {
            abstractC0037Mo197.mo91(true);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ⁱ */
    public void mo208(Bundle bundle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    public View m267(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        if (this.f266 == null) {
            String string = this.f273.obtainStyledAttributes(C2794.f7919).getString(C2794.f7923);
            if (string == null) {
                this.f266 = new C0110();
            } else {
                try {
                    this.f266 = (C0110) Class.forName(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f266 = new C0110();
                }
            }
        }
        boolean z2 = f258;
        boolean zM229 = false;
        if (z2) {
            if (this.f267 == null) {
                this.f267 = new C0112();
            }
            if (this.f267.m342(attributeSet)) {
                z = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zM229 = m229((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zM229 = true;
                }
                z = zM229;
            }
        } else {
            z = false;
        }
        return this.f266.m337(view, str, context, attributeSet, z, z2, true, C0308.m1064());
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ﹳ */
    public void mo209() {
        this.f280 = true;
        m261();
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    void m268() {
        C0128 c0128;
        InterfaceC0222 interfaceC0222 = this.f287;
        if (interfaceC0222 != null) {
            interfaceC0222.mo559();
        }
        if (this.f297 != null) {
            this.f275.getDecorView().removeCallbacks(this.f299);
            if (this.f297.isShowing()) {
                try {
                    this.f297.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f297 = null;
        }
        m242();
        C0089 c0089M245 = m245(0, false);
        if (c0089M245 == null || (c0128 = c0089M245.f344) == null) {
            return;
        }
        c0128.close();
    }

    @Override // androidx.appcompat.app.AbstractC0064
    /* JADX INFO: renamed from: ﹶ */
    public void mo210() {
        this.f280 = false;
        AbstractC0037 abstractC0037Mo197 = mo197();
        if (abstractC0037Mo197 != null) {
            abstractC0037Mo197.mo91(false);
        }
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    void m269(int i) {
        C0089 c0089M245;
        C0089 c0089M2452 = m245(i, true);
        if (c0089M2452.f344 != null) {
            Bundle bundle = new Bundle();
            c0089M2452.f344.m471(bundle);
            if (bundle.size() > 0) {
                c0089M2452.f353 = bundle;
            }
            c0089M2452.f344.m439();
            c0089M2452.f344.clear();
        }
        c0089M2452.f352 = true;
        c0089M2452.f351 = true;
        if ((i != 108 && i != 0) || this.f287 == null || (c0089M245 = m245(0, false)) == null) {
            return;
        }
        c0089M245.f347 = false;
        m226(c0089M245, null);
    }

    LayoutInflaterFactory2C0065(Dialog dialog, InterfaceC0063 interfaceC0063) {
        this(dialog.getContext(), dialog.getWindow(), interfaceC0063, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private LayoutInflaterFactory2C0065(Context context, Window window, InterfaceC0063 interfaceC0063, Object obj) {
        C4142<String, Integer> c4142;
        Integer num;
        ActivityC0060 activityC0060M231;
        this.f301 = null;
        this.f303 = true;
        this.f284 = -100;
        this.f294 = new RunnableC0067();
        this.f273 = context;
        this.f279 = interfaceC0063;
        this.f271 = obj;
        if (this.f284 == -100 && (obj instanceof Dialog) && (activityC0060M231 = m231()) != null) {
            this.f284 = activityC0060M231.getDelegate().mo195();
        }
        if (this.f284 == -100 && (num = (c4142 = f257).get(obj.getClass().getName())) != null) {
            this.f284 = num.intValue();
            c4142.remove(obj.getClass().getName());
        }
        if (window != null) {
            m238(window);
        }
        C0336.m1123();
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ˋ$ـ, reason: contains not printable characters */
    class C0082 extends WindowCallbackC4064 {
        C0082(Window.Callback callback) {
            super(callback);
        }

        @Override // p105.WindowCallbackC4064, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return LayoutInflaterFactory2C0065.this.m265(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // p105.WindowCallbackC4064, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || LayoutInflaterFactory2C0065.this.m252(keyEvent.getKeyCode(), keyEvent);
        }

        @Override // p105.WindowCallbackC4064, android.view.Window.Callback
        public void onContentChanged() {
        }

        @Override // p105.WindowCallbackC4064, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof C0128)) {
                return super.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // p105.WindowCallbackC4064, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            LayoutInflaterFactory2C0065.this.m254(i);
            return true;
        }

        @Override // p105.WindowCallbackC4064, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            super.onPanelClosed(i, menu);
            LayoutInflaterFactory2C0065.this.m255(i);
        }

        @Override // p105.WindowCallbackC4064, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            C0128 c0128 = menu instanceof C0128 ? (C0128) menu : null;
            if (i == 0 && c0128 == null) {
                return false;
            }
            if (c0128 != null) {
                c0128.m437(true);
            }
            boolean zOnPreparePanel = super.onPreparePanel(i, view, menu);
            if (c0128 != null) {
                c0128.m437(false);
            }
            return zOnPreparePanel;
        }

        @Override // p105.WindowCallbackC4064, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            C0128 c0128;
            C0089 c0089M245 = LayoutInflaterFactory2C0065.this.m245(0, true);
            if (c0089M245 == null || (c0128 = c0089M245.f344) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i);
            } else {
                super.onProvideKeyboardShortcuts(list, c0128, i);
            }
        }

        @Override // p105.WindowCallbackC4064, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return LayoutInflaterFactory2C0065.this.m248() ? m286(callback) : super.onWindowStartingActionMode(callback);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final ActionMode m286(ActionMode.Callback callback) {
            C4053.C4054 c4054 = new C4053.C4054(LayoutInflaterFactory2C0065.this.f273, callback);
            AbstractC4047 abstractC4047Mo199 = LayoutInflaterFactory2C0065.this.mo199(c4054);
            if (abstractC4047Mo199 != null) {
                return c4054.m8890(abstractC4047Mo199);
            }
            return null;
        }

        @Override // p105.WindowCallbackC4064, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            if (LayoutInflaterFactory2C0065.this.m248() && i == 0) {
                return m286(callback);
            }
            return super.onWindowStartingActionMode(callback, i);
        }
    }
}
