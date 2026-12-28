package p410qz;

import java.io.IOException;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.m1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8773m1 extends AbstractC8801w {

    /* JADX INFO: renamed from: c */
    public int f36688c;

    @Override // p410qz.AbstractC8801w, p410qz.AbstractC8792t
    /* JADX INFO: renamed from: A */
    public final AbstractC8792t mo17944A() {
        return this;
    }

    @Override // p410qz.AbstractC8801w
    /* JADX INFO: renamed from: H */
    public final AbstractC8741c mo17945H() {
        return new C8761i1(C8739b0.m17950G(m18048B()));
    }

    @Override // p410qz.AbstractC8801w
    /* JADX INFO: renamed from: I */
    public final C8784q0 mo17946I() {
        return new C8784q0(this, 1);
    }

    @Override // p410qz.AbstractC8801w
    /* JADX INFO: renamed from: J */
    public final AbstractC8786r mo17947J() {
        return new C8805x0(C8748e0.m17964C(m18049C()));
    }

    @Override // p410qz.AbstractC8801w
    /* JADX INFO: renamed from: K */
    public final AbstractC8804x mo17948K() {
        return new C8776n1(this.f36740a);
    }

    /* JADX INFO: renamed from: L */
    public final int m18006L() {
        if (this.f36688c < 0) {
            int length = this.f36740a.length;
            int iMo17942v = 0;
            for (int i11 = 0; i11 < length; i11++) {
                iMo17942v += this.f36740a[i11].mo2505f().mo17944A().mo17942v(true);
            }
            this.f36688c = iMo17942v;
        }
        return this.f36688c;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16468L(48, z9);
        C8770l1 c8770l1Mo16480q = c7783n.mo16480q();
        int length = this.f36740a.length;
        int i11 = 0;
        if (this.f36688c >= 0 || length > 16) {
            c7783n.m16463F(m18006L());
            while (i11 < length) {
                c8770l1Mo16480q.mo16469N(this.f36740a[i11].mo2505f());
                i11++;
            }
            return;
        }
        AbstractC8792t[] abstractC8792tArr = new AbstractC8792t[length];
        int iMo17942v = 0;
        for (int i12 = 0; i12 < length; i12++) {
            AbstractC8792t abstractC8792tMo17944A = this.f36740a[i12].mo2505f().mo17944A();
            abstractC8792tArr[i12] = abstractC8792tMo17944A;
            iMo17942v += abstractC8792tMo17944A.mo17942v(true);
        }
        this.f36688c = iMo17942v;
        c7783n.m16463F(iMo17942v);
        while (i11 < length) {
            c8770l1Mo16480q.mo16469N(abstractC8792tArr[i11]);
            i11++;
        }
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        return C7783n.m16457t(m18006L(), z9);
    }
}
