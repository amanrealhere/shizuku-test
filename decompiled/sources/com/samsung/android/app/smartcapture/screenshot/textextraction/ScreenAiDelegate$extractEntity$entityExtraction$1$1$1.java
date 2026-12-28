package com.samsung.android.app.smartcapture.screenshot.textextraction;

import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p014aj.C0263a;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$extractEntity$entityExtraction$1$1$1", m18691f = "ScreenAiDelegate.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ScreenAiDelegate$extractEntity$entityExtraction$1$1$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C0263a f15169e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ TextData f15170f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ boolean f15171s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAiDelegate$extractEntity$entityExtraction$1$1$1(C0263a c0263a, TextData textData, boolean z9, Continuation continuation) {
        super(2, continuation);
        this.f15169e = c0263a;
        this.f15170f = textData;
        this.f15171s = z9;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenAiDelegate$extractEntity$entityExtraction$1$1$1(this.f15169e, this.f15170f, this.f15171s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ScreenAiDelegate$extractEntity$entityExtraction$1$1$1 screenAiDelegate$extractEntity$entityExtraction$1$1$1 = (ScreenAiDelegate$extractEntity$entityExtraction$1$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        screenAiDelegate$extractEntity$entityExtraction$1$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        this.f15169e.accept(this.f15170f, Boolean.valueOf(this.f15171s));
        return Unit.f28134a;
    }
}
