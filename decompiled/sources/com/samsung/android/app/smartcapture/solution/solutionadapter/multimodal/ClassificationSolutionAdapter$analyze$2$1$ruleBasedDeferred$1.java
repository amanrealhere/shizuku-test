package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal;

import ag.C0255a;
import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.baseutil.log.TraceUtils;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7332o;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/app/smartcapture/solution/model/MultimodalEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.ClassificationSolutionAdapter$analyze$2$1$ruleBasedDeferred$1", m18691f = "ClassificationSolutionAdapter.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ClassificationSolutionAdapter$analyze$2$1$ruleBasedDeferred$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ List f17089H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ ScreenAiOption f17090L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ ScreenAiContext f17091M;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ClassificationSolutionAdapter f17092e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Context f17093f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Bitmap f17094s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassificationSolutionAdapter$analyze$2$1$ruleBasedDeferred$1(Context context, Bitmap bitmap, ScreenAiContext screenAiContext, ScreenAiOption screenAiOption, ClassificationSolutionAdapter classificationSolutionAdapter, List list, Continuation continuation) {
        super(2, continuation);
        this.f17092e = classificationSolutionAdapter;
        this.f17093f = context;
        this.f17094s = bitmap;
        this.f17089H = list;
        this.f17090L = screenAiOption;
        this.f17091M = screenAiContext;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenAiOption screenAiOption = this.f17090L;
        return new ClassificationSolutionAdapter$analyze$2$1$ruleBasedDeferred$1(this.f17093f, this.f17094s, this.f17091M, screenAiOption, this.f17092e, this.f17089H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ClassificationSolutionAdapter$analyze$2$1$ruleBasedDeferred$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        TraceUtils.m6516a("classificationRule");
        int i11 = ClassificationSolutionAdapter.f17067d;
        ArrayList arrayList = new ArrayList();
        C6237f c6237f = AbstractC0899k0.f3948a;
        ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
        ScreenAiContext screenAiContext = this.f17091M;
        ClassificationSolutionAdapter classificationSolutionAdapter = this.f17092e;
        AbstractC0878d0.m2349G(executorC6236e, new ClassificationSolutionAdapter$getRuleBasedResults$1(screenAiContext, classificationSolutionAdapter, this.f17093f, this.f17094s, this.f17089H, this.f17090L, arrayList, null));
        ArrayList arrayListM8104c = ClassificationSolutionAdapter.m8104c(classificationSolutionAdapter, arrayList, "rule");
        classificationSolutionAdapter.f17070c.mo6511c(AbstractC2834b.m8492i("ruleBasedResults: ", AbstractC7332o.m15727O(arrayListM8104c, null, null, null, new C0255a(3), 31)), new Object[0]);
        TraceUtils.m6517b("classificationRule");
        return arrayListM8104c;
    }
}
