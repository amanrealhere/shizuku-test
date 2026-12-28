package p043c3;

import java.util.ArrayList;
import p004a3.C0075c;
import p004a3.C0077e;
import p004a3.C0083k;

/* JADX INFO: renamed from: c3.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1525k extends C1522h {

    /* JADX INFO: renamed from: p0 */
    public float f6216p0 = -1.0f;

    /* JADX INFO: renamed from: q0 */
    public int f6217q0 = -1;

    /* JADX INFO: renamed from: r0 */
    public int f6218r0 = -1;

    /* JADX INFO: renamed from: s0 */
    public C1519e f6219s0 = this.f6134I;

    /* JADX INFO: renamed from: t0 */
    public int f6220t0 = 0;

    /* JADX INFO: renamed from: u0 */
    public boolean f6221u0;

    public C1525k() {
        this.f6142Q.clear();
        this.f6142Q.add(this.f6219s0);
        int length = this.f6141P.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f6141P[i11] = this.f6219s0;
        }
    }

    @Override // p043c3.C1522h
    /* JADX INFO: renamed from: M */
    public final void mo3379M(C0077e c0077e, boolean z9) {
        if (this.f6145T == null) {
            return;
        }
        C1519e c1519e = this.f6219s0;
        c0077e.getClass();
        int iM232n = C0077e.m232n(c1519e);
        if (this.f6220t0 == 1) {
            this.f6150Y = iM232n;
            this.f6151Z = 0;
            m3374H(this.f6145T.m3386i());
            m3377K(0);
            return;
        }
        this.f6150Y = 0;
        this.f6151Z = iM232n;
        m3377K(this.f6145T.m3390o());
        m3374H(0);
    }

    /* JADX INFO: renamed from: N */
    public final void m3406N(int i11) {
        this.f6219s0.m3364i(i11);
        this.f6221u0 = true;
    }

    /* JADX INFO: renamed from: O */
    public final void m3407O(int i11) {
        if (this.f6220t0 == i11) {
            return;
        }
        this.f6220t0 = i11;
        ArrayList arrayList = this.f6142Q;
        arrayList.clear();
        if (this.f6220t0 == 1) {
            this.f6219s0 = this.f6133H;
        } else {
            this.f6219s0 = this.f6134I;
        }
        arrayList.add(this.f6219s0);
        C1519e[] c1519eArr = this.f6141P;
        int length = c1519eArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            c1519eArr[i12] = this.f6219s0;
        }
    }

    @Override // p043c3.C1522h
    /* JADX INFO: renamed from: b */
    public final void mo3352b(C0077e c0077e, boolean z9) {
        C1523i c1523i = (C1523i) this.f6145T;
        if (c1523i == null) {
            return;
        }
        Object objMo3384g = c1523i.mo3384g(EnumC1518d.LEFT);
        Object objMo3384g2 = c1523i.mo3384g(EnumC1518d.RIGHT);
        C1522h c1522h = this.f6145T;
        boolean z11 = c1522h != null && c1522h.f6144S[0] == EnumC1521g.WRAP_CONTENT;
        if (this.f6220t0 == 0) {
            objMo3384g = c1523i.mo3384g(EnumC1518d.TOP);
            objMo3384g2 = c1523i.mo3384g(EnumC1518d.BOTTOM);
            C1522h c1522h2 = this.f6145T;
            z11 = c1522h2 != null && c1522h2.f6144S[1] == EnumC1521g.WRAP_CONTENT;
        }
        if (this.f6221u0) {
            C1519e c1519e = this.f6219s0;
            if (c1519e.f6117c) {
                C0083k c0083kM243k = c0077e.m243k(c1519e);
                c0077e.m236d(c0083kM243k, this.f6219s0.m3358c());
                if (this.f6217q0 != -1) {
                    if (z11) {
                        c0077e.m238f(c0077e.m243k(objMo3384g2), c0083kM243k, 0, 5);
                    }
                } else if (this.f6218r0 != -1 && z11) {
                    C0083k c0083kM243k2 = c0077e.m243k(objMo3384g2);
                    c0077e.m238f(c0083kM243k, c0077e.m243k(objMo3384g), 0, 5);
                    c0077e.m238f(c0083kM243k2, c0083kM243k, 0, 5);
                }
                this.f6221u0 = false;
                return;
            }
        }
        if (this.f6217q0 != -1) {
            C0083k c0083kM243k3 = c0077e.m243k(this.f6219s0);
            c0077e.m237e(c0083kM243k3, c0077e.m243k(objMo3384g), this.f6217q0, 8);
            if (z11) {
                c0077e.m238f(c0077e.m243k(objMo3384g2), c0083kM243k3, 0, 5);
                return;
            }
            return;
        }
        if (this.f6218r0 != -1) {
            C0083k c0083kM243k4 = c0077e.m243k(this.f6219s0);
            C0083k c0083kM243k5 = c0077e.m243k(objMo3384g2);
            c0077e.m237e(c0083kM243k4, c0083kM243k5, -this.f6218r0, 8);
            if (z11) {
                c0077e.m238f(c0083kM243k4, c0077e.m243k(objMo3384g), 0, 5);
                c0077e.m238f(c0083kM243k5, c0083kM243k4, 0, 5);
                return;
            }
            return;
        }
        if (this.f6216p0 != -1.0f) {
            C0083k c0083kM243k6 = c0077e.m243k(this.f6219s0);
            C0083k c0083kM243k7 = c0077e.m243k(objMo3384g2);
            float f11 = this.f6216p0;
            C0075c c0075cM244l = c0077e.m244l();
            c0075cM244l.f174d.m181g(c0083kM243k6, -1.0f);
            c0075cM244l.f174d.m181g(c0083kM243k7, f11);
            c0077e.m235c(c0075cM244l);
        }
    }

    @Override // p043c3.C1522h
    /* JADX INFO: renamed from: c */
    public final boolean mo3353c() {
        return true;
    }

    @Override // p043c3.C1522h
    /* JADX INFO: renamed from: g */
    public final C1519e mo3384g(EnumC1518d enumC1518d) {
        int i11 = AbstractC1524j.f6215a[enumC1518d.ordinal()];
        if (i11 == 1 || i11 == 2) {
            if (this.f6220t0 == 1) {
                return this.f6219s0;
            }
            return null;
        }
        if ((i11 == 3 || i11 == 4) && this.f6220t0 == 0) {
            return this.f6219s0;
        }
        return null;
    }

    @Override // p043c3.C1522h
    /* JADX INFO: renamed from: y */
    public final boolean mo3354y() {
        return this.f6221u0;
    }

    @Override // p043c3.C1522h
    /* JADX INFO: renamed from: z */
    public final boolean mo3355z() {
        return this.f6221u0;
    }
}
