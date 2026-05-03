package p095;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p094.AbstractC3883;
import p094.C3895;

/* JADX INFO: renamed from: ʾᐧ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3905 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private Map<Short, C3904> f10693 = new HashMap();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private C3895 f10694;

    /* JADX INFO: renamed from: ʾᐧ.ˊ$ʻ, reason: contains not printable characters */
    public static class C3906 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private C3911 f10695;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private C3909 f10696;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private C3902 f10697;

        public C3906(C3911 c3911, C3909 c3909, C3902 c3902) {
            this.f10695 = c3911;
            this.f10696 = c3909;
            this.f10697 = c3902;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public C3902 m8541() {
            return this.f10697;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public C3909 m8542() {
            return this.f10696;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public C3911 m8543() {
            return this.f10695;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8537(C3904 c3904) {
        this.f10693.put(Short.valueOf(c3904.m8530()), c3904);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public C3904 m8538(short s) {
        return this.f10693.get(Short.valueOf(s));
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public List<C3906> m8539(long j) {
        AbstractC3883 abstractC3883M8518;
        short s = (short) (255 & (j >> 16));
        int i = (int) (65535 & j);
        C3904 c3904M8538 = m8538((short) ((j >> 24) & 255));
        if (c3904M8538 == null) {
            return Collections.emptyList();
        }
        C3911 c3911M8532 = c3904M8538.m8532(s);
        List<C3909> listM8534 = c3904M8538.m8534(s);
        if (c3911M8532 == null || listM8534 == null) {
            return Collections.emptyList();
        }
        if (!c3911M8532.m8570(i)) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (C3909 c3909 : listM8534) {
            C3902 c3902M8554 = c3909.m8554(i);
            if (c3902M8554 != null && (abstractC3883M8518 = c3902M8554.m8518()) != null && (!(abstractC3883M8518 instanceof AbstractC3883.C3893) || j != ((AbstractC3883.C3893) abstractC3883M8518).m8481())) {
                arrayList.add(new C3906(c3911M8532, c3909, c3902M8554));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m8540(C3895 c3895) {
        this.f10694 = c3895;
    }
}
