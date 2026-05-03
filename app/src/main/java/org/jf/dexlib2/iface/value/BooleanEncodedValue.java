package org.jf.dexlib2.iface.value;

/* JADX INFO: loaded from: classes.dex */
public interface BooleanEncodedValue extends EncodedValue {
    @Override // java.lang.Comparable
    /* bridge */ /* synthetic */ int compareTo(EncodedValue encodedValue);

    /* JADX WARN: Can't rename method to resolve collision */
    int compareTo(EncodedValue encodedValue);

    boolean equals(Object obj);

    boolean getValue();

    int hashCode();
}
