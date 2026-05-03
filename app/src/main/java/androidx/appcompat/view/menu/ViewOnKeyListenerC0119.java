package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.InterfaceC0137;
import androidx.appcompat.widget.C0254;
import androidx.appcompat.widget.InterfaceC0248;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p028.C2377;
import p028.C2480;
import p052.C2788;
import p052.C2791;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class ViewOnKeyListenerC0119 extends AbstractC0134 implements InterfaceC0137, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private static final int f436 = C2791.f7855;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Context f437;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final int f438;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final int f439;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final int f440;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final boolean f441;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    final Handler f442;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private View f450;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    View f451;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private PopupWindow.OnDismissListener f452;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    boolean f454;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private boolean f455;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private boolean f456;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private int f457;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private int f458;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private boolean f460;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private InterfaceC0137.InterfaceC0138 f461;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    ViewTreeObserver f462;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final List<C0128> f443 = new ArrayList();

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final List<C0124> f444 = new ArrayList();

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final ViewTreeObserver.OnGlobalLayoutListener f445 = new ViewTreeObserverOnGlobalLayoutListenerC0120();

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private final View.OnAttachStateChangeListener f446 = new ViewOnAttachStateChangeListenerC0121();

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private final InterfaceC0248 f447 = new C0122();

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private int f448 = 0;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private int f449 = 0;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private boolean f459 = false;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private int f453 = m388();

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ʼ$ʻ, reason: contains not printable characters */
    class ViewTreeObserverOnGlobalLayoutListenerC0120 implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserverOnGlobalLayoutListenerC0120() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!ViewOnKeyListenerC0119.this.mo392() || ViewOnKeyListenerC0119.this.f444.size() <= 0 || ViewOnKeyListenerC0119.this.f444.get(0).f470.m889()) {
                return;
            }
            View view = ViewOnKeyListenerC0119.this.f451;
            if (view == null || !view.isShown()) {
                ViewOnKeyListenerC0119.this.dismiss();
                return;
            }
            Iterator<C0124> it = ViewOnKeyListenerC0119.this.f444.iterator();
            while (it.hasNext()) {
                it.next().f470.mo395();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ʼ$ʼ, reason: contains not printable characters */
    class ViewOnAttachStateChangeListenerC0121 implements View.OnAttachStateChangeListener {
        ViewOnAttachStateChangeListenerC0121() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = ViewOnKeyListenerC0119.this.f462;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    ViewOnKeyListenerC0119.this.f462 = view.getViewTreeObserver();
                }
                ViewOnKeyListenerC0119 viewOnKeyListenerC0119 = ViewOnKeyListenerC0119.this;
                viewOnKeyListenerC0119.f462.removeGlobalOnLayoutListener(viewOnKeyListenerC0119.f445);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ʼ$ʽ, reason: contains not printable characters */
    class C0122 implements InterfaceC0248 {

        /* JADX INFO: renamed from: androidx.appcompat.view.menu.ʼ$ʽ$ʻ, reason: contains not printable characters */
        class RunnableC0123 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ C0124 f466;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ MenuItem f467;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            final /* synthetic */ C0128 f468;

            RunnableC0123(C0124 c0124, MenuItem menuItem, C0128 c0128) {
                this.f466 = c0124;
                this.f467 = menuItem;
                this.f468 = c0128;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0124 c0124 = this.f466;
                if (c0124 != null) {
                    ViewOnKeyListenerC0119.this.f454 = true;
                    c0124.f471.m445(false);
                    ViewOnKeyListenerC0119.this.f454 = false;
                }
                if (this.f467.isEnabled() && this.f467.hasSubMenu()) {
                    this.f468.m455(this.f467, 4);
                }
            }
        }

        C0122() {
        }

        @Override // androidx.appcompat.widget.InterfaceC0248
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo407(C0128 c0128, MenuItem menuItem) {
            ViewOnKeyListenerC0119.this.f442.removeCallbacksAndMessages(null);
            int size = ViewOnKeyListenerC0119.this.f444.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (c0128 == ViewOnKeyListenerC0119.this.f444.get(i).f471) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            ViewOnKeyListenerC0119.this.f442.postAtTime(new RunnableC0123(i2 < ViewOnKeyListenerC0119.this.f444.size() ? ViewOnKeyListenerC0119.this.f444.get(i2) : null, menuItem, c0128), c0128, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.InterfaceC0248
        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public void mo408(C0128 c0128, MenuItem menuItem) {
            ViewOnKeyListenerC0119.this.f442.removeCallbacksAndMessages(c0128);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ʼ$ʾ, reason: contains not printable characters */
    private static class C0124 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public final C0254 f470;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public final C0128 f471;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public final int f472;

        public C0124(C0254 c0254, C0128 c0128, int i) {
            this.f470 = c0254;
            this.f471 = c0128;
            this.f472 = i;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public ListView m409() {
            return this.f470.mo397();
        }
    }

    public ViewOnKeyListenerC0119(Context context, View view, int i, int i2, boolean z) {
        this.f437 = context;
        this.f450 = view;
        this.f439 = i;
        this.f440 = i2;
        this.f441 = z;
        Resources resources = context.getResources();
        this.f438 = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C2788.f7752));
        this.f442 = new Handler();
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private C0254 m385() {
        C0254 c0254 = new C0254(this.f437, null, this.f439, this.f440);
        c0254.m905(this.f447);
        c0254.m881(this);
        c0254.m876(this);
        c0254.m870(this.f450);
        c0254.m872(this.f449);
        c0254.m878(true);
        c0254.m875(2);
        return c0254;
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private MenuItem m386(C0128 c0128, C0128 c01282) {
        int size = c0128.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = c0128.getItem(i);
            if (item.hasSubMenu() && c01282 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private int m387(C0128 c0128) {
        int size = this.f444.size();
        for (int i = 0; i < size; i++) {
            if (c0128 == this.f444.get(i).f471) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private int m388() {
        return C2377.m6297(this.f450) == 1 ? 0 : 1;
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private View m389(C0124 c0124, C0128 c0128) {
        C0127 c0127;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemM386 = m386(c0124.f471, c0128);
        if (menuItemM386 == null) {
            return null;
        }
        ListView listViewM409 = c0124.m409();
        ListAdapter adapter = listViewM409.getAdapter();
        int i = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            c0127 = (C0127) headerViewListAdapter.getWrappedAdapter();
        } else {
            c0127 = (C0127) adapter;
            headersCount = 0;
        }
        int count = c0127.getCount();
        while (true) {
            if (i >= count) {
                i = -1;
                break;
            }
            if (menuItemM386 == c0127.getItem(i)) {
                break;
            }
            i++;
        }
        if (i != -1 && (firstVisiblePosition = (i + headersCount) - listViewM409.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewM409.getChildCount()) {
            return listViewM409.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private void m390(C0128 c0128) {
        C0124 c0124;
        View viewM389;
        int i;
        int i2;
        int i3;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f437);
        C0127 c0127 = new C0127(c0128, layoutInflaterFrom, this.f441, f436);
        if (!mo392() && this.f459) {
            c0127.m419(true);
        } else if (mo392()) {
            c0127.m419(AbstractC0134.m510(c0128));
        }
        int iM511 = AbstractC0134.m511(c0127, null, this.f437, this.f438);
        C0254 c0254M385 = m385();
        c0254M385.mo885(c0127);
        c0254M385.m874(iM511);
        c0254M385.m872(this.f449);
        if (this.f444.size() > 0) {
            List<C0124> list = this.f444;
            c0124 = list.get(list.size() - 1);
            viewM389 = m389(c0124, c0128);
        } else {
            c0124 = null;
            viewM389 = null;
        }
        if (viewM389 != null) {
            c0254M385.m906(false);
            c0254M385.m903(null);
            int iM391 = m391(iM511);
            boolean z = iM391 == 1;
            this.f453 = iM391;
            if (Build.VERSION.SDK_INT >= 26) {
                c0254M385.m870(viewM389);
                i2 = 0;
                i = 0;
            } else {
                int[] iArr = new int[2];
                this.f450.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewM389.getLocationOnScreen(iArr2);
                if ((this.f449 & 7) == 5) {
                    iArr[0] = iArr[0] + this.f450.getWidth();
                    iArr2[0] = iArr2[0] + viewM389.getWidth();
                }
                i = iArr2[0] - iArr[0];
                i2 = iArr2[1] - iArr[1];
            }
            if ((this.f449 & 5) == 5) {
                if (!z) {
                    iM511 = viewM389.getWidth();
                    i3 = i - iM511;
                }
                i3 = i + iM511;
            } else {
                if (z) {
                    iM511 = viewM389.getWidth();
                    i3 = i + iM511;
                }
                i3 = i - iM511;
            }
            c0254M385.m871(i3);
            c0254M385.m879(true);
            c0254M385.m884(i2);
        } else {
            if (this.f455) {
                c0254M385.m871(this.f457);
            }
            if (this.f456) {
                c0254M385.m884(this.f458);
            }
            c0254M385.m886(m513());
        }
        this.f444.add(new C0124(c0254M385, c0128, this.f453));
        c0254M385.mo395();
        ListView listViewMo397 = c0254M385.mo397();
        listViewMo397.setOnKeyListener(this);
        if (c0124 == null && this.f460 && c0128.m479() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(C2791.f7862, (ViewGroup) listViewMo397, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(c0128.m479());
            listViewMo397.addHeaderView(frameLayout, null, false);
            c0254M385.mo395();
        }
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private int m391(int i) {
        List<C0124> list = this.f444;
        ListView listViewM409 = list.get(list.size() - 1).m409();
        int[] iArr = new int[2];
        listViewM409.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f451.getWindowVisibleDisplayFrame(rect);
        return this.f453 == 1 ? (iArr[0] + listViewM409.getWidth()) + i > rect.right ? 0 : 1 : iArr[0] - i < 0 ? 1 : 0;
    }

    @Override // p107.InterfaceC4080
    public void dismiss() {
        int size = this.f444.size();
        if (size > 0) {
            C0124[] c0124Arr = (C0124[]) this.f444.toArray(new C0124[size]);
            for (int i = size - 1; i >= 0; i--) {
                C0124 c0124 = c0124Arr[i];
                if (c0124.f470.mo392()) {
                    c0124.f470.dismiss();
                }
            }
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0124 c0124;
        int size = this.f444.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c0124 = null;
                break;
            }
            c0124 = this.f444.get(i);
            if (!c0124.f470.mo392()) {
                break;
            } else {
                i++;
            }
        }
        if (c0124 != null) {
            c0124.f471.m445(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʻ */
    public void mo368(C0128 c0128, boolean z) {
        int iM387 = m387(c0128);
        if (iM387 < 0) {
            return;
        }
        int i = iM387 + 1;
        if (i < this.f444.size()) {
            this.f444.get(i).f471.m445(false);
        }
        C0124 c0124Remove = this.f444.remove(iM387);
        c0124Remove.f471.m469(this);
        if (this.f454) {
            c0124Remove.f470.m904(null);
            c0124Remove.f470.m868(0);
        }
        c0124Remove.f470.dismiss();
        int size = this.f444.size();
        if (size > 0) {
            this.f453 = this.f444.get(size - 1).f472;
        } else {
            this.f453 = m388();
        }
        if (size != 0) {
            if (z) {
                this.f444.get(0).f471.m445(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC0137.InterfaceC0138 interfaceC0138 = this.f461;
        if (interfaceC0138 != null) {
            interfaceC0138.mo275(c0128, true);
        }
        ViewTreeObserver viewTreeObserver = this.f462;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f462.removeGlobalOnLayoutListener(this.f445);
            }
            this.f462 = null;
        }
        this.f451.removeOnAttachStateChangeListener(this.f446);
        this.f452.onDismiss();
    }

    @Override // p107.InterfaceC4080
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean mo392() {
        return this.f444.size() > 0 && this.f444.get(0).f470.mo392();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public boolean mo393() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public Parcelable mo394() {
        return null;
    }

    @Override // p107.InterfaceC4080
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void mo395() {
        if (mo392()) {
            return;
        }
        Iterator<C0128> it = this.f443.iterator();
        while (it.hasNext()) {
            m390(it.next());
        }
        this.f443.clear();
        View view = this.f450;
        this.f451 = view;
        if (view != null) {
            boolean z = this.f462 == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f462 = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f445);
            }
            this.f451.addOnAttachStateChangeListener(this.f446);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void mo396(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˎ */
    public void mo375(InterfaceC0137.InterfaceC0138 interfaceC0138) {
        this.f461 = interfaceC0138;
    }

    @Override // p107.InterfaceC4080
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public ListView mo397() {
        if (this.f444.isEmpty()) {
            return null;
        }
        return this.f444.get(r0.size() - 1).m409();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˑ */
    public boolean mo377(SubMenuC0144 subMenuC0144) {
        for (C0124 c0124 : this.f444) {
            if (subMenuC0144 == c0124.f471) {
                c0124.m409().requestFocus();
                return true;
            }
        }
        if (!subMenuC0144.hasVisibleItems()) {
            return false;
        }
        mo398(subMenuC0144);
        InterfaceC0137.InterfaceC0138 interfaceC0138 = this.f461;
        if (interfaceC0138 != null) {
            interfaceC0138.mo276(subMenuC0144);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: י */
    public void mo378(boolean z) {
        Iterator<C0124> it = this.f444.iterator();
        while (it.hasNext()) {
            AbstractC0134.m512(it.next().m409().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0134
    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public void mo398(C0128 c0128) {
        c0128.m442(this, this.f437);
        if (mo392()) {
            m390(c0128);
        } else {
            this.f443.add(c0128);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0134
    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    protected boolean mo399() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0134
    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public void mo400(View view) {
        if (this.f450 != view) {
            this.f450 = view;
            this.f449 = C2480.m6577(this.f448, C2377.m6297(view));
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0134
    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public void mo401(boolean z) {
        this.f459 = z;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0134
    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public void mo402(int i) {
        if (this.f448 != i) {
            this.f448 = i;
            this.f449 = C2480.m6577(i, C2377.m6297(this.f450));
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0134
    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public void mo403(int i) {
        this.f455 = true;
        this.f457 = i;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0134
    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public void mo404(PopupWindow.OnDismissListener onDismissListener) {
        this.f452 = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0134
    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public void mo405(boolean z) {
        this.f460 = z;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0134
    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public void mo406(int i) {
        this.f456 = true;
        this.f458 = i;
    }
}
