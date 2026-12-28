package p463ty;

import ac.C0222h;
import androidx.room.C0651j0;
import g10.C5031p;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6417v;
import mu.AbstractC7332o;
import mu.AbstractC7337t;
import p004a3.AbstractC0073a;
import p191hb.C5374f;
import p330ny.C7697b;
import p330ny.C7703h;
import p330ny.InterfaceC7696a;
import p359ow.C8056e;
import p403qr.C8627g;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8733c;
import p434ry.AbstractC9277b;
import p434ry.C9344w;
import p545x9.AbstractC11721f7;
import p545x9.AbstractC11749i;
import p566xx.AbstractC12165o;
import py.InterfaceC8354g;
import sy.AbstractC9563b0;
import sy.AbstractC9564c;
import sy.AbstractC9575m;
import sy.AbstractC9576n;
import sy.C9572j;
import sy.C9583u;
import sy.C9586x;
import sy.InterfaceC9573k;

/* JADX INFO: renamed from: ty.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C9923v extends AbstractC11721f7 implements InterfaceC9573k {

    /* JADX INFO: renamed from: a */
    public final AbstractC9564c f40612a;

    /* JADX INFO: renamed from: b */
    public final EnumC9902a0 f40613b;

    /* JADX INFO: renamed from: c */
    public final C5031p f40614c;

    /* JADX INFO: renamed from: d */
    public final C5374f f40615d;

    /* JADX INFO: renamed from: e */
    public int f40616e;

    /* JADX INFO: renamed from: f */
    public C8056e f40617f;

    /* JADX INFO: renamed from: g */
    public final C9572j f40618g;

    /* JADX INFO: renamed from: h */
    public final C9911j f40619h;

    public C9923v(AbstractC9564c abstractC9564c, EnumC9902a0 mode, C5031p c5031p, InterfaceC8354g descriptor, C8056e c8056e) {
        AbstractC6405j.m14278f(mode, "mode");
        AbstractC6405j.m14278f(descriptor, "descriptor");
        this.f40612a = abstractC9564c;
        this.f40613b = mode;
        this.f40614c = c5031p;
        this.f40615d = abstractC9564c.f39265b;
        this.f40616e = -1;
        this.f40617f = c8056e;
        C9572j c9572j = abstractC9564c.f39264a;
        this.f40618g = c9572j;
        this.f40619h = c9572j.f39291e ? null : new C9911j(descriptor);
    }

    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: A */
    public final float mo17907A() {
        C5031p c5031p = this.f40614c;
        String strM12508t = c5031p.m12508t();
        try {
            float f11 = Float.parseFloat(strM12508t);
            if (this.f40612a.f39264a.f39294h || !(Float.isInfinite(f11) || Float.isNaN(f11))) {
                return f11;
            }
            AbstractC9913l.m19174p(c5031p, Float.valueOf(f11));
            throw null;
        } catch (IllegalArgumentException unused) {
            C5031p.m12479z(c5031p, AbstractC0073a.m155g('\'', "Failed to parse type 'float' for input '", strM12508t), 0, null, 6);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0205 A[EDGE_INSN: B:109:0x0205->B:144:0x025c BREAK  A[LOOP:0: B:22:0x0060->B:84:0x0183]] */
    /* JADX WARN: Code duplicated, block: B:122:0x0228  */
    /* JADX WARN: Code duplicated, block: B:123:0x022a  */
    /* JADX WARN: Code duplicated, block: B:125:0x022e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0233  */
    /* JADX WARN: Code duplicated, block: B:130:0x023a  */
    /* JADX WARN: Code duplicated, block: B:133:0x0240  */
    /* JADX WARN: Code duplicated, block: B:136:0x024f  */
    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: B */
    public final int mo17878B(InterfaceC8354g descriptor) {
        int i11;
        boolean zM12492M;
        int i12;
        int i13;
        int i14;
        AbstractC9564c abstractC9564c = this.f40612a;
        C9572j c9572j = abstractC9564c.f39264a;
        C5031p c5031p = this.f40614c;
        C0222h c0222h = (C0222h) c5031p.f23747c;
        String str = (String) c5031p.f23750f;
        AbstractC6405j.m14278f(descriptor, "descriptor");
        int[] iArr = AbstractC9922u.f40611a;
        EnumC9902a0 enumC9902a0 = this.f40613b;
        int i15 = iArr[enumC9902a0.ordinal()];
        char c11 = ':';
        int i16 = 0;
        int i17 = -1;
        byte b9 = 1;
        if (i15 == 2) {
            int i18 = this.f40616e;
            boolean z9 = i18 % 2 != 0;
            if (z9) {
                i11 = -1;
                if (i18 != -1) {
                    zM12492M = c5031p.m12492M();
                }
                if (c5031p.m12500l()) {
                    if (z9) {
                        if (this.f40616e == i11) {
                            i13 = c5031p.f23746b;
                            if (zM12492M) {
                                C5031p.m12479z(c5031p, "Unexpected leading comma", i13, null, 4);
                                throw null;
                            }
                        } else {
                            i12 = c5031p.f23746b;
                            if (!zM12492M) {
                                C5031p.m12479z(c5031p, "Expected comma after the key-value pair", i12, null, 4);
                                throw null;
                            }
                        }
                    }
                    i17 = this.f40616e + 1;
                    this.f40616e = i17;
                } else {
                    if (!zM12492M && !c9572j.f39296j) {
                        AbstractC9913l.m19169k(c5031p, "object");
                        throw null;
                    }
                    i17 = i11;
                }
            } else {
                i11 = -1;
                c5031p.m12505q(':');
            }
            zM12492M = false;
            if (c5031p.m12500l()) {
                if (z9) {
                    if (this.f40616e == i11) {
                        i13 = c5031p.f23746b;
                        if (zM12492M) {
                            C5031p.m12479z(c5031p, "Unexpected leading comma", i13, null, 4);
                            throw null;
                        }
                    } else {
                        i12 = c5031p.f23746b;
                        if (!zM12492M) {
                            C5031p.m12479z(c5031p, "Expected comma after the key-value pair", i12, null, 4);
                            throw null;
                        }
                    }
                }
                i17 = this.f40616e + 1;
                this.f40616e = i17;
            } else {
                if (!zM12492M) {
                }
                i17 = i11;
            }
        } else if (i15 != 4) {
            boolean zM12492M2 = c5031p.m12492M();
            if (c5031p.m12500l()) {
                int i19 = this.f40616e;
                if (i19 != -1 && !zM12492M2) {
                    C5031p.m12479z(c5031p, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                i17 = i19 + 1;
                this.f40616e = i17;
            } else if (zM12492M2 && !c9572j.f39296j) {
                AbstractC9913l.m19169k(c5031p, "array");
                throw null;
            }
        } else {
            boolean zM12492M3 = c5031p.m12492M();
            while (true) {
                boolean zM12500l = c5031p.m12500l();
                C9911j c9911j = this.f40619h;
                if (zM12500l) {
                    C9572j c9572j2 = this.f40618g;
                    boolean z11 = c9572j2.f39289c;
                    String strM12509u = z11 ? c5031p.m12509u() : c5031p.m12502n();
                    c5031p.m12505q(c11);
                    int iM19167i = AbstractC9913l.m19167i(descriptor, abstractC9564c, strM12509u);
                    if (iM19167i != -3) {
                        if (c9911j != null) {
                            C9344w c9344w = c9911j.f40584a;
                            if (iM19167i < 64) {
                                c9344w.f38359c |= 1 << iM19167i;
                            } else {
                                int i21 = (iM19167i >>> 6) - 1;
                                long[] jArr = c9344w.f38360d;
                                jArr[i21] = jArr[i21] | (1 << (iM19167i & 63));
                            }
                        }
                        i17 = iM19167i;
                        break;
                    }
                    if (!c9572j2.f39288b) {
                        C8056e c8056e = this.f40617f;
                        if (c8056e == null || !AbstractC6405j.m14274b((String) c8056e.f34116b, strM12509u)) {
                            c5031p.m12513y(AbstractC12165o.m21650E(0, 6, str.subSequence(0, c5031p.f23746b).toString(), strM12509u), AbstractC0073a.m155g('\'', "Encountered an unknown key '", strM12509u), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                            throw null;
                        }
                        c8056e.f34116b = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    byte bM12486G = c5031p.m12486G();
                    if (bM12486G == 8 || bM12486G == 6) {
                        while (true) {
                            byte bM12486G2 = c5031p.m12486G();
                            if (bM12486G2 != b9) {
                                if (bM12486G2 == 8 || bM12486G2 == 6) {
                                    i14 = 0;
                                    arrayList.add(Byte.valueOf(bM12486G2));
                                } else {
                                    if (bM12486G2 == 9) {
                                        if (((Number) AbstractC7332o.m15729Q(arrayList)).byteValue() != 8) {
                                            throw AbstractC9913l.m19161c(c5031p.f23746b, str, "found ] instead of } at path: " + c0222h);
                                        }
                                        AbstractC7337t.m15790t(arrayList);
                                    } else if (bM12486G2 == 7) {
                                        if (((Number) AbstractC7332o.m15729Q(arrayList)).byteValue() != 6) {
                                            throw AbstractC9913l.m19161c(c5031p.f23746b, str, "found } instead of ] at path: " + c0222h);
                                        }
                                        AbstractC7337t.m15790t(arrayList);
                                    } else if (bM12486G2 == 10) {
                                        C5031p.m12479z(c5031p, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                        throw null;
                                    }
                                    i14 = 0;
                                }
                                c5031p.m12503o();
                                if (arrayList.size() == 0) {
                                    break;
                                }
                            } else if (z11) {
                                c5031p.m12508t();
                            } else {
                                c5031p.m12502n();
                            }
                            b9 = 1;
                        }
                    } else {
                        c5031p.m12508t();
                        i14 = 0;
                    }
                    zM12492M3 = c5031p.m12492M();
                    i16 = i14;
                    c11 = ':';
                    b9 = 1;
                } else {
                    int i22 = i16;
                    if (zM12492M3 && !c9572j.f39296j) {
                        AbstractC9913l.m19169k(c5031p, "object");
                        throw null;
                    }
                    if (c9911j == null) {
                        i17 = -1;
                        break;
                    }
                    C9344w c9344w2 = c9911j.f40584a;
                    C0651j0 c0651j0 = c9344w2.f38358b;
                    InterfaceC8354g interfaceC8354g = c9344w2.f38357a;
                    int iMo17476j = interfaceC8354g.mo17476j();
                    while (true) {
                        long j11 = c9344w2.f38359c;
                        if (j11 == -1) {
                            if (iMo17476j <= 64) {
                                i17 = -1;
                                break;
                            }
                            long[] jArr2 = c9344w2.f38360d;
                            int length = jArr2.length;
                            int i23 = i22;
                            loop3: while (true) {
                                if (i23 >= length) {
                                    i17 = -1;
                                    break;
                                }
                                int i24 = i23 + 1;
                                int i25 = i24 * 64;
                                long j12 = jArr2[i23];
                                while (true) {
                                    if (j12 != -1) {
                                        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j12);
                                        j12 |= 1 << iNumberOfTrailingZeros;
                                        int i26 = iNumberOfTrailingZeros + i25;
                                        if (((Boolean) c0651j0.invoke(interfaceC8354g, Integer.valueOf(i26))).booleanValue()) {
                                            jArr2[i23] = j12;
                                            i17 = i26;
                                            break;
                                        }
                                    } else {
                                        jArr2[i23] = j12;
                                        i23 = i24;
                                    }
                                }
                            }
                        } else {
                            int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j11);
                            c9344w2.f38359c |= 1 << iNumberOfTrailingZeros2;
                            if (((Boolean) c0651j0.invoke(interfaceC8354g, Integer.valueOf(iNumberOfTrailingZeros2))).booleanValue()) {
                                i17 = iNumberOfTrailingZeros2;
                                break;
                            }
                        }
                    }
                }
            }
        }
        if (enumC9902a0 != EnumC9902a0.MAP) {
            ((int[]) c0222h.f678d)[c0222h.f676b] = i17;
        }
        return i17;
    }

    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: C */
    public final double mo17908C() {
        C5031p c5031p = this.f40614c;
        String strM12508t = c5031p.m12508t();
        try {
            double d11 = Double.parseDouble(strM12508t);
            if (this.f40612a.f39264a.f39294h || !(Double.isInfinite(d11) || Double.isNaN(d11))) {
                return d11;
            }
            AbstractC9913l.m19174p(c5031p, Double.valueOf(d11));
            throw null;
        } catch (IllegalArgumentException unused) {
            C5031p.m12479z(c5031p, AbstractC0073a.m155g('\'', "Failed to parse type 'double' for input '", strM12508t), 0, null, 6);
            throw null;
        }
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: a */
    public final C5374f mo17880a() {
        return this.f40615d;
    }

    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: b */
    public final InterfaceC8731a mo17909b(InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        AbstractC9564c abstractC9564c = this.f40612a;
        EnumC9902a0 enumC9902a0M19173o = AbstractC9913l.m19173o(descriptor, abstractC9564c);
        C5031p c5031p = this.f40614c;
        C0222h c0222h = (C0222h) c5031p.f23747c;
        int i11 = c0222h.f676b + 1;
        c0222h.f676b = i11;
        Object[] objArr = (Object[]) c0222h.f677c;
        if (i11 == objArr.length) {
            int i12 = i11 * 2;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i12);
            AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
            c0222h.f677c = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf((int[]) c0222h.f678d, i12);
            AbstractC6405j.m14277e(iArrCopyOf, "copyOf(...)");
            c0222h.f678d = iArrCopyOf;
        }
        ((Object[]) c0222h.f677c)[i11] = descriptor;
        c5031p.m12505q(enumC9902a0M19173o.begin);
        if (c5031p.m12486G() == 4) {
            C5031p.m12479z(c5031p, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int i13 = AbstractC9922u.f40611a[enumC9902a0M19173o.ordinal()];
        if (i13 == 1 || i13 == 2 || i13 == 3) {
            return new C9923v(abstractC9564c, enumC9902a0M19173o, c5031p, descriptor, this.f40617f);
        }
        return (this.f40613b == enumC9902a0M19173o && abstractC9564c.f39264a.f39291e) ? this : new C9923v(abstractC9564c, enumC9902a0M19173o, c5031p, descriptor, this.f40617f);
    }

    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: c */
    public final void mo17881c(InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        C9572j c9572j = this.f40612a.f39264a;
        if (c9572j.f39288b && descriptor.mo17476j() == 0) {
            while (mo17878B(descriptor) != -1) {
            }
        }
        C5031p c5031p = this.f40614c;
        if (c5031p.m12492M() && !c9572j.f39296j) {
            AbstractC9913l.m19169k(c5031p, "");
            throw null;
        }
        c5031p.m12505q(this.f40613b.end);
        C0222h c0222h = (C0222h) c5031p.f23747c;
        int i11 = c0222h.f676b;
        int[] iArr = (int[]) c0222h.f678d;
        if (iArr[i11] == -2) {
            iArr[i11] = -1;
            c0222h.f676b = i11 - 1;
        }
        int i12 = c0222h.f676b;
        if (i12 != -1) {
            c0222h.f676b = i12 - 1;
        }
    }

    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: f */
    public final boolean mo17910f() {
        boolean z9;
        boolean z11;
        C5031p c5031p = this.f40614c;
        int iM12491L = c5031p.m12491L();
        String str = (String) c5031p.f23750f;
        if (iM12491L == str.length()) {
            C5031p.m12479z(c5031p, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(iM12491L) == '\"') {
            iM12491L++;
            z9 = true;
        } else {
            z9 = false;
        }
        int iM12488I = c5031p.m12488I(iM12491L);
        if (iM12488I >= str.length() || iM12488I == -1) {
            C5031p.m12479z(c5031p, "EOF", 0, null, 6);
            throw null;
        }
        int i11 = iM12488I + 1;
        int iCharAt = str.charAt(iM12488I) | ' ';
        if (iCharAt == 102) {
            c5031p.m12501m(i11, "alse");
            z11 = false;
        } else {
            if (iCharAt != 116) {
                C5031p.m12479z(c5031p, "Expected valid boolean literal prefix, but had '" + c5031p.m12508t() + '\'', 0, null, 6);
                throw null;
            }
            c5031p.m12501m(i11, "rue");
            z11 = true;
        }
        if (!z9) {
            return z11;
        }
        if (c5031p.f23746b == str.length()) {
            C5031p.m12479z(c5031p, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(c5031p.f23746b) == '\"') {
            c5031p.f23746b++;
            return z11;
        }
        C5031p.m12479z(c5031p, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: h */
    public final char mo17911h() {
        C5031p c5031p = this.f40614c;
        String strM12508t = c5031p.m12508t();
        if (strM12508t.length() == 1) {
            return strM12508t.charAt(0);
        }
        C5031p.m12479z(c5031p, AbstractC0073a.m155g('\'', "Expected single char, but got '", strM12508t), 0, null, 6);
        throw null;
    }

    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: i */
    public final int mo17912i(InterfaceC8354g enumDescriptor) {
        AbstractC6405j.m14278f(enumDescriptor, "enumDescriptor");
        return AbstractC9913l.m19168j(enumDescriptor, this.f40612a, mo17914o(), " at path ".concat(((C0222h) this.f40614c.f23747c).m542o()));
    }

    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: l */
    public final Object mo17887l(InterfaceC8354g descriptor, int i11, InterfaceC7696a deserializer, Object obj) {
        C0222h c0222h = (C0222h) this.f40614c.f23747c;
        AbstractC6405j.m14278f(descriptor, "descriptor");
        AbstractC6405j.m14278f(deserializer, "deserializer");
        boolean z9 = this.f40613b == EnumC9902a0.MAP && (i11 & 1) == 0;
        if (z9) {
            int[] iArr = (int[]) c0222h.f678d;
            int i12 = c0222h.f676b;
            if (iArr[i12] == -2) {
                ((Object[]) c0222h.f677c)[i12] = C9914m.f40587a;
            }
        }
        Object objMo17887l = super.mo17887l(descriptor, i11, deserializer, obj);
        if (z9) {
            int[] iArr2 = (int[]) c0222h.f678d;
            int i13 = c0222h.f676b;
            if (iArr2[i13] != -2) {
                int i14 = i13 + 1;
                c0222h.f676b = i14;
                Object[] objArr = (Object[]) c0222h.f677c;
                if (i14 == objArr.length) {
                    int i15 = i14 * 2;
                    Object[] objArrCopyOf = Arrays.copyOf(objArr, i15);
                    AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
                    c0222h.f677c = objArrCopyOf;
                    int[] iArrCopyOf = Arrays.copyOf((int[]) c0222h.f678d, i15);
                    AbstractC6405j.m14277e(iArrCopyOf, "copyOf(...)");
                    c0222h.f678d = iArrCopyOf;
                }
            }
            Object[] objArr2 = (Object[]) c0222h.f677c;
            int i16 = c0222h.f676b;
            objArr2[i16] = objMo17887l;
            ((int[]) c0222h.f678d)[i16] = -2;
        }
        return objMo17887l;
    }

    @Override // sy.InterfaceC9573k
    /* JADX INFO: renamed from: m */
    public final AbstractC9575m mo18714m() {
        return new C8627g(this.f40612a.f39264a, this.f40614c).m17744c();
    }

    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: n */
    public final int mo17913n() {
        C5031p c5031p = this.f40614c;
        long jM12506r = c5031p.m12506r();
        int i11 = (int) jM12506r;
        if (jM12506r == i11) {
            return i11;
        }
        C5031p.m12479z(c5031p, "Failed to parse int for input '" + jM12506r + '\'', 0, null, 6);
        throw null;
    }

    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: o */
    public final String mo17914o() {
        boolean z9 = this.f40618g.f39289c;
        C5031p c5031p = this.f40614c;
        return z9 ? c5031p.m12509u() : c5031p.m12507s();
    }

    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: p */
    public final long mo17915p() {
        return this.f40614c.m12506r();
    }

    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: q */
    public final boolean mo17916q() {
        C9911j c9911j = this.f40619h;
        if (!(c9911j != null ? c9911j.f40585b : false)) {
            C5031p c5031p = this.f40614c;
            int iM12488I = c5031p.m12488I(c5031p.m12491L());
            String str = (String) c5031p.f23750f;
            int length = str.length() - iM12488I;
            boolean z9 = false;
            if (length >= 4 && iM12488I != -1) {
                for (int i11 = 0; i11 < 4; i11++) {
                    if ("null".charAt(i11) == str.charAt(iM12488I + i11)) {
                    }
                }
                if (length <= 4 || AbstractC9913l.m19164f(str.charAt(iM12488I + 4)) != 0) {
                    z9 = true;
                    c5031p.f23746b = iM12488I + 4;
                }
            }
            if (!z9) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0123  */
    /* JADX WARN: Code duplicated, block: B:41:0x0124  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x0124, please report this as an issue */
    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: r */
    public final Object mo17917r(InterfaceC7696a deserializer) {
        String message;
        AbstractC9564c abstractC9564c = this.f40612a;
        C5031p c5031p = this.f40614c;
        C0222h c0222h = (C0222h) c5031p.f23747c;
        AbstractC6405j.m14278f(deserializer, "deserializer");
        try {
            if (!(deserializer instanceof AbstractC9277b)) {
                return deserializer.deserialize(this);
            }
            String strM19165g = AbstractC9913l.m19165g(((AbstractC9277b) deserializer).getDescriptor(), abstractC9564c);
            String strM12485F = c5031p.m12485F(strM19165g, this.f40618g.f39289c);
            String strMo18710e = null;
            if (strM12485F != null) {
                try {
                    InterfaceC7696a interfaceC7696aM21057a = AbstractC11749i.m21057a((AbstractC9277b) deserializer, this, strM12485F);
                    C8056e c8056e = new C8056e((char) 0, 17);
                    c8056e.f34116b = strM19165g;
                    this.f40617f = c8056e;
                    return interfaceC7696aM21057a.deserialize(this);
                } catch (C7703h e2) {
                    String message2 = e2.getMessage();
                    AbstractC6405j.m14275c(message2);
                    String strM21656K = AbstractC12165o.m21656K(AbstractC12165o.m21667V(message2, '\n'), ".");
                    String message3 = e2.getMessage();
                    AbstractC6405j.m14275c(message3);
                    C5031p.m12479z(c5031p, strM21656K, 0, AbstractC12165o.m21663R('\n', message3, ""), 2);
                    throw null;
                }
            }
            if (!(deserializer instanceof AbstractC9277b)) {
                return deserializer.deserialize(this);
            }
            String strM19165g2 = AbstractC9913l.m19165g(((AbstractC9277b) deserializer).getDescriptor(), abstractC9564c);
            AbstractC9575m abstractC9575mMo18714m = mo18714m();
            String strMo17473g = ((AbstractC9277b) deserializer).getDescriptor().mo17473g();
            if (abstractC9575mMo18714m instanceof C9586x) {
                C9586x c9586x = (C9586x) abstractC9575mMo18714m;
                AbstractC9575m abstractC9575m = (AbstractC9575m) c9586x.get(strM19165g2);
                if (abstractC9575m != null) {
                    AbstractC9563b0 abstractC9563b0M18720f = AbstractC9576n.m18720f(abstractC9575m);
                    if (!(abstractC9563b0M18720f instanceof C9583u)) {
                        strMo18710e = abstractC9563b0M18720f.mo18710e();
                    }
                }
                try {
                    return AbstractC9913l.m19172n(abstractC9564c, strM19165g2, c9586x, AbstractC11749i.m21057a((AbstractC9277b) deserializer, this, strMo18710e));
                } catch (C7703h e11) {
                    String message4 = e11.getMessage();
                    AbstractC6405j.m14275c(message4);
                    throw AbstractC9913l.m19161c(-1, c9586x.toString(), message4);
                }
            }
            StringBuilder sb2 = new StringBuilder("Expected ");
            C6417v c6417v = AbstractC6416u.f28156a;
            sb2.append(c6417v.mo14287b(C9586x.class).mo14268k());
            sb2.append(", but had ");
            sb2.append(c6417v.mo14287b(abstractC9575mMo18714m.getClass()).mo14268k());
            sb2.append(" as the serialized body of ");
            sb2.append(strMo17473g);
            sb2.append(" at element: ");
            sb2.append(c0222h.m542o());
            throw AbstractC9913l.m19161c(-1, abstractC9575mMo18714m.toString(), sb2.toString());
            message = e.getMessage();
            AbstractC6405j.m14275c(message);
            if (AbstractC12165o.m21672s(message, "at path", false)) {
                throw e;
            }
            throw new C7697b(e.f32176a, e.getMessage() + " at path: " + c0222h.m542o(), e);
        } catch (C7697b e12) {
            message = e12.getMessage();
            AbstractC6405j.m14275c(message);
            if (AbstractC12165o.m21672s(message, "at path", false)) {
                throw e12;
            }
            throw new C7697b(e12.f32176a, e12.getMessage() + " at path: " + c0222h.m542o(), e12);
        }
    }

    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: v */
    public final InterfaceC8733c mo17918v(InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return AbstractC9926y.m19179a(descriptor) ? new C9909h(this.f40614c, this.f40612a) : this;
    }

    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: w */
    public final byte mo17919w() {
        C5031p c5031p = this.f40614c;
        long jM12506r = c5031p.m12506r();
        byte b9 = (byte) jM12506r;
        if (jM12506r == b9) {
            return b9;
        }
        C5031p.m12479z(c5031p, "Failed to parse byte for input '" + jM12506r + '\'', 0, null, 6);
        throw null;
    }

    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: z */
    public final short mo17920z() {
        C5031p c5031p = this.f40614c;
        long jM12506r = c5031p.m12506r();
        short s5 = (short) jM12506r;
        if (jM12506r == s5) {
            return s5;
        }
        C5031p.m12479z(c5031p, "Failed to parse short for input '" + jM12506r + '\'', 0, null, 6);
        throw null;
    }
}
