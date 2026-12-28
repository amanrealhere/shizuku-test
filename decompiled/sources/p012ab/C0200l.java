package p012ab;

import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;
import java.util.ArrayList;
import kotlin.jvm.internal.Ref$BooleanRef;
import p546xa.AbstractC11977g0;

/* JADX INFO: renamed from: ab.l */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0200l implements DynamicAnimation.OnAnimationUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f580a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f581b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f582c;

    public /* synthetic */ C0200l(int i11, Object obj, Object obj2) {
        this.f580a = i11;
        this.f581b = obj;
        this.f582c = obj2;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
    /* JADX INFO: renamed from: e */
    public final void mo464e(DynamicAnimation dynamicAnimation, float f11, float f12) {
        switch (this.f580a) {
            case 0:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.f581b;
                C0214z c0214z = (C0214z) this.f582c;
                if (!ref$BooleanRef.f28135a) {
                    c0214z.m498n();
                    ref$BooleanRef.f28135a = true;
                }
                c0214z.f647o2.getClass();
                break;
            default:
                AbstractC11977g0 abstractC11977g0 = (AbstractC11977g0) this.f581b;
                ArrayList<View> arrayList = (ArrayList) this.f582c;
                float f13 = f11 / 10000.0f;
                abstractC11977g0.f45584s = f13;
                for (View view : arrayList) {
                    view.setScaleX(f13);
                    view.setScaleY(f13);
                }
                break;
        }
    }
}
