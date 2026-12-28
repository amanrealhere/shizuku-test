package f20;

import java.security.cert.CertPath;
import java.security.cert.CertPathValidatorException;

/* JADX INFO: renamed from: f20.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4534b extends CertPathValidatorException {

    /* JADX INFO: renamed from: a */
    public final Throwable f22200a;

    public C4534b(Exception exc, String str) {
        super(str);
        this.f22200a = exc;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f22200a;
    }

    public C4534b(String str, Exception exc, CertPath certPath, int i11) {
        super(str, exc, certPath, i11);
        this.f22200a = exc;
    }
}
