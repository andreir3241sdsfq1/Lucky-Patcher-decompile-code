package org.jf.dexlib2.iface;

import org.jf.dexlib2.iface.reference.TypeReference;

/* JADX INFO: loaded from: classes.dex */
public interface ExceptionHandler extends Comparable<ExceptionHandler> {
    @Override // java.lang.Comparable
    /* bridge */ /* synthetic */ int compareTo(ExceptionHandler exceptionHandler);

    /* JADX WARN: Can't rename method to resolve collision */
    int compareTo(ExceptionHandler exceptionHandler);

    boolean equals(Object obj);

    String getExceptionType();

    TypeReference getExceptionTypeReference();

    int getHandlerCodeAddress();

    int hashCode();
}
