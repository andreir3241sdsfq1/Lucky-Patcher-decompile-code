package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: androidx.lifecycle.ﹳ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0755 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final InterfaceC0757 f2618;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C0761 f2619;

    /* JADX INFO: renamed from: androidx.lifecycle.ﹳ$ʻ, reason: contains not printable characters */
    public static class C0756 extends C0759 {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private static C0756 f2620;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private Application f2621;

        public C0756(Application application) {
            this.f2621 = application;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public static C0756 m2468(Application application) {
            if (f2620 == null) {
                f2620 = new C0756(application);
            }
            return f2620;
        }

        @Override // androidx.lifecycle.C0755.C0759, androidx.lifecycle.C0755.InterfaceC0757
        /* JADX INFO: renamed from: ʻ */
        public <T extends AbstractC0754> T mo2224(Class<T> cls) {
            if (!C0723.class.isAssignableFrom(cls)) {
                return (T) super.mo2224(cls);
            }
            try {
                return cls.getConstructor(Application.class).newInstance(this.f2621);
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("Cannot create an instance of " + cls, e3);
            } catch (InvocationTargetException e4) {
                throw new RuntimeException("Cannot create an instance of " + cls, e4);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.ﹳ$ʼ, reason: contains not printable characters */
    public interface InterfaceC0757 {
        /* JADX INFO: renamed from: ʻ */
        <T extends AbstractC0754> T mo2224(Class<T> cls);
    }

    /* JADX INFO: renamed from: androidx.lifecycle.ﹳ$ʽ, reason: contains not printable characters */
    static abstract class AbstractC0758 extends C0760 implements InterfaceC0757 {
        AbstractC0758() {
        }

        /* JADX INFO: renamed from: ʻ */
        public <T extends AbstractC0754> T mo2224(Class<T> cls) {
            throw new UnsupportedOperationException("create(String, Class<?>) must be called on implementaions of KeyedFactory");
        }

        /* JADX INFO: renamed from: ʽ */
        public abstract <T extends AbstractC0754> T mo2461(String str, Class<T> cls);
    }

    /* JADX INFO: renamed from: androidx.lifecycle.ﹳ$ʾ, reason: contains not printable characters */
    public static class C0759 implements InterfaceC0757 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private static C0759 f2622;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        static C0759 m2469() {
            if (f2622 == null) {
                f2622 = new C0759();
            }
            return f2622;
        }

        @Override // androidx.lifecycle.C0755.InterfaceC0757
        /* JADX INFO: renamed from: ʻ */
        public <T extends AbstractC0754> T mo2224(Class<T> cls) {
            try {
                return cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.ﹳ$ʿ, reason: contains not printable characters */
    static class C0760 {
        C0760() {
        }

        /* JADX INFO: renamed from: ʼ */
        void mo2460(AbstractC0754 abstractC0754) {
        }
    }

    public C0755(C0761 c0761, InterfaceC0757 interfaceC0757) {
        this.f2618 = interfaceC0757;
        this.f2619 = c0761;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public <T extends AbstractC0754> T m2466(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return (T) m2467("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public <T extends AbstractC0754> T m2467(String str, Class<T> cls) {
        T t = (T) this.f2619.m2471(str);
        if (cls.isInstance(t)) {
            Object obj = this.f2618;
            if (obj instanceof C0760) {
                ((C0760) obj).mo2460(t);
            }
            return t;
        }
        InterfaceC0757 interfaceC0757 = this.f2618;
        T t2 = interfaceC0757 instanceof AbstractC0758 ? (T) ((AbstractC0758) interfaceC0757).mo2461(str, cls) : (T) interfaceC0757.mo2224(cls);
        this.f2619.m2473(str, t2);
        return t2;
    }
}
