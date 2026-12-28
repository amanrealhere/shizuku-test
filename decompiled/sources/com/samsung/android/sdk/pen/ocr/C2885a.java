package com.samsung.android.sdk.pen.ocr;

import ai.C0261d;
import android.graphics.Point;
import android.os.IBinder;
import android.os.IInterface;
import com.samsung.android.app.sdk.deepsky.objectcapture.multi.MultiObjectViewManager;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.screenshot.CaptureTextExtractionActivity;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Pipeline;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.sdk.scs.p071ai.gateway.AiServiceExecutorFactory;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C3069a;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.C3118c;
import com.sec.spac.core.data.local.p075db.dao.C3361v;
import com.sec.spac.core.infra.storage.C3417n;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.jvm.internal.AbstractC6405j;
import okhttp3.Response;
import p040c0.C1298q0;
import p395qg.C8576e;
import p445sf.C9452a;

/* JADX INFO: renamed from: com.samsung.android.sdk.pen.ocr.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2885a implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17922a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17923b;

    public /* synthetic */ C2885a(int i11, Object obj) {
        this.f17922a = i11;
        this.f17923b = obj;
    }

    /* JADX WARN: Type inference failed for: r3v13, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i11 = this.f17922a;
        Object obj2 = this.f17923b;
        switch (i11) {
            case 0:
                return SpenOcrPageData.lambda$findNearestTextBlock$1((Point) obj2, (Point) obj);
            case 1:
                return (IInterface) ((AiServiceExecutorFactory.ServiceStubFactory) obj2).createStub((IBinder) obj);
            case 2:
                return C2paManifestList.checkInvalid$lambda$21((C3069a) obj2, obj);
            case 3:
                return (C3417n) ((C0261d) obj2).invoke(obj);
            case 4:
                return ((C1298q0) obj2).f5377c.invoke();
            case 5:
                int i12 = PipelineDelegate.f16513j;
                return (ConcurrentHashMap) ((C3361v) obj2).invoke(obj);
            case 6:
                int i13 = PipelineDelegate.f16513j;
                return (Pipeline) ((C8576e) obj2).invoke(obj);
            case 7:
                int i14 = PipelineDelegate.f16513j;
                return (Pipeline) ((C3118c) obj2).invoke(obj);
            case 8:
                return MultiObjectViewManager.fixDimensions$lambda$6((C9452a) obj2, obj);
            case 9:
                CaptureTextExtractionActivity captureTextExtractionActivity = (CaptureTextExtractionActivity) obj2;
                return new TextEntity(captureTextExtractionActivity.f14654H2.getOcrData(), (OcrData.BlockInfo) obj, captureTextExtractionActivity.f14655I2, "");
            default:
                Response response = (Response) obj2;
                String name = (String) obj;
                response.getClass();
                AbstractC6405j.m14278f(name, "name");
                return response.f32780f.m20265l(name);
        }
    }
}
