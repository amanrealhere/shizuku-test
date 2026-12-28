package p508vs;

import io.ktor.utils.p222io.C5743c0;
import java.nio.channels.SocketChannel;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import kotlinx.coroutines.C6425d;
import p021ay.AbstractC0899k0;
import p021ay.C0868a0;
import p040c0.C1277g;
import p522w9.AbstractC11373wa;
import p545x9.AbstractC11960z6;
import us.C10404d;

/* JADX INFO: renamed from: vs.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C10797l extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f43090b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10800o f43091c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5743c0 f43092d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10797l(C10800o c10800o, C5743c0 c5743c0, int i11) {
        super(0);
        this.f43090b = i11;
        this.f43091c = c10800o;
        this.f43092d = c5743c0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f43090b) {
            case 0:
                C10800o c10800o = this.f43091c;
                C10404d selector = c10800o.f43101e;
                SocketChannel nioChannel = c10800o.f43100Q;
                C10803r c10803r = c10800o.f43102f;
                AbstractC6405j.m14278f(nioChannel, "nioChannel");
                AbstractC6405j.m14278f(selector, "selector");
                C6425d c6425d = AbstractC0899k0.f3949b;
                C0868a0 c0868a0 = new C0868a0("cio-from-nio-reader");
                c6425d.getClass();
                CoroutineContext coroutineContext = AbstractC11960z6.m21366c(c0868a0, c6425d);
                C5743c0 c5743c0 = this.f43092d;
                C10790e c10790e = new C10790e(c10800o, c10803r, c5743c0, nioChannel, selector, null);
                AbstractC6405j.m14278f(coroutineContext, "coroutineContext");
                return AbstractC11373wa.m20613a(c10800o, coroutineContext, c5743c0, false, c10790e);
            default:
                C10800o c10800o2 = this.f43091c;
                SocketChannel nioChannel2 = c10800o2.f43100Q;
                C10404d selector2 = c10800o2.f43101e;
                C10803r c10803r2 = c10800o2.f43102f;
                AbstractC6405j.m14278f(nioChannel2, "nioChannel");
                AbstractC6405j.m14278f(selector2, "selector");
                C6425d c6425d2 = AbstractC0899k0.f3949b;
                C0868a0 c0868a1 = new C0868a0("cio-to-nio-writer");
                c6425d2.getClass();
                CoroutineContext coroutineContext2 = AbstractC11960z6.m21366c(c0868a1, c6425d2);
                C5743c0 c5743c1 = this.f43092d;
                C1277g c1277g = new C1277g(c10800o2, c5743c1, nioChannel2, c10803r2, selector2, null, 4);
                AbstractC6405j.m14278f(coroutineContext2, "coroutineContext");
                return AbstractC11373wa.m20613a(c10800o2, coroutineContext2, c5743c1, false, c1277g);
        }
    }
}
