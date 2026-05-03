package p102;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.lingala.zip4j.util.InternalZipConstants;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import p102.InterfaceC3984;
import p126.C4219;
import p129.C4255;

/* JADX INFO: renamed from: ʿʿ.ʻʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3968 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static int f10810;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final AccessibilityNodeInfo f10811;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public int f10812 = -1;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f10813 = -1;

    /* JADX INFO: renamed from: ʿʿ.ʻʼ$ʻ, reason: contains not printable characters */
    public static class C3969 {

        /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
        public static final C3969 f10814;

        /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
        public static final C3969 f10815;

        /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
        public static final C3969 f10816;

        /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
        public static final C3969 f10817;

        /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
        public static final C3969 f10819;

        /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
        public static final C3969 f10821;

        /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
        public static final C3969 f10823;

        /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
        public static final C3969 f10825;

        /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
        public static final C3969 f10827;

        /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
        public static final C3969 f10829;

        /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
        public static final C3969 f10831;

        /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
        public static final C3969 f10833;

        /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
        public static final C3969 f10835;

        /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
        public static final C3969 f10838;

        /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
        public static final C3969 f10841;

        /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
        public static final C3969 f10843;

        /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
        public static final C3969 f10846;

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final Object f10853;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final int f10854;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final Class<? extends InterfaceC3984.AbstractC3985> f10855;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        protected final InterfaceC3984 f10856;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public static final C3969 f10818 = new C3969(1, null);

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public static final C3969 f10820 = new C3969(2, null);

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public static final C3969 f10822 = new C3969(4, null);

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public static final C3969 f10824 = new C3969(8, null);

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public static final C3969 f10826 = new C3969(16, null);

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public static final C3969 f10828 = new C3969(32, null);

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public static final C3969 f10830 = new C3969(64, null);

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public static final C3969 f10832 = new C3969(Opcode.VOLATILE_FIELD_ACCESSOR, null);

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public static final C3969 f10834 = new C3969(256, (CharSequence) null, (Class<? extends InterfaceC3984.AbstractC3985>) InterfaceC3984.C3986.class);

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        public static final C3969 f10836 = new C3969(Opcode.JUMBO_OPCODE, (CharSequence) null, (Class<? extends InterfaceC3984.AbstractC3985>) InterfaceC3984.C3986.class);

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        public static final C3969 f10837 = new C3969(1024, (CharSequence) null, (Class<? extends InterfaceC3984.AbstractC3985>) InterfaceC3984.C3987.class);

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        public static final C3969 f10839 = new C3969(InternalZipConstants.UFT8_NAMES_FLAG, (CharSequence) null, (Class<? extends InterfaceC3984.AbstractC3985>) InterfaceC3984.C3987.class);

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        public static final C3969 f10840 = new C3969(4096, null);

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        public static final C3969 f10842 = new C3969(ItemType.CLASS_DATA_ITEM, null);

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        public static final C3969 f10844 = new C3969(16384, null);

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        public static final C3969 f10845 = new C3969(32768, null);

        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        public static final C3969 f10847 = new C3969(65536, null);

        /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
        public static final C3969 f10848 = new C3969(131072, (CharSequence) null, (Class<? extends InterfaceC3984.AbstractC3985>) InterfaceC3984.C3991.class);

        /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
        public static final C3969 f10849 = new C3969(262144, null);

        /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
        public static final C3969 f10850 = new C3969(524288, null);

        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        public static final C3969 f10851 = new C3969(1048576, null);

        /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
        public static final C3969 f10852 = new C3969(2097152, (CharSequence) null, (Class<? extends InterfaceC3984.AbstractC3985>) InterfaceC3984.C3992.class);

        static {
            int i = Build.VERSION.SDK_INT;
            f10841 = new C3969(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null, R.id.accessibilityActionShowOnScreen, null, null, null);
            f10843 = new C3969(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null, R.id.accessibilityActionScrollToPosition, null, null, InterfaceC3984.C3989.class);
            f10814 = new C3969(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null, R.id.accessibilityActionScrollUp, null, null, null);
            f10816 = new C3969(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null, R.id.accessibilityActionScrollLeft, null, null, null);
            f10815 = new C3969(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null, R.id.accessibilityActionScrollDown, null, null, null);
            f10819 = new C3969(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null, R.id.accessibilityActionScrollRight, null, null, null);
            f10817 = new C3969(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            f10838 = new C3969(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
            f10821 = new C3969(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            f10825 = new C3969(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
            f10823 = new C3969(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null, R.id.accessibilityActionContextClick, null, null, null);
            f10829 = new C3969(i >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, R.id.accessibilityActionSetProgress, null, null, InterfaceC3984.C3990.class);
            f10827 = new C3969(i >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, InterfaceC3984.C3988.class);
            f10833 = new C3969(i >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            f10831 = new C3969(i >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
            f10835 = new C3969(i >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            f10846 = new C3969(i >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        }

        public C3969(int i, CharSequence charSequence) {
            this(null, i, charSequence, null, null);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof C3969)) {
                return false;
            }
            C3969 c3969 = (C3969) obj;
            Object obj2 = this.f10853;
            return obj2 == null ? c3969.f10853 == null : obj2.equals(c3969.f10853);
        }

        public int hashCode() {
            Object obj = this.f10853;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public C3969 m8795(CharSequence charSequence, InterfaceC3984 interfaceC3984) {
            return new C3969(null, this.f10854, charSequence, interfaceC3984, this.f10855);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public int m8796() {
            if (Build.VERSION.SDK_INT >= 21) {
                return C4011.m8838(this.f10853).getId();
            }
            return 0;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public CharSequence m8797() {
            if (Build.VERSION.SDK_INT >= 21) {
                return C4011.m8838(this.f10853).getLabel();
            }
            return null;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public boolean m8798(View view, Bundle bundle) {
            if (this.f10856 == null) {
                return false;
            }
            Class<? extends InterfaceC3984.AbstractC3985> cls = this.f10855;
            InterfaceC3984.AbstractC3985 abstractC3985 = null;
            if (cls != null) {
                try {
                    InterfaceC3984.AbstractC3985 abstractC3985NewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                    try {
                        abstractC3985NewInstance.m8818(bundle);
                        abstractC3985 = abstractC3985NewInstance;
                    } catch (Exception e) {
                        e = e;
                        abstractC3985 = abstractC3985NewInstance;
                        Class<? extends InterfaceC3984.AbstractC3985> cls2 = this.f10855;
                        Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e);
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
            return this.f10856.mo3652(view, abstractC3985);
        }

        public C3969(int i, CharSequence charSequence, InterfaceC3984 interfaceC3984) {
            this(null, i, charSequence, interfaceC3984, null);
        }

        C3969(Object obj) {
            this(obj, 0, null, null, null);
        }

        private C3969(int i, CharSequence charSequence, Class<? extends InterfaceC3984.AbstractC3985> cls) {
            this(null, i, charSequence, null, cls);
        }

        C3969(Object obj, int i, CharSequence charSequence, InterfaceC3984 interfaceC3984, Class<? extends InterfaceC3984.AbstractC3985> cls) {
            this.f10854 = i;
            this.f10856 = interfaceC3984;
            if (Build.VERSION.SDK_INT >= 21 && obj == null) {
                this.f10853 = new AccessibilityNodeInfo.AccessibilityAction(i, charSequence);
            } else {
                this.f10853 = obj;
            }
            this.f10855 = cls;
        }
    }

    /* JADX INFO: renamed from: ʿʿ.ʻʼ$ʼ, reason: contains not printable characters */
    public static class C3970 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final Object f10857;

        C3970(Object obj) {
            this.f10857 = obj;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static C3970 m8799(int i, int i2, boolean z) {
            return Build.VERSION.SDK_INT >= 19 ? new C3970(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z)) : new C3970(null);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public static C3970 m8800(int i, int i2, boolean z, int i3) {
            int i4 = Build.VERSION.SDK_INT;
            return i4 >= 21 ? new C3970(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z, i3)) : i4 >= 19 ? new C3970(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z)) : new C3970(null);
        }
    }

    /* JADX INFO: renamed from: ʿʿ.ʻʼ$ʽ, reason: contains not printable characters */
    public static class C3971 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final Object f10858;

        C3971(Object obj) {
            this.f10858 = obj;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static C3971 m8801(int i, int i2, int i3, int i4, boolean z, boolean z2) {
            int i5 = Build.VERSION.SDK_INT;
            return i5 >= 21 ? new C3971(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z, z2)) : i5 >= 19 ? new C3971(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z)) : new C3971(null);
        }
    }

    private C3968(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f10811 = accessibilityNodeInfo;
    }

    /* JADX INFO: renamed from: ʼˉ, reason: contains not printable characters */
    public static C3968 m8714(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new C3968(accessibilityNodeInfo);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private void m8715(ClickableSpan clickableSpan, Spanned spanned, int i) {
        m8717("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        m8717("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        m8717("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        m8717("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private void m8716() {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f10811.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            this.f10811.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            this.f10811.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            this.f10811.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private List<Integer> m8717(String str) {
        if (Build.VERSION.SDK_INT < 19) {
            return new ArrayList();
        }
        ArrayList<Integer> integerArrayList = this.f10811.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f10811.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m8718(int i) {
        if (i == 1) {
            return "ACTION_FOCUS";
        }
        if (i == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case Opcode.VOLATILE_FIELD_ACCESSOR /* 128 */:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case Opcode.JUMBO_OPCODE /* 512 */:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case InternalZipConstants.UFT8_NAMES_FLAG /* 2048 */:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case ItemType.CLASS_DATA_ITEM /* 8192 */:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionImeEnter:
                return "ACTION_IME_ENTER";
            default:
                switch (i) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                return "ACTION_UNKNOWN";
                        }
                }
        }
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    public static C3968 m8719(View view) {
        return m8714(AccessibilityNodeInfo.obtain(view));
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean m8720(int i) {
        Bundle bundleM8787 = m8787();
        return bundleM8787 != null && (bundleM8787.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i) == i;
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    public static C3968 m8721() {
        return m8714(AccessibilityNodeInfo.obtain());
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    public static C3968 m8722(C3968 c3968) {
        return m8714(AccessibilityNodeInfo.obtain(c3968.f10811));
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public static ClickableSpan[] m8723(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private SparseArray<WeakReference<ClickableSpan>> m8724(View view) {
        SparseArray<WeakReference<ClickableSpan>> sparseArrayM8726 = m8726(view);
        if (sparseArrayM8726 != null) {
            return sparseArrayM8726;
        }
        SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
        view.setTag(C4255.f11630, sparseArray);
        return sparseArray;
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private void m8725(View view) {
        SparseArray<WeakReference<ClickableSpan>> sparseArrayM8726 = m8726(view);
        if (sparseArrayM8726 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < sparseArrayM8726.size(); i++) {
                if (sparseArrayM8726.valueAt(i).get() == null) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                sparseArrayM8726.remove(((Integer) arrayList.get(i2)).intValue());
            }
        }
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private SparseArray<WeakReference<ClickableSpan>> m8726(View view) {
        return (SparseArray) view.getTag(C4255.f11630);
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    private void m8727(int i, boolean z) {
        Bundle bundleM8787 = m8787();
        if (bundleM8787 != null) {
            int i2 = bundleM8787.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (i ^ (-1));
            if (!z) {
                i = 0;
            }
            bundleM8787.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i | i2);
        }
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private boolean m8728() {
        return !m8717("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private int m8729(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i = 0; i < sparseArray.size(); i++) {
                if (clickableSpan.equals(sparseArray.valueAt(i).get())) {
                    return sparseArray.keyAt(i);
                }
            }
        }
        int i2 = f10810;
        f10810 = i2 + 1;
        return i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3968)) {
            return false;
        }
        C3968 c3968 = (C3968) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f10811;
        if (accessibilityNodeInfo == null) {
            if (c3968.f10811 != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(c3968.f10811)) {
            return false;
        }
        return this.f10813 == c3968.f10813 && this.f10812 == c3968.f10812;
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f10811;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        m8777(rect);
        sb.append("; boundsInParent: " + rect);
        m8778(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(m8790());
        sb.append("; className: ");
        sb.append(m8782());
        sb.append("; text: ");
        sb.append(m8792());
        sb.append("; contentDescription: ");
        sb.append(m8785());
        sb.append("; viewId: ");
        sb.append(m8793());
        sb.append("; checkable: ");
        sb.append(m8786());
        sb.append("; checked: ");
        sb.append(m8731());
        sb.append("; focusable: ");
        sb.append(m8768());
        sb.append("; focused: ");
        sb.append(m8767());
        sb.append("; selected: ");
        sb.append(m8771());
        sb.append("; clickable: ");
        sb.append(m8765());
        sb.append("; longClickable: ");
        sb.append(m8781());
        sb.append("; enabled: ");
        sb.append(m8758());
        sb.append("; password: ");
        sb.append(m8770());
        sb.append("; scrollable: " + m8772());
        sb.append("; [");
        if (Build.VERSION.SDK_INT >= 21) {
            List<C3969> listM8773 = m8773();
            for (int i = 0; i < listM8773.size(); i++) {
                C3969 c3969 = listM8773.get(i);
                String strM8718 = m8718(c3969.m8796());
                if (strM8718.equals("ACTION_UNKNOWN") && c3969.m8797() != null) {
                    strM8718 = c3969.m8797().toString();
                }
                sb.append(strM8718);
                if (i != listM8773.size() - 1) {
                    sb.append(", ");
                }
            }
        } else {
            int iM8776 = m8776();
            while (iM8776 != 0) {
                int iNumberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(iM8776);
                iM8776 &= iNumberOfTrailingZeros ^ (-1);
                sb.append(m8718(iNumberOfTrailingZeros));
                if (iM8776 != 0) {
                    sb.append(", ");
                }
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8730(int i) {
        this.f10811.addAction(i);
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public boolean m8731() {
        return this.f10811.isChecked();
    }

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    public void m8732(boolean z) {
        this.f10811.setCheckable(z);
    }

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    public void m8733(boolean z) {
        this.f10811.setChecked(z);
    }

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    public void m8734(CharSequence charSequence) {
        this.f10811.setClassName(charSequence);
    }

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    public void m8735(boolean z) {
        this.f10811.setClickable(z);
    }

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    public void m8736(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f10811.setCollectionInfo(obj == null ? null : C4019.m8846(((C3970) obj).f10857));
        }
    }

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    public void m8737(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f10811.setCollectionItemInfo(obj == null ? null : C4040.m8867(((C3971) obj).f10858));
        }
    }

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    public void m8738(CharSequence charSequence) {
        this.f10811.setContentDescription(charSequence);
    }

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    public void m8739(boolean z) {
        this.f10811.setEnabled(z);
    }

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    public void m8740(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f10811.setError(charSequence);
        }
    }

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    public void m8741(boolean z) {
        this.f10811.setFocusable(z);
    }

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    public void m8742(boolean z) {
        this.f10811.setFocused(z);
    }

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    public void m8743(boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f10811.setHeading(z);
        } else {
            m8727(2, z);
        }
    }

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    public void m8744(CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            this.f10811.setHintText(charSequence);
        } else if (i >= 19) {
            this.f10811.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    public void m8745(boolean z) {
        this.f10811.setLongClickable(z);
    }

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    public void m8746(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f10811.setMaxTextLength(i);
        }
    }

    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    public void m8747(CharSequence charSequence) {
        this.f10811.setPackageName(charSequence);
    }

    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    public void m8748(CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            this.f10811.setPaneTitle(charSequence);
        } else if (i >= 19) {
            this.f10811.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    public void m8749(View view) {
        this.f10812 = -1;
        this.f10811.setParent(view);
    }

    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    public void m8750(View view, int i) {
        this.f10812 = i;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f10811.setParent(view, i);
        }
    }

    /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
    public void m8751(boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f10811.setScreenReaderFocusable(z);
        } else {
            m8727(1, z);
        }
    }

    /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
    public void m8752(boolean z) {
        this.f10811.setScrollable(z);
    }

    /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
    public void m8753(boolean z) {
        this.f10811.setSelected(z);
    }

    /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
    public void m8754(boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f10811.setShowingHintText(z);
        } else {
            m8727(4, z);
        }
    }

    /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
    public void m8755(View view) {
        this.f10813 = -1;
        this.f10811.setSource(view);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m8756(C3969 c3969) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f10811.addAction(C4011.m8838(c3969.f10853));
        }
    }

    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    public void m8757(View view, int i) {
        this.f10813 = i;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f10811.setSource(view, i);
        }
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public boolean m8758() {
        return this.f10811.isEnabled();
    }

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    public void m8759(CharSequence charSequence) {
        if (C4219.m9495()) {
            this.f10811.setStateDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 19) {
            this.f10811.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    public void m8760(CharSequence charSequence) {
        this.f10811.setText(charSequence);
    }

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    public void m8761(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f10811.setTraversalAfter(view);
        }
    }

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    public void m8762(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f10811.setVisibleToUser(z);
        }
    }

    /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
    public AccessibilityNodeInfo m8763() {
        return this.f10811;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m8764(View view) {
        this.f10811.addChild(view);
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public boolean m8765() {
        return this.f10811.isClickable();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m8766(View view, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f10811.addChild(view, i);
        }
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public boolean m8767() {
        return this.f10811.isFocused();
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public boolean m8768() {
        return this.f10811.isFocusable();
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m8769(CharSequence charSequence, View view) {
        int i = Build.VERSION.SDK_INT;
        if (i < 19 || i >= 26) {
            return;
        }
        m8716();
        m8725(view);
        ClickableSpan[] clickableSpanArrM8723 = m8723(charSequence);
        if (clickableSpanArrM8723 == null || clickableSpanArrM8723.length <= 0) {
            return;
        }
        m8787().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", C4255.f11619);
        SparseArray<WeakReference<ClickableSpan>> sparseArrayM8724 = m8724(view);
        for (int i2 = 0; i2 < clickableSpanArrM8723.length; i2++) {
            int iM8729 = m8729(clickableSpanArrM8723[i2], sparseArrayM8724);
            sparseArrayM8724.put(iM8729, new WeakReference<>(clickableSpanArrM8723[i2]));
            m8715(clickableSpanArrM8723[i2], (Spanned) charSequence, iM8729);
        }
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public boolean m8770() {
        return this.f10811.isPassword();
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public boolean m8771() {
        return this.f10811.isSelected();
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public boolean m8772() {
        return this.f10811.isScrollable();
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public List<C3969> m8773() {
        List actionList = Build.VERSION.SDK_INT >= 21 ? this.f10811.getActionList() : null;
        if (actionList == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new C3969(actionList.get(i)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    public boolean m8774() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f10811.isVisibleToUser();
        }
        return false;
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public boolean m8775() {
        return Build.VERSION.SDK_INT >= 26 ? this.f10811.isShowingHintText() : m8720(4);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public int m8776() {
        return this.f10811.getActions();
    }

    @Deprecated
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m8777(Rect rect) {
        this.f10811.getBoundsInParent(rect);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public void m8778(Rect rect) {
        this.f10811.getBoundsInScreen(rect);
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    public void m8779() {
        this.f10811.recycle();
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public int m8780() {
        return this.f10811.getChildCount();
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public boolean m8781() {
        return this.f10811.isLongClickable();
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public CharSequence m8782() {
        return this.f10811.getClassName();
    }

    @Deprecated
    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    public void m8783(Rect rect) {
        this.f10811.setBoundsInParent(rect);
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public boolean m8784() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f10811.isAccessibilityFocused();
        }
        return false;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public CharSequence m8785() {
        return this.f10811.getContentDescription();
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public boolean m8786() {
        return this.f10811.isCheckable();
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public Bundle m8787() {
        return Build.VERSION.SDK_INT >= 19 ? this.f10811.getExtras() : new Bundle();
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    public boolean m8788(C3969 c3969) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f10811.removeAction(C4011.m8838(c3969.f10853));
        }
        return false;
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    public boolean m8789(int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f10811.performAction(i, bundle);
        }
        return false;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public CharSequence m8790() {
        return this.f10811.getPackageName();
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    public void m8791(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f10811.setAccessibilityFocused(z);
        }
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public CharSequence m8792() {
        if (!m8728()) {
            return this.f10811.getText();
        }
        List<Integer> listM8717 = m8717("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> listM87172 = m8717("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> listM87173 = m8717("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> listM87174 = m8717("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f10811.getText(), 0, this.f10811.getText().length()));
        for (int i = 0; i < listM8717.size(); i++) {
            spannableString.setSpan(new C3966(listM87174.get(i).intValue(), this, m8787().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), listM8717.get(i).intValue(), listM87172.get(i).intValue(), listM87173.get(i).intValue());
        }
        return spannableString;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public String m8793() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f10811.getViewIdResourceName();
        }
        return null;
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    public void m8794(Rect rect) {
        this.f10811.setBoundsInScreen(rect);
    }
}
