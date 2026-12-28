package com.samsung.android.app.smartcapture.aiassist.controller.textextraction;

import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper$displayCapsulesAfterTranslateCapsuleCheckCompletion$1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper$displayCapsulesAfterTranslateCapsuleCheckCompletion$1", m18691f = "TextExtractionViewHelper.kt", m18692l = {672}, m18693m = "invokeSuspend", m18694v = 1)
final class C2300x2368bfc1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ boolean f11857H;

    /* JADX INFO: renamed from: e */
    public int f11858e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ TextExtractionViewHelper f11859f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ArrayList f11860s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2300x2368bfc1(TextExtractionViewHelper textExtractionViewHelper, ArrayList arrayList, boolean z9, Continuation continuation) {
        super(2, continuation);
        this.f11859f = textExtractionViewHelper;
        this.f11860s = arrayList;
        this.f11857H = z9;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C2300x2368bfc1(this.f11859f, this.f11860s, this.f11857H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2300x2368bfc1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f11858e;
        TextExtractionViewHelper textExtractionViewHelper = this.f11859f;
        try {
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                textExtractionViewHelper.f11847i.mo6511c("Waiting for translate capsule job(s) to complete", new Object[0]);
                ArrayList arrayList = textExtractionViewHelper.f11854p;
                this.f11858e = 1;
                if (AbstractC0878d0.m2343A(arrayList, this) == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            textExtractionViewHelper.f11847i.mo6511c("All translate capsule jobs completed", new Object[0]);
        } catch (Exception e2) {
            textExtractionViewHelper.f11847i.mo6510b(AbstractC2834b.m8492i("Error waiting for translate capsule jobs: ", e2.getMessage()), new Object[0]);
        }
        CapsuleController capsuleController = textExtractionViewHelper.f11856r;
        if (capsuleController != null) {
            capsuleController.m5676f(this.f11860s, this.f11857H);
        }
        return Unit.f28134a;
    }
}
