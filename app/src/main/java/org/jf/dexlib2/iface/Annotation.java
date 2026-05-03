package org.jf.dexlib2.iface;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface Annotation extends BasicAnnotation, Comparable<Annotation> {
    /* bridge */ /* synthetic */ int compareTo(Object obj);

    int compareTo(Annotation annotation);

    boolean equals(Object obj);

    @Override // org.jf.dexlib2.iface.BasicAnnotation
    Set<? extends AnnotationElement> getElements();

    @Override // org.jf.dexlib2.iface.BasicAnnotation
    String getType();

    int getVisibility();

    int hashCode();
}
