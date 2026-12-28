package p611zd;

import ac.C0222h;
import java.util.concurrent.Executor;
import md.EnumC7258m;
import p088d9.C3973c;
import p430rr.RunnableC8972a;
import p502vd.AbstractC10751b;
import p504vm.C10762a;
import p525wd.InterfaceC11446f;
import p525wd.InterfaceC11447g;
import p578y9.C12422h0;
import p578y9.C12491kg;
import p578y9.C12633se;
import p578y9.C12669ue;
import p578y9.EnumC12648tb;
import p578y9.EnumC12684vb;
import r50.C8886s;

/* JADX INFO: renamed from: zd.d */
/* JADX INFO: loaded from: classes.dex */
public final class C13126d extends AbstractC10751b implements InterfaceC11446f {

    /* JADX INFO: renamed from: f */
    public final InterfaceC11447g f48327f;

    public C13126d(C13123a c13123a, Executor executor, C12491kg c12491kg, InterfaceC11447g interfaceC11447g) {
        super(c13123a, executor);
        this.f48327f = interfaceC11447g;
        C10762a c10762a = new C10762a(11);
        c10762a.f42936d = interfaceC11447g.mo565g() ? EnumC12648tb.TYPE_THICK : EnumC12648tb.TYPE_THIN;
        C12422h0 c12422h0 = new C12422h0();
        C8886s c8886s = new C8886s();
        c8886s.f37036a = AbstractC13124b.m22602c(interfaceC11447g.mo562d());
        c12422h0.f46715c = new C12669ue(c8886s);
        c10762a.f42937e = new C12633se(c12422h0);
        EnumC7258m.zza.execute(new RunnableC8972a((Object) c12491kg, (Object) new C0222h(c10762a, 1, (byte) 0), (Enum) EnumC12684vb.ON_DEVICE_TEXT_CREATE, c12491kg.m22003c(), 7));
    }

    @Override // p116e9.InterfaceC4218j
    /* JADX INFO: renamed from: a */
    public final C3973c[] mo11686a() {
        return AbstractC13124b.m22603d(this.f48327f);
    }
}
