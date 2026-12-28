package p578y9;

import java.net.InetSocketAddress;
import java.nio.channels.SocketChannel;
import java.nio.channels.spi.SelectorProvider;
import kotlin.jvm.internal.AbstractC6405j;
import p508vs.AbstractC10796k;
import p508vs.C10793h;
import p508vs.C10795j;
import p508vs.C10800o;
import p508vs.C10803r;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import us.C10404d;

/* JADX INFO: renamed from: y9.cb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12343cb {
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: a */
    public static final Object m21873a(C10404d c10404d, C10795j address, C10803r c10803r, AbstractC9529c abstractC9529c) throws Throwable {
        C10793h c10793h;
        SocketChannel socketChannel;
        if (abstractC9529c instanceof C10793h) {
            c10793h = (C10793h) abstractC9529c;
            int i11 = c10793h.f43081H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c10793h.f43081H = i11 - Integer.MIN_VALUE;
            } else {
                c10793h = new C10793h(abstractC9529c);
            }
        } else {
            c10793h = new C10793h(abstractC9529c);
        }
        Object obj = c10793h.f43084s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c10793h.f43081H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            SelectorProvider selectorProvider = c10404d.f41653a;
            AbstractC6405j.m14278f(selectorProvider, "<this>");
            AbstractC6405j.m14278f(address, "address");
            SocketChannel connect$lambda$2 = selectorProvider.openSocketChannel();
            try {
                AbstractC6405j.m14277e(connect$lambda$2, "connect$lambda$2");
                AbstractC10796k.m20136a(connect$lambda$2, c10803r);
                AbstractC6405j.m14277e(connect$lambda$2, "connect$lambda$2");
                connect$lambda$2.configureBlocking(false);
                C10800o c10800o = new C10800o(connect$lambda$2, c10404d, c10803r);
                InetSocketAddress inetSocketAddress = address.f43088a;
                c10793h.f43082e = connect$lambda$2;
                c10793h.f43083f = c10800o;
                c10793h.f43081H = 1;
                return c10800o.m20139x(inetSocketAddress, c10793h) == enumC9174a ? enumC9174a : c10800o;
            } catch (Throwable th2) {
                th = th2;
                socketChannel = connect$lambda$2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C10800o c10800o2 = c10793h.f43083f;
            socketChannel = c10793h.f43082e;
            try {
                AbstractC11267qe.m20542b(obj);
                return c10800o2;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        socketChannel.close();
        throw th;
    }
}
