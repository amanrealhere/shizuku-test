package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.lmm;

import af.C0244b;
import android.graphics.Bitmap;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.p071ai.language.AppInfo;
import com.samsung.android.sdk.scs.p071ai.language.ExtractionCategory;
import com.samsung.android.sdk.scs.p071ai.language.ExtractionInputParams;
import com.samsung.android.sdk.scs.p071ai.language.Extractor;
import com.samsung.android.sdk.scs.p071ai.language.Result;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import mu.C7340w;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p106dy.AbstractC4065n;
import p106dy.EnumC4052c;
import p106dy.InterfaceC4077z;
import p131ey.AbstractC4374e1;
import p131ey.C4366c;
import p195hi.C5422b;
import p234j5.C6099a;
import p252jy.C6237f;
import p405qu.C8703g;
import p474u9.AbstractC10074b7;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.lmm.ChnLMM$inference$1", m18691f = "ChnLMM.kt", m18692l = {MOCRLang.KOREAN, 58}, m18693m = "invokeSuspend", m18694v = 1)
final class ChnLMM$inference$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f17493e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ExtractionCategory.MultiModal f17494f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Bitmap f17495s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.lmm.ChnLMM$inference$1$1 */
    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14256d2 = {"Ldy/z;", "", "", "<anonymous>", "(Ldy/z;)V"}, m14257k = 3, m14258mv = {2, 2, 0})
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.lmm.ChnLMM$inference$1$1", m18691f = "ChnLMM.kt", m18692l = {57}, m18693m = "invokeSuspend", m18694v = 1)
    final class C27261 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public int f17496e;

        /* JADX INFO: renamed from: f */
        public /* synthetic */ Object f17497f;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ ExtractionInputParams f17498s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27261(ExtractionInputParams extractionInputParams, Continuation continuation) {
            super(2, continuation);
            this.f17498s = extractionInputParams;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            C27261 c27261 = new C27261(this.f17498s, continuation);
            c27261.f17497f = obj;
            return c27261;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C27261) create((InterfaceC4077z) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0051  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4077z interfaceC4077z = (InterfaceC4077z) this.f17497f;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.f17496e;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                Extractor extractor = ChnLMM.f17491c;
                if (extractor != null) {
                    ChnLMM.f17489a.getClass();
                    Task<Result> taskExtract = extractor.extract(new AppInfo.Builder().setRequestType(AppInfo.RequestType.ONDEVICE).build(), this.f17498s, C7340w.f30922a);
                    if (taskExtract != null) {
                        if (taskExtract.addOnCompleteListener(new C6099a(1, new C5422b(7, interfaceC4077z))) == null) {
                            ((AbstractC4065n) interfaceC4077z).mo11472b(null);
                        }
                    } else {
                        ((AbstractC4065n) interfaceC4077z).mo11472b(null);
                    }
                } else {
                    ((AbstractC4065n) interfaceC4077z).mo11472b(null);
                }
                C0244b c0244b = new C0244b(0);
                this.f17497f = null;
                this.f17496e = 1;
                if (AbstractC10074b7.m19329a(interfaceC4077z, c0244b, this) == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChnLMM$inference$1(ExtractionCategory.MultiModal multiModal, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f17494f = multiModal;
        this.f17495s = bitmap;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ChnLMM$inference$1(this.f17494f, this.f17495s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChnLMM$inference$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f17493e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C6237f c6237f = AbstractC0899k0.f3948a;
            ChnLMM$inference$1$data$1 chnLMM$inference$1$data$1 = new ChnLMM$inference$1$data$1(this.f17495s, null);
            this.f17493e = 1;
            obj = AbstractC0878d0.m2355M(c6237f, chnLMM$inference$1$data$1, this);
            if (obj != enumC9174a) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        AbstractC11267qe.m20542b(obj);
        C4366c c4366c = new C4366c(new C27261(new ExtractionInputParams("", (byte[]) obj, this.f17494f, "image/jpeg"), null), C8703g.f36530a, -2, EnumC4052c.SUSPEND);
        this.f17493e = 2;
        Object objM11849p = AbstractC4374e1.m11849p(c4366c, this);
        return objM11849p == enumC9174a ? enumC9174a : objM11849p;
    }
}
