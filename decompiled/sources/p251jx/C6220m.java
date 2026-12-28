package p251jx;

import bw.C1219i;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.C7339v;
import p010a9.C0178c;
import p143f9.C4679l;
import p202hx.C5500k;
import p202hx.C5502m;
import p202hx.C5511v;
import p432rv.InterfaceC9209l;
import p489uw.C10473f;
import p490ux.AbstractC10488k;
import p522w9.AbstractC11400y1;
import p522w9.AbstractC11418z1;
import p534wx.AbstractC11564l;
import p545x9.AbstractC11722f8;
import pw.C8287a;
import pw.C8291b0;
import pw.C8308h;
import pw.C8314j0;
import pw.C8338v0;
import pw.EnumC8310h1;
import rw.AbstractC9239a;
import rw.AbstractC9242d;
import rw.C9249k;
import rw.InterfaceC9244f;
import sv.C9541g;
import sv.C9543i;

/* JADX INFO: renamed from: jx.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C6220m implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27596a;

    /* JADX INFO: renamed from: b */
    public final C6223p f27597b;

    public /* synthetic */ C6220m(C6223p c6223p, int i11) {
        this.f27596a = i11;
        this.f27597b = c6223p;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C10473f it = (C10473f) obj;
        switch (this.f27596a) {
            case 0:
                AbstractC6405j.m14278f(it, "it");
                C6223p c6223p = this.f27597b;
                LinkedHashMap linkedHashMap = c6223p.f27606a;
                C8287a PARSER = C8291b0.f34902r2;
                AbstractC6405j.m14277e(PARSER, "PARSER");
                AbstractC6224q abstractC6224q = c6223p.f27614i;
                byte[] bArr = (byte[]) linkedHashMap.get(it);
                Collection<C8291b0> collectionM20819l = bArr != null ? AbstractC11564l.m20819l(AbstractC11564l.m20815h(new C6222o(PARSER, new ByteArrayInputStream(bArr), abstractC6224q, 0))) : C7339v.f30921a;
                ArrayList arrayList = new ArrayList(collectionM20819l.size());
                for (C8291b0 c8291b0 : collectionM20819l) {
                    C5511v c5511v = (C5511v) abstractC6224q.f27616b.f25316i;
                    AbstractC6405j.m14275c(c8291b0);
                    C6227t c6227tM13040f = c5511v.m13040f(c8291b0);
                    if (!abstractC6224q.mo14037r(c6227tM13040f)) {
                        c6227tM13040f = null;
                    }
                    if (c6227tM13040f != null) {
                        arrayList.add(c6227tM13040f);
                    }
                }
                abstractC6224q.mo14031j(arrayList, it);
                return AbstractC10488k.m19783d(arrayList);
            case 1:
                AbstractC6405j.m14278f(it, "it");
                C6223p c6223p2 = this.f27597b;
                LinkedHashMap linkedHashMap2 = c6223p2.f27607b;
                C8287a PARSER2 = C8314j0.f35094v2;
                AbstractC6405j.m14277e(PARSER2, "PARSER");
                AbstractC6224q abstractC6224q2 = c6223p2.f27614i;
                byte[] bArr2 = (byte[]) linkedHashMap2.get(it);
                Collection<C8314j0> collectionM20819l2 = bArr2 != null ? AbstractC11564l.m20819l(AbstractC11564l.m20815h(new C6222o(PARSER2, new ByteArrayInputStream(bArr2), abstractC6224q2, 0))) : C7339v.f30921a;
                ArrayList arrayList2 = new ArrayList(collectionM20819l2.size());
                for (C8314j0 c8314j0 : collectionM20819l2) {
                    C5511v c5511v2 = (C5511v) abstractC6224q2.f27616b.f25316i;
                    AbstractC6405j.m14275c(c8314j0);
                    arrayList2.add(c5511v2.m13041g(c8314j0, false));
                }
                abstractC6224q2.mo14032k(arrayList2, it);
                return AbstractC10488k.m19783d(arrayList2);
            default:
                AbstractC6405j.m14278f(it, "it");
                C6223p c6223p3 = this.f27597b;
                C5502m c5502m = c6223p3.f27614i.f27616b;
                byte[] bArr3 = (byte[]) c6223p3.f27608c.get(it);
                if (bArr3 != null) {
                    C8338v0 c8338v0 = (C8338v0) C8338v0.f35296i2.m20151b(new ByteArrayInputStream(bArr3), ((C5500k) c5502m.f25308a).f25296p);
                    if (c8338v0 != null) {
                        C5511v c5511v3 = (C5511v) c5502m.f25316i;
                        C5502m c5502m2 = c5511v3.f25341a;
                        InterfaceC9244f interfaceC9244f = (InterfaceC9244f) c5502m2.f25309b;
                        C0178c c0178c = (C0178c) c5502m2.f25311d;
                        List<C8308h> list = c8338v0.f35300Q;
                        AbstractC6405j.m14277e(list, "getAnnotationList(...)");
                        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(list, 10));
                        for (C8308h c8308h : list) {
                            C4679l c4679l = c5511v3.f25342b;
                            AbstractC6405j.m14275c(c8308h);
                            arrayList3.add(c4679l.m12129A(c8308h, interfaceC9244f));
                        }
                        C6228u c6228u = new C6228u(((C5500k) c5502m2.f25308a).f25281a, (InterfaceC9209l) c5502m2.f25310c, arrayList3.isEmpty() ? C9541g.f39176a : new C9543i(0, arrayList3), AbstractC11400y1.m20676b(interfaceC9244f, c8338v0.f35308e), AbstractC11418z1.m20685a((EnumC8310h1) AbstractC9242d.f38137d.mo337d(c8338v0.f35307d)), c8338v0, (InterfaceC9244f) c5502m2.f25309b, c0178c, (C9249k) c5502m2.f25312e, (InterfaceC6218k) c5502m2.f25314g);
                        List list2 = c8338v0.f35309f;
                        AbstractC6405j.m14277e(list2, "getTypeParameterList(...)");
                        C1219i c1219i = (C1219i) c5502m2.m13033a(c6228u, list2, (InterfaceC9244f) c5502m2.f25309b, (C0178c) c5502m2.f25311d, (C9249k) c5502m2.f25312e, (AbstractC9239a) c5502m2.f25313f).f25315h;
                        c6228u.m14053c1(c1219i.m2929i(), c1219i.m2935z(AbstractC11722f8.m21012p(c8338v0, c0178c), false), c1219i.m2935z(AbstractC11722f8.m21001e(c8338v0, c0178c), false));
                        return c6228u;
                    }
                }
                return null;
        }
    }
}
