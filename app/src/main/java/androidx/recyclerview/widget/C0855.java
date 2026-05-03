package androidx.recyclerview.widget;

import androidx.recyclerview.widget.C0827;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0855 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final InterfaceC0856 f3081;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ˉ$ʻ, reason: contains not printable characters */
    interface InterfaceC0856 {
        /* JADX INFO: renamed from: ʻ */
        void mo3193(C0827.C0829 c0829);

        /* JADX INFO: renamed from: ʼ */
        C0827.C0829 mo3194(int i, int i2, int i3, Object obj);
    }

    C0855(InterfaceC0856 interfaceC0856) {
        this.f3081 = interfaceC0856;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int m3299(List<C0827.C0829> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f2953 != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m3300(List<C0827.C0829> list, int i, C0827.C0829 c0829, int i2, C0827.C0829 c08292) {
        int i3 = c0829.f2956;
        int i4 = c08292.f2954;
        int i5 = i3 < i4 ? -1 : 0;
        int i6 = c0829.f2954;
        if (i6 < i4) {
            i5++;
        }
        if (i4 <= i6) {
            c0829.f2954 = i6 + c08292.f2956;
        }
        int i7 = c08292.f2954;
        if (i7 <= i3) {
            c0829.f2956 = i3 + c08292.f2956;
        }
        c08292.f2954 = i7 + i5;
        list.set(i, c08292);
        list.set(i2, c0829);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m3301(List<C0827.C0829> list, int i, int i2) {
        C0827.C0829 c0829 = list.get(i);
        C0827.C0829 c08292 = list.get(i2);
        int i3 = c08292.f2953;
        if (i3 == 1) {
            m3300(list, i, c0829, i2, c08292);
        } else if (i3 == 2) {
            m3303(list, i, c0829, i2, c08292);
        } else {
            if (i3 != 4) {
                return;
            }
            m3304(list, i, c0829, i2, c08292);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void m3302(List<C0827.C0829> list) {
        while (true) {
            int iM3299 = m3299(list);
            if (iM3299 == -1) {
                return;
            } else {
                m3301(list, iM3299, iM3299 + 1);
            }
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    void m3303(List<C0827.C0829> list, int i, C0827.C0829 c0829, int i2, C0827.C0829 c08292) {
        boolean z;
        int i3 = c0829.f2954;
        int i4 = c0829.f2956;
        boolean z2 = false;
        if (i3 < i4) {
            if (c08292.f2954 == i3 && c08292.f2956 == i4 - i3) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
        } else if (c08292.f2954 == i4 + 1 && c08292.f2956 == i3 - i4) {
            z = true;
            z2 = true;
        } else {
            z = true;
        }
        int i5 = c08292.f2954;
        if (i4 < i5) {
            c08292.f2954 = i5 - 1;
        } else {
            int i6 = c08292.f2956;
            if (i4 < i5 + i6) {
                c08292.f2956 = i6 - 1;
                c0829.f2953 = 2;
                c0829.f2956 = 1;
                if (c08292.f2956 == 0) {
                    list.remove(i2);
                    this.f3081.mo3193(c08292);
                    return;
                }
                return;
            }
        }
        int i7 = c0829.f2954;
        int i8 = c08292.f2954;
        C0827.C0829 c0829Mo3194 = null;
        if (i7 <= i8) {
            c08292.f2954 = i8 + 1;
        } else {
            int i9 = c08292.f2956;
            if (i7 < i8 + i9) {
                c0829Mo3194 = this.f3081.mo3194(2, i7 + 1, (i8 + i9) - i7, null);
                c08292.f2956 = c0829.f2954 - c08292.f2954;
            }
        }
        if (z2) {
            list.set(i, c08292);
            list.remove(i2);
            this.f3081.mo3193(c0829);
            return;
        }
        if (z) {
            if (c0829Mo3194 != null) {
                int i10 = c0829.f2954;
                if (i10 > c0829Mo3194.f2954) {
                    c0829.f2954 = i10 - c0829Mo3194.f2956;
                }
                int i11 = c0829.f2956;
                if (i11 > c0829Mo3194.f2954) {
                    c0829.f2956 = i11 - c0829Mo3194.f2956;
                }
            }
            int i12 = c0829.f2954;
            if (i12 > c08292.f2954) {
                c0829.f2954 = i12 - c08292.f2956;
            }
            int i13 = c0829.f2956;
            if (i13 > c08292.f2954) {
                c0829.f2956 = i13 - c08292.f2956;
            }
        } else {
            if (c0829Mo3194 != null) {
                int i14 = c0829.f2954;
                if (i14 >= c0829Mo3194.f2954) {
                    c0829.f2954 = i14 - c0829Mo3194.f2956;
                }
                int i15 = c0829.f2956;
                if (i15 >= c0829Mo3194.f2954) {
                    c0829.f2956 = i15 - c0829Mo3194.f2956;
                }
            }
            int i16 = c0829.f2954;
            if (i16 >= c08292.f2954) {
                c0829.f2954 = i16 - c08292.f2956;
            }
            int i17 = c0829.f2956;
            if (i17 >= c08292.f2954) {
                c0829.f2956 = i17 - c08292.f2956;
            }
        }
        list.set(i, c08292);
        if (c0829.f2954 != c0829.f2956) {
            list.set(i2, c0829);
        } else {
            list.remove(i2);
        }
        if (c0829Mo3194 != null) {
            list.add(i, c0829Mo3194);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m3304(java.util.List<androidx.recyclerview.widget.C0827.C0829> r9, int r10, androidx.recyclerview.widget.C0827.C0829 r11, int r12, androidx.recyclerview.widget.C0827.C0829 r13) {
        /*
            r8 = this;
            int r0 = r11.f2956
            int r1 = r13.f2954
            r2 = 4
            r3 = 1
            r4 = 0
            if (r0 >= r1) goto Ld
            int r1 = r1 - r3
            r13.f2954 = r1
            goto L20
        Ld:
            int r5 = r13.f2956
            int r1 = r1 + r5
            if (r0 >= r1) goto L20
            int r5 = r5 - r3
            r13.f2956 = r5
            androidx.recyclerview.widget.ˉ$ʻ r0 = r8.f3081
            int r1 = r11.f2954
            java.lang.Object r5 = r13.f2955
            androidx.recyclerview.widget.ʻ$ʼ r0 = r0.mo3194(r2, r1, r3, r5)
            goto L21
        L20:
            r0 = r4
        L21:
            int r1 = r11.f2954
            int r5 = r13.f2954
            if (r1 > r5) goto L2b
            int r5 = r5 + r3
            r13.f2954 = r5
            goto L41
        L2b:
            int r6 = r13.f2956
            int r7 = r5 + r6
            if (r1 >= r7) goto L41
            int r5 = r5 + r6
            int r5 = r5 - r1
            androidx.recyclerview.widget.ˉ$ʻ r4 = r8.f3081
            int r1 = r1 + r3
            java.lang.Object r3 = r13.f2955
            androidx.recyclerview.widget.ʻ$ʼ r4 = r4.mo3194(r2, r1, r5, r3)
            int r1 = r13.f2956
            int r1 = r1 - r5
            r13.f2956 = r1
        L41:
            r9.set(r12, r11)
            int r11 = r13.f2956
            if (r11 <= 0) goto L4c
            r9.set(r10, r13)
            goto L54
        L4c:
            r9.remove(r10)
            androidx.recyclerview.widget.ˉ$ʻ r11 = r8.f3081
            r11.mo3193(r13)
        L54:
            if (r0 == 0) goto L59
            r9.add(r10, r0)
        L59:
            if (r4 == 0) goto L5e
            r9.add(r10, r4)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C0855.m3304(java.util.List, int, androidx.recyclerview.widget.ʻ$ʼ, int, androidx.recyclerview.widget.ʻ$ʼ):void");
    }
}
