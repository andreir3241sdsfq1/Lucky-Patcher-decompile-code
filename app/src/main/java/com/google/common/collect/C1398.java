package com.google.common.collect;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p077.InterfaceC2924;

/* JADX INFO: renamed from: com.google.common.collect.ʽʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1398 {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.common.collect.ʽʽ$ʻ, reason: contains not printable characters */
    private static abstract class EnumC1399 implements InterfaceC2924<Map.Entry<?, ?>, Object> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static final EnumC1399 f4618;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public static final EnumC1399 f4619;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private static final /* synthetic */ EnumC1399[] f4620;

        /* JADX INFO: renamed from: com.google.common.collect.ʽʽ$ʻ$ʻ, reason: contains not printable characters */
        enum C1400 extends EnumC1399 {
            C1400(String str, int i) {
                super(str, i, null);
            }

            @Override // p077.InterfaceC2924
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.ʽʽ$ʻ$ʼ, reason: contains not printable characters */
        enum C1401 extends EnumC1399 {
            C1401(String str, int i) {
                super(str, i, null);
            }

            @Override // p077.InterfaceC2924
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        }

        static {
            C1400 c1400 = new C1400("KEY", 0);
            f4618 = c1400;
            C1401 c1401 = new C1401("VALUE", 1);
            f4619 = c1401;
            f4620 = new EnumC1399[]{c1400, c1401};
        }

        private EnumC1399(String str, int i) {
        }

        public static EnumC1399 valueOf(String str) {
            return (EnumC1399) Enum.valueOf(EnumC1399.class, str);
        }

        public static EnumC1399[] values() {
            return (EnumC1399[]) f4620.clone();
        }

        /* synthetic */ EnumC1399(String str, int i, C1374 c1374) {
            this(str, i);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static boolean m5079(Map<?, ?> map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static <K, V> Map.Entry<K, V> m5080(K k, V v) {
        return new C1445(k, v);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static <K> InterfaceC2924<Map.Entry<K, ?>, K> m5081() {
        return EnumC1399.f4618;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static <K> K m5082(Map.Entry<K, ?> entry) {
        if (entry == null) {
            return null;
        }
        return entry.getKey();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static <K, V> ConcurrentMap<K, V> m5083() {
        return new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static <K, V> HashMap<K, V> m5084() {
        return new HashMap<>();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static <K, V> LinkedHashMap<K, V> m5085() {
        return new LinkedHashMap<>();
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static <K extends Comparable, V> TreeMap<K, V> m5086() {
        return new TreeMap<>();
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static String m5087(Map<?, ?> map) {
        StringBuilder sbM5119 = C1412.m5119(map.size());
        sbM5119.append('{');
        boolean z = true;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (!z) {
                sbM5119.append(", ");
            }
            sbM5119.append(entry.getKey());
            sbM5119.append('=');
            sbM5119.append(entry.getValue());
            z = false;
        }
        sbM5119.append('}');
        return sbM5119.toString();
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static <V> InterfaceC2924<Map.Entry<?, V>, V> m5088() {
        return EnumC1399.f4619;
    }
}
