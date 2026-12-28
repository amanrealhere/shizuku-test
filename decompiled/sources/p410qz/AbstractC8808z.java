package p410qz;

import b50.AbstractC1064d;
import java.io.IOException;
import java.util.Arrays;
import p031b8.AbstractC1084g;
import p545x9.AbstractC11757i7;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: qz.z */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8808z extends AbstractC8792t implements InterfaceC8788r1 {

    /* JADX INFO: renamed from: a */
    public final int f36748a;

    /* JADX INFO: renamed from: b */
    public final int f36749b;

    /* JADX INFO: renamed from: c */
    public final int f36750c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC8753g f36751d;

    public AbstractC8808z(int i11, int i12, int i13, InterfaceC8753g interfaceC8753g) {
        if (interfaceC8753g == null) {
            throw new NullPointerException("'obj' cannot be null");
        }
        if (i12 == 0 || (i12 & 192) != i12) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "invalid tag class: "));
        }
        this.f36748a = interfaceC8753g instanceof InterfaceC8750f ? 1 : i11;
        this.f36749b = i12;
        this.f36750c = i13;
        this.f36751d = interfaceC8753g;
    }

    /* JADX INFO: renamed from: D */
    public static AbstractC8808z m18055D(InterfaceC8753g interfaceC8753g, int i11) {
        if (interfaceC8753g == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        AbstractC8808z abstractC8808z = interfaceC8753g instanceof AbstractC8808z ? (AbstractC8808z) interfaceC8753g : null;
        if (abstractC8808z != null && abstractC8808z.f36749b == 128 && abstractC8808z.f36750c == i11) {
            return abstractC8808z;
        }
        return null;
    }

    /* JADX INFO: renamed from: F */
    public static AbstractC8808z m18056F(Object obj) {
        if (obj == null || (obj instanceof AbstractC8808z)) {
            return (AbstractC8808z) obj;
        }
        if (obj instanceof InterfaceC8753g) {
            AbstractC8792t abstractC8792tMo2505f = ((InterfaceC8753g) obj).mo2505f();
            if (abstractC8792tMo2505f instanceof AbstractC8808z) {
                return (AbstractC8808z) abstractC8792tMo2505f;
            }
        } else if (obj instanceof byte[]) {
            try {
                AbstractC8792t abstractC8792tM18030y = AbstractC8792t.m18030y((byte[]) obj);
                if (abstractC8792tM18030y instanceof AbstractC8808z) {
                    return (AbstractC8808z) abstractC8792tM18030y;
                }
                throw new IllegalArgumentException("unexpected object: ".concat(AbstractC1064d.m2661v(abstractC8792tM18030y)));
            } catch (IOException e2) {
                throw AbstractC1064d.m2613A(e2, "failed to construct tagged object from byte[]");
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: ".concat(obj.getClass().getName()));
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: A */
    public AbstractC8792t mo17944A() {
        return new C8779o1(this.f36748a, this.f36749b, this.f36750c, this.f36751d);
    }

    /* JADX INFO: renamed from: B */
    public final AbstractC8792t m18057B(int i11) {
        C8735a c8735a;
        switch (i11) {
            case 1:
                c8735a = C8747e.f36632b;
                break;
            case 2:
                c8735a = C8768l.f36672c;
                break;
            case 3:
                c8735a = AbstractC8741c.f36623b;
                break;
            case 4:
                c8735a = AbstractC8786r.f36712b;
                break;
            case 5:
                c8735a = AbstractC8771m.f36684a;
                break;
            case 6:
                c8735a = C8783q.f36698c;
                break;
            case 7:
                c8735a = C8777o.f36692b;
                break;
            case 8:
                c8735a = C8784q0.f36702s;
                break;
            case 9:
            case 11:
            case 14:
            case 15:
            case 29:
            default:
                c8735a = null;
                break;
            case 10:
                c8735a = C8759i.f36655c;
                break;
            case 12:
                c8735a = C8749e1.f36638b;
                break;
            case 13:
                c8735a = C8795u.f36725c;
                break;
            case 16:
                c8735a = AbstractC8801w.f36739b;
                break;
            case 17:
                c8735a = AbstractC8804x.f36744c;
                break;
            case 18:
                c8735a = C8802w0.f36741b;
                break;
            case 19:
                c8735a = C8809z0.f36752b;
                break;
            case 20:
                c8735a = C8743c1.f36629b;
                break;
            case 21:
                c8735a = C8755g1.f36645b;
                break;
            case 22:
                c8735a = C8796u0.f36729b;
                break;
            case 23:
                c8735a = C8736a0.f36614b;
                break;
            case 24:
                c8735a = C8762j.f36659b;
                break;
            case 25:
                c8735a = C8793t0.f36721b;
                break;
            case 26:
                c8735a = C8758h1.f36653b;
                break;
            case 27:
                c8735a = C8787r0.f36715b;
                break;
            case 28:
                c8735a = C8752f1.f36642b;
                break;
            case 30:
                c8735a = C8775n0.f36689b;
                break;
        }
        if (c8735a != null) {
            return m18058C(true, c8735a);
        }
        throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "unsupported UNIVERSAL tag number: "));
    }

    /* JADX INFO: renamed from: C */
    public final AbstractC8792t m18058C(boolean z9, AbstractC1084g abstractC1084g) {
        InterfaceC8753g interfaceC8753g = this.f36751d;
        if (z9) {
            if (!m18060G()) {
                throw new IllegalStateException("object implicit - explicit expected.");
            }
            AbstractC8792t abstractC8792tMo2505f = interfaceC8753g.mo2505f();
            if (((Class) abstractC1084g.f4851b).isInstance(abstractC8792tMo2505f)) {
                return abstractC8792tMo2505f;
            }
            throw new IllegalStateException("unexpected explicit encoding");
        }
        int i11 = this.f36748a;
        if (1 == i11) {
            throw new IllegalStateException("object explicit - implicit expected.");
        }
        AbstractC8792t abstractC8792tMo2505f2 = interfaceC8753g.mo2505f();
        if (i11 == 3) {
            return abstractC1084g.mo2703M0(mo17961H(abstractC8792tMo2505f2));
        }
        if (i11 == 4) {
            return abstractC8792tMo2505f2 instanceof AbstractC8801w ? abstractC1084g.mo2703M0((AbstractC8801w) abstractC8792tMo2505f2) : abstractC1084g.mo2704N0((C8805x0) abstractC8792tMo2505f2);
        }
        if (((Class) abstractC1084g.f4851b).isInstance(abstractC8792tMo2505f2)) {
            return abstractC8792tMo2505f2;
        }
        throw new IllegalStateException("unexpected explicit encoding");
    }

    /* JADX INFO: renamed from: E */
    public final AbstractC8774n m18059E() {
        if (!m18060G()) {
            throw new IllegalStateException("object implicit - explicit expected.");
        }
        InterfaceC8753g interfaceC8753g = this.f36751d;
        return interfaceC8753g instanceof AbstractC8774n ? (AbstractC8774n) interfaceC8753g : interfaceC8753g.mo2505f();
    }

    /* JADX INFO: renamed from: G */
    public final boolean m18060G() {
        int i11 = this.f36748a;
        return i11 == 1 || i11 == 3;
    }

    /* JADX INFO: renamed from: H */
    public abstract AbstractC8801w mo17961H(AbstractC8792t abstractC8792t);

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        return this.f36751d.mo2505f().hashCode() ^ (((this.f36749b * 7919) ^ this.f36750c) ^ (m18060G() ? 15 : 240));
    }

    @Override // p410qz.InterfaceC8788r1
    /* JADX INFO: renamed from: l */
    public final AbstractC8792t mo17959l() {
        return this;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        if (!(abstractC8792t instanceof AbstractC8808z)) {
            return false;
        }
        AbstractC8808z abstractC8808z = (AbstractC8808z) abstractC8792t;
        if (this.f36750c != abstractC8808z.f36750c || this.f36749b != abstractC8808z.f36749b) {
            return false;
        }
        if (this.f36748a != abstractC8808z.f36748a && m18060G() != abstractC8808z.m18060G()) {
            return false;
        }
        AbstractC8792t abstractC8792tMo2505f = this.f36751d.mo2505f();
        AbstractC8792t abstractC8792tMo2505f2 = abstractC8808z.f36751d.mo2505f();
        if (abstractC8792tMo2505f == abstractC8792tMo2505f2) {
            return true;
        }
        if (m18060G()) {
            return abstractC8792tMo2505f.mo17939q(abstractC8792tMo2505f2);
        }
        try {
            return Arrays.equals(getEncoded(), abstractC8808z.getEncoded());
        } catch (IOException unused) {
            return false;
        }
    }

    public final String toString() {
        return AbstractC11757i7.m21071b(this.f36749b, this.f36750c) + this.f36751d;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: z */
    public AbstractC8792t mo17943z() {
        return new C8746d1(this.f36748a, this.f36749b, this.f36750c, this.f36751d);
    }

    public AbstractC8808z(boolean z9, int i11, InterfaceC8753g interfaceC8753g) {
        this(z9 ? 1 : 2, 128, i11, interfaceC8753g);
    }
}
