package com.samsung.android.app.smartcapture.pinscreen.controller.text;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.pinscreen.controller.text.FloatingWindowTextExtractionDelegate$extract$1$1$entityInfoList$2$1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.pinscreen.controller.text.FloatingWindowTextExtractionDelegate$extract$1$1$entityInfoList$2$1", m18691f = "FloatingWindowTextExtractionDelegate.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class C2368x2c504c48 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Ref$BooleanRef f13710e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ExtractionListener f13711f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2368x2c504c48(Ref$BooleanRef ref$BooleanRef, ExtractionListener extractionListener, Continuation continuation) {
        super(2, continuation);
        this.f13710e = ref$BooleanRef;
        this.f13711f = extractionListener;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C2368x2c504c48(this.f13710e, this.f13711f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C2368x2c504c48 c2368x2c504c48 = (C2368x2c504c48) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        c2368x2c504c48.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        this.f13710e.f28135a = true;
        ((TextExtractionHelper$executeTextExtractionAsyncTask$1) this.f13711f).m6985a();
        return Unit.f28134a;
    }
}
