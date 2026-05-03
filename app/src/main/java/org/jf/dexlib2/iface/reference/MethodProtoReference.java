package org.jf.dexlib2.iface.reference;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface MethodProtoReference extends Reference, Comparable<MethodProtoReference> {
    @Override // java.lang.Comparable
    /* bridge */ /* synthetic */ int compareTo(MethodProtoReference methodProtoReference);

    /* JADX WARN: Can't rename method to resolve collision */
    int compareTo(MethodProtoReference methodProtoReference);

    boolean equals(Object obj);

    List<? extends CharSequence> getParameterTypes();

    String getReturnType();

    int hashCode();
}
