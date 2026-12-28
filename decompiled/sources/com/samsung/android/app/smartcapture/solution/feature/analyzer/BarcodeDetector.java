package com.samsung.android.app.smartcapture.solution.feature.analyzer;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineState;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Snapshot;
import com.samsung.android.app.smartcapture.solution.solutionadapter.barcode.DeepSkyBarcodeSolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.barcode.MlKitBarcodeExtractor;
import com.samsung.android.sdk.ocr.OCRType;
import com.samsung.android.sdk.ocr.Recognizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import mu.AbstractC7333p;
import p393qd.C8570b;
import p425rk.C8952a;
import p545x9.AbstractC11852q6;
import td.C9788c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/BarcodeDetector;", "Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/Analyzer;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BarcodeDetector implements Analyzer {

    /* JADX INFO: renamed from: c */
    public static final Companion f16419c = new Companion(0);

    /* JADX INFO: renamed from: d */
    public static volatile BarcodeDetector f16420d;

    /* JADX INFO: renamed from: a */
    public final Context f16421a;

    /* JADX INFO: renamed from: b */
    public final MlKitBarcodeExtractor f16422b = new MlKitBarcodeExtractor();

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/BarcodeDetector$Companion;", "", "<init>", "()V", "Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/BarcodeDetector;", "instance", "Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/BarcodeDetector;", "", "TAG", "Ljava/lang/String;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    public BarcodeDetector(Context context) {
        this.f16421a = context;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002f  */
    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    /* JADX INFO: renamed from: b */
    public final Object mo7831b(Bitmap bitmap, List list, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext, C8952a c8952a, Continuation continuation) {
        Bitmap bitmap2;
        List list2;
        ScreenAiOption screenAiOption2;
        ScreenAiContext screenAiContext2;
        List listMo8047b;
        Log.m6504d("BarcodeDetector", "analyze");
        OCRType oCRType = OCRType.OCR_ALL;
        Context context = this.f16421a;
        if (Recognizer.isSupported(context, oCRType)) {
            bitmap2 = bitmap;
            list2 = list;
            screenAiOption2 = screenAiOption;
            screenAiContext2 = screenAiContext;
            listMo8047b = DeepSkyBarcodeSolutionAdapter.f16972a.mo8047b(context, bitmap2, list2, screenAiOption2, screenAiContext2);
            if (((ArrayList) listMo8047b).isEmpty()) {
            }
            if (listMo8047b == null) {
                listMo8047b = this.f16422b.mo8047b(context, bitmap2, list2, screenAiOption2, screenAiContext2);
            }
            c8952a.invoke(new Snapshot(screenAiOption2, PipelineState.END, listMo8047b, null));
            return Unit.f28134a;
        }
        bitmap2 = bitmap;
        list2 = list;
        screenAiOption2 = screenAiOption;
        screenAiContext2 = screenAiContext;
        listMo8047b = null;
        if (listMo8047b == null) {
            listMo8047b = this.f16422b.mo8047b(context, bitmap2, list2, screenAiOption2, screenAiContext2);
        }
        c8952a.invoke(new Snapshot(screenAiOption2, PipelineState.END, listMo8047b, null));
        return Unit.f28134a;
    }

    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    public final void prepare() {
        MlKitBarcodeExtractor mlKitBarcodeExtractor = this.f16422b;
        mlKitBarcodeExtractor.getClass();
        HashMap map = DeviceUtils.f12964a;
        if (FeatureUtils.m6379c()) {
            Log.m6502b("MlKitBarcodeExtractor", "Unsupported Region(China)");
            return;
        }
        C9788c c9788cM21169a = AbstractC11852q6.m21169a(new C8570b());
        mlKitBarcodeExtractor.f16974a.m8103a(this.f16421a, AbstractC7333p.m15779i(c9788cM21169a));
    }
}
