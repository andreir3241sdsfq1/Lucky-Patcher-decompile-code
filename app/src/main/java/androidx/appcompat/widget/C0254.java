package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.C0127;
import androidx.appcompat.view.menu.C0128;
import androidx.appcompat.view.menu.C0132;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʼﾞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0254 extends C0240 implements InterfaceC0248 {

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private static Method f953;

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private InterfaceC0248 f954;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ʼﾞ$ʻ, reason: contains not printable characters */
    public static class C0255 extends C0227 {

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        final int f955;

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        final int f956;

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        private InterfaceC0248 f957;

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        private MenuItem f958;

        public C0255(Context context, boolean z) {
            super(context, z);
            Configuration configuration = context.getResources().getConfiguration();
            if (Build.VERSION.SDK_INT < 17 || 1 != configuration.getLayoutDirection()) {
                this.f955 = 22;
                this.f956 = 21;
            } else {
                this.f955 = 21;
                this.f956 = 22;
            }
        }

        @Override // androidx.appcompat.widget.C0227, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // androidx.appcompat.widget.C0227, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // androidx.appcompat.widget.C0227, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // androidx.appcompat.widget.C0227, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // androidx.appcompat.widget.C0227, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            C0127 c0127;
            int headersCount;
            int iPointToPosition;
            int i;
            if (this.f957 != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    c0127 = (C0127) headerViewListAdapter.getWrappedAdapter();
                } else {
                    c0127 = (C0127) adapter;
                    headersCount = 0;
                }
                C0132 item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= c0127.getCount()) ? null : c0127.getItem(i);
                MenuItem menuItem = this.f958;
                if (menuItem != item) {
                    C0128 c0128M417 = c0127.m417();
                    if (menuItem != null) {
                        this.f957.mo408(c0128M417, menuItem);
                    }
                    this.f958 = item;
                    if (item != null) {
                        this.f957.mo407(c0128M417, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i == this.f955) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i != this.f956) {
                return super.onKeyDown(i, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (C0127) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (C0127) adapter).m417().m445(false);
            return true;
        }

        @Override // androidx.appcompat.widget.C0227, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void setHoverListener(InterfaceC0248 interfaceC0248) {
            this.f957 = interfaceC0248;
        }

        @Override // androidx.appcompat.widget.C0227, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }

        @Override // androidx.appcompat.widget.C0227
        /* JADX INFO: renamed from: ʾ */
        public /* bridge */ /* synthetic */ int mo830(int i, int i2, int i3, int i4, int i5) {
            return super.mo830(i, i2, i3, i4, i5);
        }

        @Override // androidx.appcompat.widget.C0227
        /* JADX INFO: renamed from: ʿ */
        public /* bridge */ /* synthetic */ boolean mo831(MotionEvent motionEvent, int i) {
            return super.mo831(motionEvent, i);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f953 = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public C0254(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // androidx.appcompat.widget.InterfaceC0248
    /* JADX INFO: renamed from: ʻ */
    public void mo407(C0128 c0128, MenuItem menuItem) {
        InterfaceC0248 interfaceC0248 = this.f954;
        if (interfaceC0248 != null) {
            interfaceC0248.mo407(c0128, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0248
    /* JADX INFO: renamed from: ˊ */
    public void mo408(C0128 c0128, MenuItem menuItem) {
        InterfaceC0248 interfaceC0248 = this.f954;
        if (interfaceC0248 != null) {
            interfaceC0248.mo408(c0128, menuItem);
        }
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    public void m903(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f920.setEnterTransition(C0249.m898(obj));
        }
    }

    @Override // androidx.appcompat.widget.C0240
    /* JADX INFO: renamed from: ᵎ */
    C0227 mo890(Context context, boolean z) {
        C0255 c0255 = new C0255(context, z);
        c0255.setHoverListener(this);
        return c0255;
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    public void m904(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f920.setExitTransition(C0249.m898(obj));
        }
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    public void m905(InterfaceC0248 interfaceC0248) {
        this.f954 = interfaceC0248;
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    public void m906(boolean z) {
        if (Build.VERSION.SDK_INT > 28) {
            this.f920.setTouchModal(z);
            return;
        }
        Method method = f953;
        if (method != null) {
            try {
                method.invoke(this.f920, Boolean.valueOf(z));
            } catch (Exception unused) {
                Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
            }
        }
    }
}
