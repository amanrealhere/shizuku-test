package p430rr;

import androidx.fragment.app.C0468m0;
import aq.C0726b0;
import cz.C3590c0;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import p016an.C0275a;
import p306m8.C7238b;
import p359ow.C8055d;
import p403qr.AbstractC8618d;
import p403qr.C8606a;
import p403qr.C8607a0;
import p403qr.C8619d0;
import p403qr.C8628g0;
import p403qr.C8648n;
import p403qr.C8668t1;
import p403qr.C8672v;
import p403qr.EnumC8614c;
import p403qr.EnumC8645m;
import p403qr.EnumC8665s1;
import p403qr.ExecutorC8686z1;
import p403qr.InterfaceC8625f0;
import p403qr.InterfaceC8629g1;
import p403qr.InterfaceC8655p0;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;
import p609zb.C13083j;
import p609zb.InterfaceC13084k;
import q00.C8473c;

/* JADX INFO: renamed from: rr.w1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9127w1 implements InterfaceC8625f0 {

    /* JADX INFO: renamed from: A */
    public final C9076o5 f37893A;

    /* JADX INFO: renamed from: B */
    public final String f37894B;

    /* JADX INFO: renamed from: a */
    public final C8628g0 f37895a;

    /* JADX INFO: renamed from: b */
    public final String f37896b;

    /* JADX INFO: renamed from: c */
    public final C9035j f37897c;

    /* JADX INFO: renamed from: d */
    public final C8473c f37898d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC8980b0 f37899e;

    /* JADX INFO: renamed from: f */
    public final ScheduledExecutorService f37900f;

    /* JADX INFO: renamed from: g */
    public final C8619d0 f37901g;

    /* JADX INFO: renamed from: h */
    public final C0726b0 f37902h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC8629g1 f37903i;

    /* JADX INFO: renamed from: j */
    public final AbstractC8618d f37904j;

    /* JADX INFO: renamed from: k */
    public final boolean f37905k;

    /* JADX INFO: renamed from: l */
    public final List f37906l;

    /* JADX INFO: renamed from: m */
    public final ExecutorC8686z1 f37907m;

    /* JADX INFO: renamed from: n */
    public final C3590c0 f37908n;

    /* JADX INFO: renamed from: o */
    public volatile List f37909o;

    /* JADX INFO: renamed from: p */
    public C9126w0 f37910p;

    /* JADX INFO: renamed from: q */
    public final C13083j f37911q;

    /* JADX INFO: renamed from: r */
    public C8473c f37912r;

    /* JADX INFO: renamed from: s */
    public C8473c f37913s;

    /* JADX INFO: renamed from: t */
    public InterfaceC8997d3 f37914t;

    /* JADX INFO: renamed from: w */
    public C9107t1 f37917w;

    /* JADX INFO: renamed from: x */
    public volatile C9107t1 f37918x;

    /* JADX INFO: renamed from: z */
    public C8668t1 f37920z;

    /* JADX INFO: renamed from: u */
    public final ArrayList f37915u = new ArrayList();

    /* JADX INFO: renamed from: v */
    public final C9079p1 f37916v = new C9079p1(this, 0);

    /* JADX INFO: renamed from: y */
    public volatile C8648n f37919y = C8648n.m17816a(EnumC8645m.IDLE);

    public C9127w1(C7238b c7238b, String str, C9035j c9035j, C9049l c9049l, ScheduledExecutorService scheduledExecutorService, InterfaceC13084k interfaceC13084k, ExecutorC8686z1 executorC8686z1, C8473c c8473c, C8619d0 c8619d0, C0726b0 c0726b0, C9084q c9084q, C8628g0 c8628g0, AbstractC8618d abstractC8618d, ArrayList arrayList, String str2, C8055d c8055d) {
        List list = (List) c7238b.f30697b;
        AbstractC12580pf.m22112i(list, "addressGroups");
        AbstractC12580pf.m22108e(!list.isEmpty(), "addressGroups is empty");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC12580pf.m22112i(it.next(), "addressGroups contains null entry");
        }
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.f37909o = listUnmodifiableList;
        C3590c0 c3590c0 = new C3590c0();
        c3590c0.f19439c = listUnmodifiableList;
        this.f37908n = c3590c0;
        this.f37896b = str;
        this.f37897c = c9035j;
        this.f37899e = c9049l;
        this.f37900f = scheduledExecutorService;
        this.f37911q = (C13083j) interfaceC13084k.get();
        this.f37907m = executorC8686z1;
        this.f37903i = c8055d;
        this.f37898d = c8473c;
        this.f37901g = c8619d0;
        this.f37902h = c0726b0;
        AbstractC12580pf.m22112i(c9084q, "channelTracer");
        AbstractC12580pf.m22112i(c8628g0, "logId");
        this.f37895a = c8628g0;
        AbstractC12580pf.m22112i(abstractC8618d, "channelLogger");
        this.f37904j = abstractC8618d;
        this.f37906l = arrayList;
        this.f37905k = ((Boolean) c7238b.m15569v(AbstractC8618d.f36340f)).booleanValue();
        this.f37894B = str2;
        this.f37893A = new C9076o5(c8055d);
    }

    /* JADX INFO: renamed from: f */
    public static void m18439f(C9127w1 c9127w1, EnumC8645m enumC8645m) {
        c9127w1.f37907m.m17848d();
        c9127w1.m18442h(C8648n.m17816a(enumC8645m));
    }

    /* JADX INFO: renamed from: g */
    public static void m18440g(C9127w1 c9127w1) {
        SocketAddress socketAddress;
        C8607a0 c8607a0;
        C3590c0 c3590c0 = c9127w1.f37908n;
        ExecutorC8686z1 executorC8686z1 = c9127w1.f37907m;
        executorC8686z1.m17848d();
        AbstractC12580pf.m22117n("Should have no reconnectTask scheduled", c9127w1.f37912r == null);
        if (c3590c0.f19437a == 0 && c3590c0.f19438b == 0) {
            C13083j c13083j = c9127w1.f37911q;
            c13083j.f48262a = false;
            c13083j.m22560b();
        }
        SocketAddress socketAddress2 = (SocketAddress) ((C8672v) ((List) c3590c0.f19439c).get(c3590c0.f19437a)).f36469a.get(c3590c0.f19438b);
        if (socketAddress2 instanceof C8607a0) {
            c8607a0 = (C8607a0) socketAddress2;
            socketAddress = c8607a0.f36294b;
        } else {
            socketAddress = socketAddress2;
            c8607a0 = null;
        }
        C8606a c8606aM10822a = c3590c0.m10822a();
        String str = (String) c8606aM10822a.f36291a.get(C8672v.f36465d);
        C8973a0 c8973a0 = new C8973a0();
        c8973a0.f37299a = "unknown-authority";
        c8973a0.f37300b = C8606a.f36290b;
        if (str == null) {
            str = c9127w1.f37896b;
        }
        AbstractC12580pf.m22112i(str, "authority");
        c8973a0.f37299a = str;
        c8973a0.f37300b = c8606aM10822a;
        AbstractC12580pf.m22112i(c9127w1.f37903i, "metricRecorder");
        c8973a0.f37301c = c8607a0;
        C9121v1 c9121v1 = new C9121v1();
        c9121v1.f37802j = c9127w1.f37895a;
        C9107t1 c9107t1 = new C9107t1(c9127w1.f37899e.mo18265S(socketAddress, c8973a0, c9121v1), c9127w1.f37902h);
        c9121v1.f37802j = c9107t1.mo17721e();
        c9127w1.f37917w = c9107t1;
        c9127w1.f37915u.add(c9107t1);
        Runnable runnableMo18268d = c9107t1.mo18268d(new C0275a(c9127w1, c9107t1));
        if (runnableMo18268d != null) {
            executorC8686z1.m17846b(runnableMo18268d);
        }
        c9127w1.f37904j.mo17718v(EnumC8614c.INFO, "Started transport {0}", c9121v1.f37802j);
    }

    /* JADX INFO: renamed from: i */
    public static String m18441i(C8668t1 c8668t1) {
        StringBuilder sb2 = new StringBuilder();
        EnumC8665s1 enumC8665s1 = c8668t1.f36460a;
        Throwable th2 = c8668t1.f36462c;
        sb2.append(enumC8665s1);
        String str = c8668t1.f36461b;
        if (str != null) {
            AbstractC10177l0.m19458x(sb2, "(", str, ")");
        }
        if (th2 != null) {
            sb2.append("[");
            sb2.append(th2);
            sb2.append("]");
        }
        return sb2.toString();
    }

    @Override // p403qr.InterfaceC8625f0
    /* JADX INFO: renamed from: e */
    public final C8628g0 mo17721e() {
        return this.f37895a;
    }

    /* JADX INFO: renamed from: h */
    public final void m18442h(C8648n c8648n) {
        this.f37907m.m17848d();
        if (this.f37919y.f36413a != c8648n.f36413a) {
            AbstractC12580pf.m22116m("Cannot transition out of SHUTDOWN to %s", c8648n.f36413a, this.f37919y.f36413a != EnumC8645m.SHUTDOWN);
            if (this.f37905k && c8648n.f36413a == EnumC8645m.TRANSIENT_FAILURE) {
                this.f37919y = C8648n.m17816a(EnumC8645m.IDLE);
            } else {
                this.f37919y = c8648n;
            }
            ((InterfaceC8655p0) this.f37898d.f35952c).mo17819a(c8648n);
        }
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1368f(this.f37895a.f36365c, "logId");
        c0468m0M22073b.m1372j(this.f37909o, "addressGroups");
        return c0468m0M22073b.toString();
    }
}
