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

/* JADX INFO: renamed from: pw.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8291b0 extends AbstractC10835m {

    /* JADX INFO: renamed from: q2 */
    public static final C8291b0 f34901q2;

    /* JADX INFO: renamed from: r2 */
    public static final C8287a f34902r2 = new C8287a(10);

    /* JADX INFO: renamed from: H */
    public int f34903H;

    /* JADX INFO: renamed from: L */
    public List f34904L;

    /* JADX INFO: renamed from: M */
    public C8334t0 f34905M;

    /* JADX INFO: renamed from: Q */
    public int f34906Q;

    /* JADX INFO: renamed from: V1 */
    public List f34907V1;

    /* JADX INFO: renamed from: X */
    public List f34908X;

    /* JADX INFO: renamed from: Y */
    public List f34909Y;

    /* JADX INFO: renamed from: Z */
    public int f34910Z;

    /* JADX INFO: renamed from: b */
    public final AbstractC10817d f34911b;

    /* JADX INFO: renamed from: c */
    public int f34912c;

    /* JADX INFO: renamed from: d */
    public int f34913d;

    /* JADX INFO: renamed from: e */
    public int f34914e;

    /* JADX INFO: renamed from: f */
    public int f34915f;

    /* JADX INFO: renamed from: h2 */
    public List f34916h2;

    /* JADX INFO: renamed from: i2 */
    public C8346z0 f34917i2;

    /* JADX INFO: renamed from: j2 */
    public List f34918j2;

    /* JADX INFO: renamed from: k2 */
    public C8325p f34919k2;

    /* JADX INFO: renamed from: l2 */
    public List f34920l2;

    /* JADX INFO: renamed from: m2 */
    public List f34921m2;

    /* JADX INFO: renamed from: n2 */
    public List f34922n2;

    /* JADX INFO: renamed from: o2 */
    public byte f34923o2;

    /* JADX INFO: renamed from: p2 */
    public int f34924p2;

    /* JADX INFO: renamed from: s */
    public C8334t0 f34925s;

    static {
        C8291b0 c8291b0 = new C8291b0();
        f34901q2 = c8291b0;
        c8291b0.m17396q();
    }

    public C8291b0(C8288a0 c8288a0) {
        super(c8288a0);
        this.f34910Z = -1;
        this.f34923o2 = (byte) -1;
        this.f34924p2 = -1;
        this.f34911b = c8288a0.f43155a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: a */
    public final AbstractC10811a mo17390a() {
        return f34901q2;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f34923o2;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        int i11 = this.f34912c;
        if ((i11 & 4) != 4) {
            this.f34923o2 = (byte) 0;
            return false;
        }
        if ((i11 & 8) == 8 && !this.f34925s.mo17391b()) {
            this.f34923o2 = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < this.f34904L.size(); i12++) {
            if (!((C8344y0) this.f34904L.get(i12)).mo17391b()) {
                this.f34923o2 = (byte) 0;
                return false;
            }
        }
        if ((this.f34912c & 32) == 32 && !this.f34905M.mo17391b()) {
            this.f34923o2 = (byte) 0;
            return false;
        }
        for (int i13 = 0; i13 < this.f34908X.size(); i13++) {
            if (!((C8334t0) this.f34908X.get(i13)).mo17391b()) {
                this.f34923o2 = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < this.f34907V1.size(); i14++) {
            if (!((C8292b1) this.f34907V1.get(i14)).mo17391b()) {
                this.f34923o2 = (byte) 0;
                return false;
            }
        }
        for (int i15 = 0; i15 < this.f34916h2.size(); i15++) {
            if (!((C8292b1) this.f34916h2.get(i15)).mo17391b()) {
                this.f34923o2 = (byte) 0;
                return false;
            }
        }
        if ((this.f34912c & 128) == 128 && !this.f34917i2.mo17391b()) {
            this.f34923o2 = (byte) 0;
            return false;
        }
        if ((this.f34912c & 256) == 256 && !this.f34919k2.mo17391b()) {
            this.f34923o2 = (byte) 0;
            return false;
        }
        for (int i16 = 0; i16 < this.f34920l2.size(); i16++) {
            if (!((C8317l) this.f34920l2.get(i16)).mo17391b()) {
                this.f34923o2 = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < this.f34921m2.size(); i17++) {
            if (!((C8308h) this.f34921m2.get(i17)).mo17391b()) {
                this.f34923o2 = (byte) 0;
                return false;
            }
        }
        for (int i18 = 0; i18 < this.f34922n2.size(); i18++) {
            if (!((C8308h) this.f34922n2.get(i18)).mo17391b()) {
                this.f34923o2 = (byte) 0;
                return false;
            }
        }
        if (m20211i()) {
            this.f34923o2 = (byte) 1;
            return true;
        }
        this.f34923o2 = (byte) 0;
        return false;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f34924p2;
        if (i11 != -1) {
            return i11;
        }
        int iM2864c = (this.f34912c & 2) == 2 ? C1192c.m2864c(1, this.f34914e) : 0;
        if ((this.f34912c & 4) == 4) {
            iM2864c += C1192c.m2864c(2, this.f34915f);
        }
        if ((this.f34912c & 8) == 8) {
            iM2864c += C1192c.m2866e(3, this.f34925s);
        }
        for (int i12 = 0; i12 < this.f34904L.size(); i12++) {
            iM2864c += C1192c.m2866e(4, (AbstractC10811a) this.f34904L.get(i12));
        }
        if ((this.f34912c & 32) == 32) {
            iM2864c += C1192c.m2866e(5, this.f34905M);
        }
        for (int i13 = 0; i13 < this.f34916h2.size(); i13++) {
            iM2864c += C1192c.m2866e(6, (AbstractC10811a) this.f34916h2.get(i13));
        }
        if ((this.f34912c & 16) == 16) {
            iM2864c += C1192c.m2864c(7, this.f34903H);
        }
        if ((this.f34912c & 64) == 64) {
            iM2864c += C1192c.m2864c(8, this.f34906Q);
        }
        if ((this.f34912c & 1) == 1) {
            iM2864c += C1192c.m2864c(9, this.f34913d);
        }
        for (int i14 = 0; i14 < this.f34908X.size(); i14++) {
            iM2864c += C1192c.m2866e(10, (AbstractC10811a) this.f34908X.get(i14));
        }
        int iM2865d = 0;
        for (int i15 = 0; i15 < this.f34909Y.size(); i15++) {
            iM2865d += C1192c.m2865d(((Integer) this.f34909Y.get(i15)).intValue());
        }
        int iM2866e = iM2864c + iM2865d;
        if (!this.f34909Y.isEmpty()) {
            iM2866e = iM2866e + 1 + C1192c.m2865d(iM2865d);
        }
        this.f34910Z = iM2865d;
        for (int i16 = 0; i16 < this.f34921m2.size(); i16++) {
            iM2866e += C1192c.m2866e(12, (AbstractC10811a) this.f34921m2.get(i16));
        }
        for (int i17 = 0; i17 < this.f34907V1.size(); i17++) {
            iM2866e += C1192c.m2866e(13, (AbstractC10811a) this.f34907V1.get(i17));
        }
        if ((this.f34912c & 128) == 128) {
            iM2866e += C1192c.m2866e(30, this.f34917i2);
        }
        int iM2865d2 = 0;
        for (int i18 = 0; i18 < this.f34918j2.size(); i18++) {
            iM2865d2 += C1192c.m2865d(((Integer) this.f34918j2.get(i18)).intValue());
        }
        int size = (this.f34918j2.size() * 2) + iM2866e + iM2865d2;
        if ((this.f34912c & 256) == 256) {
            size += C1192c.m2866e(32, this.f34919k2);
        }
        for (int i19 = 0; i19 < this.f34920l2.size(); i19++) {
            size += C1192c.m2866e(33, (AbstractC10811a) this.f34920l2.get(i19));
        }
        for (int i21 = 0; i21 < this.f34922n2.size(); i21++) {
            size += C1192c.m2866e(34, (AbstractC10811a) this.f34922n2.get(i21));
        }
        int size2 = this.f34911b.size() + m20212j() + size;
        this.f34924p2 = size2;
        return size2;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return C8288a0.m17377i();
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8288a0 c8288a0M17377i = C8288a0.m17377i();
        c8288a0M17377i.m17382k(this);
        return c8288a0M17377i;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        C2023w5 c2023w5 = new C2023w5(this);
        if ((this.f34912c & 2) == 2) {
            c1192c.m2887t(1, this.f34914e);
        }
        if ((this.f34912c & 4) == 4) {
            c1192c.m2887t(2, this.f34915f);
        }
        if ((this.f34912c & 8) == 8) {
            c1192c.m2889v(3, this.f34925s);
        }
        for (int i11 = 0; i11 < this.f34904L.size(); i11++) {
            c1192c.m2889v(4, (AbstractC10811a) this.f34904L.get(i11));
        }
        if ((this.f34912c & 32) == 32) {
            c1192c.m2889v(5, this.f34905M);
        }
        for (int i12 = 0; i12 < this.f34916h2.size(); i12++) {
            c1192c.m2889v(6, (AbstractC10811a) this.f34916h2.get(i12));
        }
        if ((this.f34912c & 16) == 16) {
            c1192c.m2887t(7, this.f34903H);
        }
        if ((this.f34912c & 64) == 64) {
            c1192c.m2887t(8, this.f34906Q);
        }
        if ((this.f34912c & 1) == 1) {
            c1192c.m2887t(9, this.f34913d);
        }
        for (int i13 = 0; i13 < this.f34908X.size(); i13++) {
            c1192c.m2889v(10, (AbstractC10811a) this.f34908X.get(i13));
        }
        if (this.f34909Y.size() > 0) {
            c1192c.m2874C(90);
            c1192c.m2874C(this.f34910Z);
        }
        for (int i14 = 0; i14 < this.f34909Y.size(); i14++) {
            c1192c.m2888u(((Integer) this.f34909Y.get(i14)).intValue());
        }
        for (int i15 = 0; i15 < this.f34921m2.size(); i15++) {
            c1192c.m2889v(12, (AbstractC10811a) this.f34921m2.get(i15));
        }
        for (int i16 = 0; i16 < this.f34907V1.size(); i16++) {
            c1192c.m2889v(13, (AbstractC10811a) this.f34907V1.get(i16));
        }
        if ((this.f34912c & 128) == 128) {
            c1192c.m2889v(30, this.f34917i2);
        }
        for (int i17 = 0; i17 < this.f34918j2.size(); i17++) {
            c1192c.m2887t(31, ((Integer) this.f34918j2.get(i17)).intValue());
        }
        if ((this.f34912c & 256) == 256) {
            c1192c.m2889v(32, this.f34919k2);
        }
        for (int i18 = 0; i18 < this.f34920l2.size(); i18++) {
            c1192c.m2889v(33, (AbstractC10811a) this.f34920l2.get(i18));
        }
        for (int i19 = 0; i19 < this.f34922n2.size(); i19++) {
            c1192c.m2889v(34, (AbstractC10811a) this.f34922n2.get(i19));
        }
        c2023w5.m4721b(19000, c1192c);
        c1192c.m2892y(this.f34911b);
    }

    /* JADX INFO: renamed from: q */
    public final void m17396q() {
        this.f34913d = 6;
        this.f34914e = 6;
        this.f34915f = 0;
        C8334t0 c8334t0 = C8334t0.f35250l2;
        this.f34925s = c8334t0;
        this.f34903H = 0;
        List list = Collections.EMPTY_LIST;
        this.f34904L = list;
        this.f34905M = c8334t0;
        this.f34906Q = 0;
        this.f34908X = list;
        this.f34909Y = list;
        this.f34907V1 = list;
        this.f34916h2 = list;
        this.f34917i2 = C8346z0.f35362s;
        this.f34918j2 = list;
        this.f34919k2 = C8325p.f35208e;
        this.f34920l2 = list;
        this.f34921m2 = list;
        this.f34922n2 = list;
    }

    public C8291b0() {
        this.f34910Z = -1;
        this.f34923o2 = (byte) -1;
        this.f34924p2 = -1;
        this.f34911b = AbstractC10817d.f43128a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0045  */
    /* JADX WARN: Code duplicated, block: B:134:0x0336  */
    /* JADX WARN: Code duplicated, block: B:137:0x0342  */
    /* JADX WARN: Code duplicated, block: B:140:0x034e  */
    /* JADX WARN: Code duplicated, block: B:143:0x035a  */
    /* JADX WARN: Code duplicated, block: B:146:0x0366  */
    /* JADX WARN: Code duplicated, block: B:149:0x0372  */
    /* JADX WARN: Code duplicated, block: B:152:0x037e  */
    /* JADX WARN: Code duplicated, block: B:155:0x038c  */
    /* JADX WARN: Code duplicated, block: B:158:0x039a  */
    /* JADX WARN: Multi-variable type inference failed */
    public C8291b0(C10819e c10819e, C10823g c10823g) throws Throwable {
        int i11;
        this.f34910Z = -1;
        this.f34923o2 = (byte) -1;
        this.f34924p2 = -1;
        m17396q();
        C10815c c10815c = new C10815c();
        boolean z9 = true;
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        boolean z11 = false;
        int i12 = 0;
        while (true) {
            int i13 = SpenSettingSelectionInfo.FIND_TYPE_VIDEO;
            int i14 = SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH;
            boolean z12 = z9;
            if (!z11) {
                try {
                    int iM20185n = c10819e.m20185n();
                    Cloneable cloneableM17455s = null;
                    switch (iM20185n) {
                        case 0:
                            z11 = z12;
                            z9 = z12;
                            break;
                        case 8:
                            this.f34912c |= 2;
                            this.f34914e = c10819e.m20182k();
                            z9 = z12;
                            break;
                        case 16:
                            this.f34912c |= 4;
                            this.f34915f = c10819e.m20182k();
                            z9 = z12;
                            break;
                        case 26:
                            if ((this.f34912c & 8) == 8) {
                                C8334t0 c8334t0 = this.f34925s;
                                c8334t0.getClass();
                                cloneableM17455s = C8334t0.m17455s(c8334t0);
                            }
                            C8332s0 c8332s0 = cloneableM17455s;
                            C8334t0 c8334t1 = (C8334t0) c10819e.m20178g(C8334t0.f35251m2, c10823g);
                            this.f34925s = c8334t1;
                            if (c8332s0 != 0) {
                                c8332s0.m17454k(c8334t1);
                                this.f34925s = c8332s0.m17453g();
                            }
                            this.f34912c |= 8;
                            z9 = z12;
                            break;
                        case 34:
                            if ((i12 & 32) != 32) {
                                this.f34904L = new ArrayList();
                                i12 |= 32;
                            }
                            this.f34904L.add(c10819e.m20178g(C8344y0.f35336Z, c10823g));
                            z9 = z12;
                            break;
                        case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                            if ((this.f34912c & 32) == 32) {
                                C8334t0 c8334t2 = this.f34905M;
                                c8334t2.getClass();
                                cloneableM17455s = C8334t0.m17455s(c8334t2);
                            }
                            C8332s0 c8332s1 = cloneableM17455s;
                            C8334t0 c8334t3 = (C8334t0) c10819e.m20178g(C8334t0.f35251m2, c10823g);
                            this.f34905M = c8334t3;
                            if (c8332s1 != 0) {
                                c8332s1.m17454k(c8334t3);
                                this.f34905M = c8332s1.m17453g();
                            }
                            this.f34912c |= 32;
                            z9 = z12;
                            break;
                        case MOCRLang.CYRILLIC /* 50 */:
                            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 2048) {
                                this.f34916h2 = new ArrayList();
                                i12 |= SpenSettingSelectionInfo.FIND_TYPE_TABLE;
                            }
                            this.f34916h2.add(c10819e.m20178g(C8292b1.f34926V1, c10823g));
                            z9 = z12;
                            break;
                        case 56:
                            this.f34912c |= 16;
                            this.f34903H = c10819e.m20182k();
                            z9 = z12;
                            break;
                        case 64:
                            this.f34912c |= 64;
                            this.f34906Q = c10819e.m20182k();
                            z9 = z12;
                            break;
                        case Configuration.ScreenAiEngineConfiguration.TABLESOLUTION_FIELD_NUMBER /* 72 */:
                            this.f34912c |= 1;
                            this.f34913d = c10819e.m20182k();
                            z9 = z12;
                            break;
                        case 82:
                            if ((i12 & 256) != 256) {
                                this.f34908X = new ArrayList();
                                i12 |= 256;
                            }
                            this.f34908X.add(c10819e.m20178g(C8334t0.f35251m2, c10823g));
                            z9 = z12;
                            break;
                        case 88:
                            if ((i12 & 512) != 512) {
                                this.f34909Y = new ArrayList();
                                i12 |= 512;
                            }
                            this.f34909Y.add(Integer.valueOf(c10819e.m20182k()));
                            z9 = z12;
                            break;
                        case MOCRLang.DEVANAGARI /* 90 */:
                            int iM20175d = c10819e.m20175d(c10819e.m20182k());
                            if ((i12 & 512) != 512 && c10819e.m20173b() > 0) {
                                this.f34909Y = new ArrayList();
                                i12 |= 512;
                            }
                            while (c10819e.m20173b() > 0) {
                                this.f34909Y.add(Integer.valueOf(c10819e.m20182k()));
                            }
                            c10819e.m20174c(iM20175d);
                            z9 = z12;
                            break;
                        case 98:
                            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 65536) {
                                this.f34921m2 = new ArrayList();
                                i12 |= SpenSettingSelectionInfo.FIND_TYPE_LINK;
                            }
                            this.f34921m2.add(c10819e.m20178g(C8308h.f35028H, c10823g));
                            z9 = z12;
                            break;
                        case 106:
                            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 1024) {
                                this.f34907V1 = new ArrayList();
                                i12 |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
                            }
                            this.f34907V1.add(c10819e.m20178g(C8292b1.f34926V1, c10823g));
                            z9 = z12;
                            break;
                        case 242:
                            if ((this.f34912c & 128) == 128) {
                                C8346z0 c8346z0 = this.f34917i2;
                                c8346z0.getClass();
                                cloneableM17455s = C8346z0.m17470i(c8346z0);
                            }
                            C8305g c8305g = cloneableM17455s;
                            C8346z0 c8346z1 = (C8346z0) c10819e.m20178g(C8346z0.f35361H, c10823g);
                            this.f34917i2 = c8346z1;
                            if (c8305g != 0) {
                                c8305g.m17415m(c8346z1);
                                this.f34917i2 = c8305g.m17413g();
                            }
                            this.f34912c |= 128;
                            z9 = z12;
                            break;
                        case 248:
                            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 8192) {
                                this.f34918j2 = new ArrayList();
                                i12 |= SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                            }
                            this.f34918j2.add(Integer.valueOf(c10819e.m20182k()));
                            z9 = z12;
                            break;
                        case LlmServiceConst.Error.Code.DEVICE_EXCEED_RATE_LIMIT /* 250 */:
                            i14 = 131072;
                            int iM20175d2 = c10819e.m20175d(c10819e.m20182k());
                            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 8192 && c10819e.m20173b() > 0) {
                                this.f34918j2 = new ArrayList();
                                i12 |= SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                            }
                            while (c10819e.m20173b() > 0) {
                                i11 = i13;
                                try {
                                    try {
                                        this.f34918j2.add(Integer.valueOf(c10819e.m20182k()));
                                        i13 = i11;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if ((i12 & 32) == 32) {
                                            this.f34904L = Collections.unmodifiableList(this.f34904L);
                                        }
                                        if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) == 2048) {
                                            this.f34916h2 = Collections.unmodifiableList(this.f34916h2);
                                        }
                                        if ((i12 & 256) == 256) {
                                            this.f34908X = Collections.unmodifiableList(this.f34908X);
                                        }
                                        if ((i12 & 512) == 512) {
                                            this.f34909Y = Collections.unmodifiableList(this.f34909Y);
                                        }
                                        if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_LINK) == 65536) {
                                            this.f34921m2 = Collections.unmodifiableList(this.f34921m2);
                                        }
                                        if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 1024) {
                                            this.f34907V1 = Collections.unmodifiableList(this.f34907V1);
                                        }
                                        if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) == 8192) {
                                            this.f34918j2 = Collections.unmodifiableList(this.f34918j2);
                                        }
                                        if ((i12 & i11) == i11) {
                                            this.f34920l2 = Collections.unmodifiableList(this.f34920l2);
                                        }
                                        if ((i12 & i14) == i14) {
                                            this.f34922n2 = Collections.unmodifiableList(this.f34922n2);
                                        }
                                        try {
                                            c1192cM2871p.m2880l();
                                            break;
                                        } catch (IOException unused) {
                                        } finally {
                                            this.f34911b = c10815c.m20154e();
                                        }
                                        m20215n();
                                        throw th;
                                    }
                                } catch (C10843t e2) {
                                    e = e2;
                                    e.f43168a = this;
                                    throw e;
                                } catch (IOException e11) {
                                    e = e11;
                                    C10843t c10843t = new C10843t(e.getMessage());
                                    c10843t.f43168a = this;
                                    throw c10843t;
                                }
                            }
                            c10819e.m20174c(iM20175d2);
                            z9 = z12;
                            break;
                        case 258:
                            C8323o c8323oM17442i = (this.f34912c & 256) == 256 ? this.f34919k2.m17442i() : null;
                            C8325p c8325p = (C8325p) c10819e.m20178g(C8325p.f35209f, c10823g);
                            this.f34919k2 = c8325p;
                            if (c8323oM17442i != 0) {
                                c8323oM17442i.m17438m(c8325p);
                                this.f34919k2 = c8323oM17442i.m17434f();
                            }
                            this.f34912c |= 256;
                            z9 = z12;
                            break;
                        case 266:
                            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 32768) {
                                this.f34920l2 = new ArrayList();
                                i12 |= SpenSettingSelectionInfo.FIND_TYPE_VIDEO;
                            }
                            this.f34920l2.add(c10819e.m20178g(C8317l.f35159H, c10823g));
                            z9 = z12;
                            break;
                        case 274:
                            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 131072) {
                                this.f34922n2 = new ArrayList();
                                i12 |= SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH;
                            }
                            try {
                                try {
                                    this.f34922n2.add(c10819e.m20178g(C8308h.f35028H, c10823g));
                                    z9 = z12;
                                } catch (C10843t e12) {
                                    e = e12;
                                    e.f43168a = this;
                                    throw e;
                                } catch (IOException e13) {
                                    e = e13;
                                    C10843t c10843t2 = new C10843t(e.getMessage());
                                    c10843t2.f43168a = this;
                                    throw c10843t2;
                                } catch (Throwable th3) {
                                    th = th3;
                                    i11 = 32768;
                                    if ((i12 & 32) == 32) {
                                        this.f34904L = Collections.unmodifiableList(this.f34904L);
                                    }
                                    if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) == 2048) {
                                        this.f34916h2 = Collections.unmodifiableList(this.f34916h2);
                                    }
                                    if ((i12 & 256) == 256) {
                                        this.f34908X = Collections.unmodifiableList(this.f34908X);
                                    }
                                    if ((i12 & 512) == 512) {
                                        this.f34909Y = Collections.unmodifiableList(this.f34909Y);
                                    }
                                    if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_LINK) == 65536) {
                                        this.f34921m2 = Collections.unmodifiableList(this.f34921m2);
                                    }
                                    if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 1024) {
                                        this.f34907V1 = Collections.unmodifiableList(this.f34907V1);
                                    }
                                    if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) == 8192) {
                                        this.f34918j2 = Collections.unmodifiableList(this.f34918j2);
                                    }
                                    if ((i12 & i11) == i11) {
                                        this.f34920l2 = Collections.unmodifiableList(this.f34920l2);
                                    }
                                    if ((i12 & i14) == i14) {
                                        this.f34922n2 = Collections.unmodifiableList(this.f34922n2);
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
                    i11 = 32768;
                    i14 = 131072;
                }
            } else {
                if ((i12 & 32) == 32) {
                    this.f34904L = Collections.unmodifiableList(this.f34904L);
                }
                if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) == 2048) {
                    this.f34916h2 = Collections.unmodifiableList(this.f34916h2);
                }
                if ((i12 & 256) == 256) {
                    this.f34908X = Collections.unmodifiableList(this.f34908X);
                }
                if ((i12 & 512) == 512) {
                    this.f34909Y = Collections.unmodifiableList(this.f34909Y);
                }
                if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_LINK) == 65536) {
                    this.f34921m2 = Collections.unmodifiableList(this.f34921m2);
                }
                if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 1024) {
                    this.f34907V1 = Collections.unmodifiableList(this.f34907V1);
                }
                if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) == 8192) {
                    this.f34918j2 = Collections.unmodifiableList(this.f34918j2);
                }
                if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) == 32768) {
                    this.f34920l2 = Collections.unmodifiableList(this.f34920l2);
                }
                if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) == 131072) {
                    this.f34922n2 = Collections.unmodifiableList(this.f34922n2);
                }
                try {
                    c1192cM2871p.m2880l();
                } catch (IOException unused2) {
                } finally {
                    this.f34911b = c10815c.m20154e();
                }
                m20215n();
                return;
            }
        }
    }
}
