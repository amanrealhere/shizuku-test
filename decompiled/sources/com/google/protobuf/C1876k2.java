package com.google.protobuf;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.k2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1876k2 extends AbstractC1987t5 {

    /* JADX INFO: renamed from: H */
    public C1893l7 f7704H;

    /* JADX INFO: renamed from: L */
    public InterfaceC2024w6 f7705L;

    /* JADX INFO: renamed from: M */
    public InterfaceC2024w6 f7706M;

    /* JADX INFO: renamed from: Q */
    public List f7707Q;

    /* JADX INFO: renamed from: V1 */
    public C1936p2 f7708V1;

    /* JADX INFO: renamed from: X */
    public List f7709X;

    /* JADX INFO: renamed from: Y */
    public List f7710Y;

    /* JADX INFO: renamed from: Z */
    public List f7711Z;

    /* JADX INFO: renamed from: e */
    public int f7712e;

    /* JADX INFO: renamed from: f */
    public Serializable f7713f;

    /* JADX INFO: renamed from: h2 */
    public C1859i9 f7714h2;

    /* JADX INFO: renamed from: i2 */
    public C1961r3 f7715i2;

    /* JADX INFO: renamed from: j2 */
    public C1859i9 f7716j2;

    /* JADX INFO: renamed from: k2 */
    public Serializable f7717k2;

    /* JADX INFO: renamed from: l2 */
    public int f7718l2;

    /* JADX INFO: renamed from: s */
    public Serializable f7719s;

    public C1876k2() {
        super(null);
        this.f7713f = "";
        this.f7719s = "";
        this.f7704H = C1893l7.f7800c;
        C1976s6 c1976s6 = C1976s6.f8080d;
        this.f7705L = c1976s6;
        this.f7706M = c1976s6;
        List list = Collections.EMPTY_LIST;
        this.f7707Q = list;
        this.f7709X = list;
        this.f7710Y = list;
        this.f7711Z = list;
        this.f7717k2 = "";
        this.f7718l2 = 0;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1888l2) {
            m4189h0((C1888l2) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4190i0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4190i0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1888l2) {
            m4189h0((C1888l2) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8282b;
        c1856i6.mo4132c(C1888l2.class, C1876k2.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1888l2.f7762j2;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        C1936p2 c1936p2;
        for (int i11 = 0; i11 < this.f7707Q.size(); i11++) {
            if (((C1802e0) this.f7707Q.get(i11)).mo3882b()) {
            }
        }
        for (int i12 = 0; i12 < this.f7709X.size(); i12++) {
            if (((C1886l0) this.f7709X.get(i12)).mo3882b()) {
            }
        }
        for (int i13 = 0; i13 < this.f7710Y.size(); i13++) {
            if (((C1853i3) this.f7710Y.get(i13)).mo3882b()) {
            }
        }
        for (int i14 = 0; i14 < this.f7711Z.size(); i14++) {
            if (((C2007v1) this.f7711Z.get(i14)).mo3882b()) {
            }
        }
        if ((this.f7712e & 512) == 0) {
            return true;
        }
        C1859i9 c1859i9 = this.f7714h2;
        if (c1859i9 == null) {
            c1936p2 = this.f7708V1;
            if (c1936p2 == null) {
                c1936p2 = C1936p2.f7922s2;
            }
        } else {
            c1936p2 = (C1936p2) c1859i9.m4138g();
        }
        return c1936p2.mo3882b();
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C1888l2 c1888l2Mo3894t = mo3894t();
        if (c1888l2Mo3894t.mo3882b()) {
            return c1888l2Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1888l2Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final C1888l2 mo3894t() {
        C1888l2 c1888l2 = new C1888l2(this);
        c1888l2.f7773d = "";
        c1888l2.f7774e = "";
        c1888l2.f7775f = C1893l7.f7800c;
        C1976s6 c1976s6 = C1976s6.f8080d;
        c1888l2.f7778s = c1976s6;
        c1888l2.f7764H = c1976s6;
        c1888l2.f7768V1 = "";
        int i11 = 0;
        c1888l2.f7776h2 = 0;
        c1888l2.f7777i2 = (byte) -1;
        if ((this.f7712e & 32) != 0) {
            this.f7707Q = Collections.unmodifiableList(this.f7707Q);
            this.f7712e &= -33;
        }
        c1888l2.f7765L = this.f7707Q;
        if ((this.f7712e & 64) != 0) {
            this.f7709X = Collections.unmodifiableList(this.f7709X);
            this.f7712e &= -65;
        }
        c1888l2.f7766M = this.f7709X;
        if ((this.f7712e & 128) != 0) {
            this.f7710Y = Collections.unmodifiableList(this.f7710Y);
            this.f7712e &= -129;
        }
        c1888l2.f7767Q = this.f7710Y;
        if ((this.f7712e & 256) != 0) {
            this.f7711Z = Collections.unmodifiableList(this.f7711Z);
            this.f7712e &= -257;
        }
        c1888l2.f7769X = this.f7711Z;
        int i12 = this.f7712e;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c1888l2.f7773d = this.f7713f;
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                c1888l2.f7774e = this.f7719s;
                i11 |= 2;
            }
            if ((i12 & 4) != 0) {
                this.f7704H.m4039f();
                c1888l2.f7775f = this.f7704H;
            }
            if ((i12 & 8) != 0) {
                ((AbstractC1825g) this.f7705L).m4039f();
                c1888l2.f7778s = this.f7705L;
            }
            if ((i12 & 16) != 0) {
                ((AbstractC1825g) this.f7706M).m4039f();
                c1888l2.f7764H = this.f7706M;
            }
            if ((i12 & 512) != 0) {
                C1859i9 c1859i9 = this.f7714h2;
                c1888l2.f7770Y = c1859i9 == null ? this.f7708V1 : (C1936p2) c1859i9.m4134c();
                i11 |= 4;
            }
            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                C1859i9 c1859i10 = this.f7716j2;
                c1888l2.f7771Z = c1859i10 == null ? this.f7715i2 : (C1961r3) c1859i10.m4134c();
                i11 |= 8;
            }
            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0) {
                c1888l2.f7768V1 = this.f7717k2;
                i11 |= 16;
            }
            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                c1888l2.f7776h2 = this.f7718l2;
                i11 |= 32;
            }
            c1888l2.f7772c = i11 | c1888l2.f7772c;
        }
        m4633Y();
        return c1888l2;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m4185d0() {
        if ((this.f7712e & 32) == 0) {
            this.f7707Q = new ArrayList(this.f7707Q);
            this.f7712e |= 32;
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4186e0() {
        InterfaceC2036x6 interfaceC2036x6 = this.f7705L;
        if (!((AbstractC1825g) interfaceC2036x6).f7586a) {
            this.f7705L = (InterfaceC2024w6) AbstractC1880k6.m4220L(interfaceC2036x6);
        }
        this.f7712e |= 8;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m4187f0() {
        InterfaceC2036x6 interfaceC2036x6 = this.f7706M;
        if (!((AbstractC1825g) interfaceC2036x6).f7586a) {
            this.f7706M = (InterfaceC2024w6) AbstractC1880k6.m4220L(interfaceC2036x6);
        }
        this.f7712e |= 16;
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC2045y3.f8280a;
    }

    /* JADX INFO: renamed from: g0 */
    public final C1859i9 m4188g0() {
        C1961r3 c1961r3;
        C1859i9 c1859i9 = this.f7716j2;
        if (c1859i9 == null) {
            if (c1859i9 == null) {
                c1961r3 = this.f7715i2;
                if (c1961r3 == null) {
                    c1961r3 = C1961r3.f8040e;
                }
            } else {
                c1961r3 = (C1961r3) c1859i9.m4138g();
            }
            this.f7716j2 = new C1859i9((AbstractC1880k6) c1961r3, m4631U(), this.f8108c);
            this.f7715i2 = null;
        }
        return this.f7716j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h0 */
    public final void m4189h0(C1888l2 c1888l2) {
        C1961r3 c1961r3;
        C1936p2 c1936p2;
        C1936p2 c1936p3;
        if (c1888l2 == C1888l2.f7762j2) {
            return;
        }
        if ((c1888l2.f7772c & 1) != 0) {
            this.f7713f = c1888l2.f7773d;
            this.f7712e |= 1;
            m4634Z();
        }
        if (c1888l2.m4252U()) {
            this.f7719s = c1888l2.f7774e;
            this.f7712e |= 2;
            m4634Z();
        }
        if (!c1888l2.f7775f.isEmpty()) {
            if (this.f7704H.isEmpty()) {
                this.f7704H = c1888l2.f7775f;
                this.f7712e |= 4;
            } else {
                if (!this.f7704H.f7586a) {
                    this.f7704H = new C1893l7(this.f7704H);
                }
                this.f7712e |= 4;
                this.f7704H.addAll(c1888l2.f7775f);
            }
            m4634Z();
        }
        if (!c1888l2.f7778s.isEmpty()) {
            if (this.f7705L.isEmpty()) {
                InterfaceC2024w6 interfaceC2024w6 = c1888l2.f7778s;
                this.f7705L = interfaceC2024w6;
                ((AbstractC1825g) interfaceC2024w6).m4039f();
                this.f7712e |= 8;
            } else {
                m4186e0();
                ((C1976s6) this.f7705L).addAll(c1888l2.f7778s);
            }
            m4634Z();
        }
        if (!c1888l2.f7764H.isEmpty()) {
            if (this.f7706M.isEmpty()) {
                InterfaceC2024w6 interfaceC2024w7 = c1888l2.f7764H;
                this.f7706M = interfaceC2024w7;
                ((AbstractC1825g) interfaceC2024w7).m4039f();
                this.f7712e |= 16;
            } else {
                m4187f0();
                ((C1976s6) this.f7706M).addAll(c1888l2.f7764H);
            }
            m4634Z();
        }
        if (!c1888l2.f7765L.isEmpty()) {
            if (this.f7707Q.isEmpty()) {
                this.f7707Q = c1888l2.f7765L;
                this.f7712e &= -33;
            } else {
                m4185d0();
                this.f7707Q.addAll(c1888l2.f7765L);
            }
            m4634Z();
        }
        if (!c1888l2.f7766M.isEmpty()) {
            if (this.f7709X.isEmpty()) {
                this.f7709X = c1888l2.f7766M;
                this.f7712e &= -65;
            } else {
                if ((this.f7712e & 64) == 0) {
                    this.f7709X = new ArrayList(this.f7709X);
                    this.f7712e |= 64;
                }
                this.f7709X.addAll(c1888l2.f7766M);
            }
            m4634Z();
        }
        if (!c1888l2.f7767Q.isEmpty()) {
            if (this.f7710Y.isEmpty()) {
                this.f7710Y = c1888l2.f7767Q;
                this.f7712e &= -129;
            } else {
                if ((this.f7712e & 128) == 0) {
                    this.f7710Y = new ArrayList(this.f7710Y);
                    this.f7712e |= 128;
                }
                this.f7710Y.addAll(c1888l2.f7767Q);
            }
            m4634Z();
        }
        if (!c1888l2.f7769X.isEmpty()) {
            if (this.f7711Z.isEmpty()) {
                this.f7711Z = c1888l2.f7769X;
                this.f7712e &= -257;
            } else {
                if ((this.f7712e & 256) == 0) {
                    this.f7711Z = new ArrayList(this.f7711Z);
                    this.f7712e |= 256;
                }
                this.f7711Z.addAll(c1888l2.f7769X);
            }
            m4634Z();
        }
        if (c1888l2.m4251T()) {
            C1936p2 c1936p2M4246O = c1888l2.m4246O();
            C1859i9 c1859i9 = this.f7714h2;
            if (c1859i9 == null) {
                int i11 = this.f7712e;
                if ((i11 & 512) == 0 || (c1936p2 = this.f7708V1) == null || c1936p2 == (c1936p3 = C1936p2.f7922s2)) {
                    this.f7708V1 = c1936p2M4246O;
                } else {
                    this.f7712e = i11 | 512;
                    m4634Z();
                    C1859i9 c1859i10 = this.f7714h2;
                    if (c1859i10 == null) {
                        if (c1859i10 == null) {
                            C1936p2 c1936p4 = this.f7708V1;
                            if (c1936p4 != null) {
                                c1936p3 = c1936p4;
                            }
                        } else {
                            c1936p3 = (C1936p2) c1859i10.m4138g();
                        }
                        this.f7714h2 = new C1859i9((AbstractC1880k6) c1936p3, m4631U(), this.f8108c);
                        this.f7708V1 = null;
                    }
                    ((C1912n2) this.f7714h2.m4136e()).m4323k0(c1936p2M4246O);
                }
            } else {
                c1859i9.m4140i(c1936p2M4246O);
            }
            if (this.f7708V1 != null) {
                this.f7712e |= 512;
                m4634Z();
            }
        }
        if (c1888l2.m4253V()) {
            C1961r3 c1961r3M4248Q = c1888l2.m4248Q();
            C1859i9 c1859i11 = this.f7716j2;
            if (c1859i11 == null) {
                int i12 = this.f7712e;
                if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0 || (c1961r3 = this.f7715i2) == null || c1961r3 == C1961r3.f8040e) {
                    this.f7715i2 = c1961r3M4248Q;
                } else {
                    this.f7712e = i12 | SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
                    m4634Z();
                    ((C1913n3) m4188g0().m4136e()).m4326d0(c1961r3M4248Q);
                }
            } else {
                c1859i11.m4140i(c1961r3M4248Q);
            }
            if (this.f7715i2 != null) {
                this.f7712e |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
                m4634Z();
            }
        }
        if (c1888l2.m4254W()) {
            this.f7717k2 = c1888l2.f7768V1;
            this.f7712e |= SpenSettingSelectionInfo.FIND_TYPE_TABLE;
            m4634Z();
        }
        if (c1888l2.m4250S()) {
            EnumC1814f0 enumC1814f0M4026b = EnumC1814f0.m4026b(c1888l2.f7776h2);
            if (enumC1814f0M4026b == null) {
                enumC1814f0M4026b = EnumC1814f0.EDITION_UNKNOWN;
            }
            enumC1814f0M4026b.getClass();
            this.f7712e |= SpenSettingSelectionInfo.FIND_TYPE_WEB;
            this.f7718l2 = enumC1814f0M4026b.mo3888a();
            m4634Z();
        }
        mo3865L(c1888l2.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: i0 */
    public final void m4190i0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        C1936p2 c1936p2;
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    switch (iMo4358D) {
                        case 0:
                            break;
                        case 10:
                            this.f7713f = abstractC1957r.mo4375l();
                            this.f7712e |= 1;
                            continue;
                        case 18:
                            this.f7719s = abstractC1957r.mo4375l();
                            this.f7712e |= 2;
                            continue;
                        case 26:
                            C1897m c1897mMo4375l = abstractC1957r.mo4375l();
                            if (!this.f7704H.f7586a) {
                                this.f7704H = new C1893l7(this.f7704H);
                            }
                            this.f7712e |= 4;
                            this.f7704H.mo4063g(c1897mMo4375l);
                            continue;
                        case 34:
                            C1802e0 c1802e0 = (C1802e0) abstractC1957r.mo4384u(C1802e0.f7526h2, c1795d5);
                            m4185d0();
                            this.f7707Q.add(c1802e0);
                            continue;
                        case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                            C1886l0 c1886l0 = (C1886l0) abstractC1957r.mo4384u(C1886l0.f7754Q, c1795d5);
                            if ((this.f7712e & 64) == 0) {
                                this.f7709X = new ArrayList(this.f7709X);
                                this.f7712e |= 64;
                            }
                            this.f7709X.add(c1886l0);
                            continue;
                        case MOCRLang.CYRILLIC /* 50 */:
                            C1853i3 c1853i3 = (C1853i3) abstractC1957r.mo4384u(C1853i3.f7646L, c1795d5);
                            if ((this.f7712e & 128) == 0) {
                                this.f7710Y = new ArrayList(this.f7710Y);
                                this.f7712e |= 128;
                            }
                            this.f7710Y.add(c1853i3);
                            continue;
                        case 58:
                            C2007v1 c2007v1 = (C2007v1) abstractC1957r.mo4384u(C2007v1.f8143i2, c1795d5);
                            if ((this.f7712e & 256) == 0) {
                                this.f7711Z = new ArrayList(this.f7711Z);
                                this.f7712e |= 256;
                            }
                            this.f7711Z.add(c2007v1);
                            continue;
                        case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                            C1859i9 c1859i9 = this.f7714h2;
                            if (c1859i9 == null) {
                                if (c1859i9 == null) {
                                    c1936p2 = this.f7708V1;
                                    if (c1936p2 == null) {
                                        c1936p2 = C1936p2.f7922s2;
                                    }
                                } else {
                                    c1936p2 = (C1936p2) c1859i9.m4138g();
                                }
                                this.f7714h2 = new C1859i9((AbstractC1880k6) c1936p2, m4631U(), this.f8108c);
                                this.f7708V1 = null;
                            }
                            abstractC1957r.mo4385v(this.f7714h2.m4136e(), c1795d5);
                            this.f7712e |= 512;
                            continue;
                        case 74:
                            abstractC1957r.mo4385v(m4188g0().m4136e(), c1795d5);
                            this.f7712e |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
                            continue;
                        case 80:
                            int iMo4382s = abstractC1957r.mo4382s();
                            m4186e0();
                            ((C1976s6) this.f7705L).m4606h(iMo4382s);
                            continue;
                        case 82:
                            int iMo4373j = abstractC1957r.mo4373j(abstractC1957r.mo4386w());
                            m4186e0();
                            while (abstractC1957r.mo4369e() > 0) {
                                ((C1976s6) this.f7705L).m4606h(abstractC1957r.mo4382s());
                            }
                            abstractC1957r.mo4372i(iMo4373j);
                            continue;
                        case 88:
                            int iMo4382s2 = abstractC1957r.mo4382s();
                            m4187f0();
                            ((C1976s6) this.f7706M).m4606h(iMo4382s2);
                            continue;
                        case MOCRLang.DEVANAGARI /* 90 */:
                            int iMo4373j2 = abstractC1957r.mo4373j(abstractC1957r.mo4386w());
                            m4187f0();
                            while (abstractC1957r.mo4369e() > 0) {
                                ((C1976s6) this.f7706M).m4606h(abstractC1957r.mo4382s());
                            }
                            abstractC1957r.mo4372i(iMo4373j2);
                            continue;
                        case 98:
                            this.f7717k2 = abstractC1957r.mo4375l();
                            this.f7712e |= SpenSettingSelectionInfo.FIND_TYPE_TABLE;
                            continue;
                        case 112:
                            int iMo4377n = abstractC1957r.mo4377n();
                            if (EnumC1814f0.m4026b(iMo4377n) == null) {
                                m4632X(14, iMo4377n);
                            } else {
                                this.f7718l2 = iMo4377n;
                                this.f7712e |= SpenSettingSelectionInfo.FIND_TYPE_WEB;
                                continue;
                            }
                            break;
                        default:
                            if (!mo3858E().m4747A(iMo4358D, abstractC1957r)) {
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
        m4190i0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1888l2 c1888l2Mo3894t = mo3894t();
        if (c1888l2Mo3894t.mo3882b()) {
            return c1888l2Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1888l2Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1888l2.f7762j2;
    }
}
