package f00;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: f00.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4472c0 extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C8783q f22011a;

    /* JADX INFO: renamed from: b */
    public AbstractC8801w f22012b;

    /* JADX INFO: renamed from: q */
    public static C4472c0 m11889q(Object obj) {
        if (obj == null || (obj instanceof C4472c0)) {
            return (C4472c0) obj;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C4472c0 c4472c0 = new C4472c0();
        if (abstractC8801wM18046D.size() < 1 || abstractC8801wM18046D.size() > 2) {
            throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801wM18046D, new StringBuilder("Bad sequence size: ")));
        }
        c4472c0.f22011a = C8783q.m18012F(abstractC8801wM18046D.mo18042F(0));
        if (abstractC8801wM18046D.size() > 1) {
            c4472c0.f22012b = AbstractC8801w.m18046D(abstractC8801wM18046D.mo18042F(1));
        }
        return c4472c0;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(2);
        c8756h.m17969a(this.f22011a);
        AbstractC8801w abstractC8801w = this.f22012b;
        if (abstractC8801w != null) {
            c8756h.m17969a(abstractC8801w);
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    public final String toString() {
        C4474d0 c4474d0;
        StringBuilder sb2 = new StringBuilder("Policy information: ");
        sb2.append(this.f22011a);
        AbstractC8801w abstractC8801w = this.f22012b;
        if (abstractC8801w != null) {
            StringBuilder sb3 = new StringBuilder();
            for (int i11 = 0; i11 < abstractC8801w.size(); i11++) {
                if (sb3.length() != 0) {
                    sb3.append(ArcCommonLog.TAG_COMMA);
                }
                InterfaceC8753g interfaceC8753gMo18042F = abstractC8801w.mo18042F(i11);
                if (interfaceC8753gMo18042F instanceof C4474d0) {
                    c4474d0 = (C4474d0) interfaceC8753gMo18042F;
                } else if (interfaceC8753gMo18042F != null) {
                    AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(interfaceC8753gMo18042F);
                    C4474d0 c4474d1 = new C4474d0();
                    if (abstractC8801wM18046D.size() != 2) {
                        throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801wM18046D, new StringBuilder("Bad sequence size: ")));
                    }
                    c4474d1.f22016a = C8783q.m18012F(abstractC8801wM18046D.mo18042F(0));
                    c4474d1.f22017b = abstractC8801wM18046D.mo18042F(1);
                    c4474d0 = c4474d1;
                } else {
                    c4474d0 = null;
                }
                sb3.append(c4474d0);
            }
            sb2.append("[");
            sb2.append((CharSequence) sb3);
            sb2.append("]");
        }
        return sb2.toString();
    }
}
