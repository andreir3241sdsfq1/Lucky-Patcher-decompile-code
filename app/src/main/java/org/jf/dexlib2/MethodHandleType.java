package org.jf.dexlib2;

import com.google.common.collect.AbstractC1438;
import com.google.common.collect.InterfaceC1404;
import org.jf.util.ExceptionWithContext;

/* JADX INFO: loaded from: classes.dex */
public class MethodHandleType {
    public static final int INSTANCE_GET = 3;
    public static final int INSTANCE_PUT = 2;
    public static final int INVOKE_CONSTRUCTOR = 6;
    public static final int INVOKE_DIRECT = 7;
    public static final int INVOKE_INSTANCE = 5;
    public static final int INVOKE_INTERFACE = 8;
    public static final int INVOKE_STATIC = 4;
    public static final int STATIC_GET = 1;
    public static final int STATIC_PUT = 0;
    private static final InterfaceC1404<Integer, String> methodHandleTypeNames = new AbstractC1438.C1439().mo5178(0, "static-put").mo5178(1, "static-get").mo5178(2, "instance-put").mo5178(3, "instance-get").mo5178(4, "invoke-static").mo5178(5, "invoke-instance").mo5178(6, "invoke-constructor").mo5178(7, "invoke-direct").mo5178(8, "invoke-interface").mo5177();

    public static int getMethodHandleType(String str) {
        Integer num = methodHandleTypeNames.mo5095().get(str);
        if (num != null) {
            return num.intValue();
        }
        throw new ExceptionWithContext("Invalid method handle type: %s", str);
    }

    public static String toString(int i) {
        String str = methodHandleTypeNames.get(Integer.valueOf(i));
        if (str != null) {
            return str;
        }
        throw new InvalidMethodHandleTypeException(i);
    }

    public static class InvalidMethodHandleTypeException extends ExceptionWithContext {
        private final int methodHandleType;

        public InvalidMethodHandleTypeException(int i) {
            super("Invalid method handle type: %d", Integer.valueOf(i));
            this.methodHandleType = i;
        }

        public int getMethodHandleType() {
            return this.methodHandleType;
        }

        public InvalidMethodHandleTypeException(int i, String str, Object... objArr) {
            super(str, objArr);
            this.methodHandleType = i;
        }
    }
}
