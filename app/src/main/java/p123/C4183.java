package p123;

import p121.C4155;
import p121.C4164;
import p123.C4176;
import p123.C4179;

/* JADX INFO: renamed from: ٴ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4183 extends C4179 {

    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    protected float f11440 = -1.0f;

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    protected int f11441 = -1;

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    protected int f11442 = -1;

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    private C4176 f11443 = this.f11338;

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    private int f11444 = 0;

    /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
    private int f11445 = 0;

    /* JADX INFO: renamed from: ٴ.ˈ$ʻ, reason: contains not printable characters */
    static /* synthetic */ class C4184 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final /* synthetic */ int[] f11446;

        static {
            int[] iArr = new int[C4176.EnumC4178.values().length];
            f11446 = iArr;
            try {
                iArr[C4176.EnumC4178.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11446[C4176.EnumC4178.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11446[C4176.EnumC4178.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11446[C4176.EnumC4178.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11446[C4176.EnumC4178.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11446[C4176.EnumC4178.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11446[C4176.EnumC4178.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11446[C4176.EnumC4178.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11446[C4176.EnumC4178.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public C4183() {
        this.f11373.clear();
        this.f11373.add(this.f11443);
        int length = this.f11375.length;
        for (int i = 0; i < length; i++) {
            this.f11375[i] = this.f11443;
        }
    }

    @Override // p123.C4179
    /* JADX INFO: renamed from: ʼˏ */
    public void mo9357(C4155 c4155) {
        if (m9347() == null) {
            return;
        }
        int iM9259 = c4155.m9259(this.f11443);
        if (this.f11444 == 1) {
            m9353(iM9259);
            m9354(0);
            m9328(m9347().m9386());
            m9352(0);
            return;
        }
        m9353(0);
        m9354(iM9259);
        m9352(m9347().m9372());
        m9328(0);
    }

    /* JADX INFO: renamed from: ʼˑ, reason: contains not printable characters */
    public int m9421() {
        return this.f11444;
    }

    /* JADX INFO: renamed from: ʼי, reason: contains not printable characters */
    public int m9422() {
        return this.f11441;
    }

    /* JADX INFO: renamed from: ʼـ, reason: contains not printable characters */
    public int m9423() {
        return this.f11442;
    }

    /* JADX INFO: renamed from: ʼٴ, reason: contains not printable characters */
    public float m9424() {
        return this.f11440;
    }

    /* JADX INFO: renamed from: ʼᐧ, reason: contains not printable characters */
    public void m9425(int i) {
        if (i > -1) {
            this.f11440 = -1.0f;
            this.f11441 = i;
            this.f11442 = -1;
        }
    }

    /* JADX INFO: renamed from: ʼᴵ, reason: contains not printable characters */
    public void m9426(int i) {
        if (i > -1) {
            this.f11440 = -1.0f;
            this.f11441 = -1;
            this.f11442 = i;
        }
    }

    /* JADX INFO: renamed from: ʼᵎ, reason: contains not printable characters */
    public void m9427(float f) {
        if (f > -1.0f) {
            this.f11440 = f;
            this.f11441 = -1;
            this.f11442 = -1;
        }
    }

    /* JADX INFO: renamed from: ʼᵔ, reason: contains not printable characters */
    public void m9428(int i) {
        if (this.f11444 == i) {
            return;
        }
        this.f11444 = i;
        this.f11373.clear();
        if (this.f11444 == 1) {
            this.f11443 = this.f11395;
        } else {
            this.f11443 = this.f11338;
        }
        this.f11373.add(this.f11443);
        int length = this.f11375.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.f11375[i2] = this.f11443;
        }
    }

    @Override // p123.C4179
    /* JADX INFO: renamed from: ˆ */
    public void mo9299(C4155 c4155) {
        C4182 c4182 = (C4182) m9347();
        if (c4182 == null) {
            return;
        }
        C4176 c4176Mo9369 = c4182.mo9369(C4176.EnumC4178.LEFT);
        C4176 c4176Mo93692 = c4182.mo9369(C4176.EnumC4178.RIGHT);
        C4179 c4179 = this.f11383;
        boolean z = c4179 != null && c4179.f11377[0] == C4179.EnumC4181.WRAP_CONTENT;
        if (this.f11444 == 0) {
            c4176Mo9369 = c4182.mo9369(C4176.EnumC4178.TOP);
            c4176Mo93692 = c4182.mo9369(C4176.EnumC4178.BOTTOM);
            C4179 c41792 = this.f11383;
            z = c41792 != null && c41792.f11377[1] == C4179.EnumC4181.WRAP_CONTENT;
        }
        if (this.f11441 != -1) {
            C4164 c4164M9254 = c4155.m9254(this.f11443);
            c4155.m9244(c4164M9254, c4155.m9254(c4176Mo9369), this.f11441, 8);
            if (z) {
                c4155.m9247(c4155.m9254(c4176Mo93692), c4164M9254, 0, 5);
                return;
            }
            return;
        }
        if (this.f11442 == -1) {
            if (this.f11440 != -1.0f) {
                c4155.m9243(C4155.m9236(c4155, c4155.m9254(this.f11443), c4155.m9254(c4176Mo93692), this.f11440));
                return;
            }
            return;
        }
        C4164 c4164M92542 = c4155.m9254(this.f11443);
        C4164 c4164M92543 = c4155.m9254(c4176Mo93692);
        c4155.m9244(c4164M92542, c4164M92543, -this.f11442, 8);
        if (z) {
            c4155.m9247(c4164M92542, c4155.m9254(c4176Mo9369), 0, 5);
            c4155.m9247(c4164M92543, c4164M92542, 0, 5);
        }
    }

    @Override // p123.C4179
    /* JADX INFO: renamed from: ˈ */
    public boolean mo9300() {
        return true;
    }

    @Override // p123.C4179
    /* JADX INFO: renamed from: ˎ */
    public C4176 mo9369(C4176.EnumC4178 enumC4178) {
        switch (C4184.f11446[enumC4178.ordinal()]) {
            case 1:
            case 2:
                if (this.f11444 == 1) {
                    return this.f11443;
                }
                break;
            case 3:
            case 4:
                if (this.f11444 == 0) {
                    return this.f11443;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
        }
        throw new AssertionError(enumC4178.name());
    }
}
