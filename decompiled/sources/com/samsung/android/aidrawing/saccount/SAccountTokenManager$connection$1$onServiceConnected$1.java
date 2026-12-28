package com.samsung.android.aidrawing.saccount;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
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
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.saccount.SAccountTokenManager$connection$1$onServiceConnected$1", m18691f = "SAccountTokenManager.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class SAccountTokenManager$connection$1$onServiceConnected$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ IBinder f9410e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SAccountTokenManager$connection$1$onServiceConnected$1(IBinder iBinder, Continuation continuation) {
        super(2, continuation);
        this.f9410e = iBinder;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new SAccountTokenManager$connection$1$onServiceConnected$1(this.f9410e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws IOException {
        SAccountTokenManager$connection$1$onServiceConnected$1 sAccountTokenManager$connection$1$onServiceConnected$1 = (SAccountTokenManager$connection$1$onServiceConnected$1) create((Unit) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        sAccountTokenManager$connection$1$onServiceConnected$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws IOException {
        InterfaceC5420e interfaceC5420e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        SAccountTokenManager sAccountTokenManager = SAccountTokenManager.f9392a;
        int i11 = AbstractBinderC5419d.f25107g;
        IBinder iBinder = this.f9410e;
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
        SAccountTokenManager.f9403l = interfaceC5420e;
        SAccountTokenManager.f9402k = new SAccountTokenManager.SACallback();
        LoggerBase loggerBase = SAccountTokenManager.f9393b;
        loggerBase.m4853d("onServiceConnected.", new Object[0]);
        SAccountTokenManager sAccountTokenManager2 = SAccountTokenManager.f9392a;
        sAccountTokenManager2.getClass();
        InterfaceC5420e interfaceC5420e2 = SAccountTokenManager.f9403l;
        if (interfaceC5420e2 != null) {
            try {
                Context context = SAccountTokenManager.f9401j;
                C5418c c5418c2 = (C5418c) interfaceC5420e2;
                String strM12960m = c5418c2.m12960m("voeocpsgfr", context != null ? context.getPackageName() : null, SAccountTokenManager.f9402k);
                SAccountTokenManager.f9404m = strM12960m;
                if (strM12960m != null) {
                    loggerBase.m4853d("registerCallback success", new Object[0]);
                } else {
                    Context context2 = SAccountTokenManager.f9401j;
                    String strM12960m2 = c5418c2.m12960m("voeocpsgfr", context2 != null ? context2.getPackageName() : null, SAccountTokenManager.f9402k);
                    SAccountTokenManager.f9404m = strM12960m2;
                    if (strM12960m2 != null) {
                        loggerBase.m4853d("registerCallback retry success", new Object[0]);
                    } else {
                        loggerBase.m4852c("register callback fail, need check logs", new Object[0]);
                    }
                }
                SAccountTokenManager.m4997a(sAccountTokenManager2, SAccountTokenManager.f9394c);
            } catch (Exception e2) {
                loggerBase.m4851b(e2, "fail to register callback because of remoteException.", new Object[0]);
            }
            return Unit.f28134a;
        }
        loggerBase.m4852c("fail to register callback : service is null", new Object[0]);
        SAccountTokenManager.f9393b.m4850a("fail to register callback. service=" + SAccountTokenManager.f9403l + ", callback=" + SAccountTokenManager.f9402k, new Object[0]);
        Function0 function0 = SAccountTokenManager.f9405n;
        if (function0 != null) {
            function0.invoke();
        }
        SAccountTokenManager.f9392a.getClass();
        SAccountTokenManager.m5007k();
        return Unit.f28134a;
    }
}
