package com.google.protobuf;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.ocr.MOCRLang;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.x */
/* JADX INFO: loaded from: classes.dex */
public final class C2029x extends AbstractC1987t5 {

    /* JADX INFO: renamed from: H */
    public List f8196H;

    /* JADX INFO: renamed from: L */
    public List f8197L;

    /* JADX INFO: renamed from: M */
    public List f8198M;

    /* JADX INFO: renamed from: Q */
    public List f8199Q;

    /* JADX INFO: renamed from: V1 */
    public List f8200V1;

    /* JADX INFO: renamed from: X */
    public List f8201X;

    /* JADX INFO: renamed from: Y */
    public C1972s2 f8202Y;

    /* JADX INFO: renamed from: Z */
    public C1859i9 f8203Z;

    /* JADX INFO: renamed from: e */
    public int f8204e;

    /* JADX INFO: renamed from: f */
    public Serializable f8205f;

    /* JADX INFO: renamed from: h2 */
    public C1893l7 f8206h2;

    /* JADX INFO: renamed from: s */
    public List f8207s;

    public C2029x() {
        super(null);
        this.f8205f = "";
        List list = Collections.EMPTY_LIST;
        this.f8207s = list;
        this.f8196H = list;
        this.f8197L = list;
        this.f8198M = list;
        this.f8199Q = list;
        this.f8201X = list;
        this.f8200V1 = list;
        this.f8206h2 = C1893l7.f7800c;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4730g0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4730g0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8286d;
        c1856i6.mo4132c(C1802e0.class, C2029x.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1802e0.f7525V1;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        C1972s2 c1972s2;
        for (int i11 = 0; i11 < this.f8207s.size(); i11++) {
            if (((C2007v1) this.f8207s.get(i11)).mo3882b()) {
            }
        }
        for (int i12 = 0; i12 < this.f8196H.size(); i12++) {
            if (((C2007v1) this.f8196H.get(i12)).mo3882b()) {
            }
        }
        for (int i13 = 0; i13 < this.f8197L.size(); i13++) {
            if (((C1802e0) this.f8197L.get(i13)).mo3882b()) {
            }
        }
        for (int i14 = 0; i14 < this.f8198M.size(); i14++) {
            if (((C1886l0) this.f8198M.get(i14)).mo3882b()) {
            }
        }
        for (int i15 = 0; i15 < this.f8199Q.size(); i15++) {
            if (((C1753a0) this.f8199Q.get(i15)).mo3882b()) {
            }
        }
        for (int i16 = 0; i16 < this.f8201X.size(); i16++) {
            if (((C1781c3) this.f8201X.get(i16)).mo3882b()) {
            }
        }
        if ((this.f8204e & 128) == 0) {
            return true;
        }
        C1859i9 c1859i9 = this.f8203Z;
        if (c1859i9 == null) {
            c1972s2 = this.f8202Y;
            if (c1972s2 == null) {
                c1972s2 = C1972s2.f8067Y;
            }
        } else {
            c1972s2 = (C1972s2) c1859i9.m4138g();
        }
        return c1972s2.mo3882b();
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C1802e0 c1802e0Mo3894t = mo3894t();
        if (c1802e0Mo3894t.mo3882b()) {
            return c1802e0Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1802e0Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final C1802e0 mo3894t() {
        int i11;
        C1802e0 c1802e0 = new C1802e0(this);
        c1802e0.f7535d = "";
        c1802e0.f7532Y = C1893l7.f7800c;
        c1802e0.f7533Z = (byte) -1;
        if ((this.f8204e & 2) != 0) {
            this.f8207s = Collections.unmodifiableList(this.f8207s);
            this.f8204e &= -3;
        }
        c1802e0.f7536e = this.f8207s;
        if ((this.f8204e & 4) != 0) {
            this.f8196H = Collections.unmodifiableList(this.f8196H);
            this.f8204e &= -5;
        }
        c1802e0.f7537f = this.f8196H;
        if ((this.f8204e & 8) != 0) {
            this.f8197L = Collections.unmodifiableList(this.f8197L);
            this.f8204e &= -9;
        }
        c1802e0.f7538s = this.f8197L;
        if ((this.f8204e & 16) != 0) {
            this.f8198M = Collections.unmodifiableList(this.f8198M);
            this.f8204e &= -17;
        }
        c1802e0.f7527H = this.f8198M;
        if ((this.f8204e & 32) != 0) {
            this.f8199Q = Collections.unmodifiableList(this.f8199Q);
            this.f8204e &= -33;
        }
        c1802e0.f7528L = this.f8199Q;
        if ((this.f8204e & 64) != 0) {
            this.f8201X = Collections.unmodifiableList(this.f8201X);
            this.f8204e &= -65;
        }
        c1802e0.f7529M = this.f8201X;
        if ((this.f8204e & 256) != 0) {
            this.f8200V1 = Collections.unmodifiableList(this.f8200V1);
            this.f8204e &= -257;
        }
        c1802e0.f7531X = this.f8200V1;
        int i12 = this.f8204e;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c1802e0.f7535d = this.f8205f;
                i11 = 1;
            } else {
                i11 = 0;
            }
            if ((i12 & 128) != 0) {
                C1859i9 c1859i9 = this.f8203Z;
                c1802e0.f7530Q = c1859i9 == null ? this.f8202Y : (C1972s2) c1859i9.m4134c();
                i11 |= 2;
            }
            if ((i12 & 512) != 0) {
                this.f8206h2.m4039f();
                c1802e0.f7532Y = this.f8206h2;
            }
            c1802e0.f7534c |= i11;
        }
        m4633Y();
        return c1802e0;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m4727d0() {
        if ((this.f8204e & 32) == 0) {
            this.f8199Q = new ArrayList(this.f8199Q);
            this.f8204e |= 32;
        }
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C2029x mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1802e0) {
            m4729f0((C1802e0) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    /* JADX INFO: renamed from: f0 */
    public final C2029x m4729f0(C1802e0 c1802e0) {
        C1972s2 c1972s2;
        C1972s2 c1972s3;
        if (c1802e0 == C1802e0.f7525V1) {
            return this;
        }
        if ((c1802e0.f7534c & 1) != 0) {
            this.f8205f = c1802e0.f7535d;
            this.f8204e |= 1;
            m4634Z();
        }
        if (!c1802e0.f7536e.isEmpty()) {
            if (this.f8207s.isEmpty()) {
                this.f8207s = c1802e0.f7536e;
                this.f8204e &= -3;
            } else {
                if ((this.f8204e & 2) == 0) {
                    this.f8207s = new ArrayList(this.f8207s);
                    this.f8204e |= 2;
                }
                this.f8207s.addAll(c1802e0.f7536e);
            }
            m4634Z();
        }
        if (!c1802e0.f7537f.isEmpty()) {
            if (this.f8196H.isEmpty()) {
                this.f8196H = c1802e0.f7537f;
                this.f8204e &= -5;
            } else {
                if ((this.f8204e & 4) == 0) {
                    this.f8196H = new ArrayList(this.f8196H);
                    this.f8204e |= 4;
                }
                this.f8196H.addAll(c1802e0.f7537f);
            }
            m4634Z();
        }
        if (!c1802e0.f7538s.isEmpty()) {
            if (this.f8197L.isEmpty()) {
                this.f8197L = c1802e0.f7538s;
                this.f8204e &= -9;
            } else {
                if ((this.f8204e & 8) == 0) {
                    this.f8197L = new ArrayList(this.f8197L);
                    this.f8204e |= 8;
                }
                this.f8197L.addAll(c1802e0.f7538s);
            }
            m4634Z();
        }
        if (!c1802e0.f7527H.isEmpty()) {
            if (this.f8198M.isEmpty()) {
                this.f8198M = c1802e0.f7527H;
                this.f8204e &= -17;
            } else {
                if ((this.f8204e & 16) == 0) {
                    this.f8198M = new ArrayList(this.f8198M);
                    this.f8204e |= 16;
                }
                this.f8198M.addAll(c1802e0.f7527H);
            }
            m4634Z();
        }
        if (!c1802e0.f7528L.isEmpty()) {
            if (this.f8199Q.isEmpty()) {
                this.f8199Q = c1802e0.f7528L;
                this.f8204e &= -33;
            } else {
                m4727d0();
                this.f8199Q.addAll(c1802e0.f7528L);
            }
            m4634Z();
        }
        if (!c1802e0.f7529M.isEmpty()) {
            if (this.f8201X.isEmpty()) {
                this.f8201X = c1802e0.f7529M;
                this.f8204e &= -65;
            } else {
                if ((this.f8204e & 64) == 0) {
                    this.f8201X = new ArrayList(this.f8201X);
                    this.f8204e |= 64;
                }
                this.f8201X.addAll(c1802e0.f7529M);
            }
            m4634Z();
        }
        if (c1802e0.m3999P()) {
            C1972s2 c1972s2M3998O = c1802e0.m3998O();
            C1859i9 c1859i9 = this.f8203Z;
            if (c1859i9 == null) {
                int i11 = this.f8204e;
                if ((i11 & 128) == 0 || (c1972s2 = this.f8202Y) == null || c1972s2 == (c1972s3 = C1972s2.f8067Y)) {
                    this.f8202Y = c1972s2M3998O;
                } else {
                    this.f8204e = i11 | 128;
                    m4634Z();
                    C1859i9 c1859i10 = this.f8203Z;
                    if (c1859i10 == null) {
                        if (c1859i10 == null) {
                            C1972s2 c1972s4 = this.f8202Y;
                            if (c1972s4 != null) {
                                c1972s3 = c1972s4;
                            }
                        } else {
                            c1972s3 = (C1972s2) c1859i10.m4138g();
                        }
                        this.f8203Z = new C1859i9((AbstractC1880k6) c1972s3, m4631U(), this.f8108c);
                        this.f8202Y = null;
                    }
                    ((C1960r2) this.f8203Z.m4136e()).m4553k0(c1972s2M3998O);
                }
            } else {
                c1859i9.m4140i(c1972s2M3998O);
            }
            if (this.f8202Y != null) {
                this.f8204e |= 128;
                m4634Z();
            }
        }
        if (!c1802e0.f7531X.isEmpty()) {
            if (this.f8200V1.isEmpty()) {
                this.f8200V1 = c1802e0.f7531X;
                this.f8204e &= -257;
            } else {
                if ((this.f8204e & 256) == 0) {
                    this.f8200V1 = new ArrayList(this.f8200V1);
                    this.f8204e |= 256;
                }
                this.f8200V1.addAll(c1802e0.f7531X);
            }
            m4634Z();
        }
        if (!c1802e0.f7532Y.isEmpty()) {
            if (this.f8206h2.isEmpty()) {
                this.f8206h2 = c1802e0.f7532Y;
                this.f8204e |= 512;
            } else {
                if (!this.f8206h2.f7586a) {
                    this.f8206h2 = new C1893l7(this.f8206h2);
                }
                this.f8204e |= 512;
                this.f8206h2.addAll(c1802e0.f7532Y);
            }
            m4634Z();
        }
        mo3865L(c1802e0.f7740b);
        m4634Z();
        return this;
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC2045y3.f8284c;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m4730g0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        C1972s2 c1972s2;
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
                            this.f8205f = abstractC1957r.mo4375l();
                            this.f8204e |= 1;
                            continue;
                        case 18:
                            C2007v1 c2007v1 = (C2007v1) abstractC1957r.mo4384u(C2007v1.f8143i2, c1795d5);
                            if ((this.f8204e & 2) == 0) {
                                this.f8207s = new ArrayList(this.f8207s);
                                this.f8204e |= 2;
                            }
                            this.f8207s.add(c2007v1);
                            continue;
                        case 26:
                            C1802e0 c1802e0 = (C1802e0) abstractC1957r.mo4384u(C1802e0.f7526h2, c1795d5);
                            if ((this.f8204e & 8) == 0) {
                                this.f8197L = new ArrayList(this.f8197L);
                                this.f8204e |= 8;
                            }
                            this.f8197L.add(c1802e0);
                            continue;
                        case 34:
                            C1886l0 c1886l0 = (C1886l0) abstractC1957r.mo4384u(C1886l0.f7754Q, c1795d5);
                            if ((this.f8204e & 16) == 0) {
                                this.f8198M = new ArrayList(this.f8198M);
                                this.f8204e |= 16;
                            }
                            this.f8198M.add(c1886l0);
                            continue;
                        case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                            C1753a0 c1753a0 = (C1753a0) abstractC1957r.mo4384u(C1753a0.f7392L, c1795d5);
                            m4727d0();
                            this.f8199Q.add(c1753a0);
                            continue;
                        case MOCRLang.CYRILLIC /* 50 */:
                            C2007v1 c2007v2 = (C2007v1) abstractC1957r.mo4384u(C2007v1.f8143i2, c1795d5);
                            if ((this.f8204e & 4) == 0) {
                                this.f8196H = new ArrayList(this.f8196H);
                                this.f8204e |= 4;
                            }
                            this.f8196H.add(c2007v2);
                            continue;
                        case 58:
                            C1859i9 c1859i9 = this.f8203Z;
                            if (c1859i9 == null) {
                                if (c1859i9 == null) {
                                    c1972s2 = this.f8202Y;
                                    if (c1972s2 == null) {
                                        c1972s2 = C1972s2.f8067Y;
                                    }
                                } else {
                                    c1972s2 = (C1972s2) c1859i9.m4138g();
                                }
                                this.f8203Z = new C1859i9((AbstractC1880k6) c1972s2, m4631U(), this.f8108c);
                                this.f8202Y = null;
                            }
                            abstractC1957r.mo4385v(this.f8203Z.m4136e(), c1795d5);
                            this.f8204e |= 128;
                            continue;
                        case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                            C1781c3 c1781c3 = (C1781c3) abstractC1957r.mo4384u(C1781c3.f7472H, c1795d5);
                            if ((this.f8204e & 64) == 0) {
                                this.f8201X = new ArrayList(this.f8201X);
                                this.f8204e |= 64;
                            }
                            this.f8201X.add(c1781c3);
                            continue;
                        case 74:
                            C1790d0 c1790d0 = (C1790d0) abstractC1957r.mo4384u(C1790d0.f7488H, c1795d5);
                            if ((this.f8204e & 256) == 0) {
                                this.f8200V1 = new ArrayList(this.f8200V1);
                                this.f8204e |= 256;
                            }
                            this.f8200V1.add(c1790d0);
                            continue;
                        case 82:
                            C1897m c1897mMo4375l = abstractC1957r.mo4375l();
                            if (!this.f8206h2.f7586a) {
                                this.f8206h2 = new C1893l7(this.f8206h2);
                            }
                            this.f8204e |= 512;
                            this.f8206h2.mo4063g(c1897mMo4375l);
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

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4730g0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1802e0 c1802e0Mo3894t = mo3894t();
        if (c1802e0Mo3894t.mo3882b()) {
            return c1802e0Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1802e0Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1802e0.f7525V1;
    }
}
