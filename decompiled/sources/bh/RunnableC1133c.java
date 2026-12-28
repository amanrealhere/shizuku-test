package bh;

import android.os.Handler;
import android.os.Looper;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.AiSelectBarcodeQrDialog;
import com.samsung.android.app.smartcapture.solution.model.BarcodeAction;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: bh.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1133c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4999a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BarcodeAction f5000b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AiSelectBarcodeQrDialog f5001c;

    public /* synthetic */ RunnableC1133c(AiSelectBarcodeQrDialog aiSelectBarcodeQrDialog, BarcodeAction barcodeAction) {
        this.f5001c = aiSelectBarcodeQrDialog;
        this.f5000b = barcodeAction;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f4999a;
        AiSelectBarcodeQrDialog aiSelectBarcodeQrDialog = this.f5001c;
        BarcodeAction barcodeAction = this.f5000b;
        switch (i11) {
            case 0:
                Function0 function0 = aiSelectBarcodeQrDialog.f11031d;
                if (function0 != null) {
                    function0.invoke();
                }
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC1133c(barcodeAction, aiSelectBarcodeQrDialog), 50L);
                break;
            default:
                AiSelectBarcodeQrDialog.Companion companion = AiSelectBarcodeQrDialog.f11025H;
                barcodeAction.f16642a.invoke(aiSelectBarcodeQrDialog.f11028a);
                break;
        }
    }

    public /* synthetic */ RunnableC1133c(BarcodeAction barcodeAction, AiSelectBarcodeQrDialog aiSelectBarcodeQrDialog) {
        this.f5000b = barcodeAction;
        this.f5001c = aiSelectBarcodeQrDialog;
    }
}
