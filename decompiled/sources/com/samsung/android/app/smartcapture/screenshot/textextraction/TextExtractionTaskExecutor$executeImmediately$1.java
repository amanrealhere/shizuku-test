package com.samsung.android.app.smartcapture.screenshot.textextraction;

import com.samsung.android.app.smartcapture.baseutil.log.Log;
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
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.screenshot.textextraction.TextExtractionTaskExecutor$executeImmediately$1", m18691f = "TextExtractionTaskExecutor.kt", m18692l = {31}, m18693m = "invokeSuspend", m18694v = 1)
final class TextExtractionTaskExecutor$executeImmediately$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f15185e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ TextExtractionTaskExecutor.TextExtractionTask f15186f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextExtractionTaskExecutor$executeImmediately$1(TextExtractionTaskExecutor.TextExtractionTask textExtractionTask, Continuation continuation) {
        super(2, continuation);
        this.f15186f = textExtractionTask;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new TextExtractionTaskExecutor$executeImmediately$1(this.f15186f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextExtractionTaskExecutor$executeImmediately$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [kotlin.jvm.functions.Function1, su.h] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f15185e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            Log.m6504d("TextExtractionTaskExecutor", "run execute");
            ?? r5 = this.f15186f.f15179a;
            this.f15185e = 1;
            if (r5.invoke(this) == enumC9174a) {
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
