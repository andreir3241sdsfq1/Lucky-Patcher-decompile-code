package androidx.core.app;

import android.app.Notification;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import androidx.core.app.C0510;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: renamed from: androidx.core.app.ʻᵢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0440 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static Field f1861;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static boolean f1862;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final Object f1860 = new Object();

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static final Object f1863 = new Object();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static SparseArray<Bundle> m1420(List<Bundle> list) {
        int size = list.size();
        SparseArray<Bundle> sparseArray = null;
        for (int i = 0; i < size; i++) {
            Bundle bundle = list.get(i);
            if (bundle != null) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                sparseArray.put(i, bundle);
            }
        }
        return sparseArray;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static Bundle m1421(C0510.C0511 c0511) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatM1524 = c0511.m1524();
        bundle.putInt("icon", iconCompatM1524 != null ? iconCompatM1524.m1563() : 0);
        bundle.putCharSequence("title", c0511.m1528());
        bundle.putParcelable("actionIntent", c0511.m1520());
        Bundle bundle2 = c0511.m1523() != null ? new Bundle(c0511.m1523()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", c0511.m1521());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", m1424(c0511.m1525()));
        bundle.putBoolean("showsUserInterface", c0511.m1527());
        bundle.putInt("semanticAction", c0511.m1526());
        return bundle;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static Bundle m1422(Notification notification) {
        synchronized (f1860) {
            if (f1862) {
                return null;
            }
            try {
                if (f1861 == null) {
                    Field declaredField = Notification.class.getDeclaredField("extras");
                    if (!Bundle.class.isAssignableFrom(declaredField.getType())) {
                        Log.e("NotificationCompat", "Notification.extras field is not of type Bundle");
                        f1862 = true;
                        return null;
                    }
                    declaredField.setAccessible(true);
                    f1861 = declaredField;
                }
                Bundle bundle = (Bundle) f1861.get(notification);
                if (bundle == null) {
                    bundle = new Bundle();
                    f1861.set(notification, bundle);
                }
                return bundle;
            } catch (IllegalAccessException e) {
                Log.e("NotificationCompat", "Unable to access notification extras", e);
                f1862 = true;
                return null;
            } catch (NoSuchFieldException e2) {
                Log.e("NotificationCompat", "Unable to access notification extras", e2);
                f1862 = true;
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static Bundle m1423(C0453 c0453) {
        new Bundle();
        throw null;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static Bundle[] m1424(C0453[] c0453Arr) {
        if (c0453Arr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[c0453Arr.length];
        for (int i = 0; i < c0453Arr.length; i++) {
            C0453 c0453 = c0453Arr[i];
            bundleArr[i] = m1423(null);
        }
        return bundleArr;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static Bundle m1425(Notification.Builder builder, C0510.C0511 c0511) {
        IconCompat iconCompatM1524 = c0511.m1524();
        builder.addAction(iconCompatM1524 != null ? iconCompatM1524.m1563() : 0, c0511.m1528(), c0511.m1520());
        Bundle bundle = new Bundle(c0511.m1523());
        if (c0511.m1525() != null) {
            bundle.putParcelableArray("android.support.remoteInputs", m1424(c0511.m1525()));
        }
        if (c0511.m1522() != null) {
            bundle.putParcelableArray("android.support.dataRemoteInputs", m1424(c0511.m1522()));
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", c0511.m1521());
        return bundle;
    }
}
