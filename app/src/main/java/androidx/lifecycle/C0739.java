package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0739 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static Map<Class<?>, Integer> f2600 = new HashMap();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static Map<Class<?>, List<Constructor<? extends InterfaceC0728>>> f2601 = new HashMap();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static InterfaceC0728 m2435(Constructor<? extends InterfaceC0728> constructor, Object obj) {
        try {
            return constructor.newInstance(obj);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static Constructor<? extends InterfaceC0728> m2436(Class<?> cls) {
        try {
            Package r1 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r1 != null ? r1.getName() : "";
            if (!name.isEmpty()) {
                canonicalName = canonicalName.substring(name.length() + 1);
            }
            String strM2437 = m2437(canonicalName);
            if (!name.isEmpty()) {
                strM2437 = name + "." + strM2437;
            }
            Constructor declaredConstructor = Class.forName(strM2437).getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static String m2437(String str) {
        return str.replace(".", "_") + "_LifecycleAdapter";
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static int m2438(Class<?> cls) {
        Integer num = f2600.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iM2441 = m2441(cls);
        f2600.put(cls, Integer.valueOf(iM2441));
        return iM2441;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static boolean m2439(Class<?> cls) {
        return cls != null && InterfaceC0734.class.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    static InterfaceC0733 m2440(Object obj) {
        boolean z = obj instanceof InterfaceC0733;
        boolean z2 = obj instanceof InterfaceC0727;
        if (z && z2) {
            return new FullLifecycleObserverAdapter((InterfaceC0727) obj, (InterfaceC0733) obj);
        }
        if (z2) {
            return new FullLifecycleObserverAdapter((InterfaceC0727) obj, null);
        }
        if (z) {
            return (InterfaceC0733) obj;
        }
        Class<?> cls = obj.getClass();
        if (m2438(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(obj);
        }
        List<Constructor<? extends InterfaceC0728>> list = f2601.get(cls);
        if (list.size() == 1) {
            return new SingleGeneratedAdapterObserver(m2435(list.get(0), obj));
        }
        InterfaceC0728[] interfaceC0728Arr = new InterfaceC0728[list.size()];
        for (int i = 0; i < list.size(); i++) {
            interfaceC0728Arr[i] = m2435(list.get(i), obj);
        }
        return new CompositeGeneratedAdaptersObserver(interfaceC0728Arr);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static int m2441(Class<?> cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends InterfaceC0728> constructorM2436 = m2436(cls);
        if (constructorM2436 != null) {
            f2601.put(cls, Collections.singletonList(constructorM2436));
            return 2;
        }
        if (C0724.f2574.m2403(cls)) {
            return 1;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (!m2439(superclass)) {
            arrayList = null;
        } else {
            if (m2438(superclass) == 1) {
                return 1;
            }
            arrayList = new ArrayList(f2601.get(superclass));
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            if (m2439(cls2)) {
                if (m2438(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.addAll(f2601.get(cls2));
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f2601.put(cls, arrayList);
        return 2;
    }
}
