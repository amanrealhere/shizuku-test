package pw;

import com.google.protobuf.C2023w5;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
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

/* JADX INFO: renamed from: pw.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8314j0 extends AbstractC10835m {

    /* JADX INFO: renamed from: u2 */
    public static final C8314j0 f35093u2;

    /* JADX INFO: renamed from: v2 */
    public static final C8287a f35094v2 = new C8287a(13);

    /* JADX INFO: renamed from: H */
    public int f35095H;

    /* JADX INFO: renamed from: L */
    public List f35096L;

    /* JADX INFO: renamed from: M */
    public C8334t0 f35097M;

    /* JADX INFO: renamed from: Q */
    public int f35098Q;

    /* JADX INFO: renamed from: V1 */
    public List f35099V1;

    /* JADX INFO: renamed from: X */
    public List f35100X;

    /* JADX INFO: renamed from: Y */
    public List f35101Y;

    /* JADX INFO: renamed from: Z */
    public int f35102Z;

    /* JADX INFO: renamed from: b */
    public final AbstractC10817d f35103b;

    /* JADX INFO: renamed from: c */
    public int f35104c;

    /* JADX INFO: renamed from: d */
    public int f35105d;

    /* JADX INFO: renamed from: e */
    public int f35106e;

    /* JADX INFO: renamed from: f */
    public int f35107f;

    /* JADX INFO: renamed from: h2 */
    public C8292b1 f35108h2;

    /* JADX INFO: renamed from: i2 */
    public int f35109i2;

    /* JADX INFO: renamed from: j2 */
    public int f35110j2;

    /* JADX INFO: renamed from: k2 */
    public List f35111k2;

    /* JADX INFO: renamed from: l2 */
    public List f35112l2;

    /* JADX INFO: renamed from: m2 */
    public List f35113m2;

    /* JADX INFO: renamed from: n2 */
    public List f35114n2;

    /* JADX INFO: renamed from: o2 */
    public List f35115o2;

    /* JADX INFO: renamed from: p2 */
    public List f35116p2;

    /* JADX INFO: renamed from: q2 */
    public List f35117q2;

    /* JADX INFO: renamed from: r2 */
    public List f35118r2;

    /* JADX INFO: renamed from: s */
    public C8334t0 f35119s;

    /* JADX INFO: renamed from: s2 */
    public byte f35120s2;

    /* JADX INFO: renamed from: t2 */
    public int f35121t2;

    static {
        C8314j0 c8314j0 = new C8314j0();
        f35093u2 = c8314j0;
        c8314j0.m17426q();
    }

    public C8314j0(C8312i0 c8312i0) {
        super(c8312i0);
        this.f35102Z = -1;
        this.f35120s2 = (byte) -1;
        this.f35121t2 = -1;
        this.f35103b = c8312i0.f43155a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: a */
    public final AbstractC10811a mo17390a() {
        return f35093u2;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f35120s2;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        int i11 = this.f35104c;
        if ((i11 & 4) != 4) {
            this.f35120s2 = (byte) 0;
            return false;
        }
        if ((i11 & 8) == 8 && !this.f35119s.mo17391b()) {
            this.f35120s2 = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < this.f35096L.size(); i12++) {
            if (!((C8344y0) this.f35096L.get(i12)).mo17391b()) {
                this.f35120s2 = (byte) 0;
                return false;
            }
        }
        if ((this.f35104c & 32) == 32 && !this.f35097M.mo17391b()) {
            this.f35120s2 = (byte) 0;
            return false;
        }
        for (int i13 = 0; i13 < this.f35100X.size(); i13++) {
            if (!((C8334t0) this.f35100X.get(i13)).mo17391b()) {
                this.f35120s2 = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < this.f35099V1.size(); i14++) {
            if (!((C8292b1) this.f35099V1.get(i14)).mo17391b()) {
                this.f35120s2 = (byte) 0;
                return false;
            }
        }
        if ((this.f35104c & 128) == 128 && !this.f35108h2.mo17391b()) {
            this.f35120s2 = (byte) 0;
            return false;
        }
        for (int i15 = 0; i15 < this.f35112l2.size(); i15++) {
            if (!((C8317l) this.f35112l2.get(i15)).mo17391b()) {
                this.f35120s2 = (byte) 0;
                return false;
            }
        }
        for (int i16 = 0; i16 < this.f35113m2.size(); i16++) {
            if (!((C8308h) this.f35113m2.get(i16)).mo17391b()) {
                this.f35120s2 = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < this.f35114n2.size(); i17++) {
            if (!((C8308h) this.f35114n2.get(i17)).mo17391b()) {
                this.f35120s2 = (byte) 0;
                return false;
            }
        }
        for (int i18 = 0; i18 < this.f35115o2.size(); i18++) {
            if (!((C8308h) this.f35115o2.get(i18)).mo17391b()) {
                this.f35120s2 = (byte) 0;
                return false;
            }
        }
        for (int i19 = 0; i19 < this.f35116p2.size(); i19++) {
            if (!((C8308h) this.f35116p2.get(i19)).mo17391b()) {
                this.f35120s2 = (byte) 0;
                return false;
            }
        }
        for (int i21 = 0; i21 < this.f35117q2.size(); i21++) {
            if (!((C8308h) this.f35117q2.get(i21)).mo17391b()) {
                this.f35120s2 = (byte) 0;
                return false;
            }
        }
        for (int i22 = 0; i22 < this.f35118r2.size(); i22++) {
            if (!((C8308h) this.f35118r2.get(i22)).mo17391b()) {
                this.f35120s2 = (byte) 0;
                return false;
            }
        }
        if (m20211i()) {
            this.f35120s2 = (byte) 1;
            return true;
        }
        this.f35120s2 = (byte) 0;
        return false;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f35121t2;
        if (i11 != -1) {
            return i11;
        }
        int iM2864c = (this.f35104c & 2) == 2 ? C1192c.m2864c(1, this.f35106e) : 0;
        if ((this.f35104c & 4) == 4) {
            iM2864c += C1192c.m2864c(2, this.f35107f);
        }
        if ((this.f35104c & 8) == 8) {
            iM2864c += C1192c.m2866e(3, this.f35119s);
        }
        for (int i12 = 0; i12 < this.f35096L.size(); i12++) {
            iM2864c += C1192c.m2866e(4, (AbstractC10811a) this.f35096L.get(i12));
        }
        if ((this.f35104c & 32) == 32) {
            iM2864c += C1192c.m2866e(5, this.f35097M);
        }
        if ((this.f35104c & 128) == 128) {
            iM2864c += C1192c.m2866e(6, this.f35108h2);
        }
        if ((this.f35104c & 256) == 256) {
            iM2864c += C1192c.m2864c(7, this.f35109i2);
        }
        if ((this.f35104c & 512) == 512) {
            iM2864c += C1192c.m2864c(8, this.f35110j2);
        }
        if ((this.f35104c & 16) == 16) {
            iM2864c += C1192c.m2864c(9, this.f35095H);
        }
        if ((this.f35104c & 64) == 64) {
            iM2864c += C1192c.m2864c(10, this.f35098Q);
        }
        if ((this.f35104c & 1) == 1) {
            iM2864c += C1192c.m2864c(11, this.f35105d);
        }
        for (int i13 = 0; i13 < this.f35100X.size(); i13++) {
            iM2864c += C1192c.m2866e(12, (AbstractC10811a) this.f35100X.get(i13));
        }
        int iM2865d = 0;
        for (int i14 = 0; i14 < this.f35101Y.size(); i14++) {
            iM2865d += C1192c.m2865d(((Integer) this.f35101Y.get(i14)).intValue());
        }
        int iM2866e = iM2864c + iM2865d;
        if (!this.f35101Y.isEmpty()) {
            iM2866e = iM2866e + 1 + C1192c.m2865d(iM2865d);
        }
        this.f35102Z = iM2865d;
        for (int i15 = 0; i15 < this.f35113m2.size(); i15++) {
            iM2866e += C1192c.m2866e(14, (AbstractC10811a) this.f35113m2.get(i15));
        }
        for (int i16 = 0; i16 < this.f35114n2.size(); i16++) {
            iM2866e += C1192c.m2866e(15, (AbstractC10811a) this.f35114n2.get(i16));
        }
        for (int i17 = 0; i17 < this.f35115o2.size(); i17++) {
            iM2866e += C1192c.m2866e(16, (AbstractC10811a) this.f35115o2.get(i17));
        }
        for (int i18 = 0; i18 < this.f35099V1.size(); i18++) {
            iM2866e += C1192c.m2866e(17, (AbstractC10811a) this.f35099V1.get(i18));
        }
        int iM2865d2 = 0;
        for (int i19 = 0; i19 < this.f35111k2.size(); i19++) {
            iM2865d2 += C1192c.m2865d(((Integer) this.f35111k2.get(i19)).intValue());
        }
        int size = (this.f35111k2.size() * 2) + iM2866e + iM2865d2;
        for (int i21 = 0; i21 < this.f35112l2.size(); i21++) {
            size += C1192c.m2866e(32, (AbstractC10811a) this.f35112l2.get(i21));
        }
        for (int i22 = 0; i22 < this.f35116p2.size(); i22++) {
            size += C1192c.m2866e(33, (AbstractC10811a) this.f35116p2.get(i22));
        }
        for (int i23 = 0; i23 < this.f35117q2.size(); i23++) {
            size += C1192c.m2866e(34, (AbstractC10811a) this.f35117q2.get(i23));
        }
        for (int i24 = 0; i24 < this.f35118r2.size(); i24++) {
            size += C1192c.m2866e(35, (AbstractC10811a) this.f35118r2.get(i24));
        }
        int size2 = this.f35103b.size() + m20212j() + size;
        this.f35121t2 = size2;
        return size2;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return C8312i0.m17423i();
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8312i0 c8312i0M17423i = C8312i0.m17423i();
        c8312i0M17423i.m17425k(this);
        return c8312i0M17423i;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        C2023w5 c2023w5 = new C2023w5(this);
        if ((this.f35104c & 2) == 2) {
            c1192c.m2887t(1, this.f35106e);
        }
        if ((this.f35104c & 4) == 4) {
            c1192c.m2887t(2, this.f35107f);
        }
        if ((this.f35104c & 8) == 8) {
            c1192c.m2889v(3, this.f35119s);
        }
        for (int i11 = 0; i11 < this.f35096L.size(); i11++) {
            c1192c.m2889v(4, (AbstractC10811a) this.f35096L.get(i11));
        }
        if ((this.f35104c & 32) == 32) {
            c1192c.m2889v(5, this.f35097M);
        }
        if ((this.f35104c & 128) == 128) {
            c1192c.m2889v(6, this.f35108h2);
        }
        if ((this.f35104c & 256) == 256) {
            c1192c.m2887t(7, this.f35109i2);
        }
        if ((this.f35104c & 512) == 512) {
            c1192c.m2887t(8, this.f35110j2);
        }
        if ((this.f35104c & 16) == 16) {
            c1192c.m2887t(9, this.f35095H);
        }
        if ((this.f35104c & 64) == 64) {
            c1192c.m2887t(10, this.f35098Q);
        }
        if ((this.f35104c & 1) == 1) {
            c1192c.m2887t(11, this.f35105d);
        }
        for (int i12 = 0; i12 < this.f35100X.size(); i12++) {
            c1192c.m2889v(12, (AbstractC10811a) this.f35100X.get(i12));
        }
        if (this.f35101Y.size() > 0) {
            c1192c.m2874C(106);
            c1192c.m2874C(this.f35102Z);
        }
        for (int i13 = 0; i13 < this.f35101Y.size(); i13++) {
            c1192c.m2888u(((Integer) this.f35101Y.get(i13)).intValue());
        }
        for (int i14 = 0; i14 < this.f35113m2.size(); i14++) {
            c1192c.m2889v(14, (AbstractC10811a) this.f35113m2.get(i14));
        }
        for (int i15 = 0; i15 < this.f35114n2.size(); i15++) {
            c1192c.m2889v(15, (AbstractC10811a) this.f35114n2.get(i15));
        }
        for (int i16 = 0; i16 < this.f35115o2.size(); i16++) {
            c1192c.m2889v(16, (AbstractC10811a) this.f35115o2.get(i16));
        }
        for (int i17 = 0; i17 < this.f35099V1.size(); i17++) {
            c1192c.m2889v(17, (AbstractC10811a) this.f35099V1.get(i17));
        }
        for (int i18 = 0; i18 < this.f35111k2.size(); i18++) {
            c1192c.m2887t(31, ((Integer) this.f35111k2.get(i18)).intValue());
        }
        for (int i19 = 0; i19 < this.f35112l2.size(); i19++) {
            c1192c.m2889v(32, (AbstractC10811a) this.f35112l2.get(i19));
        }
        for (int i21 = 0; i21 < this.f35116p2.size(); i21++) {
            c1192c.m2889v(33, (AbstractC10811a) this.f35116p2.get(i21));
        }
        for (int i22 = 0; i22 < this.f35117q2.size(); i22++) {
            c1192c.m2889v(34, (AbstractC10811a) this.f35117q2.get(i22));
        }
        for (int i23 = 0; i23 < this.f35118r2.size(); i23++) {
            c1192c.m2889v(35, (AbstractC10811a) this.f35118r2.get(i23));
        }
        c2023w5.m4721b(19000, c1192c);
        c1192c.m2892y(this.f35103b);
    }

    /* JADX INFO: renamed from: q */
    public final void m17426q() {
        this.f35105d = 518;
        this.f35106e = 2054;
        this.f35107f = 0;
        C8334t0 c8334t0 = C8334t0.f35250l2;
        this.f35119s = c8334t0;
        this.f35095H = 0;
        List list = Collections.EMPTY_LIST;
        this.f35096L = list;
        this.f35097M = c8334t0;
        this.f35098Q = 0;
        this.f35100X = list;
        this.f35101Y = list;
        this.f35099V1 = list;
        this.f35108h2 = C8292b1.f34927Z;
        this.f35109i2 = 0;
        this.f35110j2 = 0;
        this.f35111k2 = list;
        this.f35112l2 = list;
        this.f35113m2 = list;
        this.f35114n2 = list;
        this.f35115o2 = list;
        this.f35116p2 = list;
        this.f35117q2 = list;
        this.f35118r2 = list;
    }

    public C8314j0() {
        this.f35102Z = -1;
        this.f35120s2 = (byte) -1;
        this.f35121t2 = -1;
        this.f35103b = AbstractC10817d.f43128a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:140:0x0385  */
    /* JADX WARN: Code duplicated, block: B:143:0x0393  */
    /* JADX WARN: Code duplicated, block: B:146:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:149:0x03af  */
    /* JADX WARN: Code duplicated, block: B:152:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:155:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:158:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:161:0x03df  */
    /* JADX WARN: Code duplicated, block: B:164:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:167:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:170:0x0405  */
    /* JADX WARN: Code duplicated, block: B:173:0x0413  */
    /* JADX WARN: Code duplicated, block: B:9:0x0046  */
    /* JADX WARN: Multi-variable type inference failed */
    public C8314j0(C10819e c10819e, C10823g c10823g) throws Throwable {
        int i11;
        this.f35102Z = -1;
        this.f35120s2 = (byte) -1;
        this.f35121t2 = -1;
        m17426q();
        C10815c c10815cM20156q = AbstractC10817d.m20156q();
        boolean z9 = true;
        C1192c c1192cM2871p = C1192c.m2871p(c10815cM20156q, 1);
        boolean z11 = false;
        int i12 = 0;
        while (true) {
            int i13 = SpenSettingSelectionInfo.FIND_TYPE_MATH;
            int i14 = 2097152;
            boolean z12 = z9;
            if (!z11) {
                try {
                    int iM20185n = c10819e.m20185n();
                    switch (iM20185n) {
                        case 0:
                            z11 = z12;
                            z9 = z12;
                            break;
                        case 8:
                            this.f35104c |= 2;
                            this.f35106e = c10819e.m20177f();
                            z9 = z12;
                            break;
                        case 16:
                            this.f35104c |= 4;
                            this.f35107f = c10819e.m20177f();
                            z9 = z12;
                            break;
                        case 26:
                            C8332s0 c8332s0Mo17394e = (this.f35104c & 8) == 8 ? this.f35119s.mo17394e() : null;
                            C8334t0 c8334t0 = (C8334t0) c10819e.m20178g(C8334t0.f35251m2, c10823g);
                            this.f35119s = c8334t0;
                            if (c8332s0Mo17394e != 0) {
                                c8332s0Mo17394e.m17454k(c8334t0);
                                this.f35119s = c8332s0Mo17394e.m17453g();
                            }
                            this.f35104c |= 8;
                            z9 = z12;
                            break;
                        case 34:
                            if ((i12 & 32) != 32) {
                                this.f35096L = new ArrayList();
                                i12 |= 32;
                            }
                            this.f35096L.add(c10819e.m20178g(C8344y0.f35336Z, c10823g));
                            z9 = z12;
                            break;
                        case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                            C8332s0 c8332s0Mo17394e2 = (this.f35104c & 32) == 32 ? this.f35097M.mo17394e() : null;
                            C8334t0 c8334t1 = (C8334t0) c10819e.m20178g(C8334t0.f35251m2, c10823g);
                            this.f35097M = c8334t1;
                            if (c8332s0Mo17394e2 != 0) {
                                c8332s0Mo17394e2.m17454k(c8334t1);
                                this.f35097M = c8332s0Mo17394e2.m17453g();
                            }
                            this.f35104c |= 32;
                            z9 = z12;
                            break;
                        case MOCRLang.CYRILLIC /* 50 */:
                            C8289a1 c8289a1M17397q = (this.f35104c & 128) == 128 ? this.f35108h2.m17397q() : null;
                            C8292b1 c8292b1 = (C8292b1) c10819e.m20178g(C8292b1.f34926V1, c10823g);
                            this.f35108h2 = c8292b1;
                            if (c8289a1M17397q != 0) {
                                c8289a1M17397q.m17385k(c8292b1);
                                this.f35108h2 = c8289a1M17397q.m17384g();
                            }
                            this.f35104c |= 128;
                            z9 = z12;
                            break;
                        case 56:
                            this.f35104c |= 256;
                            this.f35109i2 = c10819e.m20177f();
                            z9 = z12;
                            break;
                        case 64:
                            this.f35104c |= 512;
                            this.f35110j2 = c10819e.m20177f();
                            z9 = z12;
                            break;
                        case Configuration.ScreenAiEngineConfiguration.TABLESOLUTION_FIELD_NUMBER /* 72 */:
                            this.f35104c |= 16;
                            this.f35095H = c10819e.m20177f();
                            z9 = z12;
                            break;
                        case 80:
                            this.f35104c |= 64;
                            this.f35098Q = c10819e.m20177f();
                            z9 = z12;
                            break;
                        case 88:
                            this.f35104c |= 1;
                            this.f35105d = c10819e.m20177f();
                            z9 = z12;
                            break;
                        case 98:
                            if ((i12 & 256) != 256) {
                                this.f35100X = new ArrayList();
                                i12 |= 256;
                            }
                            this.f35100X.add(c10819e.m20178g(C8334t0.f35251m2, c10823g));
                            z9 = z12;
                            break;
                        case Configuration.ScreenAiEngineConfiguration.FORCEAFTERONEUI95_FIELD_NUMBER /* 104 */:
                            if ((i12 & 512) != 512) {
                                this.f35101Y = new ArrayList();
                                i12 |= 512;
                            }
                            this.f35101Y.add(Integer.valueOf(c10819e.m20177f()));
                            z9 = z12;
                            break;
                        case 106:
                            int iM20175d = c10819e.m20175d(c10819e.m20182k());
                            if ((i12 & 512) != 512 && c10819e.m20173b() > 0) {
                                this.f35101Y = new ArrayList();
                                i12 |= 512;
                            }
                            while (c10819e.m20173b() > 0) {
                                this.f35101Y.add(Integer.valueOf(c10819e.m20177f()));
                            }
                            c10819e.m20174c(iM20175d);
                            z9 = z12;
                            break;
                        case 114:
                            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 65536) {
                                this.f35113m2 = new ArrayList();
                                i12 |= SpenSettingSelectionInfo.FIND_TYPE_LINK;
                            }
                            this.f35113m2.add(c10819e.m20178g(C8308h.f35028H, c10823g));
                            z9 = z12;
                            break;
                        case 122:
                            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 131072) {
                                this.f35114n2 = new ArrayList();
                                i12 |= SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH;
                            }
                            this.f35114n2.add(c10819e.m20178g(C8308h.f35028H, c10823g));
                            z9 = z12;
                            break;
                        case MOCRLang.THAI /* 130 */:
                            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 262144) {
                                this.f35115o2 = new ArrayList();
                                i12 |= SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN;
                            }
                            this.f35115o2.add(c10819e.m20178g(C8308h.f35028H, c10823g));
                            z9 = z12;
                            break;
                        case 138:
                            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 1024) {
                                this.f35099V1 = new ArrayList();
                                i12 |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
                            }
                            this.f35099V1.add(c10819e.m20178g(C8292b1.f34926V1, c10823g));
                            z9 = z12;
                            break;
                        case 248:
                            if ((i12 & 16384) != 16384) {
                                this.f35111k2 = new ArrayList();
                                i12 |= 16384;
                            }
                            this.f35111k2.add(Integer.valueOf(c10819e.m20177f()));
                            z9 = z12;
                            break;
                        case LlmServiceConst.Error.Code.DEVICE_EXCEED_RATE_LIMIT /* 250 */:
                            i14 = 2097152;
                            int iM20175d2 = c10819e.m20175d(c10819e.m20182k());
                            if ((i12 & 16384) != 16384 && c10819e.m20173b() > 0) {
                                this.f35111k2 = new ArrayList();
                                i12 |= 16384;
                            }
                            while (c10819e.m20173b() > 0) {
                                i11 = i13;
                                try {
                                    try {
                                        this.f35111k2.add(Integer.valueOf(c10819e.m20177f()));
                                        i13 = i11;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if ((i12 & 32) == 32) {
                                            this.f35096L = Collections.unmodifiableList(this.f35096L);
                                        }
                                        if ((i12 & 256) == 256) {
                                            this.f35100X = Collections.unmodifiableList(this.f35100X);
                                        }
                                        if ((i12 & 512) == 512) {
                                            this.f35101Y = Collections.unmodifiableList(this.f35101Y);
                                        }
                                        if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_LINK) == 65536) {
                                            this.f35113m2 = Collections.unmodifiableList(this.f35113m2);
                                        }
                                        if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) == 131072) {
                                            this.f35114n2 = Collections.unmodifiableList(this.f35114n2);
                                        }
                                        if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) == 262144) {
                                            this.f35115o2 = Collections.unmodifiableList(this.f35115o2);
                                        }
                                        if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 1024) {
                                            this.f35099V1 = Collections.unmodifiableList(this.f35099V1);
                                        }
                                        if ((i12 & 16384) == 16384) {
                                            this.f35111k2 = Collections.unmodifiableList(this.f35111k2);
                                        }
                                        if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) == 32768) {
                                            this.f35112l2 = Collections.unmodifiableList(this.f35112l2);
                                        }
                                        if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_PLOT) == 524288) {
                                            this.f35116p2 = Collections.unmodifiableList(this.f35116p2);
                                        }
                                        if ((i12 & i11) == i11) {
                                            this.f35117q2 = Collections.unmodifiableList(this.f35117q2);
                                        }
                                        if ((i12 & i14) == i14) {
                                            this.f35118r2 = Collections.unmodifiableList(this.f35118r2);
                                        }
                                        try {
                                            c1192cM2871p.m2880l();
                                            break;
                                        } catch (IOException unused) {
                                        } finally {
                                            this.f35103b = c10815cM20156q.m20154e();
                                        }
                                        m20215n();
                                        throw th;
                                    }
                                } catch (C10843t e2) {
                                    e = e2;
                                    e.m20223a(this);
                                    throw e;
                                } catch (IOException e11) {
                                    e = e11;
                                    C10843t c10843t = new C10843t(e.getMessage());
                                    c10843t.m20223a(this);
                                    throw c10843t;
                                }
                            }
                            c10819e.m20174c(iM20175d2);
                            z9 = z12;
                            break;
                        case 258:
                            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 32768) {
                                this.f35112l2 = new ArrayList();
                                i12 |= SpenSettingSelectionInfo.FIND_TYPE_VIDEO;
                            }
                            this.f35112l2.add(c10819e.m20178g(C8317l.f35159H, c10823g));
                            z9 = z12;
                            break;
                        case 266:
                            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_PLOT) != 524288) {
                                this.f35116p2 = new ArrayList();
                                i12 |= SpenSettingSelectionInfo.FIND_TYPE_PLOT;
                            }
                            this.f35116p2.add(c10819e.m20178g(C8308h.f35028H, c10823g));
                            z9 = z12;
                            break;
                        case 274:
                            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_MATH) != 1048576) {
                                this.f35117q2 = new ArrayList();
                                i12 |= SpenSettingSelectionInfo.FIND_TYPE_MATH;
                            }
                            this.f35117q2.add(c10819e.m20178g(C8308h.f35028H, c10823g));
                            z9 = z12;
                            break;
                        case 282:
                            if ((i12 & 2097152) != 2097152) {
                                this.f35118r2 = new ArrayList();
                                i12 |= 2097152;
                            }
                            try {
                                try {
                                    this.f35118r2.add(c10819e.m20178g(C8308h.f35028H, c10823g));
                                    z9 = z12;
                                } catch (C10843t e12) {
                                    e = e12;
                                    e.m20223a(this);
                                    throw e;
                                } catch (IOException e13) {
                                    e = e13;
                                    C10843t c10843t2 = new C10843t(e.getMessage());
                                    c10843t2.m20223a(this);
                                    throw c10843t2;
                                } catch (Throwable th3) {
                                    th = th3;
                                    i11 = 1048576;
                                    if ((i12 & 32) == 32) {
                                        this.f35096L = Collections.unmodifiableList(this.f35096L);
                                    }
                                    if ((i12 & 256) == 256) {
                                        this.f35100X = Collections.unmodifiableList(this.f35100X);
                                    }
                                    if ((i12 & 512) == 512) {
                                        this.f35101Y = Collections.unmodifiableList(this.f35101Y);
                                    }
                                    if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_LINK) == 65536) {
                                        this.f35113m2 = Collections.unmodifiableList(this.f35113m2);
                                    }
                                    if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) == 131072) {
                                        this.f35114n2 = Collections.unmodifiableList(this.f35114n2);
                                    }
                                    if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) == 262144) {
                                        this.f35115o2 = Collections.unmodifiableList(this.f35115o2);
                                    }
                                    if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 1024) {
                                        this.f35099V1 = Collections.unmodifiableList(this.f35099V1);
                                    }
                                    if ((i12 & 16384) == 16384) {
                                        this.f35111k2 = Collections.unmodifiableList(this.f35111k2);
                                    }
                                    if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) == 32768) {
                                        this.f35112l2 = Collections.unmodifiableList(this.f35112l2);
                                    }
                                    if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_PLOT) == 524288) {
                                        this.f35116p2 = Collections.unmodifiableList(this.f35116p2);
                                    }
                                    if ((i12 & i11) == i11) {
                                        this.f35117q2 = Collections.unmodifiableList(this.f35117q2);
                                    }
                                    if ((i12 & i14) == i14) {
                                        this.f35118r2 = Collections.unmodifiableList(this.f35118r2);
                                    }
                                    c1192cM2871p.m2880l();
                                    m20215n();
                                    throw th;
                                }
                            } catch (C10843t e14) {
                                e = e14;
                            } catch (IOException e15) {
                                e = e15;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                            break;
                        default:
                            if (!m20216o(c10819e, c1192cM2871p, c10823g, iM20185n)) {
                                z11 = z12;
                            }
                            z9 = z12;
                            break;
                    }
                } catch (C10843t e16) {
                    e = e16;
                } catch (IOException e17) {
                    e = e17;
                } catch (Throwable th5) {
                    th = th5;
                    i11 = 1048576;
                    i14 = 2097152;
                }
            } else {
                if ((i12 & 32) == 32) {
                    this.f35096L = Collections.unmodifiableList(this.f35096L);
                }
                if ((i12 & 256) == 256) {
                    this.f35100X = Collections.unmodifiableList(this.f35100X);
                }
                if ((i12 & 512) == 512) {
                    this.f35101Y = Collections.unmodifiableList(this.f35101Y);
                }
                if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_LINK) == 65536) {
                    this.f35113m2 = Collections.unmodifiableList(this.f35113m2);
                }
                if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) == 131072) {
                    this.f35114n2 = Collections.unmodifiableList(this.f35114n2);
                }
                if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) == 262144) {
                    this.f35115o2 = Collections.unmodifiableList(this.f35115o2);
                }
                if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 1024) {
                    this.f35099V1 = Collections.unmodifiableList(this.f35099V1);
                }
                if ((i12 & 16384) == 16384) {
                    this.f35111k2 = Collections.unmodifiableList(this.f35111k2);
                }
                if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) == 32768) {
                    this.f35112l2 = Collections.unmodifiableList(this.f35112l2);
                }
                if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_PLOT) == 524288) {
                    this.f35116p2 = Collections.unmodifiableList(this.f35116p2);
                }
                if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_MATH) == 1048576) {
                    this.f35117q2 = Collections.unmodifiableList(this.f35117q2);
                }
                if ((i12 & 2097152) == 2097152) {
                    this.f35118r2 = Collections.unmodifiableList(this.f35118r2);
                }
                try {
                    c1192cM2871p.m2880l();
                } catch (IOException unused2) {
                } finally {
                    this.f35103b = c10815cM20156q.m20154e();
                }
                m20215n();
                return;
            }
        }
    }
}
