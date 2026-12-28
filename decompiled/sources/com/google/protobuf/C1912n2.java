package com.google.protobuf;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.n2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1912n2 extends AbstractC1999u5 {

    /* JADX INFO: renamed from: H */
    public Serializable f7836H;

    /* JADX INFO: renamed from: L */
    public boolean f7837L;

    /* JADX INFO: renamed from: M */
    public boolean f7838M;

    /* JADX INFO: renamed from: Q */
    public boolean f7839Q;

    /* JADX INFO: renamed from: V1 */
    public boolean f7840V1;

    /* JADX INFO: renamed from: X */
    public int f7841X;

    /* JADX INFO: renamed from: Y */
    public Serializable f7842Y;

    /* JADX INFO: renamed from: Z */
    public boolean f7843Z;

    /* JADX INFO: renamed from: f */
    public int f7844f;

    /* JADX INFO: renamed from: h2 */
    public boolean f7845h2;

    /* JADX INFO: renamed from: i2 */
    public boolean f7846i2;

    /* JADX INFO: renamed from: j2 */
    public boolean f7847j2;

    /* JADX INFO: renamed from: k2 */
    public Serializable f7848k2;

    /* JADX INFO: renamed from: l2 */
    public Serializable f7849l2;

    /* JADX INFO: renamed from: m2 */
    public Serializable f7850m2;

    /* JADX INFO: renamed from: n2 */
    public Serializable f7851n2;

    /* JADX INFO: renamed from: o2 */
    public Serializable f7852o2;

    /* JADX INFO: renamed from: p2 */
    public Serializable f7853p2;

    /* JADX INFO: renamed from: q2 */
    public Serializable f7854q2;

    /* JADX INFO: renamed from: r2 */
    public C1875k1 f7855r2;

    /* JADX INFO: renamed from: s */
    public Serializable f7856s;

    /* JADX INFO: renamed from: s2 */
    public C1859i9 f7857s2;

    /* JADX INFO: renamed from: t2 */
    public List f7858t2;

    public C1912n2() {
        super(null);
        this.f7856s = "";
        this.f7836H = "";
        this.f7841X = 1;
        this.f7842Y = "";
        this.f7847j2 = true;
        this.f7848k2 = "";
        this.f7849l2 = "";
        this.f7850m2 = "";
        this.f7851n2 = "";
        this.f7852o2 = "";
        this.f7853p2 = "";
        this.f7854q2 = "";
        this.f7858t2 = Collections.EMPTY_LIST;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1936p2) {
            m4323k0((C1936p2) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4324l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4324l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1936p2) {
            m4323k0((C1936p2) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8255B;
        c1856i6.mo4132c(C1936p2.class, C1912n2.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1936p2.f7922s2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    /* JADX WARN: Code duplicated, block: B:19:0x0038 A[LOOP:0: B:14:0x0021->B:19:0x0038, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0042 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0041 A[SYNTHETIC] */
    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        int i11;
        C1875k1 c1875k1;
        if ((this.f7844f & SpenSettingSelectionInfo.FIND_TYPE_PLOT) == 0) {
            for (i11 = 0; i11 < this.f7858t2.size(); i11++) {
                if (!((C2033x3) this.f7858t2.get(i11)).mo3882b()) {
                }
            }
            if (!m4665e0()) {
                return true;
            }
        } else {
            C1859i9 c1859i9 = this.f7857s2;
            if (c1859i9 == null) {
                c1875k1 = this.f7855r2;
                if (c1875k1 == null) {
                    c1875k1 = C1875k1.f7694X;
                }
            } else {
                c1875k1 = (C1875k1) c1859i9.m4138g();
            }
            if (c1875k1.mo3882b()) {
                while (i11 < this.f7858t2.size()) {
                    if (!((C2033x3) this.f7858t2.get(i11)).mo3882b()) {
                    }
                }
                if (!m4665e0()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C1936p2 c1936p2Mo3894t = mo3894t();
        if (c1936p2Mo3894t.mo3882b()) {
            return c1936p2Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1936p2Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC2045y3.f8254A;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final C1936p2 mo3894t() {
        C1936p2 c1936p2 = new C1936p2(this);
        c1936p2.f7933e = "";
        c1936p2.f7934f = "";
        int i11 = 0;
        c1936p2.f7946s = false;
        c1936p2.f7924H = false;
        c1936p2.f7925L = false;
        c1936p2.f7926M = 1;
        c1936p2.f7927Q = "";
        c1936p2.f7929X = false;
        c1936p2.f7930Y = false;
        c1936p2.f7931Z = false;
        c1936p2.f7928V1 = false;
        c1936p2.f7935h2 = true;
        c1936p2.f7936i2 = "";
        c1936p2.f7937j2 = "";
        c1936p2.f7938k2 = "";
        c1936p2.f7939l2 = "";
        c1936p2.f7940m2 = "";
        c1936p2.f7941n2 = "";
        c1936p2.f7942o2 = "";
        c1936p2.f7945r2 = (byte) -1;
        if ((this.f7844f & SpenSettingSelectionInfo.FIND_TYPE_MATH) != 0) {
            this.f7858t2 = Collections.unmodifiableList(this.f7858t2);
            this.f7844f &= -1048577;
        }
        c1936p2.f7944q2 = this.f7858t2;
        int i12 = this.f7844f;
        if (i12 != 0) {
            if ((i12 & 1) != 0) {
                c1936p2.f7933e = this.f7856s;
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                c1936p2.f7934f = this.f7836H;
                i11 |= 2;
            }
            if ((i12 & 4) != 0) {
                c1936p2.f7946s = this.f7837L;
                i11 |= 4;
            }
            if ((i12 & 8) != 0) {
                c1936p2.f7924H = this.f7838M;
                i11 |= 8;
            }
            if ((i12 & 16) != 0) {
                c1936p2.f7925L = this.f7839Q;
                i11 |= 16;
            }
            if ((i12 & 32) != 0) {
                c1936p2.f7926M = this.f7841X;
                i11 |= 32;
            }
            if ((i12 & 64) != 0) {
                c1936p2.f7927Q = this.f7842Y;
                i11 |= 64;
            }
            if ((i12 & 128) != 0) {
                c1936p2.f7929X = this.f7843Z;
                i11 |= 128;
            }
            if ((i12 & 256) != 0) {
                c1936p2.f7930Y = this.f7840V1;
                i11 |= 256;
            }
            if ((i12 & 512) != 0) {
                c1936p2.f7931Z = this.f7845h2;
                i11 |= 512;
            }
            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                c1936p2.f7928V1 = this.f7846i2;
                i11 |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
            }
            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0) {
                c1936p2.f7935h2 = this.f7847j2;
                i11 |= SpenSettingSelectionInfo.FIND_TYPE_TABLE;
            }
            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                c1936p2.f7936i2 = this.f7848k2;
                i11 |= SpenSettingSelectionInfo.FIND_TYPE_WEB;
            }
            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
                c1936p2.f7937j2 = this.f7849l2;
                i11 |= SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
            }
            if ((i12 & 16384) != 0) {
                c1936p2.f7938k2 = this.f7850m2;
                i11 |= 16384;
            }
            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 0) {
                c1936p2.f7939l2 = this.f7851n2;
                i11 |= SpenSettingSelectionInfo.FIND_TYPE_VIDEO;
            }
            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 0) {
                c1936p2.f7940m2 = this.f7852o2;
                i11 |= SpenSettingSelectionInfo.FIND_TYPE_LINK;
            }
            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0) {
                c1936p2.f7941n2 = this.f7853p2;
                i11 |= SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH;
            }
            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0) {
                c1936p2.f7942o2 = this.f7854q2;
                i11 |= SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN;
            }
            if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_PLOT) != 0) {
                C1859i9 c1859i9 = this.f7857s2;
                c1936p2.f7943p2 = c1859i9 == null ? this.f7855r2 : (C1875k1) c1859i9.m4134c();
                i11 |= SpenSettingSelectionInfo.FIND_TYPE_PLOT;
            }
            c1936p2.f7932d |= i11;
        }
        m4633Y();
        return c1936p2;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m4323k0(C1936p2 c1936p2) {
        C1875k1 c1875k1;
        C1875k1 c1875k2;
        if (c1936p2 == C1936p2.f7922s2) {
            return;
        }
        if ((c1936p2.f7932d & 1) != 0) {
            this.f7856s = c1936p2.f7933e;
            this.f7844f |= 1;
            m4634Z();
        }
        if (c1936p2.m4440j0()) {
            this.f7836H = c1936p2.f7934f;
            this.f7844f |= 2;
            m4634Z();
        }
        if (c1936p2.m4439i0()) {
            this.f7837L = c1936p2.f7946s;
            this.f7844f |= 4;
            m4634Z();
        }
        if (c1936p2.m4437g0()) {
            this.f7838M = c1936p2.f7924H;
            this.f7844f |= 8;
            m4634Z();
        }
        if (c1936p2.m4441k0()) {
            this.f7839Q = c1936p2.f7925L;
            this.f7844f |= 16;
            m4634Z();
        }
        if (c1936p2.m4443m0()) {
            EnumC1924o2 enumC1924o2M4398b = EnumC1924o2.m4398b(c1936p2.f7926M);
            if (enumC1924o2M4398b == null) {
                enumC1924o2M4398b = EnumC1924o2.SPEED;
            }
            enumC1924o2M4398b.getClass();
            this.f7844f |= 32;
            this.f7841X = enumC1924o2M4398b.mo3888a();
            m4634Z();
        }
        if (c1936p2.m4436f0()) {
            this.f7842Y = c1936p2.f7927Q;
            this.f7844f |= 64;
            m4634Z();
        }
        if (c1936p2.m4432b0()) {
            this.f7843Z = c1936p2.f7929X;
            this.f7844f |= 128;
            m4634Z();
        }
        if (c1936p2.m4438h0()) {
            this.f7840V1 = c1936p2.f7930Y;
            this.f7844f |= 256;
            m4634Z();
        }
        if (c1936p2.m4447q0()) {
            this.f7845h2 = c1936p2.f7931Z;
            this.f7844f |= 512;
            m4634Z();
        }
        if (c1936p2.m4434d0()) {
            this.f7846i2 = c1936p2.f7928V1;
            this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
            m4634Z();
        }
        if (c1936p2.m4431a0()) {
            this.f7847j2 = c1936p2.f7935h2;
            this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_TABLE;
            m4634Z();
        }
        if (c1936p2.m4442l0()) {
            this.f7848k2 = c1936p2.f7936i2;
            this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_WEB;
            m4634Z();
        }
        if (c1936p2.m4433c0()) {
            this.f7849l2 = c1936p2.f7937j2;
            this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
            m4634Z();
        }
        if (c1936p2.m4449s0()) {
            this.f7850m2 = c1936p2.f7938k2;
            this.f7844f |= 16384;
            m4634Z();
        }
        if (c1936p2.m4444n0()) {
            this.f7851n2 = c1936p2.f7939l2;
            this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_VIDEO;
            m4634Z();
        }
        if (c1936p2.m4446p0()) {
            this.f7852o2 = c1936p2.f7940m2;
            this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_LINK;
            m4634Z();
        }
        if (c1936p2.m4445o0()) {
            this.f7853p2 = c1936p2.f7941n2;
            this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH;
            m4634Z();
        }
        if (c1936p2.m4448r0()) {
            this.f7854q2 = c1936p2.f7942o2;
            this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN;
            m4634Z();
        }
        if (c1936p2.m4435e0()) {
            C1875k1 c1875k1M4421Q = c1936p2.m4421Q();
            C1859i9 c1859i9 = this.f7857s2;
            if (c1859i9 == null) {
                int i11 = this.f7844f;
                if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_PLOT) == 0 || (c1875k1 = this.f7855r2) == null || c1875k1 == (c1875k2 = C1875k1.f7694X)) {
                    this.f7855r2 = c1875k1M4421Q;
                } else {
                    this.f7844f = i11 | SpenSettingSelectionInfo.FIND_TYPE_PLOT;
                    m4634Z();
                    C1859i9 c1859i10 = this.f7857s2;
                    if (c1859i10 == null) {
                        if (c1859i10 == null) {
                            C1875k1 c1875k3 = this.f7855r2;
                            if (c1875k3 != null) {
                                c1875k2 = c1875k3;
                            }
                        } else {
                            c1875k2 = (C1875k1) c1859i10.m4138g();
                        }
                        this.f7857s2 = new C1859i9((AbstractC1880k6) c1875k2, m4631U(), this.f8108c);
                        this.f7855r2 = null;
                    }
                    ((C1791d1) this.f7857s2.m4136e()).m3982l0(c1875k1M4421Q);
                }
            } else {
                c1859i9.m4140i(c1875k1M4421Q);
            }
            if (this.f7855r2 != null) {
                this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_PLOT;
                m4634Z();
            }
        }
        if (!c1936p2.f7944q2.isEmpty()) {
            if (this.f7858t2.isEmpty()) {
                this.f7858t2 = c1936p2.f7944q2;
                this.f7844f &= -1048577;
            } else {
                if ((this.f7844f & SpenSettingSelectionInfo.FIND_TYPE_MATH) == 0) {
                    this.f7858t2 = new ArrayList(this.f7858t2);
                    this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_MATH;
                }
                this.f7858t2.addAll(c1936p2.f7944q2);
            }
            m4634Z();
        }
        m4666f0(c1936p2);
        mo3865L(c1936p2.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: l0 */
    public final void m4324l0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        C1875k1 c1875k1;
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    switch (iMo4358D) {
                        case 0:
                            break;
                        case 10:
                            this.f7856s = abstractC1957r.mo4375l();
                            this.f7844f |= 1;
                            continue;
                        case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                            this.f7836H = abstractC1957r.mo4375l();
                            this.f7844f |= 2;
                            continue;
                        case Configuration.ScreenAiEngineConfiguration.TABLESOLUTION_FIELD_NUMBER /* 72 */:
                            int iMo4377n = abstractC1957r.mo4377n();
                            if (EnumC1924o2.m4398b(iMo4377n) == null) {
                                m4632X(9, iMo4377n);
                            } else {
                                this.f7841X = iMo4377n;
                                this.f7844f |= 32;
                                continue;
                            }
                            break;
                        case 80:
                            this.f7837L = abstractC1957r.mo4374k();
                            this.f7844f |= 4;
                            continue;
                        case MOCRLang.DEVANAGARI /* 90 */:
                            this.f7842Y = abstractC1957r.mo4375l();
                            this.f7844f |= 64;
                            continue;
                        case 128:
                            this.f7843Z = abstractC1957r.mo4374k();
                            this.f7844f |= 128;
                            continue;
                        case 136:
                            this.f7840V1 = abstractC1957r.mo4374k();
                            this.f7844f |= 256;
                            continue;
                        case 144:
                            this.f7845h2 = abstractC1957r.mo4374k();
                            this.f7844f |= 512;
                            continue;
                        case MOCRLang.GURMUKHI /* 160 */:
                            this.f7838M = abstractC1957r.mo4374k();
                            this.f7844f |= 8;
                            continue;
                        case LlmServiceConst.Error.Code.DEVICE_WATCH_NOT_SUPPORT_TASK_ERROR /* 184 */:
                            this.f7846i2 = abstractC1957r.mo4374k();
                            this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
                            continue;
                        case 216:
                            this.f7839Q = abstractC1957r.mo4374k();
                            this.f7844f |= 16;
                            continue;
                        case 248:
                            this.f7847j2 = abstractC1957r.mo4374k();
                            this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_TABLE;
                            continue;
                        case 290:
                            this.f7848k2 = abstractC1957r.mo4375l();
                            this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_WEB;
                            continue;
                        case 298:
                            this.f7849l2 = abstractC1957r.mo4375l();
                            this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                            continue;
                        case 314:
                            this.f7850m2 = abstractC1957r.mo4375l();
                            this.f7844f |= 16384;
                            continue;
                        case 322:
                            this.f7851n2 = abstractC1957r.mo4375l();
                            this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_VIDEO;
                            continue;
                        case 330:
                            this.f7852o2 = abstractC1957r.mo4375l();
                            this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_LINK;
                            continue;
                        case 354:
                            this.f7853p2 = abstractC1957r.mo4375l();
                            this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH;
                            continue;
                        case 362:
                            this.f7854q2 = abstractC1957r.mo4375l();
                            this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN;
                            continue;
                        case 402:
                            C1859i9 c1859i9 = this.f7857s2;
                            if (c1859i9 == null) {
                                if (c1859i9 == null) {
                                    c1875k1 = this.f7855r2;
                                    if (c1875k1 == null) {
                                        c1875k1 = C1875k1.f7694X;
                                    }
                                } else {
                                    c1875k1 = (C1875k1) c1859i9.m4138g();
                                }
                                this.f7857s2 = new C1859i9((AbstractC1880k6) c1875k1, m4631U(), this.f8108c);
                                this.f7855r2 = null;
                            }
                            abstractC1957r.mo4385v(this.f7857s2.m4136e(), c1795d5);
                            this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_PLOT;
                            continue;
                        case 7994:
                            C2033x3 c2033x3 = (C2033x3) abstractC1957r.mo4384u(C2033x3.f8232Y, c1795d5);
                            if ((this.f7844f & SpenSettingSelectionInfo.FIND_TYPE_MATH) == 0) {
                                this.f7858t2 = new ArrayList(this.f7858t2);
                                this.f7844f |= SpenSettingSelectionInfo.FIND_TYPE_MATH;
                            }
                            this.f7858t2.add(c2033x3);
                            continue;
                        default:
                            if (!m4667g0(abstractC1957r, c1795d5, iMo4358D)) {
                                break;
                            }
                            break;
                    }
                    z9 = true;
                } catch (C1760a7 e2) {
                    throw e2.m3919i();
                }
            } catch (Throwable th2) {
                m4634Z();
                throw th2;
            }
        }
        m4634Z();
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4324l0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1936p2 c1936p2Mo3894t = mo3894t();
        if (c1936p2Mo3894t.mo3882b()) {
            return c1936p2Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1936p2Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1936p2.f7922s2;
    }
}
