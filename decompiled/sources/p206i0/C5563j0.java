package p206i0;

import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p003a2.C0012a1;
import p003a2.C0069z0;
import p004a3.C0076d;
import p024b1.C0972b;
import p041c1.AbstractC1327l;
import p041c1.C1326k;
import p041c1.InterfaceC1318c;
import p041c1.InterfaceC1325j;
import p077ct.C3542c;
import p450t0.C9619a1;
import p450t0.C9620a2;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;

/* JADX INFO: renamed from: i0.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5563j0 implements InterfaceC1325j, InterfaceC1318c {

    /* JADX INFO: renamed from: a */
    public final C1326k f25468a;

    /* JADX INFO: renamed from: b */
    public final C9619a1 f25469b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashSet f25470c;

    public C5563j0(InterfaceC1325j interfaceC1325j, Map map) {
        C5559h0 c5559h0 = new C5559h0(interfaceC1325j, 0);
        C9620a2 c9620a2 = AbstractC1327l.f5462a;
        this.f25468a = new C1326k(map, c5559h0);
        this.f25469b = C9629d.m18748F(null, C9664o0.f39924f);
        this.f25470c = new LinkedHashSet();
    }

    @Override // p041c1.InterfaceC1325j
    /* JADX INFO: renamed from: a */
    public final C0076d mo3039a(String str, C0069z0 c0069z0) {
        return this.f25468a.mo3039a(str, c0069z0);
    }

    @Override // p041c1.InterfaceC1325j
    /* JADX INFO: renamed from: b */
    public final boolean mo3040b(Object obj) {
        return this.f25468a.mo3040b(obj);
    }

    @Override // p041c1.InterfaceC1325j
    /* JADX INFO: renamed from: c */
    public final Object mo3041c(String str) {
        return this.f25468a.mo3041c(str);
    }

    @Override // p041c1.InterfaceC1318c
    /* JADX INFO: renamed from: d */
    public final void mo3037d(Object obj, C0972b c0972b, C9663o c9663o, int i11) {
        int i12;
        c9663o.m18844R(-697180401);
        if ((i11 & 6) == 0) {
            i12 = (c9663o.m18863h(obj) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c9663o.m18863h(c0972b) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= c9663o.m18863h(this) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            InterfaceC1318c interfaceC1318c = (InterfaceC1318c) this.f25469b.getValue();
            if (interfaceC1318c == null) {
                throw new IllegalArgumentException("null wrappedHolder");
            }
            interfaceC1318c.mo3037d(obj, c0972b, c9663o, i12 & 126);
            boolean zM18863h = c9663o.m18863h(this) | c9663o.m18863h(obj);
            Object objM18834G = c9663o.m18834G();
            if (zM18863h || objM18834G == C9654l.f39858a) {
                objM18834G = new C3542c(17, this, obj);
                c9663o.m18852Z(objM18834G);
            }
            C9629d.m18762c(obj, (Function1) objM18834G, c9663o);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0012a1(this, obj, c0972b, i11, 3);
        }
    }

    @Override // p041c1.InterfaceC1318c
    /* JADX INFO: renamed from: e */
    public final void mo3038e(Object obj) {
        InterfaceC1318c interfaceC1318c = (InterfaceC1318c) this.f25469b.getValue();
        if (interfaceC1318c == null) {
            throw new IllegalArgumentException("null wrappedHolder");
        }
        interfaceC1318c.mo3038e(obj);
    }
}
