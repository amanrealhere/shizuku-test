package ng;

import android.content.Context;
import android.content.Intent;
import com.samsung.android.app.sdk.deepsky.textextraction.Recognizer;
import com.samsung.android.app.sdk.deepsky.textextraction.TextExtractionProvider;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslatorPool;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexV1ImageTranslationEngine;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexV2ImageTranslationEngine;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.SCPMPolicyRepositoryImpl;
import com.samsung.android.app.smartcapture.selectopia.SelectopiaActivity;
import com.samsung.android.app.smartcapture.solution.AnalyzerFactoryImpl;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.BarcodeDetector;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.IconClassifier;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.ImageClipper;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.TranslatableTextDetector;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.SolutionConfigRepositoryImpl;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.DeepskyTextExtractor;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import va.C10745b;

/* JADX INFO: renamed from: ng.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7551d implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31634a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f31635b;

    public /* synthetic */ C7551d(Context context, int i11) {
        this.f31634a = i11;
        this.f31635b = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f31634a;
        Context context = this.f31635b;
        switch (i11) {
            case 0:
                return VexImageTranslatorPool.Companion.getInstance$lambda$3$lambda$2$lambda$0(context);
            case 1:
                return VexV1ImageTranslationEngine.translatorPool_delegate$lambda$0(context);
            case 2:
                return VexV2ImageTranslationEngine.translatorPool_delegate$lambda$0(context);
            case 3:
                Recognizer recognizerM8257a = DeepskyTextExtractor.Companion.m8257a(DeepskyTextExtractor.f17572b, context);
                if (recognizerM8257a != null) {
                    recognizerM8257a.release();
                }
                DeepskyTextExtractor.f17573c = null;
                return Unit.f28134a;
            case 4:
                SCPMPolicyRepositoryImpl.f12893b.getClass();
                AbstractC6405j.m14278f(context, "context");
                return new SolutionConfigRepositoryImpl(context, new SCPMPolicyRepositoryImpl(context)).m7919g();
            case 5:
                return new TranslatableTextDetector(context);
            case 6:
                return new IconClassifier(context);
            case 7:
                BarcodeDetector.Companion companion = BarcodeDetector.f16419c;
                companion.getClass();
                AbstractC6405j.m14278f(context, "context");
                BarcodeDetector barcodeDetector = BarcodeDetector.f16420d;
                if (barcodeDetector == null) {
                    synchronized (companion) {
                        barcodeDetector = BarcodeDetector.f16420d;
                        if (barcodeDetector == null) {
                            Context applicationContext = context.getApplicationContext();
                            AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
                            barcodeDetector = new BarcodeDetector(applicationContext);
                            BarcodeDetector.f16420d = barcodeDetector;
                        }
                        break;
                    }
                }
                return barcodeDetector;
            case 8:
                return new ImageClipper(context);
            case 9:
                context.startActivity(new Intent(context, (Class<?>) SelectopiaActivity.class));
                return Unit.f28134a;
            case 10:
                Context applicationContext2 = context.getApplicationContext();
                AbstractC6405j.m14277e(applicationContext2, "getApplicationContext(...)");
                String fileName = "tiled_log_verified_checkpoints".concat(".preferences_pb");
                AbstractC6405j.m14278f(fileName, "fileName");
                return new File(applicationContext2.getApplicationContext().getFilesDir(), "datastore/".concat(fileName));
            case 11:
                return TextExtractionProvider.textExtractionByLazy_delegate$lambda$2(context);
            case 12:
                return new C10745b(context);
            default:
                return new C10745b(context);
        }
    }

    public /* synthetic */ C7551d(Context context, AnalyzerFactoryImpl analyzerFactoryImpl) {
        this.f31634a = 6;
        this.f31635b = context;
    }
}
