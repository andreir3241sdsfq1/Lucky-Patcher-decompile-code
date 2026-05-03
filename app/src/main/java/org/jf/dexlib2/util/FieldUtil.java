package org.jf.dexlib2.util;

import org.jf.dexlib2.AccessFlags;
import org.jf.dexlib2.iface.Field;
import p077.InterfaceC2939;

/* JADX INFO: loaded from: classes.dex */
public final class FieldUtil {
    public static InterfaceC2939<Field> FIELD_IS_STATIC = new InterfaceC2939<Field>() { // from class: org.jf.dexlib2.util.FieldUtil.1
        @Override // p077.InterfaceC2939
        public boolean apply(Field field) {
            return field != null && FieldUtil.isStatic(field);
        }
    };
    public static InterfaceC2939<Field> FIELD_IS_INSTANCE = new InterfaceC2939<Field>() { // from class: org.jf.dexlib2.util.FieldUtil.2
        @Override // p077.InterfaceC2939
        public boolean apply(Field field) {
            return (field == null || FieldUtil.isStatic(field)) ? false : true;
        }
    };

    private FieldUtil() {
    }

    public static boolean isStatic(Field field) {
        return AccessFlags.STATIC.isSet(field.getAccessFlags());
    }
}
