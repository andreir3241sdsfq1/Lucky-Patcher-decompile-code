package com.v7878.oat;

import com.v7878.oat.Reflection;
import com.v7878.oat.Utils;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.util.Arrays;
import java.util.function.IntFunction;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public class Reflection {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int ART_FIELD_PADDING;
    public static final int ART_FIELD_SIZE;
    public static final int ART_METHOD_PADDING;
    public static final int ART_METHOD_SIZE;
    private static final Class<MethodHandle> MethodHandleImplClass = (Class) Utils.nothrows_run(new Utils.TRun() { // from class: com.v7878.oat.ᴵ
        @Override // com.v7878.oat.Utils.TRun
        public final Object run() {
            return Reflection.lambda$static$0();
        }
    });
    private static final Method mGetArtField;

    private static class AccessibleObjectMirror {
        public boolean override;

        private AccessibleObjectMirror() {
        }
    }

    static class ClassMirror {
        public int accessFlags;
        public int classFlags;
        public ClassLoader classLoader;
        public int classSize;
        public int clinitThreadId;
        public Class<?> componentType;
        public short copiedMethodsOffset;
        public Object dexCache;
        public int dexClassDefIndex;
        public volatile int dexTypeIndex;
        public Object extData;
        public long iFields;
        public Object[] ifTable;
        public long methods;
        public String name;
        public int numReferenceInstanceFields;
        public int numReferenceStaticFields;
        public int objectSize;
        public int objectSizeAllocFastPath;
        public int primitiveType;
        public int referenceInstanceOffsets;
        public long sFields;
        public int status;
        public Class<?> superClass;
        public short virtualMethodsOffset;
        public Object vtable;

        ClassMirror() {
        }
    }

    private static class ExecutableMirror extends AccessibleObjectMirror {
        public int accessFlags;
        public long artMethod;
        public Class<?> declaringClass;
        public Class<?> declaringClassOfOverriddenMethod;
        public int dexMethodIndex;
        public volatile boolean hasRealParameterData;
        public volatile Parameter[] parameters;

        private ExecutableMirror() {
            super();
        }
    }

    private static class FieldMirror extends AccessibleObjectMirror {
        public int accessFlags;
        public int artFieldIndex;
        public Class<?> declaringClass;
        public int offset;
        public Class<?> type;

        private FieldMirror() {
            super();
        }
    }

    private static final class HandleInfoMirror {
        public MethodHandleImplMirror handle;
        public Member member;

        private HandleInfoMirror() {
        }
    }

    private static final class MethodHandleImplMirror extends MethodHandleMirror {
        public HandleInfoMirror info;

        private MethodHandleImplMirror() {
            super();
        }
    }

    private static class MethodHandleMirror {
        public long artFieldOrMethod;
        public Object different1;
        public Object different2;
        public int handleKind;
        public MethodType type;

        private MethodHandleMirror() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class Test {
        public static int sa;
        public static int sb;
        public static final Method am = (Method) Utils.nothrows_run(new Utils.TRun() { // from class: com.v7878.oat.ﹶ
            @Override // com.v7878.oat.Utils.TRun
            public final Object run() {
                return Reflection.Test.lambda$static$0();
            }
        });
        public static final Method bm = (Method) Utils.nothrows_run(new Utils.TRun() { // from class: com.v7878.oat.ﾞ
            @Override // com.v7878.oat.Utils.TRun
            public final Object run() {
                return Reflection.Test.lambda$static$1();
            }
        });
        public static final Field af = (Field) Utils.nothrows_run(new Utils.TRun() { // from class: com.v7878.oat.ﾞﾞ
            @Override // com.v7878.oat.Utils.TRun
            public final Object run() {
                return Reflection.Test.lambda$static$2();
            }
        });
        public static final Field bf = (Field) Utils.nothrows_run(new Utils.TRun() { // from class: com.v7878.oat.ᐧᐧ
            @Override // com.v7878.oat.Utils.TRun
            public final Object run() {
                return Reflection.Test.lambda$static$3();
            }
        });

        private Test() {
        }

        public static void a() {
        }

        public static void b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Method lambda$static$0() throws Throwable {
            return Test.class.getDeclaredMethod("a", null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Method lambda$static$1() throws Throwable {
            return Test.class.getDeclaredMethod("b", null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Field lambda$static$2() throws Throwable {
            return Test.class.getDeclaredField("sa");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Field lambda$static$3() throws Throwable {
            return Test.class.getDeclaredField("sb");
        }
    }

    static {
        ClassMirror[] classMirrorArr = (ClassMirror[]) arrayCast(ClassMirror.class, Test.class);
        long artMethod = getArtMethod(Test.am);
        int iAbs = (int) Math.abs(getArtMethod(Test.bm) - artMethod);
        ART_METHOD_SIZE = iAbs;
        ART_METHOD_PADDING = (((int) ((artMethod - classMirrorArr[0].methods) - 4)) % iAbs) + 4;
        mGetArtField = getDeclaredMethod(Field.class, "getArtField", new Class[0]);
        long artField = getArtField(Test.af);
        int iAbs2 = (int) Math.abs(getArtField(Test.bf) - artField);
        ART_FIELD_SIZE = iAbs2;
        ART_FIELD_PADDING = (((int) ((artField - classMirrorArr[0].sFields) - 4)) % iAbs2) + 4;
    }

    public static <T> T[] arrayCast(Class<T> cls, Object... objArr) {
        T[] tArr = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, objArr.length));
        for (int i = 0; i < objArr.length; i++) {
            AndroidUnsafe.putObject(tArr, ((long) AndroidUnsafe.ARRAY_OBJECT_BASE_OFFSET) + (((long) i) * ((long) AndroidUnsafe.ARRAY_OBJECT_INDEX_SCALE)), objArr[i]);
        }
        return tArr;
    }

    public static int fieldOffset(Field field) {
        return ((FieldMirror[]) arrayCast(FieldMirror.class, field))[0].offset;
    }

    public static long getArtField(final Field field) {
        return ((Long) Utils.nothrows_run(new Utils.TRun() { // from class: com.v7878.oat.ﹳ
            @Override // com.v7878.oat.Utils.TRun
            public final Object run() {
                return Reflection.lambda$getArtField$1(field);
            }
        })).longValue();
    }

    public static long getArtMethod(Executable executable) {
        return ((ExecutableMirror[]) arrayCast(ExecutableMirror.class, executable))[0].artMethod;
    }

    public static <T> Constructor<T> getDeclaredConstructor(Class<T> cls, Class<?>... clsArr) {
        return Utils.searchConstructor(getDeclaredConstructors(cls), clsArr);
    }

    public static <T> Constructor<T>[] getDeclaredConstructors(Class<T> cls) {
        return (Constructor[]) Arrays.stream(getDeclaredExecutables(cls)).filter(new Predicate() { // from class: com.v7878.oat.ٴ
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return Reflection.lambda$getDeclaredConstructors$4((Executable) obj);
            }
        }).toArray(new IntFunction() { // from class: com.v7878.oat.ᐧ
            @Override // java.util.function.IntFunction
            public final Object apply(int i) {
                return Reflection.lambda$getDeclaredConstructors$5(i);
            }
        });
    }

    public static Executable[] getDeclaredExecutables(Class<?> cls) {
        cls.getClass();
        long j = ((ClassMirror[]) arrayCast(ClassMirror.class, cls))[0].methods;
        if (j == 0) {
            return new Executable[0];
        }
        int intN = AndroidUnsafe.getIntN(j);
        Executable[] executableArr = new Executable[intN];
        if (intN == 0) {
            return executableArr;
        }
        MethodHandle methodHandleM5438 = C1552.m5438(AndroidUnsafe.allocateInstance(MethodHandleImplClass));
        MethodHandleImplMirror[] methodHandleImplMirrorArr = (MethodHandleImplMirror[]) arrayCast(MethodHandleImplMirror.class, methodHandleM5438);
        for (int i = 0; i < intN; i++) {
            MethodHandleImplMirror methodHandleImplMirror = methodHandleImplMirrorArr[0];
            methodHandleImplMirror.artFieldOrMethod = ((long) ART_METHOD_PADDING) + j + (((long) ART_METHOD_SIZE) * ((long) i));
            methodHandleImplMirror.info = null;
            Executable executableM5442 = C1556.m5442(MethodHandles.reflectAs(C1554.m5440(), methodHandleM5438));
            setAccessible(executableM5442, true);
            executableArr[i] = executableM5442;
        }
        return executableArr;
    }

    public static Field getDeclaredField(Class<?> cls, String str) {
        return Utils.searchField(getDeclaredFields(cls), str);
    }

    public static Field[] getDeclaredFields(Class<?> cls) {
        Field[] declaredFields0 = getDeclaredFields0(cls, true);
        Field[] declaredFields02 = getDeclaredFields0(cls, false);
        Field[] fieldArr = new Field[declaredFields0.length + declaredFields02.length];
        System.arraycopy(declaredFields0, 0, fieldArr, 0, declaredFields0.length);
        System.arraycopy(declaredFields02, 0, fieldArr, declaredFields0.length, declaredFields02.length);
        return fieldArr;
    }

    public static Field[] getDeclaredFields0(Class<?> cls, boolean z) {
        cls.getClass();
        ClassMirror[] classMirrorArr = (ClassMirror[]) arrayCast(ClassMirror.class, cls);
        long j = z ? classMirrorArr[0].sFields : classMirrorArr[0].iFields;
        if (j == 0) {
            return new Field[0];
        }
        int intN = AndroidUnsafe.getIntN(j);
        Field[] fieldArr = new Field[intN];
        if (intN == 0) {
            return fieldArr;
        }
        MethodHandle methodHandleM5438 = C1552.m5438(AndroidUnsafe.allocateInstance(MethodHandleImplClass));
        MethodHandleImplMirror[] methodHandleImplMirrorArr = (MethodHandleImplMirror[]) arrayCast(MethodHandleImplMirror.class, methodHandleM5438);
        for (int i = 0; i < intN; i++) {
            MethodHandleImplMirror methodHandleImplMirror = methodHandleImplMirrorArr[0];
            methodHandleImplMirror.artFieldOrMethod = ((long) ART_FIELD_PADDING) + j + (((long) ART_FIELD_SIZE) * ((long) i));
            methodHandleImplMirror.info = null;
            methodHandleImplMirror.handleKind = Integer.MAX_VALUE;
            Field field = (Field) MethodHandles.reflectAs(Field.class, methodHandleM5438);
            setAccessible(field, true);
            fieldArr[i] = field;
        }
        return fieldArr;
    }

    public static Method getDeclaredMethod(Class<?> cls, String str, Class<?>... clsArr) {
        return Utils.searchMethod(getDeclaredMethods(cls), str, clsArr);
    }

    public static Method[] getDeclaredMethods(Class<?> cls) {
        return (Method[]) Arrays.stream(getDeclaredExecutables(cls)).filter(new Predicate() { // from class: com.v7878.oat.ᵢ
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return Reflection.lambda$getDeclaredMethods$2((Executable) obj);
            }
        }).toArray(new IntFunction() { // from class: com.v7878.oat.ⁱ
            @Override // java.util.function.IntFunction
            public final Object apply(int i) {
                return Reflection.lambda$getDeclaredMethods$3(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$getArtField$1(Field field) throws Throwable {
        Long l = (Long) mGetArtField.invoke(field, null);
        l.longValue();
        return l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getDeclaredConstructors$4(Executable executable) {
        return (executable instanceof Constructor) && !Modifier.isStatic(executable.getModifiers());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Constructor[] lambda$getDeclaredConstructors$5(int i) {
        return new Constructor[i];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getDeclaredMethods$2(Executable executable) {
        return executable instanceof Method;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Method[] lambda$getDeclaredMethods$3(int i) {
        return new Method[i];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Class lambda$static$0() throws Throwable {
        return Class.forName("java.lang.invoke.MethodHandleImpl");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ MethodHandle lambda$unreflect$6(Method method) throws Throwable {
        return MethodHandles.publicLookup().unreflect(method);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ MethodHandle lambda$unreflect$7(Constructor constructor) throws Throwable {
        return MethodHandles.publicLookup().unreflectConstructor(constructor);
    }

    public static void setAccessible(AccessibleObject accessibleObject, boolean z) {
        if (accessibleObject.isAccessible()) {
            return;
        }
        ((AccessibleObjectMirror[]) arrayCast(AccessibleObjectMirror.class, accessibleObject))[0].override = z;
    }

    public static MethodHandle unreflect(final Method method) {
        setAccessible(method, true);
        return C1552.m5438(Utils.nothrows_run(new Utils.TRun() { // from class: com.v7878.oat.ᵎ
            @Override // com.v7878.oat.Utils.TRun
            public final Object run() {
                return Reflection.lambda$unreflect$6(method);
            }
        }));
    }

    public static MethodHandle unreflect(final Constructor<?> constructor) {
        setAccessible(constructor, true);
        return C1552.m5438(Utils.nothrows_run(new Utils.TRun() { // from class: com.v7878.oat.ᵔ
            @Override // com.v7878.oat.Utils.TRun
            public final Object run() {
                return Reflection.lambda$unreflect$7(constructor);
            }
        }));
    }
}
