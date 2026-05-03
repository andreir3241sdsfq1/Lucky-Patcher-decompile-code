package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Map;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.collect.ˑˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1433<K, V> extends AbstractC1463<K, V> {

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    static final AbstractC1463<Object, Object> f4652 = new C1433(null, new Object[0], 0);

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final transient Object f4653;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    final transient Object[] f4654;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final transient int f4655;

    /* JADX INFO: renamed from: com.google.common.collect.ˑˑ$ʻ, reason: contains not printable characters */
    static class C1434<K, V> extends AbstractC1478<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final transient AbstractC1463<K, V> f4656;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final transient Object[] f4657;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private final transient int f4658;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private final transient int f4659;

        /* JADX INFO: renamed from: com.google.common.collect.ˑˑ$ʻ$ʻ, reason: contains not printable characters */
        class C1435 extends AbstractC1447<Map.Entry<K, V>> {
            C1435() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return C1434.this.f4659;
            }

            @Override // com.google.common.collect.AbstractC1441
            /* JADX INFO: renamed from: ˈ */
            public boolean mo5145() {
                return true;
            }

            @Override // java.util.List
            /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Map.Entry<K, V> get(int i) {
                C2938.m7893(i, C1434.this.f4659);
                int i2 = i * 2;
                return new AbstractMap.SimpleImmutableEntry(C1434.this.f4657[C1434.this.f4658 + i2], C1434.this.f4657[i2 + (C1434.this.f4658 ^ 1)]);
            }
        }

        C1434(AbstractC1463<K, V> abstractC1463, Object[] objArr, int i, int i2) {
            this.f4656 = abstractC1463;
            this.f4657 = objArr;
            this.f4658 = i;
            this.f4659 = i2;
        }

        @Override // com.google.common.collect.AbstractC1441, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.f4656.get(key));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f4659;
        }

        @Override // com.google.common.collect.AbstractC1441
        /* JADX INFO: renamed from: ʽ */
        int mo5141(Object[] objArr, int i) {
            return mo5171().mo5141(objArr, i);
        }

        @Override // com.google.common.collect.AbstractC1478, com.google.common.collect.AbstractC1441, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public AbstractC1390<Map.Entry<K, V>> iterator() {
            return mo5171().iterator();
        }

        @Override // com.google.common.collect.AbstractC1478
        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        AbstractC1447<Map.Entry<K, V>> mo5169() {
            return new C1435();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ˑˑ$ʼ, reason: contains not printable characters */
    static final class C1436<K> extends AbstractC1478<K> {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final transient AbstractC1463<K, ?> f4661;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final transient AbstractC1447<K> f4662;

        C1436(AbstractC1463<K, ?> abstractC1463, AbstractC1447<K> abstractC1447) {
            this.f4661 = abstractC1463;
            this.f4662 = abstractC1447;
        }

        @Override // com.google.common.collect.AbstractC1441, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f4661.get(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f4661.size();
        }

        @Override // com.google.common.collect.AbstractC1478, com.google.common.collect.AbstractC1441
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public AbstractC1447<K> mo5171() {
            return this.f4662;
        }

        @Override // com.google.common.collect.AbstractC1441
        /* JADX INFO: renamed from: ʽ */
        int mo5141(Object[] objArr, int i) {
            return mo5171().mo5141(objArr, i);
        }

        @Override // com.google.common.collect.AbstractC1478, com.google.common.collect.AbstractC1441, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: ˉ */
        public AbstractC1390<K> iterator() {
            return mo5171().iterator();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ˑˑ$ʽ, reason: contains not printable characters */
    static final class C1437 extends AbstractC1447<Object> {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final transient Object[] f4663;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final transient int f4664;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private final transient int f4665;

        C1437(Object[] objArr, int i, int i2) {
            this.f4663 = objArr;
            this.f4664 = i;
            this.f4665 = i2;
        }

        @Override // java.util.List
        public Object get(int i) {
            C2938.m7893(i, this.f4665);
            return this.f4663[(i * 2) + this.f4664];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f4665;
        }

        @Override // com.google.common.collect.AbstractC1441
        /* JADX INFO: renamed from: ˈ */
        boolean mo5145() {
            return true;
        }
    }

    private C1433(Object obj, Object[] objArr, int i) {
        this.f4653 = obj;
        this.f4654 = objArr;
        this.f4655 = i;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static <K, V> C1433<K, V> m5160(int i, Object[] objArr) {
        if (i == 0) {
            return (C1433) f4652;
        }
        if (i == 1) {
            C1408.m5098(objArr[0], objArr[1]);
            return new C1433<>(null, objArr, 1);
        }
        C2938.m7897(i, objArr.length >> 1);
        return new C1433<>(m5161(objArr, i, AbstractC1478.m5277(i), 0), objArr, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        r11[r5] = (byte) r1;
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0079, code lost:
    
        r11[r5] = (short) r1;
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b0, code lost:
    
        r11[r6] = r1;
        r2 = r2 + 1;
     */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.lang.Object m5161(java.lang.Object[] r9, int r10, int r11, int r12) {
        /*
            r0 = 1
            if (r10 != r0) goto Le
            r10 = r9[r12]
            r11 = r12 ^ 1
            r9 = r9[r11]
            com.google.common.collect.C1408.m5098(r10, r9)
            r9 = 0
            return r9
        Le:
            int r0 = r11 + (-1)
            r1 = 128(0x80, float:1.794E-43)
            r2 = 0
            r3 = -1
            if (r11 > r1) goto L50
            byte[] r11 = new byte[r11]
            java.util.Arrays.fill(r11, r3)
        L1b:
            if (r2 >= r10) goto L4f
            int r1 = r2 * 2
            int r1 = r1 + r12
            r3 = r9[r1]
            r4 = r1 ^ 1
            r4 = r9[r4]
            com.google.common.collect.C1408.m5098(r3, r4)
            int r5 = r3.hashCode()
            int r5 = com.google.common.collect.C1432.m5158(r5)
        L31:
            r5 = r5 & r0
            r6 = r11[r5]
            r7 = 255(0xff, float:3.57E-43)
            r6 = r6 & r7
            if (r6 != r7) goto L3f
            byte r1 = (byte) r1
            r11[r5] = r1
            int r2 = r2 + 1
            goto L1b
        L3f:
            r7 = r9[r6]
            boolean r7 = r7.equals(r3)
            if (r7 != 0) goto L4a
            int r5 = r5 + 1
            goto L31
        L4a:
            java.lang.IllegalArgumentException r9 = m5162(r3, r4, r9, r6)
            throw r9
        L4f:
            return r11
        L50:
            r1 = 32768(0x8000, float:4.5918E-41)
            if (r11 > r1) goto L90
            short[] r11 = new short[r11]
            java.util.Arrays.fill(r11, r3)
        L5a:
            if (r2 >= r10) goto L8f
            int r1 = r2 * 2
            int r1 = r1 + r12
            r3 = r9[r1]
            r4 = r1 ^ 1
            r4 = r9[r4]
            com.google.common.collect.C1408.m5098(r3, r4)
            int r5 = r3.hashCode()
            int r5 = com.google.common.collect.C1432.m5158(r5)
        L70:
            r5 = r5 & r0
            short r6 = r11[r5]
            r7 = 65535(0xffff, float:9.1834E-41)
            r6 = r6 & r7
            if (r6 != r7) goto L7f
            short r1 = (short) r1
            r11[r5] = r1
            int r2 = r2 + 1
            goto L5a
        L7f:
            r7 = r9[r6]
            boolean r7 = r7.equals(r3)
            if (r7 != 0) goto L8a
            int r5 = r5 + 1
            goto L70
        L8a:
            java.lang.IllegalArgumentException r9 = m5162(r3, r4, r9, r6)
            throw r9
        L8f:
            return r11
        L90:
            int[] r11 = new int[r11]
            java.util.Arrays.fill(r11, r3)
        L95:
            if (r2 >= r10) goto Lc5
            int r1 = r2 * 2
            int r1 = r1 + r12
            r4 = r9[r1]
            r5 = r1 ^ 1
            r5 = r9[r5]
            com.google.common.collect.C1408.m5098(r4, r5)
            int r6 = r4.hashCode()
            int r6 = com.google.common.collect.C1432.m5158(r6)
        Lab:
            r6 = r6 & r0
            r7 = r11[r6]
            if (r7 != r3) goto Lb5
            r11[r6] = r1
            int r2 = r2 + 1
            goto L95
        Lb5:
            r8 = r9[r7]
            boolean r8 = r8.equals(r4)
            if (r8 != 0) goto Lc0
            int r6 = r6 + 1
            goto Lab
        Lc0:
            java.lang.IllegalArgumentException r9 = m5162(r4, r5, r9, r7)
            throw r9
        Lc5:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.C1433.m5161(java.lang.Object[], int, int, int):java.lang.Object");
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private static IllegalArgumentException m5162(Object obj, Object obj2, Object[] objArr, int i) {
        return new IllegalArgumentException("Multiple entries with same key: " + obj + "=" + obj2 + " and " + objArr[i] + "=" + objArr[i ^ 1]);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    static Object m5163(Object obj, Object[] objArr, int i, int i2, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i == 1) {
            if (objArr[i2].equals(obj2)) {
                return objArr[i2 ^ 1];
            }
            return null;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iM5158 = C1432.m5158(obj2.hashCode());
            while (true) {
                int i3 = iM5158 & length;
                int i4 = bArr[i3] & 255;
                if (i4 == 255) {
                    return null;
                }
                if (objArr[i4].equals(obj2)) {
                    return objArr[i4 ^ 1];
                }
                iM5158 = i3 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iM51582 = C1432.m5158(obj2.hashCode());
            while (true) {
                int i5 = iM51582 & length2;
                int i6 = sArr[i5] & 65535;
                if (i6 == 65535) {
                    return null;
                }
                if (objArr[i6].equals(obj2)) {
                    return objArr[i6 ^ 1];
                }
                iM51582 = i5 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iM51583 = C1432.m5158(obj2.hashCode());
            while (true) {
                int i7 = iM51583 & length3;
                int i8 = iArr[i7];
                if (i8 == -1) {
                    return null;
                }
                if (objArr[i8].equals(obj2)) {
                    return objArr[i8 ^ 1];
                }
                iM51583 = i7 + 1;
            }
        }
    }

    @Override // com.google.common.collect.AbstractC1463, java.util.Map
    public V get(Object obj) {
        return (V) m5163(this.f4653, this.f4654, this.f4655, 0, obj);
    }

    @Override // java.util.Map
    public int size() {
        return this.f4655;
    }

    @Override // com.google.common.collect.AbstractC1463
    /* JADX INFO: renamed from: ʽ */
    AbstractC1478<Map.Entry<K, V>> mo5155() {
        return new C1434(this, this.f4654, 0, this.f4655);
    }

    @Override // com.google.common.collect.AbstractC1463
    /* JADX INFO: renamed from: ʾ */
    AbstractC1478<K> mo5156() {
        return new C1436(this, new C1437(this.f4654, 0, this.f4655));
    }

    @Override // com.google.common.collect.AbstractC1463
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    AbstractC1441<V> mo5164() {
        return new C1437(this.f4654, 1, this.f4655);
    }
}
