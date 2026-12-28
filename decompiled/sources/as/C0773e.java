package as;

import ls.AbstractC6835b;
import p267ks.InterfaceC6429b;
import p522w9.AbstractC11263qa;
import p619zr.C13177c;

/* JADX INFO: renamed from: as.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C0773e extends C0770b {

    /* JADX INFO: renamed from: f */
    public final byte[] f3746f;

    /* JADX INFO: renamed from: s */
    public final boolean f3747s;

    public C0773e(C13177c c13177c, InterfaceC6429b interfaceC6429b, AbstractC6835b abstractC6835b, byte[] bArr) {
        super(c13177c);
        this.f3746f = bArr;
        this.f3739b = new C0774f(this, interfaceC6429b, 0);
        this.f3740c = new C0775g(this, bArr, abstractC6835b);
        this.f3747s = true;
    }

    @Override // as.C0770b
    /* JADX INFO: renamed from: b */
    public final boolean mo2296b() {
        return this.f3747s;
    }

    @Override // as.C0770b
    /* JADX INFO: renamed from: f */
    public final Object mo2299f() {
        return AbstractC11263qa.m20539a(this.f3746f);
    }
}
