package tj;

import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.screenshot.CaptureTextExtractionActivity;
import com.samsung.android.app.smartcapture.solution.ScreenAiEngine;
import com.samsung.android.app.smartcapture.solution.ScreenAiEngineExtKt;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import com.samsung.android.sdk.pen.ocr.C2885a;
import java.util.List;
import java.util.stream.Collectors;
import p014aj.C0265c;
import p261kb.RunnableC6343c;
import p610zc.C13113q;

/* JADX INFO: renamed from: tj.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC9798c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40209a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CaptureTextExtractionActivity f40210b;

    public /* synthetic */ RunnableC9798c(CaptureTextExtractionActivity captureTextExtractionActivity, int i11) {
        this.f40209a = i11;
        this.f40210b = captureTextExtractionActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f40209a;
        int i12 = 0;
        CaptureTextExtractionActivity captureTextExtractionActivity = this.f40210b;
        switch (i11) {
            case 0:
                int i13 = CaptureTextExtractionActivity.f14650R2;
                captureTextExtractionActivity.m7267E();
                ((FrameLayout) captureTextExtractionActivity.findViewById(R.id.layout_toast_touch_highlight)).removeAllViews();
                break;
            case 1:
                int i14 = CaptureTextExtractionActivity.f14650R2;
                captureTextExtractionActivity.finish();
                captureTextExtractionActivity.overridePendingTransition(0, 0);
                break;
            default:
                captureTextExtractionActivity.f14652F2.post(new RunnableC6343c(17, captureTextExtractionActivity, (C13113q) ScreenAiEngineExtKt.m7821a(ScreenAiEngine.f16395a, captureTextExtractionActivity.f14651E2, captureTextExtractionActivity.f14653G2, (List) captureTextExtractionActivity.f14654H2.getOcrData().getBlockList().stream().map(new C2885a(9, captureTextExtractionActivity)).collect(Collectors.toList()), true).stream().filter(new C9797b(i12, Classification.m7871a().stream().filter(new C0265c(8)).toList())).findFirst().map(new C2824b(26)).orElse(null)));
                break;
        }
    }
}
