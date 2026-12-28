package com.samsung.android.aidrawing.imagen.batchtest;

import android.content.Context;
import android.widget.Toast;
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
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$doStyleTest$job$1", m18691f = "ControlNetTestManager.kt", m18692l = {75}, m18693m = "invokeSuspend", m18694v = 1)
final class ControlNetTestManager$doStyleTest$job$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public int f9104H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f9105L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ ControlNetTestManager f9106M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ int f9107Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ String f9108X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ int f9109Y;

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ String f9110Z;

    /* JADX INFO: renamed from: e */
    public String f9111e;

    /* JADX INFO: renamed from: f */
    public float f9112f;

    /* JADX INFO: renamed from: s */
    public long f9113s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlNetTestManager$doStyleTest$job$1(ControlNetTestManager controlNetTestManager, int i11, String str, int i12, String str2, Continuation continuation) {
        super(2, continuation);
        this.f9106M = controlNetTestManager;
        this.f9107Q = i11;
        this.f9108X = str;
        this.f9109Y = i12;
        this.f9110Z = str2;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ControlNetTestManager$doStyleTest$job$1 controlNetTestManager$doStyleTest$job$1 = new ControlNetTestManager$doStyleTest$job$1(this.f9106M, this.f9107Q, this.f9108X, this.f9109Y, this.f9110Z, continuation);
        controlNetTestManager$doStyleTest$job$1.f9105L = obj;
        return controlNetTestManager$doStyleTest$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ControlNetTestManager$doStyleTest$job$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        long j11;
        Object objM2433u;
        float f11;
        ControlNetTestManager controlNetTestManager = this.f9106M;
        Context context = controlNetTestManager.f9047a;
        CoroutineScope coroutineScope = (CoroutineScope) this.f9105L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9104H;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            String[] strArr = controlNetTestManager.f9050d;
            int i12 = this.f9107Q;
            str = strArr[i12];
            String str2 = controlNetTestManager.f9052f[i12];
            AbstractC6405j.m14277e(str2, "get(...)");
            float f12 = Float.parseFloat(str2);
            PromptGenerator.f9301b.getClass();
            PromptGenerator promptGeneratorM4972a = PromptGenerator.Companion.m4972a(context);
            AbstractC6405j.m14275c(str);
            String strM4970c = promptGeneratorM4972a.m4970c(this.f9108X, str);
            String strM4969b = PromptGenerator.Companion.m4972a(context).m4969b(str);
            long jCurrentTimeMillis = System.currentTimeMillis();
            C6237f c6237f = AbstractC0899k0.f3948a;
            C0884f0 c0884f0M2365g = AbstractC0878d0.m2365g(coroutineScope, ExecutorC6236e.f27668c, null, new ControlNetTestManager$doStyleTest$job$1$deferred$1(controlNetTestManager, this.f9109Y, this.f9110Z, strM4970c, strM4969b, f12, null), 2);
            this.f9105L = coroutineScope;
            this.f9111e = str;
            this.f9112f = f12;
            j11 = jCurrentTimeMillis;
            this.f9113s = j11;
            this.f9104H = 1;
            objM2433u = c0884f0M2365g.m2433u(this);
            if (objM2433u == enumC9174a) {
                return enumC9174a;
            }
            f11 = f12;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = this.f9113s;
            f11 = this.f9112f;
            String str3 = this.f9111e;
            AbstractC11267qe.m20542b(obj);
            str = str3;
            objM2433u = obj;
        }
        GenerationImageDto generationImageDto = (GenerationImageDto) objM2433u;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j11;
        if (generationImageDto != null) {
            BitmapSaveUtil bitmapSaveUtil = BitmapSaveUtil.f9316a;
            String strValueOf = String.valueOf(jCurrentTimeMillis2);
            AbstractC6405j.m14275c(str);
            String[] strArr2 = {strValueOf, str, String.valueOf(f11)};
            bitmapSaveUtil.getClass();
            ControlNetDelegate.m4952a(controlNetTestManager.f9048b, generationImageDto, BitmapSaveUtil.m4981a(true, strArr2), null, 12);
        } else {
            controlNetTestManager.f9053g.m4852c("doStyleTest failed", new Object[0]);
            Toast.makeText(context, "Failed", 0).show();
        }
        return Unit.f28134a;
    }
}
