package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.core.widget.C0567;
import java.lang.reflect.Method;
import p028.C2377;
import p052.C2785;
import p052.C2794;
import p107.InterfaceC4080;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʼᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0240 implements InterfaceC4080 {

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private static Method f911;

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private static Method f912;

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private static Method f913;

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    final Handler f914;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private Context f915;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private Rect f916;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private ListAdapter f917;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private final Rect f918;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    C0227 f919;

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    PopupWindow f920;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f921;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private boolean f922;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int f923;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f924;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f925;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f926;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean f927;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean f928;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f929;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private int f930;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private boolean f931;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private boolean f932;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    int f933;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private View f934;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private final RunnableC0243 f935;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private int f936;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private Runnable f937;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private DataSetObserver f938;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private View f939;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private Drawable f940;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private AdapterView.OnItemClickListener f941;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private AdapterView.OnItemSelectedListener f942;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    final RunnableC0247 f943;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private final ViewOnTouchListenerC0246 f944;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private final C0245 f945;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʼᴵ$ʻ, reason: contains not printable characters */
    class RunnableC0241 implements Runnable {
        RunnableC0241() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewM891 = C0240.this.m891();
            if (viewM891 == null || viewM891.getWindowToken() == null) {
                return;
            }
            C0240.this.mo395();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʼᴵ$ʼ, reason: contains not printable characters */
    class C0242 implements AdapterView.OnItemSelectedListener {
        C0242() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            C0227 c0227;
            if (i == -1 || (c0227 = C0240.this.f919) == null) {
                return;
            }
            c0227.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʼᴵ$ʽ, reason: contains not printable characters */
    private class RunnableC0243 implements Runnable {
        RunnableC0243() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0240.this.m888();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʼᴵ$ʾ, reason: contains not printable characters */
    private class C0244 extends DataSetObserver {
        C0244() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (C0240.this.mo392()) {
                C0240.this.mo395();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            C0240.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʼᴵ$ʿ, reason: contains not printable characters */
    private class C0245 implements AbsListView.OnScrollListener {
        C0245() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i != 1 || C0240.this.m887() || C0240.this.f920.getContentView() == null) {
                return;
            }
            C0240 c0240 = C0240.this;
            c0240.f914.removeCallbacks(c0240.f943);
            C0240.this.f943.run();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʼᴵ$ˆ, reason: contains not printable characters */
    private class ViewOnTouchListenerC0246 implements View.OnTouchListener {
        ViewOnTouchListenerC0246() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = C0240.this.f920) != null && popupWindow.isShowing() && x >= 0 && x < C0240.this.f920.getWidth() && y >= 0 && y < C0240.this.f920.getHeight()) {
                C0240 c0240 = C0240.this;
                c0240.f914.postDelayed(c0240.f943, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            C0240 c02402 = C0240.this;
            c02402.f914.removeCallbacks(c02402.f943);
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʼᴵ$ˈ, reason: contains not printable characters */
    private class RunnableC0247 implements Runnable {
        RunnableC0247() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0227 c0227 = C0240.this.f919;
            if (c0227 == null || !C2377.m6373(c0227) || C0240.this.f919.getCount() <= C0240.this.f919.getChildCount()) {
                return;
            }
            int childCount = C0240.this.f919.getChildCount();
            C0240 c0240 = C0240.this;
            if (childCount <= c0240.f933) {
                c0240.f920.setInputMethodMode(2);
                C0240.this.mo395();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f913 = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f912 = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                f911 = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public C0240(Context context) {
        this(context, null, C2785.f7705);
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private void m864() {
        View view = this.f934;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f934);
            }
        }
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private void m865(boolean z) {
        if (Build.VERSION.SDK_INT > 28) {
            this.f920.setIsClippedToScreen(z);
            return;
        }
        Method method = f913;
        if (method != null) {
            try {
                method.invoke(this.f920, Boolean.valueOf(z));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private int m866() {
        int measuredHeight;
        int i;
        int iMakeMeasureSpec;
        View view;
        int i2;
        if (this.f919 == null) {
            Context context = this.f915;
            this.f937 = new RunnableC0241();
            C0227 c0227Mo890 = mo890(context, !this.f922);
            this.f919 = c0227Mo890;
            Drawable drawable = this.f940;
            if (drawable != null) {
                c0227Mo890.setSelector(drawable);
            }
            this.f919.setAdapter(this.f917);
            this.f919.setOnItemClickListener(this.f941);
            this.f919.setFocusable(true);
            this.f919.setFocusableInTouchMode(true);
            this.f919.setOnItemSelectedListener(new C0242());
            this.f919.setOnScrollListener(this.f945);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f942;
            if (onItemSelectedListener != null) {
                this.f919.setOnItemSelectedListener(onItemSelectedListener);
            }
            C0227 c0227 = this.f919;
            View view2 = this.f934;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i3 = this.f936;
                if (i3 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(c0227, layoutParams);
                } else if (i3 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f936);
                } else {
                    linearLayout.addView(c0227, layoutParams);
                    linearLayout.addView(view2);
                }
                int i4 = this.f923;
                if (i4 >= 0) {
                    i2 = Integer.MIN_VALUE;
                } else {
                    i4 = 0;
                    i2 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i4, i2), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = c0227;
            }
            this.f920.setContentView(view);
        } else {
            View view3 = this.f934;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.f920.getBackground();
        if (background != null) {
            background.getPadding(this.f918);
            Rect rect = this.f918;
            int i5 = rect.top;
            i = rect.bottom + i5;
            if (!this.f927) {
                this.f925 = -i5;
            }
        } else {
            this.f918.setEmpty();
            i = 0;
        }
        int iM867 = m867(m891(), this.f925, this.f920.getInputMethodMode() == 2);
        if (this.f931 || this.f921 == -1) {
            return iM867 + i;
        }
        int i6 = this.f923;
        if (i6 == -2) {
            int i7 = this.f915.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.f918;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i6 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
        } else {
            int i8 = this.f915.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.f918;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8 - (rect3.left + rect3.right), 1073741824);
        }
        int iMo830 = this.f919.mo830(iMakeMeasureSpec, 0, -1, iM867 - measuredHeight, -1);
        if (iMo830 > 0) {
            measuredHeight += i + this.f919.getPaddingTop() + this.f919.getPaddingBottom();
        }
        return iMo830 + measuredHeight;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private int m867(View view, int i, boolean z) {
        if (Build.VERSION.SDK_INT > 23) {
            return this.f920.getMaxAvailableHeight(view, i, z);
        }
        Method method = f911;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.f920, view, Integer.valueOf(i), Boolean.valueOf(z))).intValue();
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.f920.getMaxAvailableHeight(view, i);
    }

    @Override // p107.InterfaceC4080
    public void dismiss() {
        this.f920.dismiss();
        m864();
        this.f920.setContentView(null);
        this.f919 = null;
        this.f914.removeCallbacks(this.f943);
    }

    @Override // p107.InterfaceC4080
    /* JADX INFO: renamed from: ʼ */
    public boolean mo392() {
        return this.f920.isShowing();
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public void m868(int i) {
        this.f920.setAnimationStyle(i);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m869(Drawable drawable) {
        this.f920.setBackgroundDrawable(drawable);
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public void m870(View view) {
        this.f939 = view;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m871(int i) {
        this.f924 = i;
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public void m872(int i) {
        this.f930 = i;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public int m873() {
        return this.f924;
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public void m874(int i) {
        Drawable background = this.f920.getBackground();
        if (background == null) {
            m892(i);
            return;
        }
        background.getPadding(this.f918);
        Rect rect = this.f918;
        this.f923 = rect.left + rect.right + i;
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public void m875(int i) {
        this.f920.setInputMethodMode(i);
    }

    @Override // p107.InterfaceC4080
    /* JADX INFO: renamed from: ˈ */
    public void mo395() {
        int iM866 = m866();
        boolean zM887 = m887();
        C0567.m1718(this.f920, this.f926);
        if (this.f920.isShowing()) {
            if (C2377.m6373(m891())) {
                int width = this.f923;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = m891().getWidth();
                }
                int i = this.f921;
                if (i == -1) {
                    if (!zM887) {
                        iM866 = -1;
                    }
                    if (zM887) {
                        this.f920.setWidth(this.f923 == -1 ? -1 : 0);
                        this.f920.setHeight(0);
                    } else {
                        this.f920.setWidth(this.f923 == -1 ? -1 : 0);
                        this.f920.setHeight(-1);
                    }
                } else if (i != -2) {
                    iM866 = i;
                }
                this.f920.setOutsideTouchable((this.f932 || this.f931) ? false : true);
                this.f920.update(m891(), this.f924, this.f925, width < 0 ? -1 : width, iM866 < 0 ? -1 : iM866);
                return;
            }
            return;
        }
        int width2 = this.f923;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = m891().getWidth();
        }
        int i2 = this.f921;
        if (i2 == -1) {
            iM866 = -1;
        } else if (i2 != -2) {
            iM866 = i2;
        }
        this.f920.setWidth(width2);
        this.f920.setHeight(iM866);
        m865(true);
        this.f920.setOutsideTouchable((this.f932 || this.f931) ? false : true);
        this.f920.setTouchInterceptor(this.f944);
        if (this.f929) {
            C0567.m1717(this.f920, this.f928);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f912;
            if (method != null) {
                try {
                    method.invoke(this.f920, this.f916);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            this.f920.setEpicenterBounds(this.f916);
        }
        C0567.m1719(this.f920, m891(), this.f924, this.f925, this.f930);
        this.f919.setSelection(-1);
        if (!this.f922 || this.f919.isInTouchMode()) {
            m888();
        }
        if (this.f922) {
            return;
        }
        this.f914.post(this.f935);
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public void m876(PopupWindow.OnDismissListener onDismissListener) {
        this.f920.setOnDismissListener(onDismissListener);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public int m877() {
        if (this.f927) {
            return this.f925;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public void m878(boolean z) {
        this.f922 = z;
        this.f920.setFocusable(z);
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    public void m879(boolean z) {
        this.f929 = true;
        this.f928 = z;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public Drawable m880() {
        return this.f920.getBackground();
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public void m881(AdapterView.OnItemClickListener onItemClickListener) {
        this.f941 = onItemClickListener;
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    public void m882(int i) {
        this.f936 = i;
    }

    @Override // p107.InterfaceC4080
    /* JADX INFO: renamed from: ˏ */
    public ListView mo397() {
        return this.f919;
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    public void m883(int i) {
        C0227 c0227 = this.f919;
        if (!mo392() || c0227 == null) {
            return;
        }
        c0227.setListSelectionHidden(false);
        c0227.setSelection(i);
        if (c0227.getChoiceMode() != 0) {
            c0227.setItemChecked(i, true);
        }
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public void m884(int i) {
        this.f925 = i;
        this.f927 = true;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public void mo885(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f938;
        if (dataSetObserver == null) {
            this.f938 = new C0244();
        } else {
            ListAdapter listAdapter2 = this.f917;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f917 = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f938);
        }
        C0227 c0227 = this.f919;
        if (c0227 != null) {
            c0227.setAdapter(this.f917);
        }
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public void m886(Rect rect) {
        this.f916 = rect != null ? new Rect(rect) : null;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public boolean m887() {
        return this.f920.getInputMethodMode() == 2;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public void m888() {
        C0227 c0227 = this.f919;
        if (c0227 != null) {
            c0227.setListSelectionHidden(true);
            c0227.requestLayout();
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public boolean m889() {
        return this.f922;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    C0227 mo890(Context context, boolean z) {
        return new C0227(context, z);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public View m891() {
        return this.f939;
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    public void m892(int i) {
        this.f923 = i;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public Object m893() {
        if (mo392()) {
            return this.f919.getSelectedItem();
        }
        return null;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public long m894() {
        if (mo392()) {
            return this.f919.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public int m895() {
        if (mo392()) {
            return this.f919.getSelectedItemPosition();
        }
        return -1;
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public View m896() {
        if (mo392()) {
            return this.f919.getSelectedView();
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public int m897() {
        return this.f923;
    }

    public C0240(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public C0240(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f921 = -2;
        this.f923 = -2;
        this.f926 = 1002;
        this.f930 = 0;
        this.f931 = false;
        this.f932 = false;
        this.f933 = Integer.MAX_VALUE;
        this.f936 = 0;
        this.f943 = new RunnableC0247();
        this.f944 = new ViewOnTouchListenerC0246();
        this.f945 = new C0245();
        this.f935 = new RunnableC0243();
        this.f918 = new Rect();
        this.f915 = context;
        this.f914 = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2794.f7972, i, i2);
        this.f924 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C2794.f7973, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C2794.f7974, 0);
        this.f925 = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f927 = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C0353 c0353 = new C0353(context, attributeSet, i, i2);
        this.f920 = c0353;
        c0353.setInputMethodMode(1);
    }
}
