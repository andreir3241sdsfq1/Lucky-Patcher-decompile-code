package p049;

import android.os.IBinder;
import java.lang.reflect.Field;
import p049.InterfaceC2771;

/* JADX INFO: renamed from: ʼﹳ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC2773<T> extends InterfaceC2771.AbstractBinderC2772 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final T f7692;

    private BinderC2773(T t) {
        this.f7692 = t;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public static <T> InterfaceC2771 m7500(T t) {
        return new BinderC2773(t);
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public static <T> T m7501(InterfaceC2771 interfaceC2771) {
        if (interfaceC2771 instanceof BinderC2773) {
            return ((BinderC2773) interfaceC2771).f7692;
        }
        IBinder iBinderAsBinder = interfaceC2771.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i != 1) {
            int length = declaredFields.length;
            StringBuilder sb = new StringBuilder(64);
            sb.append("Unexpected number of IObjectWrapper declared fields: ");
            sb.append(length);
            throw new IllegalArgumentException(sb.toString());
        }
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return (T) field.get(iBinderAsBinder);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
        } catch (NullPointerException e2) {
            throw new IllegalArgumentException("Binder object is null.", e2);
        }
    }
}
