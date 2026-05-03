package p018;

import p015.InterfaceC2146;
import p015.InterfaceC2149;
import p140.AbstractC4483;

/* JADX INFO: renamed from: ʻᴵ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2182 extends AbstractC4483 implements InterfaceC2149 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected final String f6375;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected final String f6376;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final String f6377;

    public C2182(String str, String str2, String str3) {
        this.f6375 = str;
        this.f6376 = str2;
        this.f6377 = str3;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static C2182 m5840(InterfaceC2146 interfaceC2146) {
        return interfaceC2146 instanceof C2182 ? (C2182) interfaceC2146 : new C2182(interfaceC2146.getDefiningClass(), interfaceC2146.getName(), interfaceC2146.getType());
    }

    @Override // p015.InterfaceC2146, p011.InterfaceC2076
    public String getDefiningClass() {
        return this.f6375;
    }

    @Override // p015.InterfaceC2146, p011.InterfaceC2076
    public String getName() {
        return this.f6376;
    }

    @Override // p015.InterfaceC2146, p011.InterfaceC2076
    public String getType() {
        return this.f6377;
    }
}
