package p096dl;

import android.graphics.Rect;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorKO;
import com.samsung.android.app.smartcapture.solution.util.HomeScreenDetector;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: dl.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4003a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20774a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f20775b;

    public /* synthetic */ C4003a(int i11, List list) {
        this.f20774a = i11;
        this.f20775b = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z9;
        int i11 = this.f20774a;
        List list = this.f20775b;
        switch (i11) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                int i12 = CouponExtractorKO.f17345f;
                return (CharSequence) list.get(iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj).intValue();
                int i13 = CouponExtractorKO.f17345f;
                return (CharSequence) list.get(iIntValue2);
            default:
                Rect rect = (Rect) obj;
                HomeScreenDetector homeScreenDetector = HomeScreenDetector.f17633a;
                AbstractC6405j.m14278f(rect, "rect");
                if (list.isEmpty()) {
                    z9 = true;
                } else {
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((Rect) it.next()).contains(rect.centerX(), rect.centerY())) {
                                    z9 = true;
                                }
                            }
                        }
                    }
                    z9 = false;
                }
                return Boolean.valueOf(z9);
        }
    }
}
