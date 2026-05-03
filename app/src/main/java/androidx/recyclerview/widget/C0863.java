package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.Map;
import java.util.WeakHashMap;
import p028.C2377;
import p028.C2447;
import p102.C3968;
import p102.C3976;

/* JADX INFO: renamed from: androidx.recyclerview.widget.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0863 extends C2447 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final RecyclerView f3088;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final C0864 f3089;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ˏ$ʻ, reason: contains not printable characters */
    public static class C0864 extends C2447 {

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final C0863 f3090;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private Map<View, C2447> f3091 = new WeakHashMap();

        public C0864(C0863 c0863) {
            this.f3090 = c0863;
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ʻ */
        public boolean mo1775(View view, AccessibilityEvent accessibilityEvent) {
            C2447 c2447 = this.f3091.get(view);
            return c2447 != null ? c2447.mo1775(view, accessibilityEvent) : super.mo1775(view, accessibilityEvent);
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public C3976 mo3338(View view) {
            C2447 c2447 = this.f3091.get(view);
            return c2447 != null ? c2447.mo3338(view) : super.mo3338(view);
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˆ */
        public void mo1608(View view, AccessibilityEvent accessibilityEvent) {
            C2447 c2447 = this.f3091.get(view);
            if (c2447 != null) {
                c2447.mo1608(view, accessibilityEvent);
            } else {
                super.mo1608(view, accessibilityEvent);
            }
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˈ */
        public void mo1609(View view, C3968 c3968) {
            if (this.f3090.m3337() || this.f3090.f3088.getLayoutManager() == null) {
                super.mo1609(view, c3968);
                return;
            }
            this.f3090.f3088.getLayoutManager().m2916(view, c3968);
            C2447 c2447 = this.f3091.get(view);
            if (c2447 != null) {
                c2447.mo1609(view, c3968);
            } else {
                super.mo1609(view, c3968);
            }
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public void mo3339(View view, AccessibilityEvent accessibilityEvent) {
            C2447 c2447 = this.f3091.get(view);
            if (c2447 != null) {
                c2447.mo3339(view, accessibilityEvent);
            } else {
                super.mo3339(view, accessibilityEvent);
            }
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˊ */
        public boolean mo1776(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            C2447 c2447 = this.f3091.get(viewGroup);
            return c2447 != null ? c2447.mo1776(viewGroup, view, accessibilityEvent) : super.mo1776(viewGroup, view, accessibilityEvent);
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˋ */
        public boolean mo1610(View view, int i, Bundle bundle) {
            if (this.f3090.m3337() || this.f3090.f3088.getLayoutManager() == null) {
                return super.mo1610(view, i, bundle);
            }
            C2447 c2447 = this.f3091.get(view);
            if (c2447 != null) {
                if (c2447.mo1610(view, i, bundle)) {
                    return true;
                }
            } else if (super.mo1610(view, i, bundle)) {
                return true;
            }
            return this.f3090.f3088.getLayoutManager().m2927(view, i, bundle);
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public void mo3340(View view, int i) {
            C2447 c2447 = this.f3091.get(view);
            if (c2447 != null) {
                c2447.mo3340(view, i);
            } else {
                super.mo3340(view, i);
            }
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public void mo3341(View view, AccessibilityEvent accessibilityEvent) {
            C2447 c2447 = this.f3091.get(view);
            if (c2447 != null) {
                c2447.mo3341(view, accessibilityEvent);
            } else {
                super.mo3341(view, accessibilityEvent);
            }
        }

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        C2447 m3342(View view) {
            return this.f3091.remove(view);
        }

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        void m3343(View view) {
            C2447 c2447M6354 = C2377.m6354(view);
            if (c2447M6354 == null || c2447M6354 == this) {
                return;
            }
            this.f3091.put(view, c2447M6354);
        }
    }

    public C0863(RecyclerView recyclerView) {
        this.f3088 = recyclerView;
        C2447 c2447M3336 = m3336();
        if (c2447M3336 == null || !(c2447M3336 instanceof C0864)) {
            this.f3089 = new C0864(this);
        } else {
            this.f3089 = (C0864) c2447M3336;
        }
    }

    @Override // p028.C2447
    /* JADX INFO: renamed from: ˆ */
    public void mo1608(View view, AccessibilityEvent accessibilityEvent) {
        super.mo1608(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || m3337()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().mo2574(accessibilityEvent);
        }
    }

    @Override // p028.C2447
    /* JADX INFO: renamed from: ˈ */
    public void mo1609(View view, C3968 c3968) {
        super.mo1609(view, c3968);
        if (m3337() || this.f3088.getLayoutManager() == null) {
            return;
        }
        this.f3088.getLayoutManager().m2915(c3968);
    }

    @Override // p028.C2447
    /* JADX INFO: renamed from: ˋ */
    public boolean mo1610(View view, int i, Bundle bundle) {
        if (super.mo1610(view, i, bundle)) {
            return true;
        }
        if (m3337() || this.f3088.getLayoutManager() == null) {
            return false;
        }
        return this.f3088.getLayoutManager().m2925(i, bundle);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public C2447 m3336() {
        return this.f3089;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    boolean m3337() {
        return this.f3088.m2671();
    }
}
