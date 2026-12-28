package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.samsung.android.ocr.AbstractC2834b;
import p441s4.AbstractC9408a;
import p454t4.AbstractC9718d;
import p454t4.C9717c;
import p454t4.C9719e;
import p454t4.EnumC9716b;

/* JADX INFO: renamed from: androidx.fragment.app.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutInflaterFactory2C0492s0 implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a */
    public final AbstractC0441f1 f2065a;

    public LayoutInflaterFactory2C0492s0(AbstractC0441f1 abstractC0441f1) {
        this.f2065a = abstractC0441f1;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        C0477o1 c0477o1M1312g;
        boolean zEquals = C0480p0.class.getName().equals(str);
        AbstractC0441f1 abstractC0441f1 = this.f2065a;
        if (zEquals) {
            return new C0480p0(context, attributeSet, abstractC0441f1);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9408a.f38762a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = Fragment.class.isAssignableFrom(C0512y0.m1470b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id2 = view != null ? view.getId() : 0;
                    if (id2 == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    Fragment fragmentM1281B = resourceId != -1 ? abstractC0441f1.m1281B(resourceId) : null;
                    if (fragmentM1281B == null && string != null) {
                        fragmentM1281B = abstractC0441f1.m1282C(string);
                    }
                    if (fragmentM1281B == null && id2 != -1) {
                        fragmentM1281B = abstractC0441f1.m1281B(id2);
                    }
                    if (fragmentM1281B == null) {
                        C0512y0 c0512y0M1285G = abstractC0441f1.m1285G();
                        context.getClassLoader();
                        fragmentM1281B = c0512y0M1285G.m1472a(attributeValue);
                        fragmentM1281B.mFromLayout = true;
                        fragmentM1281B.mFragmentId = resourceId != 0 ? resourceId : id2;
                        fragmentM1281B.mContainerId = id2;
                        fragmentM1281B.mTag = string;
                        fragmentM1281B.mInLayout = true;
                        fragmentM1281B.mFragmentManager = abstractC0441f1;
                        AbstractC0484q0 abstractC0484q0 = abstractC0441f1.f1892w;
                        fragmentM1281B.mHost = abstractC0484q0;
                        fragmentM1281B.onInflate((Context) abstractC0484q0.f2046b, attributeSet, fragmentM1281B.mSavedFragmentState);
                        c0477o1M1312g = abstractC0441f1.m1302a(fragmentM1281B);
                        if (AbstractC0441f1.m1276J(2)) {
                            Log.v("FragmentManager", "Fragment " + fragmentM1281B + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (fragmentM1281B.mInLayout) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
                        }
                        fragmentM1281B.mInLayout = true;
                        fragmentM1281B.mFragmentManager = abstractC0441f1;
                        AbstractC0484q0 abstractC0484q1 = abstractC0441f1.f1892w;
                        fragmentM1281B.mHost = abstractC0484q1;
                        fragmentM1281B.onInflate((Context) abstractC0484q1.f2046b, attributeSet, fragmentM1281B.mSavedFragmentState);
                        c0477o1M1312g = abstractC0441f1.m1312g(fragmentM1281B);
                        if (AbstractC0441f1.m1276J(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + fragmentM1281B + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    C9717c c9717c = AbstractC9718d.f40101a;
                    AbstractC9718d.m18997b(new C9719e(fragmentM1281B, viewGroup, 0));
                    AbstractC9718d.m18996a(fragmentM1281B).getClass();
                    EnumC9716b enumC9716b = EnumC9716b.PENALTY_LOG;
                    fragmentM1281B.mContainer = viewGroup;
                    c0477o1M1312g.m1399k();
                    c0477o1M1312g.m1398j();
                    View view2 = fragmentM1281B.mView;
                    if (view2 == null) {
                        throw new IllegalStateException(AbstractC2834b.m8493j("Fragment ", attributeValue, " did not create a view."));
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (fragmentM1281B.mView.getTag() == null) {
                        fragmentM1281B.mView.setTag(string);
                    }
                    fragmentM1281B.mView.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0488r0(this, c0477o1M1312g));
                    return fragmentM1281B.mView;
                }
            }
        }
        return null;
    }
}
