package org.jf.dexlib2.iface.value;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface ArrayEncodedValue extends EncodedValue {
    @Override // java.lang.Comparable
    /* bridge */ /* synthetic */ int compareTo(EncodedValue encodedValue);

    /* JADX WARN: Can't rename method to resolve collision */
    int compareTo(EncodedValue encodedValue);

    boolean equals(Object obj);

    List<? extends EncodedValue> getValue();

    int hashCode();
}
