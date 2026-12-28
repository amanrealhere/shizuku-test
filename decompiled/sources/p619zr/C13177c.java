package p619zr;

import a10.C0009b;
import as.C0770b;
import h50.InterfaceC5323a;
import java.io.Closeable;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import ls.C6834a;
import ms.AbstractC7305b;
import mu.AbstractC7332o;
import p021ay.C0873b1;
import p021ay.C0940y;
import p023b0.C0960d;
import p076cs.AbstractC3531e;
import p076cs.C3528b;
import p076cs.C3529c;
import p076cs.InterfaceC3530d;
import p077ct.C3540a;
import p077ct.C3548i;
import p086d7.C3951i;
import p131ey.C4382h0;
import p154fs.AbstractC4859j;
import p154fs.AbstractC4874t;
import p154fs.AbstractC4876v;
import p154fs.C4841a;
import p154fs.C4842a0;
import p154fs.C4845c;
import p154fs.C4846c0;
import p154fs.C4856h0;
import p154fs.C4872r;
import p154fs.C4878x;
import p267ks.C6431d;
import p267ks.C6433f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: zr.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C13177c implements CoroutineScope, Closeable {

    /* JADX INFO: renamed from: X */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f48398X = AtomicIntegerFieldUpdater.newUpdater(C13177c.class, "closed");

    /* JADX INFO: renamed from: H */
    public final C6834a f48399H;

    /* JADX INFO: renamed from: L */
    public final C3548i f48400L;

    /* JADX INFO: renamed from: M */
    public final C0009b f48401M;

    /* JADX INFO: renamed from: Q */
    public final C13179e f48402Q;

    /* JADX INFO: renamed from: a */
    public final InterfaceC3530d f48403a;

    /* JADX INFO: renamed from: b */
    public final boolean f48404b;

    /* JADX INFO: renamed from: c */
    public final C0873b1 f48405c;
    private volatile /* synthetic */ int closed;

    /* JADX INFO: renamed from: d */
    public final CoroutineContext f48406d;

    /* JADX INFO: renamed from: e */
    public final C6433f f48407e;

    /* JADX INFO: renamed from: f */
    public final C6834a f48408f;

    /* JADX INFO: renamed from: s */
    public final C6433f f48409s;

    public C13177c(InterfaceC3530d engine, C13179e c13179e) {
        AbstractC6405j.m14278f(engine, "engine");
        this.f48403a = engine;
        this.closed = 0;
        C0873b1 c0873b1 = new C0873b1((Job) engine.mo1514d().mo2090U(C0940y.f3999b));
        this.f48405c = c0873b1;
        this.f48406d = engine.mo1514d().mo2091j(c0873b1);
        this.f48407e = new C6433f(0, c13179e.f48418h);
        this.f48408f = new C6834a(1, c13179e.f48418h);
        C6433f c6433f = new C6433f(1, c13179e.f48418h);
        this.f48409s = c6433f;
        this.f48399H = new C6834a(0, c13179e.f48418h);
        this.f48400L = new C3548i();
        this.f48401M = new C0009b(28);
        C13179e c13179e2 = new C13179e();
        this.f48402Q = c13179e2;
        if (this.f48404b) {
            c0873b1.mo2405J(new C3528b(this));
        }
        Continuation continuation = null;
        c6433f.m12629f(C6433f.f28207o, new C3529c(this, (AbstractC3531e) engine, null));
        c6433f.m12629f(C6433f.f28208p, new C4382h0(this, continuation, 6));
        C4841a c4841a = C4846c0.f23211a;
        C13175a c13175a = C13175a.f48393e;
        c13179e2.m22664a(c4841a, c13175a);
        c13179e2.m22664a(C4845c.f23209a, c13175a);
        if (c13179e.f48416f) {
            c13179e2.f48413c.put("DefaultTransformers", C13175a.f48391c);
        }
        c13179e2.m22664a(C4856h0.f23235b, c13175a);
        C4841a c4841a2 = C4872r.f23273d;
        c13179e2.m22664a(c4841a2, c13175a);
        if (c13179e.f48415e) {
            c13179e2.m22664a(C4842a0.f23200a, c13175a);
        }
        c13179e2.f48415e = c13179e.f48415e;
        c13179e2.f48416f = c13179e.f48416f;
        c13179e2.f48417g = c13179e.f48417g;
        c13179e2.f48411a.putAll(c13179e.f48411a);
        c13179e2.f48412b.putAll(c13179e.f48412b);
        c13179e2.f48413c.putAll(c13179e.f48413c);
        if (c13179e.f48416f) {
            c13179e2.m22664a(C4878x.f23290d, c13175a);
        }
        C3540a c3540a = AbstractC4859j.f23242a;
        C0960d c0960d = new C0960d(17, c13179e2);
        InterfaceC5323a interfaceC5323a = AbstractC4874t.f23282a;
        c13179e2.m22664a(c4841a2, c0960d);
        Iterator it = c13179e2.f48411a.values().iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(this);
        }
        Iterator it2 = c13179e2.f48413c.values().iterator();
        while (it2.hasNext()) {
            ((Function1) it2.next()).invoke(this);
        }
        this.f48408f.m12629f(C6834a.f29766j, new C3951i(this, continuation, 7));
        this.f48404b = true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m22663a(C6431d c6431d, AbstractC9529c abstractC9529c) {
        C13176b c13176b;
        if (abstractC9529c instanceof C13176b) {
            c13176b = (C13176b) abstractC9529c;
            int i11 = c13176b.f48397s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c13176b.f48397s = i11 - Integer.MIN_VALUE;
            } else {
                c13176b = new C13176b(this, abstractC9529c);
            }
        } else {
            c13176b = new C13176b(this, abstractC9529c);
        }
        Object objM12624a = c13176b.f48395e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c13176b.f48397s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM12624a);
            this.f48401M.m26K(AbstractC7305b.f30882a);
            Object obj = c6431d.f28189d;
            c13176b.f48397s = 1;
            objM12624a = this.f48407e.m12624a(c6431d, obj, c13176b);
            if (objM12624a == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM12624a);
        }
        AbstractC6405j.m14276d(objM12624a, "null cannot be cast to non-null type io.ktor.client.call.HttpClientCall");
        return (C0770b) objM12624a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (f48398X.compareAndSet(this, 0, 1)) {
            C3548i c3548i = (C3548i) this.f48400L.m10775c(AbstractC4876v.f23284a);
            for (C3540a c3540a : AbstractC7332o.m15762v0(c3548i.m10776d().keySet())) {
                AbstractC6405j.m14276d(c3540a, "null cannot be cast to non-null type io.ktor.util.AttributeKey<kotlin.Any>");
                Object objM10775c = c3548i.m10775c(c3540a);
                if (objM10775c instanceof Closeable) {
                    ((Closeable) objM10775c).close();
                }
            }
            this.f48405c.m2335q0();
            if (this.f48404b) {
                this.f48403a.close();
            }
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        return this.f48406d;
    }

    public final String toString() {
        return "HttpClient[" + this.f48403a + ']';
    }
}
