package p019;

import com.google.common.collect.AbstractC1447;
import p027.AbstractC2334;

/* JADX INFO: renamed from: ʻᵎ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2185 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final AbstractC2334<String, CharSequence> f6384 = new C2186();

    /* JADX INFO: renamed from: ʻᵎ.ʻ$ʻ, reason: contains not printable characters */
    class C2186 extends AbstractC2334<String, CharSequence> {
        C2186() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p027.AbstractC2334
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo5829(CharSequence charSequence) {
            return charSequence instanceof String;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p027.AbstractC2334
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public String mo5830(CharSequence charSequence) {
            return charSequence.toString();
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static AbstractC1447<String> m5843(Iterable<? extends CharSequence> iterable) {
        return f6384.m6254(iterable);
    }
}
