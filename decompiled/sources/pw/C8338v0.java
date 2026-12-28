package pw;

import com.google.protobuf.C2023w5;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p036bq.C1192c;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10817d;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10835m;
import p511vw.C10815c;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;

/* JADX INFO: renamed from: pw.v0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8338v0 extends AbstractC10835m {

    /* JADX INFO: renamed from: h2 */
    public static final C8338v0 f35295h2;

    /* JADX INFO: renamed from: i2 */
    public static final C8287a f35296i2 = new C8287a(19);

    /* JADX INFO: renamed from: H */
    public int f35297H;

    /* JADX INFO: renamed from: L */
    public C8334t0 f35298L;

    /* JADX INFO: renamed from: M */
    public int f35299M;

    /* JADX INFO: renamed from: Q */
    public List f35300Q;

    /* JADX INFO: renamed from: V1 */
    public int f35301V1;

    /* JADX INFO: renamed from: X */
    public List f35302X;

    /* JADX INFO: renamed from: Y */
    public List f35303Y;

    /* JADX INFO: renamed from: Z */
    public byte f35304Z;

    /* JADX INFO: renamed from: b */
    public final AbstractC10817d f35305b;

    /* JADX INFO: renamed from: c */
    public int f35306c;

    /* JADX INFO: renamed from: d */
    public int f35307d;

    /* JADX INFO: renamed from: e */
    public int f35308e;

    /* JADX INFO: renamed from: f */
    public List f35309f;

    /* JADX INFO: renamed from: s */
    public C8334t0 f35310s;

    static {
        C8338v0 c8338v0 = new C8338v0();
        f35295h2 = c8338v0;
        c8338v0.f35307d = 6;
        c8338v0.f35308e = 0;
        List list = Collections.EMPTY_LIST;
        c8338v0.f35309f = list;
        C8334t0 c8334t0 = C8334t0.f35250l2;
        c8338v0.f35310s = c8334t0;
        c8338v0.f35297H = 0;
        c8338v0.f35298L = c8334t0;
        c8338v0.f35299M = 0;
        c8338v0.f35300Q = list;
        c8338v0.f35302X = list;
        c8338v0.f35303Y = list;
    }

    public C8338v0(C8336u0 c8336u0) {
        super(c8336u0);
        this.f35304Z = (byte) -1;
        this.f35301V1 = -1;
        this.f35305b = c8336u0.f43155a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: a */
    public final AbstractC10811a mo17390a() {
        return f35295h2;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f35304Z;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if ((this.f35306c & 2) != 2) {
            this.f35304Z = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f35309f.size(); i11++) {
            if (!((C8344y0) this.f35309f.get(i11)).mo17391b()) {
                this.f35304Z = (byte) 0;
                return false;
            }
        }
        if ((this.f35306c & 4) == 4 && !this.f35310s.mo17391b()) {
            this.f35304Z = (byte) 0;
            return false;
        }
        if ((this.f35306c & 16) == 16 && !this.f35298L.mo17391b()) {
            this.f35304Z = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < this.f35300Q.size(); i12++) {
            if (!((C8308h) this.f35300Q.get(i12)).mo17391b()) {
                this.f35304Z = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < this.f35303Y.size(); i13++) {
            if (!((C8317l) this.f35303Y.get(i13)).mo17391b()) {
                this.f35304Z = (byte) 0;
                return false;
            }
        }
        if (m20211i()) {
            this.f35304Z = (byte) 1;
            return true;
        }
        this.f35304Z = (byte) 0;
        return false;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f35301V1;
        if (i11 != -1) {
            return i11;
        }
        int iM2864c = (this.f35306c & 1) == 1 ? C1192c.m2864c(1, this.f35307d) : 0;
        if ((this.f35306c & 2) == 2) {
            iM2864c += C1192c.m2864c(2, this.f35308e);
        }
        for (int i12 = 0; i12 < this.f35309f.size(); i12++) {
            iM2864c += C1192c.m2866e(3, (AbstractC10811a) this.f35309f.get(i12));
        }
        if ((this.f35306c & 4) == 4) {
            iM2864c += C1192c.m2866e(4, this.f35310s);
        }
        if ((this.f35306c & 8) == 8) {
            iM2864c += C1192c.m2864c(5, this.f35297H);
        }
        if ((this.f35306c & 16) == 16) {
            iM2864c += C1192c.m2866e(6, this.f35298L);
        }
        if ((this.f35306c & 32) == 32) {
            iM2864c += C1192c.m2864c(7, this.f35299M);
        }
        for (int i13 = 0; i13 < this.f35300Q.size(); i13++) {
            iM2864c += C1192c.m2866e(8, (AbstractC10811a) this.f35300Q.get(i13));
        }
        int iM2865d = 0;
        for (int i14 = 0; i14 < this.f35302X.size(); i14++) {
            iM2865d += C1192c.m2865d(((Integer) this.f35302X.get(i14)).intValue());
        }
        int size = (this.f35302X.size() * 2) + iM2864c + iM2865d;
        for (int i15 = 0; i15 < this.f35303Y.size(); i15++) {
            size += C1192c.m2866e(32, (AbstractC10811a) this.f35303Y.get(i15));
        }
        int size2 = this.f35305b.size() + m20212j() + size;
        this.f35301V1 = size2;
        return size2;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return C8336u0.m17459i();
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8336u0 c8336u0M17459i = C8336u0.m17459i();
        c8336u0M17459i.m17461k(this);
        return c8336u0M17459i;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        C2023w5 c2023w5 = new C2023w5(this);
        if ((this.f35306c & 1) == 1) {
            c1192c.m2887t(1, this.f35307d);
        }
        if ((this.f35306c & 2) == 2) {
            c1192c.m2887t(2, this.f35308e);
        }
        for (int i11 = 0; i11 < this.f35309f.size(); i11++) {
            c1192c.m2889v(3, (AbstractC10811a) this.f35309f.get(i11));
        }
        if ((this.f35306c & 4) == 4) {
            c1192c.m2889v(4, this.f35310s);
        }
        if ((this.f35306c & 8) == 8) {
            c1192c.m2887t(5, this.f35297H);
        }
        if ((this.f35306c & 16) == 16) {
            c1192c.m2889v(6, this.f35298L);
        }
        if ((this.f35306c & 32) == 32) {
            c1192c.m2887t(7, this.f35299M);
        }
        for (int i12 = 0; i12 < this.f35300Q.size(); i12++) {
            c1192c.m2889v(8, (AbstractC10811a) this.f35300Q.get(i12));
        }
        for (int i13 = 0; i13 < this.f35302X.size(); i13++) {
            c1192c.m2887t(31, ((Integer) this.f35302X.get(i13)).intValue());
        }
        for (int i14 = 0; i14 < this.f35303Y.size(); i14++) {
            c1192c.m2889v(32, (AbstractC10811a) this.f35303Y.get(i14));
        }
        c2023w5.m4721b(200, c1192c);
        c1192c.m2892y(this.f35305b);
    }

    public C8338v0() {
        this.f35304Z = (byte) -1;
        this.f35301V1 = -1;
        this.f35305b = AbstractC10817d.f43128a;
    }

    public C8338v0(C10819e c10819e, C10823g c10823g) {
        this.f35304Z = (byte) -1;
        this.f35301V1 = -1;
        this.f35307d = 6;
        boolean z9 = false;
        this.f35308e = 0;
        List list = Collections.EMPTY_LIST;
        this.f35309f = list;
        C8334t0 c8334t0 = C8334t0.f35250l2;
        this.f35310s = c8334t0;
        this.f35297H = 0;
        this.f35298L = c8334t0;
        this.f35299M = 0;
        this.f35300Q = list;
        this.f35302X = list;
        this.f35303Y = list;
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        int i11 = 0;
        while (!z9) {
            try {
                try {
                    int iM20185n = c10819e.m20185n();
                    C8332s0 c8332s0M17455s = null;
                    switch (iM20185n) {
                        case 0:
                            break;
                        case 8:
                            this.f35306c |= 1;
                            this.f35307d = c10819e.m20182k();
                            continue;
                        case 16:
                            this.f35306c |= 2;
                            this.f35308e = c10819e.m20182k();
                            continue;
                        case 26:
                            if ((i11 & 4) != 4) {
                                this.f35309f = new ArrayList();
                                i11 |= 4;
                            }
                            this.f35309f.add(c10819e.m20178g(C8344y0.f35336Z, c10823g));
                            continue;
                        case 34:
                            if ((this.f35306c & 4) == 4) {
                                C8334t0 c8334t1 = this.f35310s;
                                c8334t1.getClass();
                                c8332s0M17455s = C8334t0.m17455s(c8334t1);
                            }
                            C8334t0 c8334t2 = (C8334t0) c10819e.m20178g(C8334t0.f35251m2, c10823g);
                            this.f35310s = c8334t2;
                            if (c8332s0M17455s != null) {
                                c8332s0M17455s.m17454k(c8334t2);
                                this.f35310s = c8332s0M17455s.m17453g();
                            }
                            this.f35306c |= 4;
                            continue;
                        case MOCRLang.KOREAN /* 40 */:
                            this.f35306c |= 8;
                            this.f35297H = c10819e.m20182k();
                            continue;
                        case MOCRLang.CYRILLIC /* 50 */:
                            if ((this.f35306c & 16) == 16) {
                                C8334t0 c8334t3 = this.f35298L;
                                c8334t3.getClass();
                                c8332s0M17455s = C8334t0.m17455s(c8334t3);
                            }
                            C8334t0 c8334t4 = (C8334t0) c10819e.m20178g(C8334t0.f35251m2, c10823g);
                            this.f35298L = c8334t4;
                            if (c8332s0M17455s != null) {
                                c8332s0M17455s.m17454k(c8334t4);
                                this.f35298L = c8332s0M17455s.m17453g();
                            }
                            this.f35306c |= 16;
                            continue;
                        case 56:
                            this.f35306c |= 32;
                            this.f35299M = c10819e.m20182k();
                            continue;
                        case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                            if ((i11 & 128) != 128) {
                                this.f35300Q = new ArrayList();
                                i11 |= 128;
                            }
                            this.f35300Q.add(c10819e.m20178g(C8308h.f35028H, c10823g));
                            continue;
                        case 248:
                            if ((i11 & 256) != 256) {
                                this.f35302X = new ArrayList();
                                i11 |= 256;
                            }
                            this.f35302X.add(Integer.valueOf(c10819e.m20182k()));
                            continue;
                        case LlmServiceConst.Error.Code.DEVICE_EXCEED_RATE_LIMIT /* 250 */:
                            int iM20175d = c10819e.m20175d(c10819e.m20182k());
                            if ((i11 & 256) != 256 && c10819e.m20173b() > 0) {
                                this.f35302X = new ArrayList();
                                i11 |= 256;
                            }
                            while (c10819e.m20173b() > 0) {
                                this.f35302X.add(Integer.valueOf(c10819e.m20182k()));
                            }
                            c10819e.m20174c(iM20175d);
                            continue;
                        case 258:
                            if ((i11 & 512) != 512) {
                                this.f35303Y = new ArrayList();
                                i11 |= 512;
                            }
                            this.f35303Y.add(c10819e.m20178g(C8317l.f35159H, c10823g));
                            continue;
                        default:
                            if (!m20216o(c10819e, c1192cM2871p, c10823g, iM20185n)) {
                                break;
                            }
                            break;
                    }
                    z9 = true;
                } catch (C10843t e2) {
                    e2.f43168a = this;
                    throw e2;
                } catch (IOException e11) {
                    C10843t c10843t = new C10843t(e11.getMessage());
                    c10843t.f43168a = this;
                    throw c10843t;
                }
            } catch (Throwable th2) {
                if ((i11 & 4) == 4) {
                    this.f35309f = Collections.unmodifiableList(this.f35309f);
                }
                if ((i11 & 128) == 128) {
                    this.f35300Q = Collections.unmodifiableList(this.f35300Q);
                }
                if ((i11 & 256) == 256) {
                    this.f35302X = Collections.unmodifiableList(this.f35302X);
                }
                if ((i11 & 512) == 512) {
                    this.f35303Y = Collections.unmodifiableList(this.f35303Y);
                }
                try {
                    c1192cM2871p.m2880l();
                } catch (IOException unused) {
                } finally {
                    this.f35305b = c10815c.m20154e();
                }
                m20215n();
                throw th2;
            }
        }
        if ((i11 & 4) == 4) {
            this.f35309f = Collections.unmodifiableList(this.f35309f);
        }
        if ((i11 & 128) == 128) {
            this.f35300Q = Collections.unmodifiableList(this.f35300Q);
        }
        if ((i11 & 256) == 256) {
            this.f35302X = Collections.unmodifiableList(this.f35302X);
        }
        if ((i11 & 512) == 512) {
            this.f35303Y = Collections.unmodifiableList(this.f35303Y);
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f35305b = c10815c.m20154e();
        }
        m20215n();
    }
}
