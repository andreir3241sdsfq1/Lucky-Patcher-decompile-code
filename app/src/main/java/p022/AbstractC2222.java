package p022;

import com.google.common.collect.AbstractC1444;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import p011.InterfaceC2073;
import p015.InterfaceC2146;
import p015.InterfaceC2148;
import p124.AbstractC4192;

/* JADX INFO: renamed from: ʻⁱ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2222<StringKey, TypeKey, FieldRefKey extends InterfaceC2146, MethodRefKey extends InterfaceC2148, AnnotationElement extends InterfaceC2073, EncodedValue> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final C2213 f6449;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final InterfaceC2232<StringKey, ?> f6450;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final InterfaceC2234<?, TypeKey, ?> f6451;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final InterfaceC2223<?, ?, FieldRefKey, ?> f6452;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final InterfaceC2227<?, ?, ?, MethodRefKey, ?> f6453;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final InterfaceC2209<StringKey, TypeKey, ?, AnnotationElement, EncodedValue> f6454;

    public AbstractC2222(C2213 c2213, InterfaceC2232<StringKey, ?> interfaceC2232, InterfaceC2234<?, TypeKey, ?> interfaceC2234, InterfaceC2223<?, ?, FieldRefKey, ?> interfaceC2223, InterfaceC2227<?, ?, ?, MethodRefKey, ?> interfaceC2227, InterfaceC2209<StringKey, TypeKey, ?, AnnotationElement, EncodedValue> interfaceC2209) {
        this.f6449 = c2213;
        this.f6450 = interfaceC2232;
        this.f6451 = interfaceC2234;
        this.f6452 = interfaceC2223;
        this.f6453 = interfaceC2227;
        this.f6454 = interfaceC2209;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m5960(TypeKey typekey, Collection<? extends AnnotationElement> collection) throws IOException {
        this.f6449.m5905(29, 0);
        this.f6449.m5914(this.f6451.mo6025(typekey));
        this.f6449.m5914(collection.size());
        for (InterfaceC2073 interfaceC2073 : AbstractC1444.m5196(AbstractC4192.f11465).m5199(collection)) {
            this.f6449.m5914(this.f6450.mo6025(this.f6454.getElementName((AnnotationElement) interfaceC2073)));
            mo5950(this.f6454.getElementValue((AnnotationElement) interfaceC2073));
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m5961(Collection<? extends EncodedValue> collection) throws IOException {
        this.f6449.m5905(28, 0);
        this.f6449.m5914(collection.size());
        Iterator<? extends EncodedValue> it = collection.iterator();
        while (it.hasNext()) {
            mo5950(it.next());
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m5962(boolean z) throws IOException {
        this.f6449.m5905(31, z ? 1 : 0);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m5963(byte b) throws IOException {
        this.f6449.m5902(0, b);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m5964(char c) throws IOException {
        this.f6449.m5904(3, c);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m5965(double d) throws IOException {
        this.f6449.m5900(17, d);
    }

    /* JADX INFO: renamed from: ˈ */
    protected abstract void mo5950(EncodedValue encodedvalue) throws IOException;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m5966(FieldRefKey fieldrefkey) throws IOException {
        this.f6449.m5904(27, this.f6452.mo6025(fieldrefkey));
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m5967(FieldRefKey fieldrefkey) throws IOException {
        this.f6449.m5904(25, this.f6452.mo6025(fieldrefkey));
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m5968(float f) throws IOException {
        this.f6449.m5901(16, f);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m5969(int i) throws IOException {
        this.f6449.m5902(4, i);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m5970(long j) throws IOException {
        this.f6449.m5903(6, j);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m5971(MethodRefKey methodrefkey) throws IOException {
        this.f6449.m5904(26, this.f6453.mo6025(methodrefkey));
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public void m5972() throws IOException {
        this.f6449.write(30);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public void m5973(int i) throws IOException {
        this.f6449.m5902(2, i);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public void m5974(StringKey stringkey) throws IOException {
        this.f6449.m5904(23, this.f6450.mo6025(stringkey));
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public void m5975(TypeKey typekey) throws IOException {
        this.f6449.m5904(24, this.f6451.mo6025(typekey));
    }
}
