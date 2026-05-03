package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.AbstractC0118;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C0128;
import androidx.appcompat.view.menu.C0132;
import androidx.appcompat.view.menu.C0135;
import androidx.appcompat.view.menu.InterfaceC0137;
import androidx.appcompat.view.menu.InterfaceC0139;
import androidx.appcompat.view.menu.SubMenuC0144;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;
import p028.AbstractC2469;
import p052.C2785;
import p052.C2791;
import p105.C4046;
import p107.InterfaceC4080;
import p139.C4470;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0313 extends AbstractC0118 implements AbstractC2469.InterfaceC2470 {

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private C0315 f1114;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    int f1115;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    final C0320 f1116;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    C0317 f1117;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private Drawable f1118;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private boolean f1119;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private boolean f1120;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private boolean f1121;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private int f1122;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    C0314 f1123;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private int f1124;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    RunnableC0316 f1125;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private int f1126;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private boolean f1127;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private boolean f1128;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private boolean f1129;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private boolean f1130;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private int f1131;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private final SparseBooleanArray f1132;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    C0319 f1133;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʿ$ʻ, reason: contains not printable characters */
    private class C0314 extends C0135 {
        public C0314(Context context, SubMenuC0144 subMenuC0144, View view) {
            super(context, subMenuC0144, view, false, C2785.f7720);
            if (!((C0132) subMenuC0144.getItem()).m493()) {
                View view2 = C0313.this.f1117;
                m521(view2 == null ? (View) ((AbstractC0118) C0313.this).f434 : view2);
            }
            m525(C0313.this.f1116);
        }

        @Override // androidx.appcompat.view.menu.C0135
        /* JADX INFO: renamed from: ʿ */
        protected void mo520() {
            C0313 c0313 = C0313.this;
            c0313.f1123 = null;
            c0313.f1115 = 0;
            super.mo520();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʿ$ʼ, reason: contains not printable characters */
    private class C0315 extends ActionMenuItemView.AbstractC0117 {
        C0315() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.AbstractC0117
        /* JADX INFO: renamed from: ʻ */
        public InterfaceC4080 mo359() {
            C0314 c0314 = C0313.this.f1123;
            if (c0314 != null) {
                return c0314.m518();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʿ$ʽ, reason: contains not printable characters */
    private class RunnableC0316 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private C0319 f1136;

        public RunnableC0316(C0319 c0319) {
            this.f1136 = c0319;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((AbstractC0118) C0313.this).f428 != null) {
                ((AbstractC0118) C0313.this).f428.m443();
            }
            View view = (View) ((AbstractC0118) C0313.this).f434;
            if (view != null && view.getWindowToken() != null && this.f1136.m527()) {
                C0313.this.f1133 = this.f1136;
            }
            C0313.this.f1125 = null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʿ$ʾ, reason: contains not printable characters */
    private class C0317 extends C0349 implements ActionMenuView.InterfaceC0151 {

        /* JADX INFO: renamed from: androidx.appcompat.widget.ʿ$ʾ$ʻ, reason: contains not printable characters */
        class C0318 extends AbstractViewOnTouchListenerC0232 {

            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
            final /* synthetic */ C0313 f1139;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0318(View view, C0313 c0313) {
                super(view);
                this.f1139 = c0313;
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0232
            /* JADX INFO: renamed from: ʼ */
            public InterfaceC4080 mo357() {
                C0319 c0319 = C0313.this.f1133;
                if (c0319 == null) {
                    return null;
                }
                return c0319.m518();
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0232
            /* JADX INFO: renamed from: ʽ */
            public boolean mo358() {
                C0313.this.m1089();
                return true;
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0232
            /* JADX INFO: renamed from: ʾ */
            public boolean mo841() {
                C0313 c0313 = C0313.this;
                if (c0313.f1125 != null) {
                    return false;
                }
                c0313.m1080();
                return true;
            }
        }

        public C0317(Context context) {
            super(context, null, C2785.f7718);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            C0303.m1049(this, getContentDescription());
            setOnTouchListener(new C0318(this, C0313.this));
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            C0313.this.m1089();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i, int i2, int i3, int i4) {
            boolean frame = super.setFrame(i, i2, i3, i4);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                C4470.m10023(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0151
        /* JADX INFO: renamed from: ʻ */
        public boolean mo352() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0151
        /* JADX INFO: renamed from: ʼ */
        public boolean mo353() {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʿ$ʿ, reason: contains not printable characters */
    private class C0319 extends C0135 {
        public C0319(Context context, C0128 c0128, View view, boolean z) {
            super(context, c0128, view, z, C2785.f7720);
            m523(8388613);
            m525(C0313.this.f1116);
        }

        @Override // androidx.appcompat.view.menu.C0135
        /* JADX INFO: renamed from: ʿ */
        protected void mo520() {
            if (((AbstractC0118) C0313.this).f428 != null) {
                ((AbstractC0118) C0313.this).f428.close();
            }
            C0313.this.f1133 = null;
            super.mo520();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʿ$ˆ, reason: contains not printable characters */
    private class C0320 implements InterfaceC0137.InterfaceC0138 {
        C0320() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137.InterfaceC0138
        /* JADX INFO: renamed from: ʻ */
        public void mo275(C0128 c0128, boolean z) {
            if (c0128 instanceof SubMenuC0144) {
                c0128.mo446().m445(false);
            }
            InterfaceC0137.InterfaceC0138 interfaceC0138M380 = C0313.this.m380();
            if (interfaceC0138M380 != null) {
                interfaceC0138M380.mo275(c0128, z);
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137.InterfaceC0138
        /* JADX INFO: renamed from: ʼ */
        public boolean mo276(C0128 c0128) {
            if (c0128 == ((AbstractC0118) C0313.this).f428) {
                return false;
            }
            C0313.this.f1115 = ((SubMenuC0144) c0128).getItem().getItemId();
            InterfaceC0137.InterfaceC0138 interfaceC0138M380 = C0313.this.m380();
            if (interfaceC0138M380 != null) {
                return interfaceC0138M380.mo276(c0128);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʿ$ˈ, reason: contains not printable characters */
    @SuppressLint({"BanParcelableUsage"})
    private static class C0321 implements Parcelable {
        public static final Parcelable.Creator<C0321> CREATOR = new C0322();

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public int f1143;

        /* JADX INFO: renamed from: androidx.appcompat.widget.ʿ$ˈ$ʻ, reason: contains not printable characters */
        class C0322 implements Parcelable.Creator<C0321> {
            C0322() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0321 createFromParcel(Parcel parcel) {
                return new C0321(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0321[] newArray(int i) {
                return new C0321[i];
            }
        }

        C0321() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f1143);
        }

        C0321(Parcel parcel) {
            this.f1143 = parcel.readInt();
        }
    }

    public C0313(Context context) {
        super(context, C2791.f7853, C2791.f7852);
        this.f1132 = new SparseBooleanArray();
        this.f1116 = new C0320();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private View m1072(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f434;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof InterfaceC0139.InterfaceC0140) && ((InterfaceC0139.InterfaceC0140) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0118, androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʻ */
    public void mo368(C0128 c0128, boolean z) {
        m1091();
        super.mo368(c0128, z);
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public boolean m1080() {
        Object obj;
        RunnableC0316 runnableC0316 = this.f1125;
        if (runnableC0316 != null && (obj = this.f434) != null) {
            ((View) obj).removeCallbacks(runnableC0316);
            this.f1125 = null;
            return true;
        }
        C0319 c0319 = this.f1133;
        if (c0319 == null) {
            return false;
        }
        c0319.m517();
        return true;
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public Drawable m1081() {
        C0317 c0317 = this.f1117;
        if (c0317 != null) {
            return c0317.getDrawable();
        }
        if (this.f1119) {
            return this.f1118;
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʾ */
    public boolean mo393() {
        ArrayList<C0132> arrayListM444;
        int size;
        int i;
        int iM569;
        int i2;
        C0313 c0313 = this;
        C0128 c0128 = c0313.f428;
        View view = null;
        int i3 = 0;
        if (c0128 != null) {
            arrayListM444 = c0128.m444();
            size = arrayListM444.size();
        } else {
            arrayListM444 = null;
            size = 0;
        }
        int i4 = c0313.f1126;
        int i5 = c0313.f1124;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c0313.f434;
        boolean z = false;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            C0132 c0132 = arrayListM444.get(i8);
            if (c0132.m496()) {
                i6++;
            } else if (c0132.m495()) {
                i7++;
            } else {
                z = true;
            }
            if (c0313.f1130 && c0132.isActionViewExpanded()) {
                i4 = 0;
            }
        }
        if (c0313.f1120 && (z || i7 + i6 > i4)) {
            i4--;
        }
        int i9 = i4 - i6;
        SparseBooleanArray sparseBooleanArray = c0313.f1132;
        sparseBooleanArray.clear();
        if (c0313.f1128) {
            int i10 = c0313.f1131;
            iM569 = i5 / i10;
            i = i10 + ((i5 % i10) / iM569);
        } else {
            i = 0;
            iM569 = 0;
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < size) {
            C0132 c01322 = arrayListM444.get(i11);
            if (c01322.m496()) {
                View viewMo381 = c0313.mo381(c01322, view, viewGroup);
                if (c0313.f1128) {
                    iM569 -= ActionMenuView.m569(viewMo381, i, iM569, iMakeMeasureSpec, i3);
                } else {
                    viewMo381.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewMo381.getMeasuredWidth();
                i5 -= measuredWidth;
                if (i12 == 0) {
                    i12 = measuredWidth;
                }
                int groupId = c01322.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                c01322.m504(true);
                i2 = size;
            } else if (c01322.m495()) {
                int groupId2 = c01322.getGroupId();
                boolean z2 = sparseBooleanArray.get(groupId2);
                boolean z3 = (i9 > 0 || z2) && i5 > 0 && (!c0313.f1128 || iM569 > 0);
                boolean z4 = z3;
                i2 = size;
                if (z3) {
                    View viewMo3812 = c0313.mo381(c01322, null, viewGroup);
                    if (c0313.f1128) {
                        int iM5692 = ActionMenuView.m569(viewMo3812, i, iM569, iMakeMeasureSpec, 0);
                        iM569 -= iM5692;
                        if (iM5692 == 0) {
                            z4 = false;
                        }
                    } else {
                        viewMo3812.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z5 = z4;
                    int measuredWidth2 = viewMo3812.getMeasuredWidth();
                    i5 -= measuredWidth2;
                    if (i12 == 0) {
                        i12 = measuredWidth2;
                    }
                    z3 = z5 & (!c0313.f1128 ? i5 + i12 <= 0 : i5 < 0);
                }
                if (z3 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z2) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i13 = 0; i13 < i11; i13++) {
                        C0132 c01323 = arrayListM444.get(i13);
                        if (c01323.getGroupId() == groupId2) {
                            if (c01323.m493()) {
                                i9++;
                            }
                            c01323.m504(false);
                        }
                    }
                }
                if (z3) {
                    i9--;
                }
                c01322.m504(z3);
            } else {
                i2 = size;
                c01322.m504(false);
                i11++;
                view = null;
                c0313 = this;
                size = i2;
                i3 = 0;
            }
            i11++;
            view = null;
            c0313 = this;
            size = i2;
            i3 = 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public boolean m1082() {
        return this.f1125 != null || m1090();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʿ */
    public Parcelable mo394() {
        C0321 c0321 = new C0321();
        c0321.f1143 = this.f1115;
        return c0321;
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public boolean m1083() {
        C0314 c0314 = this.f1123;
        if (c0314 == null) {
            return false;
        }
        c0314.m517();
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0118, androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˆ */
    public void mo371(Context context, C0128 c0128) {
        super.mo371(context, c0128);
        Resources resources = context.getResources();
        C4046 c4046M8872 = C4046.m8872(context);
        if (!this.f1121) {
            this.f1120 = c4046M8872.m8879();
        }
        if (!this.f1129) {
            this.f1122 = c4046M8872.m8874();
        }
        if (!this.f1127) {
            this.f1126 = c4046M8872.m8875();
        }
        int measuredWidth = this.f1122;
        if (this.f1120) {
            if (this.f1117 == null) {
                C0317 c0317 = new C0317(this.f426);
                this.f1117 = c0317;
                if (this.f1119) {
                    c0317.setImageDrawable(this.f1118);
                    this.f1118 = null;
                    this.f1119 = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f1117.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f1117.getMeasuredWidth();
        } else {
            this.f1117 = null;
        }
        this.f1124 = measuredWidth;
        this.f1131 = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public void m1084(Configuration configuration) {
        if (!this.f1127) {
            this.f1126 = C4046.m8872(this.f427).m8875();
        }
        C0128 c0128 = this.f428;
        if (c0128 != null) {
            c0128.mo452(true);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0118
    /* JADX INFO: renamed from: ˈ */
    public void mo372(C0132 c0132, InterfaceC0139.InterfaceC0140 interfaceC0140) {
        interfaceC0140.mo355(c0132, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) interfaceC0140;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f434);
        if (this.f1114 == null) {
            this.f1114 = new C0315();
        }
        actionMenuItemView.setPopupCallback(this.f1114);
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public void m1085(ActionMenuView actionMenuView) {
        this.f434 = actionMenuView;
        actionMenuView.mo361(this.f428);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˉ */
    public void mo396(Parcelable parcelable) {
        int i;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof C0321) && (i = ((C0321) parcelable).f1143) > 0 && (menuItemFindItem = this.f428.findItem(i)) != null) {
            mo377((SubMenuC0144) menuItemFindItem.getSubMenu());
        }
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public void m1086(boolean z) {
        this.f1130 = z;
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    public void m1087(boolean z) {
        this.f1120 = z;
        this.f1121 = true;
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public void m1088(Drawable drawable) {
        C0317 c0317 = this.f1117;
        if (c0317 != null) {
            c0317.setImageDrawable(drawable);
        } else {
            this.f1119 = true;
            this.f1118 = drawable;
        }
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    public boolean m1089() {
        C0128 c0128;
        if (!this.f1120 || m1090() || (c0128 = this.f428) == null || this.f434 == null || this.f1125 != null || c0128.m465().isEmpty()) {
            return false;
        }
        RunnableC0316 runnableC0316 = new RunnableC0316(new C0319(this.f427, this.f428, this.f1117, true));
        this.f1125 = runnableC0316;
        ((View) this.f434).post(runnableC0316);
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0118, androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˑ */
    public boolean mo377(SubMenuC0144 subMenuC0144) {
        boolean z = false;
        if (!subMenuC0144.hasVisibleItems()) {
            return false;
        }
        SubMenuC0144 subMenuC01442 = subMenuC0144;
        while (subMenuC01442.m530() != this.f428) {
            subMenuC01442 = (SubMenuC0144) subMenuC01442.m530();
        }
        View viewM1072 = m1072(subMenuC01442.getItem());
        if (viewM1072 == null) {
            return false;
        }
        this.f1115 = subMenuC0144.getItem().getItemId();
        int size = subMenuC0144.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            MenuItem item = subMenuC0144.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
            i++;
        }
        C0314 c0314 = new C0314(this.f427, subMenuC0144, viewM1072);
        this.f1123 = c0314;
        c0314.m522(z);
        this.f1123.m526();
        super.mo377(subMenuC0144);
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0118, androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: י */
    public void mo378(boolean z) {
        super.mo378(z);
        ((View) this.f434).requestLayout();
        C0128 c0128 = this.f428;
        boolean z2 = false;
        if (c0128 != null) {
            ArrayList<C0132> arrayListM470 = c0128.m470();
            int size = arrayListM470.size();
            for (int i = 0; i < size; i++) {
                AbstractC2469 abstractC2469Mo485 = arrayListM470.get(i).mo485();
                if (abstractC2469Mo485 != null) {
                    abstractC2469Mo485.m6561(this);
                }
            }
        }
        C0128 c01282 = this.f428;
        ArrayList<C0132> arrayListM465 = c01282 != null ? c01282.m465() : null;
        if (this.f1120 && arrayListM465 != null) {
            int size2 = arrayListM465.size();
            if (size2 == 1) {
                z2 = !arrayListM465.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z2 = true;
            }
        }
        if (z2) {
            if (this.f1117 == null) {
                this.f1117 = new C0317(this.f426);
            }
            ViewGroup viewGroup = (ViewGroup) this.f1117.getParent();
            if (viewGroup != this.f434) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f1117);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f434;
                actionMenuView.addView(this.f1117, actionMenuView.m574());
            }
        } else {
            C0317 c0317 = this.f1117;
            if (c0317 != null) {
                Object parent = c0317.getParent();
                Object obj = this.f434;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f1117);
                }
            }
        }
        ((ActionMenuView) this.f434).setOverflowReserved(this.f1120);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0118
    /* JADX INFO: renamed from: ـ */
    public boolean mo379(ViewGroup viewGroup, int i) {
        if (viewGroup.getChildAt(i) == this.f1117) {
            return false;
        }
        return super.mo379(viewGroup, i);
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public boolean m1090() {
        C0319 c0319 = this.f1133;
        return c0319 != null && c0319.m519();
    }

    @Override // androidx.appcompat.view.menu.AbstractC0118
    /* JADX INFO: renamed from: ᐧ */
    public View mo381(C0132 c0132, View view, ViewGroup viewGroup) {
        View actionView = c0132.getActionView();
        if (actionView == null || c0132.m491()) {
            actionView = super.mo381(c0132, view, viewGroup);
        }
        actionView.setVisibility(c0132.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0118
    /* JADX INFO: renamed from: ᴵ */
    public InterfaceC0139 mo382(ViewGroup viewGroup) {
        InterfaceC0139 interfaceC0139 = this.f434;
        InterfaceC0139 interfaceC0139Mo382 = super.mo382(viewGroup);
        if (interfaceC0139 != interfaceC0139Mo382) {
            ((ActionMenuView) interfaceC0139Mo382).setPresenter(this);
        }
        return interfaceC0139Mo382;
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public boolean m1091() {
        return m1080() | m1083();
    }

    @Override // androidx.appcompat.view.menu.AbstractC0118
    /* JADX INFO: renamed from: ᵔ */
    public boolean mo384(int i, C0132 c0132) {
        return c0132.m493();
    }
}
