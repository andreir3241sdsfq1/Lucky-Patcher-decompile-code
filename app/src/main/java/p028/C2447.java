package p028;

import android.os.Build;
import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import p102.C3968;
import p102.C3976;
import p129.C4255;

/* JADX INFO: renamed from: ʼʼ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2447 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final View.AccessibilityDelegate f6697 = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final View.AccessibilityDelegate f6698;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final View.AccessibilityDelegate f6699;

    /* JADX INFO: renamed from: ʼʼ.ʾ$ʻ, reason: contains not printable characters */
    static final class C2448 extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final C2447 f6700;

        C2448(C2447 c2447) {
            this.f6700 = c2447;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f6700.mo1775(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            C3976 c3976Mo3338 = this.f6700.mo3338(view);
            if (c3976Mo3338 != null) {
                return C2405.m6436(c3976Mo3338.m8810());
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f6700.mo1608(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            C3968 c3968M8714 = C3968.m8714(accessibilityNodeInfo);
            c3968M8714.m8751(C2377.m6379(view));
            c3968M8714.m8743(C2377.m6369(view));
            c3968M8714.m8748(C2377.m6362(view));
            c3968M8714.m8759(C2377.m6351(view));
            this.f6700.mo1609(view, c3968M8714);
            c3968M8714.m8769(accessibilityNodeInfo.getText(), view);
            List<C3968.C3969> listM6530 = C2447.m6530(view);
            for (int i = 0; i < listM6530.size(); i++) {
                c3968M8714.m8756(listM6530.get(i));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f6700.mo3339(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f6700.mo1776(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            return this.f6700.mo1610(view, i, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i) {
            this.f6700.mo3340(view, i);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f6700.mo3341(view, accessibilityEvent);
        }
    }

    public C2447() {
        this(f6697);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static List<C3968.C3969> m6530(View view) {
        List<C3968.C3969> list = (List) view.getTag(C4255.f11648);
        return list == null ? Collections.emptyList() : list;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private boolean m6531(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpanArrM8723 = C3968.m8723(view.createAccessibilityNodeInfo().getText());
            for (int i = 0; clickableSpanArrM8723 != null && i < clickableSpanArrM8723.length; i++) {
                if (clickableSpan.equals(clickableSpanArrM8723[i])) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean m6532(int i, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(C4255.f11630);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!m6531(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    /* JADX INFO: renamed from: ʻ */
    public boolean mo1775(View view, AccessibilityEvent accessibilityEvent) {
        return this.f6698.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: ʼ */
    public C3976 mo3338(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider;
        if (Build.VERSION.SDK_INT < 16 || (accessibilityNodeProvider = this.f6698.getAccessibilityNodeProvider(view)) == null) {
            return null;
        }
        return new C3976(accessibilityNodeProvider);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    View.AccessibilityDelegate m6533() {
        return this.f6699;
    }

    /* JADX INFO: renamed from: ˆ */
    public void mo1608(View view, AccessibilityEvent accessibilityEvent) {
        this.f6698.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: ˈ */
    public void mo1609(View view, C3968 c3968) {
        this.f6698.onInitializeAccessibilityNodeInfo(view, c3968.m8763());
    }

    /* JADX INFO: renamed from: ˉ */
    public void mo3339(View view, AccessibilityEvent accessibilityEvent) {
        this.f6698.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: ˊ */
    public boolean mo1776(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f6698.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: ˋ */
    public boolean mo1610(View view, int i, Bundle bundle) {
        List<C3968.C3969> listM6530 = m6530(view);
        boolean zPerformAccessibilityAction = false;
        int i2 = 0;
        while (true) {
            if (i2 >= listM6530.size()) {
                break;
            }
            C3968.C3969 c3969 = listM6530.get(i2);
            if (c3969.m8796() == i) {
                zPerformAccessibilityAction = c3969.m8798(view, bundle);
                break;
            }
            i2++;
        }
        if (!zPerformAccessibilityAction && Build.VERSION.SDK_INT >= 16) {
            zPerformAccessibilityAction = this.f6698.performAccessibilityAction(view, i, bundle);
        }
        return (zPerformAccessibilityAction || i != C4255.f11619) ? zPerformAccessibilityAction : m6532(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    /* JADX INFO: renamed from: ˏ */
    public void mo3340(View view, int i) {
        this.f6698.sendAccessibilityEvent(view, i);
    }

    /* JADX INFO: renamed from: ˑ */
    public void mo3341(View view, AccessibilityEvent accessibilityEvent) {
        this.f6698.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C2447(View.AccessibilityDelegate accessibilityDelegate) {
        this.f6698 = accessibilityDelegate;
        this.f6699 = new C2448(this);
    }
}
