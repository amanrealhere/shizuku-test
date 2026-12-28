package p578y9;

import androidx.datastore.preferences.protobuf.C0374l;
import io.ktor.utils.p222io.C5743c0;
import kotlin.coroutines.CoroutineContext;
import p010a9.C0179d;
import p106dy.C4071t;
import p508vs.InterfaceC10798m;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import ws.C11478h0;
import ws.C11480i0;
import ws.C11510x0;

/* JADX INFO: renamed from: y9.hc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12434hc {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m21948a(InterfaceC10798m interfaceC10798m, C5743c0 c5743c0, C5743c0 c5743c1, C0179d c0179d, CoroutineContext coroutineContext, AbstractC9529c abstractC9529c) throws C0374l {
        C11480i0 c11480i0;
        InterfaceC10798m interfaceC10798m2;
        C11478h0 c11478h0;
        if (abstractC9529c instanceof C11480i0) {
            c11480i0 = (C11480i0) abstractC9529c;
            int i11 = c11480i0.f44464L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c11480i0.f44464L = i11 - Integer.MIN_VALUE;
            } else {
                c11480i0 = new C11480i0(abstractC9529c);
            }
        } else {
            c11480i0 = new C11480i0(abstractC9529c);
        }
        Object obj = c11480i0.f44463H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c11480i0.f44464L;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                C11478h0 c11478h1 = new C11478h0(c5743c0, c5743c1, c0179d, coroutineContext);
                c11480i0.f44465e = interfaceC10798m;
                c11480i0.f44466f = coroutineContext;
                c11480i0.f44467s = c11478h1;
                c11480i0.f44464L = 1;
                if (c11478h1.m20709f(c11480i0) == enumC9174a) {
                    return enumC9174a;
                }
                interfaceC10798m2 = interfaceC10798m;
                c11478h0 = c11478h1;
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c11478h0 = c11480i0.f44467s;
                coroutineContext = c11480i0.f44466f;
                interfaceC10798m2 = c11480i0.f44465e;
                AbstractC11267qe.m20542b(obj);
            }
            return new C11510x0(c11478h0.f44461s, c11478h0.f44453H, interfaceC10798m2, coroutineContext);
        } catch (C4071t e2) {
            throw new C0374l("Negotiation failed due to EOS", e2);
        }
    }
}
