package p006;

import java.util.List;
import p005.C1956;
import p009.AbstractC2047;
import p014.InterfaceC2110;
import p027.C2332;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻˆ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1975 extends AbstractC1982 implements InterfaceC2110 {

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static final EnumC4442 f6220 = EnumC4442.f12284;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public final int f6221;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public final int f6222;

    /* JADX INFO: renamed from: ʻˆ.ʻ$ʻ, reason: contains not printable characters */
    class C1976 extends AbstractC1977 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f6223;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1976(int i) {
            super();
            this.f6223 = i;
        }

        @Override // p009.AbstractC2047
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Number mo5762(int i) {
            return Integer.valueOf(C1975.this.f6232.m5681(this.f6223 + i));
        }
    }

    /* JADX INFO: renamed from: ʻˆ.ʻ$ʼ, reason: contains not printable characters */
    abstract class AbstractC1977 extends AbstractC2047<Number> {
        AbstractC1977() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return C1975.this.f6222;
        }
    }

    /* JADX INFO: renamed from: ʻˆ.ʻ$ʽ, reason: contains not printable characters */
    class C1978 extends AbstractC1977 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f6226;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1978(int i) {
            super();
            this.f6226 = i;
        }

        @Override // p009.AbstractC2047
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Number mo5762(int i) {
            return Integer.valueOf(C1975.this.f6232.m5685(this.f6226 + (i * 2)));
        }
    }

    /* JADX INFO: renamed from: ʻˆ.ʻ$ʾ, reason: contains not printable characters */
    class C1979 extends AbstractC1977 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f6228;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1979(int i) {
            super();
            this.f6228 = i;
        }

        @Override // p009.AbstractC2047
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Number mo5762(int i) {
            return Integer.valueOf(C1975.this.f6232.m5682(this.f6228 + (i * 4)));
        }
    }

    /* JADX INFO: renamed from: ʻˆ.ʻ$ʿ, reason: contains not printable characters */
    class C1980 extends AbstractC1977 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f6230;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1980(int i) {
            super();
            this.f6230 = i;
        }

        @Override // p009.AbstractC2047
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Number mo5762(int i) {
            return Long.valueOf(C1975.this.f6232.m5683(this.f6230 + (i * 8)));
        }
    }

    public C1975(C1956 c1956, int i) {
        super(c1956, f6220, i);
        int iM5688 = c1956.m5688(i + 2);
        this.f6221 = iM5688;
        int iM5686 = c1956.m5686(i + 4);
        this.f6222 = iM5686;
        if (((long) iM5688) * ((long) iM5686) > 2147483647L) {
            throw new C2332("Invalid array-payload instruction: element width*count overflows", new Object[0]);
        }
    }

    @Override // p014.InterfaceC2110
    public List<Number> getArrayElements() {
        int i = this.f6234 + 8;
        int i2 = this.f6221;
        if (i2 == 1) {
            return new C1976(i);
        }
        if (i2 == 2) {
            return new C1978(i);
        }
        if (i2 == 4) {
            return new C1979(i);
        }
        if (i2 == 8) {
            return new C1980(i);
        }
        throw new C2332("Invalid element width: %d", Integer.valueOf(this.f6221));
    }

    @Override // p006.AbstractC1982, p013.InterfaceC2096
    public int getCodeUnits() {
        return (((this.f6221 * this.f6222) + 1) / 2) + 4;
    }

    @Override // p014.InterfaceC2110
    public int getElementWidth() {
        return this.f6221;
    }
}
