package com.v7878.unsafe;

import com.google.common.util.concurrent.C1512;
import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class SunUnsafe {
    private static final Unsafe unsafe;

    static {
        try {
            Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            unsafe = (Unsafe) declaredField.get(null);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            throw new RuntimeException(e);
        }
    }

    public static int addressSize() {
        return unsafe.addressSize();
    }

    public static Object allocateInstance(Class<?> cls) throws InstantiationException {
        return unsafe.allocateInstance(cls);
    }

    public static long allocateMemory(long j) {
        return unsafe.allocateMemory(j);
    }

    public static int arrayBaseOffset(Class<?> cls) {
        return unsafe.arrayBaseOffset(cls);
    }

    public static int arrayIndexScale(Class<?> cls) {
        return unsafe.arrayIndexScale(cls);
    }

    public static boolean compareAndSwapInt(Object obj, long j, int i, int i2) {
        return unsafe.compareAndSwapInt(obj, j, i, i2);
    }

    public static boolean compareAndSwapLong(Object obj, long j, long j2, long j3) {
        return unsafe.compareAndSwapLong(obj, j, j2, j3);
    }

    public static boolean compareAndSwapObject(Object obj, long j, Object obj2, Object obj3) {
        return C1512.m5387(unsafe, obj, j, obj2, obj3);
    }

    public static void copyMemory(long j, long j2, long j3) {
        unsafe.copyMemory(j, j2, j3);
    }

    public static void freeMemory(long j) {
        unsafe.freeMemory(j);
    }

    public static void fullFence() {
        unsafe.fullFence();
    }

    public static int getAndAddInt(Object obj, long j, int i) {
        int intVolatile;
        do {
            intVolatile = getIntVolatile(obj, j);
        } while (!compareAndSwapInt(obj, j, intVolatile, intVolatile + i));
        return intVolatile;
    }

    public static long getAndAddLong(Object obj, long j, long j2) {
        long longVolatile;
        do {
            longVolatile = getLongVolatile(obj, j);
        } while (!compareAndSwapLong(obj, j, longVolatile, longVolatile + j2));
        return longVolatile;
    }

    public static int getAndSetInt(Object obj, long j, int i) {
        int intVolatile;
        do {
            intVolatile = getIntVolatile(obj, j);
        } while (!compareAndSwapInt(obj, j, intVolatile, i));
        return intVolatile;
    }

    public static long getAndSetLong(Object obj, long j, long j2) {
        long longVolatile;
        do {
            longVolatile = getLongVolatile(obj, j);
        } while (!compareAndSwapLong(obj, j, longVolatile, j2));
        return longVolatile;
    }

    public static Object getAndSetObject(Object obj, long j, Object obj2) {
        Object objectVolatile;
        do {
            objectVolatile = getObjectVolatile(obj, j);
        } while (!compareAndSwapObject(obj, j, objectVolatile, obj2));
        return objectVolatile;
    }

    public static boolean getBoolean(Object obj, long j) {
        return unsafe.getByte(obj, j) != 0;
    }

    public static byte getByte(Object obj, long j) {
        return unsafe.getByte(obj, j);
    }

    public static char getChar(Object obj, long j) {
        return unsafe.getChar(obj, j);
    }

    public static double getDouble(Object obj, long j) {
        return unsafe.getDouble(obj, j);
    }

    public static float getFloat(Object obj, long j) {
        return unsafe.getFloat(obj, j);
    }

    public static int getInt(Object obj, long j) {
        return unsafe.getInt(obj, j);
    }

    public static int getIntVolatile(Object obj, long j) {
        return unsafe.getIntVolatile(obj, j);
    }

    public static long getLong(Object obj, long j) {
        return unsafe.getLong(obj, j);
    }

    public static long getLongVolatile(Object obj, long j) {
        return unsafe.getLongVolatile(obj, j);
    }

    public static Object getObject(Object obj, long j) {
        return unsafe.getObject(obj, j);
    }

    public static Object getObjectVolatile(Object obj, long j) {
        return unsafe.getObjectVolatile(obj, j);
    }

    public static short getShort(Object obj, long j) {
        return unsafe.getShort(obj, j);
    }

    public static Unsafe getUnsafe() {
        return unsafe;
    }

    public static Class<?> getUnsafeClass() {
        return Unsafe.class;
    }

    public static void loadFence() {
        unsafe.loadFence();
    }

    public static long objectFieldOffset(Field field) {
        return unsafe.objectFieldOffset(field);
    }

    public static int pageSize() {
        return unsafe.pageSize();
    }

    public static void park(boolean z, long j) {
        unsafe.park(z, j);
    }

    public static void putBoolean(Object obj, long j, boolean z) {
        unsafe.putByte(obj, j, z ? (byte) 1 : (byte) 0);
    }

    public static void putByte(Object obj, long j, byte b) {
        unsafe.putByte(obj, j, b);
    }

    public static void putChar(Object obj, long j, char c) {
        unsafe.putChar(obj, j, c);
    }

    public static void putDouble(Object obj, long j, double d) {
        unsafe.putDouble(obj, j, d);
    }

    public static void putFloat(Object obj, long j, float f) {
        unsafe.putFloat(obj, j, f);
    }

    public static void putInt(Object obj, long j, int i) {
        unsafe.putInt(obj, j, i);
    }

    public static void putIntVolatile(Object obj, long j, int i) {
        unsafe.putIntVolatile(obj, j, i);
    }

    public static void putLong(Object obj, long j, long j2) {
        unsafe.putLong(obj, j, j2);
    }

    public static void putLongVolatile(Object obj, long j, long j2) {
        unsafe.putLongVolatile(obj, j, j2);
    }

    public static void putObject(Object obj, long j, Object obj2) {
        unsafe.putObject(obj, j, obj2);
    }

    public static void putObjectVolatile(Object obj, long j, Object obj2) {
        unsafe.putObjectVolatile(obj, j, obj2);
    }

    public static void putOrderedInt(Object obj, long j, int i) {
        unsafe.putOrderedInt(obj, j, i);
    }

    public static void putOrderedLong(Object obj, long j, long j2) {
        unsafe.putOrderedLong(obj, j, j2);
    }

    public static void putOrderedObject(Object obj, long j, Object obj2) {
        unsafe.putOrderedObject(obj, j, obj2);
    }

    public static void putShort(Object obj, long j, short s) {
        unsafe.putShort(obj, j, s);
    }

    public static void setMemory(long j, long j2, byte b) {
        unsafe.setMemory(j, j2, b);
    }

    public static void storeFence() {
        unsafe.storeFence();
    }

    public static void unpark(Object obj) {
        unsafe.unpark(obj);
    }

    public static boolean getBoolean(long j) {
        return unsafe.getByte(j) != 0;
    }

    public static byte getByte(long j) {
        return unsafe.getByte(j);
    }

    public static char getChar(long j) {
        return unsafe.getChar(j);
    }

    public static double getDouble(long j) {
        return unsafe.getDouble(j);
    }

    public static float getFloat(long j) {
        return unsafe.getFloat(j);
    }

    public static int getInt(long j) {
        return unsafe.getInt(j);
    }

    public static long getLong(long j) {
        return unsafe.getLong(j);
    }

    public static short getShort(long j) {
        return unsafe.getShort(j);
    }

    public static void putBoolean(long j, boolean z) {
        unsafe.putByte(j, z ? (byte) 1 : (byte) 0);
    }

    public static void putByte(long j, byte b) {
        unsafe.putByte(j, b);
    }

    public static void putChar(long j, char c) {
        unsafe.putChar(j, c);
    }

    public static void putDouble(long j, double d) {
        unsafe.putDouble(j, d);
    }

    public static void putFloat(long j, float f) {
        unsafe.putFloat(j, f);
    }

    public static void putInt(long j, int i) {
        unsafe.putInt(j, i);
    }

    public static void putLong(long j, long j2) {
        unsafe.putLong(j, j2);
    }

    public static void putShort(long j, short s) {
        unsafe.putShort(j, s);
    }
}
