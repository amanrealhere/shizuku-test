package p251jx;

import androidx.fragment.app.C0436e0;
import bw.C1219i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p010a9.C0178c;
import p038bx.AbstractC1226e;
import p086d7.C3950h;
import p202hx.AbstractC5514y;
import p202hx.C5500k;
import p202hx.C5502m;
import p271kx.C6452l;
import p295lx.EnumC6981c1;
import p432rv.C9218p0;
import p432rv.InterfaceC9209l;
import p488uv.AbstractC10427c;
import p489uw.C10473f;
import p522w9.AbstractC11400y1;
import p545x9.AbstractC11722f8;
import pw.C8334t0;
import pw.C8344y0;
import pw.EnumC8342x0;
import rw.InterfaceC9244f;
import sv.C9541g;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: jx.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C6229v extends AbstractC10427c {

    /* JADX INFO: renamed from: X */
    public final C5502m f27642X;

    /* JADX INFO: renamed from: Y */
    public final C8344y0 f27643Y;

    /* JADX INFO: renamed from: Z */
    public final C6208a f27644Z;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6229v(C5502m c5502m, C8344y0 c8344y0, int i11) {
        EnumC6981c1 enumC6981c1;
        C5500k c5500k = (C5500k) c5502m.f25308a;
        C6452l c6452l = c5500k.f25281a;
        InterfaceC9209l interfaceC9209l = (InterfaceC9209l) c5502m.f25310c;
        C10473f c10473fM20676b = AbstractC11400y1.m20676b((InterfaceC9244f) c5502m.f25309b, c8344y0.f35345e);
        EnumC8342x0 enumC8342x0 = c8344y0.f35347s;
        AbstractC6405j.m14277e(enumC8342x0, "getVariance(...)");
        int i12 = AbstractC5514y.f25351c[enumC8342x0.ordinal()];
        if (i12 == 1) {
            enumC6981c1 = EnumC6981c1.IN_VARIANCE;
        } else if (i12 == 2) {
            enumC6981c1 = EnumC6981c1.OUT_VARIANCE;
        } else {
            if (i12 != 3) {
                throw new C0436e0(7);
            }
            enumC6981c1 = EnumC6981c1.INVARIANT;
        }
        EnumC6981c1 enumC6981c2 = enumC6981c1;
        super(c6452l, interfaceC9209l, C9541g.f39176a, c10473fM20676b, enumC6981c2, c8344y0.f35346f, i11, C9218p0.f38096c);
        this.f27642X = c5502m;
        this.f27643Y = c8344y0;
        this.f27644Z = new C6208a(c5500k.f25281a, new C3950h(11, this));
    }

    @Override // p488uv.AbstractC10437h
    /* JADX INFO: renamed from: a1 */
    public final List mo13432a1() {
        C5502m c5502m = this.f27642X;
        List listM21013q = AbstractC11722f8.m21013q(this.f27643Y, (C0178c) c5502m.f25311d);
        if (listM21013q.isEmpty()) {
            return AbstractC7333p.m15779i(AbstractC1226e.m2944e(this).m17094o());
        }
        C1219i c1219i = (C1219i) c5502m.f25315h;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM21013q, 10));
        Iterator it = listM21013q.iterator();
        while (it.hasNext()) {
            arrayList.add(c1219i.m2924C((C8334t0) it.next()));
        }
        return arrayList;
    }

    @Override // p031b8.AbstractC1084g, sv.InterfaceC9535a
    public final InterfaceC9542h getAnnotations() {
        return this.f27644Z;
    }
}
