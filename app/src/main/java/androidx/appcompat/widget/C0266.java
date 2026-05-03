package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.app.DialogInterfaceC0058;
import p028.C2377;
import p028.InterfaceC2475;
import p052.C2785;
import p078.C2966;
import p107.InterfaceC4080;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʽʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0266 extends Spinner implements InterfaceC2475 {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static final int[] f970 = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C0326 f971;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Context f972;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private AbstractViewOnTouchListenerC0232 f973;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private SpinnerAdapter f974;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final boolean f975;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private InterfaceC0277 f976;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    int f977;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final Rect f978;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽʽ$ʻ, reason: contains not printable characters */
    class C0267 extends AbstractViewOnTouchListenerC0232 {

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        final /* synthetic */ C0271 f979;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0267(View view, C0271 c0271) {
            super(view);
            this.f979 = c0271;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0232
        /* JADX INFO: renamed from: ʼ */
        public InterfaceC4080 mo357() {
            return this.f979;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0232
        @SuppressLint({"SyntheticAccessor"})
        /* JADX INFO: renamed from: ʽ */
        public boolean mo358() {
            if (C0266.this.getInternalPopup().mo943()) {
                return true;
            }
            C0266.this.m942();
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽʽ$ʼ, reason: contains not printable characters */
    class ViewTreeObserverOnGlobalLayoutListenerC0268 implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserverOnGlobalLayoutListenerC0268() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!C0266.this.getInternalPopup().mo943()) {
                C0266.this.m942();
            }
            ViewTreeObserver viewTreeObserver = C0266.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                if (Build.VERSION.SDK_INT >= 16) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                } else {
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽʽ$ʽ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC0269 implements InterfaceC0277, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        DialogInterfaceC0058 f982;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private ListAdapter f983;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private CharSequence f984;

        DialogInterfaceOnClickListenerC0269() {
        }

        @Override // androidx.appcompat.widget.C0266.InterfaceC0277
        public void dismiss() {
            DialogInterfaceC0058 dialogInterfaceC0058 = this.f982;
            if (dialogInterfaceC0058 != null) {
                dialogInterfaceC0058.dismiss();
                this.f982 = null;
            }
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C0266.this.setSelection(i);
            if (C0266.this.getOnItemClickListener() != null) {
                C0266.this.performItemClick(null, i, this.f983.getItemId(i));
            }
            dismiss();
        }

        @Override // androidx.appcompat.widget.C0266.InterfaceC0277
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public boolean mo943() {
            DialogInterfaceC0058 dialogInterfaceC0058 = this.f982;
            if (dialogInterfaceC0058 != null) {
                return dialogInterfaceC0058.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.C0266.InterfaceC0277
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void mo944(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.C0266.InterfaceC0277
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public void mo945(int i) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.C0266.InterfaceC0277
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public int mo946() {
            return 0;
        }

        @Override // androidx.appcompat.widget.C0266.InterfaceC0277
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public void mo947(int i, int i2) {
            if (this.f983 == null) {
                return;
            }
            DialogInterfaceC0058.C0059 c0059 = new DialogInterfaceC0058.C0059(C0266.this.getPopupContext());
            CharSequence charSequence = this.f984;
            if (charSequence != null) {
                c0059.m178(charSequence);
            }
            DialogInterfaceC0058 dialogInterfaceC0058M171 = c0059.m177(this.f983, C0266.this.getSelectedItemPosition(), this).m171();
            this.f982 = dialogInterfaceC0058M171;
            ListView listViewM170 = dialogInterfaceC0058M171.m170();
            if (Build.VERSION.SDK_INT >= 17) {
                listViewM170.setTextDirection(i);
                listViewM170.setTextAlignment(i2);
            }
            this.f982.show();
        }

        @Override // androidx.appcompat.widget.C0266.InterfaceC0277
        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public int mo948() {
            return 0;
        }

        @Override // androidx.appcompat.widget.C0266.InterfaceC0277
        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public Drawable mo949() {
            return null;
        }

        @Override // androidx.appcompat.widget.C0266.InterfaceC0277
        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public CharSequence mo950() {
            return this.f984;
        }

        @Override // androidx.appcompat.widget.C0266.InterfaceC0277
        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public void mo951(CharSequence charSequence) {
            this.f984 = charSequence;
        }

        @Override // androidx.appcompat.widget.C0266.InterfaceC0277
        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        public void mo952(int i) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.C0266.InterfaceC0277
        /* JADX INFO: renamed from: ـ */
        public void mo885(ListAdapter listAdapter) {
            this.f983 = listAdapter;
        }

        @Override // androidx.appcompat.widget.C0266.InterfaceC0277
        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        public void mo953(int i) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽʽ$ʾ, reason: contains not printable characters */
    private static class C0270 implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private SpinnerAdapter f986;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private ListAdapter f987;

        public C0270(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f986 = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f987 = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (Build.VERSION.SDK_INT >= 23 && C0344.m1142(spinnerAdapter)) {
                    ThemedSpinnerAdapter themedSpinnerAdapterM1095 = C0325.m1095(spinnerAdapter);
                    if (themedSpinnerAdapterM1095.getDropDownViewTheme() != theme) {
                        themedSpinnerAdapterM1095.setDropDownViewTheme(theme);
                        return;
                    }
                    return;
                }
                if (spinnerAdapter instanceof InterfaceC0294) {
                    InterfaceC0294 interfaceC0294 = (InterfaceC0294) spinnerAdapter;
                    if (interfaceC0294.getDropDownViewTheme() == null) {
                        interfaceC0294.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f987;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f986;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f986;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            SpinnerAdapter spinnerAdapter = this.f986;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            SpinnerAdapter spinnerAdapter = this.f986;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            return getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f986;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i) {
            ListAdapter listAdapter = this.f987;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f986;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f986;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽʽ$ʿ, reason: contains not printable characters */
    class C0271 extends C0240 implements InterfaceC0277 {

        /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
        private CharSequence f988;

        /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
        private final Rect f989;

        /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
        ListAdapter f990;

        /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
        private int f992;

        /* JADX INFO: renamed from: androidx.appcompat.widget.ʽʽ$ʿ$ʻ, reason: contains not printable characters */
        class C0272 implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ C0266 f993;

            C0272(C0266 c0266) {
                this.f993 = c0266;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                C0266.this.setSelection(i);
                if (C0266.this.getOnItemClickListener() != null) {
                    C0271 c0271 = C0271.this;
                    C0266.this.performItemClick(view, i, c0271.f990.getItemId(i));
                }
                C0271.this.dismiss();
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.widget.ʽʽ$ʿ$ʼ, reason: contains not printable characters */
        class ViewTreeObserverOnGlobalLayoutListenerC0273 implements ViewTreeObserver.OnGlobalLayoutListener {
            ViewTreeObserverOnGlobalLayoutListenerC0273() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                C0271 c0271 = C0271.this;
                if (!c0271.m957(C0266.this)) {
                    C0271.this.dismiss();
                } else {
                    C0271.this.m955();
                    C0271.super.mo395();
                }
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.widget.ʽʽ$ʿ$ʽ, reason: contains not printable characters */
        class C0274 implements PopupWindow.OnDismissListener {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f996;

            C0274(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f996 = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = C0266.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f996);
                }
            }
        }

        public C0271(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.f989 = new Rect();
            m870(C0266.this);
            m878(true);
            m882(0);
            m881(new C0272(C0266.this));
        }

        @Override // androidx.appcompat.widget.C0266.InterfaceC0277
        /* JADX INFO: renamed from: ˆ */
        public void mo947(int i, int i2) {
            ViewTreeObserver viewTreeObserver;
            boolean zMo392 = mo392();
            m955();
            m875(2);
            super.mo395();
            ListView listViewMo397 = mo397();
            listViewMo397.setChoiceMode(1);
            if (Build.VERSION.SDK_INT >= 17) {
                listViewMo397.setTextDirection(i);
                listViewMo397.setTextAlignment(i2);
            }
            m883(C0266.this.getSelectedItemPosition());
            if (zMo392 || (viewTreeObserver = C0266.this.getViewTreeObserver()) == null) {
                return;
            }
            ViewTreeObserverOnGlobalLayoutListenerC0273 viewTreeObserverOnGlobalLayoutListenerC0273 = new ViewTreeObserverOnGlobalLayoutListenerC0273();
            viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC0273);
            m876(new C0274(viewTreeObserverOnGlobalLayoutListenerC0273));
        }

        @Override // androidx.appcompat.widget.C0266.InterfaceC0277
        /* JADX INFO: renamed from: ˎ */
        public CharSequence mo950() {
            return this.f988;
        }

        @Override // androidx.appcompat.widget.C0266.InterfaceC0277
        /* JADX INFO: renamed from: ˑ */
        public void mo951(CharSequence charSequence) {
            this.f988 = charSequence;
        }

        @Override // androidx.appcompat.widget.C0240, androidx.appcompat.widget.C0266.InterfaceC0277
        /* JADX INFO: renamed from: ـ */
        public void mo885(ListAdapter listAdapter) {
            super.mo885(listAdapter);
            this.f990 = listAdapter;
        }

        @Override // androidx.appcompat.widget.C0266.InterfaceC0277
        /* JADX INFO: renamed from: ٴ */
        public void mo953(int i) {
            this.f992 = i;
        }

        /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
        void m955() {
            int i;
            Drawable drawableM880 = m880();
            if (drawableM880 != null) {
                drawableM880.getPadding(C0266.this.f978);
                i = C0310.m1068(C0266.this) ? C0266.this.f978.right : -C0266.this.f978.left;
            } else {
                Rect rect = C0266.this.f978;
                rect.right = 0;
                rect.left = 0;
                i = 0;
            }
            int paddingLeft = C0266.this.getPaddingLeft();
            int paddingRight = C0266.this.getPaddingRight();
            int width = C0266.this.getWidth();
            C0266 c0266 = C0266.this;
            int i2 = c0266.f977;
            if (i2 == -2) {
                int iM941 = c0266.m941((SpinnerAdapter) this.f990, m880());
                int i3 = C0266.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = C0266.this.f978;
                int i4 = (i3 - rect2.left) - rect2.right;
                if (iM941 > i4) {
                    iM941 = i4;
                }
                m874(Math.max(iM941, (width - paddingLeft) - paddingRight));
            } else if (i2 == -1) {
                m874((width - paddingLeft) - paddingRight);
            } else {
                m874(i2);
            }
            m871(C0310.m1068(C0266.this) ? i + (((width - paddingRight) - m897()) - m956()) : i + paddingLeft + m956());
        }

        /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
        public int m956() {
            return this.f992;
        }

        /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
        boolean m957(View view) {
            return C2377.m6373(view) && view.getGlobalVisibleRect(this.f989);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽʽ$ˆ, reason: contains not printable characters */
    static class C0275 extends View.BaseSavedState {
        public static final Parcelable.Creator<C0275> CREATOR = new C0276();

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean f998;

        /* JADX INFO: renamed from: androidx.appcompat.widget.ʽʽ$ˆ$ʻ, reason: contains not printable characters */
        class C0276 implements Parcelable.Creator<C0275> {
            C0276() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0275 createFromParcel(Parcel parcel) {
                return new C0275(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0275[] newArray(int i) {
                return new C0275[i];
            }
        }

        C0275(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.f998 ? (byte) 1 : (byte) 0);
        }

        C0275(Parcel parcel) {
            super(parcel);
            this.f998 = parcel.readByte() != 0;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʽʽ$ˈ, reason: contains not printable characters */
    interface InterfaceC0277 {
        void dismiss();

        /* JADX INFO: renamed from: ʼ */
        boolean mo943();

        /* JADX INFO: renamed from: ʽ */
        void mo944(Drawable drawable);

        /* JADX INFO: renamed from: ʾ */
        void mo945(int i);

        /* JADX INFO: renamed from: ʿ */
        int mo946();

        /* JADX INFO: renamed from: ˆ */
        void mo947(int i, int i2);

        /* JADX INFO: renamed from: ˉ */
        int mo948();

        /* JADX INFO: renamed from: ˋ */
        Drawable mo949();

        /* JADX INFO: renamed from: ˎ */
        CharSequence mo950();

        /* JADX INFO: renamed from: ˑ */
        void mo951(CharSequence charSequence);

        /* JADX INFO: renamed from: י */
        void mo952(int i);

        /* JADX INFO: renamed from: ـ */
        void mo885(ListAdapter listAdapter);

        /* JADX INFO: renamed from: ٴ */
        void mo953(int i);
    }

    public C0266(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2785.f7715);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0326 c0326 = this.f971;
        if (c0326 != null) {
            c0326.m1098();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        InterfaceC0277 interfaceC0277 = this.f976;
        if (interfaceC0277 != null) {
            return interfaceC0277.mo946();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownHorizontalOffset();
        }
        return 0;
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        InterfaceC0277 interfaceC0277 = this.f976;
        if (interfaceC0277 != null) {
            return interfaceC0277.mo948();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownVerticalOffset();
        }
        return 0;
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        if (this.f976 != null) {
            return this.f977;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownWidth();
        }
        return 0;
    }

    final InterfaceC0277 getInternalPopup() {
        return this.f976;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        InterfaceC0277 interfaceC0277 = this.f976;
        if (interfaceC0277 != null) {
            return interfaceC0277.mo949();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getPopupBackground();
        }
        return null;
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f972;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        InterfaceC0277 interfaceC0277 = this.f976;
        return interfaceC0277 != null ? interfaceC0277.mo950() : super.getPrompt();
    }

    @Override // p028.InterfaceC2475
    public ColorStateList getSupportBackgroundTintList() {
        C0326 c0326 = this.f971;
        if (c0326 != null) {
            return c0326.m1099();
        }
        return null;
    }

    @Override // p028.InterfaceC2475
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0326 c0326 = this.f971;
        if (c0326 != null) {
            return c0326.m1100();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC0277 interfaceC0277 = this.f976;
        if (interfaceC0277 == null || !interfaceC0277.mo943()) {
            return;
        }
        this.f976.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f976 == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m941(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        C0275 c0275 = (C0275) parcelable;
        super.onRestoreInstanceState(c0275.getSuperState());
        if (!c0275.f998 || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0268());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        C0275 c0275 = new C0275(super.onSaveInstanceState());
        InterfaceC0277 interfaceC0277 = this.f976;
        c0275.f998 = interfaceC0277 != null && interfaceC0277.mo943();
        return c0275;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractViewOnTouchListenerC0232 abstractViewOnTouchListenerC0232 = this.f973;
        if (abstractViewOnTouchListenerC0232 == null || !abstractViewOnTouchListenerC0232.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        InterfaceC0277 interfaceC0277 = this.f976;
        if (interfaceC0277 == null) {
            return super.performClick();
        }
        if (interfaceC0277.mo943()) {
            return true;
        }
        m942();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0326 c0326 = this.f971;
        if (c0326 != null) {
            c0326.m1102(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0326 c0326 = this.f971;
        if (c0326 != null) {
            c0326.m1103(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        InterfaceC0277 interfaceC0277 = this.f976;
        if (interfaceC0277 != null) {
            interfaceC0277.mo953(i);
            this.f976.mo945(i);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownHorizontalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        InterfaceC0277 interfaceC0277 = this.f976;
        if (interfaceC0277 != null) {
            interfaceC0277.mo952(i);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.f976 != null) {
            this.f977 = i;
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        InterfaceC0277 interfaceC0277 = this.f976;
        if (interfaceC0277 != null) {
            interfaceC0277.mo944(drawable);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(C2966.m7943(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        InterfaceC0277 interfaceC0277 = this.f976;
        if (interfaceC0277 != null) {
            interfaceC0277.mo951(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @Override // p028.InterfaceC2475
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0326 c0326 = this.f971;
        if (c0326 != null) {
            c0326.m1105(colorStateList);
        }
    }

    @Override // p028.InterfaceC2475
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0326 c0326 = this.f971;
        if (c0326 != null) {
            c0326.m1106(mode);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    int m941(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.f978);
        Rect rect = this.f978;
        return iMax2 + rect.left + rect.right;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void m942() {
        if (Build.VERSION.SDK_INT >= 17) {
            this.f976.mo947(getTextDirection(), getTextAlignment());
        } else {
            this.f976.mo947(-1, -1);
        }
    }

    public C0266(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, -1);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f975) {
            this.f974 = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f976 != null) {
            Context context = this.f972;
            if (context == null) {
                context = getContext();
            }
            this.f976.mo885(new C0270(spinnerAdapter, context.getTheme()));
        }
    }

    public C0266(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, attributeSet, i, i2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00db  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, androidx.appcompat.widget.ʽʽ] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C0266(android.content.Context r7, android.util.AttributeSet r8, int r9, int r10, android.content.res.Resources.Theme r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0266.<init>(android.content.Context, android.util.AttributeSet, int, int, android.content.res.Resources$Theme):void");
    }
}
