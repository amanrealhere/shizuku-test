package com.google.protobuf;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.Serializable;

/* JADX INFO: renamed from: com.google.protobuf.s1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1971s1 extends AbstractC1987t5 {

    /* JADX INFO: renamed from: H */
    public int f8054H;

    /* JADX INFO: renamed from: L */
    public int f8055L;

    /* JADX INFO: renamed from: M */
    public Serializable f8056M;

    /* JADX INFO: renamed from: Q */
    public Serializable f8057Q;

    /* JADX INFO: renamed from: V1 */
    public C1852i2 f8058V1;

    /* JADX INFO: renamed from: X */
    public Serializable f8059X;

    /* JADX INFO: renamed from: Y */
    public int f8060Y;

    /* JADX INFO: renamed from: Z */
    public Serializable f8061Z;

    /* JADX INFO: renamed from: e */
    public int f8062e;

    /* JADX INFO: renamed from: f */
    public Serializable f8063f;

    /* JADX INFO: renamed from: h2 */
    public C1859i9 f8064h2;

    /* JADX INFO: renamed from: i2 */
    public boolean f8065i2;

    /* JADX INFO: renamed from: s */
    public int f8066s;

    public C1971s1() {
        super(null);
        this.f8063f = "";
        this.f8054H = 1;
        this.f8055L = 1;
        this.f8056M = "";
        this.f8057Q = "";
        this.f8059X = "";
        this.f8061Z = "";
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C2007v1) {
            m4597d0((C2007v1) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4598e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4598e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C2007v1) {
            m4597d0((C2007v1) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8302n;
        c1856i6.mo4132c(C2007v1.class, C1971s1.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C2007v1.f8142h2;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        C1852i2 c1852i2;
        if ((this.f8062e & 512) == 0) {
            return true;
        }
        C1859i9 c1859i9 = this.f8064h2;
        if (c1859i9 == null) {
            c1852i2 = this.f8058V1;
            if (c1852i2 == null) {
                c1852i2 = C1852i2.f7627l2;
            }
        } else {
            c1852i2 = (C1852i2) c1859i9.m4138g();
        }
        return c1852i2.mo3882b();
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C2007v1 c2007v1Mo3894t = mo3894t();
        if (c2007v1Mo3894t.mo3882b()) {
            return c2007v1Mo3894t;
        }
        throw AbstractC1752a.m3854N(c2007v1Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final C2007v1 mo3894t() {
        C2007v1 c2007v1 = new C2007v1(this);
        c2007v1.f8153d = "";
        int i11 = 0;
        c2007v1.f8154e = 0;
        c2007v1.f8155f = 1;
        c2007v1.f8156s = 1;
        c2007v1.f8144H = "";
        c2007v1.f8145L = "";
        c2007v1.f8146M = "";
        c2007v1.f8147Q = 0;
        c2007v1.f8149X = "";
        c2007v1.f8151Z = false;
        c2007v1.f8148V1 = (byte) -1;
        int i12 = this.f8062e;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c2007v1.f8153d = this.f8063f;
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                c2007v1.f8154e = this.f8066s;
                i11 |= 2;
            }
            if ((i12 & 4) != 0) {
                c2007v1.f8155f = this.f8054H;
                i11 |= 4;
            }
            if ((i12 & 8) != 0) {
                c2007v1.f8156s = this.f8055L;
                i11 |= 8;
            }
            if ((i12 & 16) != 0) {
                c2007v1.f8144H = this.f8056M;
                i11 |= 16;
            }
            if ((i12 & 32) != 0) {
                c2007v1.f8145L = this.f8057Q;
                i11 |= 32;
            }
            if ((i12 & 64) != 0) {
                c2007v1.f8146M = this.f8059X;
                i11 |= 64;
            }
            if ((i12 & 128) != 0) {
                c2007v1.f8147Q = this.f8060Y;
                i11 |= 128;
            }
            if ((i12 & 256) != 0) {
                c2007v1.f8149X = this.f8061Z;
                i11 |= 256;
            }
            if ((i12 & 512) != 0) {
                C1859i9 c1859i9 = this.f8064h2;
                c2007v1.f8150Y = c1859i9 == null ? this.f8058V1 : (C1852i2) c1859i9.m4134c();
                i11 |= 512;
            }
            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                c2007v1.f8151Z = this.f8065i2;
                i11 |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
            }
            c2007v1.f8152c |= i11;
        }
        m4633Y();
        return c2007v1;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m4597d0(C2007v1 c2007v1) {
        C1852i2 c1852i2;
        C1852i2 c1852i3;
        if (c2007v1 == C2007v1.f8142h2) {
            return;
        }
        if ((c2007v1.f8152c & 1) != 0) {
            this.f8063f = c2007v1.f8153d;
            this.f8062e |= 1;
            m4634Z();
        }
        if (c2007v1.m4690X()) {
            this.f8066s = c2007v1.f8154e;
            this.f8062e |= 2;
            m4634Z();
        }
        if (c2007v1.m4689W()) {
            EnumC1983t1 enumC1983t1M4626b = EnumC1983t1.m4626b(c2007v1.f8155f);
            if (enumC1983t1M4626b == null) {
                enumC1983t1M4626b = EnumC1983t1.LABEL_OPTIONAL;
            }
            enumC1983t1M4626b.getClass();
            this.f8062e |= 4;
            this.f8054H = enumC1983t1M4626b.mo3888a();
            m4634Z();
        }
        if (c2007v1.m4694b0()) {
            EnumC1995u1 enumC1995u1M4655b = EnumC1995u1.m4655b(c2007v1.f8156s);
            if (enumC1995u1M4655b == null) {
                enumC1995u1M4655b = EnumC1995u1.TYPE_DOUBLE;
            }
            enumC1995u1M4655b.getClass();
            this.f8062e |= 8;
            this.f8055L = enumC1995u1M4655b.mo3888a();
            m4634Z();
        }
        if (c2007v1.m4695c0()) {
            this.f8056M = c2007v1.f8144H;
            this.f8062e |= 16;
            m4634Z();
        }
        if (c2007v1.m4687U()) {
            this.f8057Q = c2007v1.f8145L;
            this.f8062e |= 32;
            m4634Z();
        }
        if (c2007v1.m4686T()) {
            this.f8059X = c2007v1.f8146M;
            this.f8062e |= 64;
            m4634Z();
        }
        if (c2007v1.m4691Y()) {
            this.f8060Y = c2007v1.f8147Q;
            this.f8062e |= 128;
            m4634Z();
        }
        if (c2007v1.m4688V()) {
            this.f8061Z = c2007v1.f8149X;
            this.f8062e |= 256;
            m4634Z();
        }
        if (c2007v1.m4692Z()) {
            C1852i2 c1852i2M4684R = c2007v1.m4684R();
            C1859i9 c1859i9 = this.f8064h2;
            if (c1859i9 == null) {
                int i11 = this.f8062e;
                if ((i11 & 512) == 0 || (c1852i2 = this.f8058V1) == null || c1852i2 == (c1852i3 = C1852i2.f7627l2)) {
                    this.f8058V1 = c1852i2M4684R;
                } else {
                    this.f8062e = i11 | 512;
                    m4634Z();
                    C1859i9 c1859i10 = this.f8064h2;
                    if (c1859i10 == null) {
                        if (c1859i10 == null) {
                            C1852i2 c1852i4 = this.f8058V1;
                            if (c1852i4 != null) {
                                c1852i3 = c1852i4;
                            }
                        } else {
                            c1852i3 = (C1852i2) c1859i10.m4138g();
                        }
                        this.f8064h2 = new C1859i9((AbstractC1880k6) c1852i3, m4631U(), this.f8108c);
                        this.f8058V1 = null;
                    }
                    ((C2031x1) this.f8064h2.m4136e()).m4734m0(c1852i2M4684R);
                }
            } else {
                c1859i9.m4140i(c1852i2M4684R);
            }
            if (this.f8058V1 != null) {
                this.f8062e |= 512;
                m4634Z();
            }
        }
        if (c2007v1.m4693a0()) {
            this.f8065i2 = c2007v1.f8151Z;
            this.f8062e |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
            m4634Z();
        }
        mo3865L(c2007v1.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4598e0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        C1852i2 c1852i2;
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
                            this.f8063f = abstractC1957r.mo4375l();
                            this.f8062e |= 1;
                            continue;
                        case 18:
                            this.f8057Q = abstractC1957r.mo4375l();
                            this.f8062e |= 32;
                            continue;
                        case 24:
                            this.f8066s = abstractC1957r.mo4382s();
                            this.f8062e |= 2;
                            continue;
                        case 32:
                            int iMo4377n = abstractC1957r.mo4377n();
                            if (EnumC1983t1.m4626b(iMo4377n) == null) {
                                m4632X(4, iMo4377n);
                            } else {
                                this.f8054H = iMo4377n;
                                this.f8062e |= 4;
                                continue;
                            }
                            break;
                        case MOCRLang.KOREAN /* 40 */:
                            int iMo4377n2 = abstractC1957r.mo4377n();
                            if (EnumC1995u1.m4655b(iMo4377n2) == null) {
                                m4632X(5, iMo4377n2);
                            } else {
                                this.f8055L = iMo4377n2;
                                this.f8062e |= 8;
                                continue;
                            }
                            break;
                        case MOCRLang.CYRILLIC /* 50 */:
                            this.f8056M = abstractC1957r.mo4375l();
                            this.f8062e |= 16;
                            continue;
                        case 58:
                            this.f8059X = abstractC1957r.mo4375l();
                            this.f8062e |= 64;
                            continue;
                        case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                            C1859i9 c1859i9 = this.f8064h2;
                            if (c1859i9 == null) {
                                if (c1859i9 == null) {
                                    c1852i2 = this.f8058V1;
                                    if (c1852i2 == null) {
                                        c1852i2 = C1852i2.f7627l2;
                                    }
                                } else {
                                    c1852i2 = (C1852i2) c1859i9.m4138g();
                                }
                                this.f8064h2 = new C1859i9((AbstractC1880k6) c1852i2, m4631U(), this.f8108c);
                                this.f8058V1 = null;
                            }
                            abstractC1957r.mo4385v(this.f8064h2.m4136e(), c1795d5);
                            this.f8062e |= 512;
                            continue;
                        case Configuration.ScreenAiEngineConfiguration.TABLESOLUTION_FIELD_NUMBER /* 72 */:
                            this.f8060Y = abstractC1957r.mo4382s();
                            this.f8062e |= 128;
                            continue;
                        case 82:
                            this.f8061Z = abstractC1957r.mo4375l();
                            this.f8062e |= 256;
                            continue;
                        case 136:
                            this.f8065i2 = abstractC1957r.mo4374k();
                            this.f8062e |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
                            continue;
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

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC2045y3.f8301m;
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4598e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C2007v1 c2007v1Mo3894t = mo3894t();
        if (c2007v1Mo3894t.mo3882b()) {
            return c2007v1Mo3894t;
        }
        throw AbstractC1752a.m3854N(c2007v1Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C2007v1.f8142h2;
    }
}
