package p410qz;

import b50.AbstractC1064d;
import java.io.IOException;
import p334o2.C7783n;
import p545x9.AbstractC11757i7;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: qz.q0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8784q0 extends AbstractC8792t {

    /* JADX INFO: renamed from: s */
    public static final C8735a f36702s = new C8735a(4, C8784q0.class);

    /* JADX INFO: renamed from: a */
    public C8783q f36703a;

    /* JADX INFO: renamed from: b */
    public C8768l f36704b;

    /* JADX INFO: renamed from: c */
    public AbstractC8792t f36705c;

    /* JADX INFO: renamed from: d */
    public int f36706d;

    /* JADX INFO: renamed from: e */
    public AbstractC8792t f36707e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f36708f;

    public /* synthetic */ C8784q0() {
        this.f36708f = 0;
    }

    /* JADX INFO: renamed from: C */
    public static AbstractC8792t m18022C(AbstractC8801w abstractC8801w, int i11) {
        if (abstractC8801w.size() > i11) {
            return abstractC8801w.mo18042F(i11).mo2505f();
        }
        throw new IllegalArgumentException("too few objects in input sequence");
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: A */
    public final AbstractC8792t mo17944A() {
        int i11 = this.f36708f;
        return this;
    }

    /* JADX INFO: renamed from: B */
    public final AbstractC8801w m18023B() {
        switch (this.f36708f) {
            case 0:
                C8756h c8756h = new C8756h(4);
                C8783q c8783q = this.f36703a;
                if (c8783q != null) {
                    c8756h.m17969a(c8783q);
                }
                C8768l c8768l = this.f36704b;
                if (c8768l != null) {
                    c8756h.m17969a(c8768l);
                }
                AbstractC8792t abstractC8792t = this.f36705c;
                if (abstractC8792t != null) {
                    c8756h.m17969a(abstractC8792t.mo17943z());
                }
                int i11 = this.f36706d;
                c8756h.m17969a(new C8746d1(i11 == 0, i11, this.f36707e));
                C8737a1 c8737a1 = new C8737a1(c8756h);
                c8737a1.f36616c = -1;
                return c8737a1;
            default:
                C8756h c8756h2 = new C8756h(4);
                C8783q c8783q2 = this.f36703a;
                if (c8783q2 != null) {
                    c8756h2.m17969a(c8783q2);
                }
                C8768l c8768l2 = this.f36704b;
                if (c8768l2 != null) {
                    c8756h2.m17969a(c8768l2);
                }
                AbstractC8792t abstractC8792t2 = this.f36705c;
                if (abstractC8792t2 != null) {
                    c8756h2.m17969a(abstractC8792t2.mo17944A());
                }
                int i12 = this.f36706d;
                c8756h2.m17969a(new C8779o1(i12 == 0, i12, this.f36707e));
                C8773m1 c8773m1 = new C8773m1(c8756h2);
                c8773m1.f36688c = -1;
                return c8773m1;
        }
    }

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        C8783q c8783q = this.f36703a;
        int iHashCode = c8783q == null ? 0 : c8783q.hashCode();
        C8768l c8768l = this.f36704b;
        int iHashCode2 = iHashCode ^ (c8768l == null ? 0 : c8768l.hashCode());
        AbstractC8792t abstractC8792t = this.f36705c;
        return this.f36707e.hashCode() ^ ((iHashCode2 ^ (abstractC8792t != null ? abstractC8792t.hashCode() : 0)) ^ this.f36706d);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        if (this == abstractC8792t) {
            return true;
        }
        if (!(abstractC8792t instanceof C8784q0)) {
            return false;
        }
        C8784q0 c8784q0 = (C8784q0) abstractC8792t;
        return AbstractC1064d.m2641b(this.f36703a, c8784q0.f36703a) && AbstractC1064d.m2641b(this.f36704b, c8784q0.f36704b) && AbstractC1064d.m2641b(this.f36705c, c8784q0.f36705c) && this.f36706d == c8784q0.f36706d && this.f36707e.m18033x(c8784q0.f36707e);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16468L(40, z9);
        m18023B().mo17940r(c7783n, false);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return true;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        return m18023B().mo17942v(z9);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: z */
    public AbstractC8792t mo17943z() {
        switch (this.f36708f) {
            case 0:
                return this;
            default:
                C8783q c8783q = this.f36703a;
                C8768l c8768l = this.f36704b;
                AbstractC8792t abstractC8792t = this.f36705c;
                int i11 = this.f36706d;
                AbstractC8792t abstractC8792t2 = this.f36707e;
                C8784q0 c8784q0 = new C8784q0();
                c8784q0.f36703a = c8783q;
                c8784q0.f36704b = c8768l;
                c8784q0.f36705c = abstractC8792t;
                if (i11 < 0 || i11 > 2) {
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "invalid encoding value: "));
                }
                c8784q0.f36706d = i11;
                if (i11 != 1) {
                    if (i11 == 2 && !AbstractC8741c.class.isInstance(abstractC8792t2)) {
                        throw new IllegalArgumentException("unexpected object: ".concat(AbstractC1064d.m2661v(abstractC8792t2)));
                    }
                } else if (!AbstractC8786r.class.isInstance(abstractC8792t2)) {
                    throw new IllegalArgumentException("unexpected object: ".concat(AbstractC1064d.m2661v(abstractC8792t2)));
                }
                c8784q0.f36707e = abstractC8792t2;
                return c8784q0;
        }
    }

    public C8784q0(AbstractC8801w abstractC8801w, int i11) {
        int i12;
        AbstractC8792t abstractC8792tMo2505f;
        this.f36708f = i11;
        AbstractC8792t abstractC8792tM18022C = m18022C(abstractC8801w, 0);
        if (abstractC8792tM18022C instanceof C8783q) {
            this.f36703a = (C8783q) abstractC8792tM18022C;
            abstractC8792tM18022C = m18022C(abstractC8801w, 1);
            i12 = 1;
        } else {
            i12 = 0;
        }
        if (abstractC8792tM18022C instanceof C8768l) {
            this.f36704b = (C8768l) abstractC8792tM18022C;
            i12++;
            abstractC8792tM18022C = m18022C(abstractC8801w, i12);
        }
        if (!(abstractC8792tM18022C instanceof AbstractC8808z)) {
            this.f36705c = abstractC8792tM18022C;
            i12++;
            abstractC8792tM18022C = m18022C(abstractC8801w, i12);
        }
        if (abstractC8801w.size() != i12 + 1) {
            throw new IllegalArgumentException("input sequence too large");
        }
        if (!(abstractC8792tM18022C instanceof AbstractC8808z)) {
            throw new IllegalArgumentException("No tagged object found in sequence. Structure doesn't seem to be of type External");
        }
        AbstractC8808z abstractC8808z = (AbstractC8808z) abstractC8792tM18022C;
        int i13 = abstractC8808z.f36750c;
        if (i13 < 0 || i13 > 2) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i13, "invalid encoding value: "));
        }
        this.f36706d = i13;
        AbstractC11757i7.m21070a(abstractC8808z);
        if (i13 == 0) {
            abstractC8792tMo2505f = abstractC8808z.m18059E().mo2505f();
        } else if (i13 == 1) {
            AbstractC11757i7.m21070a(abstractC8808z);
            C8735a c8735a = AbstractC8786r.f36712b;
            AbstractC8792t abstractC8792tM18058C = abstractC8808z.m18058C(false, c8735a);
            c8735a.m2700J0(abstractC8792tM18058C);
            abstractC8792tMo2505f = (AbstractC8786r) abstractC8792tM18058C;
        } else {
            if (i13 != 2) {
                throw new IllegalArgumentException("invalid tag: " + AbstractC11757i7.m21071b(abstractC8808z.f36749b, i13));
            }
            AbstractC11757i7.m21070a(abstractC8808z);
            C8735a c8735a2 = AbstractC8741c.f36623b;
            AbstractC8792t abstractC8792tM18058C2 = abstractC8808z.m18058C(false, c8735a2);
            c8735a2.m2700J0(abstractC8792tM18058C2);
            abstractC8792tMo2505f = (AbstractC8741c) abstractC8792tM18058C2;
        }
        this.f36707e = abstractC8792tMo2505f;
    }
}
