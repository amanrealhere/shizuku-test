package p410qz;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.util.Arrays;
import p334o2.C7783n;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: qz.e1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8749e1 extends AbstractC8792t implements InterfaceC8806y {

    /* JADX INFO: renamed from: b */
    public static final C8735a f36638b = new C8735a(21, C8749e1.class);

    /* JADX INFO: renamed from: a */
    public final byte[] f36639a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8749e1(String str) {
        this(AbstractC1071k.m2679g(str.toCharArray()));
        String str2 = AbstractC1071k.f4808a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: B */
    public static C8749e1 m17965B(InterfaceC8753g interfaceC8753g) {
        if (interfaceC8753g == 0 || (interfaceC8753g instanceof C8749e1)) {
            return (C8749e1) interfaceC8753g;
        }
        AbstractC8792t abstractC8792tMo2505f = interfaceC8753g.mo2505f();
        if (abstractC8792tMo2505f instanceof C8749e1) {
            return (C8749e1) abstractC8792tMo2505f;
        }
        if (!(interfaceC8753g instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(interfaceC8753g.getClass().getName()));
        }
        try {
            return (C8749e1) f36638b.m2702L0((byte[]) interfaceC8753g);
        } catch (Exception e2) {
            throw new IllegalArgumentException(AbstractC8471a.m17548i(e2, new StringBuilder("encoding error in getInstance: ")));
        }
    }

    @Override // p410qz.InterfaceC8806y
    /* JADX INFO: renamed from: h */
    public final String mo10909h() {
        return AbstractC1071k.m2674b(this.f36639a);
    }

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        return AbstractC1064d.m2664y(this.f36639a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        if (abstractC8792t instanceof C8749e1) {
            return Arrays.equals(this.f36639a, ((C8749e1) abstractC8792t).f36639a);
        }
        return false;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16465H(12, z9, this.f36639a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return false;
    }

    public final String toString() {
        return AbstractC1071k.m2674b(this.f36639a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        return C7783n.m16457t(this.f36639a.length, z9);
    }

    public C8749e1(byte[] bArr) {
        this.f36639a = bArr;
    }
}
