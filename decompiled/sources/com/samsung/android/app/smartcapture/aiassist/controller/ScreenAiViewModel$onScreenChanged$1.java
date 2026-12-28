package com.samsung.android.app.smartcapture.aiassist.controller;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.ocr.MOCRLang;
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
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel$onScreenChanged$1", m18691f = "ScreenAiViewModel.kt", m18692l = {MOCRLang.THAI}, m18693m = "invokeSuspend", m18694v = 1)
final class ScreenAiViewModel$onScreenChanged$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Bitmap f10647H;

    /* JADX INFO: renamed from: e */
    public int f10648e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ScreenAiViewModel f10649f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Context f10650s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAiViewModel$onScreenChanged$1(ScreenAiViewModel screenAiViewModel, Context context, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f10649f = screenAiViewModel;
        this.f10650s = context;
        this.f10647H = bitmap;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenAiViewModel$onScreenChanged$1(this.f10649f, this.f10650s, this.f10647H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenAiViewModel$onScreenChanged$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f10648e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            Log.m6504d("ScreenAiViewModel", "onScreenChanged");
            int i12 = ScreenAiViewModel.f10551h2;
            ScreenAiViewModel screenAiViewModel = this.f10649f;
            screenAiViewModel.m5645t();
            this.f10648e = 1;
            if (ScreenAiViewModel.m5631f(screenAiViewModel, this.f10650s, this.f10647H, this) == enumC9174a) {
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
