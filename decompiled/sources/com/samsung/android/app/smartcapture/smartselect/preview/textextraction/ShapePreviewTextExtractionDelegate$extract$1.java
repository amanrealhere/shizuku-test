package com.samsung.android.app.smartcapture.smartselect.preview.textextraction;

import android.graphics.Bitmap;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.smartselect.preview.C2599d;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysis;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.NamedTextEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import cy.C3583d;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import lu.C6866o;
import mu.AbstractC7325h0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p021ay.AbstractC0878d0;
import p203hy.AbstractC5528m;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.smartselect.preview.textextraction.ShapePreviewTextExtractionDelegate$extract$1", m18691f = "ShapePreviewTextExtractionDelegate.kt", m18692l = {73}, m18693m = "invokeSuspend", m18694v = 1)
final class ShapePreviewTextExtractionDelegate$extract$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ ShapePreviewTextExtractionDelegate f16124H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ ScreenAiOption f16125L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ ScreenAiOption f16126M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ ScreenAiOption f16127Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ C2599d f16128X;

    /* JADX INFO: renamed from: e */
    public long f16129e;

    /* JADX INFO: renamed from: f */
    public int f16130f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f16131s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShapePreviewTextExtractionDelegate$extract$1(ShapePreviewTextExtractionDelegate shapePreviewTextExtractionDelegate, ScreenAiOption screenAiOption, ScreenAiOption screenAiOption2, ScreenAiOption screenAiOption3, C2599d c2599d, Continuation continuation) {
        super(2, continuation);
        this.f16124H = shapePreviewTextExtractionDelegate;
        this.f16125L = screenAiOption;
        this.f16126M = screenAiOption2;
        this.f16127Q = screenAiOption3;
        this.f16128X = c2599d;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ShapePreviewTextExtractionDelegate$extract$1 shapePreviewTextExtractionDelegate$extract$1 = new ShapePreviewTextExtractionDelegate$extract$1(this.f16124H, this.f16125L, this.f16126M, this.f16127Q, this.f16128X, continuation);
        shapePreviewTextExtractionDelegate$extract$1.f16131s = obj;
        return shapePreviewTextExtractionDelegate$extract$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShapePreviewTextExtractionDelegate$extract$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        OnScreenEntity onScreenEntity;
        OcrData ocrData;
        Unit unit;
        long j11;
        CoroutineScope coroutineScope = (CoroutineScope) this.f16131s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f16130f;
        int i12 = 1;
        Unit unit2 = Unit.f28134a;
        try {
            try {
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ShapePreviewTextExtractionDelegate shapePreviewTextExtractionDelegate = this.f16124H;
                    C6866o c6866o = shapePreviewTextExtractionDelegate.f16120d;
                    Bitmap bitmap = shapePreviewTextExtractionDelegate.f16121e;
                    if (bitmap == null) {
                        Log.m6504d("ShapePreviewTextExtractionDelegate", "bitmap is null");
                        return unit2;
                    }
                    ScreenAiOption screenAiOption = this.f16125L;
                    ScreenAiOption screenAiOption2 = this.f16126M;
                    ScreenAiOption screenAiOption3 = this.f16127Q;
                    C2599d c2599d = this.f16128X;
                    if (!ScreenAnalysis.m7824a((ScreenAnalysis) c6866o.getValue(), bitmap, screenAiOption)) {
                        Log.m6504d("ShapePreviewTextExtractionDelegate", "Texts were not detected on the image");
                        return unit2;
                    }
                    LinkedHashMap linkedHashMapM7826c = ((ScreenAnalysisImpl) ((ScreenAnalysis) c6866o.getValue())).m7826c(bitmap, AbstractC7329l.m15683Q(new ScreenAiOption[]{screenAiOption2, screenAiOption}), new ScreenAiContext(0));
                    List list = (List) linkedHashMapM7826c.get(screenAiOption2);
                    if (list == null || (onScreenEntity = (OnScreenEntity) AbstractC7332o.m15722J(list)) == null || (ocrData = ((TextEntity) onScreenEntity).f16755b) == null) {
                        Log.m6504d("ShapePreviewTextExtractionDelegate", "OcrDataWithEntity failed");
                        return unit2;
                    }
                    List<OnScreenEntity> list2 = (List) linkedHashMapM7826c.get(screenAiOption);
                    if (list2 == null) {
                        Log.m6504d("ShapePreviewTextExtractionDelegate", "OcrDataWithEntity failed");
                        return unit2;
                    }
                    ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list2, 10));
                    for (OnScreenEntity onScreenEntity2 : list2) {
                        AbstractC6405j.m14276d(onScreenEntity2, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.solution.model.NamedTextEntity");
                        arrayList.add(((NamedTextEntity) onScreenEntity2).f16697c);
                        i12 = i12;
                    }
                    int i13 = i12;
                    unit = unit2;
                    TextData textData = new TextData(ocrData, new EntityData(arrayList, null, 2, null));
                    if (textData.getOcrData().getBlockList().isEmpty()) {
                        Log.m6504d("ShapePreviewTextExtractionDelegate", "OcrData block list size is 0");
                        return unit;
                    }
                    List list3 = (List) ((ScreenAnalysisImpl) ((ScreenAnalysis) c6866o.getValue())).m7826c(bitmap, AbstractC7325h0.m15659g(screenAiOption3), new ScreenAiContext(0)).get(screenAiOption3);
                    boolean z9 = list3 != null ? !list3.isEmpty() : false;
                    Log.m6504d("ShapePreviewTextExtractionDelegate", "QR exist: " + z9);
                    C3583d c3583d = AbstractC5528m.f25392a;
                    ShapePreviewTextExtractionDelegate$extract$1$1$1 shapePreviewTextExtractionDelegate$extract$1$1$1 = new ShapePreviewTextExtractionDelegate$extract$1$1$1(c2599d, textData, z9, null);
                    this.f16131s = coroutineScope;
                    this.f16129e = jCurrentTimeMillis;
                    this.f16130f = i13;
                    if (AbstractC0878d0.m2355M(c3583d, shapePreviewTextExtractionDelegate$extract$1$1$1, this) == enumC9174a) {
                        return enumC9174a;
                    }
                    j11 = jCurrentTimeMillis;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j11 = this.f16129e;
                    AbstractC11267qe.m20542b(obj);
                    unit = unit2;
                }
                Log.m6504d("ShapePreviewTextExtractionDelegate", "[ScreenShot][Latency] FullExtraction: " + (System.currentTimeMillis() - j11) + " ms");
                return unit;
            } catch (Exception e2) {
                e = e2;
                AbstractC0073a.m148D("ScreenAnalysis failed: ", e.getMessage(), "ShapePreviewTextExtractionDelegate");
                return unit2;
            }
        } catch (Exception e11) {
            e = e11;
            AbstractC0073a.m148D("ScreenAnalysis failed: ", e.getMessage(), "ShapePreviewTextExtractionDelegate");
            return unit2;
        }
    }
}
