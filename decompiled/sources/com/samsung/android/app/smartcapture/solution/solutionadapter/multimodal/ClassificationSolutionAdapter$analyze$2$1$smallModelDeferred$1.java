package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal;

import ag.C0255a;
import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.baseutil.log.TraceUtils;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.Classifier;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7332o;
import mu.C7339v;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/app/smartcapture/solution/model/MultimodalEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.ClassificationSolutionAdapter$analyze$2$1$smallModelDeferred$1", m18691f = "ClassificationSolutionAdapter.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ClassificationSolutionAdapter$analyze$2$1$smallModelDeferred$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Bitmap f17095H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ List f17096L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ ScreenAiContext f17097M;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ScreenAiOption f17098e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ClassificationSolutionAdapter f17099f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Context f17100s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassificationSolutionAdapter$analyze$2$1$smallModelDeferred$1(Context context, Bitmap bitmap, ScreenAiContext screenAiContext, ScreenAiOption screenAiOption, ClassificationSolutionAdapter classificationSolutionAdapter, List list, Continuation continuation) {
        super(2, continuation);
        this.f17098e = screenAiOption;
        this.f17099f = classificationSolutionAdapter;
        this.f17100s = context;
        this.f17095H = bitmap;
        this.f17096L = list;
        this.f17097M = screenAiContext;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        List list = this.f17096L;
        return new ClassificationSolutionAdapter$analyze$2$1$smallModelDeferred$1(this.f17100s, this.f17095H, this.f17097M, this.f17098e, this.f17099f, list, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ClassificationSolutionAdapter$analyze$2$1$smallModelDeferred$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        List listMo8109a;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        ScreenAiOption screenAiOption = this.f17098e;
        ScreenAiSubFeature screenAiSubFeature = screenAiOption.f16503b;
        ScreenAiSubFeature screenAiSubFeature2 = ScreenAiSubFeature.DEFAULT;
        List list = C7339v.f30921a;
        if (screenAiSubFeature != screenAiSubFeature2) {
            return list;
        }
        TraceUtils.m6516a("classificationSmall");
        int i11 = ClassificationSolutionAdapter.f17067d;
        ClassificationSolutionAdapter classificationSolutionAdapter = this.f17099f;
        Classifier classifierM8105d = classificationSolutionAdapter.m8105d();
        if (classifierM8105d != null) {
            listMo8109a = classifierM8105d.mo8109a(this.f17100s, this.f17095H, this.f17096L, screenAiOption, this.f17097M);
        } else {
            listMo8109a = null;
        }
        if (listMo8109a != null) {
            list = listMo8109a;
        }
        ArrayList arrayListM8104c = ClassificationSolutionAdapter.m8104c(classificationSolutionAdapter, list, "small");
        classificationSolutionAdapter.f17070c.mo6511c(AbstractC2834b.m8492i("smallModelResults: ", AbstractC7332o.m15727O(arrayListM8104c, null, null, null, new C0255a(4), 31)), new Object[0]);
        TraceUtils.m6517b("classificationSmall");
        return arrayListM8104c;
    }
}
