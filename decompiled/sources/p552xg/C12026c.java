package p552xg;

import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.MoreMenuDrawHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.observer.CapsuleStatusObservable;
import com.samsung.android.app.smartcapture.aiassist.p061vi.AiSelectAnimator;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.CustomMaxHeightScrollView;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.MoreButtonLayout;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p015ak.C0270e;

/* JADX INFO: renamed from: xg.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C12026c implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45819a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CapsuleController f45820b;

    public /* synthetic */ C12026c(CapsuleController capsuleController, int i11) {
        this.f45819a = i11;
        this.f45820b = capsuleController;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f45819a;
        Unit unit = Unit.f28134a;
        CapsuleController capsuleController = this.f45820b;
        switch (i11) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                int i12 = CapsuleController.f10768B;
                capsuleController.m5677g(iIntValue);
                break;
            case 1:
                int iIntValue2 = ((Integer) obj).intValue();
                int i13 = CapsuleController.f10768B;
                capsuleController.m5677g(iIntValue2);
                break;
            default:
                AbstractCapsuleAdaptor abstractCapsuleAdaptor = (AbstractCapsuleAdaptor) obj;
                int i14 = CapsuleController.f10768B;
                MoreButtonLayout moreButtonLayout = capsuleController.f10780k.f10727m.f11073i;
                MoreMenuDrawHelper moreMenuDrawHelper = moreButtonLayout.f12816e;
                if (moreMenuDrawHelper != null) {
                    ArrayList arrayList = moreMenuDrawHelper.f11045h;
                    if (moreMenuDrawHelper.f11044g != null) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((CapsuleStatusObservable) it.next()).mo5730b();
                        }
                        arrayList.clear();
                        CustomMaxHeightScrollView customMaxHeightScrollView = (CustomMaxHeightScrollView) moreMenuDrawHelper.m5764d().findViewById(R.id.entity_scroll_view);
                        AiSelectAnimator aiSelectAnimator = AiSelectAnimator.f12476a;
                        AbstractC6405j.m14275c(customMaxHeightScrollView);
                        boolean z9 = moreMenuDrawHelper.f11048k;
                        C0270e c0270e = new C0270e(1, customMaxHeightScrollView, moreMenuDrawHelper);
                        aiSelectAnimator.getClass();
                        AiSelectAnimator.m6111d(customMaxHeightScrollView, z9, c0270e);
                    }
                }
                moreButtonLayout.f12816e = null;
                capsuleController.m5675e(abstractCapsuleAdaptor);
                break;
        }
        return unit;
    }
}
