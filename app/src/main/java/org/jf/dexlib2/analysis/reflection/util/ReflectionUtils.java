package org.jf.dexlib2.analysis.reflection.util;

import com.google.common.collect.AbstractC1438;

/* JADX INFO: loaded from: classes.dex */
public class ReflectionUtils {
    private static AbstractC1438<String, String> primitiveMap = AbstractC1438.m5172().mo5178("boolean", "Z").mo5178("int", "I").mo5178("long", "J").mo5178("double", "D").mo5178("void", "V").mo5178("float", "F").mo5178("char", "C").mo5178("short", "S").mo5178("byte", "B").mo5177();

    public static String dexToJavaName(String str) {
        return str.charAt(0) == '[' ? str.replace('/', '.') : primitiveMap.mo5095().containsKey(str) ? primitiveMap.mo5095().get(str) : str.replace('/', '.').substring(1, str.length() - 2);
    }

    public static String javaToDexName(String str) {
        if (str.charAt(0) == '[') {
            return str.replace('.', '/');
        }
        if (primitiveMap.containsKey(str)) {
            return primitiveMap.get(str);
        }
        return 'L' + str.replace('.', '/') + ';';
    }
}
