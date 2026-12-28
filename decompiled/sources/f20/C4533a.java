package f20;

import java.security.cert.CertPathBuilderException;
import org.bouncycastle.jce.provider.AnnotatedException;

/* JADX INFO: renamed from: f20.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4533a extends CertPathBuilderException {

    /* JADX INFO: renamed from: a */
    public AnnotatedException f22199a;

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f22199a;
    }
}
