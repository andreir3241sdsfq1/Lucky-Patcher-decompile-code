package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.collect.ⁱ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1481<K, V> extends AbstractC1485<K, V> implements NavigableMap<K, V> {

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static final Comparator<Comparable> f4736 = AbstractC1444.m5197();

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static final C1481<Comparable, Object> f4737 = new C1481<>(AbstractC1487.m5309(AbstractC1444.m5197()), AbstractC1447.m5208());

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final transient C1440<K> f4738;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final transient AbstractC1447<V> f4739;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private transient C1481<K, V> f4740;

    /* JADX INFO: renamed from: com.google.common.collect.ⁱ$ʻ, reason: contains not printable characters */
    class C1482 extends AbstractC1473<K, V> {

        /* JADX INFO: renamed from: com.google.common.collect.ⁱ$ʻ$ʻ, reason: contains not printable characters */
        class C1483 extends AbstractC1447<Map.Entry<K, V>> {
            C1483() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return C1481.this.size();
            }

            @Override // com.google.common.collect.AbstractC1441
            /* JADX INFO: renamed from: ˈ */
            boolean mo5145() {
                return true;
            }

            @Override // java.util.List
            /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Map.Entry<K, V> get(int i) {
                return new AbstractMap.SimpleImmutableEntry(C1481.this.f4738.mo5171().get(i), C1481.this.f4739.get(i));
            }
        }

        C1482() {
        }

        @Override // com.google.common.collect.AbstractC1478, com.google.common.collect.AbstractC1441, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: ˉ */
        public AbstractC1390<Map.Entry<K, V>> iterator() {
            return mo5171().iterator();
        }

        @Override // com.google.common.collect.AbstractC1478
        /* JADX INFO: renamed from: י */
        AbstractC1447<Map.Entry<K, V>> mo5169() {
            return new C1483();
        }

        @Override // com.google.common.collect.AbstractC1473
        /* JADX INFO: renamed from: ᵔ */
        AbstractC1463<K, V> mo5269() {
            return C1481.this;
        }
    }

    C1481(C1440<K> c1440, AbstractC1447<V> abstractC1447) {
        this(c1440, abstractC1447, null);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    static <K, V> C1481<K, V> m5290(Comparator<? super K> comparator) {
        return AbstractC1444.m5197().equals(comparator) ? m5292() : new C1481<>(AbstractC1487.m5309(comparator), AbstractC1447.m5208());
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private C1481<K, V> m5291(int i, int i2) {
        return (i == 0 && i2 == size()) ? this : i == i2 ? m5290(comparator()) : new C1481<>(this.f4738.m5185(i, i2), this.f4739.subList(i, i2));
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public static <K, V> C1481<K, V> m5292() {
        return (C1481<K, V>) f4737;
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> ceilingEntry(K k) {
        return tailMap(k, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public K ceilingKey(K k) {
        return (K) C1398.m5082(ceilingEntry(k));
    }

    @Override // java.util.SortedMap
    public Comparator<? super K> comparator() {
        return keySet().comparator();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return entrySet().mo5171().get(0);
    }

    @Override // java.util.SortedMap
    public K firstKey() {
        return keySet().first();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> floorEntry(K k) {
        return headMap(k, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    public K floorKey(K k) {
        return (K) C1398.m5082(floorEntry(k));
    }

    @Override // com.google.common.collect.AbstractC1463, java.util.Map
    public V get(Object obj) {
        int iIndexOf = this.f4738.indexOf(obj);
        if (iIndexOf == -1) {
            return null;
        }
        return this.f4739.get(iIndexOf);
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> higherEntry(K k) {
        return tailMap(k, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    public K higherKey(K k) {
        return (K) C1398.m5082(higherEntry(k));
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return entrySet().mo5171().get(size() - 1);
    }

    @Override // java.util.SortedMap
    public K lastKey() {
        return keySet().last();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> lowerEntry(K k) {
        return headMap(k, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    public K lowerKey(K k) {
        return (K) C1398.m5082(lowerEntry(k));
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry<K, V> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry<K, V> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public int size() {
        return this.f4739.size();
    }

    @Override // com.google.common.collect.AbstractC1463
    /* JADX INFO: renamed from: ʽ */
    AbstractC1478<Map.Entry<K, V>> mo5155() {
        return isEmpty() ? AbstractC1478.m5280() : new C1482();
    }

    @Override // com.google.common.collect.AbstractC1463
    /* JADX INFO: renamed from: ʾ */
    AbstractC1478<K> mo5156() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.AbstractC1463
    /* JADX INFO: renamed from: ʿ */
    AbstractC1441<V> mo5164() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.AbstractC1463, java.util.Map
    /* JADX INFO: renamed from: ˆ */
    public AbstractC1478<Map.Entry<K, V>> entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.AbstractC1463, java.util.Map
    /* JADX INFO: renamed from: ˋ */
    public AbstractC1441<V> values() {
        return this.f4739;
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1487<K> descendingKeySet() {
        return this.f4738.descendingSet();
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: י, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C1481<K, V> descendingMap() {
        C1481<K, V> c1481 = this.f4740;
        return c1481 == null ? isEmpty() ? m5290(AbstractC1444.m5196(comparator()).mo5096()) : new C1481<>((C1440) this.f4738.descendingSet(), this.f4739.mo5214(), this) : c1481;
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C1481<K, V> headMap(K k) {
        return headMap(k, false);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C1481<K, V> headMap(K k, boolean z) {
        return m5291(0, this.f4738.m5188((K) C2938.m7895(k), z));
    }

    @Override // com.google.common.collect.AbstractC1463
    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1487<K> keySet() {
        return this.f4738;
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1487<K> navigableKeySet() {
        return this.f4738;
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C1481<K, V> subMap(K k, K k2) {
        return subMap(k, true, k2, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C1481<K, V> subMap(K k, boolean z, K k2, boolean z2) {
        C2938.m7895(k);
        C2938.m7895(k2);
        C2938.m7892(comparator().compare(k, k2) <= 0, "expected fromKey <= toKey but %s > %s", k, k2);
        return headMap(k2, z2).tailMap(k, z);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C1481<K, V> tailMap(K k) {
        return tailMap(k, true);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C1481<K, V> tailMap(K k, boolean z) {
        return m5291(this.f4738.m5186((K) C2938.m7895(k), z), size());
    }

    C1481(C1440<K> c1440, AbstractC1447<V> abstractC1447, C1481<K, V> c1481) {
        this.f4738 = c1440;
        this.f4739 = abstractC1447;
        this.f4740 = c1481;
    }
}
