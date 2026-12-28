package p410qz;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.util.Arrays;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.w0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8802w0 extends AbstractC8792t implements InterfaceC8806y {

    /* JADX INFO: renamed from: b */
    public static final C8735a f36741b = new C8735a(11, C8802w0.class);

    /* JADX INFO: renamed from: a */
    public final byte[] f36742a;

    public C8802w0(byte[] bArr) {
        this.f36742a = bArr;
    }

    @Override // p410qz.InterfaceC8806y
    /* JADX INFO: renamed from: h */
    public final String mo10909h() {
        return AbstractC1071k.m2673a(this.f36742a);
    }

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        return AbstractC1064d.m2664y(this.f36742a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        if (abstractC8792t instanceof C8802w0) {
            return Arrays.equals(this.f36742a, ((C8802w0) abstractC8792t).f36742a);
        }
        return false;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16465H(18, z9, this.f36742a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return false;
    }

    public final String toString() {
        return AbstractC1071k.m2673a(this.f36742a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        return C7783n.m16457t(this.f36742a.length, z9);
    }
}
