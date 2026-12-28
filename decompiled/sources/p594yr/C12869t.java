package p594yr;

import io.grpc.Metadata;
import p403qr.AbstractC8624f;
import p403qr.AbstractC8630h;
import p403qr.C8627g;

/* JADX INFO: renamed from: yr.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C12869t extends AbstractC8624f {

    /* JADX INFO: renamed from: a */
    public final C12861l f47620a;

    /* JADX INFO: renamed from: b */
    public final AbstractC8624f f47621b;

    public C12869t(C12861l c12861l, AbstractC8624f abstractC8624f) {
        this.f47620a = c12861l;
        this.f47621b = abstractC8624f;
    }

    @Override // p403qr.AbstractC8624f
    /* JADX INFO: renamed from: a */
    public final AbstractC8630h mo17720a(C8627g c8627g, Metadata metadata) {
        AbstractC8624f abstractC8624f = this.f47621b;
        return abstractC8624f != null ? new C12867r(this, abstractC8624f.mo17720a(c8627g, metadata)) : new C12868s(this);
    }
}
