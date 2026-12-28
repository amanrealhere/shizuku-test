package com.samsung.android.aidrawing.imagen.logger;

import android.content.Context;
import com.samsung.android.aidrawing.widget.DebugToast;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.logger.ServerLogger$printEndLog$1", m18691f = "ServerLogger.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ServerLogger$printEndLog$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ServerLogger f9295e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f9296f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerLogger$printEndLog$1(ServerLogger serverLogger, long j11, Continuation continuation) {
        super(2, continuation);
        this.f9295e = serverLogger;
        this.f9296f = j11;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ServerLogger$printEndLog$1(this.f9295e, this.f9296f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ServerLogger$printEndLog$1 serverLogger$printEndLog$1 = (ServerLogger$printEndLog$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        serverLogger$printEndLog$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        DebugToast debugToast = DebugToast.f9881a;
        ServerLogger serverLogger = this.f9295e;
        Context context = serverLogger.f9291a;
        StringBuilder sbM19445k = AbstractC10177l0.m19445k("Delay from ", serverLogger.f9294d, " is ", this.f9296f);
        sbM19445k.append(" ms");
        String string = sbM19445k.toString();
        debugToast.getClass();
        DebugToast.m5176a(context, string);
        return Unit.f28134a;
    }
}
