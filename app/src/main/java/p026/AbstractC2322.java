package p026;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: renamed from: ʼ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2322<I, O> {

    /* JADX INFO: renamed from: ʼ.ʻ$ʻ, reason: contains not printable characters */
    public static final class C2323<T> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        @SuppressLint({"UnknownNullness"})
        private final T f6610;

        public C2323(@SuppressLint({"UnknownNullness"}) T t) {
            this.f6610 = t;
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public T m6230() {
            return this.f6610;
        }
    }

    /* JADX INFO: renamed from: ʻ */
    public abstract Intent mo2198(Context context, @SuppressLint({"UnknownNullness"}) I i);

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public C2323<O> mo6229(Context context, @SuppressLint({"UnknownNullness"}) I i) {
        return null;
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: ʽ */
    public abstract O mo2199(int i, Intent intent);
}
