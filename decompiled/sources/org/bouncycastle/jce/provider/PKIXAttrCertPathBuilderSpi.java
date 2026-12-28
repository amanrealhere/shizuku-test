package org.bouncycastle.jce.provider;

import ac.C0222h;
import f50.AbstractC4621b;
import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathParameters;
import java.security.cert.PKIXBuilderParameters;
import java.util.ArrayList;
import y10.C12240m;
import y10.C12241n;

/* JADX INFO: loaded from: classes2.dex */
public class PKIXAttrCertPathBuilderSpi extends CertPathBuilderSpi {
    @Override // java.security.cert.CertPathBuilderSpi
    public final CertPathBuilderResult engineBuild(CertPathParameters certPathParameters) throws CertPathBuilderException, InvalidAlgorithmParameterException {
        boolean z9 = certPathParameters instanceof PKIXBuilderParameters;
        if (!z9 && !(certPathParameters instanceof C12241n)) {
            throw new InvalidAlgorithmParameterException("Parameters must be an instance of " + PKIXBuilderParameters.class.getName() + " or " + C12241n.class.getName() + ".");
        }
        new ArrayList();
        C12241n c12241n = z9 ? new C12241n(new C0222h((PKIXBuilderParameters) certPathParameters)) : (C12241n) certPathParameters;
        new ArrayList();
        C12240m c12240m = c12241n.f46430a.f46437b;
        throw new CertPathBuilderException("TargetConstraints must be an instance of " + AbstractC4621b.class.getName() + " for " + getClass().getName() + " class.");
    }
}
