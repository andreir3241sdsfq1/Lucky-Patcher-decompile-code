package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0371 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    String f1312;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private EnumC0373 f1313;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f1314;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private float f1315;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private String f1316;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    boolean f1317;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f1318;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ʻ$ʻ, reason: contains not printable characters */
    static /* synthetic */ class C0372 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final /* synthetic */ int[] f1319;

        static {
            int[] iArr = new int[EnumC0373.values().length];
            f1319 = iArr;
            try {
                iArr[EnumC0373.COLOR_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1319[EnumC0373.COLOR_DRAWABLE_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1319[EnumC0373.INT_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1319[EnumC0373.FLOAT_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1319[EnumC0373.STRING_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1319[EnumC0373.BOOLEAN_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1319[EnumC0373.DIMENSION_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ʻ$ʼ, reason: contains not printable characters */
    public enum EnumC0373 {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE
    }

    public C0371(String str, EnumC0373 enumC0373, Object obj) {
        this.f1312 = str;
        this.f1313 = enumC0373;
        m1212(obj);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static HashMap<String, C0371> m1209(HashMap<String, C0371> map, View view) {
        HashMap<String, C0371> map2 = new HashMap<>();
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            C0371 c0371 = map.get(str);
            try {
                if (str.equals("BackgroundColor")) {
                    map2.put(str, new C0371(c0371, Integer.valueOf(((ColorDrawable) view.getBackground()).getColor())));
                } else {
                    map2.put(str, new C0371(c0371, cls.getMethod("getMap" + str, null).invoke(view, null)));
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static void m1210(Context context, XmlPullParser xmlPullParser, HashMap<String, C0371> map) {
        EnumC0373 enumC0373;
        Object string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0402.f1614);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string2 = null;
        Object objValueOf = null;
        EnumC0373 enumC03732 = null;
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == C0402.f1615) {
                string2 = typedArrayObtainStyledAttributes.getString(index);
                if (string2 != null && string2.length() > 0) {
                    string2 = Character.toUpperCase(string2.charAt(0)) + string2.substring(1);
                }
            } else if (index == C0402.f1616) {
                objValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                enumC03732 = EnumC0373.BOOLEAN_TYPE;
            } else {
                if (index == C0402.f1618) {
                    enumC0373 = EnumC0373.COLOR_TYPE;
                    string = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == C0402.f1617) {
                    enumC0373 = EnumC0373.COLOR_DRAWABLE_TYPE;
                    string = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == C0402.f1622) {
                    enumC0373 = EnumC0373.DIMENSION_TYPE;
                    string = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == C0402.f1619) {
                    enumC0373 = EnumC0373.DIMENSION_TYPE;
                    string = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == C0402.f1620) {
                    enumC0373 = EnumC0373.FLOAT_TYPE;
                    string = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == C0402.f1621) {
                    enumC0373 = EnumC0373.INT_TYPE;
                    string = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                } else if (index == C0402.f1623) {
                    enumC0373 = EnumC0373.STRING_TYPE;
                    string = typedArrayObtainStyledAttributes.getString(index);
                }
                Object obj = string;
                enumC03732 = enumC0373;
                objValueOf = obj;
            }
        }
        if (string2 != null && objValueOf != null) {
            map.put(string2, new C0371(string2, enumC03732, objValueOf));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static void m1211(View view, HashMap<String, C0371> map) {
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            C0371 c0371 = map.get(str);
            String str2 = "set" + str;
            try {
                switch (C0372.f1319[c0371.f1313.ordinal()]) {
                    case 1:
                        cls.getMethod(str2, Integer.TYPE).invoke(view, Integer.valueOf(c0371.f1318));
                        break;
                    case 2:
                        Method method = cls.getMethod(str2, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(c0371.f1318);
                        method.invoke(view, colorDrawable);
                        break;
                    case 3:
                        cls.getMethod(str2, Integer.TYPE).invoke(view, Integer.valueOf(c0371.f1314));
                        break;
                    case 4:
                        cls.getMethod(str2, Float.TYPE).invoke(view, Float.valueOf(c0371.f1315));
                        break;
                    case 5:
                        cls.getMethod(str2, CharSequence.class).invoke(view, c0371.f1316);
                        break;
                    case 6:
                        cls.getMethod(str2, Boolean.TYPE).invoke(view, Boolean.valueOf(c0371.f1317));
                        break;
                    case 7:
                        cls.getMethod(str2, Float.TYPE).invoke(view, Float.valueOf(c0371.f1315));
                        break;
                }
            } catch (IllegalAccessException e) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                Log.e("TransitionLayout", e2.getMessage());
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                StringBuilder sb = new StringBuilder();
                sb.append(cls.getName());
                sb.append(" must have a method ");
                sb.append(str2);
                Log.e("TransitionLayout", sb.toString());
            } catch (InvocationTargetException e3) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m1212(Object obj) {
        switch (C0372.f1319[this.f1313.ordinal()]) {
            case 1:
            case 2:
                this.f1318 = ((Integer) obj).intValue();
                break;
            case 3:
                this.f1314 = ((Integer) obj).intValue();
                break;
            case 4:
                this.f1315 = ((Float) obj).floatValue();
                break;
            case 5:
                this.f1316 = (String) obj;
                break;
            case 6:
                this.f1317 = ((Boolean) obj).booleanValue();
                break;
            case 7:
                this.f1315 = ((Float) obj).floatValue();
                break;
        }
    }

    public C0371(C0371 c0371, Object obj) {
        this.f1312 = c0371.f1312;
        this.f1313 = c0371.f1313;
        m1212(obj);
    }
}
