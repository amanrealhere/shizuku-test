package p410qz;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.util.Arrays;
import p334o2.C7783n;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: qz.u0 */
/* JADX INFO: loaded from: classes2.dex */
public class C8796u0 extends AbstractC8792t implements InterfaceC8806y {

    /* JADX INFO: renamed from: b */
    public static final C8735a f36729b = new C8735a(8, C8796u0.class);

    /* JADX INFO: renamed from: a */
    public final byte[] f36730a;

    public C8796u0(String str) {
        if (str == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.f36730a = AbstractC1071k.m2676d(str);
    }

    /* JADX INFO: renamed from: B */
    public static C8796u0 m18041B(Object obj) {
        if (obj == null || (obj instanceof C8796u0)) {
            return (C8796u0) obj;
        }
        if (obj instanceof InterfaceC8753g) {
            AbstractC8792t abstractC8792tMo2505f = ((InterfaceC8753g) obj).mo2505f();
            if (abstractC8792tMo2505f instanceof C8796u0) {
                return (C8796u0) abstractC8792tMo2505f;
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(obj.getClass().getName()));
        }
        try {
            return (C8796u0) f36729b.m2702L0((byte[]) obj);
        } catch (Exception e2) {
            throw new IllegalArgumentException(AbstractC8471a.m17548i(e2, new StringBuilder("encoding error in getInstance: ")));
        }
    }

    @Override // p410qz.InterfaceC8806y
    /* JADX INFO: renamed from: h */
    public final String mo10909h() {
        return AbstractC1071k.m2673a(this.f36730a);
    }

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        return AbstractC1064d.m2664y(this.f36730a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        if (abstractC8792t instanceof C8796u0) {
            return Arrays.equals(this.f36730a, ((C8796u0) abstractC8792t).f36730a);
        }
        return false;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16465H(22, z9, this.f36730a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return false;
    }

    public String toString() {
        return AbstractC1071k.m2673a(this.f36730a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        return C7783n.m16457t(this.f36730a.length, z9);
    }

    public C8796u0(byte[] bArr) {
        this.f36730a = bArr;
    }
}
