package androidx.lifecycle;

import androidx.lifecycle.AbstractC0729;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C0724 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static C0724 f2574 = new C0724();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Map<Class<?>, C0725> f2575 = new HashMap();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Map<Class<?>, Boolean> f2576 = new HashMap();

    /* JADX INFO: renamed from: androidx.lifecycle.ʼ$ʻ, reason: contains not printable characters */
    static class C0725 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final Map<AbstractC0729.EnumC0731, List<C0726>> f2577 = new HashMap();

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final Map<C0726, AbstractC0729.EnumC0731> f2578;

        C0725(Map<C0726, AbstractC0729.EnumC0731> map) {
            this.f2578 = map;
            for (Map.Entry<C0726, AbstractC0729.EnumC0731> entry : map.entrySet()) {
                AbstractC0729.EnumC0731 value = entry.getValue();
                List<C0726> arrayList = this.f2577.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f2577.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private static void m2404(List<C0726> list, InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).m2406(interfaceC0735, enumC0731, obj);
                }
            }
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m2405(InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731, Object obj) {
            m2404(this.f2577.get(enumC0731), interfaceC0735, enumC0731, obj);
            m2404(this.f2577.get(AbstractC0729.EnumC0731.ON_ANY), interfaceC0735, enumC0731, obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.ʼ$ʼ, reason: contains not printable characters */
    static final class C0726 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final int f2579;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final Method f2580;

        C0726(int i, Method method) {
            this.f2579 = i;
            this.f2580 = method;
            method.setAccessible(true);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0726)) {
                return false;
            }
            C0726 c0726 = (C0726) obj;
            return this.f2579 == c0726.f2579 && this.f2580.getName().equals(c0726.f2580.getName());
        }

        public int hashCode() {
            return (this.f2579 * 31) + this.f2580.getName().hashCode();
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m2406(InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731, Object obj) {
            try {
                int i = this.f2579;
                if (i == 0) {
                    this.f2580.invoke(obj, null);
                } else if (i == 1) {
                    this.f2580.invoke(obj, interfaceC0735);
                } else {
                    if (i != 2) {
                        return;
                    }
                    this.f2580.invoke(obj, interfaceC0735, enumC0731);
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InvocationTargetException e2) {
                throw new RuntimeException("Failed to call observer method", e2.getCause());
            }
        }
    }

    C0724() {
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private C0725 m2399(Class<?> cls, Method[] methodArr) {
        int i;
        C0725 c0725M2402;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (c0725M2402 = m2402(superclass)) != null) {
            map.putAll(c0725M2402.f2578);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0726, AbstractC0729.EnumC0731> entry : m2402(cls2).f2578.entrySet()) {
                m2401(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = m2400(cls);
        }
        boolean z = false;
        for (Method method : methodArr) {
            InterfaceC0743 interfaceC0743 = (InterfaceC0743) method.getAnnotation(InterfaceC0743.class);
            if (interfaceC0743 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!parameterTypes[0].isAssignableFrom(InterfaceC0735.class)) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                AbstractC0729.EnumC0731 enumC0731Value = interfaceC0743.value();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(AbstractC0729.EnumC0731.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (enumC0731Value != AbstractC0729.EnumC0731.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                m2401(map, new C0726(i, method), enumC0731Value, cls);
                z = true;
            }
        }
        C0725 c0725 = new C0725(map);
        this.f2575.put(cls, c0725);
        this.f2576.put(cls, Boolean.valueOf(z));
        return c0725;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private Method[] m2400(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private void m2401(Map<C0726, AbstractC0729.EnumC0731> map, C0726 c0726, AbstractC0729.EnumC0731 enumC0731, Class<?> cls) {
        AbstractC0729.EnumC0731 enumC07312 = map.get(c0726);
        if (enumC07312 == null || enumC0731 == enumC07312) {
            if (enumC07312 == null) {
                map.put(c0726, enumC0731);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0726.f2580.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC07312 + ", new value " + enumC0731);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    C0725 m2402(Class<?> cls) {
        C0725 c0725 = this.f2575.get(cls);
        return c0725 != null ? c0725 : m2399(cls, null);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    boolean m2403(Class<?> cls) {
        Boolean bool = this.f2576.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrM2400 = m2400(cls);
        for (Method method : methodArrM2400) {
            if (((InterfaceC0743) method.getAnnotation(InterfaceC0743.class)) != null) {
                m2399(cls, methodArrM2400);
                return true;
            }
        }
        this.f2576.put(cls, Boolean.FALSE);
        return false;
    }
}
