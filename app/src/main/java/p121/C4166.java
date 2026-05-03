package p121;

import java.util.Arrays;
import p121.C4152;

/* JADX INFO: renamed from: ـ.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4166 implements C4152.InterfaceC4153 {

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private static float f11265 = 0.001f;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final int f11266 = -1;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f11267 = 16;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f11268 = 16;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    int[] f11269 = new int[16];

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    int[] f11270 = new int[16];

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    int[] f11271 = new int[16];

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    float[] f11272 = new float[16];

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    int[] f11273 = new int[16];

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    int[] f11274 = new int[16];

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    int f11275 = 0;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    int f11276 = -1;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private final C4152 f11277;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    protected final C4154 f11278;

    C4166(C4152 c4152, C4154 c4154) {
        this.f11277 = c4152;
        this.f11278 = c4154;
        clear();
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m9280(C4164 c4164, int i) {
        int[] iArr;
        int i2 = c4164.f11247 % this.f11268;
        int[] iArr2 = this.f11269;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            iArr2[i2] = i;
        } else {
            while (true) {
                iArr = this.f11270;
                int i4 = iArr[i3];
                if (i4 == -1) {
                    break;
                } else {
                    i3 = i4;
                }
            }
            iArr[i3] = i;
        }
        this.f11270[i] = -1;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private void m9281(int i, C4164 c4164, float f) {
        this.f11271[i] = c4164.f11247;
        this.f11272[i] = f;
        this.f11273[i] = -1;
        this.f11274[i] = -1;
        c4164.m9274(this.f11277);
        c4164.f11257++;
        this.f11275++;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private int m9282() {
        for (int i = 0; i < this.f11267; i++) {
            if (this.f11271[i] == -1) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private void m9283() {
        int i = this.f11267 * 2;
        this.f11271 = Arrays.copyOf(this.f11271, i);
        this.f11272 = Arrays.copyOf(this.f11272, i);
        this.f11273 = Arrays.copyOf(this.f11273, i);
        this.f11274 = Arrays.copyOf(this.f11274, i);
        this.f11270 = Arrays.copyOf(this.f11270, i);
        for (int i2 = this.f11267; i2 < i; i2++) {
            this.f11271[i2] = -1;
            this.f11270[i2] = -1;
        }
        this.f11267 = i;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private void m9284(int i, C4164 c4164, float f) {
        int iM9282 = m9282();
        m9281(iM9282, c4164, f);
        if (i != -1) {
            this.f11273[iM9282] = i;
            int[] iArr = this.f11274;
            iArr[iM9282] = iArr[i];
            iArr[i] = iM9282;
        } else {
            this.f11273[iM9282] = -1;
            if (this.f11275 > 0) {
                this.f11274[iM9282] = this.f11276;
                this.f11276 = iM9282;
            } else {
                this.f11274[iM9282] = -1;
            }
        }
        int i2 = this.f11274[iM9282];
        if (i2 != -1) {
            this.f11273[i2] = iM9282;
        }
        m9280(c4164, iM9282);
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private void m9285(C4164 c4164) {
        int[] iArr;
        int i;
        int i2 = c4164.f11247;
        int i3 = i2 % this.f11268;
        int[] iArr2 = this.f11269;
        int i4 = iArr2[i3];
        if (i4 == -1) {
            return;
        }
        if (this.f11271[i4] == i2) {
            int[] iArr3 = this.f11270;
            iArr2[i3] = iArr3[i4];
            iArr3[i4] = -1;
            return;
        }
        while (true) {
            iArr = this.f11270;
            i = iArr[i4];
            if (i == -1 || this.f11271[i] == i2) {
                break;
            } else {
                i4 = i;
            }
        }
        if (i == -1 || this.f11271[i] != i2) {
            return;
        }
        iArr[i4] = iArr[i];
        iArr[i] = -1;
    }

    @Override // p121.C4152.InterfaceC4153
    public void clear() {
        int i = this.f11275;
        for (int i2 = 0; i2 < i; i2++) {
            C4164 c4164Mo9194 = mo9194(i2);
            if (c4164Mo9194 != null) {
                c4164Mo9194.m9275(this.f11277);
            }
        }
        for (int i3 = 0; i3 < this.f11267; i3++) {
            this.f11271[i3] = -1;
            this.f11270[i3] = -1;
        }
        for (int i4 = 0; i4 < this.f11268; i4++) {
            this.f11269[i4] = -1;
        }
        this.f11275 = 0;
        this.f11276 = -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i = this.f11275;
        for (int i2 = 0; i2 < i; i2++) {
            C4164 c4164Mo9194 = mo9194(i2);
            if (c4164Mo9194 != null) {
                String str2 = str + c4164Mo9194 + " = " + mo9190(i2) + " ";
                int iM9286 = m9286(c4164Mo9194);
                String str3 = str2 + "[p: ";
                String str4 = (this.f11273[iM9286] != -1 ? str3 + this.f11278.f11210[this.f11271[this.f11273[iM9286]]] : str3 + "none") + ", n: ";
                str = (this.f11274[iM9286] != -1 ? str4 + this.f11278.f11210[this.f11271[this.f11274[iM9286]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ʻ */
    public float mo9190(int i) {
        int i2 = this.f11275;
        int i3 = this.f11276;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i) {
                return this.f11272[i3];
            }
            i3 = this.f11274[i3];
            if (i3 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ʼ */
    public float mo9191(C4152 c4152, boolean z) {
        float fMo9196 = mo9196(c4152.f11201);
        mo9195(c4152.f11201, z);
        C4166 c4166 = (C4166) c4152.f11205;
        int iMo9200 = c4166.mo9200();
        int i = 0;
        int i2 = 0;
        while (i < iMo9200) {
            int i3 = c4166.f11271[i2];
            if (i3 != -1) {
                mo9192(this.f11278.f11210[i3], c4166.f11272[i2] * fMo9196, z);
                i++;
            }
            i2++;
        }
        return fMo9196;
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ʽ */
    public void mo9192(C4164 c4164, float f, boolean z) {
        float f2 = f11265;
        if (f <= (-f2) || f >= f2) {
            int iM9286 = m9286(c4164);
            if (iM9286 == -1) {
                mo9198(c4164, f);
                return;
            }
            float[] fArr = this.f11272;
            float f3 = fArr[iM9286] + f;
            fArr[iM9286] = f3;
            float f4 = f11265;
            if (f3 <= (-f4) || f3 >= f4) {
                return;
            }
            fArr[iM9286] = 0.0f;
            mo9195(c4164, z);
        }
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ʾ */
    public boolean mo9193(C4164 c4164) {
        return m9286(c4164) != -1;
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ʿ */
    public C4164 mo9194(int i) {
        int i2 = this.f11275;
        if (i2 == 0) {
            return null;
        }
        int i3 = this.f11276;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i && i3 != -1) {
                return this.f11278.f11210[this.f11271[i3]];
            }
            i3 = this.f11274[i3];
            if (i3 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ˆ */
    public float mo9195(C4164 c4164, boolean z) {
        int iM9286 = m9286(c4164);
        if (iM9286 == -1) {
            return 0.0f;
        }
        m9285(c4164);
        float f = this.f11272[iM9286];
        if (this.f11276 == iM9286) {
            this.f11276 = this.f11274[iM9286];
        }
        this.f11271[iM9286] = -1;
        int[] iArr = this.f11273;
        int i = iArr[iM9286];
        if (i != -1) {
            int[] iArr2 = this.f11274;
            iArr2[i] = iArr2[iM9286];
        }
        int i2 = this.f11274[iM9286];
        if (i2 != -1) {
            iArr[i2] = iArr[iM9286];
        }
        this.f11275--;
        c4164.f11257--;
        if (z) {
            c4164.m9275(this.f11277);
        }
        return f;
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ˈ */
    public float mo9196(C4164 c4164) {
        int iM9286 = m9286(c4164);
        if (iM9286 != -1) {
            return this.f11272[iM9286];
        }
        return 0.0f;
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ˉ */
    public void mo9197(float f) {
        int i = this.f11275;
        int i2 = this.f11276;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.f11272;
            fArr[i2] = fArr[i2] / f;
            i2 = this.f11274[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ˊ */
    public void mo9198(C4164 c4164, float f) {
        float f2 = f11265;
        if (f > (-f2) && f < f2) {
            mo9195(c4164, true);
            return;
        }
        if (this.f11275 == 0) {
            m9281(0, c4164, f);
            m9280(c4164, 0);
            this.f11276 = 0;
            return;
        }
        int iM9286 = m9286(c4164);
        if (iM9286 != -1) {
            this.f11272[iM9286] = f;
            return;
        }
        if (this.f11275 + 1 >= this.f11267) {
            m9283();
        }
        int i = this.f11275;
        int i2 = this.f11276;
        int i3 = -1;
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = this.f11271[i2];
            int i6 = c4164.f11247;
            if (i5 == i6) {
                this.f11272[i2] = f;
                return;
            }
            if (i5 < i6) {
                i3 = i2;
            }
            i2 = this.f11274[i2];
            if (i2 == -1) {
                break;
            }
        }
        m9284(i3, c4164, f);
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ˋ */
    public void mo9199() {
        int i = this.f11275;
        int i2 = this.f11276;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.f11272;
            fArr[i2] = fArr[i2] * (-1.0f);
            i2 = this.f11274[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ˎ */
    public int mo9200() {
        return this.f11275;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public int m9286(C4164 c4164) {
        if (this.f11275 == 0) {
            return -1;
        }
        int i = c4164.f11247;
        int i2 = this.f11269[i % this.f11268];
        if (i2 == -1) {
            return -1;
        }
        if (this.f11271[i2] == i) {
            return i2;
        }
        do {
            i2 = this.f11270[i2];
            if (i2 == -1) {
                break;
            }
        } while (this.f11271[i2] != i);
        if (i2 != -1 && this.f11271[i2] == i) {
            return i2;
        }
        return -1;
    }
}
