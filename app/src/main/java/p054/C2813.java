package p054;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import p115.C4142;

/* JADX INFO: renamed from: ʽʼ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2813 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final C4142<String, C2814> f8739 = new C4142<>();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C4142<String, PropertyValuesHolder[]> f8740 = new C4142<>();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static void m7524(C2813 c2813, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            c2813.m7531(objectAnimator.getPropertyName(), objectAnimator.getValues());
            c2813.m7532(objectAnimator.getPropertyName(), C2814.m7533(objectAnimator));
        } else {
            throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static C2813 m7525(Context context, TypedArray typedArray, int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return m7526(context, resourceId);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static C2813 m7526(Context context, int i) {
        try {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                return m7527(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
            }
            if (animatorLoadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return m7527(arrayList);
        } catch (Exception e) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static C2813 m7527(List<Animator> list) {
        C2813 c2813 = new C2813();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            m7524(c2813, list.get(i));
        }
        return c2813;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2813) {
            return this.f8739.equals(((C2813) obj).f8739);
        }
        return false;
    }

    public int hashCode() {
        return this.f8739.hashCode();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f8739 + "}\n";
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public C2814 m7528(String str) {
        if (m7530(str)) {
            return this.f8739.get(str);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public long m7529() {
        int size = this.f8739.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            C2814 c2814M9169 = this.f8739.m9169(i);
            jMax = Math.max(jMax, c2814M9169.m7536() + c2814M9169.m7537());
        }
        return jMax;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean m7530(String str) {
        return this.f8739.get(str) != null;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m7531(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f8740.put(str, propertyValuesHolderArr);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m7532(String str, C2814 c2814) {
        this.f8739.put(str, c2814);
    }
}
