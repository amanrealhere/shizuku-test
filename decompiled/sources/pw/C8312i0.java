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

/* JADX INFO: renamed from: pw.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8312i0 extends AbstractC10833l {

    /* JADX INFO: renamed from: H */
    public C8334t0 f35070H;

    /* JADX INFO: renamed from: L */
    public int f35071L;

    /* JADX INFO: renamed from: M */
    public List f35072M;

    /* JADX INFO: renamed from: Q */
    public C8334t0 f35073Q;

    /* JADX INFO: renamed from: V1 */
    public List f35074V1;

    /* JADX INFO: renamed from: X */
    public int f35075X;

    /* JADX INFO: renamed from: Y */
    public List f35076Y;

    /* JADX INFO: renamed from: Z */
    public List f35077Z;

    /* JADX INFO: renamed from: d */
    public int f35078d;

    /* JADX INFO: renamed from: e */
    public int f35079e;

    /* JADX INFO: renamed from: f */
    public int f35080f;

    /* JADX INFO: renamed from: h2 */
    public C8292b1 f35081h2;

    /* JADX INFO: renamed from: i2 */
    public int f35082i2;

    /* JADX INFO: renamed from: j2 */
    public int f35083j2;

    /* JADX INFO: renamed from: k2 */
    public List f35084k2;

    /* JADX INFO: renamed from: l2 */
    public List f35085l2;

    /* JADX INFO: renamed from: m2 */
    public List f35086m2;

    /* JADX INFO: renamed from: n2 */
    public List f35087n2;

    /* JADX INFO: renamed from: o2 */
    public List f35088o2;

    /* JADX INFO: renamed from: p2 */
    public List f35089p2;

    /* JADX INFO: renamed from: q2 */
    public List f35090q2;

    /* JADX INFO: renamed from: r2 */
    public List f35091r2;

    /* JADX INFO: renamed from: s */
    public int f35092s;

    /* JADX INFO: renamed from: i */
    public static C8312i0 m17423i() {
        C8312i0 c8312i0 = new C8312i0();
        c8312i0.f35079e = 518;
        c8312i0.f35080f = 2054;
        C8334t0 c8334t0 = C8334t0.f35250l2;
        c8312i0.f35070H = c8334t0;
        List list = Collections.EMPTY_LIST;
        c8312i0.f35072M = list;
        c8312i0.f35073Q = c8334t0;
        c8312i0.f35076Y = list;
        c8312i0.f35077Z = list;
        c8312i0.f35074V1 = list;
        c8312i0.f35081h2 = C8292b1.f34927Z;
        c8312i0.f35084k2 = list;
        c8312i0.f35085l2 = list;
        c8312i0.f35086m2 = list;
        c8312i0.f35087n2 = list;
        c8312i0.f35088o2 = list;
        c8312i0.f35089p2 = list;
        c8312i0.f35090q2 = list;
        c8312i0.f35091r2 = list;
        return c8312i0;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        C8314j0 c8314j0M17424g = m17424g();
        if (c8314j0M17424g.mo17391b()) {
            return c8314j0M17424g;
        }
        throw new C0436e0();
    }

    public final Object clone() {
        C8312i0 c8312i0M17423i = m17423i();
        c8312i0M17423i.m17425k(m17424g());
        return c8312i0M17423i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        C8314j0 c8314j0 = null;
        try {
            try {
                C8314j0.f35094v2.getClass();
                m17425k(new C8314j0(c10819e, c10823g));
                return this;
            } catch (C10843t e2) {
                C8314j0 c8314j1 = (C8314j0) e2.f43168a;
                try {
                    throw e2;
                } catch (Throwable th2) {
                    th = th2;
                    c8314j0 = c8314j1;
                    if (c8314j0 != null) {
                        m17425k(c8314j0);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (c8314j0 != null) {
                m17425k(c8314j0);
            }
            throw th;
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        m17425k((C8314j0) abstractC10839p);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final C8314j0 m17424g() {
        C8314j0 c8314j0 = new C8314j0(this);
        int i11 = this.f35078d;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c8314j0.f35105d = this.f35079e;
        if ((i11 & 2) == 2) {
            i12 |= 2;
        }
        c8314j0.f35106e = this.f35080f;
        if ((i11 & 4) == 4) {
            i12 |= 4;
        }
        c8314j0.f35107f = this.f35092s;
        if ((i11 & 8) == 8) {
            i12 |= 8;
        }
        c8314j0.f35119s = this.f35070H;
        if ((i11 & 16) == 16) {
            i12 |= 16;
        }
        c8314j0.f35095H = this.f35071L;
        if ((i11 & 32) == 32) {
            this.f35072M = Collections.unmodifiableList(this.f35072M);
            this.f35078d &= -33;
        }
        c8314j0.f35096L = this.f35072M;
        if ((i11 & 64) == 64) {
            i12 |= 32;
        }
        c8314j0.f35097M = this.f35073Q;
        if ((i11 & 128) == 128) {
            i12 |= 64;
        }
        c8314j0.f35098Q = this.f35075X;
        if ((this.f35078d & 256) == 256) {
            this.f35076Y = Collections.unmodifiableList(this.f35076Y);
            this.f35078d &= -257;
        }
        c8314j0.f35100X = this.f35076Y;
        if ((this.f35078d & 512) == 512) {
            this.f35077Z = Collections.unmodifiableList(this.f35077Z);
            this.f35078d &= -513;
        }
        c8314j0.f35101Y = this.f35077Z;
        if ((this.f35078d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 1024) {
            this.f35074V1 = Collections.unmodifiableList(this.f35074V1);
            this.f35078d &= -1025;
        }
        c8314j0.f35099V1 = this.f35074V1;
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) == 2048) {
            i12 |= 128;
        }
        c8314j0.f35108h2 = this.f35081h2;
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_WEB) == 4096) {
            i12 |= 256;
        }
        c8314j0.f35109i2 = this.f35082i2;
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) == 8192) {
            i12 |= 512;
        }
        c8314j0.f35110j2 = this.f35083j2;
        if ((this.f35078d & 16384) == 16384) {
            this.f35084k2 = Collections.unmodifiableList(this.f35084k2);
            this.f35078d &= -16385;
        }
        c8314j0.f35111k2 = this.f35084k2;
        if ((this.f35078d & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) == 32768) {
            this.f35085l2 = Collections.unmodifiableList(this.f35085l2);
            this.f35078d &= -32769;
        }
        c8314j0.f35112l2 = this.f35085l2;
        if ((this.f35078d & SpenSettingSelectionInfo.FIND_TYPE_LINK) == 65536) {
            this.f35086m2 = Collections.unmodifiableList(this.f35086m2);
            this.f35078d &= -65537;
        }
        c8314j0.f35113m2 = this.f35086m2;
        if ((this.f35078d & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) == 131072) {
            this.f35087n2 = Collections.unmodifiableList(this.f35087n2);
            this.f35078d &= -131073;
        }
        c8314j0.f35114n2 = this.f35087n2;
        if ((this.f35078d & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) == 262144) {
            this.f35088o2 = Collections.unmodifiableList(this.f35088o2);
            this.f35078d &= -262145;
        }
        c8314j0.f35115o2 = this.f35088o2;
        if ((this.f35078d & SpenSettingSelectionInfo.FIND_TYPE_PLOT) == 524288) {
            this.f35089p2 = Collections.unmodifiableList(this.f35089p2);
            this.f35078d &= -524289;
        }
        c8314j0.f35116p2 = this.f35089p2;
        if ((this.f35078d & SpenSettingSelectionInfo.FIND_TYPE_MATH) == 1048576) {
            this.f35090q2 = Collections.unmodifiableList(this.f35090q2);
            this.f35078d &= -1048577;
        }
        c8314j0.f35117q2 = this.f35090q2;
        if ((this.f35078d & 2097152) == 2097152) {
            this.f35091r2 = Collections.unmodifiableList(this.f35091r2);
            this.f35078d &= -2097153;
        }
        c8314j0.f35118r2 = this.f35091r2;
        c8314j0.f35104c = i12;
        return c8314j0;
    }

    /* JADX INFO: renamed from: k */
    public final void m17425k(C8314j0 c8314j0) {
        C8292b1 c8292b1;
        C8334t0 c8334t0;
        C8334t0 c8334t1;
        if (c8314j0 == C8314j0.f35093u2) {
            return;
        }
        int i11 = c8314j0.f35104c;
        if ((i11 & 1) == 1) {
            int i12 = c8314j0.f35105d;
            this.f35078d = 1 | this.f35078d;
            this.f35079e = i12;
        }
        if ((i11 & 2) == 2) {
            int i13 = c8314j0.f35106e;
            this.f35078d = 2 | this.f35078d;
            this.f35080f = i13;
        }
        if ((i11 & 4) == 4) {
            int i14 = c8314j0.f35107f;
            this.f35078d = 4 | this.f35078d;
            this.f35092s = i14;
        }
        if ((i11 & 8) == 8) {
            C8334t0 c8334t2 = c8314j0.f35119s;
            if ((this.f35078d & 8) != 8 || (c8334t1 = this.f35070H) == C8334t0.f35250l2) {
                this.f35070H = c8334t2;
            } else {
                C8332s0 c8332s0M17455s = C8334t0.m17455s(c8334t1);
                c8332s0M17455s.m17454k(c8334t2);
                this.f35070H = c8332s0M17455s.m17453g();
            }
            this.f35078d |= 8;
        }
        if ((c8314j0.f35104c & 16) == 16) {
            int i15 = c8314j0.f35095H;
            this.f35078d = 16 | this.f35078d;
            this.f35071L = i15;
        }
        if (!c8314j0.f35096L.isEmpty()) {
            if (this.f35072M.isEmpty()) {
                this.f35072M = c8314j0.f35096L;
                this.f35078d &= -33;
            } else {
                if ((this.f35078d & 32) != 32) {
                    this.f35072M = new ArrayList(this.f35072M);
                    this.f35078d |= 32;
                }
                this.f35072M.addAll(c8314j0.f35096L);
            }
        }
        if ((c8314j0.f35104c & 32) == 32) {
            C8334t0 c8334t3 = c8314j0.f35097M;
            if ((this.f35078d & 64) != 64 || (c8334t0 = this.f35073Q) == C8334t0.f35250l2) {
                this.f35073Q = c8334t3;
            } else {
                C8332s0 c8332s0M17455s2 = C8334t0.m17455s(c8334t0);
                c8332s0M17455s2.m17454k(c8334t3);
                this.f35073Q = c8332s0M17455s2.m17453g();
            }
            this.f35078d |= 64;
        }
        if ((c8314j0.f35104c & 64) == 64) {
            int i16 = c8314j0.f35098Q;
            this.f35078d |= 128;
            this.f35075X = i16;
        }
        if (!c8314j0.f35100X.isEmpty()) {
            if (this.f35076Y.isEmpty()) {
                this.f35076Y = c8314j0.f35100X;
                this.f35078d &= -257;
            } else {
                if ((this.f35078d & 256) != 256) {
                    this.f35076Y = new ArrayList(this.f35076Y);
                    this.f35078d |= 256;
                }
                this.f35076Y.addAll(c8314j0.f35100X);
            }
        }
        if (!c8314j0.f35101Y.isEmpty()) {
            if (this.f35077Z.isEmpty()) {
                this.f35077Z = c8314j0.f35101Y;
                this.f35078d &= -513;
            } else {
                if ((this.f35078d & 512) != 512) {
                    this.f35077Z = new ArrayList(this.f35077Z);
                    this.f35078d |= 512;
                }
                this.f35077Z.addAll(c8314j0.f35101Y);
            }
        }
        if (!c8314j0.f35099V1.isEmpty()) {
            if (this.f35074V1.isEmpty()) {
                this.f35074V1 = c8314j0.f35099V1;
                this.f35078d &= -1025;
            } else {
                if ((this.f35078d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 1024) {
                    this.f35074V1 = new ArrayList(this.f35074V1);
                    this.f35078d |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
                }
                this.f35074V1.addAll(c8314j0.f35099V1);
            }
        }
        if ((c8314j0.f35104c & 128) == 128) {
            C8292b1 c8292b2 = c8314j0.f35108h2;
            if ((this.f35078d & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 2048 || (c8292b1 = this.f35081h2) == C8292b1.f34927Z) {
                this.f35081h2 = c8292b2;
            } else {
                C8289a1 c8289a1M17383i = C8289a1.m17383i();
                c8289a1M17383i.m17385k(c8292b1);
                c8289a1M17383i.m17385k(c8292b2);
                this.f35081h2 = c8289a1M17383i.m17384g();
            }
            this.f35078d |= SpenSettingSelectionInfo.FIND_TYPE_TABLE;
        }
        int i17 = c8314j0.f35104c;
        if ((i17 & 256) == 256) {
            int i18 = c8314j0.f35109i2;
            this.f35078d |= SpenSettingSelectionInfo.FIND_TYPE_WEB;
            this.f35082i2 = i18;
        }
        if ((i17 & 512) == 512) {
            int i19 = c8314j0.f35110j2;
            this.f35078d |= SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
            this.f35083j2 = i19;
        }
        if (!c8314j0.f35111k2.isEmpty()) {
            if (this.f35084k2.isEmpty()) {
                this.f35084k2 = c8314j0.f35111k2;
                this.f35078d &= -16385;
            } else {
                if ((this.f35078d & 16384) != 16384) {
                    this.f35084k2 = new ArrayList(this.f35084k2);
                    this.f35078d |= 16384;
                }
                this.f35084k2.addAll(c8314j0.f35111k2);
            }
        }
        if (!c8314j0.f35112l2.isEmpty()) {
            if (this.f35085l2.isEmpty()) {
                this.f35085l2 = c8314j0.f35112l2;
                this.f35078d &= -32769;
            } else {
                if ((this.f35078d & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 32768) {
                    this.f35085l2 = new ArrayList(this.f35085l2);
                    this.f35078d |= SpenSettingSelectionInfo.FIND_TYPE_VIDEO;
                }
                this.f35085l2.addAll(c8314j0.f35112l2);
            }
        }
        if (!c8314j0.f35113m2.isEmpty()) {
            if (this.f35086m2.isEmpty()) {
                this.f35086m2 = c8314j0.f35113m2;
                this.f35078d &= -65537;
            } else {
                if ((this.f35078d & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 65536) {
                    this.f35086m2 = new ArrayList(this.f35086m2);
                    this.f35078d |= SpenSettingSelectionInfo.FIND_TYPE_LINK;
                }
                this.f35086m2.addAll(c8314j0.f35113m2);
            }
        }
        if (!c8314j0.f35114n2.isEmpty()) {
            if (this.f35087n2.isEmpty()) {
                this.f35087n2 = c8314j0.f35114n2;
                this.f35078d &= -131073;
            } else {
                if ((this.f35078d & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 131072) {
                    this.f35087n2 = new ArrayList(this.f35087n2);
                    this.f35078d |= SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH;
                }
                this.f35087n2.addAll(c8314j0.f35114n2);
            }
        }
        if (!c8314j0.f35115o2.isEmpty()) {
            if (this.f35088o2.isEmpty()) {
                this.f35088o2 = c8314j0.f35115o2;
                this.f35078d &= -262145;
            } else {
                if ((this.f35078d & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 262144) {
                    this.f35088o2 = new ArrayList(this.f35088o2);
                    this.f35078d |= SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN;
                }
                this.f35088o2.addAll(c8314j0.f35115o2);
            }
        }
        if (!c8314j0.f35116p2.isEmpty()) {
            if (this.f35089p2.isEmpty()) {
                this.f35089p2 = c8314j0.f35116p2;
                this.f35078d &= -524289;
            } else {
                if ((this.f35078d & SpenSettingSelectionInfo.FIND_TYPE_PLOT) != 524288) {
                    this.f35089p2 = new ArrayList(this.f35089p2);
                    this.f35078d |= SpenSettingSelectionInfo.FIND_TYPE_PLOT;
                }
                this.f35089p2.addAll(c8314j0.f35116p2);
            }
        }
        if (!c8314j0.f35117q2.isEmpty()) {
            if (this.f35090q2.isEmpty()) {
                this.f35090q2 = c8314j0.f35117q2;
                this.f35078d &= -1048577;
            } else {
                if ((this.f35078d & SpenSettingSelectionInfo.FIND_TYPE_MATH) != 1048576) {
                    this.f35090q2 = new ArrayList(this.f35090q2);
                    this.f35078d |= SpenSettingSelectionInfo.FIND_TYPE_MATH;
                }
                this.f35090q2.addAll(c8314j0.f35117q2);
            }
        }
        if (!c8314j0.f35118r2.isEmpty()) {
            if (this.f35091r2.isEmpty()) {
                this.f35091r2 = c8314j0.f35118r2;
                this.f35078d &= -2097153;
            } else {
                if ((this.f35078d & 2097152) != 2097152) {
                    this.f35091r2 = new ArrayList(this.f35091r2);
                    this.f35078d |= 2097152;
                }
                this.f35091r2.addAll(c8314j0.f35118r2);
            }
        }
        m20208f(c8314j0);
        this.f43155a = this.f43155a.m20157f(c8314j0.f35103b);
    }
}
