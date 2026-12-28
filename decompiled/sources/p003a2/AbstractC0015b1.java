package p003a2;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p042c2.AbstractC1440j1;
import p042c2.AbstractC1478w0;
import p042c2.C1432h;
import p042c2.C1433h0;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.InterfaceC1441k;
import p135f1.AbstractC4520m;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p274l1.C6518c;
import p274l1.C6519d;
import p274l1.C6521f;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9660n;
import p450t0.C9663o;
import p450t0.InterfaceC9631d1;
import p522w9.AbstractC11247pd;
import p522w9.AbstractC11304sd;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: a2.b1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0015b1 {

    /* JADX INFO: renamed from: a */
    public static final C0047o0 f43a = new C0047o0(4);

    /* JADX INFO: renamed from: a */
    public static final long m57a(float f11, float f12) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f12)) & SeslTokenColorPrimitives.basic_token_gray_white) | (Float.floatToRawIntBits(f11) << 32);
        int i11 = AbstractC0067y0.f141b;
        return jFloatToRawIntBits;
    }

    /* JADX INFO: renamed from: b */
    public static final void m58b(C0024e1 c0024e1, InterfaceC4519l interfaceC4519l, Function2 function2, C9663o c9663o, int i11) throws Throwable {
        int i12;
        c9663o.m18844R(-511989831);
        if ((i11 & 6) == 0) {
            i12 = (c9663o.m18863h(c0024e1) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c9663o.m18861f(interfaceC4519l) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= c9663o.m18863h(function2) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            int i13 = c9663o.f39893P;
            C9660n c9660nM18750H = C9629d.m18750H(c9663o);
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519l, c9663o);
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
            C1435i c1435i = C1435i.f5784e;
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(c0024e1, c0024e1.f74c, c9663o);
            C9629d.m18755M(c9660nM18750H, c0024e1.f75d, c9663o);
            C9629d.m18755M(function2, c0024e1.f76e, c9663o);
            InterfaceC1441k.f5830g.getClass();
            C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o);
            C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o);
            C1432h c1432h = C1438j.f5804g;
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i13))) {
                AbstractC0073a.m173y(i13, c9663o, i13, c1432h);
            }
            c9663o.m18871p(true);
            if (c9663o.m18879x()) {
                c9663o.m18843Q(-26502501);
                c9663o.m18871p(false);
            } else {
                c9663o.m18843Q(-26580342);
                boolean zM18863h = c9663o.m18863h(c0024e1);
                Object objM18834G = c9663o.m18834G();
                if (zM18863h || objM18834G == C9654l.f39858a) {
                    objM18834G = new C0069z0(0, c0024e1);
                    c9663o.m18852Z(objM18834G);
                }
                C9629d.m18764e((Function0) objM18834G, c9663o);
                c9663o.m18871p(false);
            }
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0012a1(c0024e1, interfaceC4519l, function2, i11, 0);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m59c(InterfaceC4519l interfaceC4519l, Function2 function2, C9663o c9663o, int i11) throws Throwable {
        c9663o.m18844R(-1298353104);
        int i12 = i11 | 6 | (c9663o.m18863h(function2) ? 32 : 16);
        if ((i12 & 19) == 18 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            Object objM18834G = c9663o.m18834G();
            if (objM18834G == C9654l.f39858a) {
                objM18834G = new C0024e1(C0047o0.f92b);
                c9663o.m18852Z(objM18834G);
            }
            C4516i c4516i = C4516i.f22167a;
            m58b((C0024e1) objM18834G, c4516i, function2, c9663o, (i12 << 3) & 1008);
            interfaceC4519l = c4516i;
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0020d0(interfaceC4519l, function2, i11, 1);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final C6519d m60d(InterfaceC0052r interfaceC0052r) {
        InterfaceC0052r interfaceC0052rMo83G = interfaceC0052r.mo83G();
        return interfaceC0052rMo83G != null ? interfaceC0052rMo83G.mo86f(interfaceC0052r, true) : new C6519d(0.0f, 0.0f, (int) (interfaceC0052r.mo88v() >> 32), (int) (interfaceC0052r.mo88v() & SeslTokenColorPrimitives.basic_token_gray_white));
    }

    /* JADX INFO: renamed from: e */
    public static final C6519d m61e(AbstractC1440j1 abstractC1440j1) {
        InterfaceC0052r interfaceC0052rM62f = m62f(abstractC1440j1);
        float fMo88v = (int) (interfaceC0052rM62f.mo88v() >> 32);
        float fMo88v2 = (int) (interfaceC0052rM62f.mo88v() & SeslTokenColorPrimitives.basic_token_gray_white);
        C6519d c6519dMo86f = m62f(abstractC1440j1).mo86f(abstractC1440j1, true);
        float f11 = c6519dMo86f.f28598a;
        if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        if (f11 > fMo88v) {
            f11 = fMo88v;
        }
        float f12 = c6519dMo86f.f28599b;
        if (f12 < 0.0f) {
            f12 = 0.0f;
        }
        if (f12 > fMo88v2) {
            f12 = fMo88v2;
        }
        float f13 = c6519dMo86f.f28600c;
        if (f13 < 0.0f) {
            f13 = 0.0f;
        }
        if (f13 <= fMo88v) {
            fMo88v = f13;
        }
        float f14 = c6519dMo86f.f28601d;
        float f15 = f14 >= 0.0f ? f14 : 0.0f;
        if (f15 <= fMo88v2) {
            fMo88v2 = f15;
        }
        if (f11 == fMo88v || f12 == fMo88v2) {
            return C6519d.f28597e;
        }
        long jMo85e = interfaceC0052rM62f.mo85e(AbstractC11247pd.m20526a(f11, f12));
        long jMo85e2 = interfaceC0052rM62f.mo85e(AbstractC11247pd.m20526a(fMo88v, f12));
        long jMo85e3 = interfaceC0052rM62f.mo85e(AbstractC11247pd.m20526a(fMo88v, fMo88v2));
        long jMo85e4 = interfaceC0052rM62f.mo85e(AbstractC11247pd.m20526a(f11, fMo88v2));
        float fM14522d = C6518c.m14522d(jMo85e);
        float fM14522d2 = C6518c.m14522d(jMo85e2);
        float fM14522d3 = C6518c.m14522d(jMo85e4);
        float fM14522d4 = C6518c.m14522d(jMo85e3);
        float fMin = Math.min(fM14522d, Math.min(fM14522d2, Math.min(fM14522d3, fM14522d4)));
        float fMax = Math.max(fM14522d, Math.max(fM14522d2, Math.max(fM14522d3, fM14522d4)));
        float fM14523e = C6518c.m14523e(jMo85e);
        float fM14523e2 = C6518c.m14523e(jMo85e2);
        float fM14523e3 = C6518c.m14523e(jMo85e4);
        float fM14523e4 = C6518c.m14523e(jMo85e3);
        return new C6519d(fMin, Math.min(fM14523e, Math.min(fM14523e2, Math.min(fM14523e3, fM14523e4))), fMax, Math.max(fM14523e, Math.max(fM14523e2, Math.max(fM14523e3, fM14523e4))));
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC0052r m62f(InterfaceC0052r interfaceC0052r) {
        InterfaceC0052r interfaceC0052r2;
        InterfaceC0052r interfaceC0052rMo83G = interfaceC0052r.mo83G();
        while (true) {
            InterfaceC0052r interfaceC0052r3 = interfaceC0052rMo83G;
            interfaceC0052r2 = interfaceC0052r;
            interfaceC0052r = interfaceC0052r3;
            if (interfaceC0052r == null) {
                break;
            }
            interfaceC0052rMo83G = interfaceC0052r.mo83G();
        }
        AbstractC1440j1 abstractC1440j1 = interfaceC0052r2 instanceof AbstractC1440j1 ? (AbstractC1440j1) interfaceC0052r2 : null;
        if (abstractC1440j1 == null) {
            return interfaceC0052r2;
        }
        AbstractC1440j1 abstractC1440j2 = abstractC1440j1.f5814Z;
        while (true) {
            AbstractC1440j1 abstractC1440j3 = abstractC1440j2;
            AbstractC1440j1 abstractC1440j4 = abstractC1440j1;
            abstractC1440j1 = abstractC1440j3;
            if (abstractC1440j1 == null) {
                return abstractC1440j4;
            }
            abstractC1440j2 = abstractC1440j1.f5814Z;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final AbstractC1478w0 m63g(AbstractC1478w0 abstractC1478w0) {
        C1433h0 c1433h0 = abstractC1478w0.f5963X.f5812X;
        while (true) {
            C1433h0 c1433h0M3184t = c1433h0.m3184t();
            C1433h0 c1433h1 = null;
            if ((c1433h0M3184t != null ? c1433h0M3184t.f5751c : null) == null) {
                AbstractC1478w0 abstractC1478w0Mo3078z0 = ((AbstractC1440j1) c1433h0.f5763p2.f387d).mo3078z0();
                AbstractC6405j.m14275c(abstractC1478w0Mo3078z0);
                return abstractC1478w0Mo3078z0;
            }
            C1433h0 c1433h0M3184t2 = c1433h0.m3184t();
            if (c1433h0M3184t2 != null) {
                c1433h1 = c1433h0M3184t2.f5751c;
            }
            AbstractC6405j.m14275c(c1433h1);
            C1433h0 c1433h0M3184t3 = c1433h0.m3184t();
            AbstractC6405j.m14275c(c1433h0M3184t3);
            c1433h0 = c1433h0M3184t3.f5751c;
            AbstractC6405j.m14275c(c1433h0);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final long m64h(long j11, long j12) {
        float fM14539d = C6521f.m14539d(j11);
        long j13 = AbstractC0067y0.f140a;
        if (j12 == j13) {
            AbstractC12687ve.m22203b("ScaleFactor is unspecified");
            throw null;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j12 >> 32)) * fM14539d;
        float fM14537b = C6521f.m14537b(j11);
        if (j12 != j13) {
            return AbstractC11304sd.m20561a(fIntBitsToFloat, Float.intBitsToFloat((int) (j12 & SeslTokenColorPrimitives.basic_token_gray_white)) * fM14537b);
        }
        AbstractC12687ve.m22203b("ScaleFactor is unspecified");
        throw null;
    }
}
