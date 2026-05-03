package p022;

import p015.InterfaceC2147;
import p015.InterfaceC2148;

/* JADX INFO: renamed from: ʻⁱ.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2227<StringKey, TypeKey, ProtoRefKey extends InterfaceC2147, MethodRefKey extends InterfaceC2148, MethodKey> extends InterfaceC2224<MethodRefKey> {
    int getMethodIndex(MethodKey methodkey);

    MethodRefKey getMethodReference(MethodKey methodkey);

    ProtoRefKey getPrototype(MethodKey methodkey);

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    TypeKey mo6022(MethodRefKey methodrefkey);

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    StringKey mo6023(MethodRefKey methodrefkey);

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    ProtoRefKey mo6024(MethodRefKey methodrefkey);
}
