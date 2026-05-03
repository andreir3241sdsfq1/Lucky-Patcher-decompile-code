package org.jf.dexlib2.iface.value;

import org.jf.dexlib2.iface.reference.MethodHandleReference;

/* JADX INFO: loaded from: classes.dex */
public interface MethodHandleEncodedValue extends EncodedValue {
    @Override // java.lang.Comparable
    /* bridge */ /* synthetic */ int compareTo(EncodedValue encodedValue);

    /* JADX WARN: Can't rename method to resolve collision */
    int compareTo(EncodedValue encodedValue);

    boolean equals(Object obj);

    MethodHandleReference getValue();

    int hashCode();
}
