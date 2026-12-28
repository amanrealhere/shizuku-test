package com.google.protobuf;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.Arrays;
import java.util.Collections;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: com.google.protobuf.k4 */
/* JADX INFO: loaded from: classes.dex */
public final class C1878k4 extends AbstractC1902m4 implements Comparable, InterfaceC1903m5 {

    /* JADX INFO: renamed from: V1 */
    public static final EnumC2004ua[] f7725V1 = EnumC2004ua.values();

    /* JADX INFO: renamed from: H */
    public final boolean f7726H;

    /* JADX INFO: renamed from: L */
    public EnumC1866j4 f7727L;

    /* JADX INFO: renamed from: M */
    public C1757a4 f7728M;

    /* JADX INFO: renamed from: Q */
    public C1757a4 f7729Q;

    /* JADX INFO: renamed from: X */
    public final C1926o4 f7730X;

    /* JADX INFO: renamed from: Y */
    public C1818f4 f7731Y;

    /* JADX INFO: renamed from: Z */
    public Object f7732Z;

    /* JADX INFO: renamed from: c */
    public final int f7733c;

    /* JADX INFO: renamed from: d */
    public final C2007v1 f7734d;

    /* JADX INFO: renamed from: e */
    public final String f7735e;

    /* JADX INFO: renamed from: f */
    public final C1890l4 f7736f;

    /* JADX INFO: renamed from: s */
    public final C1757a4 f7737s;

    static {
        if (EnumC1866j4.types.length != EnumC1995u1.values().length) {
            throw new RuntimeException("descriptor.proto has a new declared type but Descriptors.java wasn't updated.");
        }
    }

    public C1878k4(C2007v1 c2007v1, C1890l4 c1890l4, C1757a4 c1757a4, int i11, boolean z9) throws C1794d4 {
        this.f7817a = c1757a4;
        this.f7733c = i11;
        this.f7734d = c2007v1;
        this.f7735e = AbstractC1950q4.m4488a(c1890l4, c1757a4, c2007v1.m4683Q());
        this.f7736f = c1890l4;
        if (c2007v1.m4694b0()) {
            EnumC1995u1 enumC1995u1M4655b = EnumC1995u1.m4655b(c2007v1.f8156s);
            this.f7727L = EnumC1866j4.m4161c(enumC1995u1M4655b == null ? EnumC1995u1.TYPE_DOUBLE : enumC1995u1M4655b);
        }
        this.f7726H = c2007v1.f8151Z;
        if (c2007v1.f8154e <= 0) {
            throw new C1794d4(this, "Field numbers must be positive integers.");
        }
        if (z9) {
            if (!c2007v1.m4687U()) {
                throw new C1794d4(this, "FieldDescriptorProto.extendee not set for extension field.");
            }
            this.f7728M = null;
            if (c1757a4 != null) {
                this.f7737s = c1757a4;
            } else {
                this.f7737s = null;
                this.f7817a = c1890l4;
            }
            if (c2007v1.m4691Y()) {
                throw new C1794d4(this, "FieldDescriptorProto.oneof_index set for extension field.");
            }
            this.f7730X = null;
        } else {
            if (c2007v1.m4687U()) {
                throw new C1794d4(this, "FieldDescriptorProto.extendee set for non-extension field.");
            }
            this.f7728M = c1757a4;
            if (c2007v1.m4691Y()) {
                int i12 = c2007v1.f8147Q;
                if (i12 < 0 || i12 >= c1757a4.f7409c.f7529M.size()) {
                    throw new C1794d4(this, "FieldDescriptorProto.oneof_index is out of range for type ".concat(c1757a4.f7409c.m3997N()));
                }
                C1926o4 c1926o4 = (C1926o4) c1757a4.m3907p().get(c2007v1.f8147Q);
                this.f7730X = c1926o4;
                c1926o4.f7892H++;
                this.f7817a = c1926o4;
            } else {
                this.f7730X = null;
            }
            this.f7737s = null;
        }
        c1890l4.f7788M.m584f(this);
    }

    /* JADX INFO: renamed from: k */
    public static void m4194k(C1878k4 c1878k4) throws C1794d4 {
        C1890l4 c1890l4 = c1878k4.f7736f;
        C2007v1 c2007v1 = c1878k4.f7734d;
        if (c2007v1.m4687U()) {
            AbstractC1902m4 abstractC1902m4M590n = c1890l4.f7788M.m590n(c2007v1.m4681O(), c1878k4, EnumC1782c4.TYPES_ONLY);
            if (!(abstractC1902m4M590n instanceof C1757a4)) {
                throw new C1794d4(c1878k4, "\"" + c2007v1.m4681O() + "\" is not a message type.");
            }
            C1757a4 c1757a4 = (C1757a4) abstractC1902m4M590n;
            c1878k4.f7728M = c1757a4;
            int i11 = c2007v1.f8154e;
            int iBinarySearch = Arrays.binarySearch(c1757a4.f7405V1, i11);
            if (iBinarySearch < 0) {
                iBinarySearch = (~iBinarySearch) - 1;
            }
            if (iBinarySearch < 0 || i11 >= c1757a4.f7413h2[iBinarySearch]) {
                StringBuilder sb2 = new StringBuilder("\"");
                sb2.append(c1878k4.f7728M.f7411e);
                sb2.append("\" does not declare ");
                throw new C1794d4(c1878k4, AbstractC6317a.m14169m(sb2, c2007v1.f8154e, " as an extension number."));
            }
        }
        if (c2007v1.m4695c0()) {
            AbstractC1902m4 abstractC1902m4M590n2 = c1890l4.f7788M.m590n(c2007v1.m4685S(), c1878k4, EnumC1782c4.TYPES_ONLY);
            if (!c2007v1.m4694b0()) {
                if (abstractC1902m4M590n2 instanceof C1757a4) {
                    c1878k4.f7727L = EnumC1866j4.MESSAGE;
                } else {
                    if (!(abstractC1902m4M590n2 instanceof C1818f4)) {
                        throw new C1794d4(c1878k4, "\"" + c2007v1.m4685S() + "\" is not a type.");
                    }
                    c1878k4.f7727L = EnumC1866j4.ENUM;
                }
            }
            if (c1878k4.f7727L.m4162b() == EnumC1854i4.MESSAGE) {
                if (!(abstractC1902m4M590n2 instanceof C1757a4)) {
                    throw new C1794d4(c1878k4, "\"" + c2007v1.m4685S() + "\" is not a message type.");
                }
                c1878k4.f7729Q = (C1757a4) abstractC1902m4M590n2;
                if (c2007v1.m4686T()) {
                    throw new C1794d4(c1878k4, "Messages can't have default values.");
                }
            } else {
                if (c1878k4.f7727L.m4162b() != EnumC1854i4.ENUM) {
                    throw new C1794d4(c1878k4, "Field with primitive type has type_name.");
                }
                if (!(abstractC1902m4M590n2 instanceof C1818f4)) {
                    throw new C1794d4(c1878k4, "\"" + c2007v1.m4685S() + "\" is not an enum type.");
                }
                c1878k4.f7731Y = (C1818f4) abstractC1902m4M590n2;
            }
        } else if (c1878k4.f7727L.m4162b() == EnumC1854i4.MESSAGE || c1878k4.f7727L.m4162b() == EnumC1854i4.ENUM) {
            throw new C1794d4(c1878k4, "Field with message or enum type missing type_name.");
        }
        if (c2007v1.m4684R().f7639f && !c1878k4.m4211w()) {
            throw new C1794d4(c1878k4, "[packed = true] can only be specified for repeated primitive fields.");
        }
        if (!c2007v1.m4686T()) {
            if (c1878k4.m4213y()) {
                c1878k4.f7732Z = Collections.EMPTY_LIST;
                return;
            }
            int i12 = AbstractC2057z3.f8348b[c1878k4.f7727L.m4162b().ordinal()];
            if (i12 == 1) {
                c1878k4.f7732Z = Collections.unmodifiableList(Arrays.asList(c1878k4.f7731Y.f7566f)).get(0);
                return;
            } else if (i12 != 2) {
                c1878k4.f7732Z = c1878k4.f7727L.m4162b().defaultDefault;
                return;
            } else {
                c1878k4.f7732Z = null;
                return;
            }
        }
        if (c1878k4.m4213y()) {
            throw new C1794d4(c1878k4, "Repeated fields cannot have default values.");
        }
        try {
            switch (AbstractC2057z3.f8347a[c1878k4.f7727L.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    c1878k4.f7732Z = Integer.valueOf((int) AbstractC1979s9.m4612c(c2007v1.m4680N(), true, false));
                    return;
                case 4:
                case 5:
                    c1878k4.f7732Z = Integer.valueOf((int) AbstractC1979s9.m4612c(c2007v1.m4680N(), false, false));
                    return;
                case 6:
                case 7:
                case 8:
                    c1878k4.f7732Z = Long.valueOf(AbstractC1979s9.m4612c(c2007v1.m4680N(), true, true));
                    return;
                case 9:
                case 10:
                    c1878k4.f7732Z = Long.valueOf(AbstractC1979s9.m4612c(c2007v1.m4680N(), false, true));
                    return;
                case 11:
                    if (c2007v1.m4680N().equals("inf")) {
                        c1878k4.f7732Z = Float.valueOf(Float.POSITIVE_INFINITY);
                        return;
                    }
                    if (c2007v1.m4680N().equals("-inf")) {
                        c1878k4.f7732Z = Float.valueOf(Float.NEGATIVE_INFINITY);
                        return;
                    } else if (c2007v1.m4680N().equals("nan")) {
                        c1878k4.f7732Z = Float.valueOf(Float.NaN);
                        return;
                    } else {
                        c1878k4.f7732Z = Float.valueOf(c2007v1.m4680N());
                        return;
                    }
                case 12:
                    if (c2007v1.m4680N().equals("inf")) {
                        c1878k4.f7732Z = Double.valueOf(Double.POSITIVE_INFINITY);
                        return;
                    }
                    if (c2007v1.m4680N().equals("-inf")) {
                        c1878k4.f7732Z = Double.valueOf(Double.NEGATIVE_INFINITY);
                        return;
                    } else if (c2007v1.m4680N().equals("nan")) {
                        c1878k4.f7732Z = Double.valueOf(Double.NaN);
                        return;
                    } else {
                        c1878k4.f7732Z = Double.valueOf(c2007v1.m4680N());
                        return;
                    }
                case 13:
                    c1878k4.f7732Z = Boolean.valueOf(c2007v1.m4680N());
                    return;
                case 14:
                    c1878k4.f7732Z = c2007v1.m4680N();
                    return;
                case 15:
                    try {
                        c1878k4.f7732Z = AbstractC1979s9.m4613d(c2007v1.m4680N());
                        return;
                    } catch (C1943p9 e2) {
                        C1794d4 c1794d4 = new C1794d4(c1878k4, "Couldn't parse default value: " + e2.getMessage());
                        c1794d4.initCause(e2);
                        throw c1794d4;
                    }
                case 16:
                    C1818f4 c1818f4 = c1878k4.f7731Y;
                    String strM4680N = c2007v1.m4680N();
                    AbstractC1902m4 abstractC1902m4M585h = c1818f4.f7565e.f7788M.m585h(c1818f4.f7564d + '.' + strM4680N, EnumC1782c4.ALL_SYMBOLS);
                    C1842h4 c1842h4 = abstractC1902m4M585h instanceof C1842h4 ? (C1842h4) abstractC1902m4M585h : null;
                    c1878k4.f7732Z = c1842h4;
                    if (c1842h4 != null) {
                        return;
                    }
                    throw new C1794d4(c1878k4, "Unknown enum default value: \"" + c2007v1.m4680N() + '\"');
                case 17:
                case 18:
                    throw new C1794d4(c1878k4, "Message type had default value.");
                default:
                    return;
            }
        } catch (NumberFormatException e11) {
            C1794d4 c1794d5 = new C1794d4(c1878k4, "Could not parse default value: \"" + c2007v1.m4680N() + '\"');
            c1794d5.initCause(e11);
            throw c1794d5;
        }
        C1794d4 c1794d6 = new C1794d4(c1878k4, "Could not parse default value: \"" + c2007v1.m4680N() + '\"');
        c1794d6.initCause(e11);
        throw c1794d6;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m4195A() {
        if (Collections.unmodifiableList(Arrays.asList(this.f7736f.f7786H)).isEmpty()) {
            if (m4207s() == EnumC1866j4.ENUM) {
                EnumC1803e1 enumC1803e1M4001b = EnumC1803e1.m4001b(this.f7731Y.m4305b().f7702f);
                if (enumC1803e1M4001b == null) {
                    enumC1803e1M4001b = EnumC1803e1.ENUM_TYPE_UNKNOWN;
                }
                return enumC1803e1M4001b == EnumC1803e1.CLOSED;
            }
        } else if (m4207s() == EnumC1866j4.ENUM) {
            if (((C1821f7) m4305b().m4758N(AbstractC1833g7.f7594a)).f7579d) {
                return true;
            }
            EnumC1803e1 enumC1803e1M4001b2 = EnumC1803e1.m4001b(this.f7731Y.m4305b().f7702f);
            if (enumC1803e1M4001b2 == null) {
                enumC1803e1M4001b2 = EnumC1803e1.ENUM_TYPE_UNKNOWN;
            }
            return enumC1803e1M4001b2 == EnumC1803e1.CLOSED;
        }
        return false;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m4196B() {
        if (m4207s() != EnumC1866j4.STRING) {
            return false;
        }
        if (this.f7728M.f7409c.m3998O().f8069H) {
            return true;
        }
        EnumC1809e7 enumC1809e7M4020b = EnumC1809e7.m4020b(((C1821f7) m4305b().m4758N(AbstractC1833g7.f7594a)).f7580e);
        if (enumC1809e7M4020b == null) {
            enumC1809e7M4020b = EnumC1809e7.UTF8_VALIDATION_UNKNOWN;
        }
        if (enumC1809e7M4020b.equals(EnumC1809e7.VERIFY)) {
            return true;
        }
        EnumC1863j1 enumC1863j1M4159b = EnumC1863j1.m4159b(m4305b().f7696H);
        if (enumC1863j1M4159b == null) {
            enumC1863j1M4159b = EnumC1863j1.UTF8_VALIDATION_UNKNOWN;
        }
        return enumC1863j1M4159b.equals(EnumC1863j1.VERIFY);
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: c */
    public final C1890l4 mo3898c() {
        return this.f7736f;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C1878k4 c1878k4 = (C1878k4) obj;
        if (c1878k4.f7728M == this.f7728M) {
            return this.f7734d.f8154e - c1878k4.f7734d.f8154e;
        }
        throw new IllegalArgumentException("FieldDescriptors can only be compared to other FieldDescriptors for fields of the same message type.");
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: d */
    public final String mo3899d() {
        return this.f7735e;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: e */
    public final String mo3900e() {
        return this.f7734d.m4683Q();
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: f */
    public final boolean mo4197f() {
        C1890l4 c1890l4 = this.f7736f;
        if (c1890l4.m4262l().mo3888a() >= EnumC1814f0.EDITION_2023.mo3888a()) {
            return false;
        }
        C2007v1 c2007v1 = this.f7734d;
        EnumC1983t1 enumC1983t1M4626b = EnumC1983t1.m4626b(c2007v1.f8155f);
        if (enumC1983t1M4626b == null) {
            enumC1983t1M4626b = EnumC1983t1.LABEL_OPTIONAL;
        }
        if (enumC1983t1M4626b == EnumC1983t1.LABEL_REQUIRED) {
            return true;
        }
        EnumC1995u1 enumC1995u1M4655b = EnumC1995u1.m4655b(c2007v1.f8156s);
        if (enumC1995u1M4655b == null) {
            enumC1995u1M4655b = EnumC1995u1.TYPE_DOUBLE;
        }
        if (enumC1995u1M4655b == EnumC1995u1.TYPE_GROUP || c2007v1.m4684R().f7639f) {
            return true;
        }
        return c1890l4.m4262l() == EnumC1814f0.EDITION_PROTO3 && c2007v1.m4684R().m4120X() && !c2007v1.m4684R().f7639f;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: g */
    public final C1875k1 mo4198g() {
        C1791d1 c1791d1M4183U = C1875k1.f7694X.mo3883d();
        C1890l4 c1890l4 = this.f7736f;
        if (c1890l4.m4262l().mo3888a() >= EnumC1814f0.EDITION_2023.mo3888a()) {
            return c1791d1M4183U.mo3874z();
        }
        C2007v1 c2007v1 = this.f7734d;
        EnumC1983t1 enumC1983t1M4626b = EnumC1983t1.m4626b(c2007v1.f8155f);
        if (enumC1983t1M4626b == null) {
            enumC1983t1M4626b = EnumC1983t1.LABEL_OPTIONAL;
        }
        if (enumC1983t1M4626b == EnumC1983t1.LABEL_REQUIRED) {
            EnumC1815f1 enumC1815f1 = EnumC1815f1.LEGACY_REQUIRED;
            enumC1815f1.getClass();
            c1791d1M4183U.f7499f |= 1;
            c1791d1M4183U.f7500s = enumC1815f1.mo3888a();
            c1791d1M4183U.m4634Z();
        }
        EnumC1995u1 enumC1995u1M4655b = EnumC1995u1.m4655b(c2007v1.f8156s);
        if (enumC1995u1M4655b == null) {
            enumC1995u1M4655b = EnumC1995u1.TYPE_DOUBLE;
        }
        if (enumC1995u1M4655b == EnumC1995u1.TYPE_GROUP) {
            EnumC1839h1 enumC1839h1 = EnumC1839h1.DELIMITED;
            enumC1839h1.getClass();
            c1791d1M4183U.f7499f |= 16;
            c1791d1M4183U.f7497Q = enumC1839h1.mo3888a();
            c1791d1M4183U.m4634Z();
        }
        if (c1890l4.m4262l() == EnumC1814f0.EDITION_PROTO2 && c2007v1.m4684R().f7639f) {
            c1791d1M4183U.m3984n0(EnumC1851i1.PACKED);
        }
        if (c1890l4.m4262l() == EnumC1814f0.EDITION_PROTO3 && c2007v1.m4684R().m4120X() && !c2007v1.m4684R().f7639f) {
            c1791d1M4183U.m3984n0(EnumC1851i1.EXPANDED);
        }
        return c1791d1M4183U.mo3874z();
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: i */
    public final AbstractC1777c mo3901i() {
        return this.f7734d;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: j */
    public final void mo4199j() throws C1794d4 {
        C1757a4 c1757a4 = this.f7728M;
        if (c1757a4 != null && c1757a4.f7409c.m3998O().f8075e && this.f7734d.m4687U()) {
            if (!m4210v() || m4207s() != EnumC1866j4.MESSAGE) {
                throw new C1794d4(this, "Extensions of MessageSets must be optional messages.");
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final Object m4200l() {
        if (m4203o() != EnumC1854i4.MESSAGE) {
            return this.f7732Z;
        }
        throw new UnsupportedOperationException("FieldDescriptor.getDefaultValue() called on an embedded message field.");
    }

    /* JADX INFO: renamed from: m */
    public final C1818f4 m4201m() {
        if (m4203o() == EnumC1854i4.ENUM) {
            return this.f7731Y;
        }
        throw new UnsupportedOperationException(AbstractC2834b.m8493j("This field is not of enum type. (", this.f7735e, ")"));
    }

    /* JADX INFO: renamed from: n */
    public final C1757a4 m4202n() {
        if (this.f7734d.m4687U()) {
            return this.f7737s;
        }
        throw new UnsupportedOperationException(AbstractC2834b.m8493j("This field is not an extension. (", this.f7735e, ")"));
    }

    /* JADX INFO: renamed from: o */
    public final EnumC1854i4 m4203o() {
        return m4207s().m4162b();
    }

    /* JADX INFO: renamed from: p */
    public final EnumC2016va m4204p() {
        return m4205q().m4678a();
    }

    /* JADX INFO: renamed from: q */
    public final EnumC2004ua m4205q() {
        return f7725V1[m4207s().ordinal()];
    }

    /* JADX INFO: renamed from: r */
    public final C1757a4 m4206r() {
        if (m4203o() == EnumC1854i4.MESSAGE) {
            return this.f7729Q;
        }
        throw new UnsupportedOperationException(AbstractC2834b.m8493j("This field is not of message type. (", this.f7735e, ")"));
    }

    /* JADX INFO: renamed from: s */
    public final EnumC1866j4 m4207s() {
        C1757a4 c1757a4;
        C1757a4 c1757a5;
        if (this.f7727L == EnumC1866j4.MESSAGE && (((c1757a4 = this.f7729Q) == null || !c1757a4.f7409c.m3998O().f8069H) && (((c1757a5 = this.f7728M) == null || !c1757a5.f7409c.m3998O().f8069H) && this.f7818b != null))) {
            EnumC1839h1 enumC1839h1M4070b = EnumC1839h1.m4070b(m4305b().f7697L);
            if (enumC1839h1M4070b == null) {
                enumC1839h1M4070b = EnumC1839h1.MESSAGE_ENCODING_UNKNOWN;
            }
            if (enumC1839h1M4070b == EnumC1839h1.DELIMITED) {
                return EnumC1866j4.GROUP;
            }
        }
        return this.f7727L;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m4208t() {
        if (m4213y()) {
            return false;
        }
        if (this.f7726H || m4207s() == EnumC1866j4.MESSAGE || m4207s() == EnumC1866j4.GROUP || this.f7734d.m4687U() || this.f7730X != null) {
            return true;
        }
        EnumC1815f1 enumC1815f1M4027b = EnumC1815f1.m4027b(m4305b().f7701e);
        if (enumC1815f1M4027b == null) {
            enumC1815f1M4027b = EnumC1815f1.FIELD_PRESENCE_UNKNOWN;
        }
        return enumC1815f1M4027b != EnumC1815f1.IMPLICIT;
    }

    public final String toString() {
        return this.f7735e;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m4209u() {
        return m4207s() == EnumC1866j4.MESSAGE && m4213y() && m4206r().f7409c.m3998O().f8069H;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m4210v() {
        EnumC1983t1 enumC1983t1M4626b = EnumC1983t1.m4626b(this.f7734d.f8155f);
        if (enumC1983t1M4626b == null) {
            enumC1983t1M4626b = EnumC1983t1.LABEL_OPTIONAL;
        }
        if (enumC1983t1M4626b != EnumC1983t1.LABEL_OPTIONAL) {
            return false;
        }
        EnumC1815f1 enumC1815f1M4027b = EnumC1815f1.m4027b(m4305b().f7701e);
        if (enumC1815f1M4027b == null) {
            enumC1815f1M4027b = EnumC1815f1.FIELD_PRESENCE_UNKNOWN;
        }
        return enumC1815f1M4027b != EnumC1815f1.LEGACY_REQUIRED;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m4211w() {
        return m4213y() && m4205q().mo4569c();
    }

    /* JADX INFO: renamed from: x */
    public final boolean m4212x() {
        if (!m4211w()) {
            return false;
        }
        EnumC1851i1 enumC1851i1M4111b = EnumC1851i1.m4111b(m4305b().f7703s);
        if (enumC1851i1M4111b == null) {
            enumC1851i1M4111b = EnumC1851i1.REPEATED_FIELD_ENCODING_UNKNOWN;
        }
        return enumC1851i1M4111b.equals(EnumC1851i1.PACKED);
    }

    /* JADX INFO: renamed from: y */
    public final boolean m4213y() {
        EnumC1983t1 enumC1983t1M4626b = EnumC1983t1.m4626b(this.f7734d.f8155f);
        if (enumC1983t1M4626b == null) {
            enumC1983t1M4626b = EnumC1983t1.LABEL_OPTIONAL;
        }
        return enumC1983t1M4626b == EnumC1983t1.LABEL_REPEATED;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m4214z() {
        EnumC1815f1 enumC1815f1M4027b = EnumC1815f1.m4027b(m4305b().f7701e);
        if (enumC1815f1M4027b == null) {
            enumC1815f1M4027b = EnumC1815f1.FIELD_PRESENCE_UNKNOWN;
        }
        return enumC1815f1M4027b == EnumC1815f1.LEGACY_REQUIRED;
    }
}
