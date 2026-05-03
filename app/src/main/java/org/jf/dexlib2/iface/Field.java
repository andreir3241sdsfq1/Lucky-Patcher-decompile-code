package org.jf.dexlib2.iface;

import java.util.Set;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.iface.value.EncodedValue;

/* JADX INFO: loaded from: classes.dex */
public interface Field extends FieldReference, Member {
    @Override // org.jf.dexlib2.iface.Member
    int getAccessFlags();

    @Override // org.jf.dexlib2.iface.Annotatable
    Set<? extends Annotation> getAnnotations();

    @Override // org.jf.dexlib2.iface.Member
    String getDefiningClass();

    EncodedValue getInitialValue();

    @Override // org.jf.dexlib2.iface.Member
    String getName();

    String getType();
}
