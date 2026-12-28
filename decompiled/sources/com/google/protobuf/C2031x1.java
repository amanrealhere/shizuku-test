package com.google.protobuf;

import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.x1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2031x1 extends AbstractC1999u5 {

    /* JADX INFO: renamed from: H */
    public boolean f8208H;

    /* JADX INFO: renamed from: L */
    public int f8209L;

    /* JADX INFO: renamed from: M */
    public boolean f8210M;

    /* JADX INFO: renamed from: Q */
    public boolean f8211Q;

    /* JADX INFO: renamed from: V1 */
    public int f8212V1;

    /* JADX INFO: renamed from: X */
    public boolean f8213X;

    /* JADX INFO: renamed from: Y */
    public boolean f8214Y;

    /* JADX INFO: renamed from: Z */
    public boolean f8215Z;

    /* JADX INFO: renamed from: f */
    public int f8216f;

    /* JADX INFO: renamed from: h2 */
    public InterfaceC2024w6 f8217h2;

    /* JADX INFO: renamed from: i2 */
    public List f8218i2;

    /* JADX INFO: renamed from: j2 */
    public C1875k1 f8219j2;

    /* JADX INFO: renamed from: k2 */
    public C1859i9 f8220k2;

    /* JADX INFO: renamed from: l2 */
    public C1804e2 f8221l2;

    /* JADX INFO: renamed from: m2 */
    public C1859i9 f8222m2;

    /* JADX INFO: renamed from: n2 */
    public List f8223n2;

    /* JADX INFO: renamed from: s */
    public int f8224s;

    public C2031x1() {
        super(null);
        this.f8224s = 0;
        this.f8209L = 0;
        this.f8212V1 = 0;
        this.f8217h2 = C1976s6.f8080d;
        List list = Collections.EMPTY_LIST;
        this.f8218i2 = list;
        this.f8223n2 = list;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1852i2) {
            m4734m0((C1852i2) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4735n0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4735n0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1852i2) {
            m4734m0((C1852i2) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8259F;
        c1856i6.mo4132c(C1852i2.class, C2031x1.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1852i2.f7627l2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:0x0037 A[LOOP:0: B:14:0x0020->B:19:0x0037, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0041 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0040 A[SYNTHETIC] */
    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        int i11;
        C1875k1 c1875k1;
        if ((this.f8216f & SpenSettingSelectionInfo.FIND_TYPE_TABLE) == 0) {
            for (i11 = 0; i11 < this.f8223n2.size(); i11++) {
                if (!((C2033x3) this.f8223n2.get(i11)).mo3882b()) {
                }
            }
            if (!m4665e0()) {
                return true;
            }
        } else {
            C1859i9 c1859i9 = this.f8220k2;
            if (c1859i9 == null) {
                c1875k1 = this.f8219j2;
                if (c1875k1 == null) {
                    c1875k1 = C1875k1.f7694X;
                }
            } else {
                c1875k1 = (C1875k1) c1859i9.m4138g();
            }
            if (c1875k1.mo3882b()) {
                while (i11 < this.f8223n2.size()) {
                    if (!((C2033x3) this.f8223n2.get(i11)).mo3882b()) {
                    }
                }
                if (!m4665e0()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C1852i2 c1852i2Mo3894t = mo3894t();
        if (c1852i2Mo3894t.mo3882b()) {
            return c1852i2Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1852i2Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC2045y3.f8258E;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final C1852i2 mo3894t() {
        C1852i2 c1852i2 = new C1852i2(this);
        int i11 = 0;
        c1852i2.f7638e = 0;
        c1852i2.f7639f = false;
        c1852i2.f7644s = 0;
        c1852i2.f7629H = false;
        c1852i2.f7630L = false;
        c1852i2.f7631M = false;
        c1852i2.f7632Q = false;
        c1852i2.f7634X = false;
        c1852i2.f7635Y = 0;
        c1852i2.f7643k2 = (byte) -1;
        if ((this.f8216f & 512) != 0) {
            ((AbstractC1825g) this.f8217h2).m4039f();
            this.f8216f &= -513;
        }
        c1852i2.f7636Z = this.f8217h2;
        if ((this.f8216f & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
            this.f8218i2 = Collections.unmodifiableList(this.f8218i2);
            this.f8216f &= -1025;
        }
        c1852i2.f7633V1 = this.f8218i2;
        if ((this.f8216f & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
            this.f8223n2 = Collections.unmodifiableList(this.f8223n2);
            this.f8216f &= -8193;
        }
        c1852i2.f7642j2 = this.f8223n2;
        int i12 = this.f8216f;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c1852i2.f7638e = this.f8224s;
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                c1852i2.f7639f = this.f8208H;
                i11 |= 2;
            }
            if ((i12 & 4) != 0) {
                c1852i2.f7644s = this.f8209L;
                i11 |= 4;
            }
            if ((i12 & 8) != 0) {
                c1852i2.f7629H = this.f8210M;
                i11 |= 8;
            }
            if ((i12 & 16) != 0) {
                c1852i2.f7630L = this.f8211Q;
                i11 |= 16;
            }
            if ((i12 & 32) != 0) {
                c1852i2.f7631M = this.f8213X;
                i11 |= 32;
            }
            if ((i12 & 64) != 0) {
                c1852i2.f7632Q = this.f8214Y;
                i11 |= 64;
            }
            if ((i12 & 128) != 0) {
                c1852i2.f7634X = this.f8215Z;
                i11 |= 128;
            }
            if ((i12 & 256) != 0) {
                c1852i2.f7635Y = this.f8212V1;
                i11 |= 256;
            }
            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0) {
                C1859i9 c1859i9 = this.f8220k2;
                c1852i2.f7640h2 = c1859i9 == null ? this.f8219j2 : (C1875k1) c1859i9.m4134c();
                i11 |= 512;
            }
            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                C1859i9 c1859i10 = this.f8222m2;
                c1852i2.f7641i2 = c1859i10 == null ? this.f8221l2 : (C1804e2) c1859i10.m4134c();
                i11 |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
            }
            c1852i2.f7637d = i11 | c1852i2.f7637d;
        }
        m4633Y();
        return c1852i2;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m4732k0() {
        if ((this.f8216f & 512) == 0) {
            this.f8217h2 = (InterfaceC2024w6) AbstractC1880k6.m4220L(this.f8217h2);
            this.f8216f |= 512;
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final C1859i9 m4733l0() {
        C1804e2 c1804e2;
        C1859i9 c1859i9 = this.f8222m2;
        if (c1859i9 == null) {
            if (c1859i9 == null) {
                c1804e2 = this.f8221l2;
                if (c1804e2 == null) {
                    c1804e2 = C1804e2.f7539L;
                }
            } else {
                c1804e2 = (C1804e2) c1859i9.m4138g();
            }
            this.f8222m2 = new C1859i9((AbstractC1880k6) c1804e2, m4631U(), this.f8108c);
            this.f8221l2 = null;
        }
        return this.f8222m2;
    }

    /* JADX INFO: renamed from: m0 */
    public final void m4734m0(C1852i2 c1852i2) {
        C1804e2 c1804e2;
        C1875k1 c1875k1;
        C1875k1 c1875k2;
        if (c1852i2 == C1852i2.f7627l2) {
            return;
        }
        if ((c1852i2.f7637d & 1) != 0) {
            EnumC2043y1 enumC2043y1M4756b = EnumC2043y1.m4756b(c1852i2.f7638e);
            if (enumC2043y1M4756b == null) {
                enumC2043y1M4756b = EnumC2043y1.STRING;
            }
            enumC2043y1M4756b.getClass();
            this.f8216f |= 1;
            this.f8224s = enumC2043y1M4756b.mo3888a();
            m4634Z();
        }
        if (c1852i2.m4120X()) {
            this.f8208H = c1852i2.f7639f;
            this.f8216f |= 2;
            m4634Z();
        }
        if (c1852i2.m4118V()) {
            EnumC1816f2 enumC1816f2M4028b = EnumC1816f2.m4028b(c1852i2.f7644s);
            if (enumC1816f2M4028b == null) {
                enumC1816f2M4028b = EnumC1816f2.JS_NORMAL;
            }
            enumC1816f2M4028b.getClass();
            this.f8216f |= 4;
            this.f8209L = enumC1816f2M4028b.mo3888a();
            m4634Z();
        }
        if (c1852i2.m4119W()) {
            this.f8210M = c1852i2.f7629H;
            this.f8216f |= 8;
            m4634Z();
        }
        if (c1852i2.m4122Z()) {
            this.f8211Q = c1852i2.f7630L;
            this.f8216f |= 16;
            m4634Z();
        }
        if (c1852i2.m4115S()) {
            this.f8213X = c1852i2.f7631M;
            this.f8216f |= 32;
            m4634Z();
        }
        if (c1852i2.m4123a0()) {
            this.f8214Y = c1852i2.f7632Q;
            this.f8216f |= 64;
            m4634Z();
        }
        if (c1852i2.m4114R()) {
            this.f8215Z = c1852i2.f7634X;
            this.f8216f |= 128;
            m4634Z();
        }
        if (c1852i2.m4121Y()) {
            EnumC1828g2 enumC1828g2M4041b = EnumC1828g2.m4041b(c1852i2.f7635Y);
            if (enumC1828g2M4041b == null) {
                enumC1828g2M4041b = EnumC1828g2.RETENTION_UNKNOWN;
            }
            enumC1828g2M4041b.getClass();
            this.f8216f |= 256;
            this.f8212V1 = enumC1828g2M4041b.mo3888a();
            m4634Z();
        }
        if (!c1852i2.f7636Z.isEmpty()) {
            if (this.f8217h2.isEmpty()) {
                this.f8217h2 = c1852i2.f7636Z;
                this.f8216f &= -513;
            } else {
                m4732k0();
                ((C1976s6) this.f8217h2).addAll(c1852i2.f7636Z);
            }
            m4634Z();
        }
        if (!c1852i2.f7633V1.isEmpty()) {
            if (this.f8218i2.isEmpty()) {
                this.f8218i2 = c1852i2.f7633V1;
                this.f8216f &= -1025;
            } else {
                if ((this.f8216f & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0) {
                    this.f8218i2 = new ArrayList(this.f8218i2);
                    this.f8216f |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
                }
                this.f8218i2.addAll(c1852i2.f7633V1);
            }
            m4634Z();
        }
        if (c1852i2.m4117U()) {
            C1875k1 c1875k1M4113Q = c1852i2.m4113Q();
            C1859i9 c1859i9 = this.f8220k2;
            if (c1859i9 == null) {
                int i11 = this.f8216f;
                if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) == 0 || (c1875k1 = this.f8219j2) == null || c1875k1 == (c1875k2 = C1875k1.f7694X)) {
                    this.f8219j2 = c1875k1M4113Q;
                } else {
                    this.f8216f = i11 | SpenSettingSelectionInfo.FIND_TYPE_TABLE;
                    m4634Z();
                    C1859i9 c1859i10 = this.f8220k2;
                    if (c1859i10 == null) {
                        if (c1859i10 == null) {
                            C1875k1 c1875k3 = this.f8219j2;
                            if (c1875k3 != null) {
                                c1875k2 = c1875k3;
                            }
                        } else {
                            c1875k2 = (C1875k1) c1859i10.m4138g();
                        }
                        this.f8220k2 = new C1859i9((AbstractC1880k6) c1875k2, m4631U(), this.f8108c);
                        this.f8219j2 = null;
                    }
                    ((C1791d1) this.f8220k2.m4136e()).m3982l0(c1875k1M4113Q);
                }
            } else {
                c1859i9.m4140i(c1875k1M4113Q);
            }
            if (this.f8219j2 != null) {
                this.f8216f |= SpenSettingSelectionInfo.FIND_TYPE_TABLE;
                m4634Z();
            }
        }
        if (c1852i2.m4116T()) {
            C1804e2 c1804e2M4112P = c1852i2.m4112P();
            C1859i9 c1859i11 = this.f8222m2;
            if (c1859i11 == null) {
                int i12 = this.f8216f;
                if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_WEB) == 0 || (c1804e2 = this.f8221l2) == null || c1804e2 == C1804e2.f7539L) {
                    this.f8221l2 = c1804e2M4112P;
                } else {
                    this.f8216f = i12 | SpenSettingSelectionInfo.FIND_TYPE_WEB;
                    m4634Z();
                    ((C1792d2) m4733l0().m4136e()).m3986d0(c1804e2M4112P);
                }
            } else {
                c1859i11.m4140i(c1804e2M4112P);
            }
            if (this.f8221l2 != null) {
                this.f8216f |= SpenSettingSelectionInfo.FIND_TYPE_WEB;
                m4634Z();
            }
        }
        if (!c1852i2.f7642j2.isEmpty()) {
            if (this.f8223n2.isEmpty()) {
                this.f8223n2 = c1852i2.f7642j2;
                this.f8216f &= -8193;
            } else {
                if ((this.f8216f & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) == 0) {
                    this.f8223n2 = new ArrayList(this.f8223n2);
                    this.f8216f |= SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                }
                this.f8223n2.addAll(c1852i2.f7642j2);
            }
            m4634Z();
        }
        m4666f0(c1852i2);
        mo3865L(c1852i2.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: n0 */
    public final void m4735n0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        C1875k1 c1875k1;
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    switch (iMo4358D) {
                        case 0:
                            break;
                        case 8:
                            int iMo4377n = abstractC1957r.mo4377n();
                            if (EnumC2043y1.m4756b(iMo4377n) == null) {
                                m4632X(1, iMo4377n);
                            } else {
                                this.f8224s = iMo4377n;
                                this.f8216f |= 1;
                                continue;
                            }
                            break;
                        case 16:
                            this.f8208H = abstractC1957r.mo4374k();
                            this.f8216f |= 2;
                            continue;
                        case 24:
                            this.f8213X = abstractC1957r.mo4374k();
                            this.f8216f |= 32;
                            continue;
                        case MOCRLang.KOREAN /* 40 */:
                            this.f8210M = abstractC1957r.mo4374k();
                            this.f8216f |= 8;
                            continue;
                        case 48:
                            int iMo4377n2 = abstractC1957r.mo4377n();
                            if (EnumC1816f2.m4028b(iMo4377n2) == null) {
                                m4632X(6, iMo4377n2);
                            } else {
                                this.f8209L = iMo4377n2;
                                this.f8216f |= 4;
                                continue;
                            }
                            break;
                        case 80:
                            this.f8214Y = abstractC1957r.mo4374k();
                            this.f8216f |= 64;
                            continue;
                        case MOCRLang.KANNADA /* 120 */:
                            this.f8211Q = abstractC1957r.mo4374k();
                            this.f8216f |= 16;
                            continue;
                        case 128:
                            this.f8215Z = abstractC1957r.mo4374k();
                            this.f8216f |= 128;
                            continue;
                        case 136:
                            int iMo4377n3 = abstractC1957r.mo4377n();
                            if (EnumC1828g2.m4041b(iMo4377n3) == null) {
                                m4632X(17, iMo4377n3);
                            } else {
                                this.f8212V1 = iMo4377n3;
                                this.f8216f |= 256;
                                continue;
                            }
                            break;
                        case 152:
                            int iMo4377n4 = abstractC1957r.mo4377n();
                            if (EnumC1840h2.m4071b(iMo4377n4) == null) {
                                m4632X(19, iMo4377n4);
                            } else {
                                m4732k0();
                                ((C1976s6) this.f8217h2).m4606h(iMo4377n4);
                                continue;
                            }
                            break;
                        case 154:
                            int iMo4373j = abstractC1957r.mo4373j(abstractC1957r.mo4386w());
                            while (abstractC1957r.mo4369e() > 0) {
                                int iMo4377n5 = abstractC1957r.mo4377n();
                                if (EnumC1840h2.m4071b(iMo4377n5) == null) {
                                    m4632X(19, iMo4377n5);
                                } else {
                                    m4732k0();
                                    ((C1976s6) this.f8217h2).m4606h(iMo4377n5);
                                }
                            }
                            abstractC1957r.mo4372i(iMo4373j);
                            continue;
                        case 162:
                            C1768b2 c1768b2 = (C1768b2) abstractC1957r.mo4384u(C1768b2.f7434H, c1795d5);
                            if ((this.f8216f & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0) {
                                this.f8218i2 = new ArrayList(this.f8218i2);
                                this.f8216f |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
                            }
                            this.f8218i2.add(c1768b2);
                            continue;
                        case MOCRLang.MALAYALAM /* 170 */:
                            C1859i9 c1859i9 = this.f8220k2;
                            if (c1859i9 == null) {
                                if (c1859i9 == null) {
                                    c1875k1 = this.f8219j2;
                                    if (c1875k1 == null) {
                                        c1875k1 = C1875k1.f7694X;
                                    }
                                } else {
                                    c1875k1 = (C1875k1) c1859i9.m4138g();
                                }
                                this.f8220k2 = new C1859i9((AbstractC1880k6) c1875k1, m4631U(), this.f8108c);
                                this.f8219j2 = null;
                            }
                            abstractC1957r.mo4385v(this.f8220k2.m4136e(), c1795d5);
                            this.f8216f |= SpenSettingSelectionInfo.FIND_TYPE_TABLE;
                            continue;
                        case 178:
                            abstractC1957r.mo4385v(m4733l0().m4136e(), c1795d5);
                            this.f8216f |= SpenSettingSelectionInfo.FIND_TYPE_WEB;
                            continue;
                        case 7994:
                            C2033x3 c2033x3 = (C2033x3) abstractC1957r.mo4384u(C2033x3.f8232Y, c1795d5);
                            if ((this.f8216f & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) == 0) {
                                this.f8223n2 = new ArrayList(this.f8223n2);
                                this.f8216f |= SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                            }
                            this.f8223n2.add(c2033x3);
                            continue;
                        default:
                            if (!m4667g0(abstractC1957r, c1795d5, iMo4358D)) {
                                break;
                            }
                            break;
                    }
                    z9 = true;
                } catch (C1760a7 e2) {
                    throw e2.m3919i();
                }
            } catch (Throwable th2) {
                m4634Z();
                throw th2;
            }
        }
        m4634Z();
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4735n0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1852i2 c1852i2Mo3894t = mo3894t();
        if (c1852i2Mo3894t.mo3882b()) {
            return c1852i2Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1852i2Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1852i2.f7627l2;
    }
}
