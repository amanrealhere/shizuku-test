package com.samsung.android.aidrawing.imagen.batchtest;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.data.resultdto.GenerationImageDto;
import com.samsung.android.aidrawing.imagen.delegate.ControlNetDelegate;
import com.samsung.android.aidrawing.imagen.utils.BitmapSaveUtil;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$setAwaitForAllRequest$2$job$1", m18691f = "ControlNetTestManager.kt", m18692l = {226}, m18693m = "invokeSuspend", m18694v = 1)
final class ControlNetTestManager$setAwaitForAllRequest$2$job$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ long f9147H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ ControlNetTestManager f9148L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ String f9149M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ CopyOnWriteArrayList f9150Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ int f9151X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ CopyOnWriteArrayList f9152Y;

    /* JADX INFO: renamed from: e */
    public int f9153e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f9154f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Deferred f9155s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlNetTestManager$setAwaitForAllRequest$2$job$1(Deferred deferred, long j11, ControlNetTestManager controlNetTestManager, String str, CopyOnWriteArrayList copyOnWriteArrayList, int i11, CopyOnWriteArrayList copyOnWriteArrayList2, Continuation continuation) {
        super(2, continuation);
        this.f9155s = deferred;
        this.f9147H = j11;
        this.f9148L = controlNetTestManager;
        this.f9149M = str;
        this.f9150Q = copyOnWriteArrayList;
        this.f9151X = i11;
        this.f9152Y = copyOnWriteArrayList2;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ControlNetTestManager$setAwaitForAllRequest$2$job$1 controlNetTestManager$setAwaitForAllRequest$2$job$1 = new ControlNetTestManager$setAwaitForAllRequest$2$job$1(this.f9155s, this.f9147H, this.f9148L, this.f9149M, this.f9150Q, this.f9151X, this.f9152Y, continuation);
        controlNetTestManager$setAwaitForAllRequest$2$job$1.f9154f = obj;
        return controlNetTestManager$setAwaitForAllRequest$2$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ControlNetTestManager$setAwaitForAllRequest$2$job$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws IOException {
        ControlNetTestManager controlNetTestManager = this.f9148L;
        LoggerBase loggerBase = controlNetTestManager.f9053g;
        CoroutineScope coroutineScope = (CoroutineScope) this.f9154f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9153e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            this.f9154f = coroutineScope;
            this.f9153e = 1;
            obj = this.f9155s.mo2387x(this);
            if (obj == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        GenerationImageDto generationImageDto = (GenerationImageDto) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f9147H;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f9150Q;
        int i12 = this.f9151X;
        Object obj2 = copyOnWriteArrayList.get(i12);
        CopyOnWriteArrayList copyOnWriteArrayList2 = this.f9152Y;
        Object obj3 = copyOnWriteArrayList2.get(i12);
        StringBuilder sb2 = new StringBuilder("setAwaitForAllRequest : ");
        String str = this.f9149M;
        sb2.append(str);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(obj2);
        sb2.append(" ");
        sb2.append(obj3);
        loggerBase.m4850a(sb2.toString(), new Object[0]);
        if (generationImageDto != null) {
            BitmapSaveUtil bitmapSaveUtil = BitmapSaveUtil.f9316a;
            Object obj4 = copyOnWriteArrayList.get(i12);
            AbstractC6405j.m14277e(obj4, "get(...)");
            String[] strArr = {String.valueOf(jCurrentTimeMillis), obj4, String.valueOf(copyOnWriteArrayList2.get(i12))};
            bitmapSaveUtil.getClass();
            ControlNetDelegate.m4952a(controlNetTestManager.f9048b, generationImageDto, BitmapSaveUtil.m4981a(true, strArr), str, 8);
        } else {
            loggerBase.m4852c("setAwaitForAllRequest failed", new Object[0]);
        }
        return Unit.f28134a;
    }
}
