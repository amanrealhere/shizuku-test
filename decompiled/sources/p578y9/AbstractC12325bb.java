package p578y9;

import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5745d0;
import java.nio.channels.ReadableByteChannel;
import kotlin.jvm.internal.C6413r;
import p077ct.C3542c;
import p508vs.C10791f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: y9.bb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12325bb {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m21856a(InterfaceC5745d0 interfaceC5745d0, ReadableByteChannel readableByteChannel, AbstractC9529c abstractC9529c) {
        C10791f c10791f;
        C6413r c6413r;
        if (abstractC9529c instanceof C10791f) {
            c10791f = (C10791f) abstractC9529c;
            int i11 = c10791f.f43065s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c10791f.f43065s = i11 - Integer.MIN_VALUE;
            } else {
                c10791f = new C10791f(abstractC9529c);
            }
        } else {
            c10791f = new C10791f(abstractC9529c);
        }
        Object obj = c10791f.f43064f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c10791f.f43065s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C6413r c6413r2 = new C6413r();
            C3542c c3542c = new C3542c(28, c6413r2, readableByteChannel);
            c10791f.f43063e = c6413r2;
            c10791f.f43065s = 1;
            C5743c0 c5743c0 = (C5743c0) interfaceC5745d0;
            c5743c0.getClass();
            if (C5743c0.m13273h0(c5743c0, 1, c3542c, c10791f) == enumC9174a) {
                return enumC9174a;
            }
            c6413r = c6413r2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6413r = c10791f.f43063e;
            AbstractC11267qe.m20542b(obj);
        }
        return new Integer(c6413r.f28153a);
    }
}
