package p219ii;

import android.content.Context;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.AiSelectBarcodeQrDialog;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView;
import com.samsung.android.app.smartcapture.solution.model.BarcodeAction;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p112e5.C4193a;
import p434ry.C9275a1;

/* JADX INFO: renamed from: ii.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5676a implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25813a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PreInteractionView f25814b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BarcodeEntity f25815c;

    public /* synthetic */ C5676a(PreInteractionView preInteractionView, BarcodeEntity barcodeEntity) {
        this.f25814b = preInteractionView;
        this.f25815c = barcodeEntity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f25813a;
        BarcodeEntity barcodeEntity = this.f25815c;
        PreInteractionView preInteractionView = this.f25814b;
        switch (i11) {
            case 0:
                int i12 = PreInteractionView.f12752v2;
                SALoggingHelper.f11980a.getClass();
                SALoggingHelper.m5969i("QR");
                BarcodeAction barcodeAction = (BarcodeAction) AbstractC7332o.m15722J(barcodeEntity.f16654h.f16655a);
                if (barcodeAction == null) {
                    return null;
                }
                C9275a1 c9275a1 = barcodeAction.f16642a;
                Context context = preInteractionView.getContext();
                AbstractC6405j.m14277e(context, "getContext(...)");
                c9275a1.invoke(context);
                return null;
            default:
                int i13 = PreInteractionView.f12752v2;
                AiSelectBarcodeQrDialog.Companion companion = AiSelectBarcodeQrDialog.f11025H;
                Context context2 = preInteractionView.getContext();
                AbstractC6405j.m14277e(context2, "getContext(...)");
                C4193a c4193a = new C4193a(14);
                C5678c c5678c = new C5678c(preInteractionView, 0);
                companion.getClass();
                AiSelectBarcodeQrDialog.Companion.m5755a(context2, c4193a, barcodeEntity, c5678c);
                return Unit.f28134a;
        }
    }

    public /* synthetic */ C5676a(BarcodeEntity barcodeEntity, PreInteractionView preInteractionView) {
        this.f25815c = barcodeEntity;
        this.f25814b = preInteractionView;
    }
}
