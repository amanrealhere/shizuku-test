package com.samsung.android.app.smartcapture.screenshot.textextraction;

import android.graphics.Bitmap;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContextKt;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import com.samsung.android.app.smartcapture.solution.model.NamedTextEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.ocr.MOCRLang;
import cy.C3583d;
import il.C5684a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7325h0;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p014aj.C0263a;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", ""}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$extractEntity$entityExtraction$1", m18691f = "ScreenAiDelegate.kt", m18692l = {200, 207, MOCRLang.LAO}, m18693m = "invokeSuspend", m18694v = 1)
final class ScreenAiDelegate$extractEntity$entityExtraction$1 extends AbstractC9534h implements Function1 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ OcrData f15164H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C0263a f15165L;

    /* JADX INFO: renamed from: e */
    public long f15166e;

    /* JADX INFO: renamed from: f */
    public int f15167f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ScreenAiDelegate f15168s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$extractEntity$entityExtraction$1$2 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$extractEntity$entityExtraction$1$2", m18691f = "ScreenAiDelegate.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C25102 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C0263a f15173e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ OcrData f15174f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25102(C0263a c0263a, OcrData ocrData, Continuation continuation) {
            super(2, continuation);
            this.f15173e = c0263a;
            this.f15174f = ocrData;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            return new C25102(this.f15173e, this.f15174f, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C25102 c25102 = (C25102) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.f28134a;
            c25102.invokeSuspend(unit);
            return unit;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            this.f15173e.accept(new TextData(this.f15174f, null, 2, null), Boolean.FALSE);
            return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAiDelegate$extractEntity$entityExtraction$1(ScreenAiDelegate screenAiDelegate, OcrData ocrData, C0263a c0263a, Continuation continuation) {
        super(1, continuation);
        this.f15168s = screenAiDelegate;
        this.f15164H = ocrData;
        this.f15165L = c0263a;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Continuation continuation) {
        return new ScreenAiDelegate$extractEntity$entityExtraction$1(this.f15168s, this.f15164H, this.f15165L, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ScreenAiDelegate$extractEntity$entityExtraction$1) create((Continuation) obj)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0157, code lost:
    
        if (p021ay.AbstractC0878d0.m2355M(r0, r2, r17) == r8) goto L42;
     */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        long j11;
        ScreenAiDelegate screenAiDelegate = this.f15168s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f15167f;
        C0263a c0263a = this.f15165L;
        OcrData ocrData = this.f15164H;
        Object obj2 = null;
        try {
            if (i11 != 0) {
                if (i11 == 1 || i11 == 2) {
                    j11 = this.f15166e;
                    AbstractC11267qe.m20542b(obj);
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            }
            AbstractC11267qe.m20542b(obj);
            jCurrentTimeMillis = System.currentTimeMillis();
            Bitmap bitmapM6472i = ImageUtils.m6472i(screenAiDelegate.f15109b);
            if (bitmapM6472i != null) {
                ScreenAiContext screenAiContextM7841a = ScreenAiContextKt.m7841a(new C5684a(bitmapM6472i, obj2, ocrData, screenAiDelegate, 2));
                ScreenAiFeature screenAiFeature = ScreenAiFeature.NAMED_TEXT_EXTRACTION;
                ScreenAiOption screenAiOption = new ScreenAiOption(screenAiFeature);
                ScreenAiOption screenAiOption2 = new ScreenAiOption(ScreenAiFeature.BARCODE_DETECTION, ScreenAiSubFeature.DEFAULT, true);
                List<OnScreenEntity> listMo7833d = ((ScreenAnalysisImpl) screenAiDelegate.m7440c()).f16398a.m7815a(screenAiFeature).mo7833d(screenAiOption, screenAiContextM7841a);
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listMo7833d, 10));
                for (OnScreenEntity onScreenEntity : listMo7833d) {
                    AbstractC6405j.m14276d(onScreenEntity, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.solution.model.NamedTextEntity");
                    arrayList.add(((NamedTextEntity) onScreenEntity).f16697c);
                }
                TextData textData = new TextData(ocrData, new EntityData(arrayList, null, 2, null));
                if (textData.getOcrData().getBlockList().isEmpty()) {
                    Log.m6504d("ScreenAiDelegate", "OcrData block list size is 0");
                    C6237f c6237f = AbstractC0899k0.f3948a;
                    C3583d c3583d = AbstractC5528m.f25392a;
                    ScreenAiDelegate$extractEntity$entityExtraction$1$1$2 screenAiDelegate$extractEntity$entityExtraction$1$1$2 = new ScreenAiDelegate$extractEntity$entityExtraction$1$1$2(c0263a, null);
                    this.f15166e = jCurrentTimeMillis;
                    this.f15167f = 2;
                    if (AbstractC0878d0.m2355M(c3583d, screenAiDelegate$extractEntity$entityExtraction$1$1$2, this) == enumC9174a) {
                        return enumC9174a;
                    }
                    j11 = jCurrentTimeMillis;
                } else {
                    Log.m6504d("ScreenAiDelegate", "start Barcode detection");
                    List list = (List) ((ScreenAnalysisImpl) screenAiDelegate.m7440c()).m7826c(bitmapM6472i, AbstractC7325h0.m15659g(screenAiOption2), screenAiContextM7841a).get(screenAiOption2);
                    boolean z9 = false;
                    if (list != null && (!list.isEmpty())) {
                        z9 = true;
                    }
                    Log.m6504d("ScreenAiDelegate", "QR exist: " + z9);
                    C3583d c3583d2 = AbstractC5528m.f25392a;
                    ScreenAiDelegate$extractEntity$entityExtraction$1$1$1 screenAiDelegate$extractEntity$entityExtraction$1$1$1 = new ScreenAiDelegate$extractEntity$entityExtraction$1$1$1(c0263a, textData, z9, null);
                    this.f15166e = jCurrentTimeMillis;
                    this.f15167f = 1;
                    if (AbstractC0878d0.m2355M(c3583d2, screenAiDelegate$extractEntity$entityExtraction$1$1$1, this) == enumC9174a) {
                        return enumC9174a;
                    }
                    j11 = jCurrentTimeMillis;
                }
            }
            Log.m6504d("ScreenAiDelegate", "[ScreenShot][Latency] EntityExtraction: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
            return Unit.f28134a;
            jCurrentTimeMillis = j11;
            Log.m6504d("ScreenAiDelegate", "[ScreenShot][Latency] EntityExtraction: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        } catch (Exception e2) {
            AbstractC0073a.m148D("ScreenAnalysis failed: ", e2.getMessage(), "ScreenAiDelegate");
            C6237f c6237f2 = AbstractC0899k0.f3948a;
            C3583d c3583d3 = AbstractC5528m.f25392a;
            C25102 c25102 = new C25102(c0263a, ocrData, null);
            this.f15167f = 3;
        }
        return Unit.f28134a;
    }
}
