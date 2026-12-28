package pw;

import androidx.fragment.app.C0436e0;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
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

/* JADX INFO: renamed from: pw.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C8311i extends AbstractC10833l {

    /* JADX INFO: renamed from: H */
    public List f35046H;

    /* JADX INFO: renamed from: L */
    public List f35047L;

    /* JADX INFO: renamed from: M */
    public List f35048M;

    /* JADX INFO: renamed from: Q */
    public List f35049Q;

    /* JADX INFO: renamed from: V1 */
    public List f35050V1;

    /* JADX INFO: renamed from: X */
    public List f35051X;

    /* JADX INFO: renamed from: Y */
    public List f35052Y;

    /* JADX INFO: renamed from: Z */
    public List f35053Z;

    /* JADX INFO: renamed from: d */
    public int f35054d;

    /* JADX INFO: renamed from: e */
    public int f35055e;

    /* JADX INFO: renamed from: f */
    public int f35056f;

    /* JADX INFO: renamed from: h2 */
    public List f35057h2;

    /* JADX INFO: renamed from: i2 */
    public List f35058i2;

    /* JADX INFO: renamed from: j2 */
    public List f35059j2;

    /* JADX INFO: renamed from: k2 */
    public List f35060k2;

    /* JADX INFO: renamed from: l2 */
    public int f35061l2;

    /* JADX INFO: renamed from: m2 */
    public C8334t0 f35062m2;

    /* JADX INFO: renamed from: n2 */
    public int f35063n2;

    /* JADX INFO: renamed from: o2 */
    public List f35064o2;

    /* JADX INFO: renamed from: p2 */
    public C8346z0 f35065p2;

    /* JADX INFO: renamed from: q2 */
    public List f35066q2;

    /* JADX INFO: renamed from: r2 */
    public C8307g1 f35067r2;

    /* JADX INFO: renamed from: s */
    public int f35068s;

    /* JADX INFO: renamed from: s2 */
    public List f35069s2;

    /* JADX INFO: renamed from: i */
    public static C8311i m17420i() {
        C8311i c8311i = new C8311i();
        c8311i.f35055e = 6;
        List list = Collections.EMPTY_LIST;
        c8311i.f35046H = list;
        c8311i.f35047L = list;
        c8311i.f35048M = list;
        c8311i.f35049Q = list;
        c8311i.f35051X = list;
        c8311i.f35052Y = list;
        c8311i.f35053Z = list;
        c8311i.f35050V1 = list;
        c8311i.f35057h2 = list;
        c8311i.f35058i2 = list;
        c8311i.f35059j2 = list;
        c8311i.f35060k2 = list;
        c8311i.f35062m2 = C8334t0.f35250l2;
        c8311i.f35064o2 = list;
        c8311i.f35065p2 = C8346z0.f35362s;
        c8311i.f35066q2 = list;
        c8311i.f35067r2 = C8307g1.f35022e;
        c8311i.f35069s2 = list;
        return c8311i;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        C8315k c8315kM17421g = m17421g();
        if (c8315kM17421g.mo17391b()) {
            return c8315kM17421g;
        }
        throw new C0436e0();
    }

    public final Object clone() {
        C8311i c8311iM17420i = m17420i();
        c8311iM17420i.m17422k(m17421g());
        return c8311iM17420i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        C8315k c8315k = null;
        try {
            try {
                C8315k.f35123z2.getClass();
                m17422k(new C8315k(c10819e, c10823g));
                return this;
            } catch (C10843t e2) {
                C8315k c8315k2 = (C8315k) e2.f43168a;
                try {
                    throw e2;
                } catch (Throwable th2) {
                    th = th2;
                    c8315k = c8315k2;
                    if (c8315k != null) {
                        m17422k(c8315k);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (c8315k != null) {
                m17422k(c8315k);
            }
            throw th;
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        m17422k((C8315k) abstractC10839p);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final C8315k m17421g() {
        C8315k c8315k = new C8315k(this);
        int i11 = this.f35054d;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c8315k.f35134d = this.f35055e;
        if ((i11 & 2) == 2) {
            i12 |= 2;
        }
        c8315k.f35135e = this.f35056f;
        if ((i11 & 4) == 4) {
            i12 |= 4;
        }
        c8315k.f35136f = this.f35068s;
        if ((i11 & 8) == 8) {
            this.f35046H = Collections.unmodifiableList(this.f35046H);
            this.f35054d &= -9;
        }
        c8315k.f35148s = this.f35046H;
        if ((this.f35054d & 16) == 16) {
            this.f35047L = Collections.unmodifiableList(this.f35047L);
            this.f35054d &= -17;
        }
        c8315k.f35124H = this.f35047L;
        if ((this.f35054d & 32) == 32) {
            this.f35048M = Collections.unmodifiableList(this.f35048M);
            this.f35054d &= -33;
        }
        c8315k.f35125L = this.f35048M;
        if ((this.f35054d & 64) == 64) {
            this.f35049Q = Collections.unmodifiableList(this.f35049Q);
            this.f35054d &= -65;
        }
        c8315k.f35127Q = this.f35049Q;
        if ((this.f35054d & 128) == 128) {
            this.f35051X = Collections.unmodifiableList(this.f35051X);
            this.f35054d &= -129;
        }
        c8315k.f35130Y = this.f35051X;
        if ((this.f35054d & 256) == 256) {
            this.f35052Y = Collections.unmodifiableList(this.f35052Y);
            this.f35054d &= -257;
        }
        c8315k.f35131Z = this.f35052Y;
        if ((this.f35054d & 512) == 512) {
            this.f35053Z = Collections.unmodifiableList(this.f35053Z);
            this.f35054d &= -513;
        }
        c8315k.f35137h2 = this.f35053Z;
        if ((this.f35054d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 1024) {
            this.f35050V1 = Collections.unmodifiableList(this.f35050V1);
            this.f35054d &= -1025;
        }
        c8315k.f35138i2 = this.f35050V1;
        if ((this.f35054d & SpenSettingSelectionInfo.FIND_TYPE_TABLE) == 2048) {
            this.f35057h2 = Collections.unmodifiableList(this.f35057h2);
            this.f35054d &= -2049;
        }
        c8315k.f35139j2 = this.f35057h2;
        if ((this.f35054d & SpenSettingSelectionInfo.FIND_TYPE_WEB) == 4096) {
            this.f35058i2 = Collections.unmodifiableList(this.f35058i2);
            this.f35054d &= -4097;
        }
        c8315k.f35140k2 = this.f35058i2;
        if ((this.f35054d & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) == 8192) {
            this.f35059j2 = Collections.unmodifiableList(this.f35059j2);
            this.f35054d &= -8193;
        }
        c8315k.f35141l2 = this.f35059j2;
        if ((this.f35054d & 16384) == 16384) {
            this.f35060k2 = Collections.unmodifiableList(this.f35060k2);
            this.f35054d &= -16385;
        }
        c8315k.f35142m2 = this.f35060k2;
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) == 32768) {
            i12 |= 8;
        }
        c8315k.f35144o2 = this.f35061l2;
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_LINK) == 65536) {
            i12 |= 16;
        }
        c8315k.f35145p2 = this.f35062m2;
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) == 131072) {
            i12 |= 32;
        }
        c8315k.f35146q2 = this.f35063n2;
        if ((this.f35054d & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) == 262144) {
            this.f35064o2 = Collections.unmodifiableList(this.f35064o2);
            this.f35054d &= -262145;
        }
        c8315k.f35147r2 = this.f35064o2;
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_PLOT) == 524288) {
            i12 |= 64;
        }
        c8315k.f35149s2 = this.f35065p2;
        if ((this.f35054d & SpenSettingSelectionInfo.FIND_TYPE_MATH) == 1048576) {
            this.f35066q2 = Collections.unmodifiableList(this.f35066q2);
            this.f35054d &= -1048577;
        }
        c8315k.f35150t2 = this.f35066q2;
        if ((i11 & 2097152) == 2097152) {
            i12 |= 128;
        }
        c8315k.f35151u2 = this.f35067r2;
        if ((this.f35054d & OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE) == 4194304) {
            this.f35069s2 = Collections.unmodifiableList(this.f35069s2);
            this.f35054d &= -4194305;
        }
        c8315k.f35152v2 = this.f35069s2;
        c8315k.f35133c = i12;
        return c8315k;
    }

    /* JADX INFO: renamed from: k */
    public final void m17422k(C8315k c8315k) {
        C8307g1 c8307g1;
        C8346z0 c8346z0;
        C8334t0 c8334t0;
        if (c8315k == C8315k.f35122y2) {
            return;
        }
        int i11 = c8315k.f35133c;
        if ((i11 & 1) == 1) {
            int i12 = c8315k.f35134d;
            this.f35054d = 1 | this.f35054d;
            this.f35055e = i12;
        }
        if ((i11 & 2) == 2) {
            int i13 = c8315k.f35135e;
            this.f35054d = 2 | this.f35054d;
            this.f35056f = i13;
        }
        if ((i11 & 4) == 4) {
            int i14 = c8315k.f35136f;
            this.f35054d = 4 | this.f35054d;
            this.f35068s = i14;
        }
        if (!c8315k.f35148s.isEmpty()) {
            if (this.f35046H.isEmpty()) {
                this.f35046H = c8315k.f35148s;
                this.f35054d &= -9;
            } else {
                if ((this.f35054d & 8) != 8) {
                    this.f35046H = new ArrayList(this.f35046H);
                    this.f35054d |= 8;
                }
                this.f35046H.addAll(c8315k.f35148s);
            }
        }
        if (!c8315k.f35124H.isEmpty()) {
            if (this.f35047L.isEmpty()) {
                this.f35047L = c8315k.f35124H;
                this.f35054d &= -17;
            } else {
                if ((this.f35054d & 16) != 16) {
                    this.f35047L = new ArrayList(this.f35047L);
                    this.f35054d |= 16;
                }
                this.f35047L.addAll(c8315k.f35124H);
            }
        }
        if (!c8315k.f35125L.isEmpty()) {
            if (this.f35048M.isEmpty()) {
                this.f35048M = c8315k.f35125L;
                this.f35054d &= -33;
            } else {
                if ((this.f35054d & 32) != 32) {
                    this.f35048M = new ArrayList(this.f35048M);
                    this.f35054d |= 32;
                }
                this.f35048M.addAll(c8315k.f35125L);
            }
        }
        if (!c8315k.f35127Q.isEmpty()) {
            if (this.f35049Q.isEmpty()) {
                this.f35049Q = c8315k.f35127Q;
                this.f35054d &= -65;
            } else {
                if ((this.f35054d & 64) != 64) {
                    this.f35049Q = new ArrayList(this.f35049Q);
                    this.f35054d |= 64;
                }
                this.f35049Q.addAll(c8315k.f35127Q);
            }
        }
        if (!c8315k.f35130Y.isEmpty()) {
            if (this.f35051X.isEmpty()) {
                this.f35051X = c8315k.f35130Y;
                this.f35054d &= -129;
            } else {
                if ((this.f35054d & 128) != 128) {
                    this.f35051X = new ArrayList(this.f35051X);
                    this.f35054d |= 128;
                }
                this.f35051X.addAll(c8315k.f35130Y);
            }
        }
        if (!c8315k.f35131Z.isEmpty()) {
            if (this.f35052Y.isEmpty()) {
                this.f35052Y = c8315k.f35131Z;
                this.f35054d &= -257;
            } else {
                if ((this.f35054d & 256) != 256) {
                    this.f35052Y = new ArrayList(this.f35052Y);
                    this.f35054d |= 256;
                }
                this.f35052Y.addAll(c8315k.f35131Z);
            }
        }
        if (!c8315k.f35137h2.isEmpty()) {
            if (this.f35053Z.isEmpty()) {
                this.f35053Z = c8315k.f35137h2;
                this.f35054d &= -513;
            } else {
                if ((this.f35054d & 512) != 512) {
                    this.f35053Z = new ArrayList(this.f35053Z);
                    this.f35054d |= 512;
                }
                this.f35053Z.addAll(c8315k.f35137h2);
            }
        }
        if (!c8315k.f35138i2.isEmpty()) {
            if (this.f35050V1.isEmpty()) {
                this.f35050V1 = c8315k.f35138i2;
                this.f35054d &= -1025;
            } else {
                if ((this.f35054d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 1024) {
                    this.f35050V1 = new ArrayList(this.f35050V1);
                    this.f35054d |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
                }
                this.f35050V1.addAll(c8315k.f35138i2);
            }
        }
        if (!c8315k.f35139j2.isEmpty()) {
            if (this.f35057h2.isEmpty()) {
                this.f35057h2 = c8315k.f35139j2;
                this.f35054d &= -2049;
            } else {
                if ((this.f35054d & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 2048) {
                    this.f35057h2 = new ArrayList(this.f35057h2);
                    this.f35054d |= SpenSettingSelectionInfo.FIND_TYPE_TABLE;
                }
                this.f35057h2.addAll(c8315k.f35139j2);
            }
        }
        if (!c8315k.f35140k2.isEmpty()) {
            if (this.f35058i2.isEmpty()) {
                this.f35058i2 = c8315k.f35140k2;
                this.f35054d &= -4097;
            } else {
                if ((this.f35054d & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 4096) {
                    this.f35058i2 = new ArrayList(this.f35058i2);
                    this.f35054d |= SpenSettingSelectionInfo.FIND_TYPE_WEB;
                }
                this.f35058i2.addAll(c8315k.f35140k2);
            }
        }
        if (!c8315k.f35141l2.isEmpty()) {
            if (this.f35059j2.isEmpty()) {
                this.f35059j2 = c8315k.f35141l2;
                this.f35054d &= -8193;
            } else {
                if ((this.f35054d & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 8192) {
                    this.f35059j2 = new ArrayList(this.f35059j2);
                    this.f35054d |= SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                }
                this.f35059j2.addAll(c8315k.f35141l2);
            }
        }
        if (!c8315k.f35142m2.isEmpty()) {
            if (this.f35060k2.isEmpty()) {
                this.f35060k2 = c8315k.f35142m2;
                this.f35054d &= -16385;
            } else {
                if ((this.f35054d & 16384) != 16384) {
                    this.f35060k2 = new ArrayList(this.f35060k2);
                    this.f35054d |= 16384;
                }
                this.f35060k2.addAll(c8315k.f35142m2);
            }
        }
        int i15 = c8315k.f35133c;
        if ((i15 & 8) == 8) {
            int i16 = c8315k.f35144o2;
            this.f35054d |= SpenSettingSelectionInfo.FIND_TYPE_VIDEO;
            this.f35061l2 = i16;
        }
        if ((i15 & 16) == 16) {
            C8334t0 c8334t1 = c8315k.f35145p2;
            if ((this.f35054d & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 65536 || (c8334t0 = this.f35062m2) == C8334t0.f35250l2) {
                this.f35062m2 = c8334t1;
            } else {
                C8332s0 c8332s0M17455s = C8334t0.m17455s(c8334t0);
                c8332s0M17455s.m17454k(c8334t1);
                this.f35062m2 = c8332s0M17455s.m17453g();
            }
            this.f35054d |= SpenSettingSelectionInfo.FIND_TYPE_LINK;
        }
        if ((c8315k.f35133c & 32) == 32) {
            int i17 = c8315k.f35146q2;
            this.f35054d |= SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH;
            this.f35063n2 = i17;
        }
        if (!c8315k.f35147r2.isEmpty()) {
            if (this.f35064o2.isEmpty()) {
                this.f35064o2 = c8315k.f35147r2;
                this.f35054d &= -262145;
            } else {
                if ((this.f35054d & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 262144) {
                    this.f35064o2 = new ArrayList(this.f35064o2);
                    this.f35054d |= SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN;
                }
                this.f35064o2.addAll(c8315k.f35147r2);
            }
        }
        if ((c8315k.f35133c & 64) == 64) {
            C8346z0 c8346z1 = c8315k.f35149s2;
            if ((this.f35054d & SpenSettingSelectionInfo.FIND_TYPE_PLOT) != 524288 || (c8346z0 = this.f35065p2) == C8346z0.f35362s) {
                this.f35065p2 = c8346z1;
            } else {
                C8305g c8305gM17470i = C8346z0.m17470i(c8346z0);
                c8305gM17470i.m17415m(c8346z1);
                this.f35065p2 = c8305gM17470i.m17413g();
            }
            this.f35054d |= SpenSettingSelectionInfo.FIND_TYPE_PLOT;
        }
        if (!c8315k.f35150t2.isEmpty()) {
            if (this.f35066q2.isEmpty()) {
                this.f35066q2 = c8315k.f35150t2;
                this.f35054d &= -1048577;
            } else {
                if ((this.f35054d & SpenSettingSelectionInfo.FIND_TYPE_MATH) != 1048576) {
                    this.f35066q2 = new ArrayList(this.f35066q2);
                    this.f35054d |= SpenSettingSelectionInfo.FIND_TYPE_MATH;
                }
                this.f35066q2.addAll(c8315k.f35150t2);
            }
        }
        if ((c8315k.f35133c & 128) == 128) {
            C8307g1 c8307g2 = c8315k.f35151u2;
            if ((this.f35054d & 2097152) != 2097152 || (c8307g1 = this.f35067r2) == C8307g1.f35022e) {
                this.f35067r2 = c8307g2;
            } else {
                C8323o c8323o = new C8323o(2);
                c8323o.f35201d = Collections.EMPTY_LIST;
                c8323o.m17441p(c8307g1);
                c8323o.m17441p(c8307g2);
                this.f35067r2 = c8323o.m17437k();
            }
            this.f35054d |= 2097152;
        }
        if (!c8315k.f35152v2.isEmpty()) {
            if (this.f35069s2.isEmpty()) {
                this.f35069s2 = c8315k.f35152v2;
                this.f35054d &= -4194305;
            } else {
                if ((this.f35054d & OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE) != 4194304) {
                    this.f35069s2 = new ArrayList(this.f35069s2);
                    this.f35054d |= OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE;
                }
                this.f35069s2.addAll(c8315k.f35152v2);
            }
        }
        m20208f(c8315k);
        this.f43155a = this.f43155a.m20157f(c8315k.f35132b);
    }
}
