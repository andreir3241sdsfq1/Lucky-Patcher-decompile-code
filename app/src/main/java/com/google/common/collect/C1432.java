package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1432 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static int m5158(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static int m5159(Object obj) {
        return m5158(obj == null ? 0 : obj.hashCode());
    }
}
