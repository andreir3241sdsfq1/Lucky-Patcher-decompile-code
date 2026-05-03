package p077;

import java.io.Serializable;

/* JADX INFO: renamed from: ʽﾞ.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2933<T> implements Serializable {
    AbstractC2933() {
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static <T> AbstractC2933<T> m7879() {
        return C2910.m7837();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static <T> AbstractC2933<T> m7880(T t) {
        return t == null ? m7879() : new C2947(t);
    }

    /* JADX INFO: renamed from: ʽ */
    public abstract T mo7838(T t);
}
