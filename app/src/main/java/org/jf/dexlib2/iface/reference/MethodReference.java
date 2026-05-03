package org.jf.dexlib2.iface.reference;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface MethodReference extends Reference, Comparable<MethodReference> {
    @Override // java.lang.Comparable
    /* bridge */ /* synthetic */ int compareTo(MethodReference methodReference);

    /* JADX WARN: Can't rename method to resolve collision */
    int compareTo(MethodReference methodReference);

    boolean equals(Object obj);

    String getDefiningClass();

    String getName();

    List<? extends CharSequence> getParameterTypes();

    String getReturnType();

    int hashCode();
}
