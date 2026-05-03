package sun.security.x509;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
class AVAComparator implements Comparator<AVA> {
    private static final Comparator<AVA> INSTANCE = new AVAComparator();

    private AVAComparator() {
    }

    static Comparator<AVA> getInstance() {
        return INSTANCE;
    }

    @Override // java.util.Comparator
    public int compare(AVA ava, AVA ava2) {
        boolean zHasRFC2253Keyword = ava.hasRFC2253Keyword();
        return zHasRFC2253Keyword == ava2.hasRFC2253Keyword() ? ava.toRFC2253CanonicalString().compareTo(ava2.toRFC2253CanonicalString()) : zHasRFC2253Keyword ? -1 : 1;
    }
}
