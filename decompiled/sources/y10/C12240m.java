package y10;

import b50.InterfaceC1069i;
import java.security.cert.CertSelector;
import java.security.cert.Certificate;

/* JADX INFO: renamed from: y10.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C12240m implements InterfaceC1069i {

    /* JADX INFO: renamed from: a */
    public final CertSelector f46429a;

    public C12240m(CertSelector certSelector) {
        this.f46429a = certSelector;
    }

    public final Object clone() {
        return new C12240m(this.f46429a);
    }

    @Override // b50.InterfaceC1069i
    /* JADX INFO: renamed from: y */
    public final boolean mo2672y(Object obj) {
        return this.f46429a.match((Certificate) obj);
    }
}
