package p004;

import com.google.common.collect.AbstractC1447;
import java.util.List;
import p003.AbstractC1885;
import p014.InterfaceC2110;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1904 extends AbstractC1885 implements InterfaceC2110 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final EnumC4442 f5976 = EnumC4442.f12284;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f5977;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final List<Number> f5978;

    public C1904(int i, List<Number> list) {
        super(f5976);
        this.f5977 = i;
        this.f5978 = list == null ? AbstractC1447.m5208() : list;
    }

    @Override // p014.InterfaceC2110
    public List<Number> getArrayElements() {
        return this.f5978;
    }

    @Override // p003.AbstractC1885, p013.InterfaceC2096
    public int getCodeUnits() {
        return (((this.f5977 * this.f5978.size()) + 1) / 2) + 4;
    }

    @Override // p014.InterfaceC2110
    public int getElementWidth() {
        return this.f5977;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f5976.f12324;
    }
}
