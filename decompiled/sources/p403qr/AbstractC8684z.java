package p403qr;

import androidx.fragment.app.C0468m0;
import io.grpc.Metadata;
import p578y9.AbstractC12544nf;

/* JADX INFO: renamed from: qr.z */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8684z extends AbstractC8618d {
    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: F */
    public final void mo12612F(int i11) {
        mo17844O().mo12612F(i11);
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: H */
    public final void mo12613H(Object obj) {
        mo17844O().mo12613H(obj);
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: K */
    public void mo12322K(AbstractC8618d abstractC8618d, Metadata metadata) {
        mo17844O().mo12322K(abstractC8618d, metadata);
    }

    /* JADX INFO: renamed from: O */
    public abstract AbstractC8618d mo17844O();

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: h */
    public void mo12614h(String str, Throwable th2) {
        mo17844O().mo12614h(str, th2);
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: q */
    public final void mo12615q() {
        mo17844O().mo12615q();
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(mo17844O(), "delegate");
        return c0468m0M22073b.toString();
    }
}
