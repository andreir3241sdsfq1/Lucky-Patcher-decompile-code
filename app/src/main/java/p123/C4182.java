package p123;

import java.util.Arrays;
import p121.C4155;
import p123.C4179;
import p125.C4200;
import p125.C4205;

/* JADX INFO: renamed from: ٴ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4182 extends C4189 {

    /* JADX INFO: renamed from: ʼˉ, reason: contains not printable characters */
    int f11422;

    /* JADX INFO: renamed from: ʼˊ, reason: contains not printable characters */
    int f11423;

    /* JADX INFO: renamed from: ʼˋ, reason: contains not printable characters */
    int f11424;

    /* JADX INFO: renamed from: ʼˎ, reason: contains not printable characters */
    int f11425;

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    C4200 f11417 = new C4200(this);

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    public C4205 f11418 = new C4205(this);

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    protected C4200.InterfaceC4202 f11419 = null;

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    private boolean f11420 = false;

    /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
    protected C4155 f11421 = new C4155();

    /* JADX INFO: renamed from: ʼˏ, reason: contains not printable characters */
    int f11426 = 0;

    /* JADX INFO: renamed from: ʼˑ, reason: contains not printable characters */
    int f11427 = 0;

    /* JADX INFO: renamed from: ʼי, reason: contains not printable characters */
    C4175[] f11428 = new C4175[4];

    /* JADX INFO: renamed from: ʼـ, reason: contains not printable characters */
    C4175[] f11429 = new C4175[4];

    /* JADX INFO: renamed from: ʼٴ, reason: contains not printable characters */
    public boolean f11430 = false;

    /* JADX INFO: renamed from: ʼᐧ, reason: contains not printable characters */
    public boolean f11431 = false;

    /* JADX INFO: renamed from: ʼᴵ, reason: contains not printable characters */
    public boolean f11432 = false;

    /* JADX INFO: renamed from: ʼᵎ, reason: contains not printable characters */
    public int f11433 = 0;

    /* JADX INFO: renamed from: ʼᵔ, reason: contains not printable characters */
    public int f11434 = 0;

    /* JADX INFO: renamed from: ʼᵢ, reason: contains not printable characters */
    private int f11435 = 263;

    /* JADX INFO: renamed from: ʼⁱ, reason: contains not printable characters */
    public boolean f11436 = false;

    /* JADX INFO: renamed from: ʼﹳ, reason: contains not printable characters */
    private boolean f11437 = false;

    /* JADX INFO: renamed from: ʼﹶ, reason: contains not printable characters */
    private boolean f11438 = false;

    /* JADX INFO: renamed from: ʼﾞ, reason: contains not printable characters */
    int f11439 = 0;

    /* JADX INFO: renamed from: ʼᴵ, reason: contains not printable characters */
    private void m9398(C4179 c4179) {
        int i = this.f11426 + 1;
        C4175[] c4175Arr = this.f11429;
        if (i >= c4175Arr.length) {
            this.f11429 = (C4175[]) Arrays.copyOf(c4175Arr, c4175Arr.length * 2);
        }
        this.f11429[this.f11426] = new C4175(c4179, 0, m9412());
        this.f11426++;
    }

    /* JADX INFO: renamed from: ʼᵎ, reason: contains not printable characters */
    private void m9399(C4179 c4179) {
        int i = this.f11427 + 1;
        C4175[] c4175Arr = this.f11428;
        if (i >= c4175Arr.length) {
            this.f11428 = (C4175[]) Arrays.copyOf(c4175Arr, c4175Arr.length * 2);
        }
        this.f11428[this.f11427] = new C4175(c4179, 1, m9412());
        this.f11427++;
    }

    /* JADX INFO: renamed from: ʽˉ, reason: contains not printable characters */
    private void m9400() {
        this.f11426 = 0;
        this.f11427 = 0;
    }

    @Override // p123.C4179
    /* JADX INFO: renamed from: ʼˎ */
    public void mo9356(boolean z, boolean z2) {
        super.mo9356(z, z2);
        int size = this.f11463.size();
        for (int i = 0; i < size; i++) {
            this.f11463.get(i).mo9356(z, z2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x01c8 A[PHI: r0 r5
  0x01c8: PHI (r0v26 boolean) = (r0v25 boolean), (r0v28 boolean), (r0v28 boolean), (r0v28 boolean) binds: [B:70:0x018d, B:78:0x01b0, B:79:0x01b2, B:81:0x01b8] A[DONT_GENERATE, DONT_INLINE]
  0x01c8: PHI (r5v11 boolean) = (r5v10 boolean), (r5v13 boolean), (r5v13 boolean), (r5v13 boolean) binds: [B:70:0x018d, B:78:0x01b0, B:79:0x01b2, B:81:0x01b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [boolean] */
    @Override // p123.C4189
    /* JADX INFO: renamed from: ʼˑ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo9401() {
        /*
            Method dump skipped, instruction units count: 483
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p123.C4182.mo9401():void");
    }

    /* JADX INFO: renamed from: ʼٴ, reason: contains not printable characters */
    void m9402(C4179 c4179, int i) {
        if (i == 0) {
            m9398(c4179);
        } else if (i == 1) {
            m9399(c4179);
        }
    }

    /* JADX INFO: renamed from: ʼᐧ, reason: contains not printable characters */
    public boolean m9403(C4155 c4155) {
        mo9299(c4155);
        int size = this.f11463.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            C4179 c4179 = this.f11463.get(i);
            c4179.m9335(0, false);
            c4179.m9335(1, false);
            if (c4179 instanceof C4173) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                C4179 c41792 = this.f11463.get(i2);
                if (c41792 instanceof C4173) {
                    ((C4173) c41792).m9295();
                }
            }
        }
        for (int i3 = 0; i3 < size; i3++) {
            C4179 c41793 = this.f11463.get(i3);
            if (c41793.m9360()) {
                c41793.mo9299(c4155);
            }
        }
        for (int i4 = 0; i4 < size; i4++) {
            C4179 c41794 = this.f11463.get(i4);
            if (c41794 instanceof C4182) {
                C4179.EnumC4181[] enumC4181Arr = c41794.f11377;
                C4179.EnumC4181 enumC4181 = enumC4181Arr[0];
                C4179.EnumC4181 enumC41812 = enumC4181Arr[1];
                C4179.EnumC4181 enumC41813 = C4179.EnumC4181.WRAP_CONTENT;
                if (enumC4181 == enumC41813) {
                    c41794.m9332(C4179.EnumC4181.FIXED);
                }
                if (enumC41812 == enumC41813) {
                    c41794.m9348(C4179.EnumC4181.FIXED);
                }
                c41794.mo9299(c4155);
                if (enumC4181 == enumC41813) {
                    c41794.m9332(enumC4181);
                }
                if (enumC41812 == enumC41813) {
                    c41794.m9348(enumC41812);
                }
            } else {
                C4187.m9432(this, c4155, c41794);
                if (!c41794.m9360()) {
                    c41794.mo9299(c4155);
                }
            }
        }
        if (this.f11426 > 0) {
            C4174.m9301(this, c4155, 0);
        }
        if (this.f11427 > 0) {
            C4174.m9301(this, c4155, 1);
        }
        return true;
    }

    /* JADX INFO: renamed from: ʼᵔ, reason: contains not printable characters */
    public boolean m9404(boolean z) {
        return this.f11418.m9466(z);
    }

    /* JADX INFO: renamed from: ʼᵢ, reason: contains not printable characters */
    public boolean m9405(boolean z) {
        return this.f11418.m9467(z);
    }

    /* JADX INFO: renamed from: ʼⁱ, reason: contains not printable characters */
    public boolean m9406(boolean z, int i) {
        return this.f11418.m9468(z, i);
    }

    /* JADX INFO: renamed from: ʼﹳ, reason: contains not printable characters */
    public C4200.InterfaceC4202 m9407() {
        return this.f11419;
    }

    /* JADX INFO: renamed from: ʼﹶ, reason: contains not printable characters */
    public int m9408() {
        return this.f11435;
    }

    /* JADX INFO: renamed from: ʼﾞ, reason: contains not printable characters */
    public void m9409() {
        this.f11418.m9469();
    }

    /* JADX INFO: renamed from: ʽʻ, reason: contains not printable characters */
    public void m9410() {
        this.f11418.m9470();
    }

    /* JADX INFO: renamed from: ʽʼ, reason: contains not printable characters */
    public boolean m9411() {
        return this.f11438;
    }

    /* JADX INFO: renamed from: ʽʾ, reason: contains not printable characters */
    public boolean m9412() {
        return this.f11420;
    }

    /* JADX INFO: renamed from: ʽʿ, reason: contains not printable characters */
    public boolean m9413() {
        return this.f11437;
    }

    /* JADX INFO: renamed from: ʽˆ, reason: contains not printable characters */
    public long m9414(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.f11422 = i8;
        this.f11423 = i9;
        return this.f11417.m9448(this, i, i8, i9, i2, i3, i4, i5, i6, i7);
    }

    /* JADX INFO: renamed from: ʽˈ, reason: contains not printable characters */
    public boolean m9415(int i) {
        return (this.f11435 & i) == i;
    }

    /* JADX INFO: renamed from: ʽˊ, reason: contains not printable characters */
    public void m9416(C4200.InterfaceC4202 interfaceC4202) {
        this.f11419 = interfaceC4202;
        this.f11418.m9472(interfaceC4202);
    }

    /* JADX INFO: renamed from: ʽˋ, reason: contains not printable characters */
    public void m9417(int i) {
        this.f11435 = i;
        C4155.f11212 = C4187.m9433(i, 256);
    }

    /* JADX INFO: renamed from: ʽˎ, reason: contains not printable characters */
    public void m9418(boolean z) {
        this.f11420 = z;
    }

    /* JADX INFO: renamed from: ʽˏ, reason: contains not printable characters */
    public void m9419(C4155 c4155, boolean[] zArr) {
        zArr[2] = false;
        mo9357(c4155);
        int size = this.f11463.size();
        for (int i = 0; i < size; i++) {
            this.f11463.get(i).mo9357(c4155);
        }
    }

    /* JADX INFO: renamed from: ʽˑ, reason: contains not printable characters */
    public void m9420() {
        this.f11417.m9449(this);
    }

    @Override // p123.C4189, p123.C4179
    /* JADX INFO: renamed from: ٴٴ */
    public void mo9380() {
        this.f11421.m9242();
        this.f11422 = 0;
        this.f11424 = 0;
        this.f11423 = 0;
        this.f11425 = 0;
        this.f11436 = false;
        super.mo9380();
    }
}
