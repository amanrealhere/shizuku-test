package pw;

import com.google.protobuf.C2023w5;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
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

/* JADX INFO: renamed from: pw.t0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8334t0 extends AbstractC10835m {

    /* JADX INFO: renamed from: l2 */
    public static final C8334t0 f35250l2;

    /* JADX INFO: renamed from: m2 */
    public static final C8287a f35251m2 = new C8287a(17);

    /* JADX INFO: renamed from: H */
    public int f35252H;

    /* JADX INFO: renamed from: L */
    public int f35253L;

    /* JADX INFO: renamed from: M */
    public int f35254M;

    /* JADX INFO: renamed from: Q */
    public int f35255Q;

    /* JADX INFO: renamed from: V1 */
    public C8334t0 f35256V1;

    /* JADX INFO: renamed from: X */
    public int f35257X;

    /* JADX INFO: renamed from: Y */
    public C8334t0 f35258Y;

    /* JADX INFO: renamed from: Z */
    public int f35259Z;

    /* JADX INFO: renamed from: b */
    public final AbstractC10817d f35260b;

    /* JADX INFO: renamed from: c */
    public int f35261c;

    /* JADX INFO: renamed from: d */
    public List f35262d;

    /* JADX INFO: renamed from: e */
    public boolean f35263e;

    /* JADX INFO: renamed from: f */
    public int f35264f;

    /* JADX INFO: renamed from: h2 */
    public int f35265h2;

    /* JADX INFO: renamed from: i2 */
    public int f35266i2;

    /* JADX INFO: renamed from: j2 */
    public byte f35267j2;

    /* JADX INFO: renamed from: k2 */
    public int f35268k2;

    /* JADX INFO: renamed from: s */
    public C8334t0 f35269s;

    static {
        C8334t0 c8334t0 = new C8334t0();
        f35250l2 = c8334t0;
        c8334t0.m17457r();
    }

    public C8334t0(C8332s0 c8332s0) {
        super(c8332s0);
        this.f35267j2 = (byte) -1;
        this.f35268k2 = -1;
        this.f35260b = c8332s0.f43155a;
    }

    /* JADX INFO: renamed from: s */
    public static C8332s0 m17455s(C8334t0 c8334t0) {
        C8332s0 c8332s0M17452i = C8332s0.m17452i();
        c8332s0M17452i.m17454k(c8334t0);
        return c8332s0M17452i;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: a */
    public final AbstractC10811a mo17390a() {
        return f35250l2;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f35267j2;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < this.f35262d.size(); i11++) {
            if (!((C8330r0) this.f35262d.get(i11)).mo17391b()) {
                this.f35267j2 = (byte) 0;
                return false;
            }
        }
        if ((this.f35261c & 4) == 4 && !this.f35269s.mo17391b()) {
            this.f35267j2 = (byte) 0;
            return false;
        }
        if ((this.f35261c & 256) == 256 && !this.f35258Y.mo17391b()) {
            this.f35267j2 = (byte) 0;
            return false;
        }
        if ((this.f35261c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 1024 && !this.f35256V1.mo17391b()) {
            this.f35267j2 = (byte) 0;
            return false;
        }
        if (m20211i()) {
            this.f35267j2 = (byte) 1;
            return true;
        }
        this.f35267j2 = (byte) 0;
        return false;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f35268k2;
        if (i11 != -1) {
            return i11;
        }
        int iM2864c = (this.f35261c & SpenSettingSelectionInfo.FIND_TYPE_WEB) == 4096 ? C1192c.m2864c(1, this.f35266i2) : 0;
        for (int i12 = 0; i12 < this.f35262d.size(); i12++) {
            iM2864c += C1192c.m2866e(2, (AbstractC10811a) this.f35262d.get(i12));
        }
        if ((this.f35261c & 1) == 1) {
            iM2864c += C1192c.m2870k(3) + 1;
        }
        if ((this.f35261c & 2) == 2) {
            iM2864c += C1192c.m2864c(4, this.f35264f);
        }
        if ((this.f35261c & 4) == 4) {
            iM2864c += C1192c.m2866e(5, this.f35269s);
        }
        if ((this.f35261c & 16) == 16) {
            iM2864c += C1192c.m2864c(6, this.f35253L);
        }
        if ((this.f35261c & 32) == 32) {
            iM2864c += C1192c.m2864c(7, this.f35254M);
        }
        if ((this.f35261c & 8) == 8) {
            iM2864c += C1192c.m2864c(8, this.f35252H);
        }
        if ((this.f35261c & 64) == 64) {
            iM2864c += C1192c.m2864c(9, this.f35255Q);
        }
        if ((this.f35261c & 256) == 256) {
            iM2864c += C1192c.m2866e(10, this.f35258Y);
        }
        if ((this.f35261c & 512) == 512) {
            iM2864c += C1192c.m2864c(11, this.f35259Z);
        }
        if ((this.f35261c & 128) == 128) {
            iM2864c += C1192c.m2864c(12, this.f35257X);
        }
        if ((this.f35261c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 1024) {
            iM2864c += C1192c.m2866e(13, this.f35256V1);
        }
        if ((this.f35261c & SpenSettingSelectionInfo.FIND_TYPE_TABLE) == 2048) {
            iM2864c += C1192c.m2864c(14, this.f35265h2);
        }
        int size = this.f35260b.size() + m20212j() + iM2864c;
        this.f35268k2 = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return C8332s0.m17452i();
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        C2023w5 c2023w5 = new C2023w5(this);
        if ((this.f35261c & SpenSettingSelectionInfo.FIND_TYPE_WEB) == 4096) {
            c1192c.m2887t(1, this.f35266i2);
        }
        for (int i11 = 0; i11 < this.f35262d.size(); i11++) {
            c1192c.m2889v(2, (AbstractC10811a) this.f35262d.get(i11));
        }
        if ((this.f35261c & 1) == 1) {
            boolean z9 = this.f35263e;
            c1192c.m2876E(3, 0);
            c1192c.m2891x(z9 ? 1 : 0);
        }
        if ((this.f35261c & 2) == 2) {
            c1192c.m2887t(4, this.f35264f);
        }
        if ((this.f35261c & 4) == 4) {
            c1192c.m2889v(5, this.f35269s);
        }
        if ((this.f35261c & 16) == 16) {
            c1192c.m2887t(6, this.f35253L);
        }
        if ((this.f35261c & 32) == 32) {
            c1192c.m2887t(7, this.f35254M);
        }
        if ((this.f35261c & 8) == 8) {
            c1192c.m2887t(8, this.f35252H);
        }
        if ((this.f35261c & 64) == 64) {
            c1192c.m2887t(9, this.f35255Q);
        }
        if ((this.f35261c & 256) == 256) {
            c1192c.m2889v(10, this.f35258Y);
        }
        if ((this.f35261c & 512) == 512) {
            c1192c.m2887t(11, this.f35259Z);
        }
        if ((this.f35261c & 128) == 128) {
            c1192c.m2887t(12, this.f35257X);
        }
        if ((this.f35261c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 1024) {
            c1192c.m2889v(13, this.f35256V1);
        }
        if ((this.f35261c & SpenSettingSelectionInfo.FIND_TYPE_TABLE) == 2048) {
            c1192c.m2887t(14, this.f35265h2);
        }
        c2023w5.m4721b(200, c1192c);
        c1192c.m2892y(this.f35260b);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m17456q() {
        return (this.f35261c & 16) == 16;
    }

    /* JADX INFO: renamed from: r */
    public final void m17457r() {
        this.f35262d = Collections.EMPTY_LIST;
        this.f35263e = false;
        this.f35264f = 0;
        C8334t0 c8334t0 = f35250l2;
        this.f35269s = c8334t0;
        this.f35252H = 0;
        this.f35253L = 0;
        this.f35254M = 0;
        this.f35255Q = 0;
        this.f35257X = 0;
        this.f35258Y = c8334t0;
        this.f35259Z = 0;
        this.f35256V1 = c8334t0;
        this.f35265h2 = 0;
        this.f35266i2 = 0;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final C8332s0 mo17394e() {
        return m17455s(this);
    }

    public C8334t0() {
        this.f35267j2 = (byte) -1;
        this.f35268k2 = -1;
        this.f35260b = AbstractC10817d.f43128a;
    }

    public C8334t0(C10819e c10819e, C10823g c10823g) {
        this.f35267j2 = (byte) -1;
        this.f35268k2 = -1;
        m17457r();
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        boolean z9 = false;
        boolean z11 = false;
        while (!z9) {
            try {
                try {
                    int iM20185n = c10819e.m20185n();
                    C8287a c8287a = f35251m2;
                    C8332s0 c8332s0M17455s = null;
                    switch (iM20185n) {
                        case 0:
                            break;
                        case 8:
                            this.f35261c |= SpenSettingSelectionInfo.FIND_TYPE_WEB;
                            this.f35266i2 = c10819e.m20182k();
                            continue;
                        case 18:
                            if (!z11) {
                                this.f35262d = new ArrayList();
                                z11 = true;
                            }
                            this.f35262d.add(c10819e.m20178g(C8330r0.f35227L, c10823g));
                            continue;
                        case 24:
                            this.f35261c |= 1;
                            this.f35263e = c10819e.m20183l() != 0;
                            continue;
                        case 32:
                            this.f35261c |= 2;
                            this.f35264f = c10819e.m20182k();
                            continue;
                        case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                            if ((this.f35261c & 4) == 4) {
                                C8334t0 c8334t0 = this.f35269s;
                                c8334t0.getClass();
                                c8332s0M17455s = m17455s(c8334t0);
                            }
                            C8334t0 c8334t1 = (C8334t0) c10819e.m20178g(c8287a, c10823g);
                            this.f35269s = c8334t1;
                            if (c8332s0M17455s != null) {
                                c8332s0M17455s.m17454k(c8334t1);
                                this.f35269s = c8332s0M17455s.m17453g();
                            }
                            this.f35261c |= 4;
                            continue;
                        case 48:
                            this.f35261c |= 16;
                            this.f35253L = c10819e.m20182k();
                            continue;
                        case 56:
                            this.f35261c |= 32;
                            this.f35254M = c10819e.m20182k();
                            continue;
                        case 64:
                            this.f35261c |= 8;
                            this.f35252H = c10819e.m20182k();
                            continue;
                        case Configuration.ScreenAiEngineConfiguration.TABLESOLUTION_FIELD_NUMBER /* 72 */:
                            this.f35261c |= 64;
                            this.f35255Q = c10819e.m20182k();
                            continue;
                        case 82:
                            if ((this.f35261c & 256) == 256) {
                                C8334t0 c8334t2 = this.f35258Y;
                                c8334t2.getClass();
                                c8332s0M17455s = m17455s(c8334t2);
                            }
                            C8334t0 c8334t3 = (C8334t0) c10819e.m20178g(c8287a, c10823g);
                            this.f35258Y = c8334t3;
                            if (c8332s0M17455s != null) {
                                c8332s0M17455s.m17454k(c8334t3);
                                this.f35258Y = c8332s0M17455s.m17453g();
                            }
                            this.f35261c |= 256;
                            continue;
                        case 88:
                            this.f35261c |= 512;
                            this.f35259Z = c10819e.m20182k();
                            continue;
                        case 96:
                            this.f35261c |= 128;
                            this.f35257X = c10819e.m20182k();
                            continue;
                        case 106:
                            if ((this.f35261c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 1024) {
                                C8334t0 c8334t4 = this.f35256V1;
                                c8334t4.getClass();
                                c8332s0M17455s = m17455s(c8334t4);
                            }
                            C8334t0 c8334t5 = (C8334t0) c10819e.m20178g(c8287a, c10823g);
                            this.f35256V1 = c8334t5;
                            if (c8332s0M17455s != null) {
                                c8332s0M17455s.m17454k(c8334t5);
                                this.f35256V1 = c8332s0M17455s.m17453g();
                            }
                            this.f35261c |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
                            continue;
                        case 112:
                            this.f35261c |= SpenSettingSelectionInfo.FIND_TYPE_TABLE;
                            this.f35265h2 = c10819e.m20182k();
                            continue;
                        default:
                            if (!m20216o(c10819e, c1192cM2871p, c10823g, iM20185n)) {
                                break;
                            }
                            break;
                    }
                    z9 = true;
                } catch (Throwable th2) {
                    if (z11) {
                        this.f35262d = Collections.unmodifiableList(this.f35262d);
                    }
                    try {
                        c1192cM2871p.m2880l();
                    } catch (IOException unused) {
                    } finally {
                        this.f35260b = c10815c.m20154e();
                    }
                    m20215n();
                    throw th2;
                }
            } catch (C10843t e2) {
                e2.f43168a = this;
                throw e2;
            } catch (IOException e11) {
                C10843t c10843t = new C10843t(e11.getMessage());
                c10843t.f43168a = this;
                throw c10843t;
            }
        }
        if (z11) {
            this.f35262d = Collections.unmodifiableList(this.f35262d);
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f35260b = c10815c.m20154e();
        }
        m20215n();
    }
}
