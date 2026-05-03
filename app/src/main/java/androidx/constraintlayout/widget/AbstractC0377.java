package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;
import p123.C4179;
import p123.InterfaceC4185;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0377 extends View {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected int[] f1328;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected int f1329;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected Context f1330;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected InterfaceC4185 f1331;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    protected boolean f1332;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    protected String f1333;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private View[] f1334;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private HashMap<Integer, String> f1335;

    public AbstractC0377(Context context) {
        super(context);
        this.f1328 = new int[32];
        this.f1332 = false;
        this.f1334 = null;
        this.f1335 = new HashMap<>();
        this.f1330 = context;
        mo1184(null);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m1216(String str) {
        if (str == null || str.length() == 0 || this.f1330 == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iM1219 = m1219(strTrim);
        if (iM1219 != 0) {
            this.f1335.put(Integer.valueOf(iM1219), strTrim);
            m1217(iM1219);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m1217(int i) {
        if (i == getId()) {
            return;
        }
        int i2 = this.f1329 + 1;
        int[] iArr = this.f1328;
        if (i2 > iArr.length) {
            this.f1328 = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f1328;
        int i3 = this.f1329;
        iArr2[i3] = i;
        this.f1329 = i3 + 1;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int m1218(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f1330.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int m1219(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iM1218 = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object objM1196 = constraintLayout.m1196(0, str);
            if (objM1196 instanceof Integer) {
                iM1218 = ((Integer) objM1196).intValue();
            }
        }
        if (iM1218 == 0 && constraintLayout != null) {
            iM1218 = m1218(constraintLayout, str);
        }
        if (iM1218 == 0) {
            try {
                iM1218 = C0401.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iM1218 == 0 ? this.f1330.getResources().getIdentifier(str, "id", this.f1330.getPackageName()) : iM1218;
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f1328, this.f1329);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f1333;
        if (str != null) {
            setIds(str);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f1332) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void setIds(String str) {
        this.f1333 = str;
        if (str == null) {
            return;
        }
        int i = 0;
        this.f1329 = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                m1216(str.substring(i));
                return;
            } else {
                m1216(str.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f1333 = null;
        this.f1329 = 0;
        for (int i : iArr) {
            m1217(i);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected void m1220() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m1221((ConstraintLayout) parent);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected void m1221(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = Build.VERSION.SDK_INT >= 21 ? getElevation() : 0.0f;
        for (int i = 0; i < this.f1329; i++) {
            View viewM1197 = constraintLayout.m1197(this.f1328[i]);
            if (viewM1197 != null) {
                viewM1197.setVisibility(visibility);
                if (elevation > 0.0f && Build.VERSION.SDK_INT >= 21) {
                    viewM1197.setTranslationZ(viewM1197.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˈ */
    protected void mo1184(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0402.f1529);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == C0402.f1541) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f1333 = string;
                    setIds(string);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m1222(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m1223(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m1224(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m1225(ConstraintLayout constraintLayout) {
        String str;
        int iM1218;
        if (isInEditMode()) {
            setIds(this.f1333);
        }
        InterfaceC4185 interfaceC4185 = this.f1331;
        if (interfaceC4185 == null) {
            return;
        }
        interfaceC4185.mo9429();
        for (int i = 0; i < this.f1329; i++) {
            int i2 = this.f1328[i];
            View viewM1197 = constraintLayout.m1197(i2);
            if (viewM1197 == null && (iM1218 = m1218(constraintLayout, (str = this.f1335.get(Integer.valueOf(i2))))) != 0) {
                this.f1328[i] = iM1218;
                this.f1335.put(Integer.valueOf(iM1218), str);
                viewM1197 = constraintLayout.m1197(iM1218);
            }
            if (viewM1197 != null) {
                this.f1331.mo9430(constraintLayout.m1198(viewM1197));
            }
        }
        this.f1331.mo9431(constraintLayout.f1214);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m1226() {
        if (this.f1331 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.C0368) {
            ((ConstraintLayout.C0368) layoutParams).f1253 = (C4179) this.f1331;
        }
    }

    public AbstractC0377(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1328 = new int[32];
        this.f1332 = false;
        this.f1334 = null;
        this.f1335 = new HashMap<>();
        this.f1330 = context;
        mo1184(attributeSet);
    }

    /* JADX INFO: renamed from: ˉ */
    public void mo1185(C4179 c4179, boolean z) {
    }
}
