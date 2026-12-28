package p594yr;

import androidx.fragment.app.C0468m0;
import io.grpc.Metadata;
import java.util.concurrent.atomic.AtomicLong;
import p403qr.AbstractC8630h;
import p403qr.C8606a;
import p403qr.C8668t1;
import p578y9.AbstractC12544nf;

/* JADX INFO: renamed from: yr.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C12867r extends AbstractC8630h {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC8630h f47617b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C12869t f47618c;

    public C12867r(C12869t c12869t, AbstractC8630h abstractC8630h) {
        this.f47618c = c12869t;
        this.f47617b = abstractC8630h;
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: a */
    public final void mo17748a() {
        this.f47617b.mo17748a();
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: b */
    public final void mo17749b() {
        this.f47617b.mo17749b();
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: c */
    public final void mo17750c(Metadata metadata) {
        this.f47617b.mo17750c(metadata);
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: d */
    public final void mo17751d(int i11) {
        this.f47617b.mo17751d(i11);
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: e */
    public final void mo17752e(int i11, long j11, long j12) {
        this.f47617b.mo17752e(i11, j11, j12);
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: f */
    public final void mo17753f(Metadata metadata) {
        this.f47617b.mo17753f(metadata);
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: g */
    public final void mo17754g(long j11) {
        this.f47617b.mo17754g(j11);
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: h */
    public final void mo17755h(long j11) {
        this.f47617b.mo17755h(j11);
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: i */
    public final void mo17756i() {
        this.f47617b.mo17756i();
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: j */
    public final void mo17757j(int i11) {
        this.f47617b.mo17757j(i11);
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: k */
    public final void mo17758k(int i11, long j11, long j12) {
        this.f47617b.mo17758k(i11, j11, j12);
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: l */
    public final void mo17759l(long j11) {
        this.f47617b.mo17759l(j11);
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: m */
    public final void mo17760m(long j11) {
        this.f47617b.mo17760m(j11);
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: n */
    public final void mo17761n() {
        this.f47617b.mo17761n();
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: o */
    public final void mo17762o(String str) {
        this.f47617b.mo17762o(str);
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: p */
    public final void mo17763p(String str, String str2) {
        this.f47617b.mo17763p(str, str2);
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: q */
    public final void mo17764q(C8668t1 c8668t1) {
        C12861l c12861l = this.f47618c.f47620a;
        boolean zM17839f = c8668t1.m17839f();
        C12866q c12866q = c12861l.f47589a;
        if (c12866q.f47614e != null || c12866q.f47615f != null) {
            if (zM17839f) {
                ((AtomicLong) c12861l.f47590b.f40026b).getAndIncrement();
            } else {
                ((AtomicLong) c12861l.f47590b.f40027c).getAndIncrement();
            }
        }
        this.f47617b.mo17764q(c8668t1);
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: r */
    public final void mo17765r(C8606a c8606a, Metadata metadata) {
        this.f47617b.mo17765r(c8606a, metadata);
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f47617b, "delegate");
        return c0468m0M22073b.toString();
    }
}
