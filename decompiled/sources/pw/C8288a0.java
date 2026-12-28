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

/* JADX INFO: renamed from: pw.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8288a0 extends AbstractC10833l {

    /* JADX INFO: renamed from: H */
    public C8334t0 f34869H;

    /* JADX INFO: renamed from: L */
    public int f34870L;

    /* JADX INFO: renamed from: M */
    public List f34871M;

    /* JADX INFO: renamed from: Q */
    public C8334t0 f34872Q;

    /* JADX INFO: renamed from: V1 */
    public List f34873V1;

    /* JADX INFO: renamed from: X */
    public int f34874X;

    /* JADX INFO: renamed from: Y */
    public List f34875Y;

    /* JADX INFO: renamed from: Z */
    public List f34876Z;

    /* JADX INFO: renamed from: d */
    public int f34877d;

    /* JADX INFO: renamed from: e */
    public int f34878e;

    /* JADX INFO: renamed from: f */
    public int f34879f;

    /* JADX INFO: renamed from: h2 */
    public List f34880h2;

    /* JADX INFO: renamed from: i2 */
    public C8346z0 f34881i2;

    /* JADX INFO: renamed from: j2 */
    public List f34882j2;

    /* JADX INFO: renamed from: k2 */
    public C8325p f34883k2;

    /* JADX INFO: renamed from: l2 */
    public List f34884l2;

    /* JADX INFO: renamed from: m2 */
    public List f34885m2;

    /* JADX INFO: renamed from: n2 */
    public List f34886n2;

    /* JADX INFO: renamed from: s */
    public int f34887s;

    /* JADX INFO: renamed from: i */
    public static C8288a0 m17377i() {
        C8288a0 c8288a0 = new C8288a0();
        c8288a0.f34878e = 6;
        c8288a0.f34879f = 6;
        C8334t0 c8334t0 = C8334t0.f35250l2;
        c8288a0.f34869H = c8334t0;
        List list = Collections.EMPTY_LIST;
        c8288a0.f34871M = list;
        c8288a0.f34872Q = c8334t0;
        c8288a0.f34875Y = list;
        c8288a0.f34876Z = list;
        c8288a0.f34873V1 = list;
        c8288a0.f34880h2 = list;
        c8288a0.f34881i2 = C8346z0.f35362s;
        c8288a0.f34882j2 = list;
        c8288a0.f34883k2 = C8325p.f35208e;
        c8288a0.f34884l2 = list;
        c8288a0.f34885m2 = list;
        c8288a0.f34886n2 = list;
        return c8288a0;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        C8291b0 c8291b0M17381g = m17381g();
        if (c8291b0M17381g.mo17391b()) {
            return c8291b0M17381g;
        }
        throw new C0436e0();
    }

    public final Object clone() {
        C8288a0 c8288a0M17377i = m17377i();
        c8288a0M17377i.m17382k(m17381g());
        return c8288a0M17377i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        C8291b0 c8291b0 = null;
        try {
            try {
                C8291b0.f34902r2.getClass();
                m17382k(new C8291b0(c10819e, c10823g));
                return this;
            } catch (C10843t e2) {
                C8291b0 c8291b1 = (C8291b0) e2.f43168a;
                try {
                    throw e2;
                } catch (Throwable th2) {
                    th = th2;
                    c8291b0 = c8291b1;
                    if (c8291b0 != null) {
                        m17382k(c8291b0);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (c8291b0 != null) {
                m17382k(c8291b0);
            }
            throw th;
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        m17382k((C8291b0) abstractC10839p);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final C8291b0 m17381g() {
        C8291b0 c8291b0 = new C8291b0(this);
        int i11 = this.f34877d;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c8291b0.f34913d = this.f34878e;
        if ((i11 & 2) == 2) {
            i12 |= 2;
        }
        c8291b0.f34914e = this.f34879f;
        if ((i11 & 4) == 4) {
            i12 |= 4;
        }
        c8291b0.f34915f = this.f34887s;
        if ((i11 & 8) == 8) {
            i12 |= 8;
        }
        c8291b0.f34925s = this.f34869H;
        if ((i11 & 16) == 16) {
            i12 |= 16;
        }
        c8291b0.f34903H = this.f34870L;
        if ((i11 & 32) == 32) {
            this.f34871M = Collections.unmodifiableList(this.f34871M);
            this.f34877d &= -33;
        }
        c8291b0.f34904L = this.f34871M;
        if ((i11 & 64) == 64) {
            i12 |= 32;
        }
        c8291b0.f34905M = this.f34872Q;
        if ((i11 & 128) == 128) {
            i12 |= 64;
        }
        c8291b0.f34906Q = this.f34874X;
        if ((this.f34877d & 256) == 256) {
            this.f34875Y = Collections.unmodifiableList(this.f34875Y);
            this.f34877d &= -257;
        }
        c8291b0.f34908X = this.f34875Y;
        if ((this.f34877d & 512) == 512) {
            this.f34876Z = Collections.unmodifiableList(this.f34876Z);
            this.f34877d &= -513;
        }
        c8291b0.f34909Y = this.f34876Z;
        if ((this.f34877d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 1024) {
            this.f34873V1 = Collections.unmodifiableList(this.f34873V1);
            this.f34877d &= -1025;
        }
        c8291b0.f34907V1 = this.f34873V1;
        if ((this.f34877d & SpenSettingSelectionInfo.FIND_TYPE_TABLE) == 2048) {
            this.f34880h2 = Collections.unmodifiableList(this.f34880h2);
            this.f34877d &= -2049;
        }
        c8291b0.f34916h2 = this.f34880h2;
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_WEB) == 4096) {
            i12 |= 128;
        }
        c8291b0.f34917i2 = this.f34881i2;
        if ((this.f34877d & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) == 8192) {
            this.f34882j2 = Collections.unmodifiableList(this.f34882j2);
            this.f34877d &= -8193;
        }
        c8291b0.f34918j2 = this.f34882j2;
        if ((i11 & 16384) == 16384) {
            i12 |= 256;
        }
        c8291b0.f34919k2 = this.f34883k2;
        if ((this.f34877d & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) == 32768) {
            this.f34884l2 = Collections.unmodifiableList(this.f34884l2);
            this.f34877d &= -32769;
        }
        c8291b0.f34920l2 = this.f34884l2;
        if ((this.f34877d & SpenSettingSelectionInfo.FIND_TYPE_LINK) == 65536) {
            this.f34885m2 = Collections.unmodifiableList(this.f34885m2);
            this.f34877d &= -65537;
        }
        c8291b0.f34921m2 = this.f34885m2;
        if ((this.f34877d & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) == 131072) {
            this.f34886n2 = Collections.unmodifiableList(this.f34886n2);
            this.f34877d &= -131073;
        }
        c8291b0.f34922n2 = this.f34886n2;
        c8291b0.f34912c = i12;
        return c8291b0;
    }

    /* JADX INFO: renamed from: k */
    public final void m17382k(C8291b0 c8291b0) {
        C8325p c8325p;
        C8346z0 c8346z0;
        C8334t0 c8334t0;
        C8334t0 c8334t1;
        if (c8291b0 == C8291b0.f34901q2) {
            return;
        }
        int i11 = c8291b0.f34912c;
        if ((i11 & 1) == 1) {
            int i12 = c8291b0.f34913d;
            this.f34877d = 1 | this.f34877d;
            this.f34878e = i12;
        }
        if ((i11 & 2) == 2) {
            int i13 = c8291b0.f34914e;
            this.f34877d = 2 | this.f34877d;
            this.f34879f = i13;
        }
        if ((i11 & 4) == 4) {
            int i14 = c8291b0.f34915f;
            this.f34877d = 4 | this.f34877d;
            this.f34887s = i14;
        }
        if ((i11 & 8) == 8) {
            C8334t0 c8334t2 = c8291b0.f34925s;
            if ((this.f34877d & 8) != 8 || (c8334t1 = this.f34869H) == C8334t0.f35250l2) {
                this.f34869H = c8334t2;
            } else {
                C8332s0 c8332s0M17455s = C8334t0.m17455s(c8334t1);
                c8332s0M17455s.m17454k(c8334t2);
                this.f34869H = c8332s0M17455s.m17453g();
            }
            this.f34877d |= 8;
        }
        if ((c8291b0.f34912c & 16) == 16) {
            int i15 = c8291b0.f34903H;
            this.f34877d = 16 | this.f34877d;
            this.f34870L = i15;
        }
        if (!c8291b0.f34904L.isEmpty()) {
            if (this.f34871M.isEmpty()) {
                this.f34871M = c8291b0.f34904L;
                this.f34877d &= -33;
            } else {
                if ((this.f34877d & 32) != 32) {
                    this.f34871M = new ArrayList(this.f34871M);
                    this.f34877d |= 32;
                }
                this.f34871M.addAll(c8291b0.f34904L);
            }
        }
        if ((c8291b0.f34912c & 32) == 32) {
            C8334t0 c8334t3 = c8291b0.f34905M;
            if ((this.f34877d & 64) != 64 || (c8334t0 = this.f34872Q) == C8334t0.f35250l2) {
                this.f34872Q = c8334t3;
            } else {
                C8332s0 c8332s0M17455s2 = C8334t0.m17455s(c8334t0);
                c8332s0M17455s2.m17454k(c8334t3);
                this.f34872Q = c8332s0M17455s2.m17453g();
            }
            this.f34877d |= 64;
        }
        if ((c8291b0.f34912c & 64) == 64) {
            int i16 = c8291b0.f34906Q;
            this.f34877d |= 128;
            this.f34874X = i16;
        }
        if (!c8291b0.f34908X.isEmpty()) {
            if (this.f34875Y.isEmpty()) {
                this.f34875Y = c8291b0.f34908X;
                this.f34877d &= -257;
            } else {
                if ((this.f34877d & 256) != 256) {
                    this.f34875Y = new ArrayList(this.f34875Y);
                    this.f34877d |= 256;
                }
                this.f34875Y.addAll(c8291b0.f34908X);
            }
        }
        if (!c8291b0.f34909Y.isEmpty()) {
            if (this.f34876Z.isEmpty()) {
                this.f34876Z = c8291b0.f34909Y;
                this.f34877d &= -513;
            } else {
                if ((this.f34877d & 512) != 512) {
                    this.f34876Z = new ArrayList(this.f34876Z);
                    this.f34877d |= 512;
                }
                this.f34876Z.addAll(c8291b0.f34909Y);
            }
        }
        if (!c8291b0.f34907V1.isEmpty()) {
            if (this.f34873V1.isEmpty()) {
                this.f34873V1 = c8291b0.f34907V1;
                this.f34877d &= -1025;
            } else {
                if ((this.f34877d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 1024) {
                    this.f34873V1 = new ArrayList(this.f34873V1);
                    this.f34877d |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
                }
                this.f34873V1.addAll(c8291b0.f34907V1);
            }
        }
        if (!c8291b0.f34916h2.isEmpty()) {
            if (this.f34880h2.isEmpty()) {
                this.f34880h2 = c8291b0.f34916h2;
                this.f34877d &= -2049;
            } else {
                if ((this.f34877d & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 2048) {
                    this.f34880h2 = new ArrayList(this.f34880h2);
                    this.f34877d |= SpenSettingSelectionInfo.FIND_TYPE_TABLE;
                }
                this.f34880h2.addAll(c8291b0.f34916h2);
            }
        }
        if ((c8291b0.f34912c & 128) == 128) {
            C8346z0 c8346z1 = c8291b0.f34917i2;
            if ((this.f34877d & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 4096 || (c8346z0 = this.f34881i2) == C8346z0.f35362s) {
                this.f34881i2 = c8346z1;
            } else {
                C8305g c8305gM17470i = C8346z0.m17470i(c8346z0);
                c8305gM17470i.m17415m(c8346z1);
                this.f34881i2 = c8305gM17470i.m17413g();
            }
            this.f34877d |= SpenSettingSelectionInfo.FIND_TYPE_WEB;
        }
        if (!c8291b0.f34918j2.isEmpty()) {
            if (this.f34882j2.isEmpty()) {
                this.f34882j2 = c8291b0.f34918j2;
                this.f34877d &= -8193;
            } else {
                if ((this.f34877d & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 8192) {
                    this.f34882j2 = new ArrayList(this.f34882j2);
                    this.f34877d |= SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                }
                this.f34882j2.addAll(c8291b0.f34918j2);
            }
        }
        if ((c8291b0.f34912c & 256) == 256) {
            C8325p c8325p2 = c8291b0.f34919k2;
            if ((this.f34877d & 16384) != 16384 || (c8325p = this.f34883k2) == C8325p.f35208e) {
                this.f34883k2 = c8325p2;
            } else {
                C8323o c8323o = new C8323o(0);
                c8323o.f35201d = Collections.EMPTY_LIST;
                c8323o.m17438m(c8325p);
                c8323o.m17438m(c8325p2);
                this.f34883k2 = c8323o.m17434f();
            }
            this.f34877d |= 16384;
        }
        if (!c8291b0.f34920l2.isEmpty()) {
            if (this.f34884l2.isEmpty()) {
                this.f34884l2 = c8291b0.f34920l2;
                this.f34877d &= -32769;
            } else {
                if ((this.f34877d & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 32768) {
                    this.f34884l2 = new ArrayList(this.f34884l2);
                    this.f34877d |= SpenSettingSelectionInfo.FIND_TYPE_VIDEO;
                }
                this.f34884l2.addAll(c8291b0.f34920l2);
            }
        }
        if (!c8291b0.f34921m2.isEmpty()) {
            if (this.f34885m2.isEmpty()) {
                this.f34885m2 = c8291b0.f34921m2;
                this.f34877d &= -65537;
            } else {
                if ((this.f34877d & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 65536) {
                    this.f34885m2 = new ArrayList(this.f34885m2);
                    this.f34877d |= SpenSettingSelectionInfo.FIND_TYPE_LINK;
                }
                this.f34885m2.addAll(c8291b0.f34921m2);
            }
        }
        if (!c8291b0.f34922n2.isEmpty()) {
            if (this.f34886n2.isEmpty()) {
                this.f34886n2 = c8291b0.f34922n2;
                this.f34877d &= -131073;
            } else {
                if ((this.f34877d & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 131072) {
                    this.f34886n2 = new ArrayList(this.f34886n2);
                    this.f34877d |= SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH;
                }
                this.f34886n2.addAll(c8291b0.f34922n2);
            }
        }
        m20208f(c8291b0);
        this.f43155a = this.f43155a.m20157f(c8291b0.f34911b);
    }
}
