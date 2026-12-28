package p410qz;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.util.Arrays;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.z0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8809z0 extends AbstractC8792t implements InterfaceC8806y {

    /* JADX INFO: renamed from: b */
    public static final C8735a f36752b = new C8735a(15, C8809z0.class);

    /* JADX INFO: renamed from: a */
    public final byte[] f36753a;

    public C8809z0(byte[] bArr) {
        this.f36753a = bArr;
    }

    @Override // p410qz.InterfaceC8806y
    /* JADX INFO: renamed from: h */
    public final String mo10909h() {
        return AbstractC1071k.m2673a(this.f36753a);
    }

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        return AbstractC1064d.m2664y(this.f36753a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        if (abstractC8792t instanceof C8809z0) {
            return Arrays.equals(this.f36753a, ((C8809z0) abstractC8792t).f36753a);
        }
        return false;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16465H(19, z9, this.f36753a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return false;
    }

    public final String toString() {
        return AbstractC1071k.m2673a(this.f36753a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        return C7783n.m16457t(this.f36753a.length, z9);
    }
}
