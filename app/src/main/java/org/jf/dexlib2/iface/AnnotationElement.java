package org.jf.dexlib2.iface;

import org.jf.dexlib2.iface.value.EncodedValue;

/* JADX INFO: loaded from: classes.dex */
public interface AnnotationElement extends Comparable<AnnotationElement> {
    @Override // java.lang.Comparable
    /* bridge */ /* synthetic */ int compareTo(AnnotationElement annotationElement);

    /* JADX WARN: Can't rename method to resolve collision */
    int compareTo(AnnotationElement annotationElement);

    boolean equals(Object obj);

    String getName();

    EncodedValue getValue();

    int hashCode();
}
