package com.samsung.android.app.smartcapture.screenrecorder.partial;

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

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.screenrecorder.partial.PartialRecordingController$startRecordingIndicatorBlink$1", m18691f = "PartialRecordingController.kt", m18692l = {460, 463}, m18693m = "invokeSuspend", m18694v = 1)
final class PartialRecordingController$startRecordingIndicatorBlink$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f14025e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f14026f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ PartialRecordingController f14027s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartialRecordingController$startRecordingIndicatorBlink$1(PartialRecordingController partialRecordingController, Continuation continuation) {
        super(2, continuation);
        this.f14027s = partialRecordingController;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        PartialRecordingController$startRecordingIndicatorBlink$1 partialRecordingController$startRecordingIndicatorBlink$1 = new PartialRecordingController$startRecordingIndicatorBlink$1(this.f14027s, continuation);
        partialRecordingController$startRecordingIndicatorBlink$1.f14026f = obj;
        return partialRecordingController$startRecordingIndicatorBlink$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PartialRecordingController$startRecordingIndicatorBlink$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        if (p021ay.AbstractC0878d0.m2373o(1000, r9) == r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
    
        if (p021ay.AbstractC0878d0.m2373o(500, r9) == r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0059 -> B:23:0x005c). Please report as a decompilation issue!!! */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.f14026f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f14025e;
        PartialRecordingController partialRecordingController = this.f14027s;
        if (i11 != 0) {
            if (i11 == 1) {
                AbstractC11267qe.m20542b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            PartialResizableCropView partialResizableCropViewM7053b = partialRecordingController.m7053b();
            partialResizableCropViewM7053b.setRecordingIndicatorAlpha(partialResizableCropViewM7053b.f14041L.getAlpha() == 0.0f ? 1.0f : 0.0f);
            if (AbstractC0878d0.m2384z(coroutineScope)) {
                return Unit.f28134a;
            }
            this.f14026f = coroutineScope;
            this.f14025e = 2;
        } else {
            AbstractC11267qe.m20542b(obj);
            this.f14026f = coroutineScope;
            this.f14025e = 1;
        }
        PartialResizableCropView partialResizableCropViewM7053b2 = partialRecordingController.m7053b();
        partialResizableCropViewM7053b2.setRecordingIndicatorAlpha(partialResizableCropViewM7053b2.f14041L.getAlpha() == 0.0f ? 1.0f : 0.0f);
        if (AbstractC0878d0.m2384z(coroutineScope)) {
            return Unit.f28134a;
        }
        this.f14026f = coroutineScope;
        this.f14025e = 2;
    }
}
