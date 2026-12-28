package org.bouncycastle.jce.provider;

import c10.C1357j;
import c10.C1372o;
import c20.C1492d;
import h00.AbstractC5254o;
import h00.C5250m;
import h20.C5288e;
import java.security.spec.DSAParameterSpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jcajce.provider.config.ProviderConfigurationPermission;

/* JADX INFO: loaded from: classes2.dex */
class BouncyCastleProviderConfiguration implements ProviderConfiguration {

    /* JADX INFO: renamed from: a */
    public ThreadLocal f33740a;

    /* JADX INFO: renamed from: b */
    public ThreadLocal f33741b;

    /* JADX INFO: renamed from: c */
    public volatile HashSet f33742c;

    /* JADX INFO: renamed from: d */
    public volatile HashMap f33743d;

    static {
        new ProviderConfigurationPermission("threadLocalEcImplicitlyCa");
        new ProviderConfigurationPermission("ecImplicitlyCa");
        new ProviderConfigurationPermission("threadLocalDhDefaultParams");
        new ProviderConfigurationPermission("DhDefaultParams");
        new ProviderConfigurationPermission("acceptableEcCurves");
        new ProviderConfigurationPermission("additionalEcParameters");
    }

    @Override // org.bouncycastle.jcajce.provider.config.ProviderConfiguration
    /* JADX INFO: renamed from: a */
    public final Map mo16806a() {
        return Collections.unmodifiableMap(this.f33743d);
    }

    @Override // org.bouncycastle.jcajce.provider.config.ProviderConfiguration
    /* JADX INFO: renamed from: b */
    public final C5288e mo16807b() {
        C5288e c5288e = (C5288e) this.f33740a.get();
        if (c5288e != null) {
            return c5288e;
        }
        return null;
    }

    @Override // org.bouncycastle.jcajce.provider.config.ProviderConfiguration
    /* JADX INFO: renamed from: c */
    public final Set mo16808c() {
        return Collections.unmodifiableSet(this.f33742c);
    }

    @Override // org.bouncycastle.jcajce.provider.config.ProviderConfiguration
    /* JADX INFO: renamed from: d */
    public final DSAParameterSpec mo16809d(int i11) {
        C1372o c1372o = (C1372o) AbstractC5254o.m12723c(C5250m.f24427d, i11);
        if (c1372o != null) {
            return new DSAParameterSpec(c1372o.f5585c, c1372o.f5584b, c1372o.f5583a);
        }
        return null;
    }

    @Override // org.bouncycastle.jcajce.provider.config.ProviderConfiguration
    /* JADX INFO: renamed from: e */
    public final DHParameterSpec mo16810e(int i11) {
        Object obj = this.f33741b.get();
        if (obj == null) {
            obj = null;
        }
        if (obj instanceof DHParameterSpec) {
            DHParameterSpec dHParameterSpec = (DHParameterSpec) obj;
            if (dHParameterSpec.getP().bitLength() == i11) {
                return dHParameterSpec;
            }
        } else if (obj instanceof DHParameterSpec[]) {
            DHParameterSpec[] dHParameterSpecArr = (DHParameterSpec[]) obj;
            for (int i12 = 0; i12 != dHParameterSpecArr.length; i12++) {
                if (dHParameterSpecArr[i12].getP().bitLength() == i11) {
                    return dHParameterSpecArr[i12];
                }
            }
        }
        C1357j c1357j = (C1357j) AbstractC5254o.m12723c(C5250m.f24426c, i11);
        if (c1357j != null) {
            return new C1492d(c1357j);
        }
        return null;
    }
}
