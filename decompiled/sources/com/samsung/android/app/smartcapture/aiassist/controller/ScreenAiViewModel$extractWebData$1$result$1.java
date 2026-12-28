package com.samsung.android.app.smartcapture.aiassist.controller;

import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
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
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/app/smartcapture/baseutil/content/SmartClipDataExtractor$WebData;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel$extractWebData$1$result$1", m18691f = "ScreenAiViewModel.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ScreenAiViewModel$extractWebData$1$result$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Context f10634e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Rect f10635f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ IBinder f10636s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAiViewModel$extractWebData$1$result$1(Context context, Rect rect, IBinder iBinder, Continuation continuation) {
        super(2, continuation);
        this.f10634e = context;
        this.f10635f = rect;
        this.f10636s = iBinder;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenAiViewModel$extractWebData$1$result$1(this.f10634e, this.f10635f, this.f10636s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenAiViewModel$extractWebData$1$result$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        return SmartClipDataExtractor.m6260b(this.f10634e, this.f10635f, this.f10636s);
    }
}
