package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.InflateException;
import android.view.View;
import androidx.appcompat.widget.C0194;
import androidx.appcompat.widget.C0221;
import androidx.appcompat.widget.C0266;
import androidx.appcompat.widget.C0295;
import androidx.appcompat.widget.C0324;
import androidx.appcompat.widget.C0328;
import androidx.appcompat.widget.C0330;
import androidx.appcompat.widget.C0332;
import androidx.appcompat.widget.C0339;
import androidx.appcompat.widget.C0343;
import androidx.appcompat.widget.C0349;
import androidx.appcompat.widget.C0351;
import androidx.appcompat.widget.C0357;
import androidx.appcompat.widget.C0359;
import androidx.appcompat.widget.C0366;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.jf.dexlib2.analysis.RegisterType;
import p028.C2377;
import p052.C2794;
import p105.C4051;
import p115.C4142;

/* JADX INFO: renamed from: androidx.appcompat.app.ⁱ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0110 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final Class<?>[] f376 = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final int[] f377 = {R.attr.onClick};

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static final String[] f378 = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static final C4142<String, Constructor<? extends View>> f379 = new C4142<>();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Object[] f380 = new Object[2];

    /* JADX INFO: renamed from: androidx.appcompat.app.ⁱ$ʻ, reason: contains not printable characters */
    private static class ViewOnClickListenerC0111 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final View f381;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final String f382;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private Method f383;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private Context f384;

        public ViewOnClickListenerC0111(View view, String str) {
            this.f381 = view;
            this.f382 = str;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private void m338(Context context) {
            String str;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f382, View.class)) != null) {
                        this.f383 = method;
                        this.f384 = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            int id = this.f381.getId();
            if (id == -1) {
                str = "";
            } else {
                str = " with id '" + this.f381.getContext().getResources().getResourceEntryName(id) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.f382 + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.f381.getClass() + str);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f383 == null) {
                m338(this.f381.getContext());
            }
            try {
                this.f383.invoke(this.f384, view);
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
            } catch (InvocationTargetException e2) {
                throw new IllegalStateException("Could not execute method for android:onClick", e2);
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m317(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if (context instanceof ContextWrapper) {
            if (Build.VERSION.SDK_INT < 15 || C2377.m6357(view)) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f377);
                String string = typedArrayObtainStyledAttributes.getString(0);
                if (string != null) {
                    view.setOnClickListener(new ViewOnClickListenerC0111(view, string));
                }
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private View m318(Context context, String str, String str2) throws InflateException, ClassNotFoundException {
        String str3;
        C4142<String, Constructor<? extends View>> c4142 = f379;
        Constructor<? extends View> constructor = c4142.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f376);
            c4142.put(str, constructor);
        }
        constructor.setAccessible(true);
        return constructor.newInstance(this.f380);
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private View m319(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.f380;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return m318(context, str, null);
            }
            int i = 0;
            while (true) {
                String[] strArr = f378;
                if (i >= strArr.length) {
                    return null;
                }
                View viewM318 = m318(context, str, strArr[i]);
                if (viewM318 != null) {
                    return viewM318;
                }
                i++;
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.f380;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private static Context m320(Context context, AttributeSet attributeSet, boolean z, boolean z2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2794.f8097, 0, 0);
        int resourceId = z ? typedArrayObtainStyledAttributes.getResourceId(C2794.f8098, 0) : 0;
        if (z2 && resourceId == 0 && (resourceId = typedArrayObtainStyledAttributes.getResourceId(C2794.f8099, 0)) != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != 0 ? ((context instanceof C4051) && ((C4051) context).m8887() == resourceId) ? context : new C4051(context, resourceId) : context;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private void m321(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected C0324 mo322(Context context, AttributeSet attributeSet) {
        return new C0324(context, attributeSet);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected C0328 mo323(Context context, AttributeSet attributeSet) {
        return new C0328(context, attributeSet);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected C0330 mo324(Context context, AttributeSet attributeSet) {
        return new C0330(context, attributeSet);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected C0332 m325(Context context, AttributeSet attributeSet) {
        return new C0332(context, attributeSet);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    protected C0339 m326(Context context, AttributeSet attributeSet) {
        return new C0339(context, attributeSet);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    protected C0343 m327(Context context, AttributeSet attributeSet) {
        return new C0343(context, attributeSet);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    protected C0349 m328(Context context, AttributeSet attributeSet) {
        return new C0349(context, attributeSet);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    protected C0351 m329(Context context, AttributeSet attributeSet) {
        return new C0351(context, attributeSet);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    protected C0357 mo330(Context context, AttributeSet attributeSet) {
        return new C0357(context, attributeSet);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    protected C0359 m331(Context context, AttributeSet attributeSet) {
        return new C0359(context, attributeSet);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    protected C0366 m332(Context context, AttributeSet attributeSet) {
        return new C0366(context, attributeSet);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    protected C0266 m333(Context context, AttributeSet attributeSet) {
        return new C0266(context, attributeSet);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    protected C0194 mo334(Context context, AttributeSet attributeSet) {
        return new C0194(context, attributeSet);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    protected C0221 m335(Context context, AttributeSet attributeSet) {
        return new C0221(context, attributeSet);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    protected View m336(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    final View m337(View view, String str, Context context, AttributeSet attributeSet, boolean z, boolean z2, boolean z3, boolean z4) {
        View viewM331;
        Context context2 = (!z || view == null) ? context : view.getContext();
        if (z2 || z3) {
            context2 = m320(context2, attributeSet, z2, z3);
        }
        if (z4) {
            context2 = C0295.m1012(context2);
        }
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1946472170:
                if (str.equals("RatingBar")) {
                    b = 0;
                }
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    b = 1;
                }
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    b = 2;
                }
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    b = 3;
                }
                break;
            case -937446323:
                if (str.equals("ImageButton")) {
                    b = 4;
                }
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    b = 5;
                }
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    b = 6;
                }
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    b = 7;
                }
                break;
            case 799298502:
                if (str.equals("ToggleButton")) {
                    b = 8;
                }
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    b = 9;
                }
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    b = 10;
                }
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    b = RegisterType.FLOAT;
                }
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    b = 12;
                }
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    b = RegisterType.LONG_HI;
                }
                break;
        }
        switch (b) {
            case 0:
                viewM331 = m331(context2, attributeSet);
                m321(viewM331, str);
                break;
            case 1:
                viewM331 = m325(context2, attributeSet);
                m321(viewM331, str);
                break;
            case 2:
                viewM331 = m329(context2, attributeSet);
                m321(viewM331, str);
                break;
            case 3:
                viewM331 = mo334(context2, attributeSet);
                m321(viewM331, str);
                break;
            case 4:
                viewM331 = m327(context2, attributeSet);
                m321(viewM331, str);
                break;
            case 5:
                viewM331 = m332(context2, attributeSet);
                m321(viewM331, str);
                break;
            case 6:
                viewM331 = m333(context2, attributeSet);
                m321(viewM331, str);
                break;
            case 7:
                viewM331 = mo330(context2, attributeSet);
                m321(viewM331, str);
                break;
            case 8:
                viewM331 = m335(context2, attributeSet);
                m321(viewM331, str);
                break;
            case 9:
                viewM331 = m328(context2, attributeSet);
                m321(viewM331, str);
                break;
            case 10:
                viewM331 = mo322(context2, attributeSet);
                m321(viewM331, str);
                break;
            case 11:
                viewM331 = mo324(context2, attributeSet);
                m321(viewM331, str);
                break;
            case 12:
                viewM331 = m326(context2, attributeSet);
                m321(viewM331, str);
                break;
            case 13:
                viewM331 = mo323(context2, attributeSet);
                m321(viewM331, str);
                break;
            default:
                viewM331 = m336(context2, str, attributeSet);
                break;
        }
        if (viewM331 == null && context != context2) {
            viewM331 = m319(context2, str, attributeSet);
        }
        if (viewM331 != null) {
            m317(viewM331, attributeSet);
        }
        return viewM331;
    }
}
