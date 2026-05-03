package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import net.lingala.zip4j.util.InternalZipConstants;
import p123.C4179;
import p123.C4182;
import p123.C4183;
import p125.C4200;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    SparseArray<View> f1212;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private ArrayList<AbstractC0377> f1213;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected C4182 f1214;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f1215;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int f1216;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f1217;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f1218;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    protected boolean f1219;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f1220;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private C0391 f1221;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    protected C0382 f1222;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private int f1223;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private HashMap<String, Integer> f1224;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private int f1225;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private int f1226;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    int f1227;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    int f1228;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    int f1229;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    int f1230;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private SparseArray<C4179> f1231;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    C0370 f1232;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private int f1233;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private int f1234;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$ʻ, reason: contains not printable characters */
    static /* synthetic */ class C0367 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final /* synthetic */ int[] f1235;

        static {
            int[] iArr = new int[C4179.EnumC4181.values().length];
            f1235 = iArr;
            try {
                iArr[C4179.EnumC4181.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1235[C4179.EnumC4181.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1235[C4179.EnumC4181.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1235[C4179.EnumC4181.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$ʽ, reason: contains not printable characters */
    class C0370 implements C4200.InterfaceC4202 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        ConstraintLayout f1304;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f1305;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f1306;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f1307;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        int f1308;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        int f1309;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        int f1310;

        public C0370(ConstraintLayout constraintLayout) {
            this.f1304 = constraintLayout;
        }

        @Override // p125.C4200.InterfaceC4202
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public final void mo1206() {
            int childCount = this.f1304.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.f1304.getChildAt(i);
                if (childAt instanceof C0400) {
                    ((C0400) childAt).m1275(this.f1304);
                }
            }
            int size = this.f1304.f1213.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    ((AbstractC0377) this.f1304.f1213.get(i2)).m1223(this.f1304);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:101:0x0166  */
        /* JADX WARN: Removed duplicated region for block: B:104:0x0171 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:112:0x0186  */
        /* JADX WARN: Removed duplicated region for block: B:117:0x0198  */
        /* JADX WARN: Removed duplicated region for block: B:120:0x01a9  */
        /* JADX WARN: Removed duplicated region for block: B:121:0x01b4  */
        /* JADX WARN: Removed duplicated region for block: B:123:0x01c0  */
        /* JADX WARN: Removed duplicated region for block: B:124:0x01ca  */
        /* JADX WARN: Removed duplicated region for block: B:127:0x01d7  */
        /* JADX WARN: Removed duplicated region for block: B:128:0x01dc  */
        /* JADX WARN: Removed duplicated region for block: B:131:0x01e1  */
        /* JADX WARN: Removed duplicated region for block: B:134:0x01e9  */
        /* JADX WARN: Removed duplicated region for block: B:135:0x01ee  */
        /* JADX WARN: Removed duplicated region for block: B:138:0x01f3  */
        /* JADX WARN: Removed duplicated region for block: B:143:0x0206  */
        /* JADX WARN: Removed duplicated region for block: B:151:0x021b  */
        /* JADX WARN: Removed duplicated region for block: B:153:0x021f  */
        /* JADX WARN: Removed duplicated region for block: B:155:0x0225  */
        /* JADX WARN: Removed duplicated region for block: B:158:0x023b  */
        /* JADX WARN: Removed duplicated region for block: B:159:0x023d  */
        /* JADX WARN: Removed duplicated region for block: B:162:0x0242  */
        /* JADX WARN: Removed duplicated region for block: B:166:0x0249  */
        /* JADX WARN: Removed duplicated region for block: B:169:0x0250  */
        /* JADX WARN: Removed duplicated region for block: B:170:0x0252  */
        /* JADX WARN: Removed duplicated region for block: B:172:0x0255  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00bb  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0123  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0132  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0134  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0137  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x0139  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x013e  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x0145  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0148  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x014f  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x0153  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x015b  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x015e  */
        @Override // p125.C4200.InterfaceC4202
        @android.annotation.SuppressLint({"WrongCall"})
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void mo1207(p123.C4179 r20, p125.C4200.C4201 r21) {
            /*
                Method dump skipped, instruction units count: 618
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.C0370.mo1207(ٴ.ʿ, ᐧ.ʼ$ʻ):void");
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void m1208(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f1305 = i3;
            this.f1306 = i4;
            this.f1307 = i5;
            this.f1308 = i6;
            this.f1309 = i;
            this.f1310 = i2;
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1212 = new SparseArray<>();
        this.f1213 = new ArrayList<>(4);
        this.f1214 = new C4182();
        this.f1215 = 0;
        this.f1216 = 0;
        this.f1217 = Integer.MAX_VALUE;
        this.f1218 = Integer.MAX_VALUE;
        this.f1219 = true;
        this.f1220 = 263;
        this.f1221 = null;
        this.f1222 = null;
        this.f1223 = -1;
        this.f1224 = new HashMap<>();
        this.f1225 = -1;
        this.f1226 = -1;
        this.f1227 = -1;
        this.f1228 = -1;
        this.f1229 = 0;
        this.f1230 = 0;
        this.f1231 = new SparseArray<>();
        this.f1232 = new C0370(this);
        this.f1233 = 0;
        this.f1234 = 0;
        m1189(attributeSet, 0, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Build.VERSION.SDK_INT >= 17 ? Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart()) : 0;
        return iMax2 > 0 ? iMax2 : iMax;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final C4179 m1188(int i) {
        if (i == 0) {
            return this.f1214;
        }
        View viewFindViewById = this.f1212.get(i);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.f1214;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((C0368) viewFindViewById.getLayoutParams()).f1253;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private void m1189(AttributeSet attributeSet, int i, int i2) {
        this.f1214.m9323(this);
        this.f1214.m9416(this.f1232);
        this.f1212.put(getId(), this);
        this.f1221 = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0402.f1529, i, i2);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == C0402.f1534) {
                    this.f1215 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1215);
                } else if (index == C0402.f1535) {
                    this.f1216 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1216);
                } else if (index == C0402.f1532) {
                    this.f1217 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1217);
                } else if (index == C0402.f1533) {
                    this.f1218 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1218);
                } else if (index == C0402.f1597) {
                    this.f1220 = typedArrayObtainStyledAttributes.getInt(index, this.f1220);
                } else if (index == C0402.f1542) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            m1200(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f1222 = null;
                        }
                    }
                } else if (index == C0402.f1540) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        C0391 c0391 = new C0391();
                        this.f1221 = c0391;
                        c0391.m1255(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f1221 = null;
                    }
                    this.f1223 = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f1214.m9417(this.f1220);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m1190() {
        this.f1219 = true;
        this.f1225 = -1;
        this.f1226 = -1;
        this.f1227 = -1;
        this.f1228 = -1;
        this.f1229 = 0;
        this.f1230 = 0;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private void m1191() {
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            C4179 c4179M1198 = m1198(getChildAt(i));
            if (c4179M1198 != null) {
                c4179M1198.mo9380();
            }
        }
        if (zIsInEditMode) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    m1203(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    m1188(childAt.getId()).m9324(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f1223 != -1) {
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt2 = getChildAt(i3);
                if (childAt2.getId() == this.f1223 && (childAt2 instanceof C0397)) {
                    this.f1221 = ((C0397) childAt2).getConstraintSet();
                }
            }
        }
        C0391 c0391 = this.f1221;
        if (c0391 != null) {
            c0391.m1249(this, true);
        }
        this.f1214.m9438();
        int size = this.f1213.size();
        if (size > 0) {
            for (int i4 = 0; i4 < size; i4++) {
                this.f1213.get(i4).m1225(this);
            }
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt3 = getChildAt(i5);
            if (childAt3 instanceof C0400) {
                ((C0400) childAt3).m1276(this);
            }
        }
        this.f1231.clear();
        this.f1231.put(0, this.f1214);
        this.f1231.put(getId(), this.f1214);
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt4 = getChildAt(i6);
            this.f1231.put(childAt4.getId(), m1198(childAt4));
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt5 = getChildAt(i7);
            C4179 c4179M11982 = m1198(childAt5);
            if (c4179M11982 != null) {
                C0368 c0368 = (C0368) childAt5.getLayoutParams();
                this.f1214.m9436(c4179M11982);
                m1193(zIsInEditMode, childAt5, c4179M11982, c0368, this.f1231);
            }
        }
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private boolean m1192() {
        int childCount = getChildCount();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            if (getChildAt(i).isLayoutRequested()) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            m1191();
        }
        return z;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0368;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<AbstractC0377> arrayList = this.f1213;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                this.f1213.get(i).m1224(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i6;
                        float f2 = i7;
                        float f3 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i7 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void forceLayout() {
        m1190();
        super.forceLayout();
    }

    public int getMaxHeight() {
        return this.f1218;
    }

    public int getMaxWidth() {
        return this.f1217;
    }

    public int getMinHeight() {
        return this.f1216;
    }

    public int getMinWidth() {
        return this.f1215;
    }

    public int getOptimizationLevel() {
        return this.f1214.m9408();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            C0368 c0368 = (C0368) childAt.getLayoutParams();
            C4179 c4179 = c0368.f1253;
            if ((childAt.getVisibility() != 8 || c0368.f1239 || c0368.f1240 || c0368.f1242 || zIsInEditMode) && !c0368.f1241) {
                int iM9370 = c4179.m9370();
                int iM9374 = c4179.m9374();
                int iM9372 = c4179.m9372() + iM9370;
                int iM9386 = c4179.m9386() + iM9374;
                childAt.layout(iM9370, iM9374, iM9372, iM9386);
                if ((childAt instanceof C0400) && (content = ((C0400) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iM9370, iM9374, iM9372, iM9386);
                }
            }
        }
        int size = this.f1213.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                this.f1213.get(i6).m1222(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        this.f1233 = i;
        this.f1234 = i2;
        this.f1214.m9418(m1199());
        if (this.f1219) {
            this.f1219 = false;
            if (m1192()) {
                this.f1214.m9420();
            }
        }
        m1202(this.f1214, this.f1220, i, i2);
        m1201(i, i2, this.f1214.m9372(), this.f1214.m9386(), this.f1214.m9413(), this.f1214.m9411());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        C4179 c4179M1198 = m1198(view);
        if ((view instanceof Guideline) && !(c4179M1198 instanceof C4183)) {
            C0368 c0368 = (C0368) view.getLayoutParams();
            C4183 c4183 = new C4183();
            c0368.f1253 = c4183;
            c0368.f1239 = true;
            c4183.m9428(c0368.f1290);
        }
        if (view instanceof AbstractC0377) {
            AbstractC0377 abstractC0377 = (AbstractC0377) view;
            abstractC0377.m1226();
            ((C0368) view.getLayoutParams()).f1240 = true;
            if (!this.f1213.contains(abstractC0377)) {
                this.f1213.add(abstractC0377);
            }
        }
        this.f1212.put(view.getId(), view);
        this.f1219 = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f1212.remove(view.getId());
        this.f1214.m9437(m1198(view));
        this.f1213.remove(view);
        this.f1219 = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        m1190();
        super.requestLayout();
    }

    public void setConstraintSet(C0391 c0391) {
        this.f1221 = c0391;
    }

    @Override // android.view.View
    public void setId(int i) {
        this.f1212.remove(getId());
        super.setId(i);
        this.f1212.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.f1218) {
            return;
        }
        this.f1218 = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.f1217) {
            return;
        }
        this.f1217 = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.f1216) {
            return;
        }
        this.f1216 = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.f1215) {
            return;
        }
        this.f1215 = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(AbstractC0399 abstractC0399) {
        C0382 c0382 = this.f1222;
        if (c0382 != null) {
            c0382.m1233(abstractC0399);
        }
    }

    public void setOptimizationLevel(int i) {
        this.f1220 = i;
        this.f1214.m9417(i);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ce  */
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void m1193(boolean r20, android.view.View r21, p123.C4179 r22, androidx.constraintlayout.widget.ConstraintLayout.C0368 r23, android.util.SparseArray<p123.C4179> r24) {
        /*
            Method dump skipped, instruction units count: 719
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.m1193(boolean, android.view.View, ٴ.ʿ, androidx.constraintlayout.widget.ConstraintLayout$ʼ, android.util.SparseArray):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0368 generateDefaultLayoutParams() {
        return new C0368(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0368 generateLayoutParams(AttributeSet attributeSet) {
        return new C0368(getContext(), attributeSet);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public Object m1196(int i, Object obj) {
        if (i != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.f1224;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.f1224.get(str);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public View m1197(int i) {
        return this.f1212.get(i);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final C4179 m1198(View view) {
        if (view == this) {
            return this.f1214;
        }
        if (view == null) {
            return null;
        }
        return ((C0368) view.getLayoutParams()).f1253;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    protected boolean m1199() {
        return Build.VERSION.SDK_INT >= 17 && (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    protected void m1200(int i) {
        this.f1222 = new C0382(getContext(), this, i);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    protected void m1201(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        C0370 c0370 = this.f1232;
        int i5 = c0370.f1308;
        int iResolveSizeAndState = View.resolveSizeAndState(i3 + c0370.f1307, i, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i4 + i5, i2, 0) & 16777215;
        int iMin = Math.min(this.f1217, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f1218, iResolveSizeAndState2);
        if (z) {
            iMin |= 16777216;
        }
        if (z2) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.f1225 = iMin;
        this.f1226 = iMin2;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    protected void m1202(C4182 c4182, int i, int i2, int i3) {
        int iMax;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int iMax2 = Math.max(0, getPaddingTop());
        int iMax3 = Math.max(0, getPaddingBottom());
        int i4 = iMax2 + iMax3;
        int paddingWidth = getPaddingWidth();
        this.f1232.m1208(i2, i3, iMax2, iMax3, paddingWidth, i4);
        if (Build.VERSION.SDK_INT >= 17) {
            int iMax4 = Math.max(0, getPaddingStart());
            int iMax5 = Math.max(0, getPaddingEnd());
            if (iMax4 <= 0 && iMax5 <= 0) {
                iMax4 = Math.max(0, getPaddingLeft());
            } else if (m1199()) {
                iMax4 = iMax5;
            }
            iMax = iMax4;
        } else {
            iMax = Math.max(0, getPaddingLeft());
        }
        int i5 = size - paddingWidth;
        int i6 = size2 - i4;
        m1204(c4182, mode, i5, mode2, i6);
        c4182.m9414(i, mode, i5, mode2, i6, this.f1225, this.f1226, iMax, iMax2);
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public void m1203(int i, Object obj, Object obj2) {
        if (i == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f1224 == null) {
                this.f1224 = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf(InternalZipConstants.ZIP_FILE_SEPARATOR);
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.f1224.put(strSubstring, num);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[PHI: r2
  0x003e: PHI (r2v4 ٴ.ʿ$ʼ) = (r2v3 ٴ.ʿ$ʼ), (r2v0 ٴ.ʿ$ʼ) binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void m1204(p123.C4182 r8, int r9, int r10, int r11, int r12) {
        /*
            r7 = this;
            androidx.constraintlayout.widget.ConstraintLayout$ʽ r0 = r7.f1232
            int r1 = r0.f1308
            int r0 = r0.f1307
            ٴ.ʿ$ʼ r2 = p123.C4179.EnumC4181.FIXED
            int r3 = r7.getChildCount()
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = 0
            if (r9 == r5) goto L2e
            if (r9 == 0) goto L23
            if (r9 == r4) goto L1a
            r9 = r2
        L18:
            r10 = 0
            goto L38
        L1a:
            int r9 = r7.f1217
            int r9 = r9 - r0
            int r10 = java.lang.Math.min(r9, r10)
            r9 = r2
            goto L38
        L23:
            ٴ.ʿ$ʼ r9 = p123.C4179.EnumC4181.WRAP_CONTENT
            if (r3 != 0) goto L18
            int r10 = r7.f1215
            int r10 = java.lang.Math.max(r6, r10)
            goto L38
        L2e:
            ٴ.ʿ$ʼ r9 = p123.C4179.EnumC4181.WRAP_CONTENT
            if (r3 != 0) goto L38
            int r10 = r7.f1215
            int r10 = java.lang.Math.max(r6, r10)
        L38:
            if (r11 == r5) goto L53
            if (r11 == 0) goto L48
            if (r11 == r4) goto L40
        L3e:
            r12 = 0
            goto L5d
        L40:
            int r11 = r7.f1218
            int r11 = r11 - r1
            int r12 = java.lang.Math.min(r11, r12)
            goto L5d
        L48:
            ٴ.ʿ$ʼ r2 = p123.C4179.EnumC4181.WRAP_CONTENT
            if (r3 != 0) goto L3e
            int r11 = r7.f1216
            int r12 = java.lang.Math.max(r6, r11)
            goto L5d
        L53:
            ٴ.ʿ$ʼ r2 = p123.C4179.EnumC4181.WRAP_CONTENT
            if (r3 != 0) goto L5d
            int r11 = r7.f1216
            int r12 = java.lang.Math.max(r6, r11)
        L5d:
            int r11 = r8.m9372()
            if (r10 != r11) goto L69
            int r11 = r8.m9386()
            if (r12 == r11) goto L6c
        L69:
            r8.m9410()
        L6c:
            r8.m9353(r6)
            r8.m9354(r6)
            int r11 = r7.f1217
            int r11 = r11 - r0
            r8.m9339(r11)
            int r11 = r7.f1218
            int r11 = r11 - r1
            r8.m9338(r11)
            r8.m9341(r6)
            r8.m9340(r6)
            r8.m9332(r9)
            r8.m9352(r10)
            r8.m9348(r2)
            r8.m9328(r12)
            int r9 = r7.f1215
            int r9 = r9 - r0
            r8.m9341(r9)
            int r9 = r7.f1216
            int r9 = r9 - r1
            r8.m9340(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.m1204(ٴ.ˆ, int, int, int, int):void");
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0368(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1212 = new SparseArray<>();
        this.f1213 = new ArrayList<>(4);
        this.f1214 = new C4182();
        this.f1215 = 0;
        this.f1216 = 0;
        this.f1217 = Integer.MAX_VALUE;
        this.f1218 = Integer.MAX_VALUE;
        this.f1219 = true;
        this.f1220 = 263;
        this.f1221 = null;
        this.f1222 = null;
        this.f1223 = -1;
        this.f1224 = new HashMap<>();
        this.f1225 = -1;
        this.f1226 = -1;
        this.f1227 = -1;
        this.f1228 = -1;
        this.f1229 = 0;
        this.f1230 = 0;
        this.f1231 = new SparseArray<>();
        this.f1232 = new C0370(this);
        this.f1233 = 0;
        this.f1234 = 0;
        m1189(attributeSet, i, 0);
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$ʼ, reason: contains not printable characters */
    public static class C0368 extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public int f1236;

        /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
        float f1237;

        /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
        boolean f1238;

        /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
        boolean f1239;

        /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
        boolean f1240;

        /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
        boolean f1241;

        /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
        boolean f1242;

        /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
        int f1243;

        /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
        int f1244;

        /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
        int f1245;

        /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
        int f1246;

        /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
        int f1247;

        /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
        int f1248;

        /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
        float f1249;

        /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
        int f1250;

        /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
        int f1251;

        /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
        float f1252;

        /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
        C4179 f1253;

        /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
        public boolean f1254;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public int f1255;

        /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
        public float f1256;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public float f1257;

        /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
        int f1258;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public int f1259;

        /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
        public int f1260;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public int f1261;

        /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
        public float f1262;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public int f1263;

        /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
        public int f1264;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public int f1265;

        /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
        public int f1266;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public int f1267;

        /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
        public int f1268;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public int f1269;

        /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
        public int f1270;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public int f1271;

        /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
        public int f1272;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public int f1273;

        /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
        public float f1274;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public int f1275;

        /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
        public int f1276;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public int f1277;

        /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
        public float f1278;

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        public int f1279;

        /* JADX INFO: renamed from: יי, reason: contains not printable characters */
        public int f1280;

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        public float f1281;

        /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
        public int f1282;

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        public int f1283;

        /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
        boolean f1284;

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        public int f1285;

        /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
        public float f1286;

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        public int f1287;

        /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
        public String f1288;

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        public int f1289;

        /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
        public int f1290;

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        public int f1291;

        /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
        public int f1292;

        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        public int f1293;

        /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
        public boolean f1294;

        /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
        public int f1295;

        /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
        public boolean f1296;

        /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
        public int f1297;

        /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
        public String f1298;

        /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
        public int f1299;

        /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
        boolean f1300;

        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        public int f1301;

        /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
        public float f1302;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$ʼ$ʻ, reason: contains not printable characters */
        private static class C0369 {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            public static final SparseIntArray f1303;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f1303 = sparseIntArray;
                sparseIntArray.append(C0402.f1569, 8);
                sparseIntArray.append(C0402.f1570, 9);
                sparseIntArray.append(C0402.f1572, 10);
                sparseIntArray.append(C0402.f1574, 11);
                sparseIntArray.append(C0402.f1581, 12);
                sparseIntArray.append(C0402.f1580, 13);
                sparseIntArray.append(C0402.f1550, 14);
                sparseIntArray.append(C0402.f1549, 15);
                sparseIntArray.append(C0402.f1546, 16);
                sparseIntArray.append(C0402.f1552, 2);
                sparseIntArray.append(C0402.f1554, 3);
                sparseIntArray.append(C0402.f1553, 4);
                sparseIntArray.append(C0402.f1589, 49);
                sparseIntArray.append(C0402.f1590, 50);
                sparseIntArray.append(C0402.f1558, 5);
                sparseIntArray.append(C0402.f1559, 6);
                sparseIntArray.append(C0402.f1560, 7);
                sparseIntArray.append(C0402.f1530, 1);
                sparseIntArray.append(C0402.f1575, 17);
                sparseIntArray.append(C0402.f1576, 18);
                sparseIntArray.append(C0402.f1557, 19);
                sparseIntArray.append(C0402.f1556, 20);
                sparseIntArray.append(C0402.f1593, 21);
                sparseIntArray.append(C0402.f1596, 22);
                sparseIntArray.append(C0402.f1594, 23);
                sparseIntArray.append(C0402.f1591, 24);
                sparseIntArray.append(C0402.f1595, 25);
                sparseIntArray.append(C0402.f1592, 26);
                sparseIntArray.append(C0402.f1565, 29);
                sparseIntArray.append(C0402.f1582, 30);
                sparseIntArray.append(C0402.f1555, 44);
                sparseIntArray.append(C0402.f1567, 45);
                sparseIntArray.append(C0402.f1584, 46);
                sparseIntArray.append(C0402.f1566, 47);
                sparseIntArray.append(C0402.f1583, 48);
                sparseIntArray.append(C0402.f1544, 27);
                sparseIntArray.append(C0402.f1543, 28);
                sparseIntArray.append(C0402.f1585, 31);
                sparseIntArray.append(C0402.f1561, 32);
                sparseIntArray.append(C0402.f1587, 33);
                sparseIntArray.append(C0402.f1586, 34);
                sparseIntArray.append(C0402.f1588, 35);
                sparseIntArray.append(C0402.f1563, 36);
                sparseIntArray.append(C0402.f1562, 37);
                sparseIntArray.append(C0402.f1564, 38);
                sparseIntArray.append(C0402.f1568, 39);
                sparseIntArray.append(C0402.f1579, 40);
                sparseIntArray.append(C0402.f1571, 41);
                sparseIntArray.append(C0402.f1548, 42);
                sparseIntArray.append(C0402.f1545, 43);
                sparseIntArray.append(C0402.f1577, 51);
            }
        }

        public C0368(Context context, AttributeSet attributeSet) {
            int i;
            super(context, attributeSet);
            this.f1236 = -1;
            this.f1255 = -1;
            this.f1257 = -1.0f;
            this.f1259 = -1;
            this.f1261 = -1;
            this.f1263 = -1;
            this.f1265 = -1;
            this.f1267 = -1;
            this.f1269 = -1;
            this.f1271 = -1;
            this.f1273 = -1;
            this.f1275 = -1;
            this.f1277 = -1;
            this.f1279 = 0;
            this.f1281 = 0.0f;
            this.f1283 = -1;
            this.f1285 = -1;
            this.f1287 = -1;
            this.f1289 = -1;
            this.f1291 = -1;
            this.f1293 = -1;
            this.f1295 = -1;
            this.f1297 = -1;
            this.f1299 = -1;
            this.f1301 = -1;
            this.f1302 = 0.5f;
            this.f1286 = 0.5f;
            this.f1288 = null;
            this.f1237 = 0.0f;
            this.f1258 = 1;
            this.f1256 = -1.0f;
            this.f1262 = -1.0f;
            this.f1260 = 0;
            this.f1282 = 0;
            this.f1264 = 0;
            this.f1268 = 0;
            this.f1266 = 0;
            this.f1272 = 0;
            this.f1270 = 0;
            this.f1276 = 0;
            this.f1274 = 1.0f;
            this.f1278 = 1.0f;
            this.f1292 = -1;
            this.f1280 = -1;
            this.f1290 = -1;
            this.f1294 = false;
            this.f1296 = false;
            this.f1298 = null;
            this.f1284 = true;
            this.f1300 = true;
            this.f1238 = false;
            this.f1239 = false;
            this.f1240 = false;
            this.f1241 = false;
            this.f1242 = false;
            this.f1243 = -1;
            this.f1244 = -1;
            this.f1245 = -1;
            this.f1246 = -1;
            this.f1247 = -1;
            this.f1248 = -1;
            this.f1249 = 0.5f;
            this.f1253 = new C4179();
            this.f1254 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0402.f1529);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                int i3 = C0369.f1303.get(index);
                switch (i3) {
                    case 1:
                        this.f1290 = typedArrayObtainStyledAttributes.getInt(index, this.f1290);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f1277);
                        this.f1277 = resourceId;
                        if (resourceId == -1) {
                            this.f1277 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f1279 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1279);
                        break;
                    case 4:
                        float f = typedArrayObtainStyledAttributes.getFloat(index, this.f1281) % 360.0f;
                        this.f1281 = f;
                        if (f < 0.0f) {
                            this.f1281 = (360.0f - f) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f1236 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1236);
                        break;
                    case 6:
                        this.f1255 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1255);
                        break;
                    case 7:
                        this.f1257 = typedArrayObtainStyledAttributes.getFloat(index, this.f1257);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1259);
                        this.f1259 = resourceId2;
                        if (resourceId2 == -1) {
                            this.f1259 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1261);
                        this.f1261 = resourceId3;
                        if (resourceId3 == -1) {
                            this.f1261 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1263);
                        this.f1263 = resourceId4;
                        if (resourceId4 == -1) {
                            this.f1263 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1265);
                        this.f1265 = resourceId5;
                        if (resourceId5 == -1) {
                            this.f1265 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1267);
                        this.f1267 = resourceId6;
                        if (resourceId6 == -1) {
                            this.f1267 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1269);
                        this.f1269 = resourceId7;
                        if (resourceId7 == -1) {
                            this.f1269 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1271);
                        this.f1271 = resourceId8;
                        if (resourceId8 == -1) {
                            this.f1271 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1273);
                        this.f1273 = resourceId9;
                        if (resourceId9 == -1) {
                            this.f1273 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1275);
                        this.f1275 = resourceId10;
                        if (resourceId10 == -1) {
                            this.f1275 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1283);
                        this.f1283 = resourceId11;
                        if (resourceId11 == -1) {
                            this.f1283 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1285);
                        this.f1285 = resourceId12;
                        if (resourceId12 == -1) {
                            this.f1285 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1287);
                        this.f1287 = resourceId13;
                        if (resourceId13 == -1) {
                            this.f1287 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1289);
                        this.f1289 = resourceId14;
                        if (resourceId14 == -1) {
                            this.f1289 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f1291 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1291);
                        break;
                    case 22:
                        this.f1293 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1293);
                        break;
                    case 23:
                        this.f1295 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1295);
                        break;
                    case 24:
                        this.f1297 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1297);
                        break;
                    case 25:
                        this.f1299 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1299);
                        break;
                    case 26:
                        this.f1301 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1301);
                        break;
                    case 27:
                        this.f1294 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1294);
                        break;
                    case 28:
                        this.f1296 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1296);
                        break;
                    case 29:
                        this.f1302 = typedArrayObtainStyledAttributes.getFloat(index, this.f1302);
                        break;
                    case 30:
                        this.f1286 = typedArrayObtainStyledAttributes.getFloat(index, this.f1286);
                        break;
                    case 31:
                        int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f1264 = i4;
                        if (i4 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case 32:
                        int i5 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f1268 = i5;
                        if (i5 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case 33:
                        try {
                            this.f1266 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1266);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f1266) == -2) {
                                this.f1266 = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.f1270 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1270);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f1270) == -2) {
                                this.f1270 = -2;
                            }
                        }
                        break;
                    case 35:
                        this.f1274 = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f1274));
                        this.f1264 = 2;
                        break;
                    case 36:
                        try {
                            this.f1272 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1272);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f1272) == -2) {
                                this.f1272 = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.f1276 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1276);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f1276) == -2) {
                                this.f1276 = -2;
                            }
                        }
                        break;
                    case 38:
                        this.f1278 = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f1278));
                        this.f1268 = 2;
                        break;
                    default:
                        switch (i3) {
                            case 44:
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                this.f1288 = string;
                                this.f1237 = Float.NaN;
                                this.f1258 = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int iIndexOf = this.f1288.indexOf(44);
                                    if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                        i = 0;
                                    } else {
                                        String strSubstring = this.f1288.substring(0, iIndexOf);
                                        if (strSubstring.equalsIgnoreCase("W")) {
                                            this.f1258 = 0;
                                        } else if (strSubstring.equalsIgnoreCase("H")) {
                                            this.f1258 = 1;
                                        }
                                        i = iIndexOf + 1;
                                    }
                                    int iIndexOf2 = this.f1288.indexOf(58);
                                    if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                                        String strSubstring2 = this.f1288.substring(i);
                                        if (strSubstring2.length() > 0) {
                                            this.f1237 = Float.parseFloat(strSubstring2);
                                        }
                                    } else {
                                        String strSubstring3 = this.f1288.substring(i, iIndexOf2);
                                        String strSubstring4 = this.f1288.substring(iIndexOf2 + 1);
                                        if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                                            try {
                                                float f2 = Float.parseFloat(strSubstring3);
                                                float f3 = Float.parseFloat(strSubstring4);
                                                if (f2 > 0.0f && f3 > 0.0f) {
                                                    if (this.f1258 == 1) {
                                                        this.f1237 = Math.abs(f3 / f2);
                                                    } else {
                                                        this.f1237 = Math.abs(f2 / f3);
                                                    }
                                                }
                                            } catch (NumberFormatException unused5) {
                                            }
                                        }
                                    }
                                }
                                break;
                            case 45:
                                this.f1256 = typedArrayObtainStyledAttributes.getFloat(index, this.f1256);
                                break;
                            case 46:
                                this.f1262 = typedArrayObtainStyledAttributes.getFloat(index, this.f1262);
                                break;
                            case 47:
                                this.f1260 = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f1282 = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f1292 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1292);
                                break;
                            case 50:
                                this.f1280 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1280);
                                break;
                            case 51:
                                this.f1298 = typedArrayObtainStyledAttributes.getString(index);
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            m1205();
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @android.annotation.TargetApi(17)
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void resolveLayoutDirection(int r10) {
            /*
                Method dump skipped, instruction units count: 259
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.C0368.resolveLayoutDirection(int):void");
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void m1205() {
            this.f1239 = false;
            this.f1284 = true;
            this.f1300 = true;
            int i = ((ViewGroup.MarginLayoutParams) this).width;
            if (i == -2 && this.f1294) {
                this.f1284 = false;
                if (this.f1264 == 0) {
                    this.f1264 = 1;
                }
            }
            int i2 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i2 == -2 && this.f1296) {
                this.f1300 = false;
                if (this.f1268 == 0) {
                    this.f1268 = 1;
                }
            }
            if (i == 0 || i == -1) {
                this.f1284 = false;
                if (i == 0 && this.f1264 == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f1294 = true;
                }
            }
            if (i2 == 0 || i2 == -1) {
                this.f1300 = false;
                if (i2 == 0 && this.f1268 == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f1296 = true;
                }
            }
            if (this.f1257 == -1.0f && this.f1236 == -1 && this.f1255 == -1) {
                return;
            }
            this.f1239 = true;
            this.f1284 = true;
            this.f1300 = true;
            if (!(this.f1253 instanceof C4183)) {
                this.f1253 = new C4183();
            }
            ((C4183) this.f1253).m9428(this.f1290);
        }

        public C0368(int i, int i2) {
            super(i, i2);
            this.f1236 = -1;
            this.f1255 = -1;
            this.f1257 = -1.0f;
            this.f1259 = -1;
            this.f1261 = -1;
            this.f1263 = -1;
            this.f1265 = -1;
            this.f1267 = -1;
            this.f1269 = -1;
            this.f1271 = -1;
            this.f1273 = -1;
            this.f1275 = -1;
            this.f1277 = -1;
            this.f1279 = 0;
            this.f1281 = 0.0f;
            this.f1283 = -1;
            this.f1285 = -1;
            this.f1287 = -1;
            this.f1289 = -1;
            this.f1291 = -1;
            this.f1293 = -1;
            this.f1295 = -1;
            this.f1297 = -1;
            this.f1299 = -1;
            this.f1301 = -1;
            this.f1302 = 0.5f;
            this.f1286 = 0.5f;
            this.f1288 = null;
            this.f1237 = 0.0f;
            this.f1258 = 1;
            this.f1256 = -1.0f;
            this.f1262 = -1.0f;
            this.f1260 = 0;
            this.f1282 = 0;
            this.f1264 = 0;
            this.f1268 = 0;
            this.f1266 = 0;
            this.f1272 = 0;
            this.f1270 = 0;
            this.f1276 = 0;
            this.f1274 = 1.0f;
            this.f1278 = 1.0f;
            this.f1292 = -1;
            this.f1280 = -1;
            this.f1290 = -1;
            this.f1294 = false;
            this.f1296 = false;
            this.f1298 = null;
            this.f1284 = true;
            this.f1300 = true;
            this.f1238 = false;
            this.f1239 = false;
            this.f1240 = false;
            this.f1241 = false;
            this.f1242 = false;
            this.f1243 = -1;
            this.f1244 = -1;
            this.f1245 = -1;
            this.f1246 = -1;
            this.f1247 = -1;
            this.f1248 = -1;
            this.f1249 = 0.5f;
            this.f1253 = new C4179();
            this.f1254 = false;
        }

        public C0368(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1236 = -1;
            this.f1255 = -1;
            this.f1257 = -1.0f;
            this.f1259 = -1;
            this.f1261 = -1;
            this.f1263 = -1;
            this.f1265 = -1;
            this.f1267 = -1;
            this.f1269 = -1;
            this.f1271 = -1;
            this.f1273 = -1;
            this.f1275 = -1;
            this.f1277 = -1;
            this.f1279 = 0;
            this.f1281 = 0.0f;
            this.f1283 = -1;
            this.f1285 = -1;
            this.f1287 = -1;
            this.f1289 = -1;
            this.f1291 = -1;
            this.f1293 = -1;
            this.f1295 = -1;
            this.f1297 = -1;
            this.f1299 = -1;
            this.f1301 = -1;
            this.f1302 = 0.5f;
            this.f1286 = 0.5f;
            this.f1288 = null;
            this.f1237 = 0.0f;
            this.f1258 = 1;
            this.f1256 = -1.0f;
            this.f1262 = -1.0f;
            this.f1260 = 0;
            this.f1282 = 0;
            this.f1264 = 0;
            this.f1268 = 0;
            this.f1266 = 0;
            this.f1272 = 0;
            this.f1270 = 0;
            this.f1276 = 0;
            this.f1274 = 1.0f;
            this.f1278 = 1.0f;
            this.f1292 = -1;
            this.f1280 = -1;
            this.f1290 = -1;
            this.f1294 = false;
            this.f1296 = false;
            this.f1298 = null;
            this.f1284 = true;
            this.f1300 = true;
            this.f1238 = false;
            this.f1239 = false;
            this.f1240 = false;
            this.f1241 = false;
            this.f1242 = false;
            this.f1243 = -1;
            this.f1244 = -1;
            this.f1245 = -1;
            this.f1246 = -1;
            this.f1247 = -1;
            this.f1248 = -1;
            this.f1249 = 0.5f;
            this.f1253 = new C4179();
            this.f1254 = false;
        }
    }
}
