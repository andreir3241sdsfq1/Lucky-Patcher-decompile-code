package com.google.common.cache;

import com.google.common.cache.ConcurrentMapC1300;
import java.util.logging.Level;
import java.util.logging.Logger;
import p077.AbstractC2920;
import p077.AbstractC2963;
import p077.C2914;
import p077.C2928;
import p077.C2938;
import p077.C2958;
import p077.InterfaceC2957;

/* JADX INFO: renamed from: com.google.common.cache.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1285<K, V> {

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    static final InterfaceC2957<? extends InterfaceC1283> f4408 = C2958.m7928(new C1286());

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    static final C1298 f4409 = new C1298(0, 0, 0, 0, 0, 0);

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    static final InterfaceC2957<InterfaceC1283> f4410 = new C1287();

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    static final AbstractC2963 f4411 = new C1288();

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private static final Logger f4412 = Logger.getLogger(C1285.class.getName());

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    InterfaceC1372<? super K, ? super V> f4418;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    ConcurrentMapC1300.EnumC1341 f4419;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    ConcurrentMapC1300.EnumC1341 f4420;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    AbstractC2920<Object> f4424;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    AbstractC2920<Object> f4425;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    InterfaceC1367<? super K, ? super V> f4426;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    AbstractC2963 f4427;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    boolean f4413 = true;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    int f4414 = -1;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    int f4415 = -1;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    long f4416 = -1;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    long f4417 = -1;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    long f4421 = -1;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    long f4422 = -1;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    long f4423 = -1;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    InterfaceC2957<? extends InterfaceC1283> f4428 = f4408;

    /* JADX INFO: renamed from: com.google.common.cache.ʾ$ʻ, reason: contains not printable characters */
    static class C1286 implements InterfaceC1283 {
        C1286() {
        }

        @Override // com.google.common.cache.InterfaceC1283
        /* JADX INFO: renamed from: ʻ */
        public void mo4882(int i) {
        }

        @Override // com.google.common.cache.InterfaceC1283
        /* JADX INFO: renamed from: ʼ */
        public void mo4883(long j) {
        }

        @Override // com.google.common.cache.InterfaceC1283
        /* JADX INFO: renamed from: ʽ */
        public void mo4884() {
        }

        @Override // com.google.common.cache.InterfaceC1283
        /* JADX INFO: renamed from: ʾ */
        public void mo4885(int i) {
        }

        @Override // com.google.common.cache.InterfaceC1283
        /* JADX INFO: renamed from: ʿ */
        public void mo4886(long j) {
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ʾ$ʼ, reason: contains not printable characters */
    static class C1287 implements InterfaceC2957<InterfaceC1283> {
        C1287() {
        }

        @Override // p077.InterfaceC2957
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InterfaceC1283 get() {
            return new C1282();
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ʾ$ʽ, reason: contains not printable characters */
    static class C1288 extends AbstractC2963 {
        C1288() {
        }

        @Override // p077.AbstractC2963
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public long mo4905() {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ʾ$ʾ, reason: contains not printable characters */
    enum EnumC1289 implements InterfaceC1367<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.InterfaceC1367
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo4906(C1368<Object, Object> c1368) {
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ʾ$ʿ, reason: contains not printable characters */
    enum EnumC1290 implements InterfaceC1372<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.InterfaceC1372
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public int mo4907(Object obj, Object obj2) {
            return 1;
        }
    }

    private C1285() {
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m4887() {
        if (this.f4418 == null) {
            C2938.m7901(this.f4417 == -1, "maximumWeight requires weigher");
        } else if (this.f4413) {
            C2938.m7901(this.f4417 != -1, "weigher requires maximumWeight");
        } else if (this.f4417 == -1) {
            f4412.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
        }
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public static C1285<Object, Object> m4888() {
        return new C1285<>();
    }

    public String toString() {
        C2928.C2930 c2930M7869 = C2928.m7869(this);
        int i = this.f4414;
        if (i != -1) {
            c2930M7869.m7873("initialCapacity", i);
        }
        int i2 = this.f4415;
        if (i2 != -1) {
            c2930M7869.m7873("concurrencyLevel", i2);
        }
        long j = this.f4416;
        if (j != -1) {
            c2930M7869.m7874("maximumSize", j);
        }
        long j2 = this.f4417;
        if (j2 != -1) {
            c2930M7869.m7874("maximumWeight", j2);
        }
        if (this.f4421 != -1) {
            c2930M7869.m7875("expireAfterWrite", this.f4421 + "ns");
        }
        if (this.f4422 != -1) {
            c2930M7869.m7875("expireAfterAccess", this.f4422 + "ns");
        }
        ConcurrentMapC1300.EnumC1341 enumC1341 = this.f4419;
        if (enumC1341 != null) {
            c2930M7869.m7875("keyStrength", C2914.m7843(enumC1341.toString()));
        }
        ConcurrentMapC1300.EnumC1341 enumC13412 = this.f4420;
        if (enumC13412 != null) {
            c2930M7869.m7875("valueStrength", C2914.m7843(enumC13412.toString()));
        }
        if (this.f4424 != null) {
            c2930M7869.m7876("keyEquivalence");
        }
        if (this.f4425 != null) {
            c2930M7869.m7876("valueEquivalence");
        }
        if (this.f4426 != null) {
            c2930M7869.m7876("removalListener");
        }
        return c2930M7869.toString();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public <K1 extends K, V1 extends V> InterfaceC1299<K1, V1> m4889(AbstractC1291<? super K1, V1> abstractC1291) {
        m4887();
        return new ConcurrentMapC1300.C1333(this, abstractC1291);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    int m4890() {
        int i = this.f4415;
        if (i == -1) {
            return 4;
        }
        return i;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    long m4891() {
        long j = this.f4422;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    long m4892() {
        long j = this.f4421;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    int m4893() {
        int i = this.f4414;
        if (i == -1) {
            return 16;
        }
        return i;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    AbstractC2920<Object> m4894() {
        return (AbstractC2920) C2928.m7868(this.f4424, m4895().mo5052());
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    ConcurrentMapC1300.EnumC1341 m4895() {
        return (ConcurrentMapC1300.EnumC1341) C2928.m7868(this.f4419, ConcurrentMapC1300.EnumC1341.f4548);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    long m4896() {
        if (this.f4421 == 0 || this.f4422 == 0) {
            return 0L;
        }
        return this.f4418 == null ? this.f4416 : this.f4417;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    long m4897() {
        long j = this.f4423;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    <K1 extends K, V1 extends V> InterfaceC1367<K1, V1> m4898() {
        return (InterfaceC1367) C2928.m7868(this.f4426, EnumC1289.INSTANCE);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    InterfaceC2957<? extends InterfaceC1283> m4899() {
        return this.f4428;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    AbstractC2963 m4900(boolean z) {
        AbstractC2963 abstractC2963 = this.f4427;
        return abstractC2963 != null ? abstractC2963 : z ? AbstractC2963.m7938() : f4411;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    AbstractC2920<Object> m4901() {
        return (AbstractC2920) C2928.m7868(this.f4425, m4902().mo5052());
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    ConcurrentMapC1300.EnumC1341 m4902() {
        return (ConcurrentMapC1300.EnumC1341) C2928.m7868(this.f4420, ConcurrentMapC1300.EnumC1341.f4548);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    <K1 extends K, V1 extends V> InterfaceC1372<K1, V1> m4903() {
        return (InterfaceC1372) C2928.m7868(this.f4418, EnumC1290.INSTANCE);
    }
}
