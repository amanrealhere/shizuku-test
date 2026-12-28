package com.samsung.android.app.smartcapture.aiassist.controller.util;

import androidx.lifecycle.AbstractC0568v0;
import androidx.lifecycle.C0573y;
import androidx.lifecycle.EnumC0555p;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.util.LifecycleUtils$repeatOnCreated$1", m18691f = "LifecycleUtils.kt", m18692l = {13}, m18693m = "invokeSuspend", m18694v = 1)
final class LifecycleUtils$repeatOnCreated$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f11910e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AiAssistSmartSelectActivity f11911f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ AbstractC9534h f11912s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LifecycleUtils$repeatOnCreated$1(AiAssistSmartSelectActivity aiAssistSmartSelectActivity, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f11911f = aiAssistSmartSelectActivity;
        this.f11912s = (AbstractC9534h) function2;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new LifecycleUtils$repeatOnCreated$1(this.f11911f, this.f11912s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LifecycleUtils$repeatOnCreated$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f11910e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C0573y c0573y = this.f11911f.f5213a;
            EnumC0555p enumC0555p = EnumC0555p.CREATED;
            this.f11910e = 1;
            if (AbstractC0568v0.m1524i(c0573y, enumC0555p, this.f11912s, this) == enumC9174a) {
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
