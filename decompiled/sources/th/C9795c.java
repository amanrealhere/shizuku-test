package th;

import com.samsung.android.app.smartcapture.aiassist.controller.capsule.ActionLayoutLayerController;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: th.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9795c implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40204a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TextExtractionViewModel f40205b;

    public /* synthetic */ C9795c(TextExtractionViewModel textExtractionViewModel, int i11) {
        this.f40204a = i11;
        this.f40205b = textExtractionViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f40204a;
        TextExtractionViewModel textExtractionViewModel = this.f40205b;
        switch (i11) {
            case 0:
                return Boolean.valueOf(textExtractionViewModel.f11890j2);
            default:
                int i12 = ActionLayoutLayerController.f10709f;
                return textExtractionViewModel.f11893m2;
        }
    }
}
