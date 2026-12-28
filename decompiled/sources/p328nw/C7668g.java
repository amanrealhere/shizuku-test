package p328nw;

import androidx.fragment.app.C0436e0;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import cx.EnumC3577c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mw.C7379g;
import mx.AbstractC7399g;
import mx.C7393a;
import mx.C7401i;
import mx.C7412t;
import mx.InterfaceC7394b;
import p202hx.InterfaceC5505p;
import p250jw.C6207i;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7010r;
import p295lx.AbstractC7022x;
import p295lx.C6989g0;
import p295lx.C7000m;
import p295lx.InterfaceC7001m0;
import p329nx.C7694l;
import p329nx.EnumC7693k;
import p358ov.AbstractC8039i;
import p360ox.C8059a;
import p360ox.EnumC8060b;
import p360ox.EnumC8069k;
import p360ox.InterfaceC8061c;
import p360ox.InterfaceC8062d;
import p360ox.InterfaceC8063e;
import p360ox.InterfaceC8064f;
import p360ox.InterfaceC8065g;
import p360ox.InterfaceC8066h;
import p432rv.InterfaceC9224s0;
import p448sw.AbstractC9559j;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12524md;
import p596yw.C12893a;
import p596yw.InterfaceC12894b;
import pw.C8334t0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: nw.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C7668g implements InterfaceC5505p, InterfaceC7394b {

    /* JADX INFO: renamed from: a */
    public static final C7668g f32122a = new C7668g();

    /* JADX INFO: renamed from: b */
    public static final C7668g f32123b = new C7668g();

    /* JADX INFO: renamed from: c */
    public static final C7668g f32124c = new C7668g();

    /* JADX INFO: renamed from: A */
    public static AbstractC7673l m16204A(String representation) {
        EnumC3577c enumC3577c;
        AbstractC6405j.m14278f(representation, "representation");
        char cCharAt = representation.charAt(0);
        EnumC3577c[] enumC3577cArrValues = EnumC3577c.values();
        int length = enumC3577cArrValues.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                enumC3577c = null;
                break;
            }
            enumC3577c = enumC3577cArrValues[i11];
            if (enumC3577c.m10796d().charAt(0) == cCharAt) {
                break;
            }
            i11++;
        }
        if (enumC3577c != null) {
            return new C7672k(enumC3577c);
        }
        if (cCharAt == 'V') {
            return new C7672k(null);
        }
        if (cCharAt == '[') {
            String strSubstring = representation.substring(1);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
            return new C7670i(m16204A(strSubstring));
        }
        if (cCharAt == 'L' && representation.length() > 0) {
            AbstractC12524md.m22041b(representation.charAt(AbstractC12165o.m21676w(representation)), ';', false);
        }
        String strSubstring2 = representation.substring(1, representation.length() - 1);
        AbstractC6405j.m14277e(strSubstring2, "substring(...)");
        return new C7671j(strSubstring2);
    }

    /* JADX INFO: renamed from: c */
    public static String[] m16205c(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX INFO: renamed from: t0 */
    public static C7671j m16206t0(String internalName) {
        AbstractC6405j.m14278f(internalName, "internalName");
        return new C7671j(internalName);
    }

    /* JADX INFO: renamed from: u0 */
    public static LinkedHashSet m16207u0(String internalName, String... signatures) {
        AbstractC6405j.m14278f(internalName, "internalName");
        AbstractC6405j.m14278f(signatures, "signatures");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : signatures) {
            linkedHashSet.add(internalName + '.' + str);
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: v0 */
    public static LinkedHashSet m16208v0(String str, String... signatures) {
        AbstractC6405j.m14278f(signatures, "signatures");
        return m16207u0("java/lang/".concat(str), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    /* JADX INFO: renamed from: w0 */
    public static LinkedHashSet m16209w0(String str, String... strArr) {
        return m16207u0("java/util/".concat(str), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* JADX INFO: renamed from: z0 */
    public static String m16210z0(AbstractC7673l type) {
        String strM10796d;
        AbstractC6405j.m14278f(type, "type");
        if (type instanceof C7670i) {
            return "[" + m16210z0(((C7670i) type).f32128i);
        }
        if (type instanceof C7672k) {
            EnumC3577c enumC3577c = ((C7672k) type).f32130i;
            return (enumC3577c == null || (strM10796d = enumC3577c.m10796d()) == null) ? "V" : strM10796d;
        }
        if (type instanceof C7671j) {
            return AbstractC8471a.m17550k(new StringBuilder("L"), ((C7671j) type).f32129i, ';');
        }
        throw new C0436e0(7);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: B */
    public InterfaceC8061c mo15809B(InterfaceC8063e interfaceC8063e) {
        return AbstractC7399g.m15913e(this, m16212y0(interfaceC8063e));
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: C */
    public /* bridge */ boolean mo15810C(InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15881C(interfaceC8066h);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: D */
    public /* bridge */ AbstractC6977b0 mo15811D(InterfaceC8062d interfaceC8062d) {
        return AbstractC7399g.m15916h(interfaceC8062d);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: E */
    public boolean mo15812E(InterfaceC8062d receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        return receiver instanceof C7379g;
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: F */
    public /* bridge */ boolean mo15813F(InterfaceC8066h interfaceC8066h, InterfaceC8066h interfaceC8066h2) {
        return AbstractC7399g.m15907b(interfaceC8066h, interfaceC8066h2);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: G */
    public /* bridge */ AbstractC7010r mo15814G(InterfaceC8062d interfaceC8062d) {
        return AbstractC7399g.m15915g(interfaceC8062d);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: H */
    public boolean mo15815H(AbstractC6978b1 abstractC6978b1) {
        AbstractC6405j.m14278f(abstractC6978b1, "<this>");
        return AbstractC7399g.m15887I(mo15823P(abstractC6978b1)) != AbstractC7399g.m15887I(mo15863p0(abstractC6978b1));
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: I */
    public /* bridge */ InterfaceC9224s0 mo15816I(InterfaceC8066h interfaceC8066h, int i11) {
        return AbstractC7399g.m15926r(interfaceC8066h, i11);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: J */
    public /* bridge */ boolean mo15817J(InterfaceC8063e interfaceC8063e, InterfaceC8063e interfaceC8063e2) {
        return AbstractC7399g.m15934z(interfaceC8063e, interfaceC8063e2);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: K */
    public boolean mo15818K(InterfaceC8062d interfaceC8062d) {
        AbstractC6405j.m14278f(interfaceC8062d, "<this>");
        AbstractC6977b0 abstractC6977b0M15916h = AbstractC7399g.m15916h(interfaceC8062d);
        return (abstractC6977b0M15916h != null ? AbstractC7399g.m15913e(this, m16212y0(abstractC6977b0M15916h)) : null) != null;
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: L */
    public InterfaceC7001m0 mo15819L(InterfaceC8062d interfaceC8062d) {
        AbstractC6405j.m14278f(interfaceC8062d, "<this>");
        AbstractC6977b0 abstractC6977b0M15916h = AbstractC7399g.m15916h(interfaceC8062d);
        if (abstractC6977b0M15916h == null) {
            abstractC6977b0M15916h = mo15823P(interfaceC8062d);
        }
        return AbstractC7399g.m15904Z(abstractC6977b0M15916h);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: M */
    public /* bridge */ AbstractC6977b0 mo15820M(InterfaceC8063e interfaceC8063e, EnumC8060b enumC8060b) {
        return AbstractC7399g.m15918j(interfaceC8063e, enumC8060b);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: N */
    public /* bridge */ AbstractC6977b0 mo15821N(AbstractC7010r abstractC7010r) {
        return AbstractC7399g.m15908b0(abstractC7010r);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: O */
    public /* bridge */ AbstractC6977b0 mo15822O(AbstractC7010r abstractC7010r) {
        return AbstractC7399g.m15895Q(abstractC7010r);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: P */
    public AbstractC6977b0 mo15823P(InterfaceC8062d interfaceC8062d) {
        AbstractC6977b0 abstractC6977b0M15895Q;
        AbstractC6405j.m14278f(interfaceC8062d, "<this>");
        AbstractC7010r abstractC7010rM15915g = AbstractC7399g.m15915g(interfaceC8062d);
        if (abstractC7010rM15915g != null && (abstractC6977b0M15895Q = AbstractC7399g.m15895Q(abstractC7010rM15915g)) != null) {
            return abstractC6977b0M15895Q;
        }
        AbstractC6977b0 abstractC6977b0M15916h = AbstractC7399g.m15916h(interfaceC8062d);
        AbstractC6405j.m14275c(abstractC6977b0M15916h);
        return abstractC6977b0M15916h;
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: Q */
    public /* bridge */ AbstractC7007p0 mo15824Q(InterfaceC8062d interfaceC8062d, int i11) {
        return AbstractC7399g.m15924p(interfaceC8062d, i11);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: R */
    public /* bridge */ EnumC8069k mo15825R(InterfaceC9224s0 interfaceC9224s0) {
        return AbstractC7399g.m15931w(interfaceC9224s0);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: S */
    public /* bridge */ void mo15826S(InterfaceC8063e interfaceC8063e) {
        AbstractC7399g.m15894P(interfaceC8063e);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: T */
    public /* bridge */ AbstractC6977b0 mo15827T(AbstractC7010r abstractC7010r) {
        return AbstractC7399g.m15908b0(abstractC7010r);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: U */
    public /* bridge */ InterfaceC8065g mo15828U(InterfaceC8063e interfaceC8063e) {
        return AbstractC7399g.m15911d(interfaceC8063e);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: V */
    public AbstractC6978b1 mo15829V(ArrayList arrayList) {
        AbstractC6977b0 abstractC6977b0;
        int size = arrayList.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (AbstractC6978b1) AbstractC7332o.m15748j0(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        boolean z9 = false;
        boolean z11 = false;
        while (it.hasNext()) {
            AbstractC6978b1 abstractC6978b1 = (AbstractC6978b1) it.next();
            z9 = z9 || AbstractC6979c.m15149k(abstractC6978b1);
            if (abstractC6978b1 instanceof AbstractC6977b0) {
                abstractC6977b0 = (AbstractC6977b0) abstractC6978b1;
            } else {
                if (!(abstractC6978b1 instanceof AbstractC7010r)) {
                    throw new C0436e0(7);
                }
                abstractC6977b0 = ((AbstractC7010r) abstractC6978b1).f30101b;
                z11 = true;
            }
            arrayList2.add(abstractC6977b0);
        }
        if (z9) {
            return C7694l.m16251c(EnumC7693k.INTERSECTION_OF_ERROR_TYPES, arrayList.toString());
        }
        C7412t c7412t = C7412t.f31039a;
        if (!z11) {
            return c7412t.m15944b(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(AbstractC6979c.m15136F((AbstractC6978b1) it2.next()));
        }
        return AbstractC6979c.m15144f(c7412t.m15944b(arrayList2), c7412t.m15944b(arrayList3));
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: W */
    public boolean mo15830W(InterfaceC8063e interfaceC8063e) {
        AbstractC6405j.m14278f(interfaceC8063e, "<this>");
        return AbstractC7399g.m15914f(interfaceC8063e) != null;
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: X */
    public void mo15831X(InterfaceC8063e interfaceC8063e, InterfaceC8066h interfaceC8066h) {
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: Y */
    public /* bridge */ void mo15832Y(InterfaceC8063e interfaceC8063e) {
        AbstractC7399g.m15893O(interfaceC8063e);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: Z */
    public /* bridge */ int mo15833Z(InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15898T(interfaceC8066h);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: a */
    public boolean mo15834a(InterfaceC8062d interfaceC8062d) {
        AbstractC6405j.m14278f(interfaceC8062d, "<this>");
        AbstractC6977b0 abstractC6977b0M15916h = AbstractC7399g.m15916h(interfaceC8062d);
        return (abstractC6977b0M15916h != null ? AbstractC7399g.m15914f(abstractC6977b0M15916h) : null) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: a0 */
    public AbstractC7007p0 mo15835a0(InterfaceC8065g interfaceC8065g, int i11) {
        AbstractC6405j.m14278f(interfaceC8065g, "<this>");
        if (interfaceC8065g instanceof InterfaceC8064f) {
            return AbstractC7399g.m15924p((InterfaceC8062d) interfaceC8065g, i11);
        }
        if (interfaceC8065g instanceof C8059a) {
            E e2 = ((C8059a) interfaceC8065g).get(i11);
            AbstractC6405j.m14277e(e2, "get(...)");
            return (AbstractC7007p0) e2;
        }
        throw new IllegalStateException(("unknown type argument list type: " + interfaceC8065g + ArcCommonLog.TAG_COMMA + AbstractC6416u.f28156a.mo14287b(interfaceC8065g.getClass())).toString());
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: b */
    public /* bridge */ boolean mo15836b(InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15880B(interfaceC8066h);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: b0 */
    public /* bridge */ boolean mo15837b0(InterfaceC8062d interfaceC8062d) {
        return AbstractC7399g.m15887I(interfaceC8062d);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: c0 */
    public /* bridge */ InterfaceC8062d mo15838c0(InterfaceC8062d interfaceC8062d) {
        return AbstractC7399g.m15912d0(this, interfaceC8062d);
    }

    @Override // p202hx.InterfaceC5505p
    /* JADX INFO: renamed from: d */
    public AbstractC7022x mo13031d(C8334t0 proto, String flexibleId, AbstractC6977b0 lowerBound, AbstractC6977b0 upperBound) {
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(flexibleId, "flexibleId");
        AbstractC6405j.m14278f(lowerBound, "lowerBound");
        AbstractC6405j.m14278f(upperBound, "upperBound");
        if (flexibleId.equals("kotlin.jvm.PlatformType")) {
            return proto.m20214l(AbstractC9559j.f39255g) ? new C6207i(lowerBound, upperBound) : AbstractC6979c.m15144f(lowerBound, upperBound);
        }
        return C7694l.m16251c(EnumC7693k.ERROR_FLEXIBLE_TYPE, flexibleId, lowerBound.toString(), upperBound.toString());
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: d0 */
    public /* bridge */ AbstractC6977b0 mo15839d0(InterfaceC8063e interfaceC8063e) {
        return AbstractC7399g.m15910c0(interfaceC8063e, true);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: e */
    public AbstractC8039i mo15840e() {
        throw new UnsupportedOperationException("Not supported");
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: e0 */
    public /* bridge */ boolean mo15841e0(InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15882D(interfaceC8066h);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: f */
    public /* bridge */ EnumC8069k mo15842f(AbstractC7007p0 abstractC7007p0) {
        return AbstractC7399g.m15930v(abstractC7007p0);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: f0 */
    public /* bridge */ AbstractC6977b0 mo15843f0(AbstractC7010r abstractC7010r) {
        return AbstractC7399g.m15895Q(abstractC7010r);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: g */
    public /* bridge */ AbstractC7007p0 mo15844g(InterfaceC12894b interfaceC12894b) {
        return AbstractC7399g.m15900V(interfaceC12894b);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: g0 */
    public /* bridge */ Collection mo15845g0(InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15903Y(interfaceC8066h);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: h */
    public /* bridge */ AbstractC6978b1 mo15846h(AbstractC7007p0 abstractC7007p0) {
        return AbstractC7399g.m15928t(this, abstractC7007p0);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: h0 */
    public void mo15847h0(InterfaceC8062d interfaceC8062d) {
        AbstractC6405j.m14278f(interfaceC8062d, "<this>");
        AbstractC7399g.m15915g(interfaceC8062d);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: i */
    public boolean mo15848i(InterfaceC8063e interfaceC8063e) {
        AbstractC6405j.m14278f(interfaceC8063e, "<this>");
        return AbstractC7399g.m15888J(mo15819L(interfaceC8063e)) && !AbstractC7399g.m15889K(interfaceC8063e);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: i0 */
    public /* bridge */ Collection mo15849i0(InterfaceC8063e interfaceC8063e) {
        return AbstractC7399g.m15899U(this, interfaceC8063e);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: j */
    public boolean mo15850j(InterfaceC8061c interfaceC8061c) {
        return interfaceC8061c instanceof C12893a;
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: j0 */
    public /* bridge */ EnumC8060b mo15851j0(InterfaceC8061c interfaceC8061c) {
        return AbstractC7399g.m15919k(interfaceC8061c);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: k */
    public /* bridge */ boolean mo15852k(AbstractC7007p0 abstractC7007p0) {
        return AbstractC7399g.m15892N(abstractC7007p0);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: k0 */
    public /* bridge */ C7393a mo15853k0(InterfaceC8063e interfaceC8063e) {
        return AbstractC7399g.m15902X(this, interfaceC8063e);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: l */
    public boolean mo15854l(InterfaceC8062d interfaceC8062d) {
        AbstractC6405j.m14278f(interfaceC8062d, "<this>");
        return !AbstractC6405j.m14274b(AbstractC7399g.m15904Z(mo15823P(interfaceC8062d)), AbstractC7399g.m15904Z(mo15863p0(interfaceC8062d)));
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: l0 */
    public /* bridge */ C6989g0 mo15855l0(InterfaceC8062d interfaceC8062d) {
        return AbstractC7399g.m15917i(interfaceC8062d);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: m */
    public /* bridge */ boolean mo15856m(InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15886H(interfaceC8066h);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: m0 */
    public /* bridge */ AbstractC6977b0 mo15857m0(AbstractC7022x abstractC7022x) {
        return AbstractC7399g.m15916h(abstractC7022x);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: n */
    public /* bridge */ boolean mo15858n(InterfaceC8061c interfaceC8061c) {
        return AbstractC7399g.m15891M(interfaceC8061c);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: n0 */
    public /* bridge */ AbstractC6978b1 mo15859n0(InterfaceC8064f interfaceC8064f, InterfaceC8064f interfaceC8064f2) {
        return AbstractC7399g.m15921m(this, interfaceC8064f, interfaceC8064f2);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: o */
    public /* bridge */ C7401i mo15860o(InterfaceC8061c interfaceC8061c) {
        return AbstractC7399g.m15906a0(interfaceC8061c);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: o0 */
    public /* bridge */ InterfaceC7001m0 mo15861o0(InterfaceC8063e interfaceC8063e) {
        return AbstractC7399g.m15904Z(interfaceC8063e);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: p */
    public AbstractC6978b1 mo15862p(InterfaceC8062d interfaceC8062d) {
        return AbstractC7399g.m15897S(interfaceC8062d);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: p0 */
    public AbstractC6977b0 mo15863p0(InterfaceC8062d interfaceC8062d) {
        AbstractC6977b0 abstractC6977b0M15908b0;
        AbstractC6405j.m14278f(interfaceC8062d, "<this>");
        AbstractC7010r abstractC7010rM15915g = AbstractC7399g.m15915g(interfaceC8062d);
        if (abstractC7010rM15915g != null && (abstractC6977b0M15908b0 = AbstractC7399g.m15908b0(abstractC7010rM15915g)) != null) {
            return abstractC6977b0M15908b0;
        }
        AbstractC6977b0 abstractC6977b0M15916h = AbstractC7399g.m15916h(interfaceC8062d);
        AbstractC6405j.m14275c(abstractC6977b0M15916h);
        return abstractC6977b0M15916h;
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: q */
    public /* bridge */ InterfaceC8061c mo15864q(AbstractC6977b0 abstractC6977b0) {
        return AbstractC7399g.m15913e(this, abstractC6977b0);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: q0 */
    public boolean mo15865q0(InterfaceC8063e interfaceC8063e) {
        return AbstractC7399g.m15885G(AbstractC7399g.m15904Z(interfaceC8063e));
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: r */
    public /* bridge */ AbstractC6977b0 mo15866r(InterfaceC8063e interfaceC8063e) {
        return AbstractC7399g.m15910c0(interfaceC8063e, false);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: r0 */
    public AbstractC7007p0 mo15867r0(InterfaceC8063e interfaceC8063e, int i11) {
        if (i11 < 0 || i11 >= AbstractC7399g.m15909c(interfaceC8063e)) {
            return null;
        }
        return AbstractC7399g.m15924p(interfaceC8063e, i11);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: s */
    public /* bridge */ boolean mo15868s(InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15885G(interfaceC8066h);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: s0 */
    public /* bridge */ AbstractC6978b1 mo15869s0(InterfaceC8061c interfaceC8061c) {
        return AbstractC7399g.m15896R(interfaceC8061c);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: t */
    public /* bridge */ boolean mo15870t(InterfaceC8062d interfaceC8062d) {
        return AbstractC7399g.m15883E(interfaceC8062d);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: u */
    public boolean mo15871u(InterfaceC8063e interfaceC8063e) {
        AbstractC6405j.m14278f(interfaceC8063e, "<this>");
        return AbstractC7399g.m15880B(AbstractC7399g.m15904Z(interfaceC8063e));
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: v */
    public /* bridge */ boolean mo15872v(InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15888J(interfaceC8066h);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: w */
    public /* bridge */ boolean mo15873w(InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15879A(interfaceC8066h);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: x */
    public /* bridge */ int mo15874x(InterfaceC8062d interfaceC8062d) {
        return AbstractC7399g.m15909c(interfaceC8062d);
    }

    /* JADX INFO: renamed from: x0 */
    public InterfaceC8062d m16211x0(InterfaceC8062d interfaceC8062d) {
        AbstractC6977b0 abstractC6977b0M15910c0;
        AbstractC6405j.m14278f(interfaceC8062d, "<this>");
        AbstractC6977b0 abstractC6977b0M15916h = AbstractC7399g.m15916h(interfaceC8062d);
        return (abstractC6977b0M15916h == null || (abstractC6977b0M15910c0 = AbstractC7399g.m15910c0(abstractC6977b0M15916h, true)) == null) ? interfaceC8062d : abstractC6977b0M15910c0;
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: y */
    public /* bridge */ boolean mo15875y(InterfaceC9224s0 interfaceC9224s0, InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15933y(interfaceC9224s0, interfaceC8066h);
    }

    /* JADX INFO: renamed from: y0 */
    public InterfaceC8064f m16212y0(InterfaceC8063e interfaceC8063e) {
        AbstractC6977b0 abstractC6977b0;
        C7000m c7000mM15914f = AbstractC7399g.m15914f(interfaceC8063e);
        return (c7000mM15914f == null || (abstractC6977b0 = c7000mM15914f.f30092b) == null) ? (InterfaceC8064f) interfaceC8063e : abstractC6977b0;
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: z */
    public int mo15876z(InterfaceC8065g interfaceC8065g) {
        AbstractC6405j.m14278f(interfaceC8065g, "<this>");
        if (interfaceC8065g instanceof InterfaceC8063e) {
            return AbstractC7399g.m15909c((InterfaceC8062d) interfaceC8065g);
        }
        if (interfaceC8065g instanceof C8059a) {
            return ((C8059a) interfaceC8065g).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + interfaceC8065g + ArcCommonLog.TAG_COMMA + AbstractC6416u.f28156a.mo14287b(interfaceC8065g.getClass())).toString());
    }
}
