package p078d;

import af.C0254l;
import androidx.fragment.app.C0421a1;
import io.ktor.client.engine.cio.AbstractC5727o;
import io.ktor.client.engine.cio.C5726n;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import io.ktor.utils.p222io.InterfaceC5793k0;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import ms.AbstractC7305b;
import p004a3.C0076d;
import p039c.C1248j;
import p450t0.InterfaceC9679t0;
import p508vs.C10794i;
import p508vs.C10795j;

/* JADX INFO: renamed from: d.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3620c extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19560b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19561c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f19562d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f19563e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f19564f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f19565s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3620c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i11) {
        super(1);
        this.f19560b = i11;
        this.f19561c = obj;
        this.f19562d = obj2;
        this.f19563e = obj3;
        this.f19564f = obj4;
        this.f19565s = obj5;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f19560b) {
            case 0:
                C3618a c3618a = (C3618a) this.f19561c;
                c3618a.f19557a = ((C1248j) this.f19562d).m2974d((String) this.f19563e, (C0421a1) this.f19564f, new C0254l(19, (InterfaceC9679t0) this.f19565s));
                return new C3619b(0, c3618a);
            default:
                Throwable th2 = (Throwable) obj;
                C10795j c10795j = (C10795j) this.f19565s;
                C5726n c5726n = (C5726n) this.f19564f;
                C0076d c0076d = c5726n.f25969e;
                Throwable thM15621b = th2 != null ? AbstractC7305b.m15621b(th2) : null;
                try {
                    ((C5743c0) ((InterfaceC5753h0) this.f19561c)).mo13305b(thM15621b == null ? new CancellationException("Channel has been cancelled") : thM15621b);
                    ((InterfaceC5793k0) this.f19562d).mo13305b(thM15621b);
                    ((C10794i) this.f19563e).f43085a.close();
                    break;
                } catch (Throwable th3) {
                    try {
                        AbstractC5727o.f25972a.mo12795a(th3);
                    } finally {
                        c0076d.m200G(c10795j);
                        C5726n.f25961Q.decrementAndGet(c5726n);
                    }
                    break;
                }
                return Unit.f28134a;
        }
    }
}
