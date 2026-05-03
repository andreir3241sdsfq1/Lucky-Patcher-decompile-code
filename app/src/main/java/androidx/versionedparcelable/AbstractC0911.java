package androidx.versionedparcelable;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p115.C4129;
import p134.InterfaceC4393;

/* JADX INFO: renamed from: androidx.versionedparcelable.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0911 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected final C4129<String, Method> f3222;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected final C4129<String, Method> f3223;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final C4129<String, Class> f3224;

    public AbstractC0911(C4129<String, Method> c4129, C4129<String, Method> c41292, C4129<String, Class> c41293) {
        this.f3222 = c4129;
        this.f3223 = c41292;
        this.f3224 = c41293;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private Class m3488(Class<? extends InterfaceC4393> cls) throws ClassNotFoundException {
        Class cls2 = this.f3224.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f3224.put(cls.getName(), cls3);
        return cls3;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private Method m3489(String str) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method method = this.f3222.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, AbstractC0911.class.getClassLoader()).getDeclaredMethod("read", AbstractC0911.class);
        this.f3222.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private Method m3490(Class cls) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method method = this.f3223.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class clsM3488 = m3488(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsM3488.getDeclaredMethod("write", cls, AbstractC0911.class);
        this.f3223.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private void m3491(InterfaceC4393 interfaceC4393) {
        try {
            mo3500(m3488(interfaceC4393.getClass()).getName());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(interfaceC4393.getClass().getSimpleName() + " does not have a Parcelizer", e);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected abstract void mo3492();

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    protected abstract void mo3493(CharSequence charSequence);

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected abstract AbstractC0911 mo3494();

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    protected abstract void mo3495(int i);

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public void m3496(CharSequence charSequence, int i) {
        mo3524(i);
        mo3493(charSequence);
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    protected abstract void mo3497(Parcelable parcelable);

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public void m3498(int i, int i2) {
        mo3524(i2);
        mo3495(i);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public boolean m3499() {
        return false;
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    protected abstract void mo3500(String str);

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    protected abstract boolean mo3501();

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    protected <T extends InterfaceC4393> void m3502(T t, AbstractC0911 abstractC0911) {
        try {
            m3490(t.getClass()).invoke(null, t, abstractC0911);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (!(e4.getCause() instanceof RuntimeException)) {
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
            }
            throw ((RuntimeException) e4.getCause());
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public boolean m3503(boolean z, int i) {
        return !mo3511(i) ? z : mo3501();
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public void m3504(String str, int i) {
        mo3524(i);
        mo3500(str);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    protected abstract byte[] mo3505();

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    public void m3506(InterfaceC4393 interfaceC4393, int i) {
        mo3524(i);
        m3508(interfaceC4393);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public byte[] m3507(byte[] bArr, int i) {
        return !mo3511(i) ? bArr : mo3505();
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    protected void m3508(InterfaceC4393 interfaceC4393) {
        if (interfaceC4393 == null) {
            mo3500(null);
            return;
        }
        m3491(interfaceC4393);
        AbstractC0911 abstractC0911Mo3494 = mo3494();
        m3502(interfaceC4393, abstractC0911Mo3494);
        abstractC0911Mo3494.mo3492();
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    protected abstract CharSequence mo3509();

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public CharSequence m3510(CharSequence charSequence, int i) {
        return !mo3511(i) ? charSequence : mo3509();
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    protected abstract boolean mo3511(int i);

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    protected <T extends InterfaceC4393> T m3512(String str, AbstractC0911 abstractC0911) {
        try {
            return (T) m3489(str).invoke(null, abstractC0911);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    protected abstract int mo3513();

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public void m3514(Parcelable parcelable, int i) {
        mo3524(i);
        mo3497(parcelable);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public int m3515(int i, int i2) {
        return !mo3511(i2) ? i : mo3513();
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    protected abstract <T extends Parcelable> T mo3516();

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    protected abstract void mo3517(byte[] bArr);

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public <T extends Parcelable> T m3518(T t, int i) {
        return !mo3511(i) ? t : (T) mo3516();
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public void m3519(byte[] bArr, int i) {
        mo3524(i);
        mo3517(bArr);
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    protected abstract String mo3520();

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public String m3521(String str, int i) {
        return !mo3511(i) ? str : mo3520();
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    protected <T extends InterfaceC4393> T m3522() {
        String strMo3520 = mo3520();
        if (strMo3520 == null) {
            return null;
        }
        return (T) m3512(strMo3520, mo3494());
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public <T extends InterfaceC4393> T m3523(T t, int i) {
        return !mo3511(i) ? t : (T) m3522();
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    protected abstract void mo3524(int i);

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public void m3525(boolean z, boolean z2) {
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    protected abstract void mo3526(boolean z);

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public void m3527(boolean z, int i) {
        mo3524(i);
        mo3526(z);
    }
}
