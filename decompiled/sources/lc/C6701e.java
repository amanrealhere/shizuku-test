package lc;

import aq.C0726b0;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import g10.C5031p;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import nc.C7521a;
import nc.C7522b;
import p004a3.C0076d;
import p115e8.C4206c;
import p137f3.C4544j;
import p240jc.AbstractC6130g;
import p240jc.AbstractC6139p;
import p240jc.C6124a;
import p240jc.C6125b;
import p240jc.C6126c;
import p240jc.C6127d;
import p240jc.C6129f;
import p240jc.C6131h;
import p306m8.C7238b;
import p342oc.AbstractC7853a;
import p342oc.AbstractC7868p;
import p342oc.C7869q;
import p342oc.C7873u;
import p373pc.C8218c;
import p373pc.InterfaceC8220e;
import p392qc.AbstractC8564e;
import p392qc.C8561b;
import p392qc.C8563d;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: lc.e */
/* JADX INFO: loaded from: classes.dex */
public final class C6701e extends AbstractC6727z {

    /* JADX INFO: renamed from: H */
    public final boolean f29266H;

    /* JADX INFO: renamed from: L */
    public final InterfaceC8220e f29267L;

    /* JADX INFO: renamed from: e */
    public final C7869q f29268e;

    /* JADX INFO: renamed from: f */
    public final C0726b0 f29269f;

    /* JADX INFO: renamed from: s */
    public C5031p f29270s;

    public C6701e(C7869q c7869q, C0726b0 c0726b0, boolean z9, InterfaceC8220e interfaceC8220e) {
        super(4, -1);
        if (c7869q == null) {
            throw new NullPointerException("ref == null");
        }
        if (interfaceC8220e == null) {
            throw new NullPointerException("throwsList == null");
        }
        this.f29268e = c7869q;
        this.f29269f = c0726b0;
        this.f29266H = z9;
        this.f29267L = interfaceC8220e;
        this.f29270s = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: a */
    public final void mo14818a(C6703f c6703f) {
        C6726y c6726y = c6703f.f29284l;
        C6696b0 c6696b0 = c6703f.f29278f;
        C0726b0 c0726b0 = this.f29269f;
        c0726b0.getClass();
        ((C4544j) c0726b0.f3519b).getClass();
        C7522b c7522b = (C7522b) ((C7238b) ((C0076d) c0726b0.f3520c).f178b).f30697b;
        int length = c7522b.f36185b.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (((AbstractC8564e) ((C7521a) c7522b.m17672d(i11)).f31413b.m16055g().mo16054d()).f36185b.length != 0) {
                C0076d c0076d = (C0076d) c0726b0.f3520c;
                c0076d.getClass();
                HashSet hashSet = new HashSet(20);
                C7522b c7522b2 = (C7522b) ((C7238b) c0076d.f178b).f30697b;
                int length2 = c7522b2.f36185b.length;
                for (int i12 = 0; i12 < length2; i12++) {
                    InterfaceC8220e interfaceC8220eMo16054d = ((C7521a) c7522b2.m17672d(i12)).f31413b.m16055g().mo16054d();
                    int length3 = ((AbstractC8564e) interfaceC8220eMo16054d).f36185b.length;
                    for (int i13 = 0; i13 < length3; i13++) {
                        hashSet.add(interfaceC8220eMo16054d.getType(i13));
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    c6696b0.m14838q((C8218c) it.next());
                }
                this.f29270s = new C5031p(c0726b0);
                break;
            }
        }
        C4544j c4544j = (C4544j) c0726b0.f3519b;
        c4544j.getClass();
        HashSet hashSet2 = new HashSet(20);
        for (AbstractC6130g abstractC6130g : c4544j.f22298b) {
            if (abstractC6130g instanceof C6129f) {
                hashSet2.add(((C6129f) abstractC6130g).f27246f);
            } else if (abstractC6130g instanceof AbstractC6139p) {
                throw null;
            }
        }
        Iterator it2 = hashSet2.iterator();
        while (it2.hasNext()) {
            c6703f.m14849a((AbstractC7853a) it2.next());
        }
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: b */
    public final EnumC6718q mo14819b() {
        return EnumC6718q.TYPE_CODE_ITEM;
    }

    @Override // lc.AbstractC6727z
    /* JADX INFO: renamed from: i */
    public final void mo14821i(C6726y c6726y, int i11) {
        int iM11609Q;
        C6703f c6703f = c6726y.f29259b;
        C4206c c4206c = new C4206c(21, c6703f);
        C0726b0 c0726b0 = this.f29269f;
        for (AbstractC6130g abstractC6130g : ((C4544j) c0726b0.f3519b).f22298b) {
            if (abstractC6130g instanceof C6129f) {
                C6129f c6129f = (C6129f) abstractC6130g;
                AbstractC7853a abstractC7853a = c6129f.f27246f;
                int iM11609Q2 = c4206c.m11609Q(abstractC7853a);
                if (iM11609Q2 >= 0) {
                    c6129f.m13906n(iM11609Q2);
                }
                if ((abstractC7853a instanceof AbstractC7868p) && (iM11609Q = c4206c.m11609Q(((AbstractC7868p) abstractC7853a).f32737a)) >= 0) {
                    c6129f.m13905m(iM11609Q);
                }
            }
        }
        C5031p c5031p = this.f29270s;
        int length = 0;
        if (c5031p != null) {
            c5031p.m12481B();
            C6696b0 c6696b0 = c6703f.f29278f;
            int length2 = ((C6127d) c5031p.f23748d).f36185b.length;
            c5031p.f23749e = new TreeMap();
            for (int i12 = 0; i12 < length2; i12++) {
                ((TreeMap) c5031p.f23749e).put(((C6126c) ((C6127d) c5031p.f23748d).m17672d(i12)).f27244c, null);
            }
            if (((TreeMap) c5031p.f23749e).size() > 65535) {
                throw new UnsupportedOperationException("too many catch handlers");
            }
            C8561b c8561b = new C8561b();
            c5031p.f23746b = c8561b.m17669m(((TreeMap) c5031p.f23749e).size());
            for (Map.Entry entry : ((TreeMap) c5031p.f23749e).entrySet()) {
                C6125b c6125b = (C6125b) entry.getKey();
                Object[] objArr = c6125b.f36185b;
                int length3 = objArr.length;
                int length4 = objArr.length;
                boolean zEquals = length4 == 0 ? false : ((C6124a) c6125b.m17672d(length4 - 1)).f27239a.equals(C7873u.f32747d);
                entry.setValue(Integer.valueOf(c8561b.f36180c));
                if (zEquals) {
                    c8561b.m17668l(-(length3 - 1));
                    length3--;
                } else {
                    c8561b.m17668l(length3);
                }
                for (int i13 = 0; i13 < length3; i13++) {
                    C6124a c6124a = (C6124a) c6125b.m17672d(i13);
                    c8561b.m17669m(c6696b0.m14834m(c6124a.f27239a));
                    c8561b.m17669m(c6124a.f27240b);
                }
                if (zEquals) {
                    c8561b.m17669m(((C6124a) c6125b.m17672d(length3)).f27240b);
                }
            }
            int i14 = c8561b.f36180c;
            byte[] bArr = new byte[i14];
            System.arraycopy(c8561b.f36179b, 0, bArr, 0, i14);
            c5031p.f23750f = bArr;
            C5031p c5031p2 = this.f29270s;
            c5031p2.m12481B();
            length = (((C6127d) c5031p2.f23748d).f36185b.length * 8) + ((byte[]) c5031p2.f23750f).length;
        }
        c0726b0.m2233S();
        int iM13913g = ((C6131h) c0726b0.f3522e).m13913g();
        if ((iM13913g & 1) != 0) {
            iM13913g++;
        }
        m14871j((iM13913g * 2) + 16 + length);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0138  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // lc.AbstractC6727z
    /* JADX INFO: renamed from: k */
    public final void mo14822k(C6703f c6703f, C8561b c8561b) {
        int length;
        boolean z9;
        int i11;
        String string;
        boolean zM17661d = c8561b.m17661d();
        C0726b0 c0726b0 = this.f29269f;
        c0726b0.m2233S();
        int i12 = ((C6131h) c0726b0.f3522e).f27253c;
        c0726b0.m2233S();
        C6131h c6131h = (C6131h) c0726b0.f3522e;
        int length2 = c6131h.f36185b.length;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            if (i14 >= length2) {
                break;
            }
            AbstractC6130g abstractC6130g = (AbstractC6130g) c6131h.m17672d(i14);
            if (abstractC6130g instanceof C6129f) {
                AbstractC7853a abstractC7853a = ((C6129f) abstractC6130g).f27246f;
                if (abstractC7853a instanceof C7869q) {
                    int iM16612f = ((C7869q) abstractC7853a).m16612f(abstractC6130g.f27250b.f27255b == 113);
                    if (iM16612f > i15) {
                        i15 = iM16612f;
                    }
                }
            }
            i14++;
        }
        boolean z11 = this.f29266H;
        C7869q c7869q = this.f29268e;
        int iM16612f2 = c7869q.m16612f(z11);
        c0726b0.m2233S();
        int iM13913g = ((C6131h) c0726b0.f3522e).m13913g();
        boolean z12 = (iM13913g & 1) != 0;
        C5031p c5031p = this.f29270s;
        if (c5031p == null) {
            length = 0;
        } else {
            c5031p.m12481B();
            length = ((C6127d) c5031p.f23748d).f36185b.length;
        }
        if (zM17661d) {
            c8561b.m17659b(0, m14869g() + ' ' + c7869q.mo13896a());
            c8561b.m17659b(2, "  registers_size: ".concat(AbstractC11828o6.m21129b(i12)));
            c8561b.m17659b(2, "  ins_size:       ".concat(AbstractC11828o6.m21129b(iM16612f2)));
            c8561b.m17659b(2, "  outs_size:      ".concat(AbstractC11828o6.m21129b(i15)));
            c8561b.m17659b(2, "  tries_size:     ".concat(AbstractC11828o6.m21129b(length)));
            c8561b.m17659b(4, "  debug_off:      ".concat(AbstractC11828o6.m21130c(0)));
            c8561b.m17659b(4, "  insns_size:     ".concat(AbstractC11828o6.m21130c(iM13913g)));
            InterfaceC8220e interfaceC8220e = this.f29267L;
            AbstractC8564e abstractC8564e = (AbstractC8564e) interfaceC8220e;
            if (abstractC8564e.f36185b.length != 0) {
                StringBuilder sb2 = new StringBuilder("  throws ");
                int length3 = abstractC8564e.f36185b.length;
                if (length3 == 0) {
                    string = "<empty>";
                    z9 = zM17661d;
                } else {
                    StringBuffer stringBuffer = new StringBuffer(100);
                    int i16 = 0;
                    while (i16 < length3) {
                        boolean z13 = zM17661d;
                        if (i16 != 0) {
                            stringBuffer.append(ArcCommonLog.TAG_COMMA);
                        }
                        stringBuffer.append(interfaceC8220e.getType(i16).mo13896a());
                        i16++;
                        zM17661d = z13;
                    }
                    z9 = zM17661d;
                    string = stringBuffer.toString();
                }
                sb2.append(string);
                i13 = 0;
                c8561b.m17659b(0, sb2.toString());
            } else {
                z9 = zM17661d;
            }
        } else {
            z9 = zM17661d;
        }
        c8561b.m17667k(i12);
        c8561b.m17667k(iM16612f2);
        c8561b.m17667k(i15);
        c8561b.m17667k(length);
        c8561b.m17666j(i13);
        c8561b.m17666j(iM13913g);
        c0726b0.m2233S();
        try {
            ((C6131h) c0726b0.f3522e).m13914h(c8561b);
            if (this.f29270s != null) {
                if (z12) {
                    if (z9) {
                        c8561b.m17659b(2, "  padding: 0");
                    }
                    c8561b.m17667k(0);
                }
                C5031p c5031p2 = this.f29270s;
                c5031p2.m12481B();
                if (c8561b.m17661d()) {
                    c5031p2.m12481B();
                    int length4 = ((C6127d) c5031p2.f23748d).f36185b.length;
                    c8561b.m17659b(0, "  tries:");
                    for (int i17 = 0; i17 < length4; i17++) {
                        C6126c c6126c = (C6126c) ((C6127d) c5031p2.f23748d).m17672d(i17);
                        C6125b c6125b = c6126c.f27244c;
                        StringBuilder sb3 = new StringBuilder("    try ");
                        int i18 = c6126c.f27242a;
                        sb3.append(i18 == ((char) i18) ? AbstractC11828o6.m21129b(i18) : AbstractC11828o6.m21130c(i18));
                        sb3.append("..");
                        int i19 = c6126c.f27243b;
                        sb3.append(i19 == ((char) i19) ? AbstractC11828o6.m21129b(i19) : AbstractC11828o6.m21130c(i19));
                        String string2 = sb3.toString();
                        String strM13898h = c6125b.m13898h("    ", "");
                        c8561b.m17659b(6, string2);
                        c8561b.m17659b(2, strM13898h);
                    }
                    i11 = 0;
                    c8561b.m17659b(0, "  handlers:");
                    c8561b.m17659b(c5031p2.f23746b, "    size: ".concat(AbstractC11828o6.m21129b(((TreeMap) c5031p2.f23749e).size())));
                    C6125b c6125b2 = null;
                    int i21 = 0;
                    for (Map.Entry entry : ((TreeMap) c5031p2.f23749e).entrySet()) {
                        C6125b c6125b3 = (C6125b) entry.getKey();
                        int iIntValue = ((Integer) entry.getValue()).intValue();
                        if (c6125b2 != null) {
                            c8561b.m17659b(iIntValue - i21, c6125b2.m13898h("    ", AbstractC11828o6.m21129b(i21).concat(": ")));
                        }
                        i21 = iIntValue;
                        c6125b2 = c6125b3;
                    }
                    c8561b.m17659b(((byte[]) c5031p2.f23750f).length - i21, c6125b2.m13898h("    ", AbstractC11828o6.m21129b(i21).concat(": ")));
                } else {
                    i11 = 0;
                }
                int length5 = ((C6127d) c5031p2.f23748d).f36185b.length;
                while (i11 < length5) {
                    C6126c c6126c2 = (C6126c) ((C6127d) c5031p2.f23748d).m17672d(i11);
                    int i22 = c6126c2.f27242a;
                    int i23 = c6126c2.f27243b;
                    int i24 = i23 - i22;
                    if (i24 >= 65536) {
                        throw new UnsupportedOperationException("bogus exception range: " + AbstractC11828o6.m21130c(i22) + ".." + AbstractC11828o6.m21130c(i23));
                    }
                    c8561b.m17666j(i22);
                    c8561b.m17667k(i24);
                    c8561b.m17667k(((Integer) ((TreeMap) c5031p2.f23749e).get(c6126c2.f27244c)).intValue());
                    i11++;
                }
                c8561b.m17664h((byte[]) c5031p2.f23750f);
            }
        } catch (RuntimeException e2) {
            throw C8563d.m17671a(e2, "...while writing instructions for " + c7869q.mo13896a());
        }
    }

    public final String toString() {
        return "CodeItem{" + this.f29268e.mo13896a() + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
