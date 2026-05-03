package p077;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: ʽﾞ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2927 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final String f8984;

    private C2927(String str) {
        this.f8984 = (String) C2938.m7895(str);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static C2927 m7859(char c) {
        return new C2927(String.valueOf(c));
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static C2927 m7860(String str) {
        return new C2927(str);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public <A extends Appendable> A m7861(A a, Iterator<?> it) throws IOException {
        C2938.m7895(a);
        if (it.hasNext()) {
            a.append(m7867(it.next()));
            while (it.hasNext()) {
                a.append(this.f8984);
                a.append(m7867(it.next()));
            }
        }
        return a;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public final StringBuilder m7862(StringBuilder sb, Iterable<?> iterable) {
        return m7863(sb, iterable.iterator());
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final StringBuilder m7863(StringBuilder sb, Iterator<?> it) {
        try {
            m7861(sb, it);
            return sb;
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public final String m7864(Iterable<?> iterable) {
        return m7865(iterable.iterator());
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public final String m7865(Iterator<?> it) {
        return m7863(new StringBuilder(), it).toString();
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public final String m7866(Object[] objArr) {
        return m7864(Arrays.asList(objArr));
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    CharSequence m7867(Object obj) {
        C2938.m7895(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }
}
