package org.jf.dexlib2.iface;

import java.util.List;
import java.util.Set;
import org.jf.dexlib2.iface.reference.MethodReference;

/* JADX INFO: loaded from: classes.dex */
public interface Method extends MethodReference, Member {
    @Override // org.jf.dexlib2.iface.Member
    int getAccessFlags();

    @Override // org.jf.dexlib2.iface.Annotatable
    Set<? extends Annotation> getAnnotations();

    @Override // org.jf.dexlib2.iface.Member
    String getDefiningClass();

    MethodImplementation getImplementation();

    @Override // org.jf.dexlib2.iface.Member
    String getName();

    List<? extends MethodParameter> getParameters();

    String getReturnType();
}
