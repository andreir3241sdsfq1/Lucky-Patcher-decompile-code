package p003;

import com.google.common.collect.AbstractC1447;
import java.util.List;
import p015.InterfaceC2151;
import p124.AbstractC4198;

/* JADX INFO: renamed from: ʻʽ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1888 extends AbstractC4198<AbstractC1882> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final AbstractC1882 f5941;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public final C1889 f5942;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final C1889 f5943;

    public C1888(C1889 c1889, C1889 c18892, InterfaceC2151 interfaceC2151, C1889 c18893) {
        this.f5942 = c1889;
        this.f5943 = c18892;
        this.f5941 = AbstractC1882.m5602(interfaceC2151, c18893);
    }

    @Override // p011.InterfaceC2080
    public int getCodeUnitCount() {
        return this.f5943.m5608() - this.f5942.m5608();
    }

    @Override // p011.InterfaceC2080
    public List<? extends AbstractC1882> getExceptionHandlers() {
        return AbstractC1447.m5209(this.f5941);
    }

    @Override // p011.InterfaceC2080
    public int getStartCodeAddress() {
        return this.f5942.m5608();
    }
}
