package p195hi;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.google.android.material.appbar.AppBarLayout;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.OutlineRenderer;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p191hb.C5377i;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11845q;

/* JADX INFO: renamed from: hi.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5425e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25118a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f25119b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f25120c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f25121d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f25122e;

    public /* synthetic */ C5425e(Object obj, Object obj2, Object obj3, Object obj4, int i11) {
        this.f25118a = i11;
        this.f25119b = obj;
        this.f25120c = obj2;
        this.f25121d = obj3;
        this.f25122e = obj4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Integer num;
        int i11 = this.f25118a;
        Object obj = this.f25122e;
        Object obj2 = this.f25121d;
        Object obj3 = this.f25120c;
        Object obj4 = this.f25119b;
        switch (i11) {
            case 0:
                PathMeasure pathMeasure = (PathMeasure) obj4;
                float[] fArr = (float[]) obj3;
                int i12 = OutlineRenderer.f12589I;
                pathMeasure.getPosTan(pathMeasure.getLength() * ((Float) AbstractC10177l0.m19437c(valueAnimator, "it", "null cannot be cast to non-null type kotlin.Float")).floatValue(), fArr, (float[]) obj2);
                float f11 = fArr[0];
                float f12 = fArr[1];
                PointF pointF = ((OutlineRenderer) obj).f12595F;
                pointF.x = f11;
                pointF.y = f12;
                return;
            case 1:
                PathMeasure pathMeasure2 = (PathMeasure) obj4;
                float[] fArr2 = (float[]) obj3;
                int i13 = OutlineRenderer.f12589I;
                pathMeasure2.getPosTan(pathMeasure2.getLength() * ((Float) AbstractC10177l0.m19437c(valueAnimator, "it", "null cannot be cast to non-null type kotlin.Float")).floatValue(), fArr2, (float[]) obj2);
                float f13 = fArr2[0];
                float f14 = fArr2[1];
                PointF pointF2 = ((OutlineRenderer) obj).f12596G;
                pointF2.x = f13;
                pointF2.y = f14;
                return;
            case 2:
                PathMeasure pathMeasure3 = (PathMeasure) obj4;
                float[] fArr3 = (float[]) obj3;
                int i14 = OutlineRenderer.f12589I;
                pathMeasure3.getPosTan(pathMeasure3.getLength() * ((Float) AbstractC10177l0.m19437c(valueAnimator, "it", "null cannot be cast to non-null type kotlin.Float")).floatValue(), fArr3, (float[]) obj2);
                float f15 = fArr3[0];
                float f16 = fArr3[1];
                PointF pointF3 = ((OutlineRenderer) obj).f12592C;
                pointF3.x = f15;
                pointF3.y = f16;
                return;
            case 3:
                PathMeasure pathMeasure4 = (PathMeasure) obj4;
                float[] fArr4 = (float[]) obj3;
                int i15 = OutlineRenderer.f12589I;
                pathMeasure4.getPosTan(pathMeasure4.getLength() * ((Float) AbstractC10177l0.m19437c(valueAnimator, "it", "null cannot be cast to non-null type kotlin.Float")).floatValue(), fArr4, (float[]) obj2);
                float f17 = fArr4[0];
                float f18 = fArr4[1];
                PointF pointF4 = ((OutlineRenderer) obj).f12593D;
                pointF4.x = f17;
                pointF4.y = f18;
                return;
            default:
                AppBarLayout appBarLayout = (AppBarLayout) obj4;
                C5377i c5377i = (C5377i) obj2;
                Integer num2 = (Integer) obj;
                LinkedHashSet linkedHashSet = appBarLayout.f6889n2;
                ArrayList arrayList = appBarLayout.f6888m2;
                int iM21168c = AbstractC11845q.m21168c(((Float) valueAnimator.getAnimatedValue()).floatValue(), appBarLayout.f6893r2, ((ColorStateList) obj3).getDefaultColor());
                c5377i.m12882j(ColorStateList.valueOf(iM21168c));
                if (appBarLayout.f6895s2 != null && (num = appBarLayout.f6896t2) != null && num.equals(num2)) {
                    appBarLayout.f6895s2.setTint(iM21168c);
                }
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        if (c5377i.f24931b.f24906d != null) {
                            throw null;
                        }
                    }
                }
                if (linkedHashSet.isEmpty()) {
                    return;
                }
                Iterator it2 = linkedHashSet.iterator();
                if (it2.hasNext()) {
                    throw AbstractC2834b.m8490g(it2);
                }
                return;
        }
    }
}
