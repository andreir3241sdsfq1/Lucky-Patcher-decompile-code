package p121;

import java.util.Arrays;
import java.util.Comparator;
import org.jf.dexlib2.Opcode;
import p121.C4152;

/* JADX INFO: renamed from: ـ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4161 extends C4152 {

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f11234;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private C4164[] f11235;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private C4164[] f11236;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f11237;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    C4163 f11238;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    C4154 f11239;

    /* JADX INFO: renamed from: ـ.ˉ$ʻ, reason: contains not printable characters */
    class C4162 implements Comparator<C4164> {
        C4162() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(C4164 c4164, C4164 c41642) {
            return c4164.f11247 - c41642.f11247;
        }
    }

    /* JADX INFO: renamed from: ـ.ˉ$ʼ, reason: contains not printable characters */
    class C4163 implements Comparable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        C4164 f11241;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        C4161 f11242;

        public C4163(C4161 c4161) {
            this.f11242 = c4161;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.f11241.f11247 - ((C4164) obj).f11247;
        }

        public String toString() {
            String str = "[ ";
            if (this.f11241 != null) {
                for (int i = 0; i < 9; i++) {
                    str = str + this.f11241.f11253[i] + " ";
                }
            }
            return str + "] " + this.f11241;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public boolean m9268(C4164 c4164, float f) {
            boolean z = true;
            if (!this.f11241.f11245) {
                for (int i = 0; i < 9; i++) {
                    float f2 = c4164.f11253[i];
                    if (f2 != 0.0f) {
                        float f3 = f2 * f;
                        if (Math.abs(f3) < 1.0E-4f) {
                            f3 = 0.0f;
                        }
                        this.f11241.f11253[i] = f3;
                    } else {
                        this.f11241.f11253[i] = 0.0f;
                    }
                }
                return true;
            }
            for (int i2 = 0; i2 < 9; i2++) {
                float[] fArr = this.f11241.f11253;
                float f4 = fArr[i2] + (c4164.f11253[i2] * f);
                fArr[i2] = f4;
                if (Math.abs(f4) < 1.0E-4f) {
                    this.f11241.f11253[i2] = 0.0f;
                } else {
                    z = false;
                }
            }
            if (z) {
                C4161.this.m9265(this.f11241);
            }
            return false;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void m9269(C4164 c4164) {
            this.f11241 = c4164;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public final boolean m9270() {
            for (int i = 8; i >= 0; i--) {
                float f = this.f11241.f11253[i];
                if (f > 0.0f) {
                    return false;
                }
                if (f < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public final boolean m9271(C4164 c4164) {
            int i = 8;
            while (true) {
                if (i < 0) {
                    break;
                }
                float f = c4164.f11253[i];
                float f2 = this.f11241.f11253[i];
                if (f2 == f) {
                    i--;
                } else if (f2 < f) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public void m9272() {
            Arrays.fill(this.f11241.f11253, 0.0f);
        }
    }

    public C4161(C4154 c4154) {
        super(c4154);
        this.f11234 = Opcode.VOLATILE_FIELD_ACCESSOR;
        this.f11235 = new C4164[Opcode.VOLATILE_FIELD_ACCESSOR];
        this.f11236 = new C4164[Opcode.VOLATILE_FIELD_ACCESSOR];
        this.f11237 = 0;
        this.f11238 = new C4163(this);
        this.f11239 = c4154;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public final void m9265(C4164 c4164) {
        int i = 0;
        while (i < this.f11237) {
            if (this.f11235[i] == c4164) {
                while (true) {
                    int i2 = this.f11237;
                    if (i >= i2 - 1) {
                        this.f11237 = i2 - 1;
                        c4164.f11245 = false;
                        return;
                    } else {
                        C4164[] c4164Arr = this.f11235;
                        int i3 = i + 1;
                        c4164Arr[i] = c4164Arr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private final void m9266(C4164 c4164) {
        int i;
        int i2 = this.f11237 + 1;
        C4164[] c4164Arr = this.f11235;
        if (i2 > c4164Arr.length) {
            C4164[] c4164Arr2 = (C4164[]) Arrays.copyOf(c4164Arr, c4164Arr.length * 2);
            this.f11235 = c4164Arr2;
            this.f11236 = (C4164[]) Arrays.copyOf(c4164Arr2, c4164Arr2.length * 2);
        }
        C4164[] c4164Arr3 = this.f11235;
        int i3 = this.f11237;
        c4164Arr3[i3] = c4164;
        int i4 = i3 + 1;
        this.f11237 = i4;
        if (i4 > 1 && c4164Arr3[i3].f11247 > c4164.f11247) {
            int i5 = 0;
            while (true) {
                i = this.f11237;
                if (i5 >= i) {
                    break;
                }
                this.f11236[i5] = this.f11235[i5];
                i5++;
            }
            Arrays.sort(this.f11236, 0, i, new C4162());
            for (int i6 = 0; i6 < this.f11237; i6++) {
                this.f11235[i6] = this.f11236[i6];
            }
        }
        c4164.f11245 = true;
        c4164.m9274(this);
    }

    @Override // p121.C4152, p121.C4155.InterfaceC4156
    public void clear() {
        this.f11237 = 0;
        this.f11202 = 0.0f;
    }

    @Override // p121.C4152
    public String toString() {
        String str = " goal -> (" + this.f11202 + ") : ";
        for (int i = 0; i < this.f11237; i++) {
            this.f11238.m9269(this.f11235[i]);
            str = str + this.f11238 + " ";
        }
        return str;
    }

    @Override // p121.C4152, p121.C4155.InterfaceC4156
    /* JADX INFO: renamed from: ʻ */
    public void mo9203(C4164 c4164) {
        this.f11238.m9269(c4164);
        this.f11238.m9272();
        c4164.f11253[c4164.f11249] = 1.0f;
        m9266(c4164);
    }

    @Override // p121.C4152
    /* JADX INFO: renamed from: ʻʻ */
    public void mo9204(C4152 c4152, boolean z) {
        C4164 c4164 = c4152.f11201;
        if (c4164 == null) {
            return;
        }
        C4152.InterfaceC4153 interfaceC4153 = c4152.f11205;
        int iMo9200 = interfaceC4153.mo9200();
        for (int i = 0; i < iMo9200; i++) {
            C4164 c4164Mo9194 = interfaceC4153.mo9194(i);
            float fMo9190 = interfaceC4153.mo9190(i);
            this.f11238.m9269(c4164Mo9194);
            if (this.f11238.m9268(c4164, fMo9190)) {
                m9266(c4164Mo9194);
            }
            this.f11202 += c4152.f11202 * fMo9190;
        }
        m9265(c4164);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    @Override // p121.C4152, p121.C4155.InterfaceC4156
    /* JADX INFO: renamed from: ʽ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p121.C4164 mo9206(p121.C4155 r5, boolean[] r6) {
        /*
            r4 = this;
            r5 = -1
            r0 = 0
            r1 = -1
        L3:
            int r2 = r4.f11237
            if (r0 >= r2) goto L32
            ـ.ˊ[] r2 = r4.f11235
            r2 = r2[r0]
            int r3 = r2.f11247
            boolean r3 = r6[r3]
            if (r3 == 0) goto L12
            goto L2f
        L12:
            ـ.ˉ$ʼ r3 = r4.f11238
            r3.m9269(r2)
            if (r1 != r5) goto L22
            ـ.ˉ$ʼ r2 = r4.f11238
            boolean r2 = r2.m9270()
            if (r2 == 0) goto L2f
            goto L2e
        L22:
            ـ.ˉ$ʼ r2 = r4.f11238
            ـ.ˊ[] r3 = r4.f11235
            r3 = r3[r1]
            boolean r2 = r2.m9271(r3)
            if (r2 == 0) goto L2f
        L2e:
            r1 = r0
        L2f:
            int r0 = r0 + 1
            goto L3
        L32:
            if (r1 != r5) goto L36
            r5 = 0
            return r5
        L36:
            ـ.ˊ[] r5 = r4.f11235
            r5 = r5[r1]
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p121.C4161.mo9206(ـ.ʾ, boolean[]):ـ.ˊ");
    }
}
