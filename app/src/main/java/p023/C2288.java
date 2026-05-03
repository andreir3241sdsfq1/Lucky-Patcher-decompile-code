package p023;

import com.google.common.collect.AbstractC1447;
import com.google.common.collect.AbstractC1478;
import com.google.common.collect.C1452;
import com.google.common.collect.C1484;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p003.C1896;
import p004.C1939;
import p011.InterfaceC2072;
import p011.InterfaceC2073;
import p011.InterfaceC2074;
import p011.InterfaceC2075;
import p011.InterfaceC2076;
import p011.InterfaceC2077;
import p011.InterfaceC2078;
import p011.InterfaceC2079;
import p011.InterfaceC2080;
import p011.InterfaceC2081;
import p012.InterfaceC2082;
import p013.InterfaceC2096;
import p013.InterfaceC2100;
import p014.InterfaceC2145;
import p015.InterfaceC2146;
import p015.InterfaceC2147;
import p015.InterfaceC2148;
import p015.InterfaceC2149;
import p015.InterfaceC2150;
import p015.InterfaceC2151;
import p016.InterfaceC2152;
import p016.InterfaceC2153;
import p016.InterfaceC2154;
import p016.InterfaceC2155;
import p016.InterfaceC2156;
import p016.InterfaceC2157;
import p016.InterfaceC2158;
import p016.InterfaceC2159;
import p016.InterfaceC2160;
import p016.InterfaceC2161;
import p016.InterfaceC2162;
import p016.InterfaceC2163;
import p016.InterfaceC2164;
import p016.InterfaceC2166;
import p016.InterfaceC2167;
import p016.InterfaceC2168;
import p018.C2184;
import p022.AbstractC2214;
import p023.AbstractC2257;
import p027.C2332;
import p035.C2556;
import p077.InterfaceC2924;
import p085.C3069;
import p124.AbstractC4194;
import p124.AbstractC4198;
import p138.C4444;
import p138.EnumC4440;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻﹳ.ᐧᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2288 extends AbstractC2214<C2303, C2303, C2310, C2310, C2287, C2278, C2297, C2244, C2236, C2240, C2304, C2275, C2282, AbstractC2257.InterfaceC2264, C2237, C2301, C2308, C2298, C2276, C2284, C2247, C2305, C2238, C2241> {

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private boolean f6556;

    /* JADX INFO: renamed from: ʻﹳ.ᐧᐧ$ʻ, reason: contains not printable characters */
    class C2289 implements InterfaceC2924<InterfaceC2079, C2283> {
        C2289() {
        }

        @Override // p077.InterfaceC2924
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2283 apply(InterfaceC2079 interfaceC2079) {
            return C2288.this.m6137(interfaceC2079);
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ᐧᐧ$ʼ, reason: contains not printable characters */
    class C2290 implements Comparator<Integer> {
        C2290() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(Integer num, Integer num2) {
            return num2.intValue() - num.intValue();
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ᐧᐧ$ʽ, reason: contains not printable characters */
    class C2291 implements InterfaceC2078 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f6559;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f6560;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f6561;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f6562;

        C2291(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
            this.f6559 = i;
            this.f6560 = arrayList;
            this.f6561 = arrayList2;
            this.f6562 = arrayList3;
        }

        @Override // p011.InterfaceC2078
        public Iterable<? extends InterfaceC2082> getDebugItems() {
            return this.f6562;
        }

        @Override // p011.InterfaceC2078
        public Iterable<? extends InterfaceC2096> getInstructions() {
            return this.f6560;
        }

        @Override // p011.InterfaceC2078
        public int getRegisterCount() {
            return this.f6559;
        }

        @Override // p011.InterfaceC2078
        public List<? extends InterfaceC2080<? extends InterfaceC2075>> getTryBlocks() {
            return this.f6561;
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ᐧᐧ$ʾ, reason: contains not printable characters */
    class C2292 extends AbstractC4198<InterfaceC2075> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f6564;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f6565;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ List f6566;

        C2292(int i, int i2, List list) {
            this.f6564 = i;
            this.f6565 = i2;
            this.f6566 = list;
        }

        @Override // p011.InterfaceC2080
        public int getCodeUnitCount() {
            return this.f6565;
        }

        @Override // p011.InterfaceC2080
        public List<? extends InterfaceC2075> getExceptionHandlers() {
            return this.f6566;
        }

        @Override // p011.InterfaceC2080
        public int getStartCodeAddress() {
            return this.f6564;
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ᐧᐧ$ʿ, reason: contains not printable characters */
    class C2293 extends AbstractC4194 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC2151 f6568;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ int f6569;

        C2293(InterfaceC2151 interfaceC2151, int i) {
            this.f6568 = interfaceC2151;
            this.f6569 = i;
        }

        @Override // p011.InterfaceC2075
        public String getExceptionType() {
            InterfaceC2151 interfaceC2151 = this.f6568;
            if (interfaceC2151 == null) {
                return null;
            }
            return interfaceC2151.getType();
        }

        @Override // p124.AbstractC4194, p011.InterfaceC2075
        public InterfaceC2151 getExceptionTypeReference() {
            return this.f6568;
        }

        @Override // p011.InterfaceC2075
        public int getHandlerCodeAddress() {
            return this.f6569;
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ᐧᐧ$ˆ, reason: contains not printable characters */
    class C2294 implements InterfaceC2924<InterfaceC2073, C2237> {
        C2294() {
        }

        @Override // p077.InterfaceC2924
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2237 apply(InterfaceC2073 interfaceC2073) {
            return C2288.this.m6144(interfaceC2073);
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ᐧᐧ$ˈ, reason: contains not printable characters */
    class C2295 implements InterfaceC2924<InterfaceC2158, AbstractC2257.InterfaceC2264> {
        C2295() {
        }

        @Override // p077.InterfaceC2924
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AbstractC2257.InterfaceC2264 apply(InterfaceC2158 interfaceC2158) {
            return C2288.this.m6148(interfaceC2158);
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ᐧᐧ$ˉ, reason: contains not printable characters */
    protected class C2296 extends AbstractC2214<C2303, C2303, C2310, C2310, C2287, C2278, C2297, C2244, C2236, C2240, C2304, C2275, C2282, AbstractC2257.InterfaceC2264, C2237, C2301, C2308, C2298, C2276, C2284, C2247, C2305, C2238, C2241>.AbstractC2221 {
        protected C2296() {
            super();
        }

        @Override // p022.AbstractC2214.AbstractC2221
        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2238 mo5951() {
            return new C2238(C2288.this);
        }

        @Override // p022.AbstractC2214.AbstractC2221
        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2241 mo5952() {
            return new C2241(C2288.this);
        }

        @Override // p022.AbstractC2214.AbstractC2221
        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2247 mo5953() {
            return new C2247(C2288.this);
        }

        @Override // p022.AbstractC2214.AbstractC2221
        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2276 mo5954() {
            return new C2276(C2288.this);
        }

        @Override // p022.AbstractC2214.AbstractC2221
        /* JADX INFO: renamed from: י, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2284 mo5955() {
            return new C2284(C2288.this);
        }

        @Override // p022.AbstractC2214.AbstractC2221
        /* JADX INFO: renamed from: ـ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2298 mo5956() {
            return new C2298(C2288.this);
        }

        @Override // p022.AbstractC2214.AbstractC2221
        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2301 mo5957() {
            return new C2301();
        }

        @Override // p022.AbstractC2214.AbstractC2221
        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2305 mo5958() {
            return new C2305(C2288.this);
        }

        @Override // p022.AbstractC2214.AbstractC2221
        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2308 mo5959() {
            return new C2308(C2288.this);
        }
    }

    public C2288(C4444 c4444) {
        super(c4444);
        this.f6556 = false;
    }

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    private AbstractC2257.C2270 m6136(InterfaceC2164 interfaceC2164) {
        return new AbstractC2257.C2270(((C2284) this.f6411).m6132(interfaceC2164.getValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    public C2283 m6137(InterfaceC2079 interfaceC2079) {
        return new C2283(((C2308) this.f6442).m6207(interfaceC2079.getType()), ((C2301) this.f6441).m6192(interfaceC2079.getName()), ((C2241) this.f6417).m6041(interfaceC2079.getAnnotations()));
    }

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    private List<C2283> m6138(List<? extends InterfaceC2079> list) {
        return list == null ? AbstractC1447.m5208() : AbstractC1447.m5207(C1452.m5242(list.iterator(), new C2289()));
    }

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    private AbstractC2257.C2273 m6139(InterfaceC2167 interfaceC2167) {
        return new AbstractC2257.C2273(((C2301) this.f6441).m6193(interfaceC2167.getValue()));
    }

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    private AbstractC2257.C2274 m6140(InterfaceC2168 interfaceC2168) {
        return new AbstractC2257.C2274(((C2308) this.f6442).m6207(interfaceC2168.getValue()));
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private InterfaceC2075 m6143(InterfaceC2075 interfaceC2075) {
        String exceptionType = interfaceC2075.getExceptionType();
        return new C2293(exceptionType == null ? null : m6158(exceptionType), interfaceC2075.getHandlerCodeAddress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    public C2237 m6144(InterfaceC2073 interfaceC2073) {
        return new C2237(((C2301) this.f6441).m6193(interfaceC2073.getName()), m6148(interfaceC2073.getValue()));
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private AbstractC2257.C2258 m6145(InterfaceC2152 interfaceC2152) {
        return new AbstractC2257.C2258(((C2308) this.f6442).m6207(interfaceC2152.getType()), m6162(interfaceC2152.getElements()));
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    private AbstractC2257.C2259 m6146(InterfaceC2153 interfaceC2153) {
        return new AbstractC2257.C2259(AbstractC1447.m5207(C1452.m5242(interfaceC2153.getValue().iterator(), new C2295())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    public AbstractC2257.InterfaceC2264 m6148(InterfaceC2158 interfaceC2158) {
        int valueType = interfaceC2158.getValueType();
        if (valueType == 0) {
            return new AbstractC2257.C2261(((InterfaceC2155) interfaceC2158).getValue());
        }
        if (valueType == 6) {
            return new AbstractC2257.C2269(((InterfaceC2163) interfaceC2158).getValue());
        }
        if (valueType == 2) {
            return new AbstractC2257.C2272(((InterfaceC2166) interfaceC2158).getValue());
        }
        if (valueType == 3) {
            return new AbstractC2257.C2262(((InterfaceC2156) interfaceC2158).getValue());
        }
        if (valueType == 4) {
            return new AbstractC2257.C2268(((InterfaceC2162) interfaceC2158).getValue());
        }
        if (valueType == 16) {
            return new AbstractC2257.C2267(((InterfaceC2161) interfaceC2158).getValue());
        }
        if (valueType == 17) {
            return new AbstractC2257.C2263(((InterfaceC2157) interfaceC2158).getValue());
        }
        switch (valueType) {
            case 23:
                return m6139((InterfaceC2167) interfaceC2158);
            case 24:
                return m6140((InterfaceC2168) interfaceC2158);
            case 25:
                return m6150((InterfaceC2160) interfaceC2158);
            case 26:
                return m6136((InterfaceC2164) interfaceC2158);
            case 27:
                return m6149((InterfaceC2159) interfaceC2158);
            case 28:
                return m6146((InterfaceC2153) interfaceC2158);
            case 29:
                return m6145((InterfaceC2152) interfaceC2158);
            case 30:
                return AbstractC2257.C2271.f6518;
            case 31:
                return ((InterfaceC2154) interfaceC2158).getValue() ? AbstractC2257.C2260.f6512 : AbstractC2257.C2260.f6513;
            default:
                throw new C2332("Unexpected encoded value type: %d", Integer.valueOf(interfaceC2158.getValueType()));
        }
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private AbstractC2257.C2265 m6149(InterfaceC2159 interfaceC2159) {
        return new AbstractC2257.C2265(((C2276) this.f6434).m6113(interfaceC2159.getValue()));
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    private AbstractC2257.C2266 m6150(InterfaceC2160 interfaceC2160) {
        return new AbstractC2257.C2266(((C2276) this.f6434).m6113(interfaceC2160.getValue()));
    }

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    public C2287 m6151(InterfaceC2147 interfaceC2147) {
        return ((C2298) this.f6432).m6186(interfaceC2147);
    }

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    public C2297 m6152(InterfaceC2148 interfaceC2148) {
        return ((C2284) this.f6411).m6132(interfaceC2148);
    }

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    AbstractC2257.InterfaceC2264 m6153(InterfaceC2158 interfaceC2158) {
        if (interfaceC2158 == null) {
            return null;
        }
        return m6148(interfaceC2158);
    }

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    public C2303 m6154(String str) {
        if (str != null) {
            return m6157(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    public C2310 m6155(String str) {
        if (str != null) {
            return m6158(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    public InterfaceC2300 m6156(InterfaceC2149 interfaceC2149) {
        if (interfaceC2149 instanceof InterfaceC2150) {
            return m6157(((InterfaceC2150) interfaceC2149).getString());
        }
        if (interfaceC2149 instanceof InterfaceC2151) {
            return m6158(((InterfaceC2151) interfaceC2149).getType());
        }
        if (interfaceC2149 instanceof InterfaceC2148) {
            return m6152((InterfaceC2148) interfaceC2149);
        }
        if (interfaceC2149 instanceof InterfaceC2146) {
            return m6164((InterfaceC2146) interfaceC2149);
        }
        if (interfaceC2149 instanceof InterfaceC2147) {
            return m6151((InterfaceC2147) interfaceC2149);
        }
        throw new IllegalArgumentException("Could not determine type of reference");
    }

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    public C2303 m6157(String str) {
        return ((C2301) this.f6441).m6193(str);
    }

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    public C2310 m6158(String str) {
        return ((C2308) this.f6442).m6207(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p022.AbstractC2214
    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo5947(AbstractC2214<C2303, C2303, C2310, C2310, C2287, C2278, C2297, C2244, C2236, C2240, C2304, C2275, C2282, AbstractC2257.InterfaceC2264, C2237, C2301, C2308, C2298, C2276, C2284, C2247, C2305, C2238, C2241>.C2220 c2220, AbstractC2257.InterfaceC2264 interfaceC2264) throws IOException {
        int valueType = interfaceC2264.getValueType();
        if (valueType == 0) {
            c2220.m5963(((InterfaceC2155) interfaceC2264).getValue());
            return;
        }
        if (valueType == 6) {
            c2220.m5970(((InterfaceC2163) interfaceC2264).getValue());
            return;
        }
        if (valueType == 2) {
            c2220.m5973(((InterfaceC2166) interfaceC2264).getValue());
            return;
        }
        if (valueType == 3) {
            c2220.m5964(((InterfaceC2156) interfaceC2264).getValue());
            return;
        }
        if (valueType == 4) {
            c2220.m5969(((InterfaceC2162) interfaceC2264).getValue());
            return;
        }
        if (valueType == 16) {
            c2220.m5968(((InterfaceC2161) interfaceC2264).getValue());
            return;
        }
        if (valueType == 17) {
            c2220.m5965(((InterfaceC2157) interfaceC2264).getValue());
            return;
        }
        switch (valueType) {
            case 23:
                c2220.m5974(((AbstractC2257.C2273) interfaceC2264).f6519);
                return;
            case 24:
                c2220.m5975(((AbstractC2257.C2274) interfaceC2264).f6520);
                return;
            case 25:
                c2220.m5967(((AbstractC2257.C2266) interfaceC2264).f6516);
                return;
            case 26:
                c2220.m5971(((AbstractC2257.C2270) interfaceC2264).f6517);
                return;
            case 27:
                c2220.m5966(((AbstractC2257.C2265) interfaceC2264).getValue());
                return;
            case 28:
                c2220.m5961(((AbstractC2257.C2259) interfaceC2264).f6511);
                return;
            case 29:
                AbstractC2257.C2258 c2258 = (AbstractC2257.C2258) interfaceC2264;
                c2220.m5960(c2258.f6509, c2258.f6510);
                return;
            case 30:
                c2220.m5972();
                return;
            case 31:
                c2220.m5962(((InterfaceC2154) interfaceC2264).getValue());
                return;
            default:
                throw new C2332("Unrecognized value type: %d", Integer.valueOf(interfaceC2264.getValueType()));
        }
    }

    @Override // p022.AbstractC2214
    /* JADX INFO: renamed from: ʿ */
    protected AbstractC2214<C2303, C2303, C2310, C2310, C2287, C2278, C2297, C2244, C2236, C2240, C2304, C2275, C2282, AbstractC2257.InterfaceC2264, C2237, C2301, C2308, C2298, C2276, C2284, C2247, C2305, C2238, C2241>.AbstractC2221 mo5946() {
        return new C2296();
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public InterfaceC2078 m6160(InterfaceC2078 interfaceC2078) {
        if (interfaceC2078 == null) {
            return null;
        }
        int registerCount = interfaceC2078.getRegisterCount();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (InterfaceC2096 interfaceC2096 : interfaceC2078.getInstructions()) {
            if (interfaceC2096 instanceof InterfaceC2081) {
                ((InterfaceC2081) interfaceC2096).mo5679(this);
            }
            arrayList.add(interfaceC2096);
        }
        List<? extends InterfaceC2080<? extends InterfaceC2075>> tryBlocks = interfaceC2078.getTryBlocks();
        ArrayList arrayList3 = new ArrayList(tryBlocks.size());
        Iterator<? extends InterfaceC2080<? extends InterfaceC2075>> it = tryBlocks.iterator();
        while (it.hasNext()) {
            arrayList3.add(m6161(it.next()));
        }
        return new C2291(registerCount, arrayList, arrayList3, arrayList2);
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public AbstractC4198<InterfaceC2075> m6161(InterfaceC2080 interfaceC2080) {
        int startCodeAddress = interfaceC2080.getStartCodeAddress();
        int codeUnitCount = interfaceC2080.getCodeUnitCount();
        List exceptionHandlers = interfaceC2080.getExceptionHandlers();
        ArrayList arrayList = new ArrayList(exceptionHandlers.size());
        Iterator it = exceptionHandlers.iterator();
        while (it.hasNext()) {
            arrayList.add(m6143((InterfaceC2075) it.next()));
        }
        return new C2292(startCodeAddress, codeUnitCount, arrayList);
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    Set<? extends C2237> m6162(Set<? extends InterfaceC2073> set) {
        return AbstractC1478.m5279(C1452.m5242(set.iterator(), new C2294()));
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    public C2244 m6163(InterfaceC2074 interfaceC2074) {
        Iterator<? extends InterfaceC2077> it;
        InterfaceC2078 interfaceC2078;
        InterfaceC2078 interfaceC2078M6160;
        InterfaceC2078 interfaceC20782;
        InterfaceC2096 interfaceC2096;
        Iterator<String[]> it2;
        int accessFlags;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.f6556) {
            for (InterfaceC2076 interfaceC2076 : interfaceC2074.getFields()) {
                try {
                    arrayList.add(m6166(interfaceC2076.getDefiningClass(), interfaceC2076.getName(), interfaceC2076.getType(), interfaceC2076.getAccessFlags(), interfaceC2076.getInitialValue(), interfaceC2076.getAnnotations()));
                } catch (RuntimeException e) {
                    System.err.println(interfaceC2074.getType());
                    e.printStackTrace();
                }
            }
            for (InterfaceC2077 interfaceC2077 : interfaceC2074.getMethods()) {
                try {
                    arrayList2.add(m6167(interfaceC2077.getDefiningClass(), interfaceC2077.getName(), interfaceC2077.getParameters(), interfaceC2077.getReturnType(), interfaceC2077.getAccessFlags(), interfaceC2077.getAnnotations(), m6160(interfaceC2077.getImplementation())));
                } catch (RuntimeException e2) {
                    System.err.println(interfaceC2074.getType());
                    e2.printStackTrace();
                }
            }
        } else {
            for (InterfaceC2076 interfaceC20762 : interfaceC2074.getFields()) {
                arrayList.add(m6166(interfaceC20762.getDefiningClass(), interfaceC20762.getName(), interfaceC20762.getType(), interfaceC20762.getAccessFlags(), interfaceC20762.getInitialValue(), interfaceC20762.getAnnotations()));
            }
            Iterator<? extends InterfaceC2077> it3 = interfaceC2074.getMethods().iterator();
            while (it3.hasNext()) {
                InterfaceC2077 next = it3.next();
                int accessFlags2 = next.getAccessFlags();
                if (next.getName().equals("attachBaseContext")) {
                    accessFlags2 = next.getAccessFlags() & (EnumC4440.FINAL.getValue() ^ (-1));
                }
                int i = accessFlags2;
                InterfaceC2078 implementation = next.getImplementation();
                ArrayList arrayList3 = new ArrayList();
                if (implementation != null) {
                    if (C3069.f9339.size() <= 0 || next.getDefiningClass().equals(C2556.f6948) || next.getDefiningClass().equals(C2556.f6950) || next.getDefiningClass().equals(C2556.f6952) || next.getDefiningClass().equals(C2556.f6958) || next.getDefiningClass().equals(C2556.f6946) || next.getDefiningClass().equals(C2556.f6956)) {
                        it = it3;
                        interfaceC2078M6160 = m6160(next.getImplementation());
                    } else {
                        Iterator it4 = AbstractC1447.m5205(implementation.getInstructions()).iterator();
                        C1896 c1896 = null;
                        int i2 = 0;
                        while (it4.hasNext()) {
                            InterfaceC2096 interfaceC20962 = (InterfaceC2096) it4.next();
                            if (interfaceC20962 instanceof InterfaceC2100) {
                                InterfaceC2100 interfaceC2100 = (InterfaceC2100) interfaceC20962;
                                if (interfaceC2100.getReferenceType() == 3) {
                                    InterfaceC2148 interfaceC2148 = (InterfaceC2148) interfaceC2100.getReference();
                                    if (interfaceC20962.getOpcode().f12322.equals("invoke-virtual")) {
                                        InterfaceC2148 interfaceC21482 = (InterfaceC2148) interfaceC2100.getReference();
                                        Iterator<String[]> it5 = C3069.f9339.iterator();
                                        while (it5.hasNext()) {
                                            String[] next2 = it5.next();
                                            Iterator<? extends InterfaceC2077> it6 = it3;
                                            Iterator it7 = it4;
                                            if (interfaceC21482.toString().equals(next2[0])) {
                                                InterfaceC2145 interfaceC2145 = (InterfaceC2145) interfaceC20962;
                                                ArrayList arrayList4 = new ArrayList();
                                                interfaceC2096 = interfaceC20962;
                                                it2 = it5;
                                                if (!interfaceC21482.getName().equals("bindService")) {
                                                    arrayList4.add(interfaceC2148.getDefiningClass());
                                                } else if (interfaceC2148.getDefiningClass().equals("Landroid/content/ContextWrapper;")) {
                                                    arrayList4.add("Landroid/content/ContextWrapper;");
                                                } else {
                                                    arrayList4.add("Landroid/content/Context;");
                                                }
                                                Iterator<? extends CharSequence> it8 = interfaceC2148.getParameterTypes().iterator();
                                                while (it8.hasNext()) {
                                                    arrayList4.add(it8.next().toString());
                                                }
                                                C2556.f6944 += next2[2];
                                                if (next2[1].equals("")) {
                                                    if (c1896 == null) {
                                                        c1896 = new C1896(implementation);
                                                    }
                                                    arrayList3.add(Integer.valueOf(i2));
                                                    interfaceC20782 = implementation;
                                                } else {
                                                    if (c1896 == null) {
                                                        c1896 = new C1896(implementation);
                                                    }
                                                    interfaceC20782 = implementation;
                                                    c1896.m5674(i2, new C1939(EnumC4442.f12126, interfaceC2145.getRegisterCount(), interfaceC2145.getRegisterC(), interfaceC2145.getRegisterD(), interfaceC2145.getRegisterE(), interfaceC2145.getRegisterF(), interfaceC2145.getRegisterG(), new C2184(next2[1], interfaceC21482.getName(), arrayList4, interfaceC2148.getReturnType())));
                                                }
                                            } else {
                                                interfaceC20782 = implementation;
                                                interfaceC2096 = interfaceC20962;
                                                it2 = it5;
                                            }
                                            it3 = it6;
                                            it4 = it7;
                                            interfaceC20962 = interfaceC2096;
                                            it5 = it2;
                                            implementation = interfaceC20782;
                                        }
                                    }
                                }
                            }
                            i2++;
                            it3 = it3;
                            it4 = it4;
                            implementation = implementation;
                        }
                        it = it3;
                        if (c1896 != null) {
                            if (arrayList3.size() > 0) {
                                Collections.sort(arrayList3, new C2290());
                                Iterator it9 = arrayList3.iterator();
                                while (it9.hasNext()) {
                                    c1896.m5676(((Integer) it9.next()).intValue());
                                }
                            }
                            interfaceC2078M6160 = m6160(c1896);
                        } else {
                            interfaceC2078M6160 = m6160(next.getImplementation());
                        }
                    }
                    interfaceC2078 = interfaceC2078M6160;
                } else {
                    it = it3;
                    interfaceC2078 = implementation;
                }
                arrayList2.add(m6167(next.getDefiningClass(), next.getName(), next.getParameters(), next.getReturnType(), i, next.getAnnotations(), interfaceC2078));
                it3 = it;
            }
        }
        String superclass = interfaceC2074.getSuperclass();
        if (C3069.f9338.size() > 0) {
            for (String[] strArr : C3069.f9338) {
                if (superclass.equals(strArr[0])) {
                    superclass = strArr[1];
                }
            }
        }
        String str = superclass;
        if (C3069.f9224 && interfaceC2074.getType().equals(C3069.f9225)) {
            System.out.println("lucky patcher:" + interfaceC2074.getType() + " " + interfaceC2074.getAccessFlags());
            accessFlags = interfaceC2074.getAccessFlags() & (EnumC4440.FINAL.getValue() ^ (-1));
        } else {
            accessFlags = interfaceC2074.getAccessFlags();
        }
        return m6165(interfaceC2074.getType(), accessFlags, str, interfaceC2074.getInterfaces(), interfaceC2074.getSourceFile(), interfaceC2074.getAnnotations(), arrayList, arrayList2);
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    public C2278 m6164(InterfaceC2146 interfaceC2146) {
        return ((C2276) this.f6434).m6113(interfaceC2146);
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    public C2244 m6165(String str, int i, String str2, List<String> list, String str3, Set<? extends InterfaceC2072> set, Iterable<? extends C2275> iterable, Iterable<? extends C2282> iterable2) {
        List<String> listM5208;
        if (list == null) {
            listM5208 = AbstractC1447.m5208();
        } else {
            HashSet hashSetM5307 = C1484.m5307(list);
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (hashSetM5307.contains(next)) {
                    hashSetM5307.remove(next);
                } else {
                    it.remove();
                }
            }
            listM5208 = list;
        }
        return ((C2247) this.f6415).m6082(new C2244(((C2308) this.f6442).m6207(str), i, ((C2308) this.f6442).m6206(str2), ((C2305) this.f6413).m6199(listM5208), ((C2301) this.f6441).m6192(str3), ((C2241) this.f6417).m6041(set), iterable, iterable2));
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    public C2275 m6166(String str, String str2, String str3, int i, InterfaceC2158 interfaceC2158, Set<? extends InterfaceC2072> set) {
        return new C2275(((C2276) this.f6434).m6112(str, str2, str3), i, m6153(interfaceC2158), ((C2241) this.f6417).m6041(set));
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    public C2282 m6167(String str, String str2, List<? extends InterfaceC2079> list, String str3, int i, Set<? extends InterfaceC2072> set, InterfaceC2078 interfaceC2078) {
        if (list == null) {
            list = AbstractC1447.m5208();
        }
        return new C2282(((C2284) this.f6411).m6131(str, str2, list, str3), m6138(list), i, ((C2241) this.f6417).m6041(set), interfaceC2078);
    }
}
