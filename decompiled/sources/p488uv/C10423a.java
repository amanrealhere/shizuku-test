package p488uv;

import java.util.List;
import kotlin.jvm.functions.Function0;
import p106dy.C4075x;
import p130ex.C4348i;
import p130ex.InterfaceC4354o;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7027z0;
import p295lx.C6993i0;
import p295lx.InterfaceC7001m0;
import p329nx.C7691i;
import p329nx.C7694l;
import p329nx.EnumC7693k;

/* JADX INFO: renamed from: uv.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10423a implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41683a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC10425b f41684b;

    public /* synthetic */ C10423a(AbstractC10425b abstractC10425b, int i11) {
        this.f41683a = i11;
        this.f41684b = abstractC10425b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f41683a;
        AbstractC10425b abstractC10425b = this.f41684b;
        switch (i11) {
            case 0:
                InterfaceC4354o interfaceC4354oMo13454w0 = abstractC10425b.mo13454w0();
                C4075x c4075x = new C4075x(21, this);
                C7691i c7691i = AbstractC7027z0.f30127a;
                if (C7694l.m16254f(abstractC10425b)) {
                    return C7694l.m16251c(EnumC7693k.UNABLE_TO_SUBSTITUTE_TYPE, abstractC10425b.toString());
                }
                InterfaceC7001m0 interfaceC7001m0Mo13451s = abstractC10425b.mo13451s();
                if (interfaceC7001m0Mo13451s == null) {
                    AbstractC7027z0.m15226a(12);
                    throw null;
                }
                if (interfaceC4354oMo13454w0 == null) {
                    AbstractC7027z0.m15226a(13);
                    throw null;
                }
                List listM15229d = AbstractC7027z0.m15229d(interfaceC7001m0Mo13451s.getParameters());
                C6993i0.f30074b.getClass();
                return AbstractC6979c.m15161w(C6993i0.f30075c, interfaceC7001m0Mo13451s, listM15229d, false, interfaceC4354oMo13454w0, c4075x);
            case 1:
                return new C4348i(abstractC10425b.mo13454w0());
            default:
                return new C10462u(abstractC10425b);
        }
    }
}
