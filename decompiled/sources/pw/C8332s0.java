package pw;

import androidx.fragment.app.C0436e0;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10833l;
import p511vw.AbstractC10839p;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;

/* JADX INFO: renamed from: pw.s0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8332s0 extends AbstractC10833l {

    /* JADX INFO: renamed from: H */
    public C8334t0 f35235H;

    /* JADX INFO: renamed from: L */
    public int f35236L;

    /* JADX INFO: renamed from: M */
    public int f35237M;

    /* JADX INFO: renamed from: Q */
    public int f35238Q;

    /* JADX INFO: renamed from: V1 */
    public int f35239V1;

    /* JADX INFO: renamed from: X */
    public int f35240X;

    /* JADX INFO: renamed from: Y */
    public int f35241Y;

    /* JADX INFO: renamed from: Z */
    public C8334t0 f35242Z;

    /* JADX INFO: renamed from: d */
    public int f35243d;

    /* JADX INFO: renamed from: e */
    public List f35244e;

    /* JADX INFO: renamed from: f */
    public boolean f35245f;

    /* JADX INFO: renamed from: h2 */
    public C8334t0 f35246h2;

    /* JADX INFO: renamed from: i2 */
    public int f35247i2;

    /* JADX INFO: renamed from: j2 */
    public int f35248j2;

    /* JADX INFO: renamed from: s */
    public int f35249s;

    /* JADX INFO: renamed from: i */
    public static C8332s0 m17452i() {
        C8332s0 c8332s0 = new C8332s0();
        c8332s0.f35244e = Collections.EMPTY_LIST;
        C8334t0 c8334t0 = C8334t0.f35250l2;
        c8332s0.f35235H = c8334t0;
        c8332s0.f35242Z = c8334t0;
        c8332s0.f35246h2 = c8334t0;
        return c8332s0;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        C8334t0 c8334t0M17453g = m17453g();
        if (c8334t0M17453g.mo17391b()) {
            return c8334t0M17453g;
        }
        throw new C0436e0();
    }

    public final Object clone() {
        C8332s0 c8332s0M17452i = m17452i();
        c8332s0M17452i.m17454k(m17453g());
        return c8332s0M17452i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        C8334t0 c8334t0 = null;
        try {
            try {
                C8334t0.f35251m2.getClass();
                m17454k(new C8334t0(c10819e, c10823g));
                return this;
            } catch (C10843t e2) {
                C8334t0 c8334t1 = (C8334t0) e2.f43168a;
                try {
                    throw e2;
                } catch (Throwable th2) {
                    th = th2;
                    c8334t0 = c8334t1;
                    if (c8334t0 != null) {
                        m17454k(c8334t0);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (c8334t0 != null) {
                m17454k(c8334t0);
            }
            throw th;
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        m17454k((C8334t0) abstractC10839p);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final C8334t0 m17453g() {
        C8334t0 c8334t0 = new C8334t0(this);
        int i11 = this.f35243d;
        if ((i11 & 1) == 1) {
            this.f35244e = Collections.unmodifiableList(this.f35244e);
            this.f35243d &= -2;
        }
        c8334t0.f35262d = this.f35244e;
        int i12 = (i11 & 2) != 2 ? 0 : 1;
        c8334t0.f35263e = this.f35245f;
        if ((i11 & 4) == 4) {
            i12 |= 2;
        }
        c8334t0.f35264f = this.f35249s;
        if ((i11 & 8) == 8) {
            i12 |= 4;
        }
        c8334t0.f35269s = this.f35235H;
        if ((i11 & 16) == 16) {
            i12 |= 8;
        }
        c8334t0.f35252H = this.f35236L;
        if ((i11 & 32) == 32) {
            i12 |= 16;
        }
        c8334t0.f35253L = this.f35237M;
        if ((i11 & 64) == 64) {
            i12 |= 32;
        }
        c8334t0.f35254M = this.f35238Q;
        if ((i11 & 128) == 128) {
            i12 |= 64;
        }
        c8334t0.f35255Q = this.f35240X;
        if ((i11 & 256) == 256) {
            i12 |= 128;
        }
        c8334t0.f35257X = this.f35241Y;
        if ((i11 & 512) == 512) {
            i12 |= 256;
        }
        c8334t0.f35258Y = this.f35242Z;
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 1024) {
            i12 |= 512;
        }
        c8334t0.f35259Z = this.f35239V1;
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) == 2048) {
            i12 |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        }
        c8334t0.f35256V1 = this.f35246h2;
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_WEB) == 4096) {
            i12 |= SpenSettingSelectionInfo.FIND_TYPE_TABLE;
        }
        c8334t0.f35265h2 = this.f35247i2;
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) == 8192) {
            i12 |= SpenSettingSelectionInfo.FIND_TYPE_WEB;
        }
        c8334t0.f35266i2 = this.f35248j2;
        c8334t0.f35261c = i12;
        return c8334t0;
    }

    /* JADX INFO: renamed from: k */
    public final C8332s0 m17454k(C8334t0 c8334t0) {
        C8334t0 c8334t1;
        C8334t0 c8334t2;
        C8334t0 c8334t3;
        C8334t0 c8334t4 = C8334t0.f35250l2;
        if (c8334t0 == c8334t4) {
            return this;
        }
        if (!c8334t0.f35262d.isEmpty()) {
            if (this.f35244e.isEmpty()) {
                this.f35244e = c8334t0.f35262d;
                this.f35243d &= -2;
            } else {
                if ((this.f35243d & 1) != 1) {
                    this.f35244e = new ArrayList(this.f35244e);
                    this.f35243d |= 1;
                }
                this.f35244e.addAll(c8334t0.f35262d);
            }
        }
        int i11 = c8334t0.f35261c;
        if ((i11 & 1) == 1) {
            boolean z9 = c8334t0.f35263e;
            this.f35243d |= 2;
            this.f35245f = z9;
        }
        if ((i11 & 2) == 2) {
            int i12 = c8334t0.f35264f;
            this.f35243d |= 4;
            this.f35249s = i12;
        }
        if ((i11 & 4) == 4) {
            C8334t0 c8334t5 = c8334t0.f35269s;
            if ((this.f35243d & 8) != 8 || (c8334t3 = this.f35235H) == c8334t4) {
                this.f35235H = c8334t5;
            } else {
                C8332s0 c8332s0M17455s = C8334t0.m17455s(c8334t3);
                c8332s0M17455s.m17454k(c8334t5);
                this.f35235H = c8332s0M17455s.m17453g();
            }
            this.f35243d |= 8;
        }
        if ((c8334t0.f35261c & 8) == 8) {
            int i13 = c8334t0.f35252H;
            this.f35243d |= 16;
            this.f35236L = i13;
        }
        if (c8334t0.m17456q()) {
            int i14 = c8334t0.f35253L;
            this.f35243d |= 32;
            this.f35237M = i14;
        }
        int i15 = c8334t0.f35261c;
        if ((i15 & 32) == 32) {
            int i16 = c8334t0.f35254M;
            this.f35243d |= 64;
            this.f35238Q = i16;
        }
        if ((i15 & 64) == 64) {
            int i17 = c8334t0.f35255Q;
            this.f35243d |= 128;
            this.f35240X = i17;
        }
        if ((i15 & 128) == 128) {
            int i18 = c8334t0.f35257X;
            this.f35243d |= 256;
            this.f35241Y = i18;
        }
        if ((i15 & 256) == 256) {
            C8334t0 c8334t6 = c8334t0.f35258Y;
            if ((this.f35243d & 512) != 512 || (c8334t2 = this.f35242Z) == c8334t4) {
                this.f35242Z = c8334t6;
            } else {
                C8332s0 c8332s0M17455s2 = C8334t0.m17455s(c8334t2);
                c8332s0M17455s2.m17454k(c8334t6);
                this.f35242Z = c8332s0M17455s2.m17453g();
            }
            this.f35243d |= 512;
        }
        int i19 = c8334t0.f35261c;
        if ((i19 & 512) == 512) {
            int i21 = c8334t0.f35259Z;
            this.f35243d |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
            this.f35239V1 = i21;
        }
        if ((i19 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 1024) {
            C8334t0 c8334t7 = c8334t0.f35256V1;
            if ((this.f35243d & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 2048 || (c8334t1 = this.f35246h2) == c8334t4) {
                this.f35246h2 = c8334t7;
            } else {
                C8332s0 c8332s0M17455s3 = C8334t0.m17455s(c8334t1);
                c8332s0M17455s3.m17454k(c8334t7);
                this.f35246h2 = c8332s0M17455s3.m17453g();
            }
            this.f35243d |= SpenSettingSelectionInfo.FIND_TYPE_TABLE;
        }
        int i22 = c8334t0.f35261c;
        if ((i22 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) == 2048) {
            int i23 = c8334t0.f35265h2;
            this.f35243d |= SpenSettingSelectionInfo.FIND_TYPE_WEB;
            this.f35247i2 = i23;
        }
        if ((i22 & SpenSettingSelectionInfo.FIND_TYPE_WEB) == 4096) {
            int i24 = c8334t0.f35266i2;
            this.f35243d |= SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
            this.f35248j2 = i24;
        }
        m20208f(c8334t0);
        this.f43155a = this.f43155a.m20157f(c8334t0.f35260b);
        return this;
    }
}
