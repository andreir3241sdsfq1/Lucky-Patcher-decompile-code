package p102;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ʿʿ.ʻˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3976 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Object f10859;

    /* JADX INFO: renamed from: ʿʿ.ʻˈ$ʻ, reason: contains not printable characters */
    static class C3977 extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final C3976 f10860;

        C3977(C3976 c3976) {
            this.f10860 = c3976;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            C3968 c3968Mo8807 = this.f10860.mo8807(i);
            if (c3968Mo8807 == null) {
                return null;
            }
            return c3968Mo8807.m8763();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            List<C3968> listM8808 = this.f10860.m8808(str, i);
            if (listM8808 == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listM8808.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(listM8808.get(i2).m8763());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            return this.f10860.mo8811(i, i2, bundle);
        }
    }

    /* JADX INFO: renamed from: ʿʿ.ʻˈ$ʼ, reason: contains not printable characters */
    static class C3978 extends C3977 {
        C3978(C3976 c3976) {
            super(c3976);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i) {
            C3968 c3968Mo8809 = this.f10860.mo8809(i);
            if (c3968Mo8809 == null) {
                return null;
            }
            return c3968Mo8809.m8763();
        }
    }

    /* JADX INFO: renamed from: ʿʿ.ʻˈ$ʽ, reason: contains not printable characters */
    static class C3979 extends C3978 {
        C3979(C3976 c3976) {
            super(c3976);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f10860.m8806(i, C3968.m8714(accessibilityNodeInfo), str, bundle);
        }
    }

    public C3976() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            this.f10859 = new C3979(this);
            return;
        }
        if (i >= 19) {
            this.f10859 = new C3978(this);
        } else if (i >= 16) {
            this.f10859 = new C3977(this);
        } else {
            this.f10859 = null;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public C3968 mo8807(int i) {
        return null;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public List<C3968> m8808(String str, int i) {
        return null;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public C3968 mo8809(int i) {
        return null;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public Object m8810() {
        return this.f10859;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public boolean mo8811(int i, int i2, Bundle bundle) {
        return false;
    }

    public C3976(Object obj) {
        this.f10859 = obj;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8806(int i, C3968 c3968, String str, Bundle bundle) {
    }
}
