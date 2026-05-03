package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import p131.C4362;

/* JADX INFO: renamed from: androidx.core.app.ʼˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C0455 implements Iterable<Intent> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final ArrayList<Intent> f1870 = new ArrayList<>();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Context f1871;

    /* JADX INFO: renamed from: androidx.core.app.ʼˋ$ʻ, reason: contains not printable characters */
    public interface InterfaceC0456 {
        Intent getSupportParentActivityIntent();
    }

    private C0455(Context context) {
        this.f1871 = context;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static C0455 m1448(Context context) {
        return new C0455(context);
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f1870.iterator();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public C0455 m1449(Intent intent) {
        this.f1870.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public C0455 m1450(Activity activity) {
        Intent supportParentActivityIntent = activity instanceof InterfaceC0456 ? ((InterfaceC0456) activity).getSupportParentActivityIntent() : null;
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = C0506.m1510(activity);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(this.f1871.getPackageManager());
            }
            m1451(component);
            m1449(supportParentActivityIntent);
        }
        return this;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public C0455 m1451(ComponentName componentName) {
        int size = this.f1870.size();
        try {
            Intent intentM1511 = C0506.m1511(this.f1871, componentName);
            while (intentM1511 != null) {
                this.f1870.add(size, intentM1511);
                intentM1511 = C0506.m1511(this.f1871, intentM1511.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m1452() {
        m1453(null);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m1453(Bundle bundle) {
        if (this.f1870.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        ArrayList<Intent> arrayList = this.f1870;
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (C4362.m9752(this.f1871, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f1871.startActivity(intent);
    }
}
