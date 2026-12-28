package com.samsung.android.app.smartcapture.screenshot.textextraction;

import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.ocr.MOCRLang;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.screenshot.textextraction.TextExtractionTaskExecutor$executeAfterPrevious$1", m18691f = "TextExtractionTaskExecutor.kt", m18692l = {MOCRLang.RUSSIAN, MOCRLang.UKRAINIAN}, m18693m = "invokeSuspend", m18694v = 1)
final class TextExtractionTaskExecutor$executeAfterPrevious$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f15182e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ TextExtractionTaskExecutor.TextExtractionTask f15183f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Job f15184s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextExtractionTaskExecutor$executeAfterPrevious$1(TextExtractionTaskExecutor.TextExtractionTask textExtractionTask, Job job, Continuation continuation) {
        super(2, continuation);
        this.f15183f = textExtractionTask;
        this.f15184s = job;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new TextExtractionTaskExecutor$executeAfterPrevious$1(this.f15183f, this.f15184s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextExtractionTaskExecutor$executeAfterPrevious$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        if (r6.invoke(r5) == r0) goto L17;
     */
    /* JADX WARN: Type inference failed for: r6v5, types: [kotlin.jvm.functions.Function1, su.h] */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f15182e;
        TextExtractionTaskExecutor.TextExtractionTask textExtractionTask = this.f15183f;
        if (i11 != 0) {
            if (i11 == 1) {
                AbstractC11267qe.m20542b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            return Unit.f28134a;
        }
        AbstractC11267qe.m20542b(obj);
        TextExtractionTaskExecutor.f15177c.set(textExtractionTask);
        Job job = this.f15184s;
        if (job != null) {
            this.f15182e = 1;
            if (job.mo2426l(this) != enumC9174a) {
            }
        }
        return enumC9174a;
        Log.m6504d("TextExtractionTaskExecutor", "run execute (after previous)");
        ?? r11 = textExtractionTask.f15179a;
        this.f15182e = 2;
    }
}
