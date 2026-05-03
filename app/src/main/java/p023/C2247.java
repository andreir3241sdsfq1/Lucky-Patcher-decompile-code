package p023;

import com.google.common.collect.AbstractC1426;
import com.google.common.collect.AbstractC1444;
import com.google.common.collect.AbstractC1447;
import com.google.common.collect.C1398;
import com.google.common.collect.C1491;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import p003.C1896;
import p011.InterfaceC2075;
import p011.InterfaceC2076;
import p011.InterfaceC2078;
import p011.InterfaceC2080;
import p012.InterfaceC2082;
import p012.InterfaceC2083;
import p012.InterfaceC2085;
import p012.InterfaceC2088;
import p012.InterfaceC2089;
import p012.InterfaceC2090;
import p013.InterfaceC2096;
import p015.InterfaceC2150;
import p015.InterfaceC2151;
import p016.InterfaceC2158;
import p021.C2199;
import p022.C2212;
import p022.InterfaceC2211;
import p023.AbstractC2257;
import p027.AbstractC2326;
import p027.C2331;
import p027.C2332;
import p077.InterfaceC2924;
import p077.InterfaceC2939;

/* JADX INFO: renamed from: ʻﹳ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2247 extends C2235 implements InterfaceC2211<C2303, C2310, C2304, C2244, C2275, C2282, C2240, AbstractC2257.InterfaceC2264> {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static final InterfaceC2939<InterfaceC2076> f6494 = new C2249();

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static final InterfaceC2924<C2275, AbstractC2257.InterfaceC2264> f6495 = new C2250();

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static final InterfaceC2939<C2283> f6496 = new C2252();

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static final InterfaceC2924<C2283, C2240> f6497 = new C2253();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final ConcurrentMap<String, C2244> f6498;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private AbstractC1447<C2244> f6499;

    /* JADX INFO: renamed from: ʻﹳ.ˉ$ʻ, reason: contains not printable characters */
    class C2248 implements Map.Entry<C2244, Integer> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C2244 f6500;

        C2248(C2244 c2244) {
            this.f6500 = c2244;
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2244 getKey() {
            return this.f6500;
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Integer getValue() {
            return Integer.valueOf(this.f6500.f6489);
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Integer setValue(Integer num) {
            this.f6500.f6489 = num.intValue();
            return num;
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˉ$ʼ, reason: contains not printable characters */
    class C2249 implements InterfaceC2939<InterfaceC2076> {
        C2249() {
        }

        @Override // p077.InterfaceC2939
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean apply(InterfaceC2076 interfaceC2076) {
            InterfaceC2158 initialValue = interfaceC2076.getInitialValue();
            return (initialValue == null || C2199.m5849(initialValue)) ? false : true;
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˉ$ʽ, reason: contains not printable characters */
    class C2250 implements InterfaceC2924<C2275, AbstractC2257.InterfaceC2264> {
        C2250() {
        }

        @Override // p077.InterfaceC2924
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AbstractC2257.InterfaceC2264 apply(C2275 c2275) {
            AbstractC2257.InterfaceC2264 initialValue = c2275.getInitialValue();
            return initialValue == null ? AbstractC2257.m6101(c2275.getType()) : initialValue;
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˉ$ʾ, reason: contains not printable characters */
    class C2251 extends AbstractCollection<AbstractC2257.InterfaceC2264> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ SortedSet f6502;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f6503;

        C2251(SortedSet sortedSet, int i) {
            this.f6502 = sortedSet;
            this.f6503 = i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<AbstractC2257.InterfaceC2264> iterator() {
            return AbstractC1426.m5149(this.f6502).m5152(this.f6503 + 1).m5153(C2247.f6495).iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f6503 + 1;
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˉ$ʿ, reason: contains not printable characters */
    class C2252 implements InterfaceC2939<C2283> {
        C2252() {
        }

        @Override // p077.InterfaceC2939
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean apply(C2283 c2283) {
            return c2283.getAnnotations().size() > 0;
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˉ$ˆ, reason: contains not printable characters */
    class C2253 implements InterfaceC2924<C2283, C2240> {
        C2253() {
        }

        @Override // p077.InterfaceC2924
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2240 apply(C2283 c2283) {
            return c2283.getAnnotations();
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˉ$ˈ, reason: contains not printable characters */
    class C2254 extends AbstractC2326<C2240> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ List f6505;

        C2254(List list) {
            this.f6505 = list;
        }

        @Override // p027.AbstractC2326, java.util.AbstractSequentialList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<C2240> iterator() {
            return AbstractC1426.m5149(this.f6505).m5153(C2247.f6497).iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6505.size();
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˉ$ˉ, reason: contains not printable characters */
    class C2255 implements InterfaceC2924<C2283, C2303> {
        C2255() {
        }

        @Override // p077.InterfaceC2924
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2303 apply(C2283 c2283) {
            return c2283.f6544;
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˉ$ˊ, reason: contains not printable characters */
    class C2256 extends AbstractC2279<C2244> {
        C2256(Collection collection) {
            super(collection);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023.AbstractC2279
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo6034(C2244 c2244) {
            return c2244.f6489;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023.AbstractC2279
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo6035(C2244 c2244, int i) {
            int i2 = c2244.f6489;
            c2244.f6489 = i;
            return i2;
        }
    }

    public C2247(C2288 c2288) {
        super(c2288);
        this.f6498 = C1398.m5083();
        this.f6499 = null;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private C2303 m6054(InterfaceC2150 interfaceC2150) {
        if (interfaceC2150 == null) {
            return null;
        }
        try {
            return (C2303) interfaceC2150;
        } catch (ClassCastException unused) {
            throw new IllegalStateException("Only StringReference instances returned by DexBuilder.internStringReference or DexBuilder.internNullableStringReference may be used.");
        }
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private C2310 m6055(InterfaceC2151 interfaceC2151) {
        if (interfaceC2151 == null) {
            return null;
        }
        try {
            return (C2310) interfaceC2151;
        } catch (ClassCastException unused) {
            throw new IllegalStateException("Only TypeReference instances returned by DexBuilder.internTypeReference or DexBuilder.internNullableTypeReference may be used.");
        }
    }

    @Override // p022.InterfaceC2224
    public int getItemCount() {
        return this.f6498.size();
    }

    @Override // p022.InterfaceC2224
    public Collection<? extends Map.Entry<? extends C2244, Integer>> getItems() {
        return new C2256(this.f6498.values());
    }

    @Override // p022.InterfaceC2211
    public Collection<? extends C2244> getSortedClasses() {
        if (this.f6499 == null) {
            this.f6499 = AbstractC1444.m5197().m5199(this.f6498.values());
        }
        return this.f6499;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ʻ */
    public void mo5880(C2212<C2303, C2310> c2212, InterfaceC2082 interfaceC2082) throws IOException {
        switch (interfaceC2082.getDebugItemType()) {
            case 3:
                InterfaceC2090 interfaceC2090 = (InterfaceC2090) interfaceC2082;
                c2212.m5894(interfaceC2090.getCodeAddress(), interfaceC2090.getRegister(), m6054(interfaceC2090.getNameReference()), m6055(interfaceC2090.getTypeReference()), m6054(interfaceC2090.getSignatureReference()));
                return;
            case 4:
            default:
                throw new C2332("Unexpected debug item type: %d", Integer.valueOf(interfaceC2082.getDebugItemType()));
            case 5:
                InterfaceC2083 interfaceC2083 = (InterfaceC2083) interfaceC2082;
                c2212.m5888(interfaceC2083.getCodeAddress(), interfaceC2083.getRegister());
                return;
            case 6:
                InterfaceC2088 interfaceC2088 = (InterfaceC2088) interfaceC2082;
                c2212.m5892(interfaceC2088.getCodeAddress(), interfaceC2088.getRegister());
                return;
            case 7:
                c2212.m5891(interfaceC2082.getCodeAddress());
                return;
            case 8:
                c2212.m5889(interfaceC2082.getCodeAddress());
                return;
            case 9:
                InterfaceC2089 interfaceC2089 = (InterfaceC2089) interfaceC2082;
                c2212.m5893(interfaceC2089.getCodeAddress(), m6054(interfaceC2089.getSourceFileReference()));
                return;
            case 10:
                InterfaceC2085 interfaceC2085 = (InterfaceC2085) interfaceC2082;
                c2212.m5890(interfaceC2085.getCodeAddress(), interfaceC2085.getLineNumber());
                return;
        }
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2304 getInterfaces(C2244 c2244) {
        return c2244.f6482;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo5881(C2244 c2244, int i) {
        c2244.f6490 = i;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2240 getMethodAnnotations(C2282 c2282) {
        if (c2282.f6539.isEmpty()) {
            return null;
        }
        return c2282.f6539;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int getMethodAccessFlags(C2282 c2282) {
        return c2282.f6538;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Iterable<? extends C2303> getParameterNames(C2282 c2282) {
        return C1491.m5345(c2282.getParameters(), new C2255());
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public List<? extends C2240> getParameterAnnotations(C2282 c2282) {
        List<? extends C2283> parameters = c2282.getParameters();
        if (C1491.m5332(parameters, f6496)) {
            return new C2254(parameters);
        }
        return null;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Collection<? extends C2282> getSortedDirectMethods(C2244 c2244) {
        return c2244.m6046();
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Collection<? extends C2275> getSortedInstanceFields(C2244 c2244) {
        return c2244.m6048();
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Collection<? extends C2275> getSortedFields(C2244 c2244) {
        return c2244.getFields();
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Collection<? extends C2275> getSortedStaticFields(C2244 c2244) {
        return c2244.m6050();
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Collection<? extends C2282> getSortedMethods(C2244 c2244) {
        return c2244.getMethods();
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2303 getSourceFile(C2244 c2244) {
        return c2244.f6483;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Collection<? extends C2282> getSortedVirtualMethods(C2244 c2244) {
        return c2244.m6051();
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Collection<? extends AbstractC2257.InterfaceC2264> getStaticInitializers(C2244 c2244) {
        SortedSet<C2275> sortedSetM6050 = c2244.m6050();
        int iM6246 = C2331.m6246(sortedSetM6050, f6494);
        if (iM6246 > -1) {
            return new C2251(sortedSetM6050, iM6246);
        }
        return null;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: יי, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public List<? extends InterfaceC2080<? extends InterfaceC2075>> getTryBlocks(C2282 c2282) {
        InterfaceC2078 implementation = c2282.getImplementation();
        return implementation == null ? AbstractC1447.m5208() : implementation.getTryBlocks();
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ــ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int getRegisterCount(C2282 c2282) {
        InterfaceC2078 implementation = c2282.getImplementation();
        if (implementation == null) {
            return 0;
        }
        return implementation.getRegisterCount();
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void setAnnotationSetRefListOffset(C2282 c2282, int i) {
        c2282.f6541 = i;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int getAccessFlags(C2244 c2244) {
        return c2244.f6480;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2240 getFieldAnnotations(C2275 c2275) {
        if (c2275.f6524.isEmpty()) {
            return null;
        }
        return c2275.f6524;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int getAnnotationDirectoryOffset(C2244 c2244) {
        return c2244.f6491;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Iterable<? extends InterfaceC2096> getInstructions(C2282 c2282) {
        InterfaceC2078 implementation = c2282.getImplementation();
        if (implementation == null) {
            return null;
        }
        return implementation.getInstructions();
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int getAnnotationSetRefListOffset(C2282 c2282) {
        return c2282.f6541;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2310 getType(C2244 c2244) {
        return c2244.f6479;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2240 getClassAnnotations(C2244 c2244) {
        if (c2244.f6484.isEmpty()) {
            return null;
        }
        return c2244.f6484;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2310 getSuperclass(C2244 c2244) {
        return c2244.f6481;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Map.Entry<? extends C2244, Integer> getClassEntryByType(C2310 c2310) {
        C2244 c2244;
        if (c2310 == null || (c2244 = this.f6498.get(c2310.getType())) == null) {
            return null;
        }
        return new C2248(c2244);
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    C2244 m6082(C2244 c2244) {
        if (this.f6498.put(c2244.getType(), c2244) == null) {
            return c2244;
        }
        throw new C2332("Class %s has already been interned", c2244.getType());
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int getCodeItemOffset(C2282 c2282) {
        return c2282.f6542;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C1896 makeMutableMethodImplementation(C2282 c2282) {
        InterfaceC2078 implementation = c2282.getImplementation();
        return implementation instanceof C1896 ? (C1896) implementation : new C1896(implementation);
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Iterable<? extends InterfaceC2082> getDebugItems(C2282 c2282) {
        InterfaceC2078 implementation = c2282.getImplementation();
        if (implementation == null) {
            return null;
        }
        return implementation.getDebugItems();
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void setAnnotationDirectoryOffset(C2244 c2244, int i) {
        c2244.f6491 = i;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int mo5882(C2244 c2244) {
        return c2244.f6490;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void setCodeItemOffset(C2282 c2282, int i) {
        c2282.f6542 = i;
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2310 mo5883(InterfaceC2075 interfaceC2075) {
        return m6055(interfaceC2075.getExceptionTypeReference());
    }

    @Override // p022.InterfaceC2211
    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int getFieldAccessFlags(C2275 c2275) {
        return c2275.f6522;
    }
}
