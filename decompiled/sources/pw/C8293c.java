package pw;

import androidx.fragment.app.C0436e0;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;
import p511vw.InterfaceC10847x;

/* JADX INFO: renamed from: pw.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8293c extends AbstractC10831k implements InterfaceC10847x {

    /* JADX INFO: renamed from: H */
    public int f34940H;

    /* JADX INFO: renamed from: L */
    public int f34941L;

    /* JADX INFO: renamed from: M */
    public C8308h f34942M;

    /* JADX INFO: renamed from: Q */
    public List f34943Q;

    /* JADX INFO: renamed from: X */
    public int f34944X;

    /* JADX INFO: renamed from: Y */
    public int f34945Y;

    /* JADX INFO: renamed from: b */
    public int f34946b;

    /* JADX INFO: renamed from: c */
    public EnumC8296d f34947c;

    /* JADX INFO: renamed from: d */
    public long f34948d;

    /* JADX INFO: renamed from: e */
    public float f34949e;

    /* JADX INFO: renamed from: f */
    public double f34950f;

    /* JADX INFO: renamed from: s */
    public int f34951s;

    /* JADX INFO: renamed from: g */
    public static C8293c m17398g() {
        C8293c c8293c = new C8293c();
        c8293c.f34947c = EnumC8296d.BYTE;
        c8293c.f34942M = C8308h.f35029s;
        c8293c.f34943Q = Collections.EMPTY_LIST;
        return c8293c;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        C8299e c8299eM17399f = m17399f();
        if (c8299eM17399f.mo17391b()) {
            return c8299eM17399f;
        }
        throw new C0436e0();
    }

    public final Object clone() {
        C8293c c8293cM17398g = m17398g();
        c8293cM17398g.m17400i(m17399f());
        return c8293cM17398g;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        C8299e c8299e = null;
        try {
            try {
                C8299e.f34960i2.getClass();
                m17400i(new C8299e(c10819e, c10823g));
                return this;
            } catch (C10843t e2) {
                C8299e c8299e2 = (C8299e) e2.f43168a;
                try {
                    throw e2;
                } catch (Throwable th2) {
                    th = th2;
                    c8299e = c8299e2;
                    if (c8299e != null) {
                        m17400i(c8299e);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (c8299e != null) {
                m17400i(c8299e);
            }
            throw th;
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        m17400i((C8299e) abstractC10839p);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final C8299e m17399f() {
        C8299e c8299e = new C8299e(this);
        int i11 = this.f34946b;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c8299e.f34971c = this.f34947c;
        if ((i11 & 2) == 2) {
            i12 |= 2;
        }
        c8299e.f34972d = this.f34948d;
        if ((i11 & 4) == 4) {
            i12 |= 4;
        }
        c8299e.f34973e = this.f34949e;
        if ((i11 & 8) == 8) {
            i12 |= 8;
        }
        c8299e.f34974f = this.f34950f;
        if ((i11 & 16) == 16) {
            i12 |= 16;
        }
        c8299e.f34975s = this.f34951s;
        if ((i11 & 32) == 32) {
            i12 |= 32;
        }
        c8299e.f34961H = this.f34940H;
        if ((i11 & 64) == 64) {
            i12 |= 64;
        }
        c8299e.f34962L = this.f34941L;
        if ((i11 & 128) == 128) {
            i12 |= 128;
        }
        c8299e.f34963M = this.f34942M;
        if ((i11 & 256) == 256) {
            this.f34943Q = Collections.unmodifiableList(this.f34943Q);
            this.f34946b &= -257;
        }
        c8299e.f34964Q = this.f34943Q;
        if ((i11 & 512) == 512) {
            i12 |= 256;
        }
        c8299e.f34966X = this.f34944X;
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 1024) {
            i12 |= 512;
        }
        c8299e.f34967Y = this.f34945Y;
        c8299e.f34970b = i12;
        return c8299e;
    }

    /* JADX INFO: renamed from: i */
    public final void m17400i(C8299e c8299e) {
        C8308h c8308h;
        if (c8299e == C8299e.f34959h2) {
            return;
        }
        if ((c8299e.f34970b & 1) == 1) {
            EnumC8296d enumC8296d = c8299e.f34971c;
            enumC8296d.getClass();
            this.f34946b = 1 | this.f34946b;
            this.f34947c = enumC8296d;
        }
        int i11 = c8299e.f34970b;
        if ((i11 & 2) == 2) {
            long j11 = c8299e.f34972d;
            this.f34946b |= 2;
            this.f34948d = j11;
        }
        if ((i11 & 4) == 4) {
            float f11 = c8299e.f34973e;
            this.f34946b = 4 | this.f34946b;
            this.f34949e = f11;
        }
        if ((i11 & 8) == 8) {
            double d11 = c8299e.f34974f;
            this.f34946b |= 8;
            this.f34950f = d11;
        }
        if ((i11 & 16) == 16) {
            int i12 = c8299e.f34975s;
            this.f34946b = 16 | this.f34946b;
            this.f34951s = i12;
        }
        if ((i11 & 32) == 32) {
            int i13 = c8299e.f34961H;
            this.f34946b = 32 | this.f34946b;
            this.f34940H = i13;
        }
        if ((i11 & 64) == 64) {
            int i14 = c8299e.f34962L;
            this.f34946b = 64 | this.f34946b;
            this.f34941L = i14;
        }
        if ((i11 & 128) == 128) {
            C8308h c8308h2 = c8299e.f34963M;
            if ((this.f34946b & 128) != 128 || (c8308h = this.f34942M) == C8308h.f35029s) {
                this.f34942M = c8308h2;
            } else {
                C8305g c8305g = new C8305g(0);
                c8305g.f35015d = Collections.EMPTY_LIST;
                c8305g.m17414k(c8308h);
                c8305g.m17414k(c8308h2);
                this.f34942M = c8305g.m17412f();
            }
            this.f34946b |= 128;
        }
        if (!c8299e.f34964Q.isEmpty()) {
            if (this.f34943Q.isEmpty()) {
                this.f34943Q = c8299e.f34964Q;
                this.f34946b &= -257;
            } else {
                if ((this.f34946b & 256) != 256) {
                    this.f34943Q = new ArrayList(this.f34943Q);
                    this.f34946b |= 256;
                }
                this.f34943Q.addAll(c8299e.f34964Q);
            }
        }
        int i15 = c8299e.f34970b;
        if ((i15 & 256) == 256) {
            int i16 = c8299e.f34966X;
            this.f34946b |= 512;
            this.f34944X = i16;
        }
        if ((i15 & 512) == 512) {
            int i17 = c8299e.f34967Y;
            this.f34946b |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
            this.f34945Y = i17;
        }
        this.f43155a = this.f43155a.m20157f(c8299e.f34969a);
    }
}
