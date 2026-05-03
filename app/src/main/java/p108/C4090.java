package p108;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;
import p028.C2377;

/* JADX INFO: renamed from: ˉˉ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4090 {

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private static final Interpolator f11013 = new InterpolatorC4091();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f11014;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f11015;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private float[] f11017;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private float[] f11018;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private float[] f11019;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private float[] f11020;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int[] f11021;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int[] f11022;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int[] f11023;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f11024;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private VelocityTracker f11025;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private float f11026;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private float f11027;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private int f11028;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private int f11029;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private OverScroller f11030;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private final AbstractC4093 f11031;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private View f11032;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private boolean f11033;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private final ViewGroup f11034;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f11016 = -1;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private final Runnable f11035 = new RunnableC4092();

    /* JADX INFO: renamed from: ˉˉ.ʽ$ʻ, reason: contains not printable characters */
    static class InterpolatorC4091 implements Interpolator {
        InterpolatorC4091() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: ˉˉ.ʽ$ʼ, reason: contains not printable characters */
    class RunnableC4092 implements Runnable {
        RunnableC4092() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4090.this.m9012(0);
        }
    }

    private C4090(Context context, ViewGroup viewGroup, AbstractC4093 abstractC4093) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC4093 == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f11034 = viewGroup;
        this.f11031 = abstractC4093;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f11028 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f11015 = viewConfiguration.getScaledTouchSlop();
        this.f11026 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f11027 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f11030 = new OverScroller(context, f11013);
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private boolean m8984(int i) {
        if (m9020(i)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean m8985(float f, float f2, int i, int i2) {
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        if ((this.f11021[i] & i2) != i2 || (this.f11029 & i2) == 0 || (this.f11023[i] & i2) == i2 || (this.f11022[i] & i2) == i2) {
            return false;
        }
        int i3 = this.f11015;
        if (fAbs <= i3 && fAbs2 <= i3) {
            return false;
        }
        if (fAbs >= fAbs2 * 0.5f || !this.f11031.mo1785(i2)) {
            return (this.f11022[i] & i2) == 0 && fAbs > ((float) this.f11015);
        }
        int[] iArr = this.f11023;
        iArr[i] = iArr[i] | i2;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [ˉˉ.ʽ$ʽ] */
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
    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private void m8986(float f, float f2, int i) {
        boolean zM8985 = m8985(f, f2, i, 1);
        ?? r0 = zM8985;
        if (m8985(f2, f, i, 4)) {
            r0 = (zM8985 ? 1 : 0) | 4;
        }
        ?? r02 = r0;
        if (m8985(f, f2, i, 2)) {
            r02 = (r0 == true ? 1 : 0) | 2;
        }
        ?? r03 = r02;
        if (m8985(f2, f, i, 8)) {
            r03 = (r02 == true ? 1 : 0) | 8;
        }
        if (r03 != 0) {
            int[] iArr = this.f11022;
            iArr[i] = iArr[i] | r03;
            this.f11031.mo1784(r03, i);
        }
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private void m8987() {
        this.f11025.computeCurrentVelocity(1000, this.f11026);
        m8999(m8990(this.f11025.getXVelocity(this.f11016), this.f11027, this.f11026), m8990(this.f11025.getYVelocity(this.f11016), this.f11027, this.f11026));
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean m8988(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.f11031.mo1783(view) > 0;
        boolean z2 = this.f11031.mo3823(view) > 0;
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f11015) : z2 && Math.abs(f2) > ((float) this.f11015);
        }
        float f3 = (f * f) + (f2 * f2);
        int i = this.f11015;
        return f3 > ((float) (i * i));
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private void m8989(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (m8984(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.f11019[pointerId] = x;
                this.f11020[pointerId] = y;
            }
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private float m8990(float f, float f2, float f3) {
        float fAbs = Math.abs(f);
        if (fAbs < f2) {
            return 0.0f;
        }
        return fAbs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int m8991(int i, int i2, int i3) {
        int iAbs = Math.abs(i);
        if (iAbs < i2) {
            return 0;
        }
        return iAbs > i3 ? i > 0 ? i3 : -i3 : i;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m8992() {
        float[] fArr = this.f11017;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f11018, 0.0f);
        Arrays.fill(this.f11019, 0.0f);
        Arrays.fill(this.f11020, 0.0f);
        Arrays.fill(this.f11021, 0);
        Arrays.fill(this.f11022, 0);
        Arrays.fill(this.f11023, 0);
        this.f11024 = 0;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private void m8993(int i) {
        if (this.f11017 == null || !m9020(i)) {
            return;
        }
        this.f11017[i] = 0.0f;
        this.f11018[i] = 0.0f;
        this.f11019[i] = 0.0f;
        this.f11020[i] = 0.0f;
        this.f11021[i] = 0;
        this.f11022[i] = 0;
        this.f11023[i] = 0;
        this.f11024 = ((1 << i) ^ (-1)) & this.f11024;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int m8994(int i, int i2, int i3) {
        if (i == 0) {
            return 0;
        }
        int width = this.f11034.getWidth();
        float f = width / 2;
        float fM9000 = f + (m9000(Math.min(1.0f, Math.abs(i) / width)) * f);
        int iAbs = Math.abs(i2);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fM9000 / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f), 600);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int m8995(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int iM8991 = m8991(i3, (int) this.f11027, (int) this.f11026);
        int iM89912 = m8991(i4, (int) this.f11027, (int) this.f11026);
        int iAbs = Math.abs(i);
        int iAbs2 = Math.abs(i2);
        int iAbs3 = Math.abs(iM8991);
        int iAbs4 = Math.abs(iM89912);
        int i5 = iAbs3 + iAbs4;
        int i6 = iAbs + iAbs2;
        if (iM8991 != 0) {
            f = iAbs3;
            f2 = i5;
        } else {
            f = iAbs;
            f2 = i6;
        }
        float f5 = f / f2;
        if (iM89912 != 0) {
            f3 = iAbs4;
            f4 = i5;
        } else {
            f3 = iAbs2;
            f4 = i6;
        }
        return (int) ((m8994(i, iM8991, this.f11031.mo1783(view)) * f5) + (m8994(i2, iM89912, this.f11031.mo3823(view)) * (f3 / f4)));
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public static C4090 m8996(ViewGroup viewGroup, float f, AbstractC4093 abstractC4093) {
        C4090 c4090M8997 = m8997(viewGroup, abstractC4093);
        c4090M8997.f11015 = (int) (c4090M8997.f11015 * (1.0f / f));
        return c4090M8997;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public static C4090 m8997(ViewGroup viewGroup, AbstractC4093 abstractC4093) {
        return new C4090(viewGroup.getContext(), viewGroup, abstractC4093);
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private void m8998(float f, float f2, int i) {
        m9002(i);
        float[] fArr = this.f11017;
        this.f11019[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.f11018;
        this.f11020[i] = f2;
        fArr2[i] = f2;
        this.f11021[i] = m9004((int) f, (int) f2);
        this.f11024 |= 1 << i;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private void m8999(float f, float f2) {
        this.f11033 = true;
        this.f11031.mo1790(this.f11032, f, f2);
        this.f11033 = false;
        if (this.f11014 == 1) {
            m9012(0);
        }
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private float m9000(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private void m9001(int i, int i2, int i3, int i4) {
        int left = this.f11032.getLeft();
        int top = this.f11032.getTop();
        if (i3 != 0) {
            i = this.f11031.mo1781(this.f11032, i, i3);
            C2377.m6299(this.f11032, i - left);
        }
        int i5 = i;
        if (i4 != 0) {
            i2 = this.f11031.mo1782(this.f11032, i2, i4);
            C2377.m6300(this.f11032, i2 - top);
        }
        int i6 = i2;
        if (i3 == 0 && i4 == 0) {
            return;
        }
        this.f11031.mo1789(this.f11032, i5, i6, i5 - left, i6 - top);
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private void m9002(int i) {
        float[] fArr = this.f11017;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f11018;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f11019;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f11020;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f11021;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f11022;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f11023;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f11017 = fArr2;
            this.f11018 = fArr3;
            this.f11019 = fArr4;
            this.f11020 = fArr5;
            this.f11021 = iArr;
            this.f11022 = iArr2;
            this.f11023 = iArr3;
        }
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private boolean m9003(int i, int i2, int i3, int i4) {
        int left = this.f11032.getLeft();
        int top = this.f11032.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.f11030.abortAnimation();
            m9012(0);
            return false;
        }
        this.f11030.startScroll(left, top, i5, i6, m8995(this.f11032, i5, i6, i3, i4));
        m9012(2);
        return true;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private int m9004(int i, int i2) {
        int i3 = i < this.f11034.getLeft() + this.f11028 ? 1 : 0;
        if (i2 < this.f11034.getTop() + this.f11028) {
            i3 |= 4;
        }
        if (i > this.f11034.getRight() - this.f11028) {
            i3 |= 2;
        }
        return i2 > this.f11034.getBottom() - this.f11028 ? i3 | 8 : i3;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m9005() {
        this.f11016 = -1;
        m8992();
        VelocityTracker velocityTracker = this.f11025;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f11025 = null;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m9006(View view, int i) {
        if (view.getParent() == this.f11034) {
            this.f11032 = view;
            this.f11016 = i;
            this.f11031.mo1787(view, i);
            m9012(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f11034 + ")");
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public void m9007(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m9005();
        }
        if (this.f11025 == null) {
            this.f11025 = VelocityTracker.obtain();
        }
        this.f11025.addMovement(motionEvent);
        int i2 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewM9021 = m9021((int) x, (int) y);
            m8998(x, y, pointerId);
            m9018(viewM9021, pointerId);
            int i3 = this.f11021[pointerId];
            int i4 = this.f11029;
            if ((i3 & i4) != 0) {
                this.f11031.mo1786(i3 & i4, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f11014 == 1) {
                m8987();
            }
            m9005();
            return;
        }
        if (actionMasked == 2) {
            if (this.f11014 == 1) {
                if (m8984(this.f11016)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f11016);
                    float x2 = motionEvent.getX(iFindPointerIndex);
                    float y2 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f11019;
                    int i5 = this.f11016;
                    int i6 = (int) (x2 - fArr[i5]);
                    int i7 = (int) (y2 - this.f11020[i5]);
                    m9001(this.f11032.getLeft() + i6, this.f11032.getTop() + i7, i6, i7);
                    m8989(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i2 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i2);
                if (m8984(pointerId2)) {
                    float x3 = motionEvent.getX(i2);
                    float y3 = motionEvent.getY(i2);
                    float f = x3 - this.f11017[pointerId2];
                    float f2 = y3 - this.f11018[pointerId2];
                    m8986(f, f2, pointerId2);
                    if (this.f11014 != 1) {
                        View viewM90212 = m9021((int) x3, (int) y3);
                        if (m8988(viewM90212, f, f2) && m9018(viewM90212, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i2++;
            }
            m8989(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f11014 == 1) {
                m8999(0.0f, 0.0f);
            }
            m9005();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x4 = motionEvent.getX(actionIndex);
            float y4 = motionEvent.getY(actionIndex);
            m8998(x4, y4, pointerId3);
            if (this.f11014 != 0) {
                if (m9019((int) x4, (int) y4)) {
                    m9018(this.f11032, pointerId3);
                    return;
                }
                return;
            } else {
                m9018(m9021((int) x4, (int) y4), pointerId3);
                int i8 = this.f11021[pointerId3];
                int i9 = this.f11029;
                if ((i8 & i9) != 0) {
                    this.f11031.mo1786(i8 & i9, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f11014 == 1 && pointerId4 == this.f11016) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i2 >= pointerCount2) {
                    i = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i2);
                if (pointerId5 != this.f11016) {
                    View viewM90213 = m9021((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                    View view = this.f11032;
                    if (viewM90213 == view && m9018(view, pointerId5)) {
                        i = this.f11016;
                        break;
                    }
                }
                i2++;
            }
            if (i == -1) {
                m8987();
            }
        }
        m8993(pointerId4);
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public boolean m9008(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public boolean m9009(int i) {
        int length = this.f11017.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (m9010(i, i2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public boolean m9010(int i, int i2) {
        if (!m9020(i2)) {
            return false;
        }
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        float f = this.f11019[i2] - this.f11017[i2];
        float f2 = this.f11020[i2] - this.f11018[i2];
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f11015) : z2 && Math.abs(f2) > ((float) this.f11015);
        }
        float f3 = (f * f) + (f2 * f2);
        int i3 = this.f11015;
        return f3 > ((float) (i3 * i3));
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public void m9011(int i) {
        this.f11029 = i;
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    void m9012(int i) {
        this.f11034.removeCallbacks(this.f11035);
        if (this.f11014 != i) {
            this.f11014 = i;
            this.f11031.mo1788(i);
            if (this.f11014 == 0) {
                this.f11032 = null;
            }
        }
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    public boolean m9013(int i, int i2) {
        if (this.f11033) {
            return m9003(i, i2, (int) this.f11025.getXVelocity(this.f11016), (int) this.f11025.getYVelocity(this.f11016));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public void m9014(float f) {
        this.f11027 = f;
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    public boolean m9015(View view, int i, int i2) {
        this.f11032 = view;
        this.f11016 = -1;
        boolean zM9003 = m9003(i, i2, 0, 0);
        if (!zM9003 && this.f11014 == 0 && this.f11032 != null) {
            this.f11032 = null;
        }
        return zM9003;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ff  */
    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m9016(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p108.C4090.m9016(android.view.MotionEvent):boolean");
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public boolean m9017(boolean z) {
        if (this.f11014 == 2) {
            boolean zComputeScrollOffset = this.f11030.computeScrollOffset();
            int currX = this.f11030.getCurrX();
            int currY = this.f11030.getCurrY();
            int left = currX - this.f11032.getLeft();
            int top = currY - this.f11032.getTop();
            if (left != 0) {
                C2377.m6299(this.f11032, left);
            }
            if (top != 0) {
                C2377.m6300(this.f11032, top);
            }
            if (left != 0 || top != 0) {
                this.f11031.mo1789(this.f11032, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f11030.getFinalX() && currY == this.f11030.getFinalY()) {
                this.f11030.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z) {
                    this.f11034.post(this.f11035);
                } else {
                    m9012(0);
                }
            }
        }
        return this.f11014 == 2;
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    boolean m9018(View view, int i) {
        if (view == this.f11032 && this.f11016 == i) {
            return true;
        }
        if (view == null || !this.f11031.mo1791(view, i)) {
            return false;
        }
        this.f11016 = i;
        m9006(view, i);
        return true;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public boolean m9019(int i, int i2) {
        return m9008(this.f11032, i, i2);
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public boolean m9020(int i) {
        return ((1 << i) & this.f11024) != 0;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public View m9021(int i, int i2) {
        for (int childCount = this.f11034.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f11034.getChildAt(this.f11031.m9026(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public View m9022() {
        return this.f11032;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public int m9023() {
        return this.f11028;
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public int m9024() {
        return this.f11015;
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public int m9025() {
        return this.f11014;
    }

    /* JADX INFO: renamed from: ˉˉ.ʽ$ʽ, reason: contains not printable characters */
    public static abstract class AbstractC4093 {
        /* JADX INFO: renamed from: ʻ */
        public abstract int mo1781(View view, int i, int i2);

        /* JADX INFO: renamed from: ʼ */
        public abstract int mo1782(View view, int i, int i2);

        /* JADX INFO: renamed from: ʾ */
        public int mo1783(View view) {
            return 0;
        }

        /* JADX INFO: renamed from: ʿ */
        public int mo3823(View view) {
            return 0;
        }

        /* JADX INFO: renamed from: ˈ */
        public boolean mo1785(int i) {
            return false;
        }

        /* JADX INFO: renamed from: ˋ */
        public abstract void mo1788(int i);

        /* JADX INFO: renamed from: ˎ */
        public abstract void mo1789(View view, int i, int i2, int i3, int i4);

        /* JADX INFO: renamed from: ˏ */
        public abstract void mo1790(View view, float f, float f2);

        /* JADX INFO: renamed from: ˑ */
        public abstract boolean mo1791(View view, int i);

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int m9026(int i) {
            return i;
        }

        /* JADX INFO: renamed from: ˆ */
        public void mo1784(int i, int i2) {
        }

        /* JADX INFO: renamed from: ˉ */
        public void mo1786(int i, int i2) {
        }

        /* JADX INFO: renamed from: ˊ */
        public void mo1787(View view, int i) {
        }
    }
}
