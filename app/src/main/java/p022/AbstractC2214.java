package p022;

import com.google.common.collect.AbstractC1444;
import com.google.common.collect.AbstractC1447;
import com.google.common.collect.C1398;
import com.google.common.collect.C1465;
import com.google.common.collect.C1491;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.CharSequence;
import java.lang.Comparable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jf.dexlib2.dexbacked.raw.HeaderItem;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import p003.AbstractC1885;
import p003.C1896;
import p004.C1935;
import p007.C2023;
import p011.InterfaceC2072;
import p011.InterfaceC2073;
import p011.InterfaceC2075;
import p011.InterfaceC2080;
import p012.InterfaceC2082;
import p012.InterfaceC2085;
import p013.InterfaceC2096;
import p013.InterfaceC2099;
import p013.InterfaceC2100;
import p013.InterfaceC2106;
import p014.InterfaceC2110;
import p014.InterfaceC2111;
import p014.InterfaceC2112;
import p014.InterfaceC2113;
import p014.InterfaceC2114;
import p014.InterfaceC2115;
import p014.InterfaceC2116;
import p014.InterfaceC2117;
import p014.InterfaceC2118;
import p014.InterfaceC2119;
import p014.InterfaceC2120;
import p014.InterfaceC2121;
import p014.InterfaceC2122;
import p014.InterfaceC2123;
import p014.InterfaceC2124;
import p014.InterfaceC2125;
import p014.InterfaceC2126;
import p014.InterfaceC2127;
import p014.InterfaceC2128;
import p014.InterfaceC2129;
import p014.InterfaceC2130;
import p014.InterfaceC2131;
import p014.InterfaceC2132;
import p014.InterfaceC2133;
import p014.InterfaceC2134;
import p014.InterfaceC2135;
import p014.InterfaceC2136;
import p014.InterfaceC2137;
import p014.InterfaceC2138;
import p014.InterfaceC2139;
import p014.InterfaceC2140;
import p014.InterfaceC2141;
import p014.InterfaceC2142;
import p014.InterfaceC2143;
import p014.InterfaceC2144;
import p014.InterfaceC2145;
import p015.InterfaceC2146;
import p015.InterfaceC2147;
import p015.InterfaceC2148;
import p015.InterfaceC2150;
import p015.InterfaceC2151;
import p021.C2203;
import p021.C2204;
import p022.InterfaceC2209;
import p022.InterfaceC2210;
import p022.InterfaceC2211;
import p022.InterfaceC2223;
import p022.InterfaceC2227;
import p022.InterfaceC2231;
import p022.InterfaceC2232;
import p022.InterfaceC2233;
import p022.InterfaceC2234;
import p024.AbstractC2311;
import p024.C2315;
import p024.InterfaceC2312;
import p024.InterfaceC2313;
import p025.C2317;
import p027.C2331;
import p027.C2332;
import p124.AbstractC4190;
import p124.AbstractC4192;
import p138.C4444;
import p138.EnumC4440;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻⁱ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2214<StringKey extends CharSequence, StringRef extends InterfaceC2150, TypeKey extends CharSequence, TypeRef extends InterfaceC2151, ProtoRefKey extends InterfaceC2147, FieldRefKey extends InterfaceC2146, MethodRefKey extends InterfaceC2148, ClassKey extends Comparable<? super ClassKey>, AnnotationKey extends InterfaceC2072, AnnotationSetKey, TypeListKey, FieldKey, MethodKey, EncodedValue, AnnotationElement extends InterfaceC2073, StringSectionType extends InterfaceC2232<StringKey, StringRef>, TypeSectionType extends InterfaceC2234<StringKey, TypeKey, TypeRef>, ProtoSectionType extends InterfaceC2231<StringKey, TypeKey, ProtoRefKey, TypeListKey>, FieldSectionType extends InterfaceC2223<StringKey, TypeKey, FieldRefKey, FieldKey>, MethodSectionType extends InterfaceC2227<StringKey, TypeKey, ProtoRefKey, MethodRefKey, MethodKey>, ClassSectionType extends InterfaceC2211<StringKey, TypeKey, TypeListKey, ClassKey, FieldKey, MethodKey, AnnotationSetKey, EncodedValue>, TypeListSectionType extends InterfaceC2233<TypeKey, TypeListKey>, AnnotationSectionType extends InterfaceC2209<StringKey, TypeKey, AnnotationKey, AnnotationElement, EncodedValue>, AnnotationSetSectionType extends InterfaceC2210<AnnotationKey, AnnotationSetKey>> {

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private static Comparator<Map.Entry> f6409 = new C2215();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected final C4444 f6410;

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public final MethodSectionType f6411;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public final TypeListSectionType f6413;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public final ClassSectionType f6415;

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public final AnnotationSetSectionType f6417;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public final AnnotationSectionType f6419;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public final ProtoSectionType f6432;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public final FieldSectionType f6434;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public final StringSectionType f6441;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public final TypeSectionType f6442;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected int f6412 = 0;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected int f6414 = 0;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected int f6416 = 0;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected int f6418 = 0;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    protected int f6420 = 0;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    protected int f6421 = 0;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    protected int f6422 = 0;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    protected int f6423 = 0;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    protected int f6424 = 0;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    protected int f6425 = 0;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    protected int f6426 = 0;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    protected int f6427 = 0;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    protected int f6428 = 0;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    protected int f6429 = 0;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    protected int f6430 = 0;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    protected int f6431 = 0;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    protected int f6433 = 0;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    protected int f6435 = 0;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    protected int f6436 = 0;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    protected int f6437 = 0;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    protected int f6438 = 0;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    protected int f6439 = 0;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    protected int f6440 = 0;

    /* JADX INFO: renamed from: ʻⁱ.ˆ$ʻ, reason: contains not printable characters */
    class C2215 implements Comparator<Map.Entry> {
        C2215() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(Map.Entry entry, Map.Entry entry2) {
            return entry.getKey().toString().compareTo(entry2.getKey().toString());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: ʻⁱ.ˆ$ʼ, reason: contains not printable characters */
    class C2216<T> implements Comparator<Map.Entry<? extends T, ?>> {
        C2216() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(Map.Entry<? extends T, ?> entry, Map.Entry<? extends T, ?> entry2) {
            return ((Comparable) entry.getKey()).compareTo(entry2.getKey());
        }
    }

    /* JADX INFO: renamed from: ʻⁱ.ˆ$ʽ, reason: contains not printable characters */
    static /* synthetic */ class C2217 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final /* synthetic */ int[] f6443;

        static {
            int[] iArr = new int[EnumC4441.values().length];
            f6443 = iArr;
            try {
                iArr[EnumC4441.Format10t.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6443[EnumC4441.Format10x.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6443[EnumC4441.Format11n.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6443[EnumC4441.Format11x.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6443[EnumC4441.Format12x.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6443[EnumC4441.Format20bc.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6443[EnumC4441.Format20t.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6443[EnumC4441.Format21c.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6443[EnumC4441.Format21ih.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6443[EnumC4441.Format21lh.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6443[EnumC4441.Format21s.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6443[EnumC4441.Format21t.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f6443[EnumC4441.Format22b.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f6443[EnumC4441.Format22c.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f6443[EnumC4441.Format22cs.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f6443[EnumC4441.Format22s.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f6443[EnumC4441.Format22t.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f6443[EnumC4441.Format22x.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f6443[EnumC4441.Format23x.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f6443[EnumC4441.Format30t.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f6443[EnumC4441.Format31c.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f6443[EnumC4441.Format31i.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f6443[EnumC4441.Format31t.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f6443[EnumC4441.Format32x.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f6443[EnumC4441.Format35c.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f6443[EnumC4441.Format35mi.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f6443[EnumC4441.Format35ms.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f6443[EnumC4441.Format3rc.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f6443[EnumC4441.Format3rmi.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f6443[EnumC4441.Format3rms.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f6443[EnumC4441.Format45cc.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f6443[EnumC4441.Format4rcc.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f6443[EnumC4441.Format51l.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f6443[EnumC4441.ArrayPayload.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f6443[EnumC4441.PackedSwitchPayload.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f6443[EnumC4441.SparseSwitchPayload.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
        }
    }

    /* JADX INFO: renamed from: ʻⁱ.ˆ$ʾ, reason: contains not printable characters */
    private static class C2218<MethodKey> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        MethodKey f6444;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f6445;

        /* synthetic */ C2218(Object obj, int i, C2215 c2215) {
            this(obj, i);
        }

        private C2218(MethodKey methodkey, int i) {
            this.f6445 = i;
            this.f6444 = methodkey;
        }
    }

    /* JADX INFO: renamed from: ʻⁱ.ˆ$ʿ, reason: contains not printable characters */
    private static class C2219<EncodedValue> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        Collection<? extends EncodedValue> f6446;

        public boolean equals(Object obj) {
            if (!(obj instanceof C2219)) {
                return false;
            }
            C2219 c2219 = (C2219) obj;
            if (this.f6446.size() != c2219.f6446.size()) {
                return false;
            }
            return C1491.m5336(this.f6446, c2219.f6446);
        }

        public int hashCode() {
            return C2331.m6247(this.f6446);
        }
    }

    /* JADX INFO: renamed from: ʻⁱ.ˆ$ˆ, reason: contains not printable characters */
    protected class C2220 extends AbstractC2222<StringKey, TypeKey, FieldRefKey, MethodRefKey, AnnotationElement, EncodedValue> {
        /* synthetic */ C2220(AbstractC2214 abstractC2214, C2213 c2213, C2215 c2215) {
            this(c2213);
        }

        @Override // p022.AbstractC2222
        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        protected void mo5950(EncodedValue encodedvalue) throws IOException {
            AbstractC2214.this.mo5947(this, encodedvalue);
        }

        private C2220(C2213 c2213) {
            super(c2213, AbstractC2214.this.f6441, AbstractC2214.this.f6442, AbstractC2214.this.f6434, AbstractC2214.this.f6411, AbstractC2214.this.f6419);
        }
    }

    /* JADX INFO: renamed from: ʻⁱ.ˆ$ˈ, reason: contains not printable characters */
    public abstract class AbstractC2221 {
        public AbstractC2221() {
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public abstract AnnotationSectionType mo5951();

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public abstract AnnotationSetSectionType mo5952();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public abstract ClassSectionType mo5953();

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public abstract FieldSectionType mo5954();

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public abstract MethodSectionType mo5955();

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public abstract ProtoSectionType mo5956();

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public abstract StringSectionType mo5957();

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public abstract TypeListSectionType mo5958();

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public abstract TypeSectionType mo5959();
    }

    protected AbstractC2214(C4444 c4444) {
        this.f6410 = c4444;
        AbstractC2214<StringKey, StringRef, TypeKey, TypeRef, ProtoRefKey, FieldRefKey, MethodRefKey, ClassKey, AnnotationKey, AnnotationSetKey, TypeListKey, FieldKey, MethodKey, EncodedValue, AnnotationElement, StringSectionType, TypeSectionType, ProtoSectionType, FieldSectionType, MethodSectionType, ClassSectionType, TypeListSectionType, AnnotationSectionType, AnnotationSetSectionType>.AbstractC2221 abstractC2221Mo5946 = mo5946();
        this.f6441 = (StringSectionType) abstractC2221Mo5946.mo5957();
        this.f6442 = (TypeSectionType) abstractC2221Mo5946.mo5959();
        this.f6432 = (ProtoSectionType) abstractC2221Mo5946.mo5956();
        this.f6434 = (FieldSectionType) abstractC2221Mo5946.mo5954();
        this.f6411 = (MethodSectionType) abstractC2221Mo5946.mo5955();
        this.f6415 = (ClassSectionType) abstractC2221Mo5946.mo5953();
        this.f6413 = (TypeListSectionType) abstractC2221Mo5946.mo5958();
        this.f6419 = (AnnotationSectionType) abstractC2221Mo5946.mo5951();
        this.f6417 = (AnnotationSetSectionType) abstractC2221Mo5946.mo5952();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int m5916() {
        int i = this.f6441.getItems().size() > 0 ? 3 : 1;
        if (this.f6442.getItems().size() > 0) {
            i++;
        }
        if (this.f6432.getItems().size() > 0) {
            i++;
        }
        if (this.f6434.getItems().size() > 0) {
            i++;
        }
        if (this.f6411.getItems().size() > 0) {
            i++;
        }
        if (this.f6413.getItems().size() > 0) {
            i++;
        }
        if (this.f6435 > 0) {
            i++;
        }
        if (this.f6419.getItems().size() > 0) {
            i++;
        }
        if (this.f6417.getItems().size() > 0 || m5923()) {
            i++;
        }
        if (this.f6436 > 0) {
            i++;
        }
        if (this.f6437 > 0) {
            i++;
        }
        if (this.f6438 > 0) {
            i++;
        }
        if (this.f6439 > 0) {
            i++;
        }
        if (this.f6415.getItems().size() > 0) {
            i++;
        }
        if (this.f6440 > 0) {
            i++;
        }
        return i + 1;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static <T extends Comparable<? super T>> Comparator<Map.Entry<? extends T, ?>> m5917() {
        return new C2216();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private void m5918(C2213 c2213) throws IOException {
        c2213.m5898();
        this.f6424 = c2213.m5899();
        for (Map.Entry entry : this.f6413.getItems()) {
            c2213.m5898();
            entry.setValue(Integer.valueOf(c2213.m5899()));
            Collection types = this.f6413.getTypes(entry.getKey());
            c2213.m5906(types.size());
            Iterator it = types.iterator();
            while (it.hasNext()) {
                c2213.m5915(this.f6442.mo6026((CharSequence) it.next()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m5919(C1896 c1896) {
        List<AbstractC1885> instructions = c1896.getInstructions();
        for (int i = 0; i < instructions.size(); i++) {
            InterfaceC2096 interfaceC2096 = instructions.get(i);
            if (interfaceC2096.getOpcode() == EnumC4442.f12299) {
                InterfaceC2100 interfaceC2100 = (InterfaceC2100) interfaceC2096;
                if (this.f6441.mo6025((InterfaceC2150) interfaceC2100.getReference()) >= 65536) {
                    c1896.m5674(i, new C1935(EnumC4442.f12189, ((InterfaceC2099) interfaceC2096).getRegisterA(), interfaceC2100.getReference()));
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int m5920() {
        return (this.f6441.getItemCount() * 4) + 112 + (this.f6442.getItemCount() * 4) + (this.f6432.getItemCount() * 12) + (this.f6434.getItemCount() * 8) + (this.f6411.getItemCount() * 8) + (this.f6415.getItemCount() * 32);
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private void m5921(C2213 c2213) throws IOException {
        this.f6414 = c2213.m5899();
        ArrayList<Map.Entry> arrayListM5259 = C1465.m5259(this.f6442.getItems());
        Collections.sort(arrayListM5259, f6409);
        int i = 0;
        for (Map.Entry entry : arrayListM5259) {
            entry.setValue(Integer.valueOf(i));
            c2213.m5906(this.f6441.mo6026((CharSequence) this.f6442.getString((CharSequence) entry.getKey())));
            i++;
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static C2213 m5922(InterfaceC2313 interfaceC2313, int i) throws IOException {
        return new C2213(interfaceC2313.outputAt(i), i);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private boolean m5923() {
        return this.f6410.f12330 < 17;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private void m5924(C2213 c2213) throws IOException {
        c2213.m5898();
        this.f6429 = c2213.m5899();
        HashMap mapM5084 = C1398.m5084();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(65536);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        for (Comparable comparable : this.f6415.getSortedClasses()) {
            Collection<? extends FieldKey> sortedFields = this.f6415.getSortedFields(comparable);
            Collection<? extends MethodKey> sortedMethods = this.f6415.getSortedMethods(comparable);
            int size = (sortedFields.size() * 8) + (sortedMethods.size() * 16);
            if (size > byteBufferAllocate.capacity()) {
                byteBufferAllocate = ByteBuffer.allocate(size);
                byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            }
            byteBufferAllocate.clear();
            int i = 0;
            for (FieldKey fieldkey : sortedFields) {
                Object fieldAnnotations = this.f6415.getFieldAnnotations(fieldkey);
                if (fieldAnnotations != null) {
                    i++;
                    byteBufferAllocate.putInt(this.f6434.getFieldIndex(fieldkey));
                    byteBufferAllocate.putInt(this.f6417.getItemOffset(fieldAnnotations));
                }
            }
            int i2 = 0;
            for (MethodKey methodkey : sortedMethods) {
                Object methodAnnotations = this.f6415.getMethodAnnotations(methodkey);
                if (methodAnnotations != null) {
                    i2++;
                    byteBufferAllocate.putInt(this.f6411.getMethodIndex(methodkey));
                    byteBufferAllocate.putInt(this.f6417.getItemOffset(methodAnnotations));
                }
            }
            int i3 = 0;
            for (MethodKey methodkey2 : sortedMethods) {
                int annotationSetRefListOffset = this.f6415.getAnnotationSetRefListOffset(methodkey2);
                if (annotationSetRefListOffset != 0) {
                    i3++;
                    byteBufferAllocate.putInt(this.f6411.getMethodIndex(methodkey2));
                    byteBufferAllocate.putInt(annotationSetRefListOffset);
                }
            }
            Object classAnnotations = this.f6415.getClassAnnotations(comparable);
            if (i == 0 && i2 == 0 && i3 == 0) {
                if (classAnnotations != null) {
                    Integer num = (Integer) mapM5084.get(classAnnotations);
                    if (num != null) {
                        this.f6415.setAnnotationDirectoryOffset(comparable, num.intValue());
                    } else {
                        mapM5084.put(classAnnotations, Integer.valueOf(c2213.m5899()));
                    }
                }
            }
            this.f6437++;
            this.f6415.setAnnotationDirectoryOffset(comparable, c2213.m5899());
            c2213.m5906(this.f6417.getNullableItemOffset(classAnnotations));
            c2213.m5906(i);
            c2213.m5906(i2);
            c2213.m5906(i3);
            c2213.write(byteBufferAllocate.array(), 0, byteBufferAllocate.position());
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m5925(C2213 c2213) throws IOException {
        c2213.m5898();
        this.f6428 = c2213.m5899();
        HashMap mapM5084 = C1398.m5084();
        Iterator it = this.f6415.getSortedClasses().iterator();
        while (it.hasNext()) {
            for (MethodKey methodkey : this.f6415.getSortedMethods((Comparable) it.next())) {
                List<? extends AnnotationSetKey> parameterAnnotations = this.f6415.getParameterAnnotations(methodkey);
                if (parameterAnnotations != null) {
                    Integer num = (Integer) mapM5084.get(parameterAnnotations);
                    if (num != null) {
                        this.f6415.setAnnotationSetRefListOffset(methodkey, num.intValue());
                    } else {
                        c2213.m5898();
                        int iM5899 = c2213.m5899();
                        this.f6415.setAnnotationSetRefListOffset(methodkey, iM5899);
                        mapM5084.put(parameterAnnotations, Integer.valueOf(iM5899));
                        this.f6436++;
                        c2213.m5906(parameterAnnotations.size());
                        for (AnnotationSetKey annotationsetkey : parameterAnnotations) {
                            if (this.f6417.getAnnotations(annotationsetkey).size() > 0) {
                                c2213.m5906(this.f6417.getItemOffset(annotationsetkey));
                            } else if (m5923()) {
                                c2213.m5906(this.f6427);
                            } else {
                                c2213.m5906(0);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private void m5926(C2213 c2213) throws IOException {
        c2213.m5898();
        this.f6427 = c2213.m5899();
        if (m5923()) {
            c2213.m5906(0);
        }
        for (Map.Entry entry : this.f6417.getItems()) {
            AbstractC1447 abstractC1447M5199 = AbstractC1444.m5196(AbstractC4190.f11464).m5199(this.f6417.getAnnotations(entry.getKey()));
            c2213.m5898();
            entry.setValue(Integer.valueOf(c2213.m5899()));
            c2213.m5906(abstractC1447M5199.size());
            Iterator<E> it = abstractC1447M5199.iterator();
            while (it.hasNext()) {
                c2213.m5906(this.f6419.getItemOffset((InterfaceC2072) it.next()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m5927(C2213 c2213) throws IOException {
        C2220 c2220 = new C2220(this, c2213, null);
        this.f6426 = c2213.m5899();
        for (Map.Entry entry : this.f6419.getItems()) {
            entry.setValue(Integer.valueOf(c2213.m5899()));
            InterfaceC2072 interfaceC2072 = (InterfaceC2072) entry.getKey();
            c2213.m5913(this.f6419.getVisibility(interfaceC2072));
            c2213.m5914(this.f6442.mo6026((CharSequence) this.f6419.getType(interfaceC2072)));
            AbstractC1447<InterfaceC2073> abstractC1447M5199 = AbstractC1444.m5196(AbstractC4192.f11465).m5199(this.f6419.getElements(interfaceC2072));
            c2213.m5914(abstractC1447M5199.size());
            for (InterfaceC2073 interfaceC2073 : abstractC1447M5199) {
                c2213.m5914(this.f6441.mo6026((CharSequence) this.f6419.getElementName(interfaceC2073)));
                mo5947(c2220, this.f6419.getElementValue(interfaceC2073));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int m5928(C2213 c2213, C2213 c22132, int i, Map.Entry<? extends ClassKey, Integer> entry) throws IOException {
        if (entry == null || entry.getValue().intValue() != -1) {
            return i;
        }
        ClassKey key = entry.getKey();
        entry.setValue(0);
        ClassSectionType classsectiontype = this.f6415;
        int iM5928 = m5928(c2213, c22132, i, classsectiontype.getClassEntryByType(classsectiontype.getSuperclass(key)));
        Iterator it = this.f6413.getTypes(this.f6415.getInterfaces(key)).iterator();
        while (it.hasNext()) {
            iM5928 = m5928(c2213, c22132, iM5928, this.f6415.getClassEntryByType((CharSequence) it.next()));
        }
        int i2 = iM5928 + 1;
        entry.setValue(Integer.valueOf(iM5928));
        c2213.m5906(this.f6442.mo6026(this.f6415.getType(key)));
        c2213.m5906(this.f6415.getAccessFlags(key));
        c2213.m5906(this.f6442.getNullableItemIndex(this.f6415.getSuperclass(key)));
        c2213.m5906(this.f6413.getNullableItemOffset(this.f6415.getInterfaces(key)));
        c2213.m5906(this.f6441.getNullableItemIndex(this.f6415.getSourceFile(key)));
        c2213.m5906(this.f6415.getAnnotationDirectoryOffset(key));
        Collection<? extends FieldKey> sortedStaticFields = this.f6415.getSortedStaticFields(key);
        Collection<? extends FieldKey> sortedInstanceFields = this.f6415.getSortedInstanceFields(key);
        Collection<? extends MethodKey> sortedDirectMethods = this.f6415.getSortedDirectMethods(key);
        Collection<? extends MethodKey> sortedVirtualMethods = this.f6415.getSortedVirtualMethods(key);
        boolean z = sortedStaticFields.size() > 0 || sortedInstanceFields.size() > 0 || sortedDirectMethods.size() > 0 || sortedVirtualMethods.size() > 0;
        if (z) {
            c2213.m5906(c22132.m5899());
        } else {
            c2213.m5906(0);
        }
        c2213.m5906(this.f6415.mo5882(key));
        if (z) {
            this.f6440++;
            c22132.m5914(sortedStaticFields.size());
            c22132.m5914(sortedInstanceFields.size());
            c22132.m5914(sortedDirectMethods.size());
            c22132.m5914(sortedVirtualMethods.size());
            m5935(c22132, sortedStaticFields);
            m5935(c22132, sortedInstanceFields);
            m5937(c22132, sortedDirectMethods);
            m5937(c22132, sortedVirtualMethods);
        }
        return i2;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private void m5929(C2213 c2213, C2213 c22132) throws IOException {
        this.f6421 = c2213.m5899();
        this.f6423 = c22132.m5899();
        ArrayList arrayListM5259 = C1465.m5259(this.f6415.getItems());
        Collections.sort(arrayListM5259, m5917());
        Iterator it = arrayListM5259.iterator();
        int iM5928 = 0;
        while (it.hasNext()) {
            iM5928 = m5928(c2213, c22132, iM5928, (Map.Entry) it.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private int m5930(C2213 c2213, ByteArrayOutputStream byteArrayOutputStream, MethodKey methodkey, List<? extends InterfaceC2080<? extends InterfaceC2075>> list, Iterable<? extends InterfaceC2096> iterable, int i) throws IOException {
        if (iterable == null && i == 0) {
            return -1;
        }
        this.f6439++;
        c2213.m5898();
        int iM5899 = c2213.m5899();
        c2213.m5915(this.f6415.getRegisterCount(methodkey));
        c2213.m5915(C2204.m5855(this.f6413.getTypes(this.f6432.getParameters(this.f6411.getPrototype(methodkey))), EnumC4440.STATIC.m9967(this.f6415.getMethodAccessFlags(methodkey))));
        if (iterable != null) {
            List<InterfaceC2080> listM6218 = C2317.m6218(list);
            int i2 = 0;
            int codeUnits = 0;
            for (InterfaceC2096 interfaceC2096 : iterable) {
                codeUnits += interfaceC2096.getCodeUnits();
                if (interfaceC2096.getOpcode().f12323 == 3) {
                    InterfaceC2148 interfaceC2148 = (InterfaceC2148) ((InterfaceC2100) interfaceC2096).getReference();
                    EnumC4442 opcode = interfaceC2096.getOpcode();
                    int registerCount = C2203.m5853(opcode) ? ((InterfaceC2106) interfaceC2096).getRegisterCount() : C2204.m5856(interfaceC2148, C2203.m5854(opcode));
                    if (registerCount > i2) {
                        i2 = registerCount;
                    }
                }
            }
            c2213.m5915(i2);
            c2213.m5915(listM6218.size());
            c2213.m5906(i);
            C2225 c2225M5983 = C2225.m5983(this.f6410, c2213, this.f6441, this.f6442, this.f6434, this.f6411, this.f6432);
            c2213.m5906(codeUnits);
            int codeUnits2 = 0;
            for (InterfaceC2096 interfaceC20962 : iterable) {
                try {
                    switch (C2217.f6443[interfaceC20962.getOpcode().f12324.ordinal()]) {
                        case 1:
                            c2225M5983.m5993((InterfaceC2112) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 2:
                            c2225M5983.m5995((InterfaceC2114) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 3:
                            c2225M5983.m5997((InterfaceC2116) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 4:
                            c2225M5983.m5999((InterfaceC2118) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 5:
                            c2225M5983.m6001((InterfaceC2120) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 6:
                            c2225M5983.m6003((InterfaceC2122) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 7:
                            c2225M5983.m6005((InterfaceC2123) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 8:
                            c2225M5983.m6006((InterfaceC2125) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 9:
                            c2225M5983.m6008((InterfaceC2126) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 10:
                            c2225M5983.m6009((InterfaceC2127) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 11:
                            c2225M5983.m6011((InterfaceC2128) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 12:
                            c2225M5983.m6013((InterfaceC2129) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 13:
                            c2225M5983.m6014((InterfaceC2130) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 14:
                            c2225M5983.m6015((InterfaceC2131) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 15:
                            c2225M5983.m6016((InterfaceC2133) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 16:
                            c2225M5983.m6017((InterfaceC2134) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 17:
                            c2225M5983.m6018((InterfaceC2136) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 18:
                            c2225M5983.m6019((InterfaceC2138) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 19:
                            c2225M5983.m6020((InterfaceC2139) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 20:
                            c2225M5983.m6010((InterfaceC2140) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 21:
                            c2225M5983.m6012((InterfaceC2141) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 22:
                            c2225M5983.m5985((InterfaceC2142) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 23:
                            c2225M5983.m5987((InterfaceC2143) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 24:
                            c2225M5983.m5986((InterfaceC2144) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 25:
                            c2225M5983.m5989((InterfaceC2145) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 26:
                            c2225M5983.m5988((InterfaceC2135) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 27:
                            c2225M5983.m6007((InterfaceC2137) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 28:
                            c2225M5983.m5990((InterfaceC2111) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 29:
                            c2225M5983.m5994((InterfaceC2115) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 30:
                            c2225M5983.m5992((InterfaceC2113) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 31:
                            c2225M5983.m5998((InterfaceC2119) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 32:
                            c2225M5983.m5996((InterfaceC2117) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 33:
                            c2225M5983.m6002((InterfaceC2132) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 34:
                            c2225M5983.m5991((InterfaceC2110) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 35:
                            c2225M5983.m6000((InterfaceC2121) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        case 36:
                            c2225M5983.m6004((InterfaceC2124) interfaceC20962);
                            continue;
                            codeUnits2 += interfaceC20962.getCodeUnits();
                            break;
                        default:
                            throw new C2332("Unsupported instruction format: %s", interfaceC20962.getOpcode().f12324);
                    }
                } catch (RuntimeException e) {
                    throw new C2332(e, "Error while writing instruction at code offset 0x%x", Integer.valueOf(codeUnits2));
                }
                throw new C2332(e, "Error while writing instruction at code offset 0x%x", Integer.valueOf(codeUnits2));
            }
            if (listM6218.size() > 0) {
                c2213.m5898();
                HashMap mapM5084 = C1398.m5084();
                Iterator it = listM6218.iterator();
                while (it.hasNext()) {
                    mapM5084.put(((InterfaceC2080) it.next()).getExceptionHandlers(), 0);
                }
                C2213.m5897(byteArrayOutputStream, mapM5084.size());
                for (InterfaceC2080 interfaceC2080 : listM6218) {
                    int startCodeAddress = interfaceC2080.getStartCodeAddress();
                    int codeUnitCount = (interfaceC2080.getCodeUnitCount() + startCodeAddress) - startCodeAddress;
                    c2213.m5906(startCodeAddress);
                    c2213.m5915(codeUnitCount);
                    if (interfaceC2080.getExceptionHandlers().size() == 0) {
                        throw new C2332("No exception handlers for the try block!", new Object[0]);
                    }
                    Integer num = (Integer) mapM5084.get(interfaceC2080.getExceptionHandlers());
                    if (num.intValue() != 0) {
                        c2213.m5915(num.intValue());
                    } else {
                        int size = byteArrayOutputStream.size();
                        Integer numValueOf = Integer.valueOf(size);
                        c2213.m5915(size);
                        mapM5084.put(interfaceC2080.getExceptionHandlers(), numValueOf);
                        int size2 = interfaceC2080.getExceptionHandlers().size();
                        if (((InterfaceC2075) interfaceC2080.getExceptionHandlers().get(size2 - 1)).getExceptionType() == null) {
                            size2 = (size2 * (-1)) + 1;
                        }
                        C2213.m5896(byteArrayOutputStream, size2);
                        for (InterfaceC2075 interfaceC2075 : interfaceC2080.getExceptionHandlers()) {
                            CharSequence charSequenceMo5883 = this.f6415.mo5883(interfaceC2075);
                            int handlerCodeAddress = interfaceC2075.getHandlerCodeAddress();
                            if (charSequenceMo5883 != null) {
                                C2213.m5897(byteArrayOutputStream, this.f6442.mo6026(charSequenceMo5883));
                                C2213.m5897(byteArrayOutputStream, handlerCodeAddress);
                            } else {
                                C2213.m5897(byteArrayOutputStream, handlerCodeAddress);
                            }
                        }
                    }
                }
                if (byteArrayOutputStream.size() > 0) {
                    byteArrayOutputStream.writeTo(c2213);
                    byteArrayOutputStream.reset();
                }
            }
        } else {
            c2213.m5915(0);
            c2213.m5915(0);
            c2213.m5906(i);
            c2213.m5906(0);
        }
        return iM5899;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private void m5931(C2213 c2213, AbstractC2311 abstractC2311) throws IOException {
        List<? extends InterfaceC2080<? extends InterfaceC2075>> tryBlocks;
        Iterable<? extends InterfaceC2096> instructions;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f6430 = c2213.m5899();
        C2212 c2212 = new C2212(this.f6441, this.f6442, c2213);
        C2213 c22132 = new C2213(abstractC2311, 0);
        ArrayList<C2218> arrayListM5258 = C1465.m5258();
        for (Comparable comparable : this.f6415.getSortedClasses()) {
            for (Object obj : C1491.m5335(this.f6415.getSortedDirectMethods(comparable), this.f6415.getSortedVirtualMethods(comparable))) {
                List<? extends InterfaceC2080<? extends InterfaceC2075>> tryBlocks2 = this.f6415.getTryBlocks(obj);
                Iterable<? extends InterfaceC2096> instructions2 = this.f6415.getInstructions(obj);
                Iterable<? extends InterfaceC2082> debugItems = this.f6415.getDebugItems(obj);
                if (instructions2 == null || !this.f6441.hasJumboIndexes()) {
                    tryBlocks = tryBlocks2;
                    instructions = instructions2;
                } else {
                    for (InterfaceC2096 interfaceC2096 : instructions2) {
                        if (interfaceC2096.getOpcode() == EnumC4442.f12299 && this.f6441.mo6025((InterfaceC2150) ((InterfaceC2100) interfaceC2096).getReference()) >= 65536) {
                            C1896 c1896MakeMutableMethodImplementation = this.f6415.makeMutableMethodImplementation(obj);
                            m5919(c1896MakeMutableMethodImplementation);
                            instructions = c1896MakeMutableMethodImplementation.getInstructions();
                            tryBlocks = c1896MakeMutableMethodImplementation.getTryBlocks();
                            debugItems = c1896MakeMutableMethodImplementation.getDebugItems();
                            break;
                        }
                    }
                    tryBlocks = tryBlocks2;
                    instructions = instructions2;
                }
                ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
                try {
                    int iM5930 = m5930(c22132, byteArrayOutputStream, obj, tryBlocks, instructions, m5932(c2213, c2212, this.f6415.getParameterNames(obj), debugItems));
                    if (iM5930 != -1) {
                        arrayListM5258.add(new C2218(obj, iM5930, null));
                    }
                    byteArrayOutputStream = byteArrayOutputStream2;
                } catch (RuntimeException e) {
                    throw new C2332(e, "Exception occurred while writing code_item for method %s", this.f6411.getMethodReference(obj));
                }
            }
        }
        c2213.m5898();
        this.f6431 = c2213.m5899();
        c22132.close();
        abstractC2311.mo6211(c2213);
        abstractC2311.close();
        for (C2218 c2218 : arrayListM5258) {
            this.f6415.setCodeItemOffset(c2218.f6444, this.f6431 + c2218.f6445);
        }
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private int m5932(C2213 c2213, C2212<StringKey, TypeKey> c2212, Iterable<? extends StringKey> iterable, Iterable<? extends InterfaceC2082> iterable2) throws IOException {
        int iM5341;
        int i;
        int lineNumber;
        if (iterable != null) {
            iM5341 = C1491.m5341(iterable);
            Iterator<? extends StringKey> it = iterable.iterator();
            i = -1;
            int i2 = 0;
            while (it.hasNext()) {
                if (it.next() != null) {
                    i = i2;
                }
                i2++;
            }
        } else {
            iM5341 = 0;
            i = -1;
        }
        if (i == -1 && (iterable2 == null || C1491.m5339(iterable2))) {
            return 0;
        }
        this.f6438++;
        int iM5899 = c2213.m5899();
        if (iterable2 != null) {
            for (InterfaceC2082 interfaceC2082 : iterable2) {
                if (interfaceC2082 instanceof InterfaceC2085) {
                    lineNumber = ((InterfaceC2085) interfaceC2082).getLineNumber();
                    break;
                }
            }
            lineNumber = 0;
        } else {
            lineNumber = 0;
        }
        c2213.m5914(lineNumber);
        c2213.m5914(iM5341);
        if (iterable != null) {
            int i3 = 0;
            for (StringKey stringkey : iterable) {
                if (i3 == iM5341) {
                    break;
                }
                i3++;
                c2213.m5914(this.f6441.getNullableItemIndex(stringkey) + 1);
            }
        }
        if (iterable2 != null) {
            c2212.m5887(lineNumber);
            Iterator<? extends InterfaceC2082> it2 = iterable2.iterator();
            while (it2.hasNext()) {
                this.f6415.mo5880(c2212, it2.next());
            }
        }
        c2213.write(0);
        return iM5899;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private void m5933(C2213 c2213) throws IOException {
        AbstractC2214<StringKey, StringRef, TypeKey, TypeRef, ProtoRefKey, FieldRefKey, MethodRefKey, ClassKey, AnnotationKey, AnnotationSetKey, TypeListKey, FieldKey, MethodKey, EncodedValue, AnnotationElement, StringSectionType, TypeSectionType, ProtoSectionType, FieldSectionType, MethodSectionType, ClassSectionType, TypeListSectionType, AnnotationSectionType, AnnotationSetSectionType>.C2220 c2220 = new C2220(this, c2213, null);
        this.f6425 = c2213.m5899();
        HashMap mapM5084 = C1398.m5084();
        C2219 c2219 = new C2219();
        for (Comparable comparable : this.f6415.getSortedClasses()) {
            Collection<? extends EncodedValue> staticInitializers = this.f6415.getStaticInitializers(comparable);
            if (staticInitializers != null && staticInitializers.size() > 0) {
                c2219.f6446 = staticInitializers;
                Integer num = (Integer) mapM5084.get(c2219);
                if (num != null) {
                    this.f6415.mo5881(comparable, num.intValue());
                } else {
                    int iM5899 = c2213.m5899();
                    mapM5084.put(c2219, Integer.valueOf(iM5899));
                    this.f6415.mo5881(comparable, iM5899);
                    c2219 = new C2219();
                    this.f6435++;
                    c2213.m5914(staticInitializers.size());
                    Iterator<? extends EncodedValue> it = staticInitializers.iterator();
                    while (it.hasNext()) {
                        mo5947(c2220, it.next());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private void m5934(C2213 c2213, int i, int i2) throws IOException {
        c2213.m5906(i);
        if (i > 0) {
            c2213.m5906(i2);
        } else {
            c2213.m5906(0);
        }
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private void m5935(C2213 c2213, Collection<? extends FieldKey> collection) throws IOException {
        int i = 0;
        for (FieldKey fieldkey : collection) {
            int fieldIndex = this.f6434.getFieldIndex(fieldkey);
            c2213.m5914(fieldIndex - i);
            c2213.m5914(this.f6415.getFieldAccessFlags(fieldkey));
            i = fieldIndex;
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private void m5936(C2213 c2213, C2213 c22132) throws IOException {
        this.f6412 = c2213.m5899();
        this.f6422 = c22132.m5899();
        ArrayList<Map.Entry> arrayListM5259 = C1465.m5259(this.f6441.getItems());
        Collections.sort(arrayListM5259, f6409);
        int i = 0;
        for (Map.Entry entry : arrayListM5259) {
            int i2 = i + 1;
            entry.setValue(Integer.valueOf(i));
            c2213.m5906(c22132.m5899());
            String string = ((CharSequence) entry.getKey()).toString();
            c22132.m5914(string.length());
            c22132.m5912(string);
            c22132.write(0);
            i = i2;
        }
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private void m5937(C2213 c2213, Collection<? extends MethodKey> collection) throws IOException {
        int i = 0;
        for (MethodKey methodkey : collection) {
            int methodIndex = this.f6411.getMethodIndex(methodkey);
            c2213.m5914(methodIndex - i);
            c2213.m5914(this.f6415.getMethodAccessFlags(methodkey));
            c2213.m5914(this.f6415.getCodeItemOffset(methodkey));
            i = methodIndex;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private void m5938(C2213 c2213) throws IOException {
        this.f6418 = c2213.m5899();
        ArrayList<Map.Entry> arrayListM5259 = C1465.m5259(this.f6434.getItems());
        Collections.sort(arrayListM5259, m5917());
        int i = 0;
        for (Map.Entry entry : arrayListM5259) {
            int i2 = i + 1;
            entry.setValue(Integer.valueOf(i));
            InterfaceC2146 interfaceC2146 = (InterfaceC2146) entry.getKey();
            c2213.m5915(this.f6442.mo6026((CharSequence) this.f6434.mo5978(interfaceC2146)));
            c2213.m5915(this.f6442.mo6026((CharSequence) this.f6434.mo5976(interfaceC2146)));
            c2213.m5906(this.f6441.mo6026((CharSequence) this.f6434.mo5977(interfaceC2146)));
            i = i2;
        }
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private void m5939(C2213 c2213, int i, int i2) throws IOException {
        c2213.write(C2023.m5780(this.f6410.f12330));
        c2213.m5906(0);
        c2213.write(new byte[20]);
        c2213.m5906(i2);
        c2213.m5906(112);
        c2213.m5906(HeaderItem.LITTLE_ENDIAN_TAG);
        c2213.m5906(0);
        c2213.m5906(0);
        c2213.m5906(this.f6433);
        m5934(c2213, this.f6441.getItems().size(), this.f6412);
        m5934(c2213, this.f6442.getItems().size(), this.f6414);
        m5934(c2213, this.f6432.getItems().size(), this.f6416);
        m5934(c2213, this.f6434.getItems().size(), this.f6418);
        m5934(c2213, this.f6411.getItems().size(), this.f6420);
        m5934(c2213, this.f6415.getItems().size(), this.f6421);
        c2213.m5906(i2 - i);
        c2213.m5906(i);
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private void m5940(C2213 c2213) throws IOException {
        c2213.m5898();
        this.f6433 = c2213.m5899();
        c2213.m5906(m5916());
        m5941(c2213, 0, 1, 0);
        m5941(c2213, 1, this.f6441.getItems().size(), this.f6412);
        m5941(c2213, 2, this.f6442.getItems().size(), this.f6414);
        m5941(c2213, 3, this.f6432.getItems().size(), this.f6416);
        m5941(c2213, 4, this.f6434.getItems().size(), this.f6418);
        m5941(c2213, 5, this.f6411.getItems().size(), this.f6420);
        m5941(c2213, 6, this.f6415.getItems().size(), this.f6421);
        m5941(c2213, ItemType.STRING_DATA_ITEM, this.f6441.getItems().size(), this.f6422);
        m5941(c2213, ItemType.TYPE_LIST, this.f6413.getItems().size(), this.f6424);
        m5941(c2213, ItemType.ENCODED_ARRAY_ITEM, this.f6435, this.f6425);
        m5941(c2213, ItemType.ANNOTATION_ITEM, this.f6419.getItems().size(), this.f6426);
        m5941(c2213, ItemType.ANNOTATION_SET_ITEM, this.f6417.getItems().size() + (m5923() ? 1 : 0), this.f6427);
        m5941(c2213, ItemType.ANNOTATION_SET_REF_LIST, this.f6436, this.f6428);
        m5941(c2213, ItemType.ANNOTATION_DIRECTORY_ITEM, this.f6437, this.f6429);
        m5941(c2213, ItemType.DEBUG_INFO_ITEM, this.f6438, this.f6430);
        m5941(c2213, ItemType.CODE_ITEM, this.f6439, this.f6431);
        m5941(c2213, ItemType.CLASS_DATA_ITEM, this.f6440, this.f6423);
        m5941(c2213, 4096, 1, this.f6433);
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private void m5941(C2213 c2213, int i, int i2, int i3) throws IOException {
        if (i2 > 0) {
            c2213.m5915(i);
            c2213.m5915(0);
            c2213.m5906(i2);
            c2213.m5906(i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private void m5942(C2213 c2213) throws IOException {
        this.f6420 = c2213.m5899();
        ArrayList<Map.Entry> arrayListM5259 = C1465.m5259(this.f6411.getItems());
        Collections.sort(arrayListM5259, m5917());
        int i = 0;
        for (Map.Entry entry : arrayListM5259) {
            int i2 = i + 1;
            entry.setValue(Integer.valueOf(i));
            InterfaceC2148 interfaceC2148 = (InterfaceC2148) entry.getKey();
            c2213.m5915(this.f6442.mo6026((CharSequence) this.f6411.mo6022(interfaceC2148)));
            c2213.m5915(this.f6432.mo6026(this.f6411.mo6024(interfaceC2148)));
            c2213.m5906(this.f6441.mo6026((CharSequence) this.f6411.mo6023(interfaceC2148)));
            i = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private void m5943(C2213 c2213) throws IOException {
        this.f6416 = c2213.m5899();
        ArrayList<Map.Entry> arrayListM5259 = C1465.m5259(this.f6432.getItems());
        Collections.sort(arrayListM5259, m5917());
        int i = 0;
        for (Map.Entry entry : arrayListM5259) {
            int i2 = i + 1;
            entry.setValue(Integer.valueOf(i));
            InterfaceC2147 interfaceC2147 = (InterfaceC2147) entry.getKey();
            c2213.m5906(this.f6441.mo6026((CharSequence) this.f6432.getShorty(interfaceC2147)));
            c2213.m5906(this.f6442.mo6026((CharSequence) this.f6432.getReturnType(interfaceC2147)));
            c2213.m5906(this.f6413.getNullableItemOffset(this.f6432.getParameters(interfaceC2147)));
            i = i2;
        }
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public void m5944(InterfaceC2313 interfaceC2313) throws IOException {
        m5945(interfaceC2313, C2315.m6212());
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public void m5945(InterfaceC2313 interfaceC2313, InterfaceC2312 interfaceC2312) throws IOException {
        try {
            int iM5920 = m5920();
            C2213 c2213M5922 = m5922(interfaceC2313, 0);
            C2213 c2213M59222 = m5922(interfaceC2313, 112);
            C2213 c2213M59223 = m5922(interfaceC2313, iM5920);
            try {
                m5936(c2213M59222, c2213M59223);
                m5921(c2213M59222);
                m5918(c2213M59223);
                m5943(c2213M59222);
                m5938(c2213M59222);
                m5942(c2213M59222);
                m5933(c2213M59223);
                m5927(c2213M59223);
                m5926(c2213M59223);
                m5925(c2213M59223);
                m5924(c2213M59223);
                m5931(c2213M59223, interfaceC2312.makeDeferredOutputStream());
                m5929(c2213M59222, c2213M59223);
                m5940(c2213M59223);
                m5939(c2213M5922, iM5920, c2213M59223.m5899());
            } finally {
                c2213M5922.close();
                c2213M59222.close();
                c2213M59223.close();
            }
        } finally {
            interfaceC2313.close();
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected abstract AbstractC2214<StringKey, StringRef, TypeKey, TypeRef, ProtoRefKey, FieldRefKey, MethodRefKey, ClassKey, AnnotationKey, AnnotationSetKey, TypeListKey, FieldKey, MethodKey, EncodedValue, AnnotationElement, StringSectionType, TypeSectionType, ProtoSectionType, FieldSectionType, MethodSectionType, ClassSectionType, TypeListSectionType, AnnotationSectionType, AnnotationSetSectionType>.AbstractC2221 mo5946();

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    protected abstract void mo5947(AbstractC2214<StringKey, StringRef, TypeKey, TypeRef, ProtoRefKey, FieldRefKey, MethodRefKey, ClassKey, AnnotationKey, AnnotationSetKey, TypeListKey, FieldKey, MethodKey, EncodedValue, AnnotationElement, StringSectionType, TypeSectionType, ProtoSectionType, FieldSectionType, MethodSectionType, ClassSectionType, TypeListSectionType, AnnotationSectionType, AnnotationSetSectionType>.C2220 c2220, EncodedValue encodedvalue) throws IOException;
}
