package com.samsung.android.app.smartcapture.aiassist.setting;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p194he.AbstractBinderC5419d;
import p194he.C5418c;
import p194he.InterfaceC5420e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.setting.AiSelectSATokenManager$connection$1$onServiceConnected$1", m18691f = "AiSelectSATokenManager.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class AiSelectSATokenManager$connection$1$onServiceConnected$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ IBinder f12229e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSelectSATokenManager$connection$1$onServiceConnected$1(IBinder iBinder, Continuation continuation) {
        super(2, continuation);
        this.f12229e = iBinder;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new AiSelectSATokenManager$connection$1$onServiceConnected$1(this.f12229e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws IOException {
        AiSelectSATokenManager$connection$1$onServiceConnected$1 aiSelectSATokenManager$connection$1$onServiceConnected$1 = (AiSelectSATokenManager$connection$1$onServiceConnected$1) create((Unit) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        aiSelectSATokenManager$connection$1$onServiceConnected$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws IOException {
        InterfaceC5420e interfaceC5420e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        AiSelectSATokenManager aiSelectSATokenManager = AiSelectSATokenManager.f12216a;
        int i11 = AbstractBinderC5419d.f25107g;
        IBinder iBinder = this.f12229e;
        if (iBinder == null) {
            interfaceC5420e = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.msc.sa.aidl.ISAService");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC5420e)) {
                C5418c c5418c = new C5418c();
                c5418c.f25106g = iBinder;
                interfaceC5420e = c5418c;
            } else {
                interfaceC5420e = (InterfaceC5420e) iInterfaceQueryLocalInterface;
            }
        }
        AiSelectSATokenManager.f12226k = interfaceC5420e;
        AiSelectSATokenManager.f12225j = new AiSelectSATokenManager.SACallback();
        LoggerBase loggerBase = AiSelectSATokenManager.f12217b;
        loggerBase.mo6511c("onServiceConnected.", new Object[0]);
        AiSelectSATokenManager aiSelectSATokenManager2 = AiSelectSATokenManager.f12216a;
        aiSelectSATokenManager2.getClass();
        InterfaceC5420e interfaceC5420e2 = AiSelectSATokenManager.f12226k;
        if (interfaceC5420e2 != null) {
            try {
                Context context = AiSelectSATokenManager.f12224i;
                C5418c c5418c2 = (C5418c) interfaceC5420e2;
                String strM12960m = c5418c2.m12960m("rztysiq7d3", context != null ? context.getPackageName() : null, AiSelectSATokenManager.f12225j);
                AiSelectSATokenManager.f12227l = strM12960m;
                if (strM12960m != null) {
                    loggerBase.mo6511c("registerCallback success", new Object[0]);
                } else {
                    Context context2 = AiSelectSATokenManager.f12224i;
                    String strM12960m2 = c5418c2.m12960m("rztysiq7d3", context2 != null ? context2.getPackageName() : null, AiSelectSATokenManager.f12225j);
                    AiSelectSATokenManager.f12227l = strM12960m2;
                    if (strM12960m2 != null) {
                        loggerBase.mo6511c("registerCallback retry success", new Object[0]);
                    } else {
                        loggerBase.mo6510b("register callback fail, need check logs", new Object[0]);
                    }
                }
                AiSelectSATokenManager.m6030a(aiSelectSATokenManager2, AiSelectSATokenManager.f12218c);
            } catch (Exception e2) {
                loggerBase.m6515e(e2, "fail to register callback because of remoteException.", new Object[0]);
            }
            return Unit.f28134a;
        }
        loggerBase.mo6510b("fail to register callback : service is null", new Object[0]);
        AiSelectSATokenManager.f12217b.m6514d("fail to register callback. service=" + AiSelectSATokenManager.f12226k + ", callback=" + AiSelectSATokenManager.f12225j, new Object[0]);
        AiSelectSATokenManager aiSelectSATokenManager3 = AiSelectSATokenManager.f12216a;
        AiSelectSATokenManager.f12216a.getClass();
        AiSelectSATokenManager.m6038i();
        return Unit.f28134a;
    }
}
