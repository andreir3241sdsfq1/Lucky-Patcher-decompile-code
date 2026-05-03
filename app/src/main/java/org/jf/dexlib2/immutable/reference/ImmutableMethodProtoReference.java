package org.jf.dexlib2.immutable.reference;

import com.google.common.collect.AbstractC1447;
import java.util.List;
import org.jf.dexlib2.base.reference.BaseMethodProtoReference;
import org.jf.dexlib2.iface.reference.MethodProtoReference;
import org.jf.dexlib2.immutable.util.CharSequenceConverter;
import org.jf.util.ImmutableUtils;

/* JADX INFO: loaded from: classes.dex */
public class ImmutableMethodProtoReference extends BaseMethodProtoReference implements ImmutableReference {
    protected final AbstractC1447<String> parameters;
    protected final String returnType;

    public ImmutableMethodProtoReference(AbstractC1447<String> abstractC1447, String str) {
        this.parameters = ImmutableUtils.nullToEmptyList(abstractC1447);
        this.returnType = str;
    }

    public static ImmutableMethodProtoReference of(MethodProtoReference methodProtoReference) {
        return methodProtoReference instanceof ImmutableMethodProtoReference ? (ImmutableMethodProtoReference) methodProtoReference : new ImmutableMethodProtoReference(methodProtoReference.getParameterTypes(), methodProtoReference.getReturnType());
    }

    @Override // org.jf.dexlib2.iface.reference.MethodProtoReference
    public List<? extends CharSequence> getParameterTypes() {
        return this.parameters;
    }

    @Override // org.jf.dexlib2.iface.reference.MethodProtoReference
    public String getReturnType() {
        return this.returnType;
    }

    public ImmutableMethodProtoReference(Iterable<? extends CharSequence> iterable, String str) {
        this.parameters = CharSequenceConverter.immutableStringList(iterable);
        this.returnType = str;
    }
}
