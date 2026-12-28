package tj;

import android.content.Intent;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.SamsungAccountLauncher;
import com.samsung.android.app.smartcapture.screenshot.CaptureTextExtractionActivity;
import kotlin.jvm.functions.Function2;
import p133f.C4444a;
import p133f.InterfaceC4445b;

/* JADX INFO: renamed from: tj.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9796a implements InterfaceC4445b, SamsungAccountLauncher {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CaptureTextExtractionActivity f40206a;

    @Override // p133f.InterfaceC4445b
    /* JADX INFO: renamed from: c */
    public void mo572c(Object obj) {
        C4444a c4444a = (C4444a) obj;
        CaptureTextExtractionActivity captureTextExtractionActivity = this.f40206a;
        Function2 function2 = captureTextExtractionActivity.f14660N2;
        if (function2 == null) {
            captureTextExtractionActivity.finish();
        } else {
            function2.invoke(Integer.valueOf(c4444a.f21964a), c4444a.f21965b);
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.SamsungAccountLauncher
    public void launch(Intent intent, Function2 function2) throws Exception {
        CaptureTextExtractionActivity captureTextExtractionActivity = this.f40206a;
        captureTextExtractionActivity.f14660N2 = function2;
        captureTextExtractionActivity.f14659M2.mo1469a(intent);
    }
}
