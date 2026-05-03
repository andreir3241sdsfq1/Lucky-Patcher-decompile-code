package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.C0860;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;
import net.lingala.zip4j.util.InternalZipConstants;
import p028.C2377;
import p028.C2447;
import p053.C2798;
import p053.C2800;
import p053.C2801;
import p053.C2802;
import p053.C2803;
import p055.C2821;
import p102.C3968;

/* JADX INFO: renamed from: com.google.android.material.datepicker.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1059<S> extends AbstractC1088<S> {

    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    static final Object f3718 = "MONTHS_VIEW_GROUP_TAG";

    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    static final Object f3719 = "NAVIGATION_PREV_TAG";

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    static final Object f3720 = "NAVIGATION_NEXT_TAG";

    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    static final Object f3721 = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    private int f3722;

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    private InterfaceC1053<S> f3723;

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    private C1047 f3724;

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    private C1081 f3725;

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    private EnumC1070 f3726;

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    private C1052 f3727;

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    private RecyclerView f3728;

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    private RecyclerView f3729;

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    private View f3730;

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    private View f3731;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ˊ$ʻ, reason: contains not printable characters */
    class RunnableC1060 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f3732;

        RunnableC1060(int i) {
            this.f3732 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1059.this.f3729.m2711(this.f3732);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ˊ$ʼ, reason: contains not printable characters */
    class C1061 extends C2447 {
        C1061() {
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˈ */
        public void mo1609(View view, C3968 c3968) {
            super.mo1609(view, c3968);
            c3968.m8736(null);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ˊ$ʽ, reason: contains not printable characters */
    class C1062 extends C1089 {

        /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
        final /* synthetic */ int f3735;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1062(Context context, int i, boolean z, int i2) {
            super(context, i, z);
            this.f3735 = i2;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        /* JADX INFO: renamed from: ʾⁱ */
        protected void mo2580(RecyclerView.C0803 c0803, int[] iArr) {
            if (this.f3735 == 0) {
                iArr[0] = C1059.this.f3729.getWidth();
                iArr[1] = C1059.this.f3729.getWidth();
            } else {
                iArr[0] = C1059.this.f3729.getHeight();
                iArr[1] = C1059.this.f3729.getHeight();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ˊ$ʾ, reason: contains not printable characters */
    class C1063 implements InterfaceC1071 {
        C1063() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.datepicker.C1059.InterfaceC1071
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo4185(long j) {
            if (C1059.this.f3724.m4131().isValid(j)) {
                C1059.this.f3723.m4150(j);
                Iterator<AbstractC1087<S>> it = C1059.this.f3803.iterator();
                while (it.hasNext()) {
                    it.next().mo4208(C1059.this.f3723.m4145());
                }
                C1059.this.f3729.getAdapter().m2823();
                if (C1059.this.f3728 != null) {
                    C1059.this.f3728.getAdapter().m2823();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ˊ$ʿ, reason: contains not printable characters */
    class C1064 extends RecyclerView.AbstractC0795 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final Calendar f3738 = C1095.m4261();

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final Calendar f3739 = C1095.m4261();

        C1064() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0795
        /* JADX INFO: renamed from: ˈ */
        public void mo2869(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0803 c0803) {
            if ((recyclerView.getAdapter() instanceof C1096) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                C1096 c1096 = (C1096) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (C2821<Long, Long> c2821 : C1059.this.f3723.m4148()) {
                    Long l = c2821.f8749;
                    if (l != null && c2821.f8750 != null) {
                        this.f3738.setTimeInMillis(l.longValue());
                        this.f3739.setTimeInMillis(c2821.f8750.longValue());
                        int iM4266 = c1096.m4266(this.f3738.get(1));
                        int iM42662 = c1096.m4266(this.f3739.get(1));
                        View viewMo2571 = gridLayoutManager.mo2571(iM4266);
                        View viewMo25712 = gridLayoutManager.mo2571(iM42662);
                        int iM2523 = iM4266 / gridLayoutManager.m2523();
                        int iM25232 = iM42662 / gridLayoutManager.m2523();
                        int i = iM2523;
                        while (i <= iM25232) {
                            if (gridLayoutManager.mo2571(gridLayoutManager.m2523() * i) != null) {
                                canvas.drawRect(i == iM2523 ? viewMo2571.getLeft() + (viewMo2571.getWidth() / 2) : 0, r9.getTop() + C1059.this.f3727.f3708.m4143(), i == iM25232 ? viewMo25712.getLeft() + (viewMo25712.getWidth() / 2) : recyclerView.getWidth(), r9.getBottom() - C1059.this.f3727.f3708.m4142(), C1059.this.f3727.f3712);
                            }
                            i++;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ˊ$ˆ, reason: contains not printable characters */
    class C1065 extends C2447 {
        C1065() {
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˈ */
        public void mo1609(View view, C3968 c3968) {
            super.mo1609(view, c3968);
            c3968.m8744(C1059.this.f3731.getVisibility() == 0 ? C1059.this.m1904(C2803.f8315) : C1059.this.m1904(C2803.f8313));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ˊ$ˈ, reason: contains not printable characters */
    class C1066 extends RecyclerView.AbstractC0807 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C1084 f3742;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ MaterialButton f3743;

        C1066(C1084 c1084, MaterialButton materialButton) {
            this.f3742 = c1084;
            this.f3743 = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0807
        /* JADX INFO: renamed from: ʻ */
        public void mo2997(RecyclerView recyclerView, int i) {
            if (i == 0) {
                CharSequence text = this.f3743.getText();
                if (Build.VERSION.SDK_INT >= 16) {
                    recyclerView.announceForAccessibility(text);
                } else {
                    recyclerView.sendAccessibilityEvent(InternalZipConstants.UFT8_NAMES_FLAG);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0807
        /* JADX INFO: renamed from: ʼ */
        public void mo2998(RecyclerView recyclerView, int i, int i2) {
            int iM2587 = i < 0 ? C1059.this.m4181().m2587() : C1059.this.m4181().m2588();
            C1059.this.f3725 = this.f3742.m4239(iM2587);
            this.f3743.setText(this.f3742.m4240(iM2587));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ˊ$ˉ, reason: contains not printable characters */
    class ViewOnClickListenerC1067 implements View.OnClickListener {
        ViewOnClickListenerC1067() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C1059.this.m4184();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ˊ$ˊ, reason: contains not printable characters */
    class ViewOnClickListenerC1068 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C1084 f3746;

        ViewOnClickListenerC1068(C1084 c1084) {
            this.f3746 = c1084;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iM2587 = C1059.this.m4181().m2587() + 1;
            if (iM2587 < C1059.this.f3729.getAdapter().mo2818()) {
                C1059.this.m4182(this.f3746.m4239(iM2587));
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ˊ$ˋ, reason: contains not printable characters */
    class ViewOnClickListenerC1069 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C1084 f3748;

        ViewOnClickListenerC1069(C1084 c1084) {
            this.f3748 = c1084;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iM2588 = C1059.this.m4181().m2588() - 1;
            if (iM2588 >= 0) {
                C1059.this.m4182(this.f3748.m4239(iM2588));
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ˊ$ˎ, reason: contains not printable characters */
    enum EnumC1070 {
        DAY,
        YEAR
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ˊ$ˏ, reason: contains not printable characters */
    interface InterfaceC1071 {
        /* JADX INFO: renamed from: ʻ */
        void mo4185(long j);
    }

    /* JADX INFO: renamed from: ʿʻ, reason: contains not printable characters */
    private void m4171(View view, C1084 c1084) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(C2800.f8262);
        materialButton.setTag(f3721);
        C2377.m6315(materialButton, new C1065());
        MaterialButton materialButton2 = (MaterialButton) view.findViewById(C2800.f8265);
        materialButton2.setTag(f3719);
        MaterialButton materialButton3 = (MaterialButton) view.findViewById(C2800.f8264);
        materialButton3.setTag(f3720);
        this.f3730 = view.findViewById(C2800.f8274);
        this.f3731 = view.findViewById(C2800.f8269);
        m4183(EnumC1070.DAY);
        materialButton.setText(this.f3725.m4218(view.getContext()));
        this.f3729.m2727(new C1066(c1084, materialButton));
        materialButton.setOnClickListener(new ViewOnClickListenerC1067());
        materialButton3.setOnClickListener(new ViewOnClickListenerC1068(c1084));
        materialButton2.setOnClickListener(new ViewOnClickListenerC1069(c1084));
    }

    /* JADX INFO: renamed from: ʿʼ, reason: contains not printable characters */
    private RecyclerView.AbstractC0795 m4172() {
        return new C1064();
    }

    /* JADX INFO: renamed from: ʿˉ, reason: contains not printable characters */
    static int m4173(Context context) {
        return context.getResources().getDimensionPixelSize(C2798.f8184);
    }

    /* JADX INFO: renamed from: ʿˋ, reason: contains not printable characters */
    public static <T> C1059<T> m4174(InterfaceC1053<T> interfaceC1053, int i, C1047 c1047) {
        C1059<T> c1059 = new C1059<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable("GRID_SELECTOR_KEY", interfaceC1053);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c1047);
        bundle.putParcelable("CURRENT_MONTH_KEY", c1047.m4134());
        c1059.m1876(bundle);
        return c1059;
    }

    /* JADX INFO: renamed from: ʿˎ, reason: contains not printable characters */
    private void m4175(int i) {
        this.f3729.post(new RunnableC1060(i));
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻˏ */
    public void mo1812(Bundle bundle) {
        super.mo1812(bundle);
        if (bundle == null) {
            bundle = m1905();
        }
        this.f3722 = bundle.getInt("THEME_RES_ID_KEY");
        this.f3723 = (InterfaceC1053) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f3724 = (C1047) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f3725 = (C1081) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻٴ */
    public View mo1816(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        int i2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(mo1909(), this.f3722);
        this.f3727 = new C1052(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        C1081 c1081M4135 = this.f3724.m4135();
        if (C1073.m4200(contextThemeWrapper)) {
            i = C2802.f8297;
            i2 = 1;
        } else {
            i = C2802.f8295;
            i2 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i, viewGroup, false);
        GridView gridView = (GridView) viewInflate.findViewById(C2800.f8270);
        C2377.m6315(gridView, new C1061());
        gridView.setAdapter((ListAdapter) new C1058());
        gridView.setNumColumns(c1081M4135.f3784);
        gridView.setEnabled(false);
        this.f3729 = (RecyclerView) viewInflate.findViewById(C2800.f8273);
        this.f3729.setLayoutManager(new C1062(mo1909(), i2, false, i2));
        this.f3729.setTag(f3718);
        C1084 c1084 = new C1084(contextThemeWrapper, this.f3723, this.f3724, new C1063());
        this.f3729.setAdapter(c1084);
        int integer = contextThemeWrapper.getResources().getInteger(C2801.f8278);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C2800.f8274);
        this.f3728 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f3728.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f3728.setAdapter(new C1096(this));
            this.f3728.m2721(m4172());
        }
        if (viewInflate.findViewById(C2800.f8262) != null) {
            m4171(viewInflate, c1084);
        }
        if (!C1073.m4200(contextThemeWrapper)) {
            new C0860().m3366(this.f3729);
        }
        this.f3729.m2704(c1084.m4241(this.f3725));
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʼˋ */
    public void mo1836(Bundle bundle) {
        super.mo1836(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f3722);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f3723);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f3724);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f3725);
    }

    @Override // com.google.android.material.datepicker.AbstractC1088
    /* JADX INFO: renamed from: ʾᐧ, reason: contains not printable characters */
    public boolean mo4176(AbstractC1087<S> abstractC1087) {
        return super.mo4176(abstractC1087);
    }

    /* JADX INFO: renamed from: ʿʽ, reason: contains not printable characters */
    C1047 m4177() {
        return this.f3724;
    }

    /* JADX INFO: renamed from: ʿʾ, reason: contains not printable characters */
    C1052 m4178() {
        return this.f3727;
    }

    /* JADX INFO: renamed from: ʿˆ, reason: contains not printable characters */
    C1081 m4179() {
        return this.f3725;
    }

    /* JADX INFO: renamed from: ʿˈ, reason: contains not printable characters */
    public InterfaceC1053<S> m4180() {
        return this.f3723;
    }

    /* JADX INFO: renamed from: ʿˊ, reason: contains not printable characters */
    LinearLayoutManager m4181() {
        return (LinearLayoutManager) this.f3729.getLayoutManager();
    }

    /* JADX INFO: renamed from: ʿˏ, reason: contains not printable characters */
    void m4182(C1081 c1081) {
        C1084 c1084 = (C1084) this.f3729.getAdapter();
        int iM4241 = c1084.m4241(c1081);
        int iM42412 = iM4241 - c1084.m4241(this.f3725);
        boolean z = Math.abs(iM42412) > 3;
        boolean z2 = iM42412 > 0;
        this.f3725 = c1081;
        if (z && z2) {
            this.f3729.m2704(iM4241 - 3);
            m4175(iM4241);
        } else if (!z) {
            m4175(iM4241);
        } else {
            this.f3729.m2704(iM4241 + 3);
            m4175(iM4241);
        }
    }

    /* JADX INFO: renamed from: ʿˑ, reason: contains not printable characters */
    void m4183(EnumC1070 enumC1070) {
        this.f3726 = enumC1070;
        if (enumC1070 == EnumC1070.YEAR) {
            this.f3728.getLayoutManager().mo2577(((C1096) this.f3728.getAdapter()).m4266(this.f3725.f3783));
            this.f3730.setVisibility(0);
            this.f3731.setVisibility(8);
        } else if (enumC1070 == EnumC1070.DAY) {
            this.f3730.setVisibility(8);
            this.f3731.setVisibility(0);
            m4182(this.f3725);
        }
    }

    /* JADX INFO: renamed from: ʿי, reason: contains not printable characters */
    void m4184() {
        EnumC1070 enumC1070 = this.f3726;
        EnumC1070 enumC10702 = EnumC1070.YEAR;
        if (enumC1070 == enumC10702) {
            m4183(EnumC1070.DAY);
        } else if (enumC1070 == EnumC1070.DAY) {
            m4183(enumC10702);
        }
    }
}
