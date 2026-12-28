package p599yz;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8754g0;
import p410qz.C8773m1;

/* JADX INFO: renamed from: yz.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C12902a extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C12904c[] f47684a;

    /* JADX INFO: renamed from: b */
    public boolean f47685b;

    /* JADX INFO: renamed from: q */
    public static C12902a m22394q(Object obj) {
        if (obj instanceof C12902a) {
            return (C12902a) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C12902a c12902a = new C12902a();
        c12902a.f47685b = true;
        c12902a.f47684a = new C12904c[abstractC8801wM18046D.size()];
        int i11 = 0;
        while (true) {
            C12904c[] c12904cArr = c12902a.f47684a;
            if (i11 == c12904cArr.length) {
                c12902a.f47685b = abstractC8801wM18046D instanceof C8754g0;
                return c12902a;
            }
            c12904cArr[i11] = C12904c.m22396q(abstractC8801wM18046D.mo18042F(i11));
            i11++;
        }
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C12904c[] c12904cArr = this.f47684a;
        if (this.f47685b) {
            return new C8754g0(c12904cArr);
        }
        C8773m1 c8773m1 = new C8773m1(c12904cArr);
        c8773m1.f36688c = -1;
        return c8773m1;
    }
}
