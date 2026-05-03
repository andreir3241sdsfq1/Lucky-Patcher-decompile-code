package p002;

import p016.InterfaceC2158;
import p016.InterfaceC2165;
import p083.C3000;

/* JADX INFO: renamed from: ʻʼ.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1877 implements InterfaceC2165 {
    public boolean equals(Object obj) {
        return obj instanceof InterfaceC2165;
    }

    @Override // p016.InterfaceC2158
    public int getValueType() {
        return 30;
    }

    public int hashCode() {
        return 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC2158 interfaceC2158) {
        return C3000.m8001(getValueType(), interfaceC2158.getValueType());
    }
}
