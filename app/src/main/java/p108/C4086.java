package p108;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: renamed from: ˉˉ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4086 {

    /* JADX INFO: renamed from: ˉˉ.ʼ$ʻ, reason: contains not printable characters */
    public interface InterfaceC4087<T> {
        /* JADX INFO: renamed from: ʻ */
        void mo8963(T t, Rect rect);
    }

    /* JADX INFO: renamed from: ˉˉ.ʼ$ʼ, reason: contains not printable characters */
    public interface InterfaceC4088<T, V> {
        /* JADX INFO: renamed from: ʻ */
        int mo8965(T t);

        /* JADX INFO: renamed from: ʼ */
        V mo8966(T t, int i);
    }

    /* JADX INFO: renamed from: ˉˉ.ʼ$ʽ, reason: contains not printable characters */
    private static class C4089<T> implements Comparator<T> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final Rect f11009 = new Rect();

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final Rect f11010 = new Rect();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final boolean f11011;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final InterfaceC4087<T> f11012;

        C4089(boolean z, InterfaceC4087<T> interfaceC4087) {
            this.f11011 = z;
            this.f11012 = interfaceC4087;
        }

        @Override // java.util.Comparator
        public int compare(T t, T t2) {
            Rect rect = this.f11009;
            Rect rect2 = this.f11010;
            this.f11012.mo8963(t, rect);
            this.f11012.mo8963(t2, rect2);
            int i = rect.top;
            int i2 = rect2.top;
            if (i < i2) {
                return -1;
            }
            if (i > i2) {
                return 1;
            }
            int i3 = rect.left;
            int i4 = rect2.left;
            if (i3 < i4) {
                return this.f11011 ? 1 : -1;
            }
            if (i3 > i4) {
                return this.f11011 ? -1 : 1;
            }
            int i5 = rect.bottom;
            int i6 = rect2.bottom;
            if (i5 < i6) {
                return -1;
            }
            if (i5 > i6) {
                return 1;
            }
            int i7 = rect.right;
            int i8 = rect2.right;
            if (i7 < i8) {
                return this.f11011 ? 1 : -1;
            }
            if (i7 > i8) {
                return this.f11011 ? -1 : 1;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static boolean m8969(int i, Rect rect, Rect rect2, Rect rect3) {
        boolean zM8970 = m8970(i, rect, rect2);
        if (m8970(i, rect, rect3) || !zM8970) {
            return false;
        }
        return !m8978(i, rect, rect3) || i == 17 || i == 66 || m8979(i, rect, rect2) < m8981(i, rect, rect3);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static boolean m8970(int i, Rect rect, Rect rect2) {
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static <L, T> T m8971(L l, InterfaceC4088<L, T> interfaceC4088, InterfaceC4087<T> interfaceC4087, T t, Rect rect, int i) {
        Rect rect2 = new Rect(rect);
        if (i == 17) {
            rect2.offset(rect.width() + 1, 0);
        } else if (i == 33) {
            rect2.offset(0, rect.height() + 1);
        } else if (i == 66) {
            rect2.offset(-(rect.width() + 1), 0);
        } else {
            if (i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect2.offset(0, -(rect.height() + 1));
        }
        int iMo8965 = interfaceC4088.mo8965(l);
        Rect rect3 = new Rect();
        T t2 = null;
        for (int i2 = 0; i2 < iMo8965; i2++) {
            T tMo8966 = interfaceC4088.mo8966(l, i2);
            if (tMo8966 != t) {
                interfaceC4087.mo8963(tMo8966, rect3);
                if (m8976(i, rect, rect3, rect2)) {
                    rect2.set(rect3);
                    t2 = tMo8966;
                }
            }
        }
        return t2;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static <L, T> T m8972(L l, InterfaceC4088<L, T> interfaceC4088, InterfaceC4087<T> interfaceC4087, T t, int i, boolean z, boolean z2) {
        int iMo8965 = interfaceC4088.mo8965(l);
        ArrayList arrayList = new ArrayList(iMo8965);
        for (int i2 = 0; i2 < iMo8965; i2++) {
            arrayList.add(interfaceC4088.mo8966(l, i2));
        }
        Collections.sort(arrayList, new C4089(z, interfaceC4087));
        if (i == 1) {
            return (T) m8974(t, arrayList, z2);
        }
        if (i == 2) {
            return (T) m8973(t, arrayList, z2);
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static <T> T m8973(T t, ArrayList<T> arrayList, boolean z) {
        int size = arrayList.size();
        int iLastIndexOf = (t == null ? -1 : arrayList.lastIndexOf(t)) + 1;
        if (iLastIndexOf < size) {
            return arrayList.get(iLastIndexOf);
        }
        if (!z || size <= 0) {
            return null;
        }
        return arrayList.get(0);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static <T> T m8974(T t, ArrayList<T> arrayList, boolean z) {
        int size = arrayList.size();
        int iIndexOf = (t == null ? size : arrayList.indexOf(t)) - 1;
        if (iIndexOf >= 0) {
            return arrayList.get(iIndexOf);
        }
        if (!z || size <= 0) {
            return null;
        }
        return arrayList.get(size - 1);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static int m8975(int i, int i2) {
        return (i * 13 * i) + (i2 * i2);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static boolean m8976(int i, Rect rect, Rect rect2, Rect rect3) {
        if (!m8977(rect, rect2, i)) {
            return false;
        }
        if (m8977(rect, rect3, i) && !m8969(i, rect, rect2, rect3)) {
            return !m8969(i, rect, rect3, rect2) && m8975(m8979(i, rect, rect2), m8983(i, rect, rect2)) < m8975(m8979(i, rect, rect3), m8983(i, rect, rect3));
        }
        return true;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static boolean m8977(Rect rect, Rect rect2, int i) {
        if (i == 17) {
            int i2 = rect.right;
            int i3 = rect2.right;
            return (i2 > i3 || rect.left >= i3) && rect.left > rect2.left;
        }
        if (i == 33) {
            int i4 = rect.bottom;
            int i5 = rect2.bottom;
            return (i4 > i5 || rect.top >= i5) && rect.top > rect2.top;
        }
        if (i == 66) {
            int i6 = rect.left;
            int i7 = rect2.left;
            return (i6 < i7 || rect.right <= i7) && rect.right < rect2.right;
        }
        if (i != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i8 = rect.top;
        int i9 = rect2.top;
        return (i8 < i9 || rect.bottom <= i9) && rect.bottom < rect2.bottom;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static boolean m8978(int i, Rect rect, Rect rect2) {
        if (i == 17) {
            return rect.left >= rect2.right;
        }
        if (i == 33) {
            return rect.top >= rect2.bottom;
        }
        if (i == 66) {
            return rect.right <= rect2.left;
        }
        if (i == 130) {
            return rect.bottom <= rect2.top;
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int m8979(int i, Rect rect, Rect rect2) {
        return Math.max(0, m8980(i, rect, rect2));
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int m8980(int i, Rect rect, Rect rect2) {
        int i2;
        int i3;
        if (i == 17) {
            i2 = rect.left;
            i3 = rect2.right;
        } else if (i == 33) {
            i2 = rect.top;
            i3 = rect2.bottom;
        } else if (i == 66) {
            i2 = rect2.left;
            i3 = rect.right;
        } else {
            if (i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i2 = rect2.top;
            i3 = rect.bottom;
        }
        return i2 - i3;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private static int m8981(int i, Rect rect, Rect rect2) {
        return Math.max(1, m8982(i, rect, rect2));
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private static int m8982(int i, Rect rect, Rect rect2) {
        int i2;
        int i3;
        if (i == 17) {
            i2 = rect.left;
            i3 = rect2.left;
        } else if (i == 33) {
            i2 = rect.top;
            i3 = rect2.top;
        } else if (i == 66) {
            i2 = rect2.right;
            i3 = rect.right;
        } else {
            if (i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i2 = rect2.bottom;
            i3 = rect.bottom;
        }
        return i2 - i3;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private static int m8983(int i, Rect rect, Rect rect2) {
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs((rect.left + (rect.width() / 2)) - (rect2.left + (rect2.width() / 2)));
        }
        return Math.abs((rect.top + (rect.height() / 2)) - (rect2.top + (rect2.height() / 2)));
    }
}
