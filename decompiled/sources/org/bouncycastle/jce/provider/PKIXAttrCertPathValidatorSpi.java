package org.bouncycastle.jce.provider;

import d20.C3821a;
import f50.AbstractC4620a;
import f50.AbstractC4621b;
import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertPath;
import java.security.cert.CertPathParameters;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertPathValidatorSpi;
import java.security.cert.PKIXParameters;
import java.util.Date;
import java.util.HashSet;
import p192hc.C5395b;
import y10.C12242o;

/* JADX INFO: loaded from: classes2.dex */
public class PKIXAttrCertPathValidatorSpi extends CertPathValidatorSpi {
    public PKIXAttrCertPathValidatorSpi() {
        new C3821a();
    }

    @Override // java.security.cert.CertPathValidatorSpi
    public final CertPathValidatorResult engineValidate(CertPath certPath, CertPathParameters certPathParameters) throws InvalidAlgorithmParameterException {
        if (!(certPathParameters instanceof C12242o)) {
            throw new InvalidAlgorithmParameterException("Parameters must be a " + AbstractC4620a.class.getName() + " instance.");
        }
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        CertPathValidatorUtilities.m16951n(certPathParameters instanceof PKIXParameters ? new C12242o(new C5395b((PKIXParameters) certPathParameters)) : (C12242o) certPathParameters, new Date());
        throw new InvalidAlgorithmParameterException("TargetConstraints must be an instance of " + AbstractC4621b.class.getName() + " for " + getClass().getName() + " class.");
    }
}
