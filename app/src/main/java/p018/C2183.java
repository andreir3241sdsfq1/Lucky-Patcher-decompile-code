package p018;

import com.google.common.collect.AbstractC1447;
import java.util.List;
import p015.InterfaceC2149;
import p019.C2185;
import p140.AbstractC4484;

/* JADX INFO: renamed from: ʻᴵ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2183 extends AbstractC4484 implements InterfaceC2149 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected final AbstractC1447<String> f6378;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected final String f6379;

    public C2183(Iterable<? extends CharSequence> iterable, String str) {
        this.f6378 = C2185.m5843(iterable);
        this.f6379 = str;
    }

    @Override // p015.InterfaceC2147
    public List<? extends CharSequence> getParameterTypes() {
        return this.f6378;
    }

    @Override // p015.InterfaceC2147
    public String getReturnType() {
        return this.f6379;
    }
}
