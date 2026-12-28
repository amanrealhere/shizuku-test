package p041c1;

import aq.C0725b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import p003a2.C0012a1;
import p024b1.C0972b;
import p040c0.C1265a;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;

/* JADX INFO: renamed from: c1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1323h implements InterfaceC1318c {

    /* JADX INFO: renamed from: d */
    public static final C0725b f5452d;

    /* JADX INFO: renamed from: a */
    public final Map f5453a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f5454b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public InterfaceC1325j f5455c;

    static {
        C1319d c1319d = C1319d.f5440c;
        C1320e c1320e = C1320e.f5443c;
        C0725b c0725b = AbstractC1329n.f5463a;
        f5452d = new C0725b(c1319d, c1320e);
    }

    public C1323h(Map map) {
        this.f5453a = map;
    }

    @Override // p041c1.InterfaceC1318c
    /* JADX INFO: renamed from: d */
    public final void mo3037d(Object obj, C0972b c0972b, C9663o c9663o, int i11) throws Throwable {
        int i12;
        c9663o.m18844R(-1198538093);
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
            c9663o.m18845S(obj);
            Object objM18834G = c9663o.m18834G();
            Object obj2 = C9654l.f39858a;
            if (objM18834G == obj2) {
                InterfaceC1325j interfaceC1325j = this.f5455c;
                if (!(interfaceC1325j != null ? interfaceC1325j.mo3040b(obj) : true)) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                objM18834G = new C1321f(this, obj);
                c9663o.m18852Z(objM18834G);
            }
            C1321f c1321f = (C1321f) objM18834G;
            C9629d.m18760a(AbstractC1327l.f5462a.mo18739a(c1321f.f5448c), c0972b, c9663o, (i12 & 112) | 8);
            boolean zM18863h = c9663o.m18863h(this) | c9663o.m18863h(obj) | c9663o.m18863h(c1321f);
            Object objM18834G2 = c9663o.m18834G();
            if (zM18863h || objM18834G2 == obj2) {
                objM18834G2 = new C1265a(this, obj, c1321f, 1);
                c9663o.m18852Z(objM18834G2);
            }
            C9629d.m18762c(Unit.f28134a, (Function1) objM18834G2, c9663o);
            if (c9663o.f39917x && c9663o.f39883F.f39934i == c9663o.f39918y) {
                c9663o.f39918y = -1;
                c9663o.f39917x = false;
            }
            c9663o.m18871p(false);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0012a1(this, obj, c0972b, i11, 2);
        }
    }

    @Override // p041c1.InterfaceC1318c
    /* JADX INFO: renamed from: e */
    public final void mo3038e(Object obj) {
        C1321f c1321f = (C1321f) this.f5454b.get(obj);
        if (c1321f != null) {
            c1321f.f5447b = false;
        } else {
            this.f5453a.remove(obj);
        }
    }
}
