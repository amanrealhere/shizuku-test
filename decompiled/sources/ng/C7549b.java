package ng;

import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslateListener;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.LttImageTranslationEngine;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: ng.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7549b implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31626a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ImageTranslateListener f31627b;

    public /* synthetic */ C7549b(ImageTranslateListener imageTranslateListener, int i11) {
        this.f31626a = i11;
        this.f31627b = imageTranslateListener;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f31626a;
        ImageTranslateListener imageTranslateListener = this.f31627b;
        switch (i11) {
            case 0:
                return LttImageTranslationEngine.doImageTranslation$lambda$7(imageTranslateListener, (Throwable) obj);
            case 1:
                return LttImageTranslationEngine.doImageTranslation$lambda$5$lambda$0(imageTranslateListener, (Unit) obj);
            default:
                return LttImageTranslationEngine.doImageTranslation$lambda$5$lambda$1(imageTranslateListener, (Unit) obj);
        }
    }
}
