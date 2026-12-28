package nc;

import java.util.BitSet;
import p373pc.C8218c;
import p373pc.InterfaceC8220e;
import p392qc.AbstractC8564e;

/* JADX INFO: renamed from: nc.l */
/* JADX INFO: loaded from: classes.dex */
public final class C7532l extends AbstractC8564e implements InterfaceC8220e {

    /* JADX INFO: renamed from: c */
    public static final C7532l f31437c = new C7532l(0);

    /* JADX INFO: renamed from: h */
    public static C7532l m16061h(C7531k c7531k) {
        C7532l c7532l = new C7532l(1);
        c7532l.m17673e(0, c7531k);
        return c7532l;
    }

    /* JADX INFO: renamed from: i */
    public static C7532l m16062i(C7531k c7531k, C7531k c7531k2) {
        C7532l c7532l = new C7532l(2);
        c7532l.m17673e(0, c7531k);
        c7532l.m17673e(1, c7531k2);
        return c7532l;
    }

    /* JADX INFO: renamed from: g */
    public final int m16063g() {
        int length = this.f36185b.length;
        int iM17324e = 0;
        for (int i11 = 0; i11 < length; i11++) {
            iM17324e += getType(i11).m17324e();
        }
        return iM17324e;
    }

    @Override // p392qc.AbstractC8564e, p373pc.InterfaceC8220e
    public final C8218c getType(int i11) {
        C8218c type = ((C7531k) m17672d(i11)).f31436b.getType();
        type.getClass();
        return type;
    }

    /* JADX INFO: renamed from: j */
    public final C7532l m16064j(boolean z9, BitSet bitSet) {
        int length = this.f36185b.length;
        if (length == 0) {
            return this;
        }
        C7532l c7532l = new C7532l(length);
        int iM16058c = 0;
        for (int i11 = 0; i11 < length; i11++) {
            C7531k c7531k = (C7531k) m17672d(i11);
            if (bitSet != null && bitSet.get(i11)) {
                c7532l.m17673e(i11, c7531k);
            } else {
                c7532l.m17673e(i11, c7531k.f31435a == iM16058c ? c7531k : C7531k.m16056d(iM16058c, c7531k.f31436b));
                if (!z9) {
                    iM16058c += c7531k.m16058c();
                }
            }
            if (z9) {
                z9 = false;
            }
        }
        if (!this.f36196a) {
            c7532l.f36196a = false;
        }
        return c7532l;
    }

    /* JADX INFO: renamed from: k */
    public final C7532l m16065k(int i11) {
        int i12;
        int i13;
        int length = this.f36185b.length;
        if (length == 0) {
            return this;
        }
        C7532l c7532l = new C7532l(length);
        for (int i14 = 0; i14 < length; i14++) {
            C7531k c7531kM16056d = (C7531k) m17672d(i14);
            if (i11 != 0 && i12 != (i13 = (i12 = c7531kM16056d.f31435a) + i11)) {
                c7531kM16056d = C7531k.m16056d(i13, c7531kM16056d.f31436b);
            }
            c7532l.m17673e(i14, c7531kM16056d);
        }
        if (!this.f36196a) {
            c7532l.f36196a = false;
        }
        return c7532l;
    }
}
