package com.samsung.android.app.smartcapture.aiassist.translate;

import android.content.Context;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.translate.TranslateListenerImpl$onPerformTranslate$1$onFail$1", m18691f = "TranslateListenerImpl.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class TranslateListenerImpl$onPerformTranslate$1$onFail$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ TranslateListenerImpl f12311e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f12312f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f12313s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranslateListenerImpl$onPerformTranslate$1$onFail$1(TranslateListenerImpl translateListenerImpl, long j11, int i11, Continuation continuation) {
        super(2, continuation);
        this.f12311e = translateListenerImpl;
        this.f12312f = j11;
        this.f12313s = i11;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new TranslateListenerImpl$onPerformTranslate$1$onFail$1(this.f12311e, this.f12312f, this.f12313s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TranslateListenerImpl$onPerformTranslate$1$onFail$1 translateListenerImpl$onPerformTranslate$1$onFail$1 = (TranslateListenerImpl$onPerformTranslate$1$onFail$1) create((Unit) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        translateListenerImpl$onPerformTranslate$1$onFail$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        TranslateListenerImpl translateListenerImpl = this.f12311e;
        CapsuleController capsuleController = translateListenerImpl.f12301g;
        if (capsuleController != null) {
            capsuleController.m5680j(false);
        }
        translateListenerImpl.f12306l.accept(Boolean.FALSE);
        if (this.f12312f == translateListenerImpl.f12307m.get()) {
            TranslateErrorToast translateErrorToast = TranslateErrorToast.f12258a;
            Context context = translateListenerImpl.f12295a;
            translateErrorToast.getClass();
            TranslateErrorToast.m6049a(context, this.f12313s);
        }
        return Unit.f28134a;
    }
}
