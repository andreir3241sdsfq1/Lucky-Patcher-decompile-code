package org.jf.dexlib2.iface.reference;

/* JADX INFO: loaded from: classes.dex */
public interface FieldReference extends Reference, Comparable<FieldReference> {
    @Override // java.lang.Comparable
    /* bridge */ /* synthetic */ int compareTo(FieldReference fieldReference);

    /* JADX WARN: Can't rename method to resolve collision */
    int compareTo(FieldReference fieldReference);

    boolean equals(Object obj);

    String getDefiningClass();

    String getName();

    String getType();

    int hashCode();
}
