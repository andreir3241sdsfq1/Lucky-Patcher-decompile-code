package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import p112.C4115;

/* JADX INFO: renamed from: androidx.fragment.app.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class LayoutInflaterFactory2C0643 implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final AbstractC0649 f2298;

    /* JADX INFO: renamed from: androidx.fragment.app.ˑ$ʻ, reason: contains not printable characters */
    class ViewOnAttachStateChangeListenerC0644 implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C0689 f2299;

        ViewOnAttachStateChangeListenerC0644(C0689 c0689) {
            this.f2299 = c0689;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment fragmentM2269 = this.f2299.m2269();
            this.f2299.m2270();
            AbstractC0697.m2321((ViewGroup) fragmentM2269.f2114.getParent(), LayoutInflaterFactory2C0643.this.f2298).m2329();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    LayoutInflaterFactory2C0643(AbstractC0649 abstractC0649) {
        this.f2298 = abstractC0649;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        C0689 c0689M2187;
        if (C0635.class.getName().equals(str)) {
            return new C0635(context, attributeSet, this.f2298);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4115.f11078);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(C4115.f11079);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C4115.f11080, -1);
        String string = typedArrayObtainStyledAttributes.getString(C4115.f11081);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !C0639.m2043(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentM2112 = resourceId != -1 ? this.f2298.m2112(resourceId) : null;
        if (fragmentM2112 == null && string != null) {
            fragmentM2112 = this.f2298.m2113(string);
        }
        if (fragmentM2112 == null && id != -1) {
            fragmentM2112 = this.f2298.m2112(id);
        }
        if (fragmentM2112 == null) {
            fragmentM2112 = this.f2298.m2117().mo2046(context.getClassLoader(), attributeValue);
            fragmentM2112.f2131 = true;
            fragmentM2112.f2149 = resourceId != 0 ? resourceId : id;
            fragmentM2112.f2151 = id;
            fragmentM2112.f2152 = string;
            fragmentM2112.f2133 = true;
            AbstractC0649 abstractC0649 = this.f2298;
            fragmentM2112.f2141 = abstractC0649;
            fragmentM2112.f2143 = abstractC0649.m2120();
            fragmentM2112.m1824(this.f2298.m2120().m2049(), attributeSet, fragmentM2112.f2107);
            c0689M2187 = this.f2298.m2165(fragmentM2112);
            if (AbstractC0649.m2082(2)) {
                Log.v("FragmentManager", "Fragment " + fragmentM2112 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (fragmentM2112.f2133) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            fragmentM2112.f2133 = true;
            AbstractC0649 abstractC06492 = this.f2298;
            fragmentM2112.f2141 = abstractC06492;
            fragmentM2112.f2143 = abstractC06492.m2120();
            fragmentM2112.m1824(this.f2298.m2120().m2049(), attributeSet, fragmentM2112.f2107);
            c0689M2187 = this.f2298.m2187(fragmentM2112);
            if (AbstractC0649.m2082(2)) {
                Log.v("FragmentManager", "Retained Fragment " + fragmentM2112 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        fragmentM2112.f2132 = (ViewGroup) view;
        c0689M2187.m2270();
        c0689M2187.m2268();
        View view2 = fragmentM2112.f2114;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentM2112.f2114.getTag() == null) {
            fragmentM2112.f2114.setTag(string);
        }
        fragmentM2112.f2114.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0644(c0689M2187));
        return fragmentM2112.f2114;
    }
}
