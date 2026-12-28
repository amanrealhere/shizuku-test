package com.samsung.android.aidrawing.imagen.batchtest;

import android.content.Context;
import android.widget.Toast;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.data.resultdto.GenerationImageDto;
import com.samsung.android.aidrawing.imagen.delegate.ControlNetDelegate;
import com.samsung.android.aidrawing.imagen.prompt.PromptGenerator;
import com.samsung.android.aidrawing.imagen.utils.BitmapSaveUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p004a3.AbstractC0073a;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0884f0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$doWeightTest$job$1", m18691f = "ControlNetTestManager.kt", m18692l = {136}, m18693m = "invokeSuspend", m18694v = 1)
final class ControlNetTestManager$doWeightTest$job$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ ControlNetTestManager f9131H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ String f9132L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ String f9133M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ String f9134Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ int f9135X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ String f9136Y;

    /* JADX INFO: renamed from: e */
    public long f9137e;

    /* JADX INFO: renamed from: f */
    public int f9138f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f9139s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlNetTestManager$doWeightTest$job$1(int i11, ControlNetTestManager controlNetTestManager, String str, String str2, String str3, String str4, Continuation continuation) {
        super(2, continuation);
        this.f9131H = controlNetTestManager;
        this.f9132L = str;
        this.f9133M = str2;
        this.f9134Q = str3;
        this.f9135X = i11;
        this.f9136Y = str4;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ControlNetTestManager$doWeightTest$job$1 controlNetTestManager$doWeightTest$job$1 = new ControlNetTestManager$doWeightTest$job$1(this.f9135X, this.f9131H, this.f9132L, this.f9133M, this.f9134Q, this.f9136Y, continuation);
        controlNetTestManager$doWeightTest$job$1.f9139s = obj;
        return controlNetTestManager$doWeightTest$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ControlNetTestManager$doWeightTest$job$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        long j11;
        Object objM2433u;
        ControlNetTestManager controlNetTestManager = this.f9131H;
        LoggerBase loggerBase = controlNetTestManager.f9053g;
        Context context = controlNetTestManager.f9047a;
        CoroutineScope coroutineScope = (CoroutineScope) this.f9139s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9138f;
        String str = this.f9133M;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            PromptGenerator.f9301b.getClass();
            PromptGenerator promptGeneratorM4972a = PromptGenerator.Companion.m4972a(context);
            AbstractC6405j.m14275c(str);
            String strM4970c = promptGeneratorM4972a.m4970c(this.f9132L, str);
            String strM4969b = PromptGenerator.Companion.m4972a(context).m4969b(str);
            long jCurrentTimeMillis = System.currentTimeMillis();
            C6237f c6237f = AbstractC0899k0.f3948a;
            j11 = jCurrentTimeMillis;
            C0884f0 c0884f0M2365g = AbstractC0878d0.m2365g(coroutineScope, ExecutorC6236e.f27668c, null, new ControlNetTestManager$doWeightTest$job$1$deferred$1(this.f9135X, controlNetTestManager, this.f9136Y, strM4970c, strM4969b, this.f9134Q, null), 2);
            this.f9139s = coroutineScope;
            this.f9137e = j11;
            this.f9138f = 1;
            objM2433u = c0884f0M2365g.m2433u(this);
            if (objM2433u == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j12 = this.f9137e;
            AbstractC11267qe.m20542b(obj);
            j11 = j12;
            objM2433u = obj;
        }
        GenerationImageDto generationImageDto = (GenerationImageDto) objM2433u;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j11;
        String str2 = this.f9134Q;
        loggerBase.m4850a(AbstractC0073a.m162n("Test style:", str, "/weight:", str2), new Object[0]);
        if (generationImageDto != null) {
            BitmapSaveUtil bitmapSaveUtil = BitmapSaveUtil.f9316a;
            String strValueOf = String.valueOf(jCurrentTimeMillis2);
            AbstractC6405j.m14275c(str);
            String[] strArr = {strValueOf, str, str2.toString()};
            bitmapSaveUtil.getClass();
            ControlNetDelegate.m4952a(controlNetTestManager.f9048b, generationImageDto, BitmapSaveUtil.m4981a(true, strArr), null, 12);
        } else {
            loggerBase.m4852c("weightTest failed", new Object[0]);
            Toast.makeText(context, "Failed", 0).show();
        }
        return Unit.f28134a;
    }
}
