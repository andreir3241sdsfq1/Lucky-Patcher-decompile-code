package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.view.menu.C0128;
import androidx.appcompat.view.menu.InterfaceC0137;
import androidx.appcompat.widget.Toolbar;
import p028.C2377;
import p028.C2417;
import p028.C2422;
import p052.C2785;
import p052.C2789;
import p052.C2790;
import p052.C2792;
import p052.C2794;
import p078.C2966;
import p107.C4066;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʽᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0299 implements InterfaceC0223 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    Toolbar f1069;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f1070;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private View f1071;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private View f1072;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private Drawable f1073;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private Drawable f1074;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private Drawable f1075;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private boolean f1076;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    CharSequence f1077;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private CharSequence f1078;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private CharSequence f1079;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    Window.Callback f1080;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    boolean f1081;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private C0313 f1082;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private int f1083;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private int f1084;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private Drawable f1085;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽᵔ$ʻ, reason: contains not printable characters */
    class ViewOnClickListenerC0300 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final C4066 f1086;

        ViewOnClickListenerC0300() {
            this.f1086 = new C4066(C0299.this.f1069.getContext(), 0, R.id.home, 0, 0, C0299.this.f1077);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C0299 c0299 = C0299.this;
            Window.Callback callback = c0299.f1080;
            if (callback == null || !c0299.f1081) {
                return;
            }
            callback.onMenuItemSelected(0, this.f1086);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽᵔ$ʼ, reason: contains not printable characters */
    class C0301 extends C2422 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private boolean f1088 = false;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f1089;

        C0301(int i) {
            this.f1089 = i;
        }

        @Override // p028.InterfaceC2421
        /* JADX INFO: renamed from: ʻ */
        public void mo146(View view) {
            if (this.f1088) {
                return;
            }
            C0299.this.f1069.setVisibility(this.f1089);
        }

        @Override // p028.C2422, p028.InterfaceC2421
        /* JADX INFO: renamed from: ʼ */
        public void mo274(View view) {
            C0299.this.f1069.setVisibility(0);
        }

        @Override // p028.C2422, p028.InterfaceC2421
        /* JADX INFO: renamed from: ʽ */
        public void mo695(View view) {
            this.f1088 = true;
        }
    }

    public C0299(Toolbar toolbar, boolean z) {
        this(toolbar, z, C2792.f7871, C2789.f7790);
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private void m1037() {
        if ((this.f1070 & 4) != 0) {
            if (TextUtils.isEmpty(this.f1079)) {
                this.f1069.setNavigationContentDescription(this.f1084);
            } else {
                this.f1069.setNavigationContentDescription(this.f1079);
            }
        }
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private void m1038() {
        Drawable drawable;
        int i = this.f1070;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.f1074) == null) {
            drawable = this.f1073;
        }
        this.f1069.setLogo(drawable);
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private void m1039() {
        if ((this.f1070 & 4) == 0) {
            this.f1069.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f1069;
        Drawable drawable = this.f1075;
        if (drawable == null) {
            drawable = this.f1085;
        }
        toolbar.setNavigationIcon(drawable);
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private void m1040(CharSequence charSequence) {
        this.f1077 = charSequence;
        if ((this.f1070 & 8) != 0) {
            this.f1069.setTitle(charSequence);
        }
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private int m1041() {
        if (this.f1069.getNavigationIcon() == null) {
            return 11;
        }
        this.f1085 = this.f1069.getNavigationIcon();
        return 15;
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    public void collapseActionView() {
        this.f1069.m668();
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    public CharSequence getTitle() {
        return this.f1069.getTitle();
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    public void setIcon(int i) {
        setIcon(i != 0 ? C2966.m7943(mo806(), i) : null);
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    public void setWindowCallback(Window.Callback callback) {
        this.f1080 = callback;
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f1076) {
            return;
        }
        m1040(charSequence);
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ʻ */
    public void mo789(Menu menu, InterfaceC0137.InterfaceC0138 interfaceC0138) {
        if (this.f1082 == null) {
            C0313 c0313 = new C0313(this.f1069.getContext());
            this.f1082 = c0313;
            c0313.m383(C2790.f7821);
        }
        this.f1082.mo375(interfaceC0138);
        this.f1069.m670((C0128) menu, this.f1082);
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public void m1042(int i) {
        if (i == this.f1084) {
            return;
        }
        this.f1084 = i;
        if (TextUtils.isEmpty(this.f1069.getNavigationContentDescription())) {
            mo804(this.f1084);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ʼ */
    public boolean mo790() {
        return this.f1069.m684();
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public void m1043(CharSequence charSequence) {
        this.f1079 = charSequence;
        m1037();
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ʽ */
    public boolean mo791() {
        return this.f1069.m680();
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public void m1044(Drawable drawable) {
        this.f1074 = drawable;
        m1038();
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ʾ */
    public boolean mo792() {
        return this.f1069.m682();
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public void m1045(CharSequence charSequence) {
        this.f1076 = true;
        m1040(charSequence);
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ʿ */
    public boolean mo793() {
        return this.f1069.m675();
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public void m1046(CharSequence charSequence) {
        this.f1078 = charSequence;
        if ((this.f1070 & 8) != 0) {
            this.f1069.setSubtitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ˆ */
    public void mo794() {
        this.f1081 = true;
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ˈ */
    public boolean mo795() {
        return this.f1069.m666();
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ˉ */
    public void mo796() {
        this.f1069.m669();
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ˊ */
    public void mo797(InterfaceC0137.InterfaceC0138 interfaceC0138, C0128.InterfaceC0129 interfaceC0129) {
        this.f1069.m673(interfaceC0138, interfaceC0129);
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ˋ */
    public int mo798() {
        return this.f1070;
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ˎ */
    public void mo799(int i) {
        this.f1069.setVisibility(i);
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ˏ */
    public Menu mo800() {
        return this.f1069.getMenu();
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ˑ */
    public void mo801(int i) {
        m1044(i != 0 ? C2966.m7943(mo806(), i) : null);
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: י */
    public void mo802(C0284 c0284) {
        View view = this.f1071;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1069;
            if (parent == toolbar) {
                toolbar.removeView(this.f1071);
            }
        }
        this.f1071 = c0284;
        if (c0284 == null || this.f1083 != 2) {
            return;
        }
        this.f1069.addView(c0284, 0);
        Toolbar.C0179 c0179 = (Toolbar.C0179) this.f1071.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) c0179).width = -2;
        ((ViewGroup.MarginLayoutParams) c0179).height = -2;
        c0179.f178 = 8388691;
        c0284.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ـ */
    public ViewGroup mo803() {
        return this.f1069;
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ٴ */
    public void mo804(int i) {
        m1043(i == 0 ? null : mo806().getString(i));
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ᐧ */
    public void mo805(boolean z) {
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ᴵ */
    public Context mo806() {
        return this.f1069.getContext();
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public void m1047(View view) {
        View view2 = this.f1072;
        if (view2 != null && (this.f1070 & 16) != 0) {
            this.f1069.removeView(view2);
        }
        this.f1072 = view;
        if (view == null || (this.f1070 & 16) == 0) {
            return;
        }
        this.f1069.addView(view);
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ᵎ */
    public int mo807() {
        return this.f1083;
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ᵔ */
    public C2417 mo808(int i, long j) {
        return C2377.m6338(this.f1069).m6459(i == 0 ? 1.0f : 0.0f).m6462(j).m6464(new C0301(i));
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ᵢ */
    public void mo809() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ⁱ */
    public boolean mo810() {
        return this.f1069.m681();
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ﹳ */
    public void mo811() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ﹶ */
    public void mo812(Drawable drawable) {
        this.f1075 = drawable;
        m1039();
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ﾞ */
    public void mo813(boolean z) {
        this.f1069.setCollapsible(z);
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    /* JADX INFO: renamed from: ﾞﾞ */
    public void mo814(int i) {
        View view;
        int i2 = this.f1070 ^ i;
        this.f1070 = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    m1037();
                }
                m1039();
            }
            if ((i2 & 3) != 0) {
                m1038();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.f1069.setTitle(this.f1077);
                    this.f1069.setSubtitle(this.f1078);
                } else {
                    this.f1069.setTitle((CharSequence) null);
                    this.f1069.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.f1072) == null) {
                return;
            }
            if ((i & 16) != 0) {
                this.f1069.addView(view);
            } else {
                this.f1069.removeView(view);
            }
        }
    }

    public C0299(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.f1083 = 0;
        this.f1084 = 0;
        this.f1069 = toolbar;
        this.f1077 = toolbar.getTitle();
        this.f1078 = toolbar.getSubtitle();
        this.f1076 = this.f1077 != null;
        this.f1075 = toolbar.getNavigationIcon();
        C0298 c0298M1016 = C0298.m1016(toolbar.getContext(), null, C2794.f7888, C2785.f7702, 0);
        this.f1085 = c0298M1016.m1023(C2794.f8113);
        if (z) {
            CharSequence charSequenceM1032 = c0298M1016.m1032(C2794.f8125);
            if (!TextUtils.isEmpty(charSequenceM1032)) {
                m1045(charSequenceM1032);
            }
            CharSequence charSequenceM10322 = c0298M1016.m1032(C2794.f8121);
            if (!TextUtils.isEmpty(charSequenceM10322)) {
                m1046(charSequenceM10322);
            }
            Drawable drawableM1023 = c0298M1016.m1023(C2794.f8117);
            if (drawableM1023 != null) {
                m1044(drawableM1023);
            }
            Drawable drawableM10232 = c0298M1016.m1023(C2794.f8115);
            if (drawableM10232 != null) {
                setIcon(drawableM10232);
            }
            if (this.f1075 == null && (drawable = this.f1085) != null) {
                mo812(drawable);
            }
            mo814(c0298M1016.m1027(C2794.f8070, 0));
            int iM1030 = c0298M1016.m1030(C2794.f8044, 0);
            if (iM1030 != 0) {
                m1047(LayoutInflater.from(this.f1069.getContext()).inflate(iM1030, (ViewGroup) this.f1069, false));
                mo814(this.f1070 | 16);
            }
            int iM1029 = c0298M1016.m1029(C2794.f8109, 0);
            if (iM1029 > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1069.getLayoutParams();
                layoutParams.height = iM1029;
                this.f1069.setLayoutParams(layoutParams);
            }
            int iM1021 = c0298M1016.m1021(C2794.f8018, -1);
            int iM10212 = c0298M1016.m1021(C2794.f7992, -1);
            if (iM1021 >= 0 || iM10212 >= 0) {
                this.f1069.m679(Math.max(iM1021, 0), Math.max(iM10212, 0));
            }
            int iM10302 = c0298M1016.m1030(C2794.f8127, 0);
            if (iM10302 != 0) {
                Toolbar toolbar2 = this.f1069;
                toolbar2.m674(toolbar2.getContext(), iM10302);
            }
            int iM10303 = c0298M1016.m1030(C2794.f8123, 0);
            if (iM10303 != 0) {
                Toolbar toolbar3 = this.f1069;
                toolbar3.m672(toolbar3.getContext(), iM10303);
            }
            int iM10304 = c0298M1016.m1030(C2794.f8119, 0);
            if (iM10304 != 0) {
                this.f1069.setPopupTheme(iM10304);
            }
        } else {
            this.f1070 = m1041();
        }
        c0298M1016.m1036();
        m1042(i);
        this.f1079 = this.f1069.getNavigationContentDescription();
        this.f1069.setNavigationOnClickListener(new ViewOnClickListenerC0300());
    }

    @Override // androidx.appcompat.widget.InterfaceC0223
    public void setIcon(Drawable drawable) {
        this.f1073 = drawable;
        m1038();
    }
}
