package p311n0;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import f10.C4522a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KProperty;
import mu.AbstractC7333p;
import p003a2.AbstractC0016c;
import p003a2.AbstractC0055s0;
import p003a2.C0061v0;
import p003a2.C0069z0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1475v0;
import p042c2.C1439j0;
import p042c2.InterfaceC1453o;
import p042c2.InterfaceC1483y;
import p042c2.InterfaceC1485y1;
import p135f1.AbstractC4518k;
import p208i2.AbstractC5611h;
import p208i2.AbstractC5621r;
import p208i2.C5604a;
import p208i2.C5612i;
import p208i2.C5619p;
import p208i2.C5622s;
import p256k2.C6285c;
import p256k2.C6286c0;
import p256k2.C6309w;
import p256k2.InterfaceC6298l;
import p275l2.C6544u;
import p299m1.AbstractC7044d0;
import p299m1.C7050g0;
import p299m1.C7064p;
import p299m1.InterfaceC7062n;
import p333o1.AbstractC7764c;
import p333o1.C7767f;
import p334o2.InterfaceC7773d;
import p413r2.C8827d;
import p413r2.C8828e;
import p467u2.C10007h;
import p494v2.C10640a;
import p494v2.C10642c;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;
import p522w9.AbstractC11003cf;
import p522w9.AbstractC11304sd;
import p522w9.AbstractC11357vc;
import p522w9.AbstractC11393xc;
import p578y9.AbstractC12324ba;
import p578y9.AbstractC12396fa;

/* JADX INFO: renamed from: n0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C7435g extends AbstractC4518k implements InterfaceC1483y, InterfaceC1453o, InterfaceC1485y1 {

    /* JADX INFO: renamed from: V1 */
    public C6286c0 f31105V1;

    /* JADX INFO: renamed from: Z */
    public String f31106Z;

    /* JADX INFO: renamed from: h2 */
    public InterfaceC7773d f31107h2;

    /* JADX INFO: renamed from: i2 */
    public int f31108i2;

    /* JADX INFO: renamed from: j2 */
    public boolean f31109j2;

    /* JADX INFO: renamed from: k2 */
    public int f31110k2;

    /* JADX INFO: renamed from: l2 */
    public int f31111l2;

    /* JADX INFO: renamed from: m2 */
    public Map f31112m2;

    /* JADX INFO: renamed from: n2 */
    public C7432d f31113n2;

    /* JADX INFO: renamed from: o2 */
    public C7434f f31114o2;

    /* JADX INFO: renamed from: p2 */
    public C7433e f31115p2;

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: G */
    public final int mo3083G(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return AbstractC11003cf.m20354a(m15960w0(abstractC1475v0).m15958d(abstractC1475v0.getLayoutDirection()).mo431d());
    }

    @Override // p042c2.InterfaceC1485y1
    /* JADX INFO: renamed from: O */
    public final void mo3084O(C5612i c5612i) {
        C7434f c7434f = this.f31114o2;
        if (c7434f == null) {
            c7434f = new C7434f(this, 0);
            this.f31114o2 = c7434f;
        }
        C6285c c6285c = new C6285c(this.f31106Z, null, null, null);
        KProperty[] kPropertyArr = AbstractC5621r.f25675a;
        c5612i.m13122f(C5619p.f25667t, AbstractC7333p.m15779i(c6285c));
        C7433e c7433e = this.f31115p2;
        if (c7433e != null) {
            boolean z9 = c7433e.f31101c;
            C5622s c5622s = C5619p.f25669v;
            KProperty[] kPropertyArr2 = AbstractC5621r.f25675a;
            KProperty kProperty = kPropertyArr2[15];
            c5622s.m13143a(c5612i, Boolean.valueOf(z9));
            C6285c c6285c2 = new C6285c(c7433e.f31100b, null, null, null);
            C5622s c5622s2 = C5619p.f25668u;
            KProperty kProperty2 = kPropertyArr2[14];
            c5622s2.m13143a(c5612i, c6285c2);
        }
        c5612i.m13122f(AbstractC5611h.f25598j, new C5604a(null, new C7434f(this, 1)));
        c5612i.m13122f(AbstractC5611h.f25599k, new C5604a(null, new C7434f(this, 2)));
        c5612i.m13122f(AbstractC5611h.f25600l, new C5604a(null, new C0069z0(16, this)));
        c5612i.m13122f(AbstractC5611h.f25589a, new C5604a(null, c7434f));
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: P */
    public final int mo3085P(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return m15960w0(abstractC1475v0).m15955a(i11, abstractC1475v0.getLayoutDirection());
    }

    @Override // p042c2.InterfaceC1453o
    /* JADX INFO: renamed from: a */
    public final void mo3088a(C1439j0 c1439j0) {
        if (this.f22173Y) {
            C7432d c7432dM15960w0 = m15960w0(c1439j0);
            C4522a c4522a = c7432dM15960w0.f31090j;
            if (c4522a == null) {
                throw new IllegalArgumentException(("no paragraph (layoutCache=" + this.f31113n2 + ", textSubstitution=" + this.f31115p2 + ')').toString());
            }
            InterfaceC7062n interfaceC7062nM15564q = c1439j0.f5805a.f32515b.m15564q();
            boolean z9 = c7432dM15960w0.f31091k;
            if (z9) {
                long j11 = c7432dM15960w0.f31092l;
                float f11 = (int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white);
                interfaceC7062nM15564q.save();
                interfaceC7062nM15564q.mo15254l(0.0f, 0.0f, (int) (j11 >> 32), f11, 1);
            }
            try {
                C6309w c6309w = this.f31105V1.f27781a;
                C10007h c10007h = c6309w.f27898m;
                if (c10007h == null) {
                    c10007h = C10007h.f40941b;
                }
                C7050g0 c7050g0 = c6309w.f27899n;
                if (c7050g0 == null) {
                    c7050g0 = C7050g0.f30176d;
                }
                AbstractC7764c abstractC7764c = c6309w.f27900o;
                if (abstractC7764c == null) {
                    abstractC7764c = C7767f.f32519b;
                }
                AbstractC7044d0 abstractC7044d0Mo19280b = c6309w.f27886a.mo19280b();
                if (abstractC7044d0Mo19280b != null) {
                    float fMo19281c = this.f31105V1.f27781a.f27886a.mo19281c();
                    C8828e c8828e = ((C8827d) c4522a.f22184c).f36829s;
                    int i11 = c8828e.f36832c;
                    c8828e.m18073c(abstractC7044d0Mo19280b, AbstractC11304sd.m20561a(c4522a.m11942f(), c4522a.m11941e()), fMo19281c);
                    c8828e.m18076f(c7050g0);
                    c8828e.m18077g(c10007h);
                    c8828e.m18075e(abstractC7764c);
                    c8828e.m18072b(3);
                    c4522a.m11944h(interfaceC7062nM15564q);
                    c8828e.m18072b(i11);
                } else {
                    long jM14128b = C7064p.f30210g;
                    if (jM14128b == 16) {
                        jM14128b = this.f31105V1.m14128b() != 16 ? this.f31105V1.m14128b() : C7064p.f30205b;
                    }
                    C8828e c8828e2 = ((C8827d) c4522a.f22184c).f36829s;
                    int i12 = c8828e2.f36832c;
                    c8828e2.m18074d(jM14128b);
                    c8828e2.m18076f(c7050g0);
                    c8828e2.m18077g(c10007h);
                    c8828e2.m18075e(abstractC7764c);
                    c8828e2.m18072b(3);
                    c4522a.m11944h(interfaceC7062nM15564q);
                    c8828e2.m18072b(i12);
                }
            } finally {
                if (z9) {
                    interfaceC7062nM15564q.mo15256n();
                }
            }
        }
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: e */
    public final InterfaceC0037j0 mo136e(InterfaceC0039k0 interfaceC0039k0, InterfaceC0032h0 interfaceC0032h0, long j11) {
        long jM21846a;
        boolean z9;
        InterfaceC6298l interfaceC6298l;
        int iM19966i;
        C7432d c7432dM15960w0 = m15960w0(interfaceC0039k0);
        EnumC10649j layoutDirection = interfaceC0039k0.getLayoutDirection();
        if (c7432dM15960w0.f31087g > 1) {
            C7430b c7430b = c7432dM15960w0.f31093m;
            C6286c0 c6286c0 = c7432dM15960w0.f31082b;
            InterfaceC10641b interfaceC10641b = c7432dM15960w0.f31089i;
            AbstractC6405j.m14275c(interfaceC10641b);
            InterfaceC7773d interfaceC7773d = c7432dM15960w0.f31083c;
            if ((c7430b == null || layoutDirection != c7430b.f31072a || !AbstractC6405j.m14274b(c6286c0, c7430b.f31073b) || interfaceC10641b.mo122b() != c7430b.f31074c.f42515a || interfaceC7773d != c7430b.f31075d) && ((c7430b = C7430b.f31071h) == null || layoutDirection != c7430b.f31072a || !AbstractC6405j.m14274b(c6286c0, c7430b.f31073b) || interfaceC10641b.mo122b() != c7430b.f31074c.f42515a || interfaceC7773d != c7430b.f31075d)) {
                c7430b = new C7430b(layoutDirection, AbstractC11393xc.m20661a(c6286c0, layoutDirection), new C10642c(interfaceC10641b.mo122b(), interfaceC10641b.mo117J()), interfaceC7773d);
                C7430b.f31071h = c7430b;
            }
            c7432dM15960w0.f31093m = c7430b;
            int i11 = c7432dM15960w0.f31087g;
            C10642c c10642c = c7430b.f31074c;
            float f11 = c7430b.f31078g;
            float fM11941e = c7430b.f31077f;
            if (Float.isNaN(f11) || Float.isNaN(fM11941e)) {
                float fM11941e2 = AbstractC11357vc.m20603a(AbstractC7431c.f31079a, c7430b.f31076e, AbstractC12324ba.m21847b(0, 0, 15), c10642c, c7430b.f31075d, 1).m11941e();
                fM11941e = AbstractC11357vc.m20603a(AbstractC7431c.f31080b, c7430b.f31076e, AbstractC12324ba.m21847b(0, 0, 15), c10642c, c7430b.f31075d, 2).m11941e() - fM11941e2;
                c7430b.f31078g = fM11941e2;
                c7430b.f31077f = fM11941e;
                f11 = fM11941e2;
            }
            if (i11 != 1) {
                int iRound = Math.round((fM11941e * (i11 - 1)) + f11);
                iM19966i = iRound >= 0 ? iRound : 0;
                int iM19964g = C10640a.m19964g(j11);
                if (iM19966i > iM19964g) {
                    iM19966i = iM19964g;
                }
            } else {
                iM19966i = C10640a.m19966i(j11);
            }
            jM21846a = AbstractC12324ba.m21846a(C10640a.m19967j(j11), C10640a.m19965h(j11), iM19966i, C10640a.m19964g(j11));
        } else {
            jM21846a = j11;
        }
        C4522a c4522a = c7432dM15960w0.f31090j;
        if (c4522a == null || (interfaceC6298l = c7432dM15960w0.f31094n) == null || interfaceC6298l.mo428a() || layoutDirection != c7432dM15960w0.f31095o || (!C10640a.m19959b(jM21846a, c7432dM15960w0.f31096p) && (C10640a.m19965h(jM21846a) != C10640a.m19965h(c7432dM15960w0.f31096p) || C10640a.m19964g(jM21846a) < c4522a.m11941e() || ((C6544u) c4522a.f22185d).f28655c))) {
            C4522a c4522aM15956b = c7432dM15960w0.m15956b(jM21846a, layoutDirection);
            c7432dM15960w0.f31096p = jM21846a;
            long jM21850e = AbstractC12324ba.m21850e(jM21846a, AbstractC12396fa.m21909a(AbstractC11003cf.m20354a(c4522aM15956b.m11942f()), AbstractC11003cf.m20354a(c4522aM15956b.m11941e())));
            c7432dM15960w0.f31092l = jM21850e;
            c7432dM15960w0.f31091k = c7432dM15960w0.f31084d != 3 && (((float) ((int) (jM21850e >> 32))) < c4522aM15956b.m11942f() || ((float) ((int) (jM21850e & SeslTokenColorPrimitives.basic_token_gray_white))) < c4522aM15956b.m11941e());
            c7432dM15960w0.f31090j = c4522aM15956b;
            z9 = true;
        } else {
            if (!C10640a.m19959b(jM21846a, c7432dM15960w0.f31096p)) {
                C4522a c4522a2 = c7432dM15960w0.f31090j;
                AbstractC6405j.m14275c(c4522a2);
                long jM21850e2 = AbstractC12324ba.m21850e(jM21846a, AbstractC12396fa.m21909a(AbstractC11003cf.m20354a(Math.min(((C8827d) c4522a2.f22184c).f36819L.m14571a(), c4522a2.m11942f())), AbstractC11003cf.m20354a(c4522a2.m11941e())));
                c7432dM15960w0.f31092l = jM21850e2;
                c7432dM15960w0.f31091k = c7432dM15960w0.f31084d != 3 && (((float) ((int) (jM21850e2 >> 32))) < c4522a2.m11942f() || ((float) ((int) (jM21850e2 & SeslTokenColorPrimitives.basic_token_gray_white))) < c4522a2.m11941e());
                c7432dM15960w0.f31096p = jM21846a;
            }
            z9 = false;
        }
        InterfaceC6298l interfaceC6298l2 = c7432dM15960w0.f31094n;
        if (interfaceC6298l2 != null) {
            interfaceC6298l2.mo428a();
        }
        C4522a c4522a3 = c7432dM15960w0.f31090j;
        AbstractC6405j.m14275c(c4522a3);
        C6544u c6544u = (C6544u) c4522a3.f22185d;
        long j12 = c7432dM15960w0.f31092l;
        if (z9) {
            AbstractC1426f.m3135t(this, 2).m3216H0();
            Map linkedHashMap = this.f31112m2;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            linkedHashMap.put(AbstractC0016c.f44a, Integer.valueOf(Math.round(c6544u.m14581c(0))));
            linkedHashMap.put(AbstractC0016c.f45b, Integer.valueOf(Math.round(c6544u.m14581c(c6544u.f28657e - 1))));
            this.f31112m2 = linkedHashMap;
        }
        int i12 = (int) (j12 >> 32);
        int i13 = (int) (j12 & SeslTokenColorPrimitives.basic_token_gray_white);
        int iMin = Math.min(i12, 262142);
        int iMin2 = EnumC1814f0.EDITION_MAX_VALUE;
        int iMin3 = i12 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i12, 262142);
        int iM21848c = AbstractC12324ba.m21848c(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
        if (i13 != Integer.MAX_VALUE) {
            iMin2 = Math.min(iM21848c, i13);
        }
        AbstractC0055s0 abstractC0055s0Mo94z = interfaceC0032h0.mo94z(AbstractC12324ba.m21846a(iMin, iMin3, Math.min(iM21848c, i13), iMin2));
        Map map = this.f31112m2;
        AbstractC6405j.m14275c(map);
        return interfaceC0039k0.mo109U(i12, i13, map, new C0061v0(abstractC0055s0Mo94z, 6));
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: f0 */
    public final int mo3093f0(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return m15960w0(abstractC1475v0).m15955a(i11, abstractC1475v0.getLayoutDirection());
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: v */
    public final int mo3100v(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return AbstractC11003cf.m20354a(m15960w0(abstractC1475v0).m15958d(abstractC1475v0.getLayoutDirection()).mo432e());
    }

    /* JADX INFO: renamed from: v0 */
    public final C7432d m15959v0() {
        if (this.f31113n2 == null) {
            this.f31113n2 = new C7432d(this.f31106Z, this.f31105V1, this.f31107h2, this.f31108i2, this.f31109j2, this.f31110k2, this.f31111l2);
        }
        C7432d c7432d = this.f31113n2;
        AbstractC6405j.m14275c(c7432d);
        return c7432d;
    }

    /* JADX INFO: renamed from: w0 */
    public final C7432d m15960w0(InterfaceC10641b interfaceC10641b) {
        C7432d c7432d;
        C7433e c7433e = this.f31115p2;
        if (c7433e != null && c7433e.f31101c && (c7432d = c7433e.f31102d) != null) {
            c7432d.m15957c(interfaceC10641b);
            return c7432d;
        }
        C7432d c7432dM15959v0 = m15959v0();
        c7432dM15959v0.m15957c(interfaceC10641b);
        return c7432dM15959v0;
    }
}
