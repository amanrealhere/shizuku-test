package p410qz;

import b50.AbstractC1064d;
import java.io.IOException;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C8747e extends AbstractC8792t {

    /* JADX INFO: renamed from: b */
    public static final C8735a f36632b = new C8735a(2, C8747e.class);

    /* JADX INFO: renamed from: c */
    public static final C8747e f36633c = new C8747e((byte) 0);

    /* JADX INFO: renamed from: d */
    public static final C8747e f36634d = new C8747e((byte) -1);

    /* JADX INFO: renamed from: a */
    public final byte f36635a;

    public C8747e(byte b9) {
        this.f36635a = b9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: B */
    public static C8747e m17962B(InterfaceC8753g interfaceC8753g) {
        if (interfaceC8753g == 0 || (interfaceC8753g instanceof C8747e)) {
            return (C8747e) interfaceC8753g;
        }
        if (!(interfaceC8753g instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(interfaceC8753g.getClass().getName()));
        }
        try {
            return (C8747e) f36632b.m2702L0((byte[]) interfaceC8753g);
        } catch (IOException e2) {
            throw AbstractC1064d.m2613A(e2, "failed to construct boolean from byte[]");
        }
    }

    /* JADX INFO: renamed from: C */
    public final boolean m17963C() {
        return this.f36635a != 0;
    }

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        return m17963C() ? 1 : 0;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        return (abstractC8792t instanceof C8747e) && m17963C() == ((C8747e) abstractC8792t).m17963C();
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16468L(1, z9);
        c7783n.m16463F(1);
        c7783n.m16461D(this.f36635a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return false;
    }

    public final String toString() {
        return m17963C() ? "TRUE" : "FALSE";
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        return C7783n.m16457t(1, z9);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: z */
    public final AbstractC8792t mo17943z() {
        return m17963C() ? f36634d : f36633c;
    }
}
