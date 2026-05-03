package org.jf.dexlib2.base.value;

import org.jf.dexlib2.iface.value.BooleanEncodedValue;
import org.jf.dexlib2.iface.value.EncodedValue;
import p083.C2998;
import p083.C3000;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseBooleanEncodedValue implements BooleanEncodedValue {
    @Override // org.jf.dexlib2.iface.value.BooleanEncodedValue
    public boolean equals(Object obj) {
        return (obj instanceof BooleanEncodedValue) && getValue() == ((BooleanEncodedValue) obj).getValue();
    }

    @Override // org.jf.dexlib2.iface.value.EncodedValue
    public int getValueType() {
        return 31;
    }

    @Override // org.jf.dexlib2.iface.value.BooleanEncodedValue
    public int hashCode() {
        return getValue() ? 1 : 0;
    }

    @Override // org.jf.dexlib2.iface.value.BooleanEncodedValue, java.lang.Comparable
    public int compareTo(EncodedValue encodedValue) {
        int iM8001 = C3000.m8001(getValueType(), encodedValue.getValueType());
        return iM8001 != 0 ? iM8001 : C2998.m7999(getValue(), ((BooleanEncodedValue) encodedValue).getValue());
    }
}
