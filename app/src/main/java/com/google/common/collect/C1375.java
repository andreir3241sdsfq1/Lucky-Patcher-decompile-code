package com.google.common.collect;

import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import p077.C2938;
import p077.InterfaceC2924;

/* JADX INFO: renamed from: com.google.common.collect.ʻʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1375 {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.common.collect.ʻʼ$ʼ, reason: contains not printable characters */
    static abstract class EnumC1377 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static final EnumC1377 f4600;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public static final EnumC1377 f4601;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public static final EnumC1377 f4602;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private static final /* synthetic */ EnumC1377[] f4603;

        /* JADX INFO: renamed from: com.google.common.collect.ʻʼ$ʼ$ʻ, reason: contains not printable characters */
        enum C1378 extends EnumC1377 {
            C1378(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.collect.C1375.EnumC1377
            /* JADX INFO: renamed from: ʻ */
            int mo5074(int i) {
                return i - 1;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.ʻʼ$ʼ$ʼ, reason: contains not printable characters */
        enum C1379 extends EnumC1377 {
            C1379(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.collect.C1375.EnumC1377
            /* JADX INFO: renamed from: ʻ */
            public int mo5074(int i) {
                return i;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.ʻʼ$ʼ$ʽ, reason: contains not printable characters */
        enum C1380 extends EnumC1377 {
            C1380(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.collect.C1375.EnumC1377
            /* JADX INFO: renamed from: ʻ */
            public int mo5074(int i) {
                return i ^ (-1);
            }
        }

        static {
            C1378 c1378 = new C1378("NEXT_LOWER", 0);
            f4600 = c1378;
            C1379 c1379 = new C1379("NEXT_HIGHER", 1);
            f4601 = c1379;
            C1380 c1380 = new C1380("INVERTED_INSERTION_INDEX", 2);
            f4602 = c1380;
            f4603 = new EnumC1377[]{c1378, c1379, c1380};
        }

        private EnumC1377(String str, int i) {
        }

        public static EnumC1377 valueOf(String str) {
            return (EnumC1377) Enum.valueOf(EnumC1377.class, str);
        }

        public static EnumC1377[] values() {
            return (EnumC1377[]) f4603.clone();
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        abstract int mo5074(int i);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.common.collect.ʻʼ$ʽ, reason: contains not printable characters */
    static abstract class EnumC1381 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static final EnumC1381 f4604;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public static final EnumC1381 f4605;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public static final EnumC1381 f4606;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public static final EnumC1381 f4607;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public static final EnumC1381 f4608;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private static final /* synthetic */ EnumC1381[] f4609;

        /* JADX INFO: renamed from: com.google.common.collect.ʻʼ$ʽ$ʻ, reason: contains not printable characters */
        enum C1382 extends EnumC1381 {
            C1382(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.collect.C1375.EnumC1381
            /* JADX INFO: renamed from: ʻ */
            <E> int mo5075(Comparator<? super E> comparator, E e, List<? extends E> list, int i) {
                return i;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.ʻʼ$ʽ$ʼ, reason: contains not printable characters */
        enum C1383 extends EnumC1381 {
            C1383(String str, int i) {
                super(str, i);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.C1375.EnumC1381
            /* JADX INFO: renamed from: ʻ */
            <E> int mo5075(Comparator<? super E> comparator, E e, List<? extends E> list, int i) {
                int size = list.size() - 1;
                while (i < size) {
                    int i2 = ((i + size) + 1) >>> 1;
                    if (comparator.compare(list.get(i2), e) > 0) {
                        size = i2 - 1;
                    } else {
                        i = i2;
                    }
                }
                return i;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.ʻʼ$ʽ$ʽ, reason: contains not printable characters */
        enum C1384 extends EnumC1381 {
            C1384(String str, int i) {
                super(str, i);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.C1375.EnumC1381
            /* JADX INFO: renamed from: ʻ */
            <E> int mo5075(Comparator<? super E> comparator, E e, List<? extends E> list, int i) {
                int i2 = 0;
                while (i2 < i) {
                    int i3 = (i2 + i) >>> 1;
                    if (comparator.compare(list.get(i3), e) < 0) {
                        i2 = i3 + 1;
                    } else {
                        i = i3;
                    }
                }
                return i2;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.ʻʼ$ʽ$ʾ, reason: contains not printable characters */
        enum C1385 extends EnumC1381 {
            C1385(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.collect.C1375.EnumC1381
            /* JADX INFO: renamed from: ʻ */
            public <E> int mo5075(Comparator<? super E> comparator, E e, List<? extends E> list, int i) {
                return EnumC1381.f4605.mo5075(comparator, e, list, i) + 1;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.ʻʼ$ʽ$ʿ, reason: contains not printable characters */
        enum C1386 extends EnumC1381 {
            C1386(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.collect.C1375.EnumC1381
            /* JADX INFO: renamed from: ʻ */
            public <E> int mo5075(Comparator<? super E> comparator, E e, List<? extends E> list, int i) {
                return EnumC1381.f4606.mo5075(comparator, e, list, i) - 1;
            }
        }

        static {
            C1382 c1382 = new C1382("ANY_PRESENT", 0);
            f4604 = c1382;
            C1383 c1383 = new C1383("LAST_PRESENT", 1);
            f4605 = c1383;
            C1384 c1384 = new C1384("FIRST_PRESENT", 2);
            f4606 = c1384;
            C1385 c1385 = new C1385("FIRST_AFTER", 3);
            f4607 = c1385;
            C1386 c1386 = new C1386("LAST_BEFORE", 4);
            f4608 = c1386;
            f4609 = new EnumC1381[]{c1382, c1383, c1384, c1385, c1386};
        }

        private EnumC1381(String str, int i) {
        }

        public static EnumC1381 valueOf(String str) {
            return (EnumC1381) Enum.valueOf(EnumC1381.class, str);
        }

        public static EnumC1381[] values() {
            return (EnumC1381[]) f4609.clone();
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        abstract <E> int mo5075(Comparator<? super E> comparator, E e, List<? extends E> list, int i);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static <E> int m5071(List<? extends E> list, E e, Comparator<? super E> comparator, EnumC1381 enumC1381, EnumC1377 enumC1377) {
        C2938.m7895(comparator);
        C2938.m7895(list);
        C2938.m7895(enumC1381);
        C2938.m7895(enumC1377);
        if (!(list instanceof RandomAccess)) {
            list = C1465.m5259(list);
        }
        int size = list.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            int iCompare = comparator.compare(e, list.get(i2));
            if (iCompare < 0) {
                size = i2 - 1;
            } else {
                if (iCompare <= 0) {
                    return i + enumC1381.mo5075(comparator, e, list.subList(i, size + 1), i2 - i);
                }
                i = i2 + 1;
            }
        }
        return enumC1377.mo5074(i);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static <E, K extends Comparable> int m5072(List<E> list, InterfaceC2924<? super E, K> interfaceC2924, K k, EnumC1381 enumC1381, EnumC1377 enumC1377) {
        return m5073(list, interfaceC2924, k, AbstractC1444.m5197(), enumC1381, enumC1377);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static <E, K> int m5073(List<E> list, InterfaceC2924<? super E, K> interfaceC2924, K k, Comparator<? super K> comparator, EnumC1381 enumC1381, EnumC1377 enumC1377) {
        return m5071(C1465.m5263(list, interfaceC2924), k, comparator, enumC1381, enumC1377);
    }
}
