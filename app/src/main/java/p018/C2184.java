package p018;

import com.google.common.collect.AbstractC1447;
import p015.InterfaceC2148;
import p015.InterfaceC2149;
import p019.C2185;
import p140.AbstractC4485;

/* JADX INFO: renamed from: ʻᴵ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2184 extends AbstractC4485 implements InterfaceC2149 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected final String f6380;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected final String f6381;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final AbstractC1447<String> f6382;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final String f6383;

    public C2184(String str, String str2, Iterable<? extends CharSequence> iterable, String str3) {
        this.f6380 = str;
        this.f6381 = str2;
        this.f6382 = C2185.m5843(iterable);
        this.f6383 = str3;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static C2184 m5841(InterfaceC2148 interfaceC2148) {
        return interfaceC2148 instanceof C2184 ? (C2184) interfaceC2148 : new C2184(interfaceC2148.getDefiningClass(), interfaceC2148.getName(), interfaceC2148.getParameterTypes(), interfaceC2148.getReturnType());
    }

    @Override // p015.InterfaceC2148, p011.InterfaceC2077
    public String getDefiningClass() {
        return this.f6380;
    }

    @Override // p015.InterfaceC2148, p011.InterfaceC2077
    public String getName() {
        return this.f6381;
    }

    @Override // p015.InterfaceC2148, p011.InterfaceC2077
    public String getReturnType() {
        return this.f6383;
    }

    @Override // p015.InterfaceC2148
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1447<String> getParameterTypes() {
        return this.f6382;
    }
}
