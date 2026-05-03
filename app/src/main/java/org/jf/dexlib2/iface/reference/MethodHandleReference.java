package org.jf.dexlib2.iface.reference;

/* JADX INFO: loaded from: classes.dex */
public interface MethodHandleReference extends Reference, Comparable<MethodHandleReference> {
    @Override // java.lang.Comparable
    /* bridge */ /* synthetic */ int compareTo(MethodHandleReference methodHandleReference);

    /* JADX WARN: Can't rename method to resolve collision */
    int compareTo(MethodHandleReference methodHandleReference);

    boolean equals(Object obj);

    Reference getMemberReference();

    int getMethodHandleType();

    int hashCode();
}
