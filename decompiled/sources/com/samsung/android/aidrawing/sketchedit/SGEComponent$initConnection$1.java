package com.samsung.android.aidrawing.sketchedit;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.lvmmanager.p065ai.direct.SCSConfiguration;
import com.samsung.android.lvmmanager.p065ai.type.ClientInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.sketchedit.SGEComponent$initConnection$1", m18691f = "SGEComponent.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class SGEComponent$initConnection$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ SGEComponent f9497e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SGEComponent$initConnection$1(SGEComponent sGEComponent, Continuation continuation) {
        super(2, continuation);
        this.f9497e = sGEComponent;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new SGEComponent$initConnection$1(this.f9497e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SGEComponent$initConnection$1 sGEComponent$initConnection$1 = (SGEComponent$initConnection$1) create((Unit) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        sGEComponent$initConnection$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        SGEComponent sGEComponent = this.f9497e;
        LoggerBase loggerBase = sGEComponent.f9485d;
        loggerBase.m4853d("initConnection()++", new Object[0]);
        SCSConfiguration.getInstance().setConfigServer(sGEComponent.f9492k, 443);
        SCSConfiguration sCSConfiguration = SCSConfiguration.getInstance();
        DrawingActivity drawingActivity = sGEComponent.f8397a;
        ClientInfo clientInfo = sGEComponent.f9486e;
        if (clientInfo == null) {
            AbstractC6405j.m14283k("clientInfo");
            throw null;
        }
        sCSConfiguration.updateEndpoint(drawingActivity, clientInfo, false, false);
        loggerBase.m4853d("initConnection()--", new Object[0]);
        return Unit.f28134a;
    }
}
