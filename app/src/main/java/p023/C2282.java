package p023;

import java.util.List;
import p011.InterfaceC2077;
import p011.InterfaceC2078;
import p140.AbstractC4485;

/* JADX INFO: renamed from: ʻﹳ.י, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2282 extends AbstractC4485 implements InterfaceC2077 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final C2297 f6536;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final List<? extends C2283> f6537;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final int f6538;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final C2240 f6539;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    final InterfaceC2078 f6540;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    int f6541 = 0;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    int f6542 = 0;

    C2282(C2297 c2297, List<? extends C2283> list, int i, C2240 c2240, InterfaceC2078 interfaceC2078) {
        this.f6536 = c2297;
        this.f6537 = list;
        this.f6538 = i;
        this.f6539 = c2240;
        this.f6540 = interfaceC2078;
    }

    @Override // p011.InterfaceC2077
    public int getAccessFlags() {
        return this.f6538;
    }

    @Override // p015.InterfaceC2148, p011.InterfaceC2077
    public String getDefiningClass() {
        return this.f6536.f6574.getType();
    }

    @Override // p011.InterfaceC2077
    public InterfaceC2078 getImplementation() {
        return this.f6540;
    }

    @Override // p015.InterfaceC2148, p011.InterfaceC2077
    public String getName() {
        return this.f6536.f6575.getString();
    }

    @Override // p011.InterfaceC2077
    public List<? extends C2283> getParameters() {
        return this.f6537;
    }

    @Override // p015.InterfaceC2148, p011.InterfaceC2077
    public String getReturnType() {
        return this.f6536.f6576.f6554.getType();
    }

    @Override // p011.InterfaceC2077
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2240 getAnnotations() {
        return this.f6539;
    }

    @Override // p015.InterfaceC2148
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2304 getParameterTypes() {
        return this.f6536.f6576.f6553;
    }
}
