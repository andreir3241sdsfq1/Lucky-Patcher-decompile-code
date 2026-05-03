package p108;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.util.ArrayList;
import java.util.List;
import org.jf.dexlib2.Opcode;
import p028.C2377;
import p028.C2415;
import p028.C2447;
import p102.C3968;
import p102.C3976;
import p102.C3983;
import p108.C4086;
import p115.C4143;

/* JADX INFO: renamed from: ˉˉ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4082 extends C2447 {

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private static final Rect f10995 = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private static final C4086.InterfaceC4087<C3968> f10996 = new C4083();

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private static final C4086.InterfaceC4088<C4143<C3968>, C3968> f10997 = new C4084();

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final AccessibilityManager f11002;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final View f11003;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private C4085 f11004;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final Rect f10998 = new Rect();

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final Rect f10999 = new Rect();

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final Rect f11000 = new Rect();

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final int[] f11001 = new int[2];

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    int f11005 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    int f11006 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private int f11007 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: ˉˉ.ʻ$ʻ, reason: contains not printable characters */
    static class C4083 implements C4086.InterfaceC4087<C3968> {
        C4083() {
        }

        @Override // p108.C4086.InterfaceC4087
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo8963(C3968 c3968, Rect rect) {
            c3968.m8777(rect);
        }
    }

    /* JADX INFO: renamed from: ˉˉ.ʻ$ʼ, reason: contains not printable characters */
    static class C4084 implements C4086.InterfaceC4088<C4143<C3968>, C3968> {
        C4084() {
        }

        @Override // p108.C4086.InterfaceC4088
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C3968 mo8966(C4143<C3968> c4143, int i) {
            return c4143.m9180(i);
        }

        @Override // p108.C4086.InterfaceC4088
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo8965(C4143<C3968> c4143) {
            return c4143.m9179();
        }
    }

    /* JADX INFO: renamed from: ˉˉ.ʻ$ʽ, reason: contains not printable characters */
    private class C4085 extends C3976 {
        C4085() {
        }

        @Override // p102.C3976
        /* JADX INFO: renamed from: ʼ */
        public C3968 mo8807(int i) {
            return C3968.m8722(AbstractC4082.this.m8956(i));
        }

        @Override // p102.C3976
        /* JADX INFO: renamed from: ʾ */
        public C3968 mo8809(int i) {
            int i2 = i == 2 ? AbstractC4082.this.f11005 : AbstractC4082.this.f11006;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return mo8807(i2);
        }

        @Override // p102.C3976
        /* JADX INFO: renamed from: ˆ */
        public boolean mo8811(int i, int i2, Bundle bundle) {
            return AbstractC4082.this.m8954(i, i2, bundle);
        }
    }

    public AbstractC4082(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f11003 = view;
        this.f11002 = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (C2377.m6365(view) == 0) {
            C2377.m6326(view, 1);
        }
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private boolean m8934(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f11003.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f11003.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private static Rect m8935(View view, int i, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i == 17) {
            rect.set(width, 0, width, height);
        } else if (i == 33) {
            rect.set(0, height, width, height);
        } else if (i == 66) {
            rect.set(-1, 0, -1, height);
        } else {
            if (i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect.set(0, -1, width, -1);
        }
        return rect;
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private boolean m8936(int i, Rect rect) {
        C3968 c3968;
        C4143<C3968> c4143M8949 = m8949();
        int i2 = this.f11006;
        C3968 c3968M9174 = i2 == Integer.MIN_VALUE ? null : c4143M8949.m9174(i2);
        if (i == 1 || i == 2) {
            c3968 = (C3968) C4086.m8972(c4143M8949, f10997, f10996, c3968M9174, i, C2377.m6297(this.f11003) == 1, false);
        } else {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i3 = this.f11006;
            if (i3 != Integer.MIN_VALUE) {
                m8950(i3, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                m8935(this.f11003, i, rect2);
            }
            c3968 = (C3968) C4086.m8971(c4143M8949, f10997, f10996, c3968M9174, rect2, i);
        }
        return m8958(c3968 != null ? c4143M8949.m9177(c4143M8949.m9176(c3968)) : Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private static int m8937(int i) {
        if (i == 19) {
            return 33;
        }
        if (i != 21) {
            return i != 22 ? 130 : 66;
        }
        return 17;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private boolean m8938(int i) {
        if (this.f11005 != i) {
            return false;
        }
        this.f11005 = Integer.MIN_VALUE;
        this.f11003.invalidate();
        m8960(i, 65536);
        return true;
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    private boolean m8939(int i, Bundle bundle) {
        return C2377.m6304(this.f11003, i, bundle);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private boolean m8940() {
        int i = this.f11006;
        return i != Integer.MIN_VALUE && mo3954(i, 16, null);
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private AccessibilityEvent m8941(int i, int i2) {
        return i != -1 ? m8942(i, i2) : m8943(i2);
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private AccessibilityEvent m8942(int i, int i2) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        C3968 c3968M8956 = m8956(i);
        accessibilityEventObtain.getText().add(c3968M8956.m8792());
        accessibilityEventObtain.setContentDescription(c3968M8956.m8785());
        accessibilityEventObtain.setScrollable(c3968M8956.m8772());
        accessibilityEventObtain.setPassword(c3968M8956.m8770());
        accessibilityEventObtain.setEnabled(c3968M8956.m8758());
        accessibilityEventObtain.setChecked(c3968M8956.m8731());
        m8953(i, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(c3968M8956.m8782());
        C3983.m8817(accessibilityEventObtain, this.f11003, i);
        accessibilityEventObtain.setPackageName(this.f11003.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private AccessibilityEvent m8943(int i) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i);
        this.f11003.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private boolean m8944(int i) {
        int i2;
        if (!this.f11002.isEnabled() || !this.f11002.isTouchExplorationEnabled() || (i2 = this.f11005) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            m8938(i2);
        }
        this.f11005 = i;
        this.f11003.invalidate();
        m8960(i, 32768);
        return true;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private C3968 m8945(int i) {
        C3968 c3968M8721 = C3968.m8721();
        c3968M8721.m8739(true);
        c3968M8721.m8741(true);
        c3968M8721.m8734("android.view.View");
        Rect rect = f10995;
        c3968M8721.m8783(rect);
        c3968M8721.m8794(rect);
        c3968M8721.m8749(this.f11003);
        mo3957(i, c3968M8721);
        if (c3968M8721.m8792() == null && c3968M8721.m8785() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        c3968M8721.m8777(this.f10999);
        if (this.f10999.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iM8776 = c3968M8721.m8776();
        if ((iM8776 & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iM8776 & Opcode.VOLATILE_FIELD_ACCESSOR) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        c3968M8721.m8747(this.f11003.getContext().getPackageName());
        c3968M8721.m8757(this.f11003, i);
        if (this.f11005 == i) {
            c3968M8721.m8791(true);
            c3968M8721.m8730(Opcode.VOLATILE_FIELD_ACCESSOR);
        } else {
            c3968M8721.m8791(false);
            c3968M8721.m8730(64);
        }
        boolean z = this.f11006 == i;
        if (z) {
            c3968M8721.m8730(2);
        } else if (c3968M8721.m8768()) {
            c3968M8721.m8730(1);
        }
        c3968M8721.m8742(z);
        this.f11003.getLocationOnScreen(this.f11001);
        c3968M8721.m8778(this.f10998);
        if (this.f10998.equals(rect)) {
            c3968M8721.m8777(this.f10998);
            if (c3968M8721.f10812 != -1) {
                C3968 c3968M87212 = C3968.m8721();
                for (int i2 = c3968M8721.f10812; i2 != -1; i2 = c3968M87212.f10812) {
                    c3968M87212.m8750(this.f11003, -1);
                    c3968M87212.m8783(f10995);
                    mo3957(i2, c3968M87212);
                    c3968M87212.m8777(this.f10999);
                    Rect rect2 = this.f10998;
                    Rect rect3 = this.f10999;
                    rect2.offset(rect3.left, rect3.top);
                }
                c3968M87212.m8779();
            }
            this.f10998.offset(this.f11001[0] - this.f11003.getScrollX(), this.f11001[1] - this.f11003.getScrollY());
        }
        if (this.f11003.getLocalVisibleRect(this.f11000)) {
            this.f11000.offset(this.f11001[0] - this.f11003.getScrollX(), this.f11001[1] - this.f11003.getScrollY());
            if (this.f10998.intersect(this.f11000)) {
                c3968M8721.m8794(this.f10998);
                if (m8934(this.f10998)) {
                    c3968M8721.m8762(true);
                }
            }
        }
        return c3968M8721;
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private boolean m8946(int i, int i2, Bundle bundle) {
        return i2 != 1 ? i2 != 2 ? i2 != 64 ? i2 != 128 ? mo3954(i, i2, bundle) : m8938(i) : m8944(i) : m8955(i) : m8958(i);
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private C3968 m8947() {
        C3968 c3968M8719 = C3968.m8719(this.f11003);
        C2377.m6302(this.f11003, c3968M8719);
        ArrayList arrayList = new ArrayList();
        mo3953(arrayList);
        if (c3968M8719.m8780() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            c3968M8719.m8766(this.f11003, ((Integer) arrayList.get(i)).intValue());
        }
        return c3968M8719;
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    private void m8948(int i) {
        int i2 = this.f11007;
        if (i2 == i) {
            return;
        }
        this.f11007 = i;
        m8960(i, Opcode.VOLATILE_FIELD_ACCESSOR);
        m8960(i2, 256);
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private C4143<C3968> m8949() {
        ArrayList arrayList = new ArrayList();
        mo3953(arrayList);
        C4143<C3968> c4143 = new C4143<>();
        for (int i = 0; i < arrayList.size(); i++) {
            c4143.m9178(i, m8945(i));
        }
        return c4143;
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private void m8950(int i, Rect rect) {
        m8956(i).m8777(rect);
    }

    /* JADX INFO: renamed from: ʻʻ */
    protected abstract void mo3953(List<Integer> list);

    @Override // p028.C2447
    /* JADX INFO: renamed from: ʼ */
    public C3976 mo3338(View view) {
        if (this.f11004 == null) {
            this.f11004 = new C4085();
        }
        return this.f11004;
    }

    @Override // p028.C2447
    /* JADX INFO: renamed from: ˆ */
    public void mo1608(View view, AccessibilityEvent accessibilityEvent) {
        super.mo1608(view, accessibilityEvent);
        m8952(accessibilityEvent);
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public final void m8951(boolean z, int i, Rect rect) {
        int i2 = this.f11006;
        if (i2 != Integer.MIN_VALUE) {
            m8955(i2);
        }
        if (z) {
            m8936(i, rect);
        }
    }

    @Override // p028.C2447
    /* JADX INFO: renamed from: ˈ */
    public void mo1609(View view, C3968 c3968) {
        super.mo1609(view, c3968);
        mo3955(c3968);
    }

    /* JADX INFO: renamed from: ˉˉ */
    protected abstract boolean mo3954(int i, int i2, Bundle bundle);

    /* JADX INFO: renamed from: ˏˏ */
    protected abstract void mo3957(int i, C3968 c3968);

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    boolean m8954(int i, int i2, Bundle bundle) {
        return i != -1 ? m8946(i, i2, bundle) : m8939(i2, bundle);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public final boolean m8955(int i) {
        if (this.f11006 != i) {
            return false;
        }
        this.f11006 = Integer.MIN_VALUE;
        mo3956(i, false);
        m8960(i, 8);
        return true;
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    C3968 m8956(int i) {
        return i == -1 ? m8947() : m8945(i);
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public final int m8957() {
        return this.f11006;
    }

    /* JADX INFO: renamed from: ᴵᴵ */
    protected abstract int mo3958(float f, float f2);

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    public final boolean m8958(int i) {
        int i2;
        if ((!this.f11003.isFocused() && !this.f11003.requestFocus()) || (i2 = this.f11006) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            m8955(i2);
        }
        this.f11006 = i;
        mo3956(i, true);
        m8960(i, 8);
        return true;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public final boolean m8959(MotionEvent motionEvent) {
        if (!this.f11002.isEnabled() || !this.f11002.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iMo3958 = mo3958(motionEvent.getX(), motionEvent.getY());
            m8948(iMo3958);
            return iMo3958 != Integer.MIN_VALUE;
        }
        if (action != 10 || this.f11007 == Integer.MIN_VALUE) {
            return false;
        }
        m8948(Integer.MIN_VALUE);
        return true;
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    public final boolean m8960(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.f11002.isEnabled() || (parent = this.f11003.getParent()) == null) {
            return false;
        }
        return C2415.m6456(parent, this.f11003, m8941(i, i2));
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public final boolean m8961(KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 61) {
            if (keyEvent.hasNoModifiers()) {
                return m8936(2, null);
            }
            if (keyEvent.hasModifiers(1)) {
                return m8936(1, null);
            }
            return false;
        }
        if (keyCode != 66) {
            switch (keyCode) {
                case 19:
                case 20:
                case 21:
                case 22:
                    if (!keyEvent.hasNoModifiers()) {
                        return false;
                    }
                    int iM8937 = m8937(keyCode);
                    int repeatCount = keyEvent.getRepeatCount() + 1;
                    boolean z = false;
                    while (i < repeatCount && m8936(iM8937, null)) {
                        i++;
                        z = true;
                    }
                    return z;
                case 23:
                    break;
                default:
                    return false;
            }
        }
        if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
            return false;
        }
        m8940();
        return true;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public final int m8962() {
        return this.f11005;
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    protected void m8952(AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: ˊˊ */
    protected void mo3955(C3968 c3968) {
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    protected void m8953(int i, AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: ˎˎ */
    protected void mo3956(int i, boolean z) {
    }
}
