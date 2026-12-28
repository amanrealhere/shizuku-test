package lc;

import p271kx.C6455o;
import p342oc.C7855c;
import p392qc.C8561b;

/* JADX INFO: renamed from: lc.g */
/* JADX INFO: loaded from: classes.dex */
public final class C6705g extends AbstractC6727z {

    /* JADX INFO: renamed from: e */
    public final C7855c f29288e;

    /* JADX INFO: renamed from: f */
    public byte[] f29289f;

    public C6705g(C7855c c7855c) {
        super(1, -1);
        this.f29288e = c7855c;
        this.f29289f = null;
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: a */
    public final void mo14818a(C6703f c6703f) {
        C6455o.m14340f(c6703f, this.f29288e);
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: b */
    public final EnumC6718q mo14819b() {
        return EnumC6718q.TYPE_ENCODED_ARRAY_ITEM;
    }

    @Override // lc.AbstractC6727z
    /* JADX INFO: renamed from: e */
    public final int mo14820e(AbstractC6727z abstractC6727z) {
        return this.f29288e.compareTo(((C6705g) abstractC6727z).f29288e);
    }

    public final int hashCode() {
        return this.f29288e.hashCode();
    }

    @Override // lc.AbstractC6727z
    /* JADX INFO: renamed from: i */
    public final void mo14821i(C6726y c6726y, int i11) {
        C8561b c8561b = new C8561b();
        new C6455o(c6726y.f29259b, c8561b).m14347D(this.f29288e, false);
        int i12 = c8561b.f36180c;
        byte[] bArr = new byte[i12];
        System.arraycopy(c8561b.f36179b, 0, bArr, 0, i12);
        this.f29289f = bArr;
        m14871j(i12);
    }

    @Override // lc.AbstractC6727z
    /* JADX INFO: renamed from: k */
    public final void mo14822k(C6703f c6703f, C8561b c8561b) {
        if (!c8561b.m17661d()) {
            c8561b.m17664h(this.f29289f);
            return;
        }
        c8561b.m17659b(0, m14869g() + " encoded array");
        new C6455o(c6703f, c8561b).m14347D(this.f29288e, true);
    }
}
