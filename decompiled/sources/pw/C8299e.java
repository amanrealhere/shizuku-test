package pw;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.ocr.MOCRLang;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p036bq.C1192c;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10817d;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10815c;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;

/* JADX INFO: renamed from: pw.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C8299e extends AbstractC10839p {

    /* JADX INFO: renamed from: h2 */
    public static final C8299e f34959h2;

    /* JADX INFO: renamed from: i2 */
    public static final C8287a f34960i2 = new C8287a(2);

    /* JADX INFO: renamed from: H */
    public int f34961H;

    /* JADX INFO: renamed from: L */
    public int f34962L;

    /* JADX INFO: renamed from: M */
    public C8308h f34963M;

    /* JADX INFO: renamed from: Q */
    public List f34964Q;

    /* JADX INFO: renamed from: V1 */
    public int f34965V1;

    /* JADX INFO: renamed from: X */
    public int f34966X;

    /* JADX INFO: renamed from: Y */
    public int f34967Y;

    /* JADX INFO: renamed from: Z */
    public byte f34968Z;

    /* JADX INFO: renamed from: a */
    public final AbstractC10817d f34969a;

    /* JADX INFO: renamed from: b */
    public int f34970b;

    /* JADX INFO: renamed from: c */
    public EnumC8296d f34971c;

    /* JADX INFO: renamed from: d */
    public long f34972d;

    /* JADX INFO: renamed from: e */
    public float f34973e;

    /* JADX INFO: renamed from: f */
    public double f34974f;

    /* JADX INFO: renamed from: s */
    public int f34975s;

    static {
        C8299e c8299e = new C8299e();
        f34959h2 = c8299e;
        c8299e.m17407i();
    }

    public C8299e() {
        this.f34968Z = (byte) -1;
        this.f34965V1 = -1;
        this.f34969a = AbstractC10817d.f43128a;
    }

    /* JADX INFO: renamed from: j */
    public static C8293c m17406j(C8299e c8299e) {
        C8293c c8293cM17398g = C8293c.m17398g();
        c8293cM17398g.m17400i(c8299e);
        return c8293cM17398g;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f34968Z;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if ((this.f34970b & 128) == 128 && !this.f34963M.mo17391b()) {
            this.f34968Z = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f34964Q.size(); i11++) {
            if (!((C8299e) this.f34964Q.get(i11)).mo17391b()) {
                this.f34968Z = (byte) 0;
                return false;
            }
        }
        this.f34968Z = (byte) 1;
        return true;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f34965V1;
        if (i11 != -1) {
            return i11;
        }
        int iM2863b = (this.f34970b & 1) == 1 ? C1192c.m2863b(1, this.f34971c.mo17401a()) : 0;
        if ((this.f34970b & 2) == 2) {
            long j11 = this.f34972d;
            iM2863b += C1192c.m2869i((j11 >> 63) ^ (j11 << 1)) + C1192c.m2870k(2);
        }
        if ((this.f34970b & 4) == 4) {
            iM2863b += C1192c.m2870k(3) + 4;
        }
        if ((this.f34970b & 8) == 8) {
            iM2863b += C1192c.m2870k(4) + 8;
        }
        if ((this.f34970b & 16) == 16) {
            iM2863b += C1192c.m2864c(5, this.f34975s);
        }
        if ((this.f34970b & 32) == 32) {
            iM2863b += C1192c.m2864c(6, this.f34961H);
        }
        if ((this.f34970b & 64) == 64) {
            iM2863b += C1192c.m2864c(7, this.f34962L);
        }
        if ((this.f34970b & 128) == 128) {
            iM2863b += C1192c.m2866e(8, this.f34963M);
        }
        for (int i12 = 0; i12 < this.f34964Q.size(); i12++) {
            iM2863b += C1192c.m2866e(9, (AbstractC10811a) this.f34964Q.get(i12));
        }
        if ((this.f34970b & 512) == 512) {
            iM2863b += C1192c.m2864c(10, this.f34967Y);
        }
        if ((this.f34970b & 256) == 256) {
            iM2863b += C1192c.m2864c(11, this.f34966X);
        }
        int size = this.f34969a.size() + iM2863b;
        this.f34965V1 = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return C8293c.m17398g();
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        return m17406j(this);
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        if ((this.f34970b & 1) == 1) {
            c1192c.m2886s(1, this.f34971c.mo17401a());
        }
        if ((this.f34970b & 2) == 2) {
            long j11 = this.f34972d;
            c1192c.m2876E(2, 0);
            c1192c.m2875D((j11 >> 63) ^ (j11 << 1));
        }
        if ((this.f34970b & 4) == 4) {
            float f11 = this.f34973e;
            c1192c.m2876E(3, 5);
            c1192c.m2872A(Float.floatToRawIntBits(f11));
        }
        if ((this.f34970b & 8) == 8) {
            double d11 = this.f34974f;
            c1192c.m2876E(4, 1);
            c1192c.m2873B(Double.doubleToRawLongBits(d11));
        }
        if ((this.f34970b & 16) == 16) {
            c1192c.m2887t(5, this.f34975s);
        }
        if ((this.f34970b & 32) == 32) {
            c1192c.m2887t(6, this.f34961H);
        }
        if ((this.f34970b & 64) == 64) {
            c1192c.m2887t(7, this.f34962L);
        }
        if ((this.f34970b & 128) == 128) {
            c1192c.m2889v(8, this.f34963M);
        }
        for (int i11 = 0; i11 < this.f34964Q.size(); i11++) {
            c1192c.m2889v(9, (AbstractC10811a) this.f34964Q.get(i11));
        }
        if ((this.f34970b & 512) == 512) {
            c1192c.m2887t(10, this.f34967Y);
        }
        if ((this.f34970b & 256) == 256) {
            c1192c.m2887t(11, this.f34966X);
        }
        c1192c.m2892y(this.f34969a);
    }

    /* JADX INFO: renamed from: i */
    public final void m17407i() {
        this.f34971c = EnumC8296d.BYTE;
        this.f34972d = 0L;
        this.f34973e = 0.0f;
        this.f34974f = 0.0d;
        this.f34975s = 0;
        this.f34961H = 0;
        this.f34962L = 0;
        this.f34963M = C8308h.f35029s;
        this.f34964Q = Collections.EMPTY_LIST;
        this.f34966X = 0;
        this.f34967Y = 0;
    }

    public C8299e(C8293c c8293c) {
        this.f34968Z = (byte) -1;
        this.f34965V1 = -1;
        this.f34969a = c8293c.f43155a;
    }

    public C8299e(C10819e c10819e, C10823g c10823g) {
        C8305g c8305g;
        this.f34968Z = (byte) -1;
        this.f34965V1 = -1;
        m17407i();
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        boolean z9 = false;
        char c11 = 0;
        while (!z9) {
            try {
                try {
                    try {
                        int iM20185n = c10819e.m20185n();
                        switch (iM20185n) {
                            case 0:
                                break;
                            case 8:
                                int iM20182k = c10819e.m20182k();
                                EnumC8296d enumC8296dM17405b = EnumC8296d.m17405b(iM20182k);
                                if (enumC8296dM17405b == null) {
                                    c1192cM2871p.m2874C(iM20185n);
                                    c1192cM2871p.m2874C(iM20182k);
                                } else {
                                    this.f34970b |= 1;
                                    this.f34971c = enumC8296dM17405b;
                                    continue;
                                }
                                break;
                            case 16:
                                this.f34970b |= 2;
                                long jM20183l = c10819e.m20183l();
                                this.f34972d = (-(jM20183l & 1)) ^ (jM20183l >>> 1);
                                continue;
                            case 29:
                                this.f34970b |= 4;
                                this.f34973e = Float.intBitsToFloat(c10819e.m20180i());
                                continue;
                            case 33:
                                this.f34970b |= 8;
                                this.f34974f = Double.longBitsToDouble(c10819e.m20181j());
                                continue;
                            case MOCRLang.KOREAN /* 40 */:
                                this.f34970b |= 16;
                                this.f34975s = c10819e.m20182k();
                                continue;
                            case 48:
                                this.f34970b |= 32;
                                this.f34961H = c10819e.m20182k();
                                continue;
                            case 56:
                                this.f34970b |= 64;
                                this.f34962L = c10819e.m20182k();
                                continue;
                            case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                                if ((this.f34970b & 128) == 128) {
                                    C8308h c8308h = this.f34963M;
                                    c8308h.getClass();
                                    c8305g = new C8305g(0);
                                    c8305g.f35015d = Collections.EMPTY_LIST;
                                    c8305g.m17414k(c8308h);
                                } else {
                                    c8305g = null;
                                }
                                C8308h c8308h2 = (C8308h) c10819e.m20178g(C8308h.f35028H, c10823g);
                                this.f34963M = c8308h2;
                                if (c8305g != null) {
                                    c8305g.m17414k(c8308h2);
                                    this.f34963M = c8305g.m17412f();
                                }
                                this.f34970b |= 128;
                                continue;
                            case 74:
                                if ((c11 & 256) != 256) {
                                    this.f34964Q = new ArrayList();
                                    c11 = 256;
                                }
                                this.f34964Q.add(c10819e.m20178g(f34960i2, c10823g));
                                continue;
                            case 80:
                                this.f34970b |= 512;
                                this.f34967Y = c10819e.m20182k();
                                continue;
                            case 88:
                                this.f34970b |= 256;
                                this.f34966X = c10819e.m20182k();
                                continue;
                            default:
                                if (!c10819e.m20188q(iM20185n, c1192cM2871p)) {
                                    break;
                                }
                                break;
                        }
                        z9 = true;
                    } catch (IOException e2) {
                        C10843t c10843t = new C10843t(e2.getMessage());
                        c10843t.f43168a = this;
                        throw c10843t;
                    }
                } catch (C10843t e11) {
                    e11.f43168a = this;
                    throw e11;
                }
            } catch (Throwable th2) {
                if ((c11 & 256) == 256) {
                    this.f34964Q = Collections.unmodifiableList(this.f34964Q);
                }
                try {
                    c1192cM2871p.m2880l();
                } catch (IOException unused) {
                } finally {
                    this.f34969a = c10815c.m20154e();
                }
                throw th2;
            }
        }
        if ((c11 & 256) == 256) {
            this.f34964Q = Collections.unmodifiableList(this.f34964Q);
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f34969a = c10815c.m20154e();
        }
    }
}
