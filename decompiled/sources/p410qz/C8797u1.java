package p410qz;

import c50.C1558b;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.u1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8797u1 extends AbstractC8801w {

    /* JADX INFO: renamed from: c */
    public byte[] f36731c;

    /* JADX INFO: renamed from: d */
    public final int f36732d;

    public C8797u1(byte[] bArr, int i11) {
        this.f36731c = bArr;
        this.f36732d = i11;
    }

    @Override // p410qz.AbstractC8801w, p410qz.AbstractC8792t
    /* JADX INFO: renamed from: A */
    public final AbstractC8792t mo17944A() {
        m18044L();
        return super.mo17944A();
    }

    @Override // p410qz.AbstractC8801w
    /* JADX INFO: renamed from: F */
    public final InterfaceC8753g mo18042F(int i11) {
        m18044L();
        return this.f36740a[i11];
    }

    @Override // p410qz.AbstractC8801w
    /* JADX INFO: renamed from: G */
    public final Enumeration mo18043G() {
        byte[] bArr;
        synchronized (this) {
            bArr = this.f36731c;
        }
        if (bArr == null) {
            return new C8798v(this);
        }
        int i11 = this.f36732d;
        C8794t1 c8794t1 = new C8794t1();
        c8794t1.f36723a = new C8765k(bArr, i11);
        c8794t1.f36724b = c8794t1.m18034a();
        return c8794t1;
    }

    @Override // p410qz.AbstractC8801w
    /* JADX INFO: renamed from: H */
    public final AbstractC8741c mo17945H() {
        return ((AbstractC8801w) mo17944A()).mo17945H();
    }

    @Override // p410qz.AbstractC8801w
    /* JADX INFO: renamed from: I */
    public final C8784q0 mo17946I() {
        return ((AbstractC8801w) mo17944A()).mo17946I();
    }

    @Override // p410qz.AbstractC8801w
    /* JADX INFO: renamed from: J */
    public final AbstractC8786r mo17947J() {
        return ((AbstractC8801w) mo17944A()).mo17947J();
    }

    @Override // p410qz.AbstractC8801w
    /* JADX INFO: renamed from: K */
    public final AbstractC8804x mo17948K() {
        return ((AbstractC8801w) mo17944A()).mo17948K();
    }

    /* JADX INFO: renamed from: L */
    public final synchronized void m18044L() {
        if (this.f36731c != null) {
            C8765k c8765k = new C8765k(this.f36731c, this.f36732d);
            try {
                C8756h c8756hM17991j = c8765k.m17991j();
                c8765k.close();
                this.f36740a = c8756hM17991j.m17971d();
                this.f36731c = null;
            } catch (IOException e2) {
                throw new C1558b(2, e2, "malformed ASN.1: " + e2);
            }
        }
    }

    @Override // p410qz.AbstractC8801w, p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        m18044L();
        return super.hashCode();
    }

    @Override // p410qz.AbstractC8801w, java.lang.Iterable
    public final Iterator iterator() {
        m18044L();
        return super.iterator();
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        byte[] bArr;
        synchronized (this) {
            bArr = this.f36731c;
        }
        if (bArr != null) {
            c7783n.m16465H(48, z9, bArr);
        } else {
            super.mo17944A().mo17940r(c7783n, z9);
        }
    }

    @Override // p410qz.AbstractC8801w
    public final int size() {
        m18044L();
        return this.f36740a.length;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        byte[] bArr;
        synchronized (this) {
            bArr = this.f36731c;
        }
        return bArr != null ? C7783n.m16457t(bArr.length, z9) : super.mo17944A().mo17942v(z9);
    }

    @Override // p410qz.AbstractC8801w, p410qz.AbstractC8792t
    /* JADX INFO: renamed from: z */
    public final AbstractC8792t mo17943z() {
        m18044L();
        return super.mo17943z();
    }
}
