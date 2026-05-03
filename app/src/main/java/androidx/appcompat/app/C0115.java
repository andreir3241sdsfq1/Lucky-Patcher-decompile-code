package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import java.lang.reflect.Field;
import java.util.Map;

/* JADX INFO: renamed from: androidx.appcompat.app.ﾞﾞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0115 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static Field f386;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static boolean f387;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static Class<?> f388;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static boolean f389;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static Field f390;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static boolean f391;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static Field f392;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static boolean f393;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static void m345(Resources resources) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        if (i >= 24) {
            m348(resources);
        } else if (i >= 23) {
            m347(resources);
        } else if (i >= 21) {
            m346(resources);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static void m346(Resources resources) {
        Map map;
        if (!f387) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f386 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e);
            }
            f387 = true;
        }
        Field field = f386;
        if (field != null) {
            try {
                map = (Map) field.get(resources);
            } catch (IllegalAccessException e2) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e2);
                map = null;
            }
            if (map != null) {
                map.clear();
            }
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static void m347(Resources resources) {
        Object obj;
        if (!f387) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f386 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e);
            }
            f387 = true;
        }
        Field field = f386;
        if (field != null) {
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e2) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e2);
                obj = null;
            }
        } else {
            obj = null;
        }
        if (obj == null) {
            return;
        }
        m349(obj);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static void m348(Resources resources) {
        Object obj;
        if (!f393) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                f392 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
            }
            f393 = true;
        }
        Field field = f392;
        if (field == null) {
            return;
        }
        Object obj2 = null;
        try {
            obj = field.get(resources);
        } catch (IllegalAccessException e2) {
            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
            obj = null;
        }
        if (obj == null) {
            return;
        }
        if (!f387) {
            try {
                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                f386 = declaredField2;
                declaredField2.setAccessible(true);
            } catch (NoSuchFieldException e3) {
                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
            }
            f387 = true;
        }
        Field field2 = f386;
        if (field2 != null) {
            try {
                obj2 = field2.get(obj);
            } catch (IllegalAccessException e4) {
                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
            }
        }
        if (obj2 != null) {
            m349(obj2);
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static void m349(Object obj) {
        LongSparseArray longSparseArrayM343;
        if (!f389) {
            try {
                f388 = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e);
            }
            f389 = true;
        }
        Class<?> cls = f388;
        if (cls == null) {
            return;
        }
        if (!f391) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f390 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e2) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e2);
            }
            f391 = true;
        }
        Field field = f390;
        if (field == null) {
            return;
        }
        try {
            longSparseArrayM343 = C0113.m343(field.get(obj));
        } catch (IllegalAccessException e3) {
            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e3);
            longSparseArrayM343 = null;
        }
        if (longSparseArrayM343 != null) {
            longSparseArrayM343.clear();
        }
    }
}
