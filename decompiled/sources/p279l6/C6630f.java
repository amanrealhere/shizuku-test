package p279l6;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.util.HashMap;
import p509vt.C10806c;

/* JADX INFO: renamed from: l6.f */
/* JADX INFO: loaded from: classes.dex */
public final class C6630f extends AbstractC6651u {

    /* JADX INFO: renamed from: w2 */
    public static final String[] f28946w2 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: x2 */
    public static final C6622b f28947x2 = new C6622b(PointF.class, "topLeft", 0);

    /* JADX INFO: renamed from: y2 */
    public static final C6622b f28948y2 = new C6622b(PointF.class, "bottomRight", 1);

    /* JADX INFO: renamed from: z2 */
    public static final C6622b f28949z2 = new C6622b(PointF.class, "bottomRight", 2);

    /* JADX INFO: renamed from: A2 */
    public static final C6622b f28944A2 = new C6622b(PointF.class, "topLeft", 3);

    /* JADX INFO: renamed from: B2 */
    public static final C6622b f28945B2 = new C6622b(PointF.class, WiggleAnimationConfig.KEY_POSITION, 4);

    /* JADX INFO: renamed from: W */
    public static void m14710W(C6627d0 c6627d0) {
        View view = c6627d0.f28935b;
        HashMap map = c6627d0.f28934a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", view.getParent());
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: B */
    public final boolean mo14684B() {
        return true;
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: d */
    public final void mo14702d(C6627d0 c6627d0) {
        m14710W(c6627d0);
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: g */
    public final void mo14704g(C6627d0 c6627d0) {
        m14710W(c6627d0);
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: n */
    public final Animator mo14711n(ViewGroup viewGroup, C6627d0 c6627d0, C6627d0 c6627d1) {
        C6630f c6630f;
        Animator animatorM14722a;
        if (c6627d0 == null) {
            return null;
        }
        HashMap map = c6627d0.f28934a;
        if (c6627d1 == null) {
            return null;
        }
        HashMap map2 = c6627d1.f28934a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = c6627d1.f28935b;
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i11 = rect.left;
        int i12 = rect2.left;
        int i13 = rect.top;
        int i14 = rect2.top;
        int i15 = rect.right;
        int i16 = rect2.right;
        int i17 = rect.bottom;
        int i18 = rect2.bottom;
        int i19 = i15 - i11;
        int i21 = i17 - i13;
        int i22 = i16 - i12;
        int i23 = i18 - i14;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        int i24 = 0;
        if ((i19 != 0 && i21 != 0) || (i22 != 0 && i23 != 0)) {
            i24 = (i11 == i12 && i13 == i14) ? 0 : 1;
            if (i15 != i16 || i17 != i18) {
                i24++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i24++;
        }
        int i25 = i24;
        if (i25 <= 0) {
            return null;
        }
        C6622b c6622b = AbstractC6631f0.f28950a;
        view.setLeftTopRightBottom(i11, i13, i15, i17);
        if (i25 != 2) {
            c6630f = this;
            if (i11 == i12 && i13 == i14) {
                c6630f.f29025o2.getClass();
                animatorM14722a = AbstractC6644n.m14722a(view, f28949z2, C10806c.m20144e(i15, i17, i16, i18));
            } else {
                c6630f.f29025o2.getClass();
                animatorM14722a = AbstractC6644n.m14722a(view, f28944A2, C10806c.m20144e(i11, i13, i12, i14));
            }
        } else if (i19 == i22 && i21 == i23) {
            c6630f = this;
            c6630f.f29025o2.getClass();
            animatorM14722a = AbstractC6644n.m14722a(view, f28945B2, C10806c.m20144e(i11, i13, i12, i14));
        } else {
            c6630f = this;
            C6628e c6628e = new C6628e(view);
            c6630f.f29025o2.getClass();
            ObjectAnimator objectAnimatorM14722a = AbstractC6644n.m14722a(c6628e, f28947x2, C10806c.m20144e(i11, i13, i12, i14));
            c6630f.f29025o2.getClass();
            ObjectAnimator objectAnimatorM14722a2 = AbstractC6644n.m14722a(c6628e, f28948y2, C10806c.m20144e(i15, i17, i16, i18));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorM14722a, objectAnimatorM14722a2);
            animatorSet.addListener(new C6624c(c6628e));
            animatorM14722a = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            AbstractC6629e0.m14709b(viewGroup4, true);
            c6630f.m14738u().m14732a(new C6626d(viewGroup4));
        }
        return animatorM14722a;
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: w */
    public final String[] mo14712w() {
        return f28946w2;
    }
}
