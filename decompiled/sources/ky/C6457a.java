package ky;

import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;
import p005a4.RunnableC0089a;
import p021ay.AbstractC0878d0;

/* JADX INFO: renamed from: ky.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6457a extends AbstractC6403h implements Function3 {

    /* JADX INFO: renamed from: a */
    public static final C6457a f28244a = new C6457a(3, C6458b.class, ScpmApiContract.Method.REGISTER, "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C6458b c6458b = (C6458b) obj;
        InterfaceC6462f interfaceC6462f = (InterfaceC6462f) obj2;
        long j11 = c6458b.f28245a;
        Unit unit = Unit.f28134a;
        if (j11 <= 0) {
            ((C6461e) interfaceC6462f).f28264e = unit;
            return unit;
        }
        RunnableC0089a runnableC0089a = new RunnableC0089a(18, interfaceC6462f, c6458b);
        AbstractC6405j.m14276d(interfaceC6462f, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        C6461e c6461e = (C6461e) interfaceC6462f;
        CoroutineContext coroutineContext = c6461e.f28260a;
        c6461e.f28262c = AbstractC0878d0.m2377s(coroutineContext).mo2394s(j11, runnableC0089a, coroutineContext);
        return unit;
    }
}
