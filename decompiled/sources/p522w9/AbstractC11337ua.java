package p522w9;

import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.C5777j0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import io.ktor.utils.p222io.InterfaceC5793k0;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.AbstractC6405j;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: w9.ua */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11337ua {
    /* JADX INFO: renamed from: a */
    public static final void m20579a(InterfaceC5753h0 interfaceC5753h0) {
        AbstractC6405j.m14278f(interfaceC5753h0, "<this>");
        ((C5743c0) interfaceC5753h0).mo13305b(new CancellationException("Channel has been cancelled"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m20580b(InterfaceC5753h0 interfaceC5753h0, InterfaceC5793k0 interfaceC5793k0, long j11, AbstractC9529c abstractC9529c) {
        C5777j0 c5777j0;
        if (abstractC9529c instanceof C5777j0) {
            c5777j0 = (C5777j0) abstractC9529c;
            int i11 = c5777j0.f26156s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5777j0.f26156s = i11 - Integer.MIN_VALUE;
            } else {
                c5777j0 = new C5777j0(abstractC9529c);
            }
        } else {
            c5777j0 = new C5777j0(abstractC9529c);
        }
        Object objM20566a = c5777j0.f26155f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c5777j0.f26156s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM20566a);
            c5777j0.f26154e = interfaceC5793k0;
            c5777j0.f26156s = 1;
            objM20566a = AbstractC11319ta.m20566a(interfaceC5753h0, interfaceC5793k0, j11, c5777j0);
            if (objM20566a == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC5793k0 = c5777j0.f26154e;
            AbstractC11267qe.m20542b(objM20566a);
        }
        long jLongValue = ((Number) objM20566a).longValue();
        AbstractC11355va.m20601a(interfaceC5793k0);
        return new Long(jLongValue);
    }
}
