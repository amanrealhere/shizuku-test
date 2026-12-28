package p613zg;

import android.content.Context;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.BasicCapsuleCreator;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.AiSelectBarcodeQrDialog;
import com.samsung.android.app.smartcapture.aiassist.util.LockScreenHelper;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import java.time.LocalTime;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p606z6.C13060s;

/* JADX INFO: renamed from: zg.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C13134b implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48340a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BasicCapsuleCreator f48341b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BarcodeEntity f48342c;

    public /* synthetic */ C13134b(BasicCapsuleCreator basicCapsuleCreator, BarcodeEntity barcodeEntity, int i11) {
        this.f48340a = i11;
        this.f48341b = basicCapsuleCreator;
        this.f48342c = barcodeEntity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f48340a;
        Unit unit = Unit.f28134a;
        int i12 = 0;
        BarcodeEntity barcodeEntity = this.f48342c;
        BasicCapsuleCreator basicCapsuleCreator = this.f48341b;
        switch (i11) {
            case 0:
                LocalTime localTime = BasicCapsuleCreator.f10918l;
                AiSelectBarcodeQrDialog.Companion companion = AiSelectBarcodeQrDialog.f11025H;
                Context context = basicCapsuleCreator.f10905a;
                C13060s c13060s = new C13060s();
                C13136d c13136d = new C13136d(basicCapsuleCreator, 0);
                companion.getClass();
                AiSelectBarcodeQrDialog.Companion.m5755a(context, c13060s, barcodeEntity, c13136d);
                break;
            default:
                LocalTime localTime2 = BasicCapsuleCreator.f10918l;
                LockScreenHelper.m6095a(LockScreenHelper.f12442a, basicCapsuleCreator.f10905a, new C13134b(basicCapsuleCreator, barcodeEntity, i12));
                break;
        }
        return unit;
    }
}
