package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.app.AbstractC0037;
import androidx.appcompat.view.menu.C0128;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.C0284;
import androidx.appcompat.widget.InterfaceC0223;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p028.C2377;
import p028.C2417;
import p028.C2422;
import p028.InterfaceC2421;
import p028.InterfaceC2423;
import p052.C2785;
import p052.C2790;
import p052.C2794;
import p105.AbstractC4047;
import p105.C4046;
import p105.C4055;
import p105.C4058;

/* JADX INFO: renamed from: androidx.appcompat.app.ʽʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0050 extends AbstractC0037 implements ActionBarOverlayLayout.InterfaceC0149 {

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private static final Interpolator f205 = new AccelerateInterpolator();

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private static final Interpolator f206 = new DecelerateInterpolator();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    Context f207;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private Context f209;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private Activity f210;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    ActionBarOverlayLayout f212;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    ActionBarContainer f213;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    InterfaceC0223 f214;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    ActionBarContextView f215;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    View f216;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    C0284 f217;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f220;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    C0054 f221;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    AbstractC4047 f222;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    AbstractC4047.InterfaceC4048 f223;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private boolean f224;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    boolean f226;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private boolean f227;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    boolean f231;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    boolean f232;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private boolean f233;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    C4058 f235;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private boolean f236;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private ArrayList<Object> f218 = new ArrayList<>();

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f219 = -1;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private ArrayList<AbstractC0037.InterfaceC0039> f225 = new ArrayList<>();

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private int f229 = 0;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    boolean f230 = true;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private boolean f234 = true;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    final InterfaceC2421 f228 = new C0051();

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    final InterfaceC2421 f208 = new C0052();

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    final InterfaceC2423 f211 = new C0053();

    /* JADX INFO: renamed from: androidx.appcompat.app.ʽʽ$ʻ, reason: contains not printable characters */
    class C0051 extends C2422 {
        C0051() {
        }

        @Override // p028.InterfaceC2421
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo146(View view) {
            View view2;
            C0050 c0050 = C0050.this;
            if (c0050.f230 && (view2 = c0050.f216) != null) {
                view2.setTranslationY(0.0f);
                C0050.this.f213.setTranslationY(0.0f);
            }
            C0050.this.f213.setVisibility(8);
            C0050.this.f213.setTransitioning(false);
            C0050 c00502 = C0050.this;
            c00502.f235 = null;
            c00502.m145();
            ActionBarOverlayLayout actionBarOverlayLayout = C0050.this.f212;
            if (actionBarOverlayLayout != null) {
                C2377.m6312(actionBarOverlayLayout);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ʽʽ$ʼ, reason: contains not printable characters */
    class C0052 extends C2422 {
        C0052() {
        }

        @Override // p028.InterfaceC2421
        /* JADX INFO: renamed from: ʻ */
        public void mo146(View view) {
            C0050 c0050 = C0050.this;
            c0050.f235 = null;
            c0050.f213.requestLayout();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ʽʽ$ʽ, reason: contains not printable characters */
    class C0053 implements InterfaceC2423 {
        C0053() {
        }

        @Override // p028.InterfaceC2423
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo147(View view) {
            ((View) C0050.this.f213.getParent()).invalidate();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ʽʽ$ʾ, reason: contains not printable characters */
    public class C0054 extends AbstractC4047 implements C0128.InterfaceC0129 {

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final Context f240;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private final C0128 f241;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private AbstractC4047.InterfaceC4048 f242;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private WeakReference<View> f243;

        public C0054(Context context, AbstractC4047.InterfaceC4048 interfaceC4048) {
            this.f240 = context;
            this.f242 = interfaceC4048;
            C0128 c0128M461 = new C0128(context).m461(1);
            this.f241 = c0128M461;
            c0128M461.mo475(this);
        }

        @Override // androidx.appcompat.view.menu.C0128.InterfaceC0129
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public boolean mo148(C0128 c0128, MenuItem menuItem) {
            AbstractC4047.InterfaceC4048 interfaceC4048 = this.f242;
            if (interfaceC4048 != null) {
                return interfaceC4048.mo280(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0128.InterfaceC0129
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void mo149(C0128 c0128) {
            if (this.f242 == null) {
                return;
            }
            mo156();
            C0050.this.f215.m539();
        }

        @Override // p105.AbstractC4047
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void mo150() {
            C0050 c0050 = C0050.this;
            if (c0050.f221 != this) {
                return;
            }
            if (C0050.m129(c0050.f231, c0050.f232, false)) {
                this.f242.mo279(this);
            } else {
                C0050 c00502 = C0050.this;
                c00502.f222 = this;
                c00502.f223 = this.f242;
            }
            this.f242 = null;
            C0050.this.m144(false);
            C0050.this.f215.m535();
            C0050.this.f214.mo803().sendAccessibilityEvent(32);
            C0050 c00503 = C0050.this;
            c00503.f212.setHideOnContentScrollEnabled(c00503.f226);
            C0050.this.f221 = null;
        }

        @Override // p105.AbstractC4047
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public View mo151() {
            WeakReference<View> weakReference = this.f243;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // p105.AbstractC4047
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public Menu mo152() {
            return this.f241;
        }

        @Override // p105.AbstractC4047
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public MenuInflater mo153() {
            return new C4055(this.f240);
        }

        @Override // p105.AbstractC4047
        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public CharSequence mo154() {
            return C0050.this.f215.getSubtitle();
        }

        @Override // p105.AbstractC4047
        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public CharSequence mo155() {
            return C0050.this.f215.getTitle();
        }

        @Override // p105.AbstractC4047
        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public void mo156() {
            if (C0050.this.f221 != this) {
                return;
            }
            this.f241.m439();
            try {
                this.f242.mo278(this, this.f241);
            } finally {
                this.f241.m438();
            }
        }

        @Override // p105.AbstractC4047
        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public boolean mo157() {
            return C0050.this.f215.m537();
        }

        @Override // p105.AbstractC4047
        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public void mo158(View view) {
            C0050.this.f215.setCustomView(view);
            this.f243 = new WeakReference<>(view);
        }

        @Override // p105.AbstractC4047
        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        public void mo159(int i) {
            mo160(C0050.this.f207.getResources().getString(i));
        }

        @Override // p105.AbstractC4047
        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        public void mo160(CharSequence charSequence) {
            C0050.this.f215.setSubtitle(charSequence);
        }

        @Override // p105.AbstractC4047
        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        public void mo161(int i) {
            mo162(C0050.this.f207.getResources().getString(i));
        }

        @Override // p105.AbstractC4047
        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        public void mo162(CharSequence charSequence) {
            C0050.this.f215.setTitle(charSequence);
        }

        @Override // p105.AbstractC4047
        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        public void mo163(boolean z) {
            super.mo163(z);
            C0050.this.f215.setTitleOptional(z);
        }

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        public boolean m164() {
            this.f241.m439();
            try {
                return this.f242.mo277(this, this.f241);
            } finally {
                this.f241.m438();
            }
        }
    }

    public C0050(Activity activity, boolean z) {
        this.f210 = activity;
        View decorView = activity.getWindow().getDecorView();
        m124(decorView);
        if (z) {
            return;
        }
        this.f216 = decorView.findViewById(R.id.content);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private InterfaceC0223 m122(View view) {
        if (view instanceof InterfaceC0223) {
            return (InterfaceC0223) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private void m123() {
        if (this.f233) {
            this.f233 = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f212;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            m127(false);
        }
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private void m124(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(C2790.f7838);
        this.f212 = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f214 = m122(view.findViewById(C2790.f7809));
        this.f215 = (ActionBarContextView) view.findViewById(C2790.f7819);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(C2790.f7813);
        this.f213 = actionBarContainer;
        InterfaceC0223 interfaceC0223 = this.f214;
        if (interfaceC0223 == null || this.f215 == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f207 = interfaceC0223.mo806();
        boolean z = (this.f214.mo798() & 4) != 0;
        if (z) {
            this.f220 = true;
        }
        C4046 c4046M8872 = C4046.m8872(this.f207);
        m140(c4046M8872.m8873() || z);
        m125(c4046M8872.m8878());
        TypedArray typedArrayObtainStyledAttributes = this.f207.obtainStyledAttributes(null, C2794.f7888, C2785.f7702, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(C2794.f8111, false)) {
            m139(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C2794.f8096, 0);
        if (dimensionPixelSize != 0) {
            m138(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private void m125(boolean z) {
        this.f227 = z;
        if (z) {
            this.f213.setTabContainer(null);
            this.f214.mo802(this.f217);
        } else {
            this.f214.mo802(null);
            this.f213.setTabContainer(this.f217);
        }
        boolean z2 = m133() == 2;
        C0284 c0284 = this.f217;
        if (c0284 != null) {
            if (z2) {
                c0284.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f212;
                if (actionBarOverlayLayout != null) {
                    C2377.m6312(actionBarOverlayLayout);
                }
            } else {
                c0284.setVisibility(8);
            }
        }
        this.f214.mo813(!this.f227 && z2);
        this.f212.setHasNonEmbeddedTabs(!this.f227 && z2);
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private boolean m126() {
        return C2377.m6375(this.f213);
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private void m127(boolean z) {
        if (m129(this.f231, this.f232, this.f233)) {
            if (this.f234) {
                return;
            }
            this.f234 = true;
            m143(z);
            return;
        }
        if (this.f234) {
            this.f234 = false;
            m142(z);
        }
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private void m128() {
        if (this.f233) {
            return;
        }
        this.f233 = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f212;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        m127(false);
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    static boolean m129(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return (z || z2) ? false : true;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0149
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void mo130(boolean z) {
        this.f230 = z;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0149
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void mo131() {
        if (this.f232) {
            this.f232 = false;
            m127(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0149
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void mo132() {
        C4058 c4058 = this.f235;
        if (c4058 != null) {
            c4058.m8903();
            this.f235 = null;
        }
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public int m133() {
        return this.f214.mo807();
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0149
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void mo134(int i) {
        this.f229 = i;
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public void m135(boolean z) {
        m141(z ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0149
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void mo136() {
        if (this.f232) {
            return;
        }
        this.f232 = true;
        m127(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0149
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void mo137() {
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public void m138(float f) {
        C2377.m6323(this.f213, f);
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public void m139(boolean z) {
        if (z && !this.f212.m566()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f226 = z;
        this.f212.setHideOnContentScrollEnabled(z);
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ˉ */
    public boolean mo78() {
        InterfaceC0223 interfaceC0223 = this.f214;
        if (interfaceC0223 == null || !interfaceC0223.mo810()) {
            return false;
        }
        this.f214.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ˊ */
    public void mo79(boolean z) {
        if (z == this.f224) {
            return;
        }
        this.f224 = z;
        int size = this.f225.size();
        for (int i = 0; i < size; i++) {
            this.f225.get(i).m94(z);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ˋ */
    public int mo80() {
        return this.f214.mo798();
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public void m140(boolean z) {
        this.f214.mo805(z);
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ˎ */
    public Context mo81() {
        if (this.f209 == null) {
            TypedValue typedValue = new TypedValue();
            this.f207.getTheme().resolveAttribute(C2785.f7710, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f209 = new ContextThemeWrapper(this.f207, i);
            } else {
                this.f209 = this.f207;
            }
        }
        return this.f209;
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ˑ */
    public void mo83(Configuration configuration) {
        m125(C4046.m8872(this.f207).m8878());
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ـ */
    public boolean mo85(int i, KeyEvent keyEvent) {
        Menu menuMo152;
        C0054 c0054 = this.f221;
        if (c0054 == null || (menuMo152 = c0054.mo152()) == null) {
            return false;
        }
        menuMo152.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuMo152.performShortcut(i, keyEvent, 0);
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public void m141(int i, int i2) {
        int iMo798 = this.f214.mo798();
        if ((i2 & 4) != 0) {
            this.f220 = true;
        }
        this.f214.mo814((i & i2) | ((i2 ^ (-1)) & iMo798));
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public void m142(boolean z) {
        View view;
        C4058 c4058 = this.f235;
        if (c4058 != null) {
            c4058.m8903();
        }
        if (this.f229 != 0 || (!this.f236 && !z)) {
            this.f228.mo146(null);
            return;
        }
        this.f213.setAlpha(1.0f);
        this.f213.setTransitioning(true);
        C4058 c40582 = new C4058();
        float f = -this.f213.getHeight();
        if (z) {
            this.f213.getLocationInWindow(new int[]{0, 0});
            f -= r5[1];
        }
        C2417 c2417M6468 = C2377.m6338(this.f213).m6468(f);
        c2417M6468.m6466(this.f211);
        c40582.m8905(c2417M6468);
        if (this.f230 && (view = this.f216) != null) {
            c40582.m8905(C2377.m6338(view).m6468(f));
        }
        c40582.m8908(f205);
        c40582.m8907(250L);
        c40582.m8909(this.f228);
        this.f235 = c40582;
        c40582.m8910();
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ᴵ */
    public void mo88(boolean z) {
        if (this.f220) {
            return;
        }
        m135(z);
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public void m143(boolean z) {
        View view;
        View view2;
        C4058 c4058 = this.f235;
        if (c4058 != null) {
            c4058.m8903();
        }
        this.f213.setVisibility(0);
        if (this.f229 == 0 && (this.f236 || z)) {
            this.f213.setTranslationY(0.0f);
            float f = -this.f213.getHeight();
            if (z) {
                this.f213.getLocationInWindow(new int[]{0, 0});
                f -= r5[1];
            }
            this.f213.setTranslationY(f);
            C4058 c40582 = new C4058();
            C2417 c2417M6468 = C2377.m6338(this.f213).m6468(0.0f);
            c2417M6468.m6466(this.f211);
            c40582.m8905(c2417M6468);
            if (this.f230 && (view2 = this.f216) != null) {
                view2.setTranslationY(f);
                c40582.m8905(C2377.m6338(this.f216).m6468(0.0f));
            }
            c40582.m8908(f206);
            c40582.m8907(250L);
            c40582.m8909(this.f208);
            this.f235 = c40582;
            c40582.m8910();
        } else {
            this.f213.setAlpha(1.0f);
            this.f213.setTranslationY(0.0f);
            if (this.f230 && (view = this.f216) != null) {
                view.setTranslationY(0.0f);
            }
            this.f208.mo146(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f212;
        if (actionBarOverlayLayout != null) {
            C2377.m6312(actionBarOverlayLayout);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ᵎ */
    public void mo89(int i) {
        this.f214.mo804(i);
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ᵔ */
    public void mo90(Drawable drawable) {
        this.f214.mo812(drawable);
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ᵢ */
    public void mo91(boolean z) {
        C4058 c4058;
        this.f236 = z;
        if (z || (c4058 = this.f235) == null) {
            return;
        }
        c4058.m8903();
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ⁱ */
    public void mo92(CharSequence charSequence) {
        this.f214.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ﹳ */
    public AbstractC4047 mo93(AbstractC4047.InterfaceC4048 interfaceC4048) {
        C0054 c0054 = this.f221;
        if (c0054 != null) {
            c0054.mo150();
        }
        this.f212.setHideOnContentScrollEnabled(false);
        this.f215.m538();
        C0054 c00542 = new C0054(this.f215.getContext(), interfaceC4048);
        if (!c00542.m164()) {
            return null;
        }
        this.f221 = c00542;
        c00542.mo156();
        this.f215.m536(c00542);
        m144(true);
        this.f215.sendAccessibilityEvent(32);
        return c00542;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public void m144(boolean z) {
        C2417 c2417Mo808;
        C2417 c2417Mo534;
        if (z) {
            m128();
        } else {
            m123();
        }
        if (!m126()) {
            if (z) {
                this.f214.mo799(4);
                this.f215.setVisibility(0);
                return;
            } else {
                this.f214.mo799(0);
                this.f215.setVisibility(8);
                return;
            }
        }
        if (z) {
            c2417Mo534 = this.f214.mo808(4, 100L);
            c2417Mo808 = this.f215.mo534(0, 200L);
        } else {
            c2417Mo808 = this.f214.mo808(0, 200L);
            c2417Mo534 = this.f215.mo534(8, 100L);
        }
        C4058 c4058 = new C4058();
        c4058.m8906(c2417Mo534, c2417Mo808);
        c4058.m8910();
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    void m145() {
        AbstractC4047.InterfaceC4048 interfaceC4048 = this.f223;
        if (interfaceC4048 != null) {
            interfaceC4048.mo279(this.f222);
            this.f222 = null;
            this.f223 = null;
        }
    }

    public C0050(Dialog dialog) {
        m124(dialog.getWindow().getDecorView());
    }
}
