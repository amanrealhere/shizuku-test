package com.google.protobuf;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p004a3.AbstractC0073a;
import p016an.C0275a;

/* JADX INFO: renamed from: com.google.protobuf.l4 */
/* JADX INFO: loaded from: classes.dex */
public final class C1890l4 extends AbstractC1902m4 {

    /* JADX INFO: renamed from: H */
    public final C1890l4[] f7786H;

    /* JADX INFO: renamed from: L */
    public final C1890l4[] f7787L;

    /* JADX INFO: renamed from: M */
    public final C0275a f7788M;

    /* JADX INFO: renamed from: c */
    public final C1888l2 f7789c;

    /* JADX INFO: renamed from: d */
    public final C1757a4[] f7790d;

    /* JADX INFO: renamed from: e */
    public final C1818f4[] f7791e;

    /* JADX INFO: renamed from: f */
    public final C1938p4[] f7792f;

    /* JADX INFO: renamed from: s */
    public final C1878k4[] f7793s;

    public C1890l4(C1888l2 c1888l2, C1890l4[] c1890l4Arr, C0275a c0275a) throws C1794d4 {
        this.f7788M = c0275a;
        this.f7789c = c1888l2;
        this.f7786H = (C1890l4[]) c1890l4Arr.clone();
        HashMap map = new HashMap();
        for (C1890l4 c1890l4 : c1890l4Arr) {
            map.put(c1890l4.f7789c.m4245N(), c1890l4);
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < ((C1976s6) c1888l2.f7778s).size(); i11++) {
            int iM4608k = ((C1976s6) c1888l2.f7778s).m4608k(i11);
            if (iM4608k < 0 || iM4608k >= c1888l2.f7775f.f7801b.size()) {
                throw new C1794d4(this, "Invalid public dependency index.");
            }
            C1890l4 c1890l5 = (C1890l4) map.get(c1888l2.f7775f.get(iM4608k));
            if (c1890l5 != null) {
                arrayList.add(c1890l5);
            }
        }
        C1890l4[] c1890l4Arr2 = new C1890l4[arrayList.size()];
        this.f7787L = c1890l4Arr2;
        arrayList.toArray(c1890l4Arr2);
        c0275a.m583e(this, this.f7789c.m4247P());
        this.f7790d = c1888l2.f7765L.size() > 0 ? new C1757a4[c1888l2.f7765L.size()] : AbstractC1950q4.f7991c;
        for (int i12 = 0; i12 < c1888l2.f7765L.size(); i12++) {
            this.f7790d[i12] = new C1757a4((C1802e0) c1888l2.f7765L.get(i12), this, null);
        }
        this.f7791e = c1888l2.f7766M.size() > 0 ? new C1818f4[c1888l2.f7766M.size()] : AbstractC1950q4.f7993e;
        for (int i13 = 0; i13 < c1888l2.f7766M.size(); i13++) {
            this.f7791e[i13] = new C1818f4((C1886l0) c1888l2.f7766M.get(i13), this, null);
        }
        this.f7792f = c1888l2.f7767Q.size() > 0 ? new C1938p4[c1888l2.f7767Q.size()] : AbstractC1950q4.f7994f;
        for (int i14 = 0; i14 < c1888l2.f7767Q.size(); i14++) {
            this.f7792f[i14] = new C1938p4((C1853i3) c1888l2.f7767Q.get(i14), this);
        }
        this.f7793s = c1888l2.f7769X.size() > 0 ? new C1878k4[c1888l2.f7769X.size()] : AbstractC1950q4.f7992d;
        for (int i15 = 0; i15 < c1888l2.f7769X.size(); i15++) {
            this.f7793s[i15] = new C1878k4((C2007v1) c1888l2.f7769X.get(i15), this, null, i15, true);
        }
    }

    /* JADX INFO: renamed from: k */
    public static C1890l4 m4260k(C1888l2 c1888l2, C1890l4[] c1890l4Arr) throws C1794d4 {
        C1890l4 c1890l4 = new C1890l4(c1888l2, c1890l4Arr, new C0275a(c1890l4Arr));
        for (C1757a4 c1757a4 : c1890l4.f7790d) {
            c1757a4.m3902k();
        }
        for (C1938p4 c1938p4 : c1890l4.f7792f) {
            for (C1914n4 c1914n4 : c1938p4.f7956f) {
                C0275a c0275a = c1914n4.f7863e.f7788M;
                C2008v2 c2008v2 = c1914n4.f7861c;
                String strM4697N = c2008v2.m4697N();
                EnumC1782c4 enumC1782c4 = EnumC1782c4.TYPES_ONLY;
                if (!(c0275a.m590n(strM4697N, c1914n4, enumC1782c4) instanceof C1757a4)) {
                    throw new C1794d4(c1914n4, "\"" + c2008v2.m4697N() + "\" is not a message type.");
                }
                if (!(c0275a.m590n(c2008v2.m4700Q(), c1914n4, enumC1782c4) instanceof C1757a4)) {
                    throw new C1794d4(c1914n4, "\"" + c2008v2.m4700Q() + "\" is not a message type.");
                }
            }
        }
        for (C1878k4 c1878k4 : c1890l4.f7793s) {
            C1878k4.m4194k(c1878k4);
        }
        return c1890l4;
    }

    /* JADX INFO: renamed from: n */
    public static C1890l4 m4261n(String[] strArr, C1890l4[] c1890l4Arr) {
        byte[] bytes;
        if (strArr.length == 1) {
            bytes = strArr[0].getBytes(AbstractC2048y6.f8319b);
        } else {
            StringBuilder sb2 = new StringBuilder();
            for (String str : strArr) {
                sb2.append(str);
            }
            bytes = sb2.toString().getBytes(AbstractC2048y6.f8319b);
        }
        try {
            C1888l2 c1888l2 = (C1888l2) C1888l2.f7763k2.m4024g(bytes, AbstractC1813f.f7553a);
            try {
                return m4260k(c1888l2, c1890l4Arr);
            } catch (C1794d4 e2) {
                throw new IllegalArgumentException("Invalid embedded descriptor for \"" + c1888l2.m4245N() + "\".", e2);
            }
        } catch (C1760a7 e11) {
            throw new IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", e11);
        }
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: c */
    public final C1890l4 mo3898c() {
        return this;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: d */
    public final String mo3899d() {
        return this.f7789c.m4245N();
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: e */
    public final String mo3900e() {
        return this.f7789c.m4245N();
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: f */
    public final boolean mo4197f() {
        return m4262l().mo3888a() < EnumC1814f0.EDITION_2023.mo3888a() && m4262l() == EnumC1814f0.EDITION_PROTO2 && this.f7789c.m4246O().f7925L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: g */
    public final C1875k1 mo4198g() {
        Object objM4216E;
        C1791d1 c1791d1M4183U = C1875k1.f7694X.mo3883d();
        if (m4262l().mo3888a() >= EnumC1814f0.EDITION_2023.mo3888a()) {
            return c1791d1M4183U.mo3874z();
        }
        if (m4262l() == EnumC1814f0.EDITION_PROTO2 && this.f7789c.m4246O().f7925L) {
            C1868j6 c1868j6 = AbstractC1833g7.f7594a;
            C1797d7 c1797d7M4036O = C1821f7.f7577s.mo3883d();
            EnumC1809e7 enumC1809e7 = EnumC1809e7.VERIFY;
            enumC1809e7.getClass();
            c1797d7M4036O.f7516e |= 2;
            c1797d7M4036O.f7518s = enumC1809e7.mo3888a();
            c1797d7M4036O.m4634Z();
            C1821f7 c1821f7M3989c0 = c1797d7M4036O.mo3894t();
            if (!c1821f7M3989c0.mo3882b()) {
                throw AbstractC1752a.m3854N(c1821f7M3989c0);
            }
            c1868j6.getClass();
            Method method = c1868j6.f7674e;
            C1757a4 c1757a4 = c1868j6.m4164b().f7728M;
            C1757a4 c1757a5 = AbstractC2045y3.f8278Y;
            if (c1757a4 != c1757a5) {
                StringBuilder sb2 = new StringBuilder("Extension is for type \"");
                sb2.append(c1868j6.m4164b().f7728M.f7411e);
                sb2.append("\" which does not match message type \"");
                throw new IllegalArgumentException(AbstractC0073a.m167s(sb2, c1757a5.f7411e, "\"."));
            }
            c1791d1M4183U.m4664d0();
            C1878k4 c1878k4M4164b = c1868j6.m4164b();
            C1891l5 c1891l5 = c1791d1M4183U.f8136e;
            C1878k4 c1878k4M4164b2 = c1868j6.m4164b();
            if (c1878k4M4164b2.m4213y()) {
                objM4216E = c1821f7M3989c0;
                if (c1878k4M4164b2.m4203o() == EnumC1854i4.ENUM) {
                    ArrayList arrayList = new ArrayList();
                    for (Object objM4216E2 : (List) c1821f7M3989c0) {
                        if (AbstractC1975s5.f8079a[c1868j6.m4164b().m4203o().ordinal()] == 2) {
                            objM4216E2 = AbstractC1880k6.m4216E(objM4216E2, method, new Object[0]);
                        }
                        arrayList.add(objM4216E2);
                    }
                    objM4216E = arrayList;
                }
            } else {
                objM4216E = c1821f7M3989c0;
                if (AbstractC1975s5.f8079a[c1868j6.m4164b().m4203o().ordinal()] == 2) {
                    objM4216E = AbstractC1880k6.m4216E(c1821f7M3989c0, method, new Object[0]);
                }
            }
            c1891l5.m4279m(c1878k4M4164b, objM4216E);
            c1791d1M4183U.m4634Z();
        }
        return c1791d1M4183U.mo3874z();
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: i */
    public final AbstractC1777c mo3901i() {
        return this.f7789c;
    }

    /* JADX INFO: renamed from: l */
    public final EnumC1814f0 m4262l() {
        C1888l2 c1888l2 = this.f7789c;
        String strM4249R = c1888l2.m4249R();
        if (strM4249R.equals("proto3")) {
            return EnumC1814f0.EDITION_PROTO3;
        }
        if (!strM4249R.equals("editions")) {
            return EnumC1814f0.EDITION_PROTO2;
        }
        EnumC1814f0 enumC1814f0M4026b = EnumC1814f0.m4026b(c1888l2.f7776h2);
        return enumC1814f0M4026b == null ? EnumC1814f0.EDITION_UNKNOWN : enumC1814f0M4026b;
    }

    /* JADX INFO: renamed from: m */
    public final List m4263m() {
        return Collections.unmodifiableList(Arrays.asList(this.f7790d));
    }

    /* JADX INFO: renamed from: o */
    public final void m4264o() {
        try {
            m4265p();
        } catch (C1794d4 e2) {
            throw new IllegalArgumentException("Invalid features for \"" + this.f7789c.m4245N() + "\".", e2);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m4265p() {
        if (this.f7818b != null) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f7818b != null) {
                    return;
                }
                m4306h(this.f7789c.m4246O().m4421Q());
                for (C1757a4 c1757a4 : this.f7790d) {
                    c1757a4.m3909r();
                }
                for (C1818f4 c1818f4 : this.f7791e) {
                    C1818f4.m4032k(c1818f4);
                }
                for (C1938p4 c1938p4 : this.f7792f) {
                    c1938p4.m4306h(c1938p4.f7953c.m4126O().m4256P());
                    for (C1914n4 c1914n4 : c1938p4.f7956f) {
                        c1914n4.m4306h(c1914n4.f7861c.m4699P().m4777P());
                    }
                }
                for (C1878k4 c1878k4 : this.f7793s) {
                    c1878k4.m4306h(c1878k4.f7734d.m4684R().m4113Q());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C1890l4(String str, C1757a4 c1757a4) throws C1794d4 {
        this.f7817a = null;
        C0275a c0275a = new C0275a(new C1890l4[0]);
        this.f7788M = c0275a;
        C1876k2 c1876k2M4255X = C1888l2.f7762j2.mo3883d();
        String str2 = c1757a4.f7411e + ".placeholder.proto";
        str2.getClass();
        c1876k2M4255X.f7713f = str2;
        c1876k2M4255X.f7712e |= 1;
        c1876k2M4255X.m4634Z();
        str.getClass();
        c1876k2M4255X.f7719s = str;
        c1876k2M4255X.f7712e |= 2;
        c1876k2M4255X.m4634Z();
        C1802e0 c1802e0 = c1757a4.f7409c;
        c1802e0.getClass();
        c1876k2M4255X.m4185d0();
        c1876k2M4255X.f7707Q.add(c1802e0);
        c1876k2M4255X.m4634Z();
        C1888l2 c1888l2M4184c0 = c1876k2M4255X.mo3894t();
        if (c1888l2M4184c0.mo3882b()) {
            this.f7789c = c1888l2M4184c0;
            this.f7786H = new C1890l4[0];
            this.f7787L = new C1890l4[0];
            this.f7790d = new C1757a4[]{c1757a4};
            this.f7791e = AbstractC1950q4.f7993e;
            this.f7792f = AbstractC1950q4.f7994f;
            this.f7793s = AbstractC1950q4.f7992d;
            c0275a.m583e(this, str);
            c0275a.m584f(c1757a4);
            return;
        }
        throw AbstractC1752a.m3854N(c1888l2M4184c0);
    }
}
