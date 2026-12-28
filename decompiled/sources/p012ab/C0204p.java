package p012ab;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import bb.AbstractC1093b;
import bb.C1094c;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.app.smartcapture.R;
import fj.RunnableC4750h;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p044c4.InterfaceC1530a;
import p083d4.C3922z;
import p090db.C3987b;
import p106dy.AbstractC4065n;
import p106dy.InterfaceC4077z;
import p228j.C5942i;
import p471u6.C10044i;
import p495v3.AbstractC10659a;

/* JADX INFO: renamed from: ab.p */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0204p implements InterfaceC1530a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f590a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f591b;

    public /* synthetic */ C0204p(int i11, Object obj) {
        this.f590a = i11;
        this.f591b = obj;
    }

    @Override // p044c4.InterfaceC1530a
    public final void accept(Object obj) {
        LinearLayout linearLayout;
        int i11 = this.f590a;
        Object obj2 = this.f591b;
        switch (i11) {
            case 0:
                C0214z c0214z = (C0214z) obj2;
                Unit it = (Unit) obj;
                AbstractC6405j.m14278f(it, "it");
                AbstractC1093b abstractC1093b = c0214z.f647o2;
                if ((abstractC1093b instanceof C1094c) && !abstractC1093b.f4897j2) {
                    C3987b.f20750a.m11434a(c0214z, OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC);
                    ValueAnimator valueAnimator = c0214z.f626N2;
                    if (valueAnimator.isRunning()) {
                        valueAnimator.cancel();
                    }
                    c0214z.f627O2.m19594a(1.02f, 1.02f);
                    break;
                } else {
                    LinkedHashMap linkedHashMap = c0214z.f644l2;
                    if (!c0214z.m492h(4)) {
                        AbstractC10659a.m20001b(c0214z, "Can't change to floatingMode. It is not allowed");
                        break;
                    } else if (c0214z.f645m2 != 4) {
                        AbstractC1093b abstractC1093b2 = (AbstractC1093b) linkedHashMap.get(new C0190b(4));
                        if (abstractC1093b2 != null) {
                            Context context = c0214z.getContext();
                            AbstractC6405j.m14277e(context, "getContext(...)");
                            if (!abstractC1093b2.mo2753v(context)) {
                            }
                        }
                        c0214z.f643k2.m305A(2);
                        Object obj3 = linkedHashMap.get(new C0190b(4));
                        C1094c c1094c = obj3 instanceof C1094c ? (C1094c) obj3 : null;
                        if (c1094c != null) {
                            float fMo2737n = c1094c.mo2737n() / 2;
                            c1094c.f4905q2 = c0214z.getTop();
                            int i12 = c0214z.f645m2;
                            if (i12 == 1 || i12 == 2) {
                                c1094c.f4904p2 = (int) ((c0214z.getLeft() + c0214z.f653t2) - fMo2737n);
                            }
                        }
                        C0214z.m485b(c0214z, 4, false, 10);
                        break;
                    }
                }
                break;
            case 1:
                ((View) obj2).setTouchDelegate((C3922z) obj);
                break;
            case 2:
                ViewGroup viewGroup = (ViewGroup) obj;
                ((C5942i) obj2).getClass();
                if (viewGroup != null && (linearLayout = (LinearLayout) viewGroup.findViewById(R.id.buttonBarLayout)) != null) {
                    linearLayout.post(new RunnableC4750h(8, linearLayout));
                }
                break;
            default:
                ((AbstractC4065n) ((InterfaceC4077z) obj2)).mo11473c((C10044i) obj);
                break;
        }
    }
}
