package org.jf.dexlib2.iface.reference;

/* JADX INFO: loaded from: classes.dex */
public interface StringReference extends Reference, CharSequence, Comparable<CharSequence> {
    int compareTo(CharSequence charSequence);

    /* bridge */ /* synthetic */ int compareTo(Object obj);

    boolean equals(Object obj);

    String getString();

    int hashCode();
}
