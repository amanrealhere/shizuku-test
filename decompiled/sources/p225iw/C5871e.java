package p225iw;

import a10.C0009b;
import aq.C0726b0;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import p129ew.AbstractC4336w;
import p201hw.C5480a;
import p294lw.InterfaceC6967a;
import p329nx.C7694l;
import p329nx.EnumC7693k;
import p406qv.C8709e;
import p432rv.AbstractC9231w;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9196f;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10473f;
import p564xv.AbstractC12109d;
import p564xv.AbstractC12113f;
import p564xv.C12111e;
import p564xv.C12122o;
import p578y9.AbstractC12670uf;
import zw.AbstractC13195g;

/* JADX INFO: renamed from: iw.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5871e implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26397a;

    /* JADX INFO: renamed from: b */
    public final C5873f f26398b;

    public /* synthetic */ C5871e(C5873f c5873f, int i11) {
        this.f26397a = i11;
        this.f26398b = c5873f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IllegalAccessException, InvocationTargetException {
        switch (this.f26397a) {
            case 0:
                return AbstractC12109d.m21542a(AbstractC12670uf.m22192b(AbstractC12670uf.m22191a(this.f26398b.f26401b.f46045a))).m19754a();
            case 1:
                C5873f c5873f = this.f26398b;
                C10470c c10470cMo12356a = c5873f.mo12356a();
                C12111e c12111e = c5873f.f26401b;
                C0726b0 c0726b0 = c5873f.f26400a;
                if (c10470cMo12356a == null) {
                    return C7694l.m16251c(EnumC7693k.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, c12111e.toString());
                }
                C5480a c5480a = (C5480a) c0726b0.f3519b;
                InterfaceC9182a0 interfaceC9182a0 = c5480a.f25244o;
                InterfaceC9196f interfaceC9196fM17867b = C8709e.m17867b(c10470cMo12356a, interfaceC9182a0.mo16225e());
                if (interfaceC9196fM17867b == null) {
                    C12122o c12122o = new C12122o(AbstractC12670uf.m22192b(AbstractC12670uf.m22191a(c12111e.f46045a)));
                    C0009b c0009b = c5480a.f25240k;
                    c0009b.getClass();
                    C0009b c0009b2 = (C0009b) c0009b.f33b;
                    if (c0009b2 == null) {
                        AbstractC6405j.m14283k("resolver");
                        throw null;
                    }
                    interfaceC9196fM17867b = c0009b2.m29N(c12122o);
                    if (interfaceC9196fM17867b == null) {
                        interfaceC9196fM17867b = AbstractC9231w.m18479f(interfaceC9182a0, new C10469b(c10470cMo12356a.m19761b(), c10470cMo12356a.f41884a.m19768g()), c5480a.f25233d.m16199c().f25292l);
                    }
                }
                return interfaceC9196fM17867b.mo14055n();
            default:
                C5873f c5873f2 = this.f26398b;
                ArrayList<InterfaceC6967a> arrayListM21546b = c5873f2.f26401b.m21546b();
                ArrayList arrayList = new ArrayList();
                for (InterfaceC6967a interfaceC6967a : arrayListM21546b) {
                    C10473f c10473f = ((AbstractC12113f) interfaceC6967a).f46047a;
                    if (c10473f == null) {
                        c10473f = AbstractC4336w.f21643b;
                    }
                    AbstractC13195g abstractC13195gM13430c = c5873f2.m13430c(interfaceC6967a);
                    Pair pair = abstractC13195gM13430c != null ? new Pair(c10473f, abstractC13195gM13430c) : null;
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                return AbstractC7313b0.m15645l(arrayList);
        }
    }
}
