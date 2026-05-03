package org.jf.dexlib2.iface.value;

import java.util.Set;
import org.jf.dexlib2.iface.AnnotationElement;
import org.jf.dexlib2.iface.BasicAnnotation;

/* JADX INFO: loaded from: classes.dex */
public interface AnnotationEncodedValue extends EncodedValue, BasicAnnotation {
    @Override // java.lang.Comparable
    /* bridge */ /* synthetic */ int compareTo(EncodedValue encodedValue);

    /* JADX WARN: Can't rename method to resolve collision */
    int compareTo(EncodedValue encodedValue);

    boolean equals(Object obj);

    Set<? extends AnnotationElement> getElements();

    String getType();

    int hashCode();
}
