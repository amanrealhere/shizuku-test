package p430rr;

import androidx.fragment.app.C0468m0;
import mh.RunnableC7272e;
import p403qr.AbstractC8618d;
import p403qr.ExecutorC8686z1;
import p578y9.AbstractC12544nf;

/* JADX INFO: renamed from: rr.z4 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9148z4 extends AbstractC8618d {

    /* JADX INFO: renamed from: j */
    public final AbstractC8618d f38006j;

    /* JADX INFO: renamed from: k */
    public final C9028i f38007k;

    public C9148z4(AbstractC8618d abstractC8618d, C9028i c9028i) {
        this.f38006j = abstractC8618d;
        this.f38007k = c9028i;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: D */
    public final void mo17699D() {
        this.f38006j.mo17699D();
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: I */
    public final void mo17702I() {
        this.f38006j.mo17702I();
        C9028i c9028i = this.f38007k;
        ExecutorC8686z1 executorC8686z1 = c9028i.f37469b;
        executorC8686z1.m17848d();
        executorC8686z1.execute(new RunnableC7272e(17, c9028i));
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: J */
    public final void mo17703J(AbstractC8618d abstractC8618d) {
        this.f38006j.mo17703J(new C9142y4(this, abstractC8618d));
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: o */
    public String mo17714o() {
        return this.f38006j.mo17714o();
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f38006j, "delegate");
        return c0468m0M22073b.toString();
    }
}
