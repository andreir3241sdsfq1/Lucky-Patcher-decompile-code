package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import net.lingala.zip4j.util.InternalZipConstants;
import p028.C2377;
import p052.C2785;
import p052.C2788;
import p052.C2790;
import p052.C2791;
import p052.C2792;
import p052.C2794;
import p104.AbstractC4043;
import p105.InterfaceC4049;
import p122.AbstractC4167;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends C0235 implements InterfaceC4049 {

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    static final C0171 f685;

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private int[] f686;

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    private boolean f687;

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    private int f688;

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    SearchableInfo f689;

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    private Bundle f690;

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    private final Runnable f691;

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    private Runnable f692;

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    private final WeakHashMap<String, Drawable.ConstantState> f693;

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    private final View.OnClickListener f694;

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    View.OnKeyListener f695;

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    private final TextView.OnEditorActionListener f696;

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    private final AdapterView.OnItemClickListener f697;

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    private final AdapterView.OnItemSelectedListener f698;

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    private TextWatcher f699;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private final ImageView f700;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private int[] f701;

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private final int f702;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private final Drawable f703;

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private final Intent f704;

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private final CharSequence f705;

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private final Intent f706;

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private View.OnClickListener f707;

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    View.OnFocusChangeListener f708;

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private boolean f709;

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private boolean f710;

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    AbstractC4167 f711;

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    private CharSequence f712;

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private final int f713;

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    private CharSequence f714;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    final SearchAutoComplete f715;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private Rect f716;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private final View f717;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private Rect f718;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private final View f719;

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private boolean f720;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private final View f721;

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private boolean f722;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    final ImageView f723;

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private boolean f724;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    final ImageView f725;

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    private int f726;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    final ImageView f727;

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    private boolean f728;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    final ImageView f729;

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    private CharSequence f730;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private final View f731;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private C0174 f732;

    public static class SearchAutoComplete extends C0324 {

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private int f733;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private SearchView f734;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private boolean f735;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        final Runnable f736;

        /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$SearchAutoComplete$ʻ, reason: contains not printable characters */
        class RunnableC0157 implements Runnable {
            RunnableC0157() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.m635();
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, C2785.f7727);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i = configuration.screenWidthDp;
            int i2 = configuration.screenHeightDp;
            if (i >= 960 && i2 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i < 600) {
                return (i < 640 || i2 < 480) ? 160 : 192;
            }
            return 192;
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f733 <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.C0324, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f735) {
                removeCallbacks(this.f736);
                post(this.f736);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z, int i, Rect rect) {
            super.onFocusChanged(z, i, rect);
            this.f734.m616();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
            if (i == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f734.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z) {
            super.onWindowFocusChanged(z);
            if (z && this.f734.hasFocus() && getVisibility() == 0) {
                this.f735 = true;
                if (SearchView.m611(getContext())) {
                    m633();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }

        void setImeVisibility(boolean z) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z) {
                this.f735 = false;
                removeCallbacks(this.f736);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f735 = true;
                    return;
                }
                this.f735 = false;
                removeCallbacks(this.f736);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        void setSearchView(SearchView searchView) {
            this.f734 = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i) {
            super.setThreshold(i);
            this.f733 = i;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m633() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.f685.m639(this);
                return;
            }
            setInputMethodMode(1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        boolean m634() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        void m635() {
            if (this.f735) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f735 = false;
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.f736 = new RunnableC0157();
            this.f733 = getThreshold();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$ʻ, reason: contains not printable characters */
    class C0158 implements TextWatcher {
        C0158() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            SearchView.this.m615(charSequence);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$ʼ, reason: contains not printable characters */
    class RunnableC0159 implements Runnable {
        RunnableC0159() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.m619();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$ʽ, reason: contains not printable characters */
    class RunnableC0160 implements Runnable {
        RunnableC0160() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC4167 abstractC4167 = SearchView.this.f711;
            if (abstractC4167 instanceof ViewOnClickListenerC0291) {
                abstractC4167.mo998(null);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$ʾ, reason: contains not printable characters */
    class ViewOnFocusChangeListenerC0161 implements View.OnFocusChangeListener {
        ViewOnFocusChangeListenerC0161() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f708;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$ʿ, reason: contains not printable characters */
    class ViewOnLayoutChangeListenerC0162 implements View.OnLayoutChangeListener {
        ViewOnLayoutChangeListenerC0162() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            SearchView.this.m627();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$ˆ, reason: contains not printable characters */
    class ViewOnClickListenerC0163 implements View.OnClickListener {
        ViewOnClickListenerC0163() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f723) {
                searchView.m631();
                return;
            }
            if (view == searchView.f727) {
                searchView.m624();
                return;
            }
            if (view == searchView.f725) {
                searchView.m626();
            } else if (view == searchView.f729) {
                searchView.m617();
            } else if (view == searchView.f715) {
                searchView.m625();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$ˈ, reason: contains not printable characters */
    class ViewOnKeyListenerC0164 implements View.OnKeyListener {
        ViewOnKeyListenerC0164() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f689 == null) {
                return false;
            }
            if (searchView.f715.isPopupShowing() && SearchView.this.f715.getListSelection() != -1) {
                return SearchView.this.m632(view, i, keyEvent);
            }
            if (SearchView.this.f715.m634() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.m623(0, null, searchView2.f715.getText().toString());
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$ˉ, reason: contains not printable characters */
    class C0165 implements TextView.OnEditorActionListener {
        C0165() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            SearchView.this.m626();
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$ˊ, reason: contains not printable characters */
    class C0166 implements AdapterView.OnItemClickListener {
        C0166() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            SearchView.this.m628(i, 0, null);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$ˋ, reason: contains not printable characters */
    class C0167 implements AdapterView.OnItemSelectedListener {
        C0167() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            SearchView.this.m629(i);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$ˎ, reason: contains not printable characters */
    public interface InterfaceC0168 {
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$ˏ, reason: contains not printable characters */
    public interface InterfaceC0169 {
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$ˑ, reason: contains not printable characters */
    public interface InterfaceC0170 {
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$י, reason: contains not printable characters */
    private static class C0171 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private Method f748;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private Method f749;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private Method f750;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        C0171() {
            this.f748 = null;
            this.f749 = null;
            this.f750 = null;
            m636();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                this.f748 = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                this.f749 = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f750 = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private static void m636() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m637(AutoCompleteTextView autoCompleteTextView) {
            m636();
            Method method = this.f749;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void m638(AutoCompleteTextView autoCompleteTextView) {
            m636();
            Method method = this.f748;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        void m639(AutoCompleteTextView autoCompleteTextView) {
            m636();
            Method method = this.f750;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$ـ, reason: contains not printable characters */
    static class C0172 extends AbstractC4043 {
        public static final Parcelable.Creator<C0172> CREATOR = new C0173();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        boolean f751;

        /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$ـ$ʻ, reason: contains not printable characters */
        class C0173 implements Parcelable.ClassLoaderCreator<C0172> {
            C0173() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0172 createFromParcel(Parcel parcel) {
                return new C0172(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0172 createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0172(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0172[] newArray(int i) {
                return new C0172[i];
            }
        }

        C0172(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f751 + "}";
        }

        @Override // p104.AbstractC4043, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Boolean.valueOf(this.f751));
        }

        public C0172(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f751 = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$ٴ, reason: contains not printable characters */
    private static class C0174 extends TouchDelegate {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final View f752;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final Rect f753;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final Rect f754;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final Rect f755;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private final int f756;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private boolean f757;

        public C0174(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f756 = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f753 = new Rect();
            this.f755 = new Rect();
            this.f754 = new Rect();
            m643(rect, rect2);
            this.f752 = view;
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z;
            boolean z2;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z3 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z2 = this.f757;
                    if (z2 && !this.f755.contains(x, y)) {
                        z3 = z2;
                        z = false;
                    }
                } else {
                    if (action == 3) {
                        z2 = this.f757;
                        this.f757 = false;
                    }
                    z = true;
                    z3 = false;
                }
                z3 = z2;
                z = true;
            } else {
                if (this.f753.contains(x, y)) {
                    this.f757 = true;
                    z = true;
                }
                z = true;
                z3 = false;
            }
            if (!z3) {
                return false;
            }
            if (!z || this.f754.contains(x, y)) {
                Rect rect = this.f754;
                motionEvent.setLocation(x - rect.left, y - rect.top);
            } else {
                motionEvent.setLocation(this.f752.getWidth() / 2, this.f752.getHeight() / 2);
            }
            return this.f752.dispatchTouchEvent(motionEvent);
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void m643(Rect rect, Rect rect2) {
            this.f753.set(rect);
            this.f755.set(rect);
            Rect rect3 = this.f755;
            int i = this.f756;
            rect3.inset(-i, -i);
            this.f754.set(rect2);
        }
    }

    static {
        f685 = Build.VERSION.SDK_INT < 29 ? new C0171() : null;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(C2788.f7755);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(C2788.f7756);
    }

    private void setQuery(CharSequence charSequence) {
        this.f715.setText(charSequence);
        this.f715.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private Intent m594(String str, Uri uri, String str2, String str3, int i, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f730);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f690;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i != 0) {
            intent.putExtra("action_key", i);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f689.getSearchActivity());
        return intent;
    }

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    private void m595() {
        post(this.f691);
    }

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    private void m596(int i) {
        Editable text = this.f715.getText();
        Cursor cursorMo9287 = this.f711.mo9287();
        if (cursorMo9287 == null) {
            return;
        }
        if (!cursorMo9287.moveToPosition(i)) {
            setQuery(text);
            return;
        }
        CharSequence charSequenceMo997 = this.f711.mo997(cursorMo9287);
        if (charSequenceMo997 != null) {
            setQuery(charSequenceMo997);
        } else {
            setQuery(text);
        }
    }

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    private void m597() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f715.getText());
        if (!z2 && (!this.f710 || this.f687)) {
            z = false;
        }
        this.f727.setVisibility(z ? 0 : 8);
        Drawable drawable = this.f727.getDrawable();
        if (drawable != null) {
            drawable.setState(z2 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    private void m598() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f715;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(m610(queryHint));
    }

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    private void m599() {
        this.f715.setThreshold(this.f689.getSuggestThreshold());
        this.f715.setImeOptions(this.f689.getImeOptions());
        int inputType = this.f689.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f689.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.f715.setInputType(inputType);
        AbstractC4167 abstractC4167 = this.f711;
        if (abstractC4167 != null) {
            abstractC4167.mo998(null);
        }
        if (this.f689.getSuggestAuthority() != null) {
            ViewOnClickListenerC0291 viewOnClickListenerC0291 = new ViewOnClickListenerC0291(getContext(), this, this.f689, this.f693);
            this.f711 = viewOnClickListenerC0291;
            this.f715.setAdapter(viewOnClickListenerC0291);
            ((ViewOnClickListenerC0291) this.f711).m1004(this.f720 ? 2 : 1);
        }
    }

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    private void m600() {
        this.f721.setVisibility((m613() && (this.f725.getVisibility() == 0 || this.f729.getVisibility() == 0)) ? 0 : 8);
    }

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    private void m601(boolean z) {
        this.f725.setVisibility((this.f722 && m613() && hasFocus() && (z || !this.f728)) ? 0 : 8);
    }

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    private void m602(boolean z) {
        this.f709 = z;
        int i = 8;
        int i2 = z ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f715.getText());
        this.f723.setVisibility(i2);
        m601(!zIsEmpty);
        this.f717.setVisibility(z ? 8 : 0);
        if (this.f700.getDrawable() != null && !this.f710) {
            i = 0;
        }
        this.f700.setVisibility(i);
        m597();
        m603(zIsEmpty);
        m600();
    }

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    private void m603(boolean z) {
        int i = 8;
        if (this.f728 && !m622() && z) {
            this.f725.setVisibility(8);
            i = 0;
        }
        this.f729.setVisibility(i);
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private Intent m604(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1073741824);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f690;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private Intent m605(Cursor cursor, int i, String str) {
        int position;
        String strM986;
        try {
            String strM9862 = ViewOnClickListenerC0291.m986(cursor, "suggest_intent_action");
            if (strM9862 == null) {
                strM9862 = this.f689.getSuggestIntentAction();
            }
            if (strM9862 == null) {
                strM9862 = "android.intent.action.SEARCH";
            }
            String str2 = strM9862;
            String strM9863 = ViewOnClickListenerC0291.m986(cursor, "suggest_intent_data");
            if (strM9863 == null) {
                strM9863 = this.f689.getSuggestIntentData();
            }
            if (strM9863 != null && (strM986 = ViewOnClickListenerC0291.m986(cursor, "suggest_intent_data_id")) != null) {
                strM9863 = strM9863 + InternalZipConstants.ZIP_FILE_SEPARATOR + Uri.encode(strM986);
            }
            return m594(str2, strM9863 == null ? null : Uri.parse(strM9863), ViewOnClickListenerC0291.m986(cursor, "suggest_intent_extra_data"), ViewOnClickListenerC0291.m986(cursor, "suggest_intent_query"), i, str);
        } catch (RuntimeException e) {
            try {
                position = cursor.getPosition();
            } catch (RuntimeException unused) {
                position = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private void m606() {
        this.f715.dismissDropDown();
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private Intent m607(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private void m608(View view, Rect rect) {
        view.getLocationInWindow(this.f686);
        getLocationInWindow(this.f701);
        int[] iArr = this.f686;
        int i = iArr[1];
        int[] iArr2 = this.f701;
        int i2 = i - iArr2[1];
        int i3 = iArr[0] - iArr2[0];
        rect.set(i3, i2, view.getWidth() + i3, view.getHeight() + i2);
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private boolean m609() {
        SearchableInfo searchableInfo = this.f689;
        if (searchableInfo == null || !searchableInfo.getVoiceSearchEnabled()) {
            return false;
        }
        Intent intent = this.f689.getVoiceSearchLaunchWebSearch() ? this.f704 : this.f689.getVoiceSearchLaunchRecognizer() ? this.f706 : null;
        return (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private CharSequence m610(CharSequence charSequence) {
        if (!this.f710 || this.f703 == null) {
            return charSequence;
        }
        double textSize = this.f715.getTextSize();
        Double.isNaN(textSize);
        int i = (int) (textSize * 1.25d);
        this.f703.setBounds(0, 0, i, i);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f703), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    static boolean m611(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private void m612(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e) {
            Log.e("SearchView", "Failed launch activity: " + intent, e);
        }
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private boolean m613() {
        return (this.f722 || this.f728) && !m622();
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private boolean m614(int i, int i2, String str) {
        Cursor cursorMo9287 = this.f711.mo9287();
        if (cursorMo9287 == null || !cursorMo9287.moveToPosition(i)) {
            return false;
        }
        m612(m605(cursorMo9287, i2, str));
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f724 = true;
        super.clearFocus();
        this.f715.clearFocus();
        this.f715.setImeVisibility(false);
        this.f724 = false;
    }

    public int getImeOptions() {
        return this.f715.getImeOptions();
    }

    public int getInputType() {
        return this.f715.getInputType();
    }

    public int getMaxWidth() {
        return this.f726;
    }

    public CharSequence getQuery() {
        return this.f715.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f712;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f689;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f705 : getContext().getText(this.f689.getHintId());
    }

    int getSuggestionCommitIconResId() {
        return this.f713;
    }

    int getSuggestionRowLayout() {
        return this.f702;
    }

    public AbstractC4167 getSuggestionsAdapter() {
        return this.f711;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f691);
        post(this.f692);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.C0235, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            m608(this.f715, this.f716);
            Rect rect = this.f718;
            Rect rect2 = this.f716;
            rect.set(rect2.left, 0, rect2.right, i4 - i2);
            C0174 c0174 = this.f732;
            if (c0174 != null) {
                c0174.m643(this.f718, this.f716);
                return;
            }
            C0174 c01742 = new C0174(this.f718, this.f716, this.f715);
            this.f732 = c01742;
            setTouchDelegate(c01742);
        }
    }

    @Override // androidx.appcompat.widget.C0235, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        if (m622()) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            int i4 = this.f726;
            size = i4 > 0 ? Math.min(i4, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f726;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i3 = this.f726) > 0) {
            size = Math.min(i3, size);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0172)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0172 c0172 = (C0172) parcelable;
        super.onRestoreInstanceState(c0172.m8868());
        m602(c0172.f751);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0172 c0172 = new C0172(super.onSaveInstanceState());
        c0172.f751 = m622();
        return c0172;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        m595();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, Rect rect) {
        if (this.f724 || !isFocusable()) {
            return false;
        }
        if (m622()) {
            return super.requestFocus(i, rect);
        }
        boolean zRequestFocus = this.f715.requestFocus(i, rect);
        if (zRequestFocus) {
            m602(false);
        }
        return zRequestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.f690 = bundle;
    }

    public void setIconified(boolean z) {
        if (z) {
            m624();
        } else {
            m631();
        }
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.f710 == z) {
            return;
        }
        this.f710 = z;
        m602(z);
        m598();
    }

    public void setImeOptions(int i) {
        this.f715.setImeOptions(i);
    }

    public void setInputType(int i) {
        this.f715.setInputType(i);
    }

    public void setMaxWidth(int i) {
        this.f726 = i;
        requestLayout();
    }

    public void setOnCloseListener(InterfaceC0168 interfaceC0168) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f708 = onFocusChangeListener;
    }

    public void setOnQueryTextListener(InterfaceC0169 interfaceC0169) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f707 = onClickListener;
    }

    public void setOnSuggestionListener(InterfaceC0170 interfaceC0170) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f712 = charSequence;
        m598();
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.f720 = z;
        AbstractC4167 abstractC4167 = this.f711;
        if (abstractC4167 instanceof ViewOnClickListenerC0291) {
            ((ViewOnClickListenerC0291) abstractC4167).m1004(z ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f689 = searchableInfo;
        if (searchableInfo != null) {
            m599();
            m598();
        }
        boolean zM609 = m609();
        this.f728 = zM609;
        if (zM609) {
            this.f715.setPrivateImeOptions("nm");
        }
        m602(m622());
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.f722 = z;
        m602(m622());
    }

    public void setSuggestionsAdapter(AbstractC4167 abstractC4167) {
        this.f711 = abstractC4167;
        this.f715.setAdapter(abstractC4167);
    }

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    void m615(CharSequence charSequence) {
        Editable text = this.f715.getText();
        this.f730 = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        m601(!zIsEmpty);
        m603(zIsEmpty);
        m597();
        m600();
        this.f714 = charSequence.toString();
    }

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    void m616() {
        m602(m622());
        m595();
        if (this.f715.hasFocus()) {
            m625();
        }
    }

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    void m617() {
        SearchableInfo searchableInfo = this.f689;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(m607(this.f704, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(m604(this.f706, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    public void m618(CharSequence charSequence, boolean z) {
        this.f715.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f715;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f730 = charSequence;
        }
        if (!z || TextUtils.isEmpty(charSequence)) {
            return;
        }
        m626();
    }

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    void m619() {
        int[] iArr = this.f715.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f719.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f721.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    @Override // p105.InterfaceC4049
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void mo620() {
        if (this.f687) {
            return;
        }
        this.f687 = true;
        int imeOptions = this.f715.getImeOptions();
        this.f688 = imeOptions;
        this.f715.setImeOptions(imeOptions | 33554432);
        this.f715.setText("");
        setIconified(false);
    }

    @Override // p105.InterfaceC4049
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void mo621() {
        m618("", false);
        clearFocus();
        m602(true);
        this.f715.setImeOptions(this.f688);
        this.f687 = false;
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public boolean m622() {
        return this.f709;
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    void m623(int i, String str, String str2) {
        getContext().startActivity(m594("android.intent.action.SEARCH", null, null, str2, i, str));
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    void m624() {
        if (!TextUtils.isEmpty(this.f715.getText())) {
            this.f715.setText("");
            this.f715.requestFocus();
            this.f715.setImeVisibility(true);
        } else if (this.f710) {
            clearFocus();
            m602(true);
        }
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    void m625() {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f715.refreshAutoCompleteResults();
            return;
        }
        C0171 c0171 = f685;
        c0171.m638(this.f715);
        c0171.m637(this.f715);
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    void m626() {
        Editable text = this.f715.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f689 != null) {
            m623(0, null, text.toString());
        }
        this.f715.setImeVisibility(false);
        m606();
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    void m627() {
        if (this.f731.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f719.getPaddingLeft();
            Rect rect = new Rect();
            boolean zM1068 = C0310.m1068(this);
            int dimensionPixelSize = this.f710 ? resources.getDimensionPixelSize(C2788.f7753) + resources.getDimensionPixelSize(C2788.f7754) : 0;
            this.f715.getDropDownBackground().getPadding(rect);
            this.f715.setDropDownHorizontalOffset(zM1068 ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.f715.setDropDownWidth((((this.f731.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    boolean m628(int i, int i2, String str) {
        m614(i, 0, null);
        this.f715.setImeVisibility(false);
        m606();
        return true;
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    boolean m629(int i) {
        m596(i);
        return true;
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    void m630(CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    void m631() {
        m602(false);
        this.f715.requestFocus();
        this.f715.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f707;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    boolean m632(View view, int i, KeyEvent keyEvent) {
        if (this.f689 != null && this.f711 != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i == 66 || i == 84 || i == 61) {
                return m628(this.f715.getListSelection(), 0, null);
            }
            if (i == 21 || i == 22) {
                this.f715.setSelection(i == 21 ? 0 : this.f715.length());
                this.f715.setListSelection(0);
                this.f715.clearListSelection();
                this.f715.m633();
                return true;
            }
            if (i == 19) {
                this.f715.getListSelection();
                return false;
            }
        }
        return false;
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2785.f7711);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f716 = new Rect();
        this.f718 = new Rect();
        this.f686 = new int[2];
        this.f701 = new int[2];
        this.f691 = new RunnableC0159();
        this.f692 = new RunnableC0160();
        this.f693 = new WeakHashMap<>();
        ViewOnClickListenerC0163 viewOnClickListenerC0163 = new ViewOnClickListenerC0163();
        this.f694 = viewOnClickListenerC0163;
        this.f695 = new ViewOnKeyListenerC0164();
        C0165 c0165 = new C0165();
        this.f696 = c0165;
        C0166 c0166 = new C0166();
        this.f697 = c0166;
        C0167 c0167 = new C0167();
        this.f698 = c0167;
        this.f699 = new C0158();
        C0298 c0298M1016 = C0298.m1016(context, attributeSet, C2794.f8021, i, 0);
        LayoutInflater.from(context).inflate(c0298M1016.m1030(C2794.f8032, C2791.f7868), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(C2790.f7814);
        this.f715 = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f717 = findViewById(C2790.f7850);
        View viewFindViewById = findViewById(C2790.f7810);
        this.f719 = viewFindViewById;
        View viewFindViewById2 = findViewById(C2790.f7824);
        this.f721 = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(C2790.f7848);
        this.f723 = imageView;
        ImageView imageView2 = (ImageView) findViewById(C2790.f7840);
        this.f725 = imageView2;
        ImageView imageView3 = (ImageView) findViewById(C2790.f7849);
        this.f727 = imageView3;
        ImageView imageView4 = (ImageView) findViewById(C2790.f7812);
        this.f729 = imageView4;
        ImageView imageView5 = (ImageView) findViewById(C2790.f7842);
        this.f700 = imageView5;
        C2377.m6318(viewFindViewById, c0298M1016.m1023(C2794.f8033));
        C2377.m6318(viewFindViewById2, c0298M1016.m1023(C2794.f8037));
        int i2 = C2794.f8036;
        imageView.setImageDrawable(c0298M1016.m1023(i2));
        imageView2.setImageDrawable(c0298M1016.m1023(C2794.f8030));
        imageView3.setImageDrawable(c0298M1016.m1023(C2794.f8027));
        imageView4.setImageDrawable(c0298M1016.m1023(C2794.f8039));
        imageView5.setImageDrawable(c0298M1016.m1023(i2));
        this.f703 = c0298M1016.m1023(C2794.f8035);
        C0303.m1049(imageView, getResources().getString(C2792.f7882));
        this.f702 = c0298M1016.m1030(C2794.f8038, C2791.f7867);
        this.f713 = c0298M1016.m1030(C2794.f8028, 0);
        imageView.setOnClickListener(viewOnClickListenerC0163);
        imageView3.setOnClickListener(viewOnClickListenerC0163);
        imageView2.setOnClickListener(viewOnClickListenerC0163);
        imageView4.setOnClickListener(viewOnClickListenerC0163);
        searchAutoComplete.setOnClickListener(viewOnClickListenerC0163);
        searchAutoComplete.addTextChangedListener(this.f699);
        searchAutoComplete.setOnEditorActionListener(c0165);
        searchAutoComplete.setOnItemClickListener(c0166);
        searchAutoComplete.setOnItemSelectedListener(c0167);
        searchAutoComplete.setOnKeyListener(this.f695);
        searchAutoComplete.setOnFocusChangeListener(new ViewOnFocusChangeListenerC0161());
        setIconifiedByDefault(c0298M1016.m1017(C2794.f8031, true));
        int iM1022 = c0298M1016.m1022(C2794.f8023, -1);
        if (iM1022 != -1) {
            setMaxWidth(iM1022);
        }
        this.f705 = c0298M1016.m1032(C2794.f8029);
        this.f712 = c0298M1016.m1032(C2794.f8034);
        int iM1027 = c0298M1016.m1027(C2794.f8026, -1);
        if (iM1027 != -1) {
            setImeOptions(iM1027);
        }
        int iM10272 = c0298M1016.m1027(C2794.f8025, -1);
        if (iM10272 != -1) {
            setInputType(iM10272);
        }
        setFocusable(c0298M1016.m1017(C2794.f8022, true));
        c0298M1016.m1036();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f704 = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f706 = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f731 = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0162());
        }
        m602(this.f710);
        m598();
    }
}
