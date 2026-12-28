package f00;

import b50.AbstractC1071k;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;

/* JADX INFO: renamed from: f00.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C4501t extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final C4500s[] f22125a;

    public C4501t(C4500s c4500s) {
        this.f22125a = new C4500s[]{c4500s};
    }

    /* JADX INFO: renamed from: q */
    public static C4501t m11922q(Object obj) {
        if (obj instanceof C4501t) {
            return (C4501t) obj;
        }
        if (obj != null) {
            return new C4501t(AbstractC8801w.m18046D(obj));
        }
        return null;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f22125a);
    }

    /* JADX INFO: renamed from: r */
    public final C4500s[] m11923r() {
        C4500s[] c4500sArr = this.f22125a;
        C4500s[] c4500sArr2 = new C4500s[c4500sArr.length];
        System.arraycopy(c4500sArr, 0, c4500sArr2, 0, c4500sArr.length);
        return c4500sArr2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GeneralNames:");
        String str = AbstractC1071k.f4808a;
        sb2.append(str);
        int i11 = 0;
        while (true) {
            C4500s[] c4500sArr = this.f22125a;
            if (i11 == c4500sArr.length) {
                return sb2.toString();
            }
            sb2.append("    ");
            sb2.append(c4500sArr[i11]);
            sb2.append(str);
            i11++;
        }
    }

    public C4501t(AbstractC8801w abstractC8801w) {
        this.f22125a = new C4500s[abstractC8801w.size()];
        for (int i11 = 0; i11 != abstractC8801w.size(); i11++) {
            this.f22125a[i11] = C4500s.m11921q(abstractC8801w.mo18042F(i11));
        }
    }
}
