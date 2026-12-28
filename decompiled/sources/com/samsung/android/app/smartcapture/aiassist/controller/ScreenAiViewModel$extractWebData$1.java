package com.samsung.android.app.smartcapture.aiassist.controller;

import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import com.samsung.android.app.smartcapture.aiassist.controller.state.WebDataState;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p131ey.C4410q1;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel$extractWebData$1", m18691f = "ScreenAiViewModel.kt", m18692l = {523, 527}, m18693m = "invokeSuspend", m18694v = 1)
final class ScreenAiViewModel$extractWebData$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Rect f10629H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ IBinder f10630L;

    /* JADX INFO: renamed from: e */
    public int f10631e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ScreenAiViewModel f10632f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Context f10633s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAiViewModel$extractWebData$1(ScreenAiViewModel screenAiViewModel, Context context, Rect rect, IBinder iBinder, Continuation continuation) {
        super(2, continuation);
        this.f10632f = screenAiViewModel;
        this.f10633s = context;
        this.f10629H = rect;
        this.f10630L = iBinder;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenAiViewModel$extractWebData$1(this.f10632f, this.f10633s, this.f10629H, this.f10630L, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenAiViewModel$extractWebData$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (r10 == r1) goto L19;
     */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C4410q1 c4410q1 = this.f10632f.f10555Q;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f10631e;
        try {
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                this.f10631e = 1;
                if (AbstractC0878d0.m2373o(1000L, this) != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i11 == 1) {
                AbstractC11267qe.m20542b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            SmartClipDataExtractor.WebData webData = (SmartClipDataExtractor.WebData) obj;
            if (webData == null) {
                throw new Exception("web data is null");
            }
            WebDataState.Success success = new WebDataState.Success(webData);
            c4410q1.getClass();
            c4410q1.m11857m(null, success);
            Log.m6504d("ScreenAiViewModel", "web data extraction : complete");
            return Unit.f28134a;
            c4410q1.setValue(WebDataState.Loading.f11832a);
            Log.m6504d("ScreenAiViewModel", "web data extraction : start");
            C6237f c6237f = AbstractC0899k0.f3948a;
            ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
            ScreenAiViewModel$extractWebData$1$result$1 screenAiViewModel$extractWebData$1$result$1 = new ScreenAiViewModel$extractWebData$1$result$1(this.f10633s, this.f10629H, this.f10630L, null);
            this.f10631e = 2;
            obj = AbstractC0878d0.m2355M(executorC6236e, screenAiViewModel$extractWebData$1$result$1, this);
        } catch (Exception e2) {
            WebDataState.Error error = new WebDataState.Error(e2);
            c4410q1.getClass();
            c4410q1.m11857m(null, error);
            Log.m6502b("ScreenAiViewModel", "web data extraction : failed : " + e2.getMessage());
        }
    }
}
