package p043c3;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.ArrayList;
import p004a3.AbstractC0073a;
import p004a3.C0075c;
import p004a3.C0077e;
import p004a3.C0083k;
import p082d3.AbstractC3834i;
import p082d3.C3842q;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: c3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1515a extends C1522h {

    /* JADX INFO: renamed from: p0 */
    public C1522h[] f6091p0;

    /* JADX INFO: renamed from: q0 */
    public int f6092q0;

    /* JADX INFO: renamed from: r0 */
    public int f6093r0;

    /* JADX INFO: renamed from: s0 */
    public boolean f6094s0;

    /* JADX INFO: renamed from: t0 */
    public int f6095t0;

    /* JADX INFO: renamed from: u0 */
    public boolean f6096u0;

    /* JADX INFO: renamed from: N */
    public final void m3349N(int i11, C3842q c3842q, ArrayList arrayList) {
        for (int i12 = 0; i12 < this.f6092q0; i12++) {
            C1522h c1522h = this.f6091p0[i12];
            ArrayList arrayList2 = c3842q.f20359a;
            if (!arrayList2.contains(c1522h)) {
                arrayList2.add(c1522h);
            }
        }
        for (int i13 = 0; i13 < this.f6092q0; i13++) {
            AbstractC3834i.m11200b(this.f6091p0[i13], i11, arrayList, c3842q);
        }
    }

    /* JADX INFO: renamed from: O */
    public final boolean m3350O() {
        int i11;
        int i12;
        int i13;
        boolean z9 = true;
        int i14 = 0;
        while (true) {
            i11 = this.f6092q0;
            if (i14 >= i11) {
                break;
            }
            C1522h c1522h = this.f6091p0[i14];
            if ((this.f6094s0 || c1522h.mo3353c()) && ((((i12 = this.f6093r0) == 0 || i12 == 1) && !c1522h.mo3354y()) || (((i13 = this.f6093r0) == 2 || i13 == 3) && !c1522h.mo3355z()))) {
                z9 = false;
            }
            i14++;
        }
        if (!z9 || i11 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z11 = false;
        for (int i15 = 0; i15 < this.f6092q0; i15++) {
            C1522h c1522h2 = this.f6091p0[i15];
            if (this.f6094s0 || c1522h2.mo3353c()) {
                if (!z11) {
                    int i16 = this.f6093r0;
                    if (i16 == 0) {
                        iMax = c1522h2.mo3384g(EnumC1518d.LEFT).m3358c();
                    } else if (i16 == 1) {
                        iMax = c1522h2.mo3384g(EnumC1518d.RIGHT).m3358c();
                    } else if (i16 == 2) {
                        iMax = c1522h2.mo3384g(EnumC1518d.TOP).m3358c();
                    } else if (i16 == 3) {
                        iMax = c1522h2.mo3384g(EnumC1518d.BOTTOM).m3358c();
                    }
                    z11 = true;
                }
                int i17 = this.f6093r0;
                if (i17 == 0) {
                    iMax = Math.min(iMax, c1522h2.mo3384g(EnumC1518d.LEFT).m3358c());
                } else if (i17 == 1) {
                    iMax = Math.max(iMax, c1522h2.mo3384g(EnumC1518d.RIGHT).m3358c());
                } else if (i17 == 2) {
                    iMax = Math.min(iMax, c1522h2.mo3384g(EnumC1518d.TOP).m3358c());
                } else if (i17 == 3) {
                    iMax = Math.max(iMax, c1522h2.mo3384g(EnumC1518d.BOTTOM).m3358c());
                }
            }
        }
        int i18 = iMax + this.f6095t0;
        int i19 = this.f6093r0;
        if (i19 == 0 || i19 == 1) {
            m3372F(i18, i18);
        } else {
            m3373G(i18, i18);
        }
        this.f6096u0 = true;
        return true;
    }

    /* JADX INFO: renamed from: P */
    public final int m3351P() {
        int i11 = this.f6093r0;
        if (i11 == 0 || i11 == 1) {
            return 0;
        }
        return (i11 == 2 || i11 == 3) ? 1 : -1;
    }

    @Override // p043c3.C1522h
    /* JADX INFO: renamed from: b */
    public final void mo3352b(C0077e c0077e, boolean z9) {
        boolean z11;
        int i11;
        int i12;
        C1519e[] c1519eArr = this.f6141P;
        C1519e c1519e = this.f6133H;
        c1519eArr[0] = c1519e;
        int i13 = 2;
        C1519e c1519e2 = this.f6134I;
        c1519eArr[2] = c1519e2;
        C1519e c1519e3 = this.f6135J;
        c1519eArr[1] = c1519e3;
        C1519e c1519e4 = this.f6136K;
        c1519eArr[3] = c1519e4;
        for (C1519e c1519e5 : c1519eArr) {
            c1519e5.f6123i = c0077e.m243k(c1519e5);
        }
        int i14 = this.f6093r0;
        if (i14 < 0 || i14 >= 4) {
            return;
        }
        C1519e c1519e6 = c1519eArr[i14];
        if (!this.f6096u0) {
            m3350O();
        }
        if (this.f6096u0) {
            this.f6096u0 = false;
            int i15 = this.f6093r0;
            if (i15 == 0 || i15 == 1) {
                c0077e.m236d(c1519e.f6123i, this.f6150Y);
                c0077e.m236d(c1519e3.f6123i, this.f6150Y);
                return;
            } else {
                if (i15 == 2 || i15 == 3) {
                    c0077e.m236d(c1519e2.f6123i, this.f6151Z);
                    c0077e.m236d(c1519e4.f6123i, this.f6151Z);
                    return;
                }
                return;
            }
        }
        int i16 = 0;
        while (true) {
            if (i16 >= this.f6092q0) {
                z11 = false;
                break;
            }
            C1522h c1522h = this.f6091p0[i16];
            if ((this.f6094s0 || c1522h.mo3353c()) && ((((i12 = this.f6093r0) == 0 || i12 == 1) && c1522h.f6144S[0] == EnumC1521g.MATCH_CONSTRAINT && c1522h.f6133H.f6120f != null && c1522h.f6135J.f6120f != null) || ((i12 == 2 || i12 == 3) && c1522h.f6144S[1] == EnumC1521g.MATCH_CONSTRAINT && c1522h.f6134I.f6120f != null && c1522h.f6136K.f6120f != null))) {
                z11 = true;
                break;
            }
            i16++;
        }
        boolean z12 = c1519e.m3360e() || c1519e3.m3360e();
        boolean z13 = c1519e2.m3360e() || c1519e4.m3360e();
        int i17 = !(!z11 && (((i11 = this.f6093r0) == 0 && z12) || ((i11 == 2 && z13) || ((i11 == 1 && z12) || (i11 == 3 && z13))))) ? 4 : 5;
        int i18 = 0;
        while (i18 < this.f6092q0) {
            C1522h c1522h2 = this.f6091p0[i18];
            if (this.f6094s0 || c1522h2.mo3353c()) {
                C0083k c0083kM243k = c0077e.m243k(c1522h2.f6141P[this.f6093r0]);
                C1519e[] c1519eArr2 = c1522h2.f6141P;
                int i19 = this.f6093r0;
                C1519e c1519e7 = c1519eArr2[i19];
                c1519e7.f6123i = c0083kM243k;
                C1519e c1519e8 = c1519e7.f6120f;
                int i21 = (c1519e8 == null || c1519e8.f6118d != this) ? 0 : c1519e7.f6121g;
                if (i19 == 0 || i19 == i13) {
                    C0083k c0083k = c1519e6.f6123i;
                    int i22 = this.f6095t0 - i21;
                    C0075c c0075cM244l = c0077e.m244l();
                    C0083k c0083kM245m = c0077e.m245m();
                    c0083kM245m.f216d = 0;
                    c0075cM244l.m185c(c0083k, c0083kM243k, c0083kM245m, i22);
                    c0077e.m235c(c0075cM244l);
                } else {
                    C0083k c0083k2 = c1519e6.f6123i;
                    int i23 = this.f6095t0 + i21;
                    C0075c c0075cM244l2 = c0077e.m244l();
                    C0083k c0083kM245m2 = c0077e.m245m();
                    c0083kM245m2.f216d = 0;
                    c0075cM244l2.m184b(c0083k2, c0083kM243k, c0083kM245m2, i23);
                    c0077e.m235c(c0075cM244l2);
                }
                c0077e.m237e(c1519e6.f6123i, c0083kM243k, this.f6095t0 + i21, i17);
            }
            i18++;
            i13 = 2;
        }
        int i24 = this.f6093r0;
        if (i24 == 0) {
            c0077e.m237e(c1519e3.f6123i, c1519e.f6123i, 0, 8);
            c0077e.m237e(c1519e.f6123i, this.f6145T.f6135J.f6123i, 0, 4);
            c0077e.m237e(c1519e.f6123i, this.f6145T.f6133H.f6123i, 0, 0);
            return;
        }
        if (i24 == 1) {
            c0077e.m237e(c1519e.f6123i, c1519e3.f6123i, 0, 8);
            c0077e.m237e(c1519e.f6123i, this.f6145T.f6133H.f6123i, 0, 4);
            c0077e.m237e(c1519e.f6123i, this.f6145T.f6135J.f6123i, 0, 0);
        } else if (i24 == 2) {
            c0077e.m237e(c1519e4.f6123i, c1519e2.f6123i, 0, 8);
            c0077e.m237e(c1519e2.f6123i, this.f6145T.f6136K.f6123i, 0, 4);
            c0077e.m237e(c1519e2.f6123i, this.f6145T.f6134I.f6123i, 0, 0);
        } else if (i24 == 3) {
            c0077e.m237e(c1519e2.f6123i, c1519e4.f6123i, 0, 8);
            c0077e.m237e(c1519e2.f6123i, this.f6145T.f6134I.f6123i, 0, 4);
            c0077e.m237e(c1519e2.f6123i, this.f6145T.f6136K.f6123i, 0, 0);
        }
    }

    @Override // p043c3.C1522h
    /* JADX INFO: renamed from: c */
    public final boolean mo3353c() {
        return true;
    }

    @Override // p043c3.C1522h
    public final String toString() {
        String strM167s = AbstractC0073a.m167s(new StringBuilder("[Barrier] "), this.f6167h0, " {");
        for (int i11 = 0; i11 < this.f6092q0; i11++) {
            C1522h c1522h = this.f6091p0[i11];
            if (i11 > 0) {
                strM167s = AbstractC10177l0.m19441g(strM167s, ArcCommonLog.TAG_COMMA);
            }
            StringBuilder sbM170v = AbstractC0073a.m170v(strM167s);
            sbM170v.append(c1522h.f6167h0);
            strM167s = sbM170v.toString();
        }
        return AbstractC10177l0.m19441g(strM167s, ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
    }

    @Override // p043c3.C1522h
    /* JADX INFO: renamed from: y */
    public final boolean mo3354y() {
        return this.f6096u0;
    }

    @Override // p043c3.C1522h
    /* JADX INFO: renamed from: z */
    public final boolean mo3355z() {
        return this.f6096u0;
    }
}
