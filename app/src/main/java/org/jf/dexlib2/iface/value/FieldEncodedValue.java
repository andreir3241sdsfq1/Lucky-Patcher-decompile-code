package org.jf.dexlib2.iface.value;

import org.jf.dexlib2.iface.reference.FieldReference;

/* JADX INFO: loaded from: classes.dex */
public interface FieldEncodedValue extends EncodedValue {
    @Override // java.lang.Comparable
    /* bridge */ /* synthetic */ int compareTo(EncodedValue encodedValue);

    /* JADX WARN: Can't rename method to resolve collision */
    int compareTo(EncodedValue encodedValue);

    boolean equals(Object obj);

    FieldReference getValue();

    int hashCode();
}
